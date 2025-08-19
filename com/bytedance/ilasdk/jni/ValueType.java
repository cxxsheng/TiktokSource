package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public enum ValueType {
    kValueFloat,
    kValueInt,
    kValueString;

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static ValueType swigToEnum(int i) {
        ValueType[] valueTypeArr = (ValueType[]) ValueType.class.getEnumConstants();
        if (i < valueTypeArr.length && i >= 0) {
            ValueType valueType = valueTypeArr[i];
            if (valueType.swigValue == i) {
                return valueType;
            }
        }
        for (ValueType valueType2 : valueTypeArr) {
            if (valueType2.swigValue == i) {
                return valueType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ValueType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ValueType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    ValueType(ValueType valueType) {
        int i = valueType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    ValueType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
