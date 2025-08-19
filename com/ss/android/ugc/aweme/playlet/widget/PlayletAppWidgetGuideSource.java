package com.ss.android.ugc.aweme.playlet.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class PlayletAppWidgetGuideSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayletAppWidgetGuideSource[] $VALUES;
    public static final PlayletAppWidgetGuideSource ENTER_PAGE_WITH_UNLOCK_FEED_ADS;
    public static final PlayletAppWidgetGuideSource HOMEPAGE_PLAYLET_TAB_VV_EXCEEDS_X;
    public static final PlayletAppWidgetGuideSource LEAVE_PLAYLET_PAGE;
    public static final PlayletAppWidgetGuideSource PLAYLET_SERIES_STAY_TIME_ENOUGH_WHEN_PLAY_COMPLETED;
    public final String value;

    public static EnumEntries<PlayletAppWidgetGuideSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PlayletAppWidgetGuideSource[] values() {
        return (PlayletAppWidgetGuideSource[]) $VALUES.clone();
    }

    static {
        PlayletAppWidgetGuideSource playletAppWidgetGuideSource = new PlayletAppWidgetGuideSource("PLAYLET_SERIES_STAY_TIME_ENOUGH_WHEN_PLAY_COMPLETED", 0, "playlet_series_stay_time_enough_when_play_completed");
        PLAYLET_SERIES_STAY_TIME_ENOUGH_WHEN_PLAY_COMPLETED = playletAppWidgetGuideSource;
        PlayletAppWidgetGuideSource playletAppWidgetGuideSource2 = new PlayletAppWidgetGuideSource("LEAVE_PLAYLET_PAGE", 1, "leave_playlet_page");
        LEAVE_PLAYLET_PAGE = playletAppWidgetGuideSource2;
        PlayletAppWidgetGuideSource playletAppWidgetGuideSource3 = new PlayletAppWidgetGuideSource("HOMEPAGE_PLAYLET_TAB_VV_EXCEEDS_X", 2, "homepage_playlet_tab_vv_exceed_x");
        HOMEPAGE_PLAYLET_TAB_VV_EXCEEDS_X = playletAppWidgetGuideSource3;
        PlayletAppWidgetGuideSource playletAppWidgetGuideSource4 = new PlayletAppWidgetGuideSource("ENTER_PAGE_WITH_UNLOCK_FEED_ADS", 3, "enter_page_with_unlock_feed_ads");
        ENTER_PAGE_WITH_UNLOCK_FEED_ADS = playletAppWidgetGuideSource4;
        PlayletAppWidgetGuideSource[] playletAppWidgetGuideSourceArr = {playletAppWidgetGuideSource, playletAppWidgetGuideSource2, playletAppWidgetGuideSource3, playletAppWidgetGuideSource4};
        $VALUES = playletAppWidgetGuideSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playletAppWidgetGuideSourceArr);
    }

    public static PlayletAppWidgetGuideSource valueOf(String str) {
        return (PlayletAppWidgetGuideSource) Enum.valueOf(PlayletAppWidgetGuideSource.class, str);
    }

    public PlayletAppWidgetGuideSource(String str, int i, String str2) {
        this.value = str2;
    }
}
