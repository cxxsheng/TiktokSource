package com.bytedance.creationkit.jni;

import X.C713330Rrk;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NPGamePlayResourceType {
    UNKNOWN(0),
    IMAGE(1),
    VIDEO(2);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPGamePlayResourceType swigToEnum(int i) {
        NPGamePlayResourceType[] nPGamePlayResourceTypeArr = (NPGamePlayResourceType[]) NPGamePlayResourceType.class.getEnumConstants();
        if (i < nPGamePlayResourceTypeArr.length && i >= 0) {
            NPGamePlayResourceType nPGamePlayResourceType = nPGamePlayResourceTypeArr[i];
            if (nPGamePlayResourceType.swigValue == i) {
                return nPGamePlayResourceType;
            }
        }
        for (NPGamePlayResourceType nPGamePlayResourceType2 : nPGamePlayResourceTypeArr) {
            if (nPGamePlayResourceType2.swigValue == i) {
                return nPGamePlayResourceType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPGamePlayResourceType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPGamePlayResourceType() {
        int i = C713330Rrk.LIZ;
        C713330Rrk.LIZ = i + 1;
        this.swigValue = i;
    }

    NPGamePlayResourceType(NPGamePlayResourceType nPGamePlayResourceType) {
        int i = nPGamePlayResourceType.swigValue;
        this.swigValue = i;
        C713330Rrk.LIZ = i + 1;
    }

    NPGamePlayResourceType(int i) {
        this.swigValue = i;
        C713330Rrk.LIZ = i + 1;
    }
}
