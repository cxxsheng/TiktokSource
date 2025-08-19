package com.ss.android.ugc.aweme.container.common.feedstyle;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedStyleAnimEvent {
    public final AnimStyle LIZ;
    public final Action LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyFeedStyleAnimEvent) {
            return CheckNpe.checkEqual(((NearbyFeedStyleAnimEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyFeedStyleAnimEvent:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Action {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Action[] $VALUES;
        public static final Action HIDE;
        public static final Action SHOW;

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }

        static {
            Action action = new Action("SHOW", 0);
            SHOW = action;
            Action action2 = new Action("HIDE", 1);
            HIDE = action2;
            Action[] actionArr = {action, action2};
            $VALUES = actionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public Action(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnimStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimStyle[] $VALUES;
        public static final AnimStyle NORMAL = new AnimStyle("NORMAL", 0);
        public static final AnimStyle DIALOG = new AnimStyle("DIALOG", 1);
        public static final AnimStyle RED_DOT = new AnimStyle("RED_DOT", 2);

        public static final /* synthetic */ AnimStyle[] $values() {
            return new AnimStyle[]{NORMAL, DIALOG, RED_DOT};
        }

        public static EnumEntries<AnimStyle> getEntries() {
            return $ENTRIES;
        }

        public static AnimStyle[] values() {
            return (AnimStyle[]) $VALUES.clone();
        }

        static {
            AnimStyle[] animStyleArr$values = $values();
            $VALUES = animStyleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(animStyleArr$values);
        }

        public static AnimStyle valueOf(String str) {
            return (AnimStyle) Enum.valueOf(AnimStyle.class, str);
        }

        public AnimStyle(String str, int i) {
        }
    }

    public NearbyFeedStyleAnimEvent(AnimStyle animStyle, Action action, boolean z, boolean z2, int i) {
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(animStyle, "animStyle");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = animStyle;
        this.LIZIZ = action;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
