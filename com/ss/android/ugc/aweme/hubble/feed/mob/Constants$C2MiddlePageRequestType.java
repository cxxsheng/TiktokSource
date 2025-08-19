package com.ss.android.ugc.aweme.hubble.feed.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class Constants$C2MiddlePageRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Constants$C2MiddlePageRequestType[] $VALUES;
    public static final Constants$C2MiddlePageRequestType DB_TAP;
    public static final Constants$C2MiddlePageRequestType HOT_OPEN;
    public static final Constants$C2MiddlePageRequestType INIT_FETCH;
    public static final Constants$C2MiddlePageRequestType LOAD_MORE;
    public static final Constants$C2MiddlePageRequestType PRESS_PREFETCH;
    public static final Constants$C2MiddlePageRequestType PULL_DOWN;
    public static final Constants$C2MiddlePageRequestType RETRY;
    public static final Constants$C2MiddlePageRequestType RETURN;
    public final int type;

    public static EnumEntries<Constants$C2MiddlePageRequestType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static Constants$C2MiddlePageRequestType[] values() {
        return (Constants$C2MiddlePageRequestType[]) $VALUES.clone();
    }

    static {
        Constants$C2MiddlePageRequestType constants$C2MiddlePageRequestType = new Constants$C2MiddlePageRequestType("DB_TAP", 0, 0);
        DB_TAP = constants$C2MiddlePageRequestType;
        Constants$C2MiddlePageRequestType constants$C2MiddlePageRequestType2 = new Constants$C2MiddlePageRequestType("PULL_DOWN", 1, 1);
        PULL_DOWN = constants$C2MiddlePageRequestType2;
        Constants$C2MiddlePageRequestType constants$C2MiddlePageRequestType3 = new Constants$C2MiddlePageRequestType("RETURN", 2, 2);
        RETURN = constants$C2MiddlePageRequestType3;
        Constants$C2MiddlePageRequestType constants$C2MiddlePageRequestType4 = new Constants$C2MiddlePageRequestType("RETRY", 3, 3);
        RETRY = constants$C2MiddlePageRequestType4;
        Constants$C2MiddlePageRequestType constants$C2MiddlePageRequestType5 = new Constants$C2MiddlePageRequestType("HOT_OPEN", 4, 4);
        HOT_OPEN = constants$C2MiddlePageRequestType5;
        Constants$C2MiddlePageRequestType constants$C2MiddlePageRequestType6 = new Constants$C2MiddlePageRequestType("LOAD_MORE", 5, 5);
        LOAD_MORE = constants$C2MiddlePageRequestType6;
        Constants$C2MiddlePageRequestType constants$C2MiddlePageRequestType7 = new Constants$C2MiddlePageRequestType("PRESS_PREFETCH", 6, 6);
        PRESS_PREFETCH = constants$C2MiddlePageRequestType7;
        Constants$C2MiddlePageRequestType constants$C2MiddlePageRequestType8 = new Constants$C2MiddlePageRequestType("INIT_FETCH", 7, 7);
        INIT_FETCH = constants$C2MiddlePageRequestType8;
        Constants$C2MiddlePageRequestType[] constants$C2MiddlePageRequestTypeArr = {constants$C2MiddlePageRequestType, constants$C2MiddlePageRequestType2, constants$C2MiddlePageRequestType3, constants$C2MiddlePageRequestType4, constants$C2MiddlePageRequestType5, constants$C2MiddlePageRequestType6, constants$C2MiddlePageRequestType7, constants$C2MiddlePageRequestType8};
        $VALUES = constants$C2MiddlePageRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constants$C2MiddlePageRequestTypeArr);
    }

    public static Constants$C2MiddlePageRequestType valueOf(String str) {
        return (Constants$C2MiddlePageRequestType) Enum.valueOf(Constants$C2MiddlePageRequestType.class, str);
    }

    public Constants$C2MiddlePageRequestType(String str, int i, int i2) {
        this.type = i2;
    }
}
