package com.bytedance.android.xr.business.sync.model;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType ACTION_CALLEE_ACCEPT;
    public static final ActionType ACTION_CALLER_GOT_ACCEPT;
    public static final ActionType ACTION_SEND_FIRST_AUDIO;
    public static final ActionType ACTION_SEND_FIRST_VIDEO;
    public static final ActionType COMPENSATE_CALLEE_ACCEPT;
    public static final ActionType TERMINATE;
    public final int value;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("ACTION_CALLER_GOT_ACCEPT", 0, 0);
        ACTION_CALLER_GOT_ACCEPT = actionType;
        ActionType actionType2 = new ActionType("ACTION_CALLEE_ACCEPT", 1, 1);
        ACTION_CALLEE_ACCEPT = actionType2;
        ActionType actionType3 = new ActionType("COMPENSATE_CALLEE_ACCEPT", 2, 2);
        COMPENSATE_CALLEE_ACCEPT = actionType3;
        ActionType actionType4 = new ActionType("ACTION_SEND_FIRST_AUDIO", 3, 100);
        ACTION_SEND_FIRST_AUDIO = actionType4;
        ActionType actionType5 = new ActionType("ACTION_SEND_FIRST_VIDEO", 4, 101);
        ACTION_SEND_FIRST_VIDEO = actionType5;
        ActionType actionType6 = new ActionType("TERMINATE", 5, CameraPositionSearchWaitTime.DEFAULT);
        TERMINATE = actionType6;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
