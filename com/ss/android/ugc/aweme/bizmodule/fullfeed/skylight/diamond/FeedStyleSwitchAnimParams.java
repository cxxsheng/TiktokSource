package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class FeedStyleSwitchAnimParams {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Action {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Action[] $VALUES;
        public static final Action SHOW_MASK = new Action("SHOW_MASK", 0);
        public static final Action SHOW_DIALOG = new Action("SHOW_DIALOG", 1);
        public static final Action HIDE_DIALOG = new Action("HIDE_DIALOG", 2);
        public static final Action HIDE_MASK = new Action("HIDE_MASK", 3);
        public static final Action ANIM_END = new Action("ANIM_END", 4);

        public static final /* synthetic */ Action[] $values() {
            return new Action[]{SHOW_MASK, SHOW_DIALOG, HIDE_DIALOG, HIDE_MASK, ANIM_END};
        }

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }

        static {
            Action[] actionArr$values = $values();
            $VALUES = actionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(actionArr$values);
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public Action(String str, int i) {
        }
    }

    public FeedStyleSwitchAnimParams(Action animAction, int i, int i2, String viewName) {
        Intrinsics.checkNotNullParameter(animAction, "animAction");
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = viewName;
    }
}
