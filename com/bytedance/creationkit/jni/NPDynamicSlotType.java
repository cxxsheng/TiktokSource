package com.bytedance.creationkit.jni;

import X.C782240Ufb;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum NPDynamicSlotType {
    None(0),
    All(1),
    Image(2),
    Video(3);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPDynamicSlotType swigToEnum(int i) {
        NPDynamicSlotType[] nPDynamicSlotTypeArr = (NPDynamicSlotType[]) NPDynamicSlotType.class.getEnumConstants();
        if (i < nPDynamicSlotTypeArr.length && i >= 0) {
            NPDynamicSlotType nPDynamicSlotType = nPDynamicSlotTypeArr[i];
            if (nPDynamicSlotType.swigValue == i) {
                return nPDynamicSlotType;
            }
        }
        for (NPDynamicSlotType nPDynamicSlotType2 : nPDynamicSlotTypeArr) {
            if (nPDynamicSlotType2.swigValue == i) {
                return nPDynamicSlotType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPDynamicSlotType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPDynamicSlotType() {
        int i = C782240Ufb.LIZ;
        C782240Ufb.LIZ = i + 1;
        this.swigValue = i;
    }

    NPDynamicSlotType(NPDynamicSlotType nPDynamicSlotType) {
        int i = nPDynamicSlotType.swigValue;
        this.swigValue = i;
        C782240Ufb.LIZ = i + 1;
    }

    NPDynamicSlotType(int i) {
        this.swigValue = i;
        C782240Ufb.LIZ = i + 1;
    }
}
