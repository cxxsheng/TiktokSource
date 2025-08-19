package com.bytedance.creationkit.jni;

import X.C782250Ufc;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum NPDynamicResultType {
    None(0),
    Music(1),
    Transition(2);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPDynamicResultType swigToEnum(int i) {
        NPDynamicResultType[] nPDynamicResultTypeArr = (NPDynamicResultType[]) NPDynamicResultType.class.getEnumConstants();
        if (i < nPDynamicResultTypeArr.length && i >= 0) {
            NPDynamicResultType nPDynamicResultType = nPDynamicResultTypeArr[i];
            if (nPDynamicResultType.swigValue == i) {
                return nPDynamicResultType;
            }
        }
        for (NPDynamicResultType nPDynamicResultType2 : nPDynamicResultTypeArr) {
            if (nPDynamicResultType2.swigValue == i) {
                return nPDynamicResultType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPDynamicResultType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPDynamicResultType() {
        int i = C782250Ufc.LIZ;
        C782250Ufc.LIZ = i + 1;
        this.swigValue = i;
    }

    NPDynamicResultType(NPDynamicResultType nPDynamicResultType) {
        int i = nPDynamicResultType.swigValue;
        this.swigValue = i;
        C782250Ufc.LIZ = i + 1;
    }

    NPDynamicResultType(int i) {
        this.swigValue = i;
        C782250Ufc.LIZ = i + 1;
    }
}
