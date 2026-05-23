package work.homework;


import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;

public class JsonMapper {

    public String writeObject(Object o) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (o == null) {
            return "null";
        }

        String json = "{";
        json += "\n\t";

        Class<?> clazz = o.getClass();
        Field[] allFields = clazz.getDeclaredFields();

        int processedFields = 0;
        int totalNonTransient = 0;

        // Сначала подсчитаем количество не-Transient полей
        for (Field field : allFields) {
            if (!field.isAnnotationPresent(Transient.class)) {
                totalNonTransient++;
            }
        }

        for (Field field : allFields) {
            // Пропускаем поля с аннотацией @Transient
            if (field.isAnnotationPresent(Transient.class)) {
                continue;
            }

            Object value = null;

            // Проверяем аннотацию @PrintByGetter
            if (field.isAnnotationPresent(PrintByGetter.class)) {
                // Получаем значение через геттер
                String getterName = "get" + field.getName().substring(0, 1).toUpperCase() + field.getName().substring(1);
                try {
                    Method getter = clazz.getMethod(getterName);
                    value = getter.invoke(o);
                } catch (NoSuchMethodException e) {
                    // Если геттера нет, пробуем прямой доступ
                    field.setAccessible(true);
                    value = field.get(o);
                    System.err.println("Нет геттера для " + field.getName() + ", используем прямой достуа");
                }
            } else {
                // Прямой доступ к полю
                field.setAccessible(true);
                value = field.get(o);
            }

            // Добавляем имя поля в JSON
            json += ("\"" + field.getName() + "\"" + " : ");

            // Обрабатываем значение (включая null)
            if (value == null) {
                // Проверяем аннотацию @PrintNullValueAs
                if (field.isAnnotationPresent(PrintNullValueAs.class)) {
                    PrintNullValueAs annotation = field.getAnnotation(PrintNullValueAs.class);
                    json += "\"" + annotation.value() + "\"";
                } else {
                    json += "null";
                }
            } else if (value instanceof String) {
                json += "\"" + value + "\"";
            } else if (value instanceof Number) {
                json += value;
            } else if (value instanceof Boolean) {
                json += value;
            } else {
                // Для других типов - вызов toString()
                json += "\"" + value.toString() + "\"";
            }

            processedFields++;

            // Добавляем запятую только если это не последнее обработанное поле
            if (processedFields < totalNonTransient) {
                json += ",";
            }

            json += "\n\t";
        }

        json += "\n";
        json += "}";
        return json;
    }
}