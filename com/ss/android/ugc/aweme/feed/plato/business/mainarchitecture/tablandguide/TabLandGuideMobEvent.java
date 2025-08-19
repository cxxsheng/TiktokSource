package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class TabLandGuideMobEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabLandGuideMobEvent[] $VALUES;
    public static final TabLandGuideMobEvent CleanMode;
    public static final TabLandGuideMobEvent Click;
    public static final TabLandGuideMobEvent Show;
    public final String value;

    public static EnumEntries<TabLandGuideMobEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TabLandGuideMobEvent[] values() {
        return (TabLandGuideMobEvent[]) $VALUES.clone();
    }

    static {
        TabLandGuideMobEvent tabLandGuideMobEvent = new TabLandGuideMobEvent("Show", 0, "trans_tap_show");
        Show = tabLandGuideMobEvent;
        TabLandGuideMobEvent tabLandGuideMobEvent2 = new TabLandGuideMobEvent("Click", 1, "trans_tap_click");
        Click = tabLandGuideMobEvent2;
        TabLandGuideMobEvent tabLandGuideMobEvent3 = new TabLandGuideMobEvent("CleanMode", 2, "tabland_guide_cleanmode");
        CleanMode = tabLandGuideMobEvent3;
        TabLandGuideMobEvent[] tabLandGuideMobEventArr = {tabLandGuideMobEvent, tabLandGuideMobEvent2, tabLandGuideMobEvent3};
        $VALUES = tabLandGuideMobEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabLandGuideMobEventArr);
    }

    public static TabLandGuideMobEvent valueOf(String str) {
        return (TabLandGuideMobEvent) Enum.valueOf(TabLandGuideMobEvent.class, str);
    }

    public TabLandGuideMobEvent(String str, int i, String str2) {
        this.value = str2;
    }
}
