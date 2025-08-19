package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLEResourcePriorityRule {
    DEFAULT,
    TIME_CLOSE(1);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEResourcePriorityRule swigToEnum(int i) {
        NLEResourcePriorityRule[] nLEResourcePriorityRuleArr = (NLEResourcePriorityRule[]) NLEResourcePriorityRule.class.getEnumConstants();
        if (i < nLEResourcePriorityRuleArr.length && i >= 0) {
            NLEResourcePriorityRule nLEResourcePriorityRule = nLEResourcePriorityRuleArr[i];
            if (nLEResourcePriorityRule.swigValue == i) {
                return nLEResourcePriorityRule;
            }
        }
        for (NLEResourcePriorityRule nLEResourcePriorityRule2 : nLEResourcePriorityRuleArr) {
            if (nLEResourcePriorityRule2.swigValue == i) {
                return nLEResourcePriorityRule2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEResourcePriorityRule.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEResourcePriorityRule() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEResourcePriorityRule(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEResourcePriorityRule(NLEResourcePriorityRule nLEResourcePriorityRule) {
        int i = nLEResourcePriorityRule.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
