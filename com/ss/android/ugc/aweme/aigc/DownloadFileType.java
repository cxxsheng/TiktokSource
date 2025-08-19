package com.ss.android.ugc.aweme.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class DownloadFileType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadFileType[] $VALUES;
    public static final DownloadFileType COVER;
    public static final DownloadFileType IMAGE;
    public static final DownloadFileType LIVE_PHOTO_IMAGE;
    public static final DownloadFileType LIVE_PHOTO_VIDEO;
    public static final DownloadFileType MUSIC;
    public static final DownloadFileType VIDEO;
    public static final DownloadFileType WATERMARK;
    public static final DownloadFileType WATERMARK_LIVE_PHOTO_IMAGE;
    public static final DownloadFileType WATERMARK_LIVE_PHOTO_VIDEO;
    public static final DownloadFileType WATERMARK_VIDEO;
    public final String prefix;
    public final String suffix;

    public static EnumEntries<DownloadFileType> getEntries() {
        return $ENTRIES;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public static DownloadFileType[] values() {
        return (DownloadFileType[]) $VALUES.clone();
    }

    static {
        DownloadFileType downloadFileType = new DownloadFileType("IMAGE", 0, "image_", ".png");
        IMAGE = downloadFileType;
        DownloadFileType downloadFileType2 = new DownloadFileType("VIDEO", 1, "video_", ".mp4");
        VIDEO = downloadFileType2;
        DownloadFileType downloadFileType3 = new DownloadFileType("COVER", 2, "image_", ".png");
        COVER = downloadFileType3;
        DownloadFileType downloadFileType4 = new DownloadFileType("WATERMARK", 3, "water_mark_", ".png");
        WATERMARK = downloadFileType4;
        DownloadFileType downloadFileType5 = new DownloadFileType("LIVE_PHOTO_IMAGE", 4, "live_photo_image_", ".png");
        LIVE_PHOTO_IMAGE = downloadFileType5;
        DownloadFileType downloadFileType6 = new DownloadFileType("LIVE_PHOTO_VIDEO", 5, "live_photo_video_", ".mp4");
        LIVE_PHOTO_VIDEO = downloadFileType6;
        DownloadFileType downloadFileType7 = new DownloadFileType("WATERMARK_LIVE_PHOTO_IMAGE", 6, "watermark_livephoto_image_", ".png");
        WATERMARK_LIVE_PHOTO_IMAGE = downloadFileType7;
        DownloadFileType downloadFileType8 = new DownloadFileType("WATERMARK_LIVE_PHOTO_VIDEO", 7, "watermark_livephoto_video_", ".mp4");
        WATERMARK_LIVE_PHOTO_VIDEO = downloadFileType8;
        DownloadFileType downloadFileType9 = new DownloadFileType("WATERMARK_VIDEO", 8, "watermark_video", ".mp4");
        WATERMARK_VIDEO = downloadFileType9;
        DownloadFileType downloadFileType10 = new DownloadFileType("MUSIC", 9, "music_", ".mp3");
        MUSIC = downloadFileType10;
        DownloadFileType[] downloadFileTypeArr = {downloadFileType, downloadFileType2, downloadFileType3, downloadFileType4, downloadFileType5, downloadFileType6, downloadFileType7, downloadFileType8, downloadFileType9, downloadFileType10};
        $VALUES = downloadFileTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadFileTypeArr);
    }

    public static DownloadFileType valueOf(String str) {
        return (DownloadFileType) Enum.valueOf(DownloadFileType.class, str);
    }

    public DownloadFileType(String str, int i, String str2, String str3) {
        this.prefix = str2;
        this.suffix = str3;
    }
}
