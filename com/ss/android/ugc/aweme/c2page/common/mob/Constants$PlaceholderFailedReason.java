package com.ss.android.ugc.aweme.c2page.common.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class Constants$PlaceholderFailedReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Constants$PlaceholderFailedReason[] $VALUES;
    public static final Constants$PlaceholderFailedReason FEED_NO_ENOUGH_COUNT;
    public static final Constants$PlaceholderFailedReason LOCAL_CACHE_SIZE_ZERO;
    public static final Constants$PlaceholderFailedReason NOT_HIT_LOCAL_CACHE_EXP;
    public static final Constants$PlaceholderFailedReason NO_LOCAL_CACHE;
    public final String reason;

    public static EnumEntries<Constants$PlaceholderFailedReason> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static Constants$PlaceholderFailedReason[] values() {
        return (Constants$PlaceholderFailedReason[]) $VALUES.clone();
    }

    static {
        Constants$PlaceholderFailedReason constants$PlaceholderFailedReason = new Constants$PlaceholderFailedReason("NO_LOCAL_CACHE", 0, "no_local_cache");
        NO_LOCAL_CACHE = constants$PlaceholderFailedReason;
        Constants$PlaceholderFailedReason constants$PlaceholderFailedReason2 = new Constants$PlaceholderFailedReason("LOCAL_CACHE_SIZE_ZERO", 1, "local_cache_size_zero");
        LOCAL_CACHE_SIZE_ZERO = constants$PlaceholderFailedReason2;
        Constants$PlaceholderFailedReason constants$PlaceholderFailedReason3 = new Constants$PlaceholderFailedReason("NOT_HIT_LOCAL_CACHE_EXP", 2, "not_hit_local_cache_exp");
        NOT_HIT_LOCAL_CACHE_EXP = constants$PlaceholderFailedReason3;
        Constants$PlaceholderFailedReason constants$PlaceholderFailedReason4 = new Constants$PlaceholderFailedReason("FEED_NO_ENOUGH_COUNT", 3, "feed_no_enough_count");
        FEED_NO_ENOUGH_COUNT = constants$PlaceholderFailedReason4;
        Constants$PlaceholderFailedReason[] constants$PlaceholderFailedReasonArr = {constants$PlaceholderFailedReason, constants$PlaceholderFailedReason2, constants$PlaceholderFailedReason3, constants$PlaceholderFailedReason4};
        $VALUES = constants$PlaceholderFailedReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constants$PlaceholderFailedReasonArr);
    }

    public static Constants$PlaceholderFailedReason valueOf(String str) {
        return (Constants$PlaceholderFailedReason) Enum.valueOf(Constants$PlaceholderFailedReason.class, str);
    }

    public Constants$PlaceholderFailedReason(String str, int i, String str2) {
        this.reason = str2;
    }
}
