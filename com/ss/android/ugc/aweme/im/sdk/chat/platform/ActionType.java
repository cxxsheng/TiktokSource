package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType ClickReport;
    public static final ActionType H5;
    public static final ActionType MicroApp;
    public static final ActionType Native;
    public final int type;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("H5", 0, 0);
        H5 = actionType;
        ActionType actionType2 = new ActionType("Native", 1, 1);
        Native = actionType2;
        ActionType actionType3 = new ActionType("MicroApp", 2, 2);
        MicroApp = actionType3;
        ActionType actionType4 = new ActionType("ClickReport", 3, 3);
        ClickReport = actionType4;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i, int i2) {
        this.type = i2;
    }
}
