package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class VideoTagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoTagType[] $VALUES;
    public static final VideoTagType JING_XUAN;
    public final int value = 1;

    public static EnumEntries<VideoTagType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static VideoTagType[] values() {
        return (VideoTagType[]) $VALUES.clone();
    }

    static {
        VideoTagType videoTagType = new VideoTagType();
        JING_XUAN = videoTagType;
        VideoTagType[] videoTagTypeArr = {videoTagType};
        $VALUES = videoTagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoTagTypeArr);
    }

    public static VideoTagType valueOf(String str) {
        return (VideoTagType) Enum.valueOf(VideoTagType.class, str);
    }
}
