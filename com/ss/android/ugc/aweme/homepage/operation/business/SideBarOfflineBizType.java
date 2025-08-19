package com.ss.android.ugc.aweme.homepage.operation.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SideBarOfflineBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SideBarOfflineBizType[] $VALUES;
    public static final SideBarOfflineBizType ENTRANCE;
    public static final SideBarOfflineBizType LOTTIE;

    public static EnumEntries<SideBarOfflineBizType> getEntries() {
        return $ENTRIES;
    }

    public static SideBarOfflineBizType[] values() {
        return (SideBarOfflineBizType[]) $VALUES.clone();
    }

    static {
        SideBarOfflineBizType sideBarOfflineBizType = new SideBarOfflineBizType("ENTRANCE", 0);
        ENTRANCE = sideBarOfflineBizType;
        SideBarOfflineBizType sideBarOfflineBizType2 = new SideBarOfflineBizType("LOTTIE", 1);
        LOTTIE = sideBarOfflineBizType2;
        SideBarOfflineBizType[] sideBarOfflineBizTypeArr = {sideBarOfflineBizType, sideBarOfflineBizType2};
        $VALUES = sideBarOfflineBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sideBarOfflineBizTypeArr);
    }

    public static SideBarOfflineBizType valueOf(String str) {
        return (SideBarOfflineBizType) Enum.valueOf(SideBarOfflineBizType.class, str);
    }

    public SideBarOfflineBizType(String str, int i) {
    }
}
