package com.ss.android.ugc.aweme.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class ViewPagerSyncFrameStateOptFlag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewPagerSyncFrameStateOptFlag[] $VALUES;
    public static final ViewPagerSyncFrameStateOptFlag DmtEnable;
    public static final ViewPagerSyncFrameStateOptFlag Enable;
    public static final ViewPagerSyncFrameStateOptFlag InflateReplace;
    public static final ViewPagerSyncFrameStateOptFlag ReflectChangeVisible;
    public static final ViewPagerSyncFrameStateOptFlag VerticalEnable;
    public static final ViewPagerSyncFrameStateOptFlag VisibleFlag;
    public final int value;

    public static EnumEntries<ViewPagerSyncFrameStateOptFlag> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ViewPagerSyncFrameStateOptFlag[] values() {
        return (ViewPagerSyncFrameStateOptFlag[]) $VALUES.clone();
    }

    static {
        ViewPagerSyncFrameStateOptFlag viewPagerSyncFrameStateOptFlag = new ViewPagerSyncFrameStateOptFlag("Enable", 0, 1);
        Enable = viewPagerSyncFrameStateOptFlag;
        ViewPagerSyncFrameStateOptFlag viewPagerSyncFrameStateOptFlag2 = new ViewPagerSyncFrameStateOptFlag("InflateReplace", 1, 3);
        InflateReplace = viewPagerSyncFrameStateOptFlag2;
        ViewPagerSyncFrameStateOptFlag viewPagerSyncFrameStateOptFlag3 = new ViewPagerSyncFrameStateOptFlag("VisibleFlag", 2, 5);
        VisibleFlag = viewPagerSyncFrameStateOptFlag3;
        ViewPagerSyncFrameStateOptFlag viewPagerSyncFrameStateOptFlag4 = new ViewPagerSyncFrameStateOptFlag("ReflectChangeVisible", 3, 9);
        ReflectChangeVisible = viewPagerSyncFrameStateOptFlag4;
        ViewPagerSyncFrameStateOptFlag viewPagerSyncFrameStateOptFlag5 = new ViewPagerSyncFrameStateOptFlag("DmtEnable", 4, 1048577);
        DmtEnable = viewPagerSyncFrameStateOptFlag5;
        ViewPagerSyncFrameStateOptFlag viewPagerSyncFrameStateOptFlag6 = new ViewPagerSyncFrameStateOptFlag("VerticalEnable", 5, 2097153);
        VerticalEnable = viewPagerSyncFrameStateOptFlag6;
        ViewPagerSyncFrameStateOptFlag[] viewPagerSyncFrameStateOptFlagArr = {viewPagerSyncFrameStateOptFlag, viewPagerSyncFrameStateOptFlag2, viewPagerSyncFrameStateOptFlag3, viewPagerSyncFrameStateOptFlag4, viewPagerSyncFrameStateOptFlag5, viewPagerSyncFrameStateOptFlag6};
        $VALUES = viewPagerSyncFrameStateOptFlagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewPagerSyncFrameStateOptFlagArr);
    }

    public static ViewPagerSyncFrameStateOptFlag valueOf(String str) {
        return (ViewPagerSyncFrameStateOptFlag) Enum.valueOf(ViewPagerSyncFrameStateOptFlag.class, str);
    }

    public ViewPagerSyncFrameStateOptFlag(String str, int i, int i2) {
        this.value = i2;
    }
}
