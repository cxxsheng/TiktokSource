package com.huawei.updatesdk.a.a.c;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class f {
    public static final String a = "f";

    public static Class a(Field field) {
        int i;
        if (Map.class.isAssignableFrom(field.getType())) {
            i = 1;
        } else {
            if (!List.class.isAssignableFrom(field.getType())) {
                return null;
            }
            i = 0;
        }
        return a(field, i);
    }

    public static Class a(Field field, int i) {
        Type[] actualTypeArguments;
        Type genericType = field.getGenericType();
        if (!(genericType instanceof ParameterizedType) || (actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments()) == null || actualTypeArguments.length <= i) {
            return null;
        }
        try {
            Type type = actualTypeArguments[i];
            if (type instanceof Class) {
                return (Class) type;
            }
            String string = type.toString();
            int iIndexOf = string.indexOf("class ");
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            int iIndexOf2 = string.indexOf("<");
            if (iIndexOf2 < 0) {
                iIndexOf2 = string.length();
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(string.substring(iIndexOf, iIndexOf2));
        } catch (ClassNotFoundException e) {
            String str = a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getType exception!");
            sb.append(e.getMessage());
            com.huawei.updatesdk.a.a.b.a.a.a.d(str, StringBuilderCache.release(sb));
            return null;
        }
    }

    public static Field[] a(Class cls) {
        Field[] fieldArrA = cls.getSuperclass() != null ? a(cls.getSuperclass()) : null;
        Field[] declaredFields = cls.getDeclaredFields();
        if (fieldArrA != null && fieldArrA.length > 0) {
            Field[] fieldArr = new Field[declaredFields.length + fieldArrA.length];
            System.arraycopy(fieldArrA, 0, fieldArr, 0, fieldArrA.length);
            System.arraycopy(declaredFields, 0, fieldArr, fieldArrA.length, declaredFields.length);
            declaredFields = fieldArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (field.getName().indexOf("$") < 0) {
                arrayList.add(field);
            }
        }
        if (arrayList.size() == declaredFields.length) {
            return declaredFields;
        }
        Field[] fieldArr2 = new Field[arrayList.size()];
        arrayList.toArray(fieldArr2);
        return fieldArr2;
    }
}
