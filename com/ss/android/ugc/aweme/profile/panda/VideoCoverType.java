package com.ss.android.ugc.aweme.profile.panda;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VideoCoverType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoCoverType[] $VALUES;
    public static final VideoCoverType BRAND_VIDEO_COVER;
    public static final VideoCoverType COMMON_VIDEO_COVER;

    public static EnumEntries<VideoCoverType> getEntries() {
        return $ENTRIES;
    }

    public static VideoCoverType[] values() {
        return (VideoCoverType[]) $VALUES.clone();
    }

    static {
        VideoCoverType videoCoverType = new VideoCoverType("COMMON_VIDEO_COVER", 0);
        COMMON_VIDEO_COVER = videoCoverType;
        VideoCoverType videoCoverType2 = new VideoCoverType("BRAND_VIDEO_COVER", 1);
        BRAND_VIDEO_COVER = videoCoverType2;
        VideoCoverType[] videoCoverTypeArr = {videoCoverType, videoCoverType2};
        $VALUES = videoCoverTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoCoverTypeArr);
    }

    public static VideoCoverType valueOf(String str) {
        return (VideoCoverType) Enum.valueOf(VideoCoverType.class, str);
    }

    public VideoCoverType(String str, int i) {
    }
}
