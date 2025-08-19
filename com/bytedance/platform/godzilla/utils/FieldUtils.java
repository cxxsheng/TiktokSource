package com.bytedance.platform.godzilla.utils;

import O.O;
import X.C02T4;
import X.C02T5;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class FieldUtils {
    public static final Map<String, Field> FIELD_CACHE = new HashMap();

    public static Object readStaticField(Field field) {
        C02T5.LIZ(field, "The field must not be null");
        return readField(field, (Object) null);
    }

    public static String getKey(Class<?> cls, String str) {
        new StringBuilder();
        return O.C(cls.toString(), "#", str);
    }

    public static void writeStaticField(Field field, Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        C02T5.LIZ(field, "The field must not be null");
        writeField(field, (Object) null, obj);
    }

    public static Object readField(Object obj, String str) throws NoSuchFieldException, SecurityException {
        C02T5.LIZ(obj, "target object must not be null");
        Field field = getField(obj.getClass(), str);
        if (field != null) {
            return readField(field, obj);
        }
        return null;
    }

    public static Object readStaticField(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        Field field = getField(cls, str);
        if (field != null) {
            return readStaticField(field);
        }
        return null;
    }

    public static Object readField(Field field, Object obj) throws SecurityException {
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field.get(obj);
        }
        throw new IllegalArgumentException("The field must not be null");
    }

    public static Field getField(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        Field field;
        C02T5.LIZ(cls, "The class must not be null");
        if (!TextUtils.isEmpty(str)) {
            String key = getKey(cls, str);
            Map<String, Field> map = FIELD_CACHE;
            synchronized (map) {
                field = map.get(key);
            }
            if (field != null) {
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                return field;
            }
            while (cls != null) {
                try {
                    C02T4.LIZ();
                    Field declaredField = cls.getDeclaredField(str);
                    if (declaredField != null) {
                        if (!declaredField.isAccessible()) {
                            declaredField.setAccessible(true);
                        }
                        Map<String, Field> map2 = FIELD_CACHE;
                        synchronized (map2) {
                            map2.put(key, declaredField);
                        }
                        return declaredField;
                    }
                    return declaredField;
                } catch (NoSuchFieldException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pla.god.ut.FieldUtils", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    cls = cls.getSuperclass();
                }
            }
            return null;
        }
        throw new IllegalArgumentException("The field name must not be blank");
    }

    public static void writeField(Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C02T5.LIZ(obj, "target object must not be null");
        Field field = getField(obj.getClass(), str);
        if (field != null) {
            writeField(field, obj, obj2);
        }
    }

    public static void writeStaticField(Class<?> cls, String str, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field field = getField(cls, str);
        if (field != null) {
            writeStaticField(field, obj);
        }
    }

    public static void writeField(Field field, Object obj, Object obj2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        C02T5.LIZ(field, "The field must not be null");
        if (!field.isAccessible()) {
            field.setAccessible(true);
        }
        field.set(obj, obj2);
    }
}
