package com.ss.android.ugc.aweme.im.sdk.chat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class NoEntranceReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoEntranceReason[] $VALUES;
    public static final NoEntranceReason AI_CHAT_NOT_SUPPORT;
    public static final NoEntranceReason AUTHOR_CHAT_NOT_SUPPORT;
    public static final NoEntranceReason BANNED_AUDIO_BY_REMOTE;
    public static final NoEntranceReason BANNED_BY_GROUP_SETTING;
    public static final NoEntranceReason BANNED_BY_GROUP_TYPE;
    public static final NoEntranceReason BANNED_BY_VOIP_SETTING;
    public static final NoEntranceReason BANNED_TOTAL_BY_REMOTE;
    public static final NoEntranceReason BANNED_VIDEO_BY_REMOTE;
    public static final NoEntranceReason CONFLICT_AD_REPORT;
    public static final NoEntranceReason CONFLICT_DYNAMIC_AREA;
    public static final NoEntranceReason ENABLE;
    public static final NoEntranceReason ENTERPRISE_MODE_NOT_SUPPORT;
    public static final NoEntranceReason GROUP_LIMIT_MORE_THAN_LIMIT;
    public static final NoEntranceReason GROUP_MEMBER_LESS_THAN_LIMIT;
    public static final NoEntranceReason GROUP_NOT_VALID;
    public static final NoEntranceReason HALF_CHAT_MODE;
    public static final NoEntranceReason MEDICAL_CHAT_NOT_SUPPORT;
    public static final NoEntranceReason NOT_FOLLOW_EACH_OTHER;
    public static final NoEntranceReason SELF_CHAT_NOT_SUPPORT;
    public static final NoEntranceReason UNKNOWN;
    public final int code;
    public final String reason;

    public static EnumEntries<NoEntranceReason> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getReason() {
        return this.reason;
    }

    public static NoEntranceReason[] values() {
        return (NoEntranceReason[]) $VALUES.clone();
    }

    static {
        NoEntranceReason noEntranceReason = new NoEntranceReason("ENABLE", 0, 0, "");
        ENABLE = noEntranceReason;
        NoEntranceReason noEntranceReason2 = new NoEntranceReason("UNKNOWN", 1, -1, "unknown");
        UNKNOWN = noEntranceReason2;
        NoEntranceReason noEntranceReason3 = new NoEntranceReason("NOT_FOLLOW_EACH_OTHER", 2, -2, "not_follow_each_other");
        NOT_FOLLOW_EACH_OTHER = noEntranceReason3;
        NoEntranceReason noEntranceReason4 = new NoEntranceReason("ENTERPRISE_MODE_NOT_SUPPORT", 3, -3, "enterprise_mode_not_support");
        ENTERPRISE_MODE_NOT_SUPPORT = noEntranceReason4;
        NoEntranceReason noEntranceReason5 = new NoEntranceReason("MEDICAL_CHAT_NOT_SUPPORT", 4, -4, "medical_chat_not_support");
        MEDICAL_CHAT_NOT_SUPPORT = noEntranceReason5;
        NoEntranceReason noEntranceReason6 = new NoEntranceReason("AI_CHAT_NOT_SUPPORT", 5, -5, "ai_chat_not_support");
        AI_CHAT_NOT_SUPPORT = noEntranceReason6;
        NoEntranceReason noEntranceReason7 = new NoEntranceReason("BANNED_TOTAL_BY_REMOTE", 6, -6, "banned_total_by_remote");
        BANNED_TOTAL_BY_REMOTE = noEntranceReason7;
        NoEntranceReason noEntranceReason8 = new NoEntranceReason("BANNED_AUDIO_BY_REMOTE", 7, -7, "banned_audio_by_remote");
        BANNED_AUDIO_BY_REMOTE = noEntranceReason8;
        NoEntranceReason noEntranceReason9 = new NoEntranceReason("BANNED_VIDEO_BY_REMOTE", 8, -8, "banned_video_by_remote");
        BANNED_VIDEO_BY_REMOTE = noEntranceReason9;
        NoEntranceReason noEntranceReason10 = new NoEntranceReason("BANNED_BY_GROUP_TYPE", 9, -9, "banned_by_group_type");
        BANNED_BY_GROUP_TYPE = noEntranceReason10;
        NoEntranceReason noEntranceReason11 = new NoEntranceReason("BANNED_BY_VOIP_SETTING", 10, -10, "banned_by_voip_setting");
        BANNED_BY_VOIP_SETTING = noEntranceReason11;
        NoEntranceReason noEntranceReason12 = new NoEntranceReason("BANNED_BY_GROUP_SETTING", 11, -11, "banned_by_group_setting");
        BANNED_BY_GROUP_SETTING = noEntranceReason12;
        NoEntranceReason noEntranceReason13 = new NoEntranceReason("GROUP_NOT_VALID", 12, -12, "group_not_valid");
        GROUP_NOT_VALID = noEntranceReason13;
        NoEntranceReason noEntranceReason14 = new NoEntranceReason("GROUP_MEMBER_LESS_THAN_LIMIT", 13, -13, "group_member_less_than_limit");
        GROUP_MEMBER_LESS_THAN_LIMIT = noEntranceReason14;
        NoEntranceReason noEntranceReason15 = new NoEntranceReason("GROUP_LIMIT_MORE_THAN_LIMIT", 14, -14, "group_limit_more_than_limit");
        GROUP_LIMIT_MORE_THAN_LIMIT = noEntranceReason15;
        NoEntranceReason noEntranceReason16 = new NoEntranceReason("SELF_CHAT_NOT_SUPPORT", 15, -201, "target_uid_is_self");
        SELF_CHAT_NOT_SUPPORT = noEntranceReason16;
        NoEntranceReason noEntranceReason17 = new NoEntranceReason("AUTHOR_CHAT_NOT_SUPPORT", 16, -16, "author_chat_not_support");
        AUTHOR_CHAT_NOT_SUPPORT = noEntranceReason17;
        NoEntranceReason noEntranceReason18 = new NoEntranceReason("HALF_CHAT_MODE", 17, -100, "half_chat_mode");
        HALF_CHAT_MODE = noEntranceReason18;
        NoEntranceReason noEntranceReason19 = new NoEntranceReason("CONFLICT_AD_REPORT", 18, -101, "conflict_ad_report");
        CONFLICT_AD_REPORT = noEntranceReason19;
        NoEntranceReason noEntranceReason20 = new NoEntranceReason("CONFLICT_DYNAMIC_AREA", 19, -102, "conflict_dynamic_area");
        CONFLICT_DYNAMIC_AREA = noEntranceReason20;
        NoEntranceReason[] noEntranceReasonArr = {noEntranceReason, noEntranceReason2, noEntranceReason3, noEntranceReason4, noEntranceReason5, noEntranceReason6, noEntranceReason7, noEntranceReason8, noEntranceReason9, noEntranceReason10, noEntranceReason11, noEntranceReason12, noEntranceReason13, noEntranceReason14, noEntranceReason15, noEntranceReason16, noEntranceReason17, noEntranceReason18, noEntranceReason19, noEntranceReason20};
        $VALUES = noEntranceReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noEntranceReasonArr);
    }

    public static NoEntranceReason valueOf(String str) {
        return (NoEntranceReason) Enum.valueOf(NoEntranceReason.class, str);
    }

    public NoEntranceReason(String str, int i, int i2, String str2) {
        this.code = i2;
        this.reason = str2;
    }
}
