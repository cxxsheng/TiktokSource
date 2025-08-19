package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLEAllowListOperationType {
    NLE_ALLOWLISTOPERATION_TYPE_ADD(0),
    NLE_ALLOWLISTOPERATION_TYPE_REMOVE(1),
    NLE_ALLOWLISTOPERATION_TYPE_RESET(2),
    NLE_ALLOWLISTOPERATION_TYPE_CLEAR(3);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEAllowListOperationType swigToEnum(int i) {
        NLEAllowListOperationType[] nLEAllowListOperationTypeArr = (NLEAllowListOperationType[]) NLEAllowListOperationType.class.getEnumConstants();
        if (i < nLEAllowListOperationTypeArr.length && i >= 0) {
            NLEAllowListOperationType nLEAllowListOperationType = nLEAllowListOperationTypeArr[i];
            if (nLEAllowListOperationType.swigValue == i) {
                return nLEAllowListOperationType;
            }
        }
        for (NLEAllowListOperationType nLEAllowListOperationType2 : nLEAllowListOperationTypeArr) {
            if (nLEAllowListOperationType2.swigValue == i) {
                return nLEAllowListOperationType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEAllowListOperationType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEAllowListOperationType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEAllowListOperationType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEAllowListOperationType(NLEAllowListOperationType nLEAllowListOperationType) {
        int i = nLEAllowListOperationType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
