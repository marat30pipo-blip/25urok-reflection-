package game;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;  // Добавлен импорт

public class JsonMapper {

    public String writeObject(Object o) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {  // Добавлены throws

        String json = "{";
        json += "\n\t";


        Class clazz = o.getClass();
        // 3. все члены класса работаем с классом предст которого он являе
        System.out.println("3............");
        Field[] allfields = clazz.getDeclaredFields();



        // 3'. получаем значения членов класса через геттеры
        System.out.println("3'............");
        allfields = clazz.getDeclaredFields();
        for (int i = 0; i < allfields.length; i++) {
            Field field = allfields[i];
            // 1) ищем для члена класса его геттер
            String getterName = "get" + field.getName().substring(0, 1).toUpperCase() + field.getName().substring(1);
            Method getter = clazz.getMethod(getterName);
            // 2) вызываем геттер, получаем значение
            Object value = getter.invoke(o);

            if (value instanceof String) {
                value = "\"" + value + "\"";
            }


            json += ("\"" + field.getName() + "\"" + " = " + value);

            // Добавляем запятую только если это не последнее поле
            if (i < allfields.length - 1) {
                json += ",";
            }

            json += "\n\t";
        }


        json += "\n";
        json += "}";
        return json;
    }

}