package com.ss.android.ugc.aweme.playlet.commonfeed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class PlayletVideoAutoPlayFailDetail {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayletVideoAutoPlayFailDetail[] $VALUES;
    public static final PlayletVideoAutoPlayFailDetail APP_BACKGROUND;
    public static final PlayletVideoAutoPlayFailDetail AWEME_LIST_IS_EMPTY;
    public static final PlayletVideoAutoPlayFailDetail COMMENT_PANEL_SHOWING;
    public static final PlayletVideoAutoPlayFailDetail CURRENT_AWEME_IS_NOT_PAID_WHEN_PRELOAD;
    public static final PlayletVideoAutoPlayFailDetail CURRENT_AWEME_IS_NOT_SERIES_AWEME_WHEN_PRELOAD;
    public static final PlayletVideoAutoPlayFailDetail GET_CURRENT_AWEME_FAILED_WHEN_PRELOAD;
    public static final PlayletVideoAutoPlayFailDetail GET_REMAIN_PLAY_TIME_FAILED_WHEN_PRELOAD;
    public static final PlayletVideoAutoPlayFailDetail GET_SERIES_FLOW_VM_FAILED_WHEN_PRELOAD;
    public static final PlayletVideoAutoPlayFailDetail LONG_PRESS_LAYER_SHOWING;
    public static final PlayletVideoAutoPlayFailDetail MOVIE_ANCHOR_DIALOG_SHOWING;
    public static final PlayletVideoAutoPlayFailDetail NETWORK_UNAVAILABLE;
    public static final PlayletVideoAutoPlayFailDetail NONE;
    public static final PlayletVideoAutoPlayFailDetail NOT_MEET_CONDITION;
    public static final PlayletVideoAutoPlayFailDetail REQUESTING;
    public static final PlayletVideoAutoPlayFailDetail REQUEST_SERIES_FAIL;
    public static final PlayletVideoAutoPlayFailDetail SHARE_PANEL_SHOWING;
    public final String type;

    public static EnumEntries<PlayletVideoAutoPlayFailDetail> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PlayletVideoAutoPlayFailDetail[] values() {
        return (PlayletVideoAutoPlayFailDetail[]) $VALUES.clone();
    }

    static {
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail = new PlayletVideoAutoPlayFailDetail("NONE", 0, "");
        NONE = playletVideoAutoPlayFailDetail;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail2 = new PlayletVideoAutoPlayFailDetail("NOT_MEET_CONDITION", 1, "not meet condition");
        NOT_MEET_CONDITION = playletVideoAutoPlayFailDetail2;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail3 = new PlayletVideoAutoPlayFailDetail("GET_CURRENT_AWEME_FAILED_WHEN_PRELOAD", 2, "preload not execute, get currentAweme failed");
        GET_CURRENT_AWEME_FAILED_WHEN_PRELOAD = playletVideoAutoPlayFailDetail3;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail4 = new PlayletVideoAutoPlayFailDetail("CURRENT_AWEME_IS_NOT_SERIES_AWEME_WHEN_PRELOAD", 3, "preload not execute, currentAweme is not seriesAweme");
        CURRENT_AWEME_IS_NOT_SERIES_AWEME_WHEN_PRELOAD = playletVideoAutoPlayFailDetail4;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail5 = new PlayletVideoAutoPlayFailDetail("GET_SERIES_FLOW_VM_FAILED_WHEN_PRELOAD", 4, "preload not execute, get seriesFlowVM failed");
        GET_SERIES_FLOW_VM_FAILED_WHEN_PRELOAD = playletVideoAutoPlayFailDetail5;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail6 = new PlayletVideoAutoPlayFailDetail("GET_REMAIN_PLAY_TIME_FAILED_WHEN_PRELOAD", 5, "preload not execute, get remainPlayTime failed");
        GET_REMAIN_PLAY_TIME_FAILED_WHEN_PRELOAD = playletVideoAutoPlayFailDetail6;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail7 = new PlayletVideoAutoPlayFailDetail("CURRENT_AWEME_IS_NOT_PAID_WHEN_PRELOAD", 6, "preload not execute, currentAweme is not paid");
        CURRENT_AWEME_IS_NOT_PAID_WHEN_PRELOAD = playletVideoAutoPlayFailDetail7;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail8 = new PlayletVideoAutoPlayFailDetail("APP_BACKGROUND", 7, "app in background");
        APP_BACKGROUND = playletVideoAutoPlayFailDetail8;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail9 = new PlayletVideoAutoPlayFailDetail("SHARE_PANEL_SHOWING", 8, "share panel showing");
        SHARE_PANEL_SHOWING = playletVideoAutoPlayFailDetail9;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail10 = new PlayletVideoAutoPlayFailDetail("COMMENT_PANEL_SHOWING", 9, "comment panel showing");
        COMMENT_PANEL_SHOWING = playletVideoAutoPlayFailDetail10;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail11 = new PlayletVideoAutoPlayFailDetail("LONG_PRESS_LAYER_SHOWING", 10, "long press layer showing");
        LONG_PRESS_LAYER_SHOWING = playletVideoAutoPlayFailDetail11;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail12 = new PlayletVideoAutoPlayFailDetail("MOVIE_ANCHOR_DIALOG_SHOWING", 11, "movie anchor dialog showing");
        MOVIE_ANCHOR_DIALOG_SHOWING = playletVideoAutoPlayFailDetail12;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail13 = new PlayletVideoAutoPlayFailDetail("REQUESTING", 12, "requesting");
        REQUESTING = playletVideoAutoPlayFailDetail13;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail14 = new PlayletVideoAutoPlayFailDetail("AWEME_LIST_IS_EMPTY", 13, "aweme list is empty");
        AWEME_LIST_IS_EMPTY = playletVideoAutoPlayFailDetail14;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail15 = new PlayletVideoAutoPlayFailDetail("REQUEST_SERIES_FAIL", 14, "request series fail");
        REQUEST_SERIES_FAIL = playletVideoAutoPlayFailDetail15;
        PlayletVideoAutoPlayFailDetail playletVideoAutoPlayFailDetail16 = new PlayletVideoAutoPlayFailDetail("NETWORK_UNAVAILABLE", 15, "network unavailable");
        NETWORK_UNAVAILABLE = playletVideoAutoPlayFailDetail16;
        PlayletVideoAutoPlayFailDetail[] playletVideoAutoPlayFailDetailArr = {playletVideoAutoPlayFailDetail, playletVideoAutoPlayFailDetail2, playletVideoAutoPlayFailDetail3, playletVideoAutoPlayFailDetail4, playletVideoAutoPlayFailDetail5, playletVideoAutoPlayFailDetail6, playletVideoAutoPlayFailDetail7, playletVideoAutoPlayFailDetail8, playletVideoAutoPlayFailDetail9, playletVideoAutoPlayFailDetail10, playletVideoAutoPlayFailDetail11, playletVideoAutoPlayFailDetail12, playletVideoAutoPlayFailDetail13, playletVideoAutoPlayFailDetail14, playletVideoAutoPlayFailDetail15, playletVideoAutoPlayFailDetail16};
        $VALUES = playletVideoAutoPlayFailDetailArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playletVideoAutoPlayFailDetailArr);
    }

    public static PlayletVideoAutoPlayFailDetail valueOf(String str) {
        return (PlayletVideoAutoPlayFailDetail) Enum.valueOf(PlayletVideoAutoPlayFailDetail.class, str);
    }

    public PlayletVideoAutoPlayFailDetail(String str, int i, String str2) {
        this.type = str2;
    }
}
