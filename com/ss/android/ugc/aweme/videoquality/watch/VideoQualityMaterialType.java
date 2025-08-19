package com.ss.android.ugc.aweme.videoquality.watch;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class VideoQualityMaterialType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoQualityMaterialType[] $VALUES;
    public static final VideoQualityMaterialType IMAGE;
    public static final VideoQualityMaterialType LIVEPHOTO;
    public static final VideoQualityMaterialType LIVEPHOTO_IMAGE;
    public static final VideoQualityMaterialType LIVEPHOTO_VIDEO;
    public static final VideoQualityMaterialType VIDEO;
    public final String label;

    public static EnumEntries<VideoQualityMaterialType> getEntries() {
        return $ENTRIES;
    }

    public final String getLabel() {
        return this.label;
    }

    public static VideoQualityMaterialType[] values() {
        return (VideoQualityMaterialType[]) $VALUES.clone();
    }

    static {
        VideoQualityMaterialType videoQualityMaterialType = new VideoQualityMaterialType("VIDEO", 0, UGCMonitor.TYPE_VIDEO);
        VIDEO = videoQualityMaterialType;
        VideoQualityMaterialType videoQualityMaterialType2 = new VideoQualityMaterialType("IMAGE", 1, "picture");
        IMAGE = videoQualityMaterialType2;
        VideoQualityMaterialType videoQualityMaterialType3 = new VideoQualityMaterialType("LIVEPHOTO", 2, "livePhoto");
        LIVEPHOTO = videoQualityMaterialType3;
        VideoQualityMaterialType videoQualityMaterialType4 = new VideoQualityMaterialType("LIVEPHOTO_IMAGE", 3, "livePhoto_picture");
        LIVEPHOTO_IMAGE = videoQualityMaterialType4;
        VideoQualityMaterialType videoQualityMaterialType5 = new VideoQualityMaterialType("LIVEPHOTO_VIDEO", 4, "livePhoto_video");
        LIVEPHOTO_VIDEO = videoQualityMaterialType5;
        VideoQualityMaterialType[] videoQualityMaterialTypeArr = {videoQualityMaterialType, videoQualityMaterialType2, videoQualityMaterialType3, videoQualityMaterialType4, videoQualityMaterialType5};
        $VALUES = videoQualityMaterialTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoQualityMaterialTypeArr);
    }

    public static VideoQualityMaterialType valueOf(String str) {
        return (VideoQualityMaterialType) Enum.valueOf(VideoQualityMaterialType.class, str);
    }

    public VideoQualityMaterialType(String str, int i, String str2) {
        this.label = str2;
    }
}
