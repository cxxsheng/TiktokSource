package com.ss.android.ugc.aweme.hotspot.xtab.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class RefreshType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshType[] $VALUES;
    public static final RefreshType ENTER_REFRESH;
    public static final RefreshType HAND_REFRESH;
    public static final RefreshType LOAD_MORE;
    public final String type;

    public static EnumEntries<RefreshType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static RefreshType[] values() {
        return (RefreshType[]) $VALUES.clone();
    }

    static {
        RefreshType refreshType = new RefreshType("ENTER_REFRESH", 0, "enter_auto_refresh");
        ENTER_REFRESH = refreshType;
        RefreshType refreshType2 = new RefreshType("HAND_REFRESH", 1, "user_hand_refresh");
        HAND_REFRESH = refreshType2;
        RefreshType refreshType3 = new RefreshType("LOAD_MORE", 2, "down_auto_refresh");
        LOAD_MORE = refreshType3;
        RefreshType[] refreshTypeArr = {refreshType, refreshType2, refreshType3};
        $VALUES = refreshTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshTypeArr);
    }

    public static RefreshType valueOf(String str) {
        return (RefreshType) Enum.valueOf(RefreshType.class, str);
    }

    public RefreshType(String str, int i, String str2) {
        this.type = str2;
    }
}
