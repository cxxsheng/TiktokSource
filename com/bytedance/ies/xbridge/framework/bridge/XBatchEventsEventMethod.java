package com.bytedance.ies.xbridge.framework.bridge;

import X.AbstractC1501620p4P;

/* loaded from: classes26.dex */
public final class XBatchEventsEventMethod extends AbstractC1501620p4P {
    public final String c = "invalid Parameter";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LegalAction {
        public static final /* synthetic */ LegalAction[] $VALUES;
        public static final LegalAction closed;
        public final String actionType = "closed";

        public static LegalAction valueOf(String str) {
            return (LegalAction) Enum.valueOf(LegalAction.class, str);
        }

        public static LegalAction[] values() {
            return (LegalAction[]) $VALUES.clone();
        }

        public final String getActionType() {
            return this.actionType;
        }

        static {
            LegalAction legalAction = new LegalAction();
            closed = legalAction;
            $VALUES = new LegalAction[]{legalAction};
        }
    }
}
