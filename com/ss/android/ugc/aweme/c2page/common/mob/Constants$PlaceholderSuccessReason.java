package com.ss.android.ugc.aweme.c2page.common.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class Constants$PlaceholderSuccessReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Constants$PlaceholderSuccessReason[] $VALUES;
    public static final Constants$PlaceholderSuccessReason ALREADY_HAVE_DATA;
    public static final Constants$PlaceholderSuccessReason DATA_IS_NOT_EMPTY;
    public static final Constants$PlaceholderSuccessReason FIRST_ENTER;
    public static final Constants$PlaceholderSuccessReason PREFATCH_DATA;
    public static final Constants$PlaceholderSuccessReason READ_FEED;
    public static final Constants$PlaceholderSuccessReason READ_LOCAL_CACHE;
    public final String reason;

    public static EnumEntries<Constants$PlaceholderSuccessReason> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static Constants$PlaceholderSuccessReason[] values() {
        return (Constants$PlaceholderSuccessReason[]) $VALUES.clone();
    }

    static {
        Constants$PlaceholderSuccessReason constants$PlaceholderSuccessReason = new Constants$PlaceholderSuccessReason("FIRST_ENTER", 0, "first_enter");
        FIRST_ENTER = constants$PlaceholderSuccessReason;
        Constants$PlaceholderSuccessReason constants$PlaceholderSuccessReason2 = new Constants$PlaceholderSuccessReason("ALREADY_HAVE_DATA", 1, "already_have_data");
        ALREADY_HAVE_DATA = constants$PlaceholderSuccessReason2;
        Constants$PlaceholderSuccessReason constants$PlaceholderSuccessReason3 = new Constants$PlaceholderSuccessReason("DATA_IS_NOT_EMPTY", 2, "data_is_not_empty");
        DATA_IS_NOT_EMPTY = constants$PlaceholderSuccessReason3;
        Constants$PlaceholderSuccessReason constants$PlaceholderSuccessReason4 = new Constants$PlaceholderSuccessReason("READ_LOCAL_CACHE", 3, "read_local_cache");
        READ_LOCAL_CACHE = constants$PlaceholderSuccessReason4;
        Constants$PlaceholderSuccessReason constants$PlaceholderSuccessReason5 = new Constants$PlaceholderSuccessReason("READ_FEED", 4, "read_feed");
        READ_FEED = constants$PlaceholderSuccessReason5;
        Constants$PlaceholderSuccessReason constants$PlaceholderSuccessReason6 = new Constants$PlaceholderSuccessReason("PREFATCH_DATA", 5, "prefetch_data");
        PREFATCH_DATA = constants$PlaceholderSuccessReason6;
        Constants$PlaceholderSuccessReason[] constants$PlaceholderSuccessReasonArr = {constants$PlaceholderSuccessReason, constants$PlaceholderSuccessReason2, constants$PlaceholderSuccessReason3, constants$PlaceholderSuccessReason4, constants$PlaceholderSuccessReason5, constants$PlaceholderSuccessReason6};
        $VALUES = constants$PlaceholderSuccessReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constants$PlaceholderSuccessReasonArr);
    }

    public static Constants$PlaceholderSuccessReason valueOf(String str) {
        return (Constants$PlaceholderSuccessReason) Enum.valueOf(Constants$PlaceholderSuccessReason.class, str);
    }

    public Constants$PlaceholderSuccessReason(String str, int i, String str2) {
        this.reason = str2;
    }
}
