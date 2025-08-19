package com.ss.android.ugc.aweme.hubble.feed.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class Constants$C2MiddlePageRefreshType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Constants$C2MiddlePageRefreshType[] $VALUES;
    public static final Constants$C2MiddlePageRefreshType DOUBLE_CLICK_TAB_REFRESH;
    public static final Constants$C2MiddlePageRefreshType HOT_OPEN;
    public static final Constants$C2MiddlePageRefreshType PULL_REFRESH;
    public static final Constants$C2MiddlePageRefreshType RETURN_REFRESH;
    public static final Constants$C2MiddlePageRefreshType UNKNOWN;
    public final int type;

    public static EnumEntries<Constants$C2MiddlePageRefreshType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static Constants$C2MiddlePageRefreshType[] values() {
        return (Constants$C2MiddlePageRefreshType[]) $VALUES.clone();
    }

    static {
        Constants$C2MiddlePageRefreshType constants$C2MiddlePageRefreshType = new Constants$C2MiddlePageRefreshType("DOUBLE_CLICK_TAB_REFRESH", 0, 0);
        DOUBLE_CLICK_TAB_REFRESH = constants$C2MiddlePageRefreshType;
        Constants$C2MiddlePageRefreshType constants$C2MiddlePageRefreshType2 = new Constants$C2MiddlePageRefreshType("PULL_REFRESH", 1, 1);
        PULL_REFRESH = constants$C2MiddlePageRefreshType2;
        Constants$C2MiddlePageRefreshType constants$C2MiddlePageRefreshType3 = new Constants$C2MiddlePageRefreshType("RETURN_REFRESH", 2, 2);
        RETURN_REFRESH = constants$C2MiddlePageRefreshType3;
        Constants$C2MiddlePageRefreshType constants$C2MiddlePageRefreshType4 = new Constants$C2MiddlePageRefreshType("HOT_OPEN", 3, 4);
        HOT_OPEN = constants$C2MiddlePageRefreshType4;
        Constants$C2MiddlePageRefreshType constants$C2MiddlePageRefreshType5 = new Constants$C2MiddlePageRefreshType("UNKNOWN", 4, 5);
        UNKNOWN = constants$C2MiddlePageRefreshType5;
        Constants$C2MiddlePageRefreshType[] constants$C2MiddlePageRefreshTypeArr = {constants$C2MiddlePageRefreshType, constants$C2MiddlePageRefreshType2, constants$C2MiddlePageRefreshType3, constants$C2MiddlePageRefreshType4, constants$C2MiddlePageRefreshType5};
        $VALUES = constants$C2MiddlePageRefreshTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constants$C2MiddlePageRefreshTypeArr);
    }

    public static Constants$C2MiddlePageRefreshType valueOf(String str) {
        return (Constants$C2MiddlePageRefreshType) Enum.valueOf(Constants$C2MiddlePageRefreshType.class, str);
    }

    public Constants$C2MiddlePageRefreshType(String str, int i, int i2) {
        this.type = i2;
    }
}
