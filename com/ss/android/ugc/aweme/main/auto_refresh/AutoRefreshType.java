package com.ss.android.ugc.aweme.main.auto_refresh;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class AutoRefreshType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoRefreshType[] $VALUES;
    public static final AutoRefreshType NONE;
    public static final AutoRefreshType TAB_FAMILIAR;
    public static final AutoRefreshType TAB_FOLLOW;
    public static final AutoRefreshType TAB_NEARBY;
    public static final AutoRefreshType TAB_RECOMMEND;

    public static EnumEntries<AutoRefreshType> getEntries() {
        return $ENTRIES;
    }

    public static AutoRefreshType[] values() {
        return (AutoRefreshType[]) $VALUES.clone();
    }

    static {
        AutoRefreshType autoRefreshType = new AutoRefreshType("TAB_FOLLOW", 0);
        TAB_FOLLOW = autoRefreshType;
        AutoRefreshType autoRefreshType2 = new AutoRefreshType("TAB_NEARBY", 1);
        TAB_NEARBY = autoRefreshType2;
        AutoRefreshType autoRefreshType3 = new AutoRefreshType("TAB_RECOMMEND", 2);
        TAB_RECOMMEND = autoRefreshType3;
        AutoRefreshType autoRefreshType4 = new AutoRefreshType("TAB_FAMILIAR", 3);
        TAB_FAMILIAR = autoRefreshType4;
        AutoRefreshType autoRefreshType5 = new AutoRefreshType("NONE", 4);
        NONE = autoRefreshType5;
        AutoRefreshType[] autoRefreshTypeArr = {autoRefreshType, autoRefreshType2, autoRefreshType3, autoRefreshType4, autoRefreshType5};
        $VALUES = autoRefreshTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoRefreshTypeArr);
    }

    public static AutoRefreshType valueOf(String str) {
        return (AutoRefreshType) Enum.valueOf(AutoRefreshType.class, str);
    }

    public AutoRefreshType(String str, int i) {
    }
}
