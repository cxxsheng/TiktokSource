package com.ss.android.ugc.aweme.publish.settings;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class PublishSettingName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishSettingName[] $VALUES;
    public static final PublishSettingName ADVANCE_SETTINGS_PANEL;
    public static final PublishSettingName ALLOW_COMMENT;
    public static final PublishSettingName ALLOW_DOWNLOAD;
    public static final PublishSettingName ALLOW_DUET;
    public static final PublishSettingName ALLOW_SHARE;
    public static final PublishSettingName ANCHORS;
    public static final PublishSettingName CHALLENGE_SETTING;
    public static final PublishSettingName CHAPTER;
    public static final PublishSettingName COMMENT_AI_CLONE;
    public static final PublishSettingName CO_CREATE;
    public static final PublishSettingName DANMUKU;
    public static final PublishSettingName DOU_PlUS;
    public static final PublishSettingName HIGH_QUALITY_PUBLISH;
    public static final PublishSettingName PAYMENT;
    public static final PublishSettingName PERMISSION;
    public static final PublishSettingName PUBLISH_DECLARE;
    public static final PublishSettingName PUBLISH_EXAMINE;
    public static final PublishSettingName SAVE_LOCAL_AFTER_PUBLISH;
    public static final PublishSettingName SAVE_LOCAL_WITH_DRAFT;
    public static final PublishSettingName SAVE_MY_CREATION_WITH_WATERMARK;
    public static final PublishSettingName SCHEDULED_PUBLISH;
    public static final PublishSettingName SELECT_MUSIC;
    public static final PublishSettingName SOCIAL_LAST_SELECT_PERMISSION;
    public static final PublishSettingName SOCIAL_SELECT_PERMISSION_REMIND;
    public static final PublishSettingName VIDEO_SYNC;
    public static final PublishSettingName VIDEO_SYNC_V2;
    public static final PublishSettingName VIDEO_TRANS_NOTE;
    public final String uniqueName;

    public static EnumEntries<PublishSettingName> getEntries() {
        return $ENTRIES;
    }

    public final String getUniqueName() {
        return this.uniqueName;
    }

    public static PublishSettingName[] values() {
        return (PublishSettingName[]) $VALUES.clone();
    }

    static {
        PublishSettingName publishSettingName = new PublishSettingName("SELECT_MUSIC", 0, "select_music");
        SELECT_MUSIC = publishSettingName;
        PublishSettingName publishSettingName2 = new PublishSettingName("CHALLENGE_SETTING", 1, "challenge_setting");
        CHALLENGE_SETTING = publishSettingName2;
        PublishSettingName publishSettingName3 = new PublishSettingName("ANCHORS", 2, "anchors");
        ANCHORS = publishSettingName3;
        PublishSettingName publishSettingName4 = new PublishSettingName("CHAPTER", 3, "chapter");
        CHAPTER = publishSettingName4;
        PublishSettingName publishSettingName5 = new PublishSettingName("CO_CREATE", 4, "co_create");
        CO_CREATE = publishSettingName5;
        PublishSettingName publishSettingName6 = new PublishSettingName("PAYMENT", 5, "Payment");
        PAYMENT = publishSettingName6;
        PublishSettingName publishSettingName7 = new PublishSettingName("PERMISSION", 6, "permission");
        PERMISSION = publishSettingName7;
        PublishSettingName publishSettingName8 = new PublishSettingName("VIDEO_SYNC", 7, "video_sync");
        VIDEO_SYNC = publishSettingName8;
        PublishSettingName publishSettingName9 = new PublishSettingName("VIDEO_SYNC_V2", 8, "video_sync_v2");
        VIDEO_SYNC_V2 = publishSettingName9;
        PublishSettingName publishSettingName10 = new PublishSettingName("PUBLISH_DECLARE", 9, "publish_declare");
        PUBLISH_DECLARE = publishSettingName10;
        PublishSettingName publishSettingName11 = new PublishSettingName("ADVANCE_SETTINGS_PANEL", 10, "advance_settings_panel");
        ADVANCE_SETTINGS_PANEL = publishSettingName11;
        PublishSettingName publishSettingName12 = new PublishSettingName("SAVE_LOCAL_WITH_DRAFT", 11, "save_local_with_draft");
        SAVE_LOCAL_WITH_DRAFT = publishSettingName12;
        PublishSettingName publishSettingName13 = new PublishSettingName("SAVE_LOCAL_AFTER_PUBLISH", 12, "save_local_after_publish");
        SAVE_LOCAL_AFTER_PUBLISH = publishSettingName13;
        PublishSettingName publishSettingName14 = new PublishSettingName("SAVE_MY_CREATION_WITH_WATERMARK", 13, "save_my_creation_with_watermark");
        SAVE_MY_CREATION_WITH_WATERMARK = publishSettingName14;
        PublishSettingName publishSettingName15 = new PublishSettingName("HIGH_QUALITY_PUBLISH", 14, "high_quality_publish");
        HIGH_QUALITY_PUBLISH = publishSettingName15;
        PublishSettingName publishSettingName16 = new PublishSettingName("ALLOW_DOWNLOAD", 15, "allow_download");
        ALLOW_DOWNLOAD = publishSettingName16;
        PublishSettingName publishSettingName17 = new PublishSettingName("PUBLISH_EXAMINE", 16, "publish_examine");
        PUBLISH_EXAMINE = publishSettingName17;
        PublishSettingName publishSettingName18 = new PublishSettingName("ALLOW_DUET", 17, "allow_duet");
        ALLOW_DUET = publishSettingName18;
        PublishSettingName publishSettingName19 = new PublishSettingName("ALLOW_SHARE", 18, "allow_share");
        ALLOW_SHARE = publishSettingName19;
        PublishSettingName publishSettingName20 = new PublishSettingName("ALLOW_COMMENT", 19, "allow_comment");
        ALLOW_COMMENT = publishSettingName20;
        PublishSettingName publishSettingName21 = new PublishSettingName("DANMUKU", 20, "danmuku");
        DANMUKU = publishSettingName21;
        PublishSettingName publishSettingName22 = new PublishSettingName("COMMENT_AI_CLONE", 21, "comment_ai_clone");
        COMMENT_AI_CLONE = publishSettingName22;
        PublishSettingName publishSettingName23 = new PublishSettingName("DOU_PlUS", 22, "dou_plus");
        DOU_PlUS = publishSettingName23;
        PublishSettingName publishSettingName24 = new PublishSettingName("VIDEO_TRANS_NOTE", 23, "video_trans_note");
        VIDEO_TRANS_NOTE = publishSettingName24;
        PublishSettingName publishSettingName25 = new PublishSettingName("SCHEDULED_PUBLISH", 24, "scheduled_publish");
        SCHEDULED_PUBLISH = publishSettingName25;
        PublishSettingName publishSettingName26 = new PublishSettingName("SOCIAL_LAST_SELECT_PERMISSION", 25, "social_last_select_permission");
        SOCIAL_LAST_SELECT_PERMISSION = publishSettingName26;
        PublishSettingName publishSettingName27 = new PublishSettingName("SOCIAL_SELECT_PERMISSION_REMIND", 26, "social_select_permission_remind");
        SOCIAL_SELECT_PERMISSION_REMIND = publishSettingName27;
        PublishSettingName[] publishSettingNameArr = {publishSettingName, publishSettingName2, publishSettingName3, publishSettingName4, publishSettingName5, publishSettingName6, publishSettingName7, publishSettingName8, publishSettingName9, publishSettingName10, publishSettingName11, publishSettingName12, publishSettingName13, publishSettingName14, publishSettingName15, publishSettingName16, publishSettingName17, publishSettingName18, publishSettingName19, publishSettingName20, publishSettingName21, publishSettingName22, publishSettingName23, publishSettingName24, publishSettingName25, publishSettingName26, publishSettingName27};
        $VALUES = publishSettingNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishSettingNameArr);
    }

    public static PublishSettingName valueOf(String str) {
        return (PublishSettingName) Enum.valueOf(PublishSettingName.class, str);
    }

    public PublishSettingName(String str, int i, String str2) {
        this.uniqueName = str2;
    }
}
