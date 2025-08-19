package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum ResidentType {
    kCn(0),
    kOverSea(1);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static ResidentType swigToEnum(int i) {
        ResidentType[] residentTypeArr = (ResidentType[]) ResidentType.class.getEnumConstants();
        if (i < residentTypeArr.length && i >= 0) {
            ResidentType residentType = residentTypeArr[i];
            if (residentType.swigValue == i) {
                return residentType;
            }
        }
        for (ResidentType residentType2 : residentTypeArr) {
            if (residentType2.swigValue == i) {
                return residentType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ResidentType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ResidentType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    ResidentType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    ResidentType(ResidentType residentType) {
        int i = residentType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
