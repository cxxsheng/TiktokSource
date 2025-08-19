package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class TabLandGuideTriggerEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabLandGuideTriggerEventType[] $VALUES;
    public static final TabLandGuideTriggerEventType ClickBottomBar;
    public static final TabLandGuideTriggerEventType ClickPhotoText;
    public static final TabLandGuideTriggerEventType ClickPoi;
    public static final TabLandGuideTriggerEventType Collect;
    public static final TabLandGuideTriggerEventType Comment;
    public static final TabLandGuideTriggerEventType Digg;
    public static final TabLandGuideTriggerEventType Follow;
    public static final TabLandGuideTriggerEventType Life;
    public static final TabLandGuideTriggerEventType Mall;
    public static final TabLandGuideTriggerEventType None;
    public static final TabLandGuideTriggerEventType PlayDuration;
    public static final TabLandGuideTriggerEventType PlayProgress;
    public static final TabLandGuideTriggerEventType Share;
    public static final TabLandGuideTriggerEventType ShoppingInner;
    public String strType = "";

    public static EnumEntries<TabLandGuideTriggerEventType> getEntries() {
        return $ENTRIES;
    }

    public final String getStrType() {
        return this.strType;
    }

    public static TabLandGuideTriggerEventType[] values() {
        return (TabLandGuideTriggerEventType[]) $VALUES.clone();
    }

    static {
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType = new TabLandGuideTriggerEventType("None", 0);
        None = tabLandGuideTriggerEventType;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType2 = new TabLandGuideTriggerEventType("PlayProgress", 1);
        PlayProgress = tabLandGuideTriggerEventType2;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType3 = new TabLandGuideTriggerEventType("Digg", 2);
        Digg = tabLandGuideTriggerEventType3;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType4 = new TabLandGuideTriggerEventType("Comment", 3);
        Comment = tabLandGuideTriggerEventType4;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType5 = new TabLandGuideTriggerEventType("Collect", 4);
        Collect = tabLandGuideTriggerEventType5;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType6 = new TabLandGuideTriggerEventType("Share", 5);
        Share = tabLandGuideTriggerEventType6;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType7 = new TabLandGuideTriggerEventType("Mall", 6);
        Mall = tabLandGuideTriggerEventType7;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType8 = new TabLandGuideTriggerEventType("ClickPoi", 7);
        ClickPoi = tabLandGuideTriggerEventType8;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType9 = new TabLandGuideTriggerEventType("ShoppingInner", 8);
        ShoppingInner = tabLandGuideTriggerEventType9;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType10 = new TabLandGuideTriggerEventType("Life", 9);
        Life = tabLandGuideTriggerEventType10;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType11 = new TabLandGuideTriggerEventType("ClickPhotoText", 10);
        ClickPhotoText = tabLandGuideTriggerEventType11;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType12 = new TabLandGuideTriggerEventType("PlayDuration", 11);
        PlayDuration = tabLandGuideTriggerEventType12;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType13 = new TabLandGuideTriggerEventType("Follow", 12);
        Follow = tabLandGuideTriggerEventType13;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType14 = new TabLandGuideTriggerEventType("ClickBottomBar", 13);
        ClickBottomBar = tabLandGuideTriggerEventType14;
        TabLandGuideTriggerEventType[] tabLandGuideTriggerEventTypeArr = {tabLandGuideTriggerEventType, tabLandGuideTriggerEventType2, tabLandGuideTriggerEventType3, tabLandGuideTriggerEventType4, tabLandGuideTriggerEventType5, tabLandGuideTriggerEventType6, tabLandGuideTriggerEventType7, tabLandGuideTriggerEventType8, tabLandGuideTriggerEventType9, tabLandGuideTriggerEventType10, tabLandGuideTriggerEventType11, tabLandGuideTriggerEventType12, tabLandGuideTriggerEventType13, tabLandGuideTriggerEventType14};
        $VALUES = tabLandGuideTriggerEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabLandGuideTriggerEventTypeArr);
    }

    public final void setStrType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.strType = str;
    }

    public static TabLandGuideTriggerEventType valueOf(String str) {
        return (TabLandGuideTriggerEventType) Enum.valueOf(TabLandGuideTriggerEventType.class, str);
    }

    public TabLandGuideTriggerEventType(String str, int i) {
    }
}
