package com.bytedance.creationkit.jni;

import X.C1879310yta;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public enum NPDynamicSlotPreprocessType {
    None(0),
    Gameplay(1),
    Matting(2),
    Rewind(3),
    AutoFillFrame(4),
    Frozen(5),
    PreAIGC(6),
    PreAIGCI2T(7),
    PreAIGCAvatar(8);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPDynamicSlotPreprocessType swigToEnum(int i) {
        NPDynamicSlotPreprocessType[] nPDynamicSlotPreprocessTypeArr = (NPDynamicSlotPreprocessType[]) NPDynamicSlotPreprocessType.class.getEnumConstants();
        if (i < nPDynamicSlotPreprocessTypeArr.length && i >= 0) {
            NPDynamicSlotPreprocessType nPDynamicSlotPreprocessType = nPDynamicSlotPreprocessTypeArr[i];
            if (nPDynamicSlotPreprocessType.swigValue == i) {
                return nPDynamicSlotPreprocessType;
            }
        }
        for (NPDynamicSlotPreprocessType nPDynamicSlotPreprocessType2 : nPDynamicSlotPreprocessTypeArr) {
            if (nPDynamicSlotPreprocessType2.swigValue == i) {
                return nPDynamicSlotPreprocessType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPDynamicSlotPreprocessType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPDynamicSlotPreprocessType() {
        int i = C1879310yta.LIZ;
        C1879310yta.LIZ = i + 1;
        this.swigValue = i;
    }

    NPDynamicSlotPreprocessType(int i) {
        this.swigValue = i;
        C1879310yta.LIZ = i + 1;
    }

    NPDynamicSlotPreprocessType(NPDynamicSlotPreprocessType nPDynamicSlotPreprocessType) {
        int i = nPDynamicSlotPreprocessType.swigValue;
        this.swigValue = i;
        C1879310yta.LIZ = i + 1;
    }
}
