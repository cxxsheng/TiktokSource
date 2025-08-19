package com.bytedance.android.shopping.store.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SwitchLiveTabSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchLiveTabSource[] $VALUES;
    public static final SwitchLiveTabSource CLICK_FLOAT_LIVE;
    public static final SwitchLiveTabSource CLICK_LIVE_CARD;
    public static final SwitchLiveTabSource CLICK_LIVE_PREVIEW;
    public static final SwitchLiveTabSource CLICK_TAB;
    public final String method;

    public static EnumEntries<SwitchLiveTabSource> getEntries() {
        return $ENTRIES;
    }

    public final String getMethod() {
        return this.method;
    }

    public static SwitchLiveTabSource[] values() {
        return (SwitchLiveTabSource[]) $VALUES.clone();
    }

    static {
        SwitchLiveTabSource switchLiveTabSource = new SwitchLiveTabSource("CLICK_TAB", 0, "shop_live_tab");
        CLICK_TAB = switchLiveTabSource;
        SwitchLiveTabSource switchLiveTabSource2 = new SwitchLiveTabSource("CLICK_FLOAT_LIVE", 1, "shop_mini_window");
        CLICK_FLOAT_LIVE = switchLiveTabSource2;
        SwitchLiveTabSource switchLiveTabSource3 = new SwitchLiveTabSource("CLICK_LIVE_PREVIEW", 2, "shop_live_cell");
        CLICK_LIVE_PREVIEW = switchLiveTabSource3;
        SwitchLiveTabSource switchLiveTabSource4 = new SwitchLiveTabSource("CLICK_LIVE_CARD", 3, "shop_live_cell_card");
        CLICK_LIVE_CARD = switchLiveTabSource4;
        SwitchLiveTabSource[] switchLiveTabSourceArr = {switchLiveTabSource, switchLiveTabSource2, switchLiveTabSource3, switchLiveTabSource4};
        $VALUES = switchLiveTabSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchLiveTabSourceArr);
    }

    public static SwitchLiveTabSource valueOf(String str) {
        return (SwitchLiveTabSource) Enum.valueOf(SwitchLiveTabSource.class, str);
    }

    public SwitchLiveTabSource(String str, int i, String str2) {
        this.method = str2;
    }
}
