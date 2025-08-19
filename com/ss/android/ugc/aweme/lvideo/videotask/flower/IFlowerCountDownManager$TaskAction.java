package com.ss.android.ugc.aweme.lvideo.videotask.flower;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class IFlowerCountDownManager$TaskAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IFlowerCountDownManager$TaskAction[] $VALUES;
    public static final IFlowerCountDownManager$TaskAction FINISH_TASK;
    public static final IFlowerCountDownManager$TaskAction HIDE_WINDOW;
    public static final IFlowerCountDownManager$TaskAction PARSE_TASK;
    public static final IFlowerCountDownManager$TaskAction PAUSE_TIMING;
    public static final IFlowerCountDownManager$TaskAction RECEIVE_REWARD;
    public static final IFlowerCountDownManager$TaskAction SHOW_WINDOW;
    public static final IFlowerCountDownManager$TaskAction START_TIMING;
    public static final IFlowerCountDownManager$TaskAction SWITCH_USER;

    public static EnumEntries<IFlowerCountDownManager$TaskAction> getEntries() {
        return $ENTRIES;
    }

    public static IFlowerCountDownManager$TaskAction[] values() {
        return (IFlowerCountDownManager$TaskAction[]) $VALUES.clone();
    }

    static {
        IFlowerCountDownManager$TaskAction iFlowerCountDownManager$TaskAction = new IFlowerCountDownManager$TaskAction("PARSE_TASK", 0);
        PARSE_TASK = iFlowerCountDownManager$TaskAction;
        IFlowerCountDownManager$TaskAction iFlowerCountDownManager$TaskAction2 = new IFlowerCountDownManager$TaskAction("SHOW_WINDOW", 1);
        SHOW_WINDOW = iFlowerCountDownManager$TaskAction2;
        IFlowerCountDownManager$TaskAction iFlowerCountDownManager$TaskAction3 = new IFlowerCountDownManager$TaskAction("START_TIMING", 2);
        START_TIMING = iFlowerCountDownManager$TaskAction3;
        IFlowerCountDownManager$TaskAction iFlowerCountDownManager$TaskAction4 = new IFlowerCountDownManager$TaskAction("PAUSE_TIMING", 3);
        PAUSE_TIMING = iFlowerCountDownManager$TaskAction4;
        IFlowerCountDownManager$TaskAction iFlowerCountDownManager$TaskAction5 = new IFlowerCountDownManager$TaskAction("HIDE_WINDOW", 4);
        HIDE_WINDOW = iFlowerCountDownManager$TaskAction5;
        IFlowerCountDownManager$TaskAction iFlowerCountDownManager$TaskAction6 = new IFlowerCountDownManager$TaskAction("FINISH_TASK", 5);
        FINISH_TASK = iFlowerCountDownManager$TaskAction6;
        IFlowerCountDownManager$TaskAction iFlowerCountDownManager$TaskAction7 = new IFlowerCountDownManager$TaskAction("RECEIVE_REWARD", 6);
        RECEIVE_REWARD = iFlowerCountDownManager$TaskAction7;
        IFlowerCountDownManager$TaskAction iFlowerCountDownManager$TaskAction8 = new IFlowerCountDownManager$TaskAction("SWITCH_USER", 7);
        SWITCH_USER = iFlowerCountDownManager$TaskAction8;
        IFlowerCountDownManager$TaskAction[] iFlowerCountDownManager$TaskActionArr = {iFlowerCountDownManager$TaskAction, iFlowerCountDownManager$TaskAction2, iFlowerCountDownManager$TaskAction3, iFlowerCountDownManager$TaskAction4, iFlowerCountDownManager$TaskAction5, iFlowerCountDownManager$TaskAction6, iFlowerCountDownManager$TaskAction7, iFlowerCountDownManager$TaskAction8};
        $VALUES = iFlowerCountDownManager$TaskActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iFlowerCountDownManager$TaskActionArr);
    }

    public static IFlowerCountDownManager$TaskAction valueOf(String str) {
        return (IFlowerCountDownManager$TaskAction) Enum.valueOf(IFlowerCountDownManager$TaskAction.class, str);
    }

    public IFlowerCountDownManager$TaskAction(String str, int i) {
    }
}
