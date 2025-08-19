package com.ss.android.ugc.aweme.hotspot.xtab.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class HotSpotChannelLaunchState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HotSpotChannelLaunchState[] $VALUES;
    public static final HotSpotChannelLaunchState CACHE_DATA_BACK;
    public static final HotSpotChannelLaunchState DATA_BACK;
    public static final HotSpotChannelLaunchState DATA_HANDLED;
    public static final HotSpotChannelLaunchState DATA_LOAD;
    public static final HotSpotChannelLaunchState FRAGMENT_CREATE;
    public static final HotSpotChannelLaunchState FRAGMENT_GET;
    public static final HotSpotChannelLaunchState SKY_LIGHT_INIT;
    public static final HotSpotChannelLaunchState SKY_LIGHT_PREFETCH;
    public static final HotSpotChannelLaunchState SKY_LIGHT_RENDER_FINISH;
    public static final HotSpotChannelLaunchState SKY_LIGHT_SHOW;
    public static final HotSpotChannelLaunchState VIDEO_FIRST_FRAME;

    public static EnumEntries<HotSpotChannelLaunchState> getEntries() {
        return $ENTRIES;
    }

    public static HotSpotChannelLaunchState[] values() {
        return (HotSpotChannelLaunchState[]) $VALUES.clone();
    }

    static {
        HotSpotChannelLaunchState hotSpotChannelLaunchState = new HotSpotChannelLaunchState("FRAGMENT_GET", 0);
        FRAGMENT_GET = hotSpotChannelLaunchState;
        HotSpotChannelLaunchState hotSpotChannelLaunchState2 = new HotSpotChannelLaunchState("FRAGMENT_CREATE", 1);
        FRAGMENT_CREATE = hotSpotChannelLaunchState2;
        HotSpotChannelLaunchState hotSpotChannelLaunchState3 = new HotSpotChannelLaunchState("SKY_LIGHT_INIT", 2);
        SKY_LIGHT_INIT = hotSpotChannelLaunchState3;
        HotSpotChannelLaunchState hotSpotChannelLaunchState4 = new HotSpotChannelLaunchState("SKY_LIGHT_PREFETCH", 3);
        SKY_LIGHT_PREFETCH = hotSpotChannelLaunchState4;
        HotSpotChannelLaunchState hotSpotChannelLaunchState5 = new HotSpotChannelLaunchState("CACHE_DATA_BACK", 4);
        CACHE_DATA_BACK = hotSpotChannelLaunchState5;
        HotSpotChannelLaunchState hotSpotChannelLaunchState6 = new HotSpotChannelLaunchState("DATA_LOAD", 5);
        DATA_LOAD = hotSpotChannelLaunchState6;
        HotSpotChannelLaunchState hotSpotChannelLaunchState7 = new HotSpotChannelLaunchState("DATA_BACK", 6);
        DATA_BACK = hotSpotChannelLaunchState7;
        HotSpotChannelLaunchState hotSpotChannelLaunchState8 = new HotSpotChannelLaunchState("DATA_HANDLED", 7);
        DATA_HANDLED = hotSpotChannelLaunchState8;
        HotSpotChannelLaunchState hotSpotChannelLaunchState9 = new HotSpotChannelLaunchState("SKY_LIGHT_RENDER_FINISH", 8);
        SKY_LIGHT_RENDER_FINISH = hotSpotChannelLaunchState9;
        HotSpotChannelLaunchState hotSpotChannelLaunchState10 = new HotSpotChannelLaunchState("SKY_LIGHT_SHOW", 9);
        SKY_LIGHT_SHOW = hotSpotChannelLaunchState10;
        HotSpotChannelLaunchState hotSpotChannelLaunchState11 = new HotSpotChannelLaunchState("VIDEO_FIRST_FRAME", 10);
        VIDEO_FIRST_FRAME = hotSpotChannelLaunchState11;
        HotSpotChannelLaunchState[] hotSpotChannelLaunchStateArr = {hotSpotChannelLaunchState, hotSpotChannelLaunchState2, hotSpotChannelLaunchState3, hotSpotChannelLaunchState4, hotSpotChannelLaunchState5, hotSpotChannelLaunchState6, hotSpotChannelLaunchState7, hotSpotChannelLaunchState8, hotSpotChannelLaunchState9, hotSpotChannelLaunchState10, hotSpotChannelLaunchState11};
        $VALUES = hotSpotChannelLaunchStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hotSpotChannelLaunchStateArr);
    }

    public static HotSpotChannelLaunchState valueOf(String str) {
        return (HotSpotChannelLaunchState) Enum.valueOf(HotSpotChannelLaunchState.class, str);
    }

    public HotSpotChannelLaunchState(String str, int i) {
    }
}
