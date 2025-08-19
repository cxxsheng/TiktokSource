package com.ss.android.ugc.aweme.shortvideo.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class PublishSettingHolderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishSettingHolderType[] $VALUES;
    public static final PublishSettingHolderType ADD_COMPILATION_HOLDER;
    public static final PublishSettingHolderType ALLOW_DOWNLOAD_VIEW_HOLDER;
    public static final PublishSettingHolderType CHAPTER_HOLDER;
    public static final PublishSettingHolderType CHECK_VIEW_HOLDER;
    public static final PublishSettingHolderType COMMENT_HOLDER;
    public static final PublishSettingHolderType DANMAKU_HOLDER;
    public static final PublishSettingHolderType DUET_VIEW_HOLDER;
    public static final PublishSettingHolderType PAID_TO_WATCH_HOLDER;
    public static final PublishSettingHolderType PUBLICATION_EXAMINE_HOLDER;
    public static final PublishSettingHolderType SAVE_LOCAL_HOLDER;
    public static final PublishSettingHolderType SELF_VIDEO_SAVE_WATERMARK_HOLDER;
    public static final PublishSettingHolderType SHARE_TO_DAILY_HOLDER;
    public static final PublishSettingHolderType SYNC_VIEW_HOLDER;
    public static final PublishSettingHolderType USER_AUTONOMY_STATEMENT_HOLDER;
    public static final PublishSettingHolderType VIDEO_SYNC_HOLDER;

    public static EnumEntries<PublishSettingHolderType> getEntries() {
        return $ENTRIES;
    }

    public static PublishSettingHolderType[] values() {
        return (PublishSettingHolderType[]) $VALUES.clone();
    }

    static {
        PublishSettingHolderType publishSettingHolderType = new PublishSettingHolderType("CHECK_VIEW_HOLDER", 0);
        CHECK_VIEW_HOLDER = publishSettingHolderType;
        PublishSettingHolderType publishSettingHolderType2 = new PublishSettingHolderType("SYNC_VIEW_HOLDER", 1);
        SYNC_VIEW_HOLDER = publishSettingHolderType2;
        PublishSettingHolderType publishSettingHolderType3 = new PublishSettingHolderType("ALLOW_DOWNLOAD_VIEW_HOLDER", 2);
        ALLOW_DOWNLOAD_VIEW_HOLDER = publishSettingHolderType3;
        PublishSettingHolderType publishSettingHolderType4 = new PublishSettingHolderType("VIDEO_SYNC_HOLDER", 3);
        VIDEO_SYNC_HOLDER = publishSettingHolderType4;
        PublishSettingHolderType publishSettingHolderType5 = new PublishSettingHolderType("DUET_VIEW_HOLDER", 4);
        DUET_VIEW_HOLDER = publishSettingHolderType5;
        PublishSettingHolderType publishSettingHolderType6 = new PublishSettingHolderType("SHARE_TO_DAILY_HOLDER", 5);
        SHARE_TO_DAILY_HOLDER = publishSettingHolderType6;
        PublishSettingHolderType publishSettingHolderType7 = new PublishSettingHolderType("SELF_VIDEO_SAVE_WATERMARK_HOLDER", 6);
        SELF_VIDEO_SAVE_WATERMARK_HOLDER = publishSettingHolderType7;
        PublishSettingHolderType publishSettingHolderType8 = new PublishSettingHolderType("SAVE_LOCAL_HOLDER", 7);
        SAVE_LOCAL_HOLDER = publishSettingHolderType8;
        PublishSettingHolderType publishSettingHolderType9 = new PublishSettingHolderType("PUBLICATION_EXAMINE_HOLDER", 8);
        PUBLICATION_EXAMINE_HOLDER = publishSettingHolderType9;
        PublishSettingHolderType publishSettingHolderType10 = new PublishSettingHolderType("ADD_COMPILATION_HOLDER", 9);
        ADD_COMPILATION_HOLDER = publishSettingHolderType10;
        PublishSettingHolderType publishSettingHolderType11 = new PublishSettingHolderType("COMMENT_HOLDER", 10);
        COMMENT_HOLDER = publishSettingHolderType11;
        PublishSettingHolderType publishSettingHolderType12 = new PublishSettingHolderType("CHAPTER_HOLDER", 11);
        CHAPTER_HOLDER = publishSettingHolderType12;
        PublishSettingHolderType publishSettingHolderType13 = new PublishSettingHolderType("USER_AUTONOMY_STATEMENT_HOLDER", 12);
        USER_AUTONOMY_STATEMENT_HOLDER = publishSettingHolderType13;
        PublishSettingHolderType publishSettingHolderType14 = new PublishSettingHolderType("PAID_TO_WATCH_HOLDER", 13);
        PAID_TO_WATCH_HOLDER = publishSettingHolderType14;
        PublishSettingHolderType publishSettingHolderType15 = new PublishSettingHolderType("DANMAKU_HOLDER", 14);
        DANMAKU_HOLDER = publishSettingHolderType15;
        PublishSettingHolderType[] publishSettingHolderTypeArr = {publishSettingHolderType, publishSettingHolderType2, publishSettingHolderType3, publishSettingHolderType4, publishSettingHolderType5, publishSettingHolderType6, publishSettingHolderType7, publishSettingHolderType8, publishSettingHolderType9, publishSettingHolderType10, publishSettingHolderType11, publishSettingHolderType12, publishSettingHolderType13, publishSettingHolderType14, publishSettingHolderType15};
        $VALUES = publishSettingHolderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishSettingHolderTypeArr);
    }

    public static PublishSettingHolderType valueOf(String str) {
        return (PublishSettingHolderType) Enum.valueOf(PublishSettingHolderType.class, str);
    }

    public PublishSettingHolderType(String str, int i) {
    }
}
