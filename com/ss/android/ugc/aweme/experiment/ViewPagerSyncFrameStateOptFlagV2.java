package com.ss.android.ugc.aweme.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ViewPagerSyncFrameStateOptFlagV2 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewPagerSyncFrameStateOptFlagV2[] $VALUES;
    public static final ViewPagerSyncFrameStateOptFlagV2 AfterIndexEnable;
    public static final ViewPagerSyncFrameStateOptFlagV2 DrawChildEnable;
    public static final ViewPagerSyncFrameStateOptFlagV2 SimpleVersionEnable;
    public final int value;

    public static EnumEntries<ViewPagerSyncFrameStateOptFlagV2> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ViewPagerSyncFrameStateOptFlagV2[] values() {
        return (ViewPagerSyncFrameStateOptFlagV2[]) $VALUES.clone();
    }

    static {
        ViewPagerSyncFrameStateOptFlagV2 viewPagerSyncFrameStateOptFlagV2 = new ViewPagerSyncFrameStateOptFlagV2("DrawChildEnable", 0, 1);
        DrawChildEnable = viewPagerSyncFrameStateOptFlagV2;
        ViewPagerSyncFrameStateOptFlagV2 viewPagerSyncFrameStateOptFlagV22 = new ViewPagerSyncFrameStateOptFlagV2("AfterIndexEnable", 1, 3);
        AfterIndexEnable = viewPagerSyncFrameStateOptFlagV22;
        ViewPagerSyncFrameStateOptFlagV2 viewPagerSyncFrameStateOptFlagV23 = new ViewPagerSyncFrameStateOptFlagV2("SimpleVersionEnable", 2, 5);
        SimpleVersionEnable = viewPagerSyncFrameStateOptFlagV23;
        ViewPagerSyncFrameStateOptFlagV2[] viewPagerSyncFrameStateOptFlagV2Arr = {viewPagerSyncFrameStateOptFlagV2, viewPagerSyncFrameStateOptFlagV22, viewPagerSyncFrameStateOptFlagV23};
        $VALUES = viewPagerSyncFrameStateOptFlagV2Arr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewPagerSyncFrameStateOptFlagV2Arr);
    }

    public static ViewPagerSyncFrameStateOptFlagV2 valueOf(String str) {
        return (ViewPagerSyncFrameStateOptFlagV2) Enum.valueOf(ViewPagerSyncFrameStateOptFlagV2.class, str);
    }

    public ViewPagerSyncFrameStateOptFlagV2(String str, int i, int i2) {
        this.value = i2;
    }
}
