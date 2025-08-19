package com.ss.android.ugc.aweme.homepage.api.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class MainPageMobEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MainPageMobEvent[] $VALUES;
    public static final MainPageMobEvent EVENT_ENTER_HOMEPAGE_TAB;
    public static final MainPageMobEvent EVENT_HOMEPAGE_TAB_STAY_TIME;

    public static EnumEntries<MainPageMobEvent> getEntries() {
        return $ENTRIES;
    }

    public static MainPageMobEvent[] values() {
        return (MainPageMobEvent[]) $VALUES.clone();
    }

    static {
        MainPageMobEvent mainPageMobEvent = new MainPageMobEvent("EVENT_ENTER_HOMEPAGE_TAB", 0);
        EVENT_ENTER_HOMEPAGE_TAB = mainPageMobEvent;
        MainPageMobEvent mainPageMobEvent2 = new MainPageMobEvent("EVENT_HOMEPAGE_TAB_STAY_TIME", 1);
        EVENT_HOMEPAGE_TAB_STAY_TIME = mainPageMobEvent2;
        MainPageMobEvent[] mainPageMobEventArr = {mainPageMobEvent, mainPageMobEvent2};
        $VALUES = mainPageMobEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mainPageMobEventArr);
    }

    public static MainPageMobEvent valueOf(String str) {
        return (MainPageMobEvent) Enum.valueOf(MainPageMobEvent.class, str);
    }

    public MainPageMobEvent(String str, int i) {
    }
}
