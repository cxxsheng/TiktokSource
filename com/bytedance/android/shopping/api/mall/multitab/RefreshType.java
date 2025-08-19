package com.bytedance.android.shopping.api.mall.multitab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class RefreshType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshType[] $VALUES;
    public static final RefreshType BOTTOM_TAP;
    public static final RefreshType CHANNEL_FORCE_REFRESH;
    public static final RefreshType CHANNEL_RETRY;
    public static final RefreshType PULL;
    public final String value;

    public static EnumEntries<RefreshType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RefreshType[] values() {
        return (RefreshType[]) $VALUES.clone();
    }

    static {
        RefreshType refreshType = new RefreshType("PULL", 0, "pull");
        PULL = refreshType;
        RefreshType refreshType2 = new RefreshType("BOTTOM_TAP", 1, "bottom_tap");
        BOTTOM_TAP = refreshType2;
        RefreshType refreshType3 = new RefreshType("CHANNEL_RETRY", 2, "channel_retry");
        CHANNEL_RETRY = refreshType3;
        RefreshType refreshType4 = new RefreshType("CHANNEL_FORCE_REFRESH", 3, "channel_force_refresh");
        CHANNEL_FORCE_REFRESH = refreshType4;
        RefreshType[] refreshTypeArr = {refreshType, refreshType2, refreshType3, refreshType4};
        $VALUES = refreshTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshTypeArr);
    }

    public static RefreshType valueOf(String str) {
        return (RefreshType) Enum.valueOf(RefreshType.class, str);
    }

    public RefreshType(String str, int i, String str2) {
        this.value = str2;
    }
}
