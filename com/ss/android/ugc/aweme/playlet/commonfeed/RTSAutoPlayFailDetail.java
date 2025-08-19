package com.ss.android.ugc.aweme.playlet.commonfeed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class RTSAutoPlayFailDetail {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RTSAutoPlayFailDetail[] $VALUES;
    public static final RTSAutoPlayFailDetail APP_BACKGROUND;
    public static final RTSAutoPlayFailDetail AWEME_LIST_IS_EMPTY;
    public static final RTSAutoPlayFailDetail COMMENT_PANEL_SHOWING;
    public static final RTSAutoPlayFailDetail CURRENT_AWEME_IS_NOT_PAID_WHEN_PRELOAD;
    public static final RTSAutoPlayFailDetail CURRENT_AWEME_IS_NOT_SERIES_AWEME_WHEN_PRELOAD;
    public static final RTSAutoPlayFailDetail GET_CURRENT_AWEME_FAILED_WHEN_PRELOAD;
    public static final RTSAutoPlayFailDetail GET_REMAIN_PLAY_TIME_FAILED_WHEN_PRELOAD;
    public static final RTSAutoPlayFailDetail GET_SERIES_FLOW_VM_FAILED_WHEN_PRELOAD;
    public static final RTSAutoPlayFailDetail LONG_PRESS_LAYER_SHOWING;
    public static final RTSAutoPlayFailDetail MOVIE_ANCHOR_DIALOG_SHOWING;
    public static final RTSAutoPlayFailDetail NETWORK_UNAVAILABLE;
    public static final RTSAutoPlayFailDetail NONE;
    public static final RTSAutoPlayFailDetail NOT_MEET_CONDITION;
    public static final RTSAutoPlayFailDetail REQUESTING;
    public static final RTSAutoPlayFailDetail REQUEST_SERIES_FAIL;
    public static final RTSAutoPlayFailDetail SHARE_PANEL_SHOWING;
    public final String value;

    public static EnumEntries<RTSAutoPlayFailDetail> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RTSAutoPlayFailDetail[] values() {
        return (RTSAutoPlayFailDetail[]) $VALUES.clone();
    }

    static {
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail = new RTSAutoPlayFailDetail("NONE", 0, "");
        NONE = rTSAutoPlayFailDetail;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail2 = new RTSAutoPlayFailDetail("NOT_MEET_CONDITION", 1, "not meet condition");
        NOT_MEET_CONDITION = rTSAutoPlayFailDetail2;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail3 = new RTSAutoPlayFailDetail("GET_CURRENT_AWEME_FAILED_WHEN_PRELOAD", 2, "preload not execute, get currentAweme failed");
        GET_CURRENT_AWEME_FAILED_WHEN_PRELOAD = rTSAutoPlayFailDetail3;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail4 = new RTSAutoPlayFailDetail("CURRENT_AWEME_IS_NOT_SERIES_AWEME_WHEN_PRELOAD", 3, "preload not execute, currentAweme is not seriesAweme");
        CURRENT_AWEME_IS_NOT_SERIES_AWEME_WHEN_PRELOAD = rTSAutoPlayFailDetail4;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail5 = new RTSAutoPlayFailDetail("GET_SERIES_FLOW_VM_FAILED_WHEN_PRELOAD", 4, "preload not execute, get seriesFlowVM failed");
        GET_SERIES_FLOW_VM_FAILED_WHEN_PRELOAD = rTSAutoPlayFailDetail5;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail6 = new RTSAutoPlayFailDetail("GET_REMAIN_PLAY_TIME_FAILED_WHEN_PRELOAD", 5, "preload not execute, get remainPlayTime failed");
        GET_REMAIN_PLAY_TIME_FAILED_WHEN_PRELOAD = rTSAutoPlayFailDetail6;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail7 = new RTSAutoPlayFailDetail("CURRENT_AWEME_IS_NOT_PAID_WHEN_PRELOAD", 6, "preload not execute, currentAweme is not paid");
        CURRENT_AWEME_IS_NOT_PAID_WHEN_PRELOAD = rTSAutoPlayFailDetail7;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail8 = new RTSAutoPlayFailDetail("APP_BACKGROUND", 7, "app in background");
        APP_BACKGROUND = rTSAutoPlayFailDetail8;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail9 = new RTSAutoPlayFailDetail("SHARE_PANEL_SHOWING", 8, "share panel showing");
        SHARE_PANEL_SHOWING = rTSAutoPlayFailDetail9;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail10 = new RTSAutoPlayFailDetail("COMMENT_PANEL_SHOWING", 9, "comment panel showing");
        COMMENT_PANEL_SHOWING = rTSAutoPlayFailDetail10;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail11 = new RTSAutoPlayFailDetail("LONG_PRESS_LAYER_SHOWING", 10, "long press layer showing");
        LONG_PRESS_LAYER_SHOWING = rTSAutoPlayFailDetail11;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail12 = new RTSAutoPlayFailDetail("MOVIE_ANCHOR_DIALOG_SHOWING", 11, "movie anchor dialog showing");
        MOVIE_ANCHOR_DIALOG_SHOWING = rTSAutoPlayFailDetail12;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail13 = new RTSAutoPlayFailDetail("REQUESTING", 12, "requesting");
        REQUESTING = rTSAutoPlayFailDetail13;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail14 = new RTSAutoPlayFailDetail("AWEME_LIST_IS_EMPTY", 13, "aweme list is empty");
        AWEME_LIST_IS_EMPTY = rTSAutoPlayFailDetail14;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail15 = new RTSAutoPlayFailDetail("REQUEST_SERIES_FAIL", 14, "request series fail");
        REQUEST_SERIES_FAIL = rTSAutoPlayFailDetail15;
        RTSAutoPlayFailDetail rTSAutoPlayFailDetail16 = new RTSAutoPlayFailDetail("NETWORK_UNAVAILABLE", 15, "network unavailable");
        NETWORK_UNAVAILABLE = rTSAutoPlayFailDetail16;
        RTSAutoPlayFailDetail[] rTSAutoPlayFailDetailArr = {rTSAutoPlayFailDetail, rTSAutoPlayFailDetail2, rTSAutoPlayFailDetail3, rTSAutoPlayFailDetail4, rTSAutoPlayFailDetail5, rTSAutoPlayFailDetail6, rTSAutoPlayFailDetail7, rTSAutoPlayFailDetail8, rTSAutoPlayFailDetail9, rTSAutoPlayFailDetail10, rTSAutoPlayFailDetail11, rTSAutoPlayFailDetail12, rTSAutoPlayFailDetail13, rTSAutoPlayFailDetail14, rTSAutoPlayFailDetail15, rTSAutoPlayFailDetail16};
        $VALUES = rTSAutoPlayFailDetailArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rTSAutoPlayFailDetailArr);
    }

    public static RTSAutoPlayFailDetail valueOf(String str) {
        return (RTSAutoPlayFailDetail) Enum.valueOf(RTSAutoPlayFailDetail.class, str);
    }

    public RTSAutoPlayFailDetail(String str, int i, String str2) {
        this.value = str2;
    }
}
