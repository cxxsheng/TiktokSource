package com.bytedance.locallife.aweme.groupon.container.viewmodel;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SwitchFeedStyleEvent {
    public final boolean LIZ;
    public final ClickArea LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SwitchFeedStyleEvent) {
            return CheckNpe.checkEqual(((SwitchFeedStyleEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchFeedStyleEvent:%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ClickArea {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ClickArea[] $VALUES;
        public static final ClickArea SWITCH = new ClickArea("SWITCH", 0);
        public static final ClickArea DIALOG_ANIM = new ClickArea("DIALOG_ANIM", 1);
        public static final ClickArea NORMAL_ANIM = new ClickArea("NORMAL_ANIM", 2);

        public static final /* synthetic */ ClickArea[] $values() {
            return new ClickArea[]{SWITCH, DIALOG_ANIM, NORMAL_ANIM};
        }

        public static EnumEntries<ClickArea> getEntries() {
            return $ENTRIES;
        }

        public static ClickArea[] values() {
            return (ClickArea[]) $VALUES.clone();
        }

        static {
            ClickArea[] clickAreaArr$values = $values();
            $VALUES = clickAreaArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(clickAreaArr$values);
        }

        public static ClickArea valueOf(String str) {
            return (ClickArea) Enum.valueOf(ClickArea.class, str);
        }

        public ClickArea(String str, int i) {
        }
    }

    public SwitchFeedStyleEvent(ClickArea clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        this.LIZ = true;
        this.LIZIZ = clickArea;
    }
}
