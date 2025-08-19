package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class VideoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoType[] $VALUES;
    public static final VideoType CustomSingle;
    public static final VideoType OfficialRandom;
    public static final VideoType OfficialSingle;
    public static final VideoType Unknown;
    public final String type;

    public static EnumEntries<VideoType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static VideoType[] values() {
        return (VideoType[]) $VALUES.clone();
    }

    static {
        VideoType videoType = new VideoType("Unknown", 0, "unknown");
        Unknown = videoType;
        VideoType videoType2 = new VideoType("OfficialSingle", 1, "official_single");
        OfficialSingle = videoType2;
        VideoType videoType3 = new VideoType("CustomSingle", 2, "user_single");
        CustomSingle = videoType3;
        VideoType videoType4 = new VideoType("OfficialRandom", 3, "official_random");
        OfficialRandom = videoType4;
        VideoType[] videoTypeArr = {videoType, videoType2, videoType3, videoType4};
        $VALUES = videoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoTypeArr);
    }

    public static VideoType valueOf(String str) {
        return (VideoType) Enum.valueOf(VideoType.class, str);
    }

    public VideoType(String str, int i, String str2) {
        this.type = str2;
    }
}
