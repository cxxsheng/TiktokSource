package com.ss.android.ugc.aweme.shortvideo.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class PublishSettingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishSettingType[] $VALUES;
    public static final PublishSettingType ADD_COMPILATION;
    public static final PublishSettingType ALLOW_DOWNLOAD;
    public static final PublishSettingType CHAPTER;
    public static final PublishSettingType COMMENT;
    public static final PublishSettingType DANMAKU;
    public static final PublishSettingType DOWNLOAD;
    public static final PublishSettingType HIGH_QUALITY;
    public static final PublishSettingType NEARBY_PUBLISH_ALLOW;
    public static final PublishSettingType NEARBY_PUBLISH_FIRST;
    public static final PublishSettingType NEW_DUET;
    public static final PublishSettingType PAID_TO_WATCH;
    public static final PublishSettingType PUBLICATION_EXAMINE;
    public static final PublishSettingType SAVE_DRAFT_WHEN_SAVE_LOCAL;
    public static final PublishSettingType SAVE_LOCAL;
    public static final PublishSettingType SELF_VIDEO_SAVE_WATERMARK;
    public static final PublishSettingType SHARE_TO_DAILY;
    public static final PublishSettingType SYNC_TO_TT_XG;
    public static final PublishSettingType USER_AUTONOMY_STATEMENT;
    public static final PublishSettingType VIDEO_SYNC;

    public static EnumEntries<PublishSettingType> getEntries() {
        return $ENTRIES;
    }

    public static PublishSettingType[] values() {
        return (PublishSettingType[]) $VALUES.clone();
    }

    static {
        PublishSettingType publishSettingType = new PublishSettingType("SAVE_LOCAL", 0);
        SAVE_LOCAL = publishSettingType;
        PublishSettingType publishSettingType2 = new PublishSettingType("HIGH_QUALITY", 1);
        HIGH_QUALITY = publishSettingType2;
        PublishSettingType publishSettingType3 = new PublishSettingType("DOWNLOAD", 2);
        DOWNLOAD = publishSettingType3;
        PublishSettingType publishSettingType4 = new PublishSettingType("NEARBY_PUBLISH_FIRST", 3);
        NEARBY_PUBLISH_FIRST = publishSettingType4;
        PublishSettingType publishSettingType5 = new PublishSettingType("NEARBY_PUBLISH_ALLOW", 4);
        NEARBY_PUBLISH_ALLOW = publishSettingType5;
        PublishSettingType publishSettingType6 = new PublishSettingType("SYNC_TO_TT_XG", 5);
        SYNC_TO_TT_XG = publishSettingType6;
        PublishSettingType publishSettingType7 = new PublishSettingType("ALLOW_DOWNLOAD", 6);
        ALLOW_DOWNLOAD = publishSettingType7;
        PublishSettingType publishSettingType8 = new PublishSettingType("VIDEO_SYNC", 7);
        VIDEO_SYNC = publishSettingType8;
        PublishSettingType publishSettingType9 = new PublishSettingType("NEW_DUET", 8);
        NEW_DUET = publishSettingType9;
        PublishSettingType publishSettingType10 = new PublishSettingType("SHARE_TO_DAILY", 9);
        SHARE_TO_DAILY = publishSettingType10;
        PublishSettingType publishSettingType11 = new PublishSettingType("PUBLICATION_EXAMINE", 10);
        PUBLICATION_EXAMINE = publishSettingType11;
        PublishSettingType publishSettingType12 = new PublishSettingType("SELF_VIDEO_SAVE_WATERMARK", 11);
        SELF_VIDEO_SAVE_WATERMARK = publishSettingType12;
        PublishSettingType publishSettingType13 = new PublishSettingType("ADD_COMPILATION", 12);
        ADD_COMPILATION = publishSettingType13;
        PublishSettingType publishSettingType14 = new PublishSettingType("COMMENT", 13);
        COMMENT = publishSettingType14;
        PublishSettingType publishSettingType15 = new PublishSettingType("CHAPTER", 14);
        CHAPTER = publishSettingType15;
        PublishSettingType publishSettingType16 = new PublishSettingType("USER_AUTONOMY_STATEMENT", 15);
        USER_AUTONOMY_STATEMENT = publishSettingType16;
        PublishSettingType publishSettingType17 = new PublishSettingType("SAVE_DRAFT_WHEN_SAVE_LOCAL", 16);
        SAVE_DRAFT_WHEN_SAVE_LOCAL = publishSettingType17;
        PublishSettingType publishSettingType18 = new PublishSettingType("PAID_TO_WATCH", 17);
        PAID_TO_WATCH = publishSettingType18;
        PublishSettingType publishSettingType19 = new PublishSettingType("DANMAKU", 18);
        DANMAKU = publishSettingType19;
        PublishSettingType[] publishSettingTypeArr = {publishSettingType, publishSettingType2, publishSettingType3, publishSettingType4, publishSettingType5, publishSettingType6, publishSettingType7, publishSettingType8, publishSettingType9, publishSettingType10, publishSettingType11, publishSettingType12, publishSettingType13, publishSettingType14, publishSettingType15, publishSettingType16, publishSettingType17, publishSettingType18, publishSettingType19};
        $VALUES = publishSettingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishSettingTypeArr);
    }

    public static PublishSettingType valueOf(String str) {
        return (PublishSettingType) Enum.valueOf(PublishSettingType.class, str);
    }

    public PublishSettingType(String str, int i) {
    }
}
