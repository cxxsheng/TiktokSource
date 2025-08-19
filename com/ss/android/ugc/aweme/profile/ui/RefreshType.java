package com.ss.android.ugc.aweme.profile.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RefreshType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshType[] $VALUES;
    public static final RefreshType AFTER_PUBLISH;
    public static final RefreshType AFTER_SHOW;
    public static final RefreshType NONE;

    public static EnumEntries<RefreshType> getEntries() {
        return $ENTRIES;
    }

    public static RefreshType[] values() {
        return (RefreshType[]) $VALUES.clone();
    }

    static {
        RefreshType refreshType = new RefreshType("AFTER_PUBLISH", 0);
        AFTER_PUBLISH = refreshType;
        RefreshType refreshType2 = new RefreshType("AFTER_SHOW", 1);
        AFTER_SHOW = refreshType2;
        RefreshType refreshType3 = new RefreshType("NONE", 2);
        NONE = refreshType3;
        RefreshType[] refreshTypeArr = {refreshType, refreshType2, refreshType3};
        $VALUES = refreshTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshTypeArr);
    }

    public static RefreshType valueOf(String str) {
        return (RefreshType) Enum.valueOf(RefreshType.class, str);
    }

    public RefreshType(String str, int i) {
    }
}
