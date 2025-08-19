package com.bytedance.unisus.unicorn;

import java.lang.reflect.Array;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class Deserializer {
    public final Map<String, Object> json;

    public Deserializer(Object obj) {
        this.json = (Map) obj;
    }

    public final Object get(String str) {
        return this.json.get(str);
    }

    public final boolean[] GetBooleanArray(String str) {
        boolean zBooleanValue;
        Object[] objArr = (Object[]) this.json.get(str);
        if (objArr != null) {
            int length = objArr.length;
            boolean[] zArr = new boolean[length];
            for (int i = 0; i < length; i++) {
                Boolean bool = (Boolean) objArr[i];
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                zArr[i] = zBooleanValue;
            }
            return zArr;
        }
        return null;
    }

    public final double[] GetDoubleArray(String str) {
        double dDoubleValue;
        Object[] objArr = (Object[]) this.json.get(str);
        if (objArr != null) {
            int length = objArr.length;
            double[] dArr = new double[length];
            for (int i = 0; i < length; i++) {
                Double d = (Double) objArr[i];
                if (d != null) {
                    dDoubleValue = d.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                dArr[i] = dDoubleValue;
            }
            return dArr;
        }
        return null;
    }

    public final <T> T[] GetArray(String str, Class<T> cls) throws NegativeArraySizeException {
        Object[] objArr = (Object[]) this.json.get(str);
        if (objArr != null) {
            Object objNewInstance = Array.newInstance((Class<?>) cls, objArr.length);
            if (objNewInstance != null) {
                T[] tArr = (T[]) ((Object[]) objNewInstance);
                System.arraycopy(objArr, 0, tArr, 0, objArr.length);
                return tArr;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return null;
    }

    public final <T> T[] GetArray(String str, Class<T> cls, Function1<Object, ? extends T> function1) throws NegativeArraySizeException {
        Object[] objArr = (Object[]) this.json.get(str);
        if (objArr != null) {
            Object objNewInstance = Array.newInstance((Class<?>) cls, objArr.length);
            if (objNewInstance != null) {
                T[] tArr = (T[]) ((Object[]) objNewInstance);
                int length = objArr.length;
                for (int i = 0; i < length; i++) {
                    tArr[i] = function1.invoke(objArr[i]);
                }
                return tArr;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return null;
    }
}
