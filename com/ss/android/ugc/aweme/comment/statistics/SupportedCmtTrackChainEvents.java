package com.ss.android.ugc.aweme.comment.statistics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class SupportedCmtTrackChainEvents {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SupportedCmtTrackChainEvents[] $VALUES;
    public static final SupportedCmtTrackChainEvents ADD_COMMENT_AT;
    public static final SupportedCmtTrackChainEvents CANCEL_DISLIKE_COMMENT;
    public static final SupportedCmtTrackChainEvents CANCEL_LIKE_COMMENT;
    public static final SupportedCmtTrackChainEvents CHANGE_COMMENT_PANEL;
    public static final SupportedCmtTrackChainEvents CLICK_COMMENT_BUTTON;
    public static final SupportedCmtTrackChainEvents CLICK_PIC_COMMENT;
    public static final SupportedCmtTrackChainEvents CLICK_REPLY_ICON;
    public static final SupportedCmtTrackChainEvents CLICK_REPORT;
    public static final SupportedCmtTrackChainEvents CLOSE_COMMENT;
    public static final SupportedCmtTrackChainEvents CLOSE_TEXT;
    public static final SupportedCmtTrackChainEvents CMT_EMOJI_BUTTON_CLICK;
    public static final SupportedCmtTrackChainEvents CMT_MENTION_BUTTON_CLICK;
    public static final SupportedCmtTrackChainEvents CMT_PIC_BUTTON_CLICK;
    public static final SupportedCmtTrackChainEvents CMT_PLUS_BOARD_SHOW;
    public static final SupportedCmtTrackChainEvents CMT_PLUS_BUTTON_CLICK;
    public static final SupportedCmtTrackChainEvents CMT_PLUS_FEATURE_CLICK;
    public static final SupportedCmtTrackChainEvents CMT_PLUS_FEATURE_SHOW;
    public static final SupportedCmtTrackChainEvents COMMENT_ACTION;
    public static final SupportedCmtTrackChainEvents COMMENT_AT_SHOW;
    public static final SupportedCmtTrackChainEvents COMMENT_DURATION;
    public static final SupportedCmtTrackChainEvents COPY_COMMENT;
    public static final SupportedCmtTrackChainEvents DELETE_COMMENT;
    public static final SupportedCmtTrackChainEvents DISLIKE_COMMENT;
    public static final SupportedCmtTrackChainEvents EMOJI_CLICK;
    public static final SupportedCmtTrackChainEvents ENTER_PERSONAL_DETAIL;
    public static final SupportedCmtTrackChainEvents ENTER_TEXT;
    public static final SupportedCmtTrackChainEvents EXIT_CMT_PIC_INFLOW;
    public static final SupportedCmtTrackChainEvents GENERAL_EMOJI_CLICK;
    public static final SupportedCmtTrackChainEvents HIDE_ALL_REPLY;
    public static final SupportedCmtTrackChainEvents LIKE_COMMENT;
    public static final SupportedCmtTrackChainEvents POST_COMMENT;
    public static final SupportedCmtTrackChainEvents POST_COMMENT_FINISH;
    public static final SupportedCmtTrackChainEvents REPORT_COMMENT;
    public static final SupportedCmtTrackChainEvents SEARCH_COMMENT;
    public static final SupportedCmtTrackChainEvents SEARCH_COMMENT_AT;
    public static final SupportedCmtTrackChainEvents SHARE_COMMENT;
    public static final SupportedCmtTrackChainEvents SHOW_COMMENT_EMOJI;
    public static final SupportedCmtTrackChainEvents SHOW_EMOJI_BOARD;
    public static final SupportedCmtTrackChainEvents SHOW_MORE_REPLY;
    public static final SupportedCmtTrackChainEvents TAP_COMMENT;
    public static final SupportedCmtTrackChainEvents TRENDING_SHOW;
    public static final SupportedCmtTrackChainEvents TRENDING_WORDS_CLICK;
    public static final SupportedCmtTrackChainEvents TRENDING_WORDS_SHOW;
    public static final SupportedCmtTrackChainEvents UNLOGIN_CANCEL_DISLIKE_COMMENT;
    public static final SupportedCmtTrackChainEvents UNLOGIN_CANCEL_LIKE_COMMENT;
    public static final SupportedCmtTrackChainEvents UNLOGIN_DISLIKE_COMMENT;
    public static final SupportedCmtTrackChainEvents UNLOGIN_LIKE_COMMENT;
    public static final SupportedCmtTrackChainEvents VIDEO_REPLY;
    public final String eventName;

    public static EnumEntries<SupportedCmtTrackChainEvents> getEntries() {
        return $ENTRIES;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public static SupportedCmtTrackChainEvents[] values() {
        return (SupportedCmtTrackChainEvents[]) $VALUES.clone();
    }

    static {
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents = new SupportedCmtTrackChainEvents("POST_COMMENT", 0, "post_comment");
        POST_COMMENT = supportedCmtTrackChainEvents;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents2 = new SupportedCmtTrackChainEvents("POST_COMMENT_FINISH", 1, "post_comment_finish");
        POST_COMMENT_FINISH = supportedCmtTrackChainEvents2;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents3 = new SupportedCmtTrackChainEvents("ENTER_TEXT", 2, "enter_text");
        ENTER_TEXT = supportedCmtTrackChainEvents3;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents4 = new SupportedCmtTrackChainEvents("CMT_PLUS_FEATURE_CLICK", 3, "cmt_plus_feature_click");
        CMT_PLUS_FEATURE_CLICK = supportedCmtTrackChainEvents4;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents5 = new SupportedCmtTrackChainEvents("CMT_PLUS_FEATURE_SHOW", 4, "cmt_plus_feature_show");
        CMT_PLUS_FEATURE_SHOW = supportedCmtTrackChainEvents5;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents6 = new SupportedCmtTrackChainEvents("CMT_PLUS_BUTTON_CLICK", 5, "cmt_plus_button_click");
        CMT_PLUS_BUTTON_CLICK = supportedCmtTrackChainEvents6;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents7 = new SupportedCmtTrackChainEvents("CMT_PLUS_BOARD_SHOW", 6, "cmt_plus_board_show");
        CMT_PLUS_BOARD_SHOW = supportedCmtTrackChainEvents7;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents8 = new SupportedCmtTrackChainEvents("SHOW_COMMENT_EMOJI", 7, "show_comment_emoji");
        SHOW_COMMENT_EMOJI = supportedCmtTrackChainEvents8;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents9 = new SupportedCmtTrackChainEvents("EMOJI_CLICK", 8, "emoji_click");
        EMOJI_CLICK = supportedCmtTrackChainEvents9;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents10 = new SupportedCmtTrackChainEvents("SHOW_EMOJI_BOARD", 9, "show_emoji_board");
        SHOW_EMOJI_BOARD = supportedCmtTrackChainEvents10;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents11 = new SupportedCmtTrackChainEvents("ADD_COMMENT_AT", 10, "add_comment_at");
        ADD_COMMENT_AT = supportedCmtTrackChainEvents11;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents12 = new SupportedCmtTrackChainEvents("COMMENT_AT_SHOW", 11, "comment_at_show");
        COMMENT_AT_SHOW = supportedCmtTrackChainEvents12;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents13 = new SupportedCmtTrackChainEvents("SEARCH_COMMENT_AT", 12, "search_comment_at");
        SEARCH_COMMENT_AT = supportedCmtTrackChainEvents13;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents14 = new SupportedCmtTrackChainEvents("LIKE_COMMENT", 13, "like_comment");
        LIKE_COMMENT = supportedCmtTrackChainEvents14;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents15 = new SupportedCmtTrackChainEvents("UNLOGIN_LIKE_COMMENT", 14, "unlogin_like_comment");
        UNLOGIN_LIKE_COMMENT = supportedCmtTrackChainEvents15;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents16 = new SupportedCmtTrackChainEvents("CANCEL_LIKE_COMMENT", 15, "cancel_like_comment");
        CANCEL_LIKE_COMMENT = supportedCmtTrackChainEvents16;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents17 = new SupportedCmtTrackChainEvents("UNLOGIN_CANCEL_LIKE_COMMENT", 16, "unlogin_cancel_like_comment");
        UNLOGIN_CANCEL_LIKE_COMMENT = supportedCmtTrackChainEvents17;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents18 = new SupportedCmtTrackChainEvents("DISLIKE_COMMENT", 17, "dislike_comment");
        DISLIKE_COMMENT = supportedCmtTrackChainEvents18;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents19 = new SupportedCmtTrackChainEvents("UNLOGIN_DISLIKE_COMMENT", 18, "unlogin_dislike_comment");
        UNLOGIN_DISLIKE_COMMENT = supportedCmtTrackChainEvents19;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents20 = new SupportedCmtTrackChainEvents("COPY_COMMENT", 19, "copy_comment");
        COPY_COMMENT = supportedCmtTrackChainEvents20;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents21 = new SupportedCmtTrackChainEvents("REPORT_COMMENT", 20, "report_comment");
        REPORT_COMMENT = supportedCmtTrackChainEvents21;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents22 = new SupportedCmtTrackChainEvents("SEARCH_COMMENT", 21, "search_comment");
        SEARCH_COMMENT = supportedCmtTrackChainEvents22;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents23 = new SupportedCmtTrackChainEvents("CLICK_COMMENT_BUTTON", 22, "click_comment_button");
        CLICK_COMMENT_BUTTON = supportedCmtTrackChainEvents23;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents24 = new SupportedCmtTrackChainEvents("CLOSE_COMMENT", 23, "close_comment");
        CLOSE_COMMENT = supportedCmtTrackChainEvents24;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents25 = new SupportedCmtTrackChainEvents("COMMENT_DURATION", 24, "comment_duration");
        COMMENT_DURATION = supportedCmtTrackChainEvents25;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents26 = new SupportedCmtTrackChainEvents("CANCEL_DISLIKE_COMMENT", 25, "cancel_dislike_comment");
        CANCEL_DISLIKE_COMMENT = supportedCmtTrackChainEvents26;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents27 = new SupportedCmtTrackChainEvents("UNLOGIN_CANCEL_DISLIKE_COMMENT", 26, "unlogin_cancel_dislike_comment");
        UNLOGIN_CANCEL_DISLIKE_COMMENT = supportedCmtTrackChainEvents27;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents28 = new SupportedCmtTrackChainEvents("SHOW_MORE_REPLY", 27, "show_more_reply");
        SHOW_MORE_REPLY = supportedCmtTrackChainEvents28;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents29 = new SupportedCmtTrackChainEvents("DELETE_COMMENT", 28, "delete_comment");
        DELETE_COMMENT = supportedCmtTrackChainEvents29;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents30 = new SupportedCmtTrackChainEvents("CHANGE_COMMENT_PANEL", 29, "change_comment_panel");
        CHANGE_COMMENT_PANEL = supportedCmtTrackChainEvents30;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents31 = new SupportedCmtTrackChainEvents("TAP_COMMENT", 30, "tap_comment");
        TAP_COMMENT = supportedCmtTrackChainEvents31;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents32 = new SupportedCmtTrackChainEvents("CMT_EMOJI_BUTTON_CLICK", 31, "cmt_emoji_button_click");
        CMT_EMOJI_BUTTON_CLICK = supportedCmtTrackChainEvents32;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents33 = new SupportedCmtTrackChainEvents("CMT_MENTION_BUTTON_CLICK", 32, "cmt_mention_button_click");
        CMT_MENTION_BUTTON_CLICK = supportedCmtTrackChainEvents33;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents34 = new SupportedCmtTrackChainEvents("CMT_PIC_BUTTON_CLICK", 33, "cmt_pic_button_click");
        CMT_PIC_BUTTON_CLICK = supportedCmtTrackChainEvents34;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents35 = new SupportedCmtTrackChainEvents("CLICK_REPLY_ICON", 34, "click_reply_icon");
        CLICK_REPLY_ICON = supportedCmtTrackChainEvents35;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents36 = new SupportedCmtTrackChainEvents("HIDE_ALL_REPLY", 35, "hide_all_reply");
        HIDE_ALL_REPLY = supportedCmtTrackChainEvents36;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents37 = new SupportedCmtTrackChainEvents("SHARE_COMMENT", 36, "share_comment");
        SHARE_COMMENT = supportedCmtTrackChainEvents37;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents38 = new SupportedCmtTrackChainEvents("VIDEO_REPLY", 37, "video_reply");
        VIDEO_REPLY = supportedCmtTrackChainEvents38;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents39 = new SupportedCmtTrackChainEvents("GENERAL_EMOJI_CLICK", 38, "general_emoji_click");
        GENERAL_EMOJI_CLICK = supportedCmtTrackChainEvents39;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents40 = new SupportedCmtTrackChainEvents("CLICK_REPORT", 39, "click_report");
        CLICK_REPORT = supportedCmtTrackChainEvents40;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents41 = new SupportedCmtTrackChainEvents("TRENDING_WORDS_CLICK", 40, "trending_words_click");
        TRENDING_WORDS_CLICK = supportedCmtTrackChainEvents41;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents42 = new SupportedCmtTrackChainEvents("TRENDING_WORDS_SHOW", 41, "trending_words_show");
        TRENDING_WORDS_SHOW = supportedCmtTrackChainEvents42;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents43 = new SupportedCmtTrackChainEvents("CLICK_PIC_COMMENT", 42, "click_pic_comment");
        CLICK_PIC_COMMENT = supportedCmtTrackChainEvents43;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents44 = new SupportedCmtTrackChainEvents("EXIT_CMT_PIC_INFLOW", 43, "exit_cmt_pic_inflow");
        EXIT_CMT_PIC_INFLOW = supportedCmtTrackChainEvents44;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents45 = new SupportedCmtTrackChainEvents("ENTER_PERSONAL_DETAIL", 44, "enter_personal_detail");
        ENTER_PERSONAL_DETAIL = supportedCmtTrackChainEvents45;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents46 = new SupportedCmtTrackChainEvents("CLOSE_TEXT", 45, "close_text");
        CLOSE_TEXT = supportedCmtTrackChainEvents46;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents47 = new SupportedCmtTrackChainEvents("COMMENT_ACTION", 46, "comment_action");
        COMMENT_ACTION = supportedCmtTrackChainEvents47;
        SupportedCmtTrackChainEvents supportedCmtTrackChainEvents48 = new SupportedCmtTrackChainEvents("TRENDING_SHOW", 47, "trending_show");
        TRENDING_SHOW = supportedCmtTrackChainEvents48;
        SupportedCmtTrackChainEvents[] supportedCmtTrackChainEventsArr = {supportedCmtTrackChainEvents, supportedCmtTrackChainEvents2, supportedCmtTrackChainEvents3, supportedCmtTrackChainEvents4, supportedCmtTrackChainEvents5, supportedCmtTrackChainEvents6, supportedCmtTrackChainEvents7, supportedCmtTrackChainEvents8, supportedCmtTrackChainEvents9, supportedCmtTrackChainEvents10, supportedCmtTrackChainEvents11, supportedCmtTrackChainEvents12, supportedCmtTrackChainEvents13, supportedCmtTrackChainEvents14, supportedCmtTrackChainEvents15, supportedCmtTrackChainEvents16, supportedCmtTrackChainEvents17, supportedCmtTrackChainEvents18, supportedCmtTrackChainEvents19, supportedCmtTrackChainEvents20, supportedCmtTrackChainEvents21, supportedCmtTrackChainEvents22, supportedCmtTrackChainEvents23, supportedCmtTrackChainEvents24, supportedCmtTrackChainEvents25, supportedCmtTrackChainEvents26, supportedCmtTrackChainEvents27, supportedCmtTrackChainEvents28, supportedCmtTrackChainEvents29, supportedCmtTrackChainEvents30, supportedCmtTrackChainEvents31, supportedCmtTrackChainEvents32, supportedCmtTrackChainEvents33, supportedCmtTrackChainEvents34, supportedCmtTrackChainEvents35, supportedCmtTrackChainEvents36, supportedCmtTrackChainEvents37, supportedCmtTrackChainEvents38, supportedCmtTrackChainEvents39, supportedCmtTrackChainEvents40, supportedCmtTrackChainEvents41, supportedCmtTrackChainEvents42, supportedCmtTrackChainEvents43, supportedCmtTrackChainEvents44, supportedCmtTrackChainEvents45, supportedCmtTrackChainEvents46, supportedCmtTrackChainEvents47, supportedCmtTrackChainEvents48};
        $VALUES = supportedCmtTrackChainEventsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(supportedCmtTrackChainEventsArr);
    }

    public static SupportedCmtTrackChainEvents valueOf(String str) {
        return (SupportedCmtTrackChainEvents) Enum.valueOf(SupportedCmtTrackChainEvents.class, str);
    }

    public SupportedCmtTrackChainEvents(String str, int i, String str2) {
        this.eventName = str2;
    }
}
