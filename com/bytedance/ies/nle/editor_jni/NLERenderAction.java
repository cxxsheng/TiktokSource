package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLERenderAction {
    ACTION_UNKNOWN(-1),
    ACTION_INSERT(0),
    ACTION_UPDATE(1),
    ACTION_DELETE(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLERenderAction swigToEnum(int i) {
        NLERenderAction[] nLERenderActionArr = (NLERenderAction[]) NLERenderAction.class.getEnumConstants();
        if (i < nLERenderActionArr.length && i >= 0) {
            NLERenderAction nLERenderAction = nLERenderActionArr[i];
            if (nLERenderAction.swigValue == i) {
                return nLERenderAction;
            }
        }
        for (NLERenderAction nLERenderAction2 : nLERenderActionArr) {
            if (nLERenderAction2.swigValue == i) {
                return nLERenderAction2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLERenderAction.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLERenderAction() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLERenderAction(NLERenderAction nLERenderAction) {
        int i = nLERenderAction.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLERenderAction(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
