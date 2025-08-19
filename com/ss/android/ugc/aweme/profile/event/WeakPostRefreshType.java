package com.ss.android.ugc.aweme.profile.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class WeakPostRefreshType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WeakPostRefreshType[] $VALUES;
    public static final WeakPostRefreshType JSB_REFRESH;
    public static final WeakPostRefreshType POST_TAB_REFRESH;

    public static EnumEntries<WeakPostRefreshType> getEntries() {
        return $ENTRIES;
    }

    public static WeakPostRefreshType[] values() {
        return (WeakPostRefreshType[]) $VALUES.clone();
    }

    static {
        WeakPostRefreshType weakPostRefreshType = new WeakPostRefreshType("POST_TAB_REFRESH", 0);
        POST_TAB_REFRESH = weakPostRefreshType;
        WeakPostRefreshType weakPostRefreshType2 = new WeakPostRefreshType("JSB_REFRESH", 1);
        JSB_REFRESH = weakPostRefreshType2;
        WeakPostRefreshType[] weakPostRefreshTypeArr = {weakPostRefreshType, weakPostRefreshType2};
        $VALUES = weakPostRefreshTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(weakPostRefreshTypeArr);
    }

    public static WeakPostRefreshType valueOf(String str) {
        return (WeakPostRefreshType) Enum.valueOf(WeakPostRefreshType.class, str);
    }

    public WeakPostRefreshType(String str, int i) {
    }
}
