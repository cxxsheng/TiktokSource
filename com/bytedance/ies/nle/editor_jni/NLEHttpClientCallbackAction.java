package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum NLEHttpClientCallbackAction {
    SUCCESS(0),
    RECEIVING_DATA(1),
    CANCELED(2),
    FAIL(3);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEHttpClientCallbackAction swigToEnum(int i) {
        NLEHttpClientCallbackAction[] nLEHttpClientCallbackActionArr = (NLEHttpClientCallbackAction[]) NLEHttpClientCallbackAction.class.getEnumConstants();
        if (i < nLEHttpClientCallbackActionArr.length && i >= 0) {
            NLEHttpClientCallbackAction nLEHttpClientCallbackAction = nLEHttpClientCallbackActionArr[i];
            if (nLEHttpClientCallbackAction.swigValue == i) {
                return nLEHttpClientCallbackAction;
            }
        }
        for (NLEHttpClientCallbackAction nLEHttpClientCallbackAction2 : nLEHttpClientCallbackActionArr) {
            if (nLEHttpClientCallbackAction2.swigValue == i) {
                return nLEHttpClientCallbackAction2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEHttpClientCallbackAction.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEHttpClientCallbackAction() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEHttpClientCallbackAction(NLEHttpClientCallbackAction nLEHttpClientCallbackAction) {
        int i = nLEHttpClientCallbackAction.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEHttpClientCallbackAction(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
