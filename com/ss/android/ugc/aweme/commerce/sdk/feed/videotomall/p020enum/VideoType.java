package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class VideoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoType[] $VALUES;
    public static final VideoType CART_VIDEO;
    public static final VideoType CONFIG_VIDEO;
    public static final VideoType INTENTION_VIDEO;
    public static final VideoType LIVE;
    public static final VideoType OTHER_VIDEO;
    public static final VideoType STAR_VIDEO;
    public final long type;
    public final String typeName;

    public static EnumEntries<VideoType> getEntries() {
        return $ENTRIES;
    }

    public final long getType() {
        return this.type;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static VideoType[] values() {
        return (VideoType[]) $VALUES.clone();
    }

    static {
        VideoType videoType = new VideoType("OTHER_VIDEO", 0, -1L, "other_video");
        OTHER_VIDEO = videoType;
        VideoType videoType2 = new VideoType("INTENTION_VIDEO", 1, 0L, "intention_video");
        INTENTION_VIDEO = videoType2;
        VideoType videoType3 = new VideoType("CART_VIDEO", 2, 1L, "cart_video");
        CART_VIDEO = videoType3;
        VideoType videoType4 = new VideoType("CONFIG_VIDEO", 3, 2L, "config_video");
        CONFIG_VIDEO = videoType4;
        VideoType videoType5 = new VideoType("STAR_VIDEO", 4, 3L, "star_video");
        STAR_VIDEO = videoType5;
        VideoType videoType6 = new VideoType("LIVE", 5, 101L, "live");
        LIVE = videoType6;
        VideoType[] videoTypeArr = {videoType, videoType2, videoType3, videoType4, videoType5, videoType6};
        $VALUES = videoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoTypeArr);
    }

    public static VideoType valueOf(String str) {
        return (VideoType) Enum.valueOf(VideoType.class, str);
    }

    public VideoType(String str, int i, long j, String str2) {
        this.type = j;
        this.typeName = str2;
    }
}
