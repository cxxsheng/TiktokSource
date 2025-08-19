package com.ss.ugc.aweme.creative;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ShareToStoryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareToStoryType[] $VALUES;
    public static final ShareToStoryType FEED_SHARE;
    public static final ShareToStoryType MUSIC_SHARE;
    public static final ShareToStoryType NONE;
    public static final ShareToStoryType OTHER_SHARE;
    public final int value;

    public static EnumEntries<ShareToStoryType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ShareToStoryType[] values() {
        return (ShareToStoryType[]) $VALUES.clone();
    }

    static {
        ShareToStoryType shareToStoryType = new ShareToStoryType("NONE", 0, 1);
        NONE = shareToStoryType;
        ShareToStoryType shareToStoryType2 = new ShareToStoryType("FEED_SHARE", 1, 2);
        FEED_SHARE = shareToStoryType2;
        ShareToStoryType shareToStoryType3 = new ShareToStoryType("MUSIC_SHARE", 2, 3);
        MUSIC_SHARE = shareToStoryType3;
        ShareToStoryType shareToStoryType4 = new ShareToStoryType("OTHER_SHARE", 3, 4);
        OTHER_SHARE = shareToStoryType4;
        ShareToStoryType[] shareToStoryTypeArr = {shareToStoryType, shareToStoryType2, shareToStoryType3, shareToStoryType4};
        $VALUES = shareToStoryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareToStoryTypeArr);
    }

    public static ShareToStoryType valueOf(String str) {
        return (ShareToStoryType) Enum.valueOf(ShareToStoryType.class, str);
    }

    public ShareToStoryType(String str, int i, int i2) {
        this.value = i2;
    }
}
