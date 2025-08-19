package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model;

import X.C981220bX3;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DiamondCardContextState {
    public final TriggerReason LIZ;
    public final C981220bX3 LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TriggerReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TriggerReason[] $VALUES;
        public static final TriggerReason DATA_CHANGE;
        public static final TriggerReason INIT;
        public static final TriggerReason LIFECYCLE;

        public static EnumEntries<TriggerReason> getEntries() {
            return $ENTRIES;
        }

        public static TriggerReason[] values() {
            return (TriggerReason[]) $VALUES.clone();
        }

        static {
            TriggerReason triggerReason = new TriggerReason("INIT", 0);
            INIT = triggerReason;
            TriggerReason triggerReason2 = new TriggerReason("LIFECYCLE", 1);
            LIFECYCLE = triggerReason2;
            TriggerReason triggerReason3 = new TriggerReason("DATA_CHANGE", 2);
            DATA_CHANGE = triggerReason3;
            TriggerReason[] triggerReasonArr = {triggerReason, triggerReason2, triggerReason3};
            $VALUES = triggerReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(triggerReasonArr);
        }

        public static TriggerReason valueOf(String str) {
            return (TriggerReason) Enum.valueOf(TriggerReason.class, str);
        }

        public TriggerReason(String str, int i) {
        }
    }

    public DiamondCardContextState(TriggerReason reason, C981220bX3 c981220bX3) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = reason;
        this.LIZIZ = c981220bX3;
    }
}
