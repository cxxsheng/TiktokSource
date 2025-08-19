package com.bytedance.android.xr.group.room;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class Action {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Action[] $VALUES;
    public static final Action BIG_2_SMALL;
    public static final Action DOUBLE_2_MULTI;
    public static final Action FEED_2_VIDEO;
    public static final Action MULTI_2_DOUBLE;
    public static final Action POP_UP_2_SCREEN;
    public static final Action SCREEN_2_POP_UP;
    public static final Action SMALL_2_BIG;
    public static final Action VIDEO_2_FEED;

    public static EnumEntries<Action> getEntries() {
        return $ENTRIES;
    }

    public static Action[] values() {
        return (Action[]) $VALUES.clone();
    }

    static {
        Action action = new Action("DOUBLE_2_MULTI", 0);
        DOUBLE_2_MULTI = action;
        Action action2 = new Action("MULTI_2_DOUBLE", 1);
        MULTI_2_DOUBLE = action2;
        Action action3 = new Action("FEED_2_VIDEO", 2);
        FEED_2_VIDEO = action3;
        Action action4 = new Action("VIDEO_2_FEED", 3);
        VIDEO_2_FEED = action4;
        Action action5 = new Action("SCREEN_2_POP_UP", 4);
        SCREEN_2_POP_UP = action5;
        Action action6 = new Action("POP_UP_2_SCREEN", 5);
        POP_UP_2_SCREEN = action6;
        Action action7 = new Action("BIG_2_SMALL", 6);
        BIG_2_SMALL = action7;
        Action action8 = new Action("SMALL_2_BIG", 7);
        SMALL_2_BIG = action8;
        Action[] actionArr = {action, action2, action3, action4, action5, action6, action7, action8};
        $VALUES = actionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
    }

    public static Action valueOf(String str) {
        return (Action) Enum.valueOf(Action.class, str);
    }

    public Action(String str, int i) {
    }
}
