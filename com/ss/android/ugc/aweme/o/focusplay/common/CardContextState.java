package com.ss.android.ugc.aweme.o.focusplay.common;

import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CardContextState {
    public final int LIZ;
    public final TriggerReason LIZIZ;
    public final int LIZJ;
    public final OScrollStateHelper.ScrollDirection LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CardContextState) {
            return CheckNpe.checkEqual(((CardContextState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardContextState:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TriggerReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TriggerReason[] $VALUES;
        public static final TriggerReason DATA_CHANGE;
        public static final TriggerReason DETACH;
        public static final TriggerReason INIT;
        public static final TriggerReason LIFECYCLE;
        public static final TriggerReason SCROLL;

        public static EnumEntries<TriggerReason> getEntries() {
            return $ENTRIES;
        }

        public static TriggerReason[] values() {
            return (TriggerReason[]) $VALUES.clone();
        }

        static {
            TriggerReason triggerReason = new TriggerReason("INIT", 0);
            INIT = triggerReason;
            TriggerReason triggerReason2 = new TriggerReason("SCROLL", 1);
            SCROLL = triggerReason2;
            TriggerReason triggerReason3 = new TriggerReason("LIFECYCLE", 2);
            LIFECYCLE = triggerReason3;
            TriggerReason triggerReason4 = new TriggerReason("DATA_CHANGE", 3);
            DATA_CHANGE = triggerReason4;
            TriggerReason triggerReason5 = new TriggerReason("DETACH", 4);
            DETACH = triggerReason5;
            TriggerReason[] triggerReasonArr = {triggerReason, triggerReason2, triggerReason3, triggerReason4, triggerReason5};
            $VALUES = triggerReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(triggerReasonArr);
        }

        public static TriggerReason valueOf(String str) {
            return (TriggerReason) Enum.valueOf(TriggerReason.class, str);
        }

        public TriggerReason(String str, int i) {
        }
    }

    public CardContextState(int i, TriggerReason reason, int i2, OScrollStateHelper.ScrollDirection scrollingDirection) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(scrollingDirection, "scrollingDirection");
        this.LIZ = i;
        this.LIZIZ = reason;
        this.LIZJ = i2;
        this.LIZLLL = scrollingDirection;
    }
}
