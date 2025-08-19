package com.ss.android.ugc.aweme.playlet.uimodule.presenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType CLOSE;
    public static final ActionType EXPOSURE;
    public static final ActionType OPEN_BILL_PAGE;
    public final String value;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("EXPOSURE", 0, "exposure");
        EXPOSURE = actionType;
        ActionType actionType2 = new ActionType("CLOSE", 1, "close");
        CLOSE = actionType2;
        ActionType actionType3 = new ActionType("OPEN_BILL_PAGE", 2, "openBillPage");
        OPEN_BILL_PAGE = actionType3;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i, String str2) {
        this.value = str2;
    }
}
