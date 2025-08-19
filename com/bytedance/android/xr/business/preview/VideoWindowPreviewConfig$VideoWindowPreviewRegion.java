package com.bytedance.android.xr.business.preview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class VideoWindowPreviewConfig$VideoWindowPreviewRegion {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoWindowPreviewConfig$VideoWindowPreviewRegion[] $VALUES;
    public static final VideoWindowPreviewConfig$VideoWindowPreviewRegion REGION_BOTTOM;
    public static final VideoWindowPreviewConfig$VideoWindowPreviewRegion REGION_FOUR;
    public static final VideoWindowPreviewConfig$VideoWindowPreviewRegion REGION_FREE;
    public static final VideoWindowPreviewConfig$VideoWindowPreviewRegion REGION_INIT;
    public static final VideoWindowPreviewConfig$VideoWindowPreviewRegion REGION_LEFT;
    public static final VideoWindowPreviewConfig$VideoWindowPreviewRegion REGION_ONE;
    public static final VideoWindowPreviewConfig$VideoWindowPreviewRegion REGION_RIGHT;
    public static final VideoWindowPreviewConfig$VideoWindowPreviewRegion REGION_THREE;
    public static final VideoWindowPreviewConfig$VideoWindowPreviewRegion REGION_TOP;
    public static final VideoWindowPreviewConfig$VideoWindowPreviewRegion REGION_TWO;

    public static EnumEntries<VideoWindowPreviewConfig$VideoWindowPreviewRegion> getEntries() {
        return $ENTRIES;
    }

    public static VideoWindowPreviewConfig$VideoWindowPreviewRegion[] values() {
        return (VideoWindowPreviewConfig$VideoWindowPreviewRegion[]) $VALUES.clone();
    }

    static {
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion = new VideoWindowPreviewConfig$VideoWindowPreviewRegion("REGION_TOP", 0);
        REGION_TOP = videoWindowPreviewConfig$VideoWindowPreviewRegion;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion2 = new VideoWindowPreviewConfig$VideoWindowPreviewRegion("REGION_BOTTOM", 1);
        REGION_BOTTOM = videoWindowPreviewConfig$VideoWindowPreviewRegion2;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion3 = new VideoWindowPreviewConfig$VideoWindowPreviewRegion("REGION_LEFT", 2);
        REGION_LEFT = videoWindowPreviewConfig$VideoWindowPreviewRegion3;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion4 = new VideoWindowPreviewConfig$VideoWindowPreviewRegion("REGION_RIGHT", 3);
        REGION_RIGHT = videoWindowPreviewConfig$VideoWindowPreviewRegion4;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion5 = new VideoWindowPreviewConfig$VideoWindowPreviewRegion("REGION_FREE", 4);
        REGION_FREE = videoWindowPreviewConfig$VideoWindowPreviewRegion5;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion6 = new VideoWindowPreviewConfig$VideoWindowPreviewRegion("REGION_INIT", 5);
        REGION_INIT = videoWindowPreviewConfig$VideoWindowPreviewRegion6;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion7 = new VideoWindowPreviewConfig$VideoWindowPreviewRegion("REGION_ONE", 6);
        REGION_ONE = videoWindowPreviewConfig$VideoWindowPreviewRegion7;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion8 = new VideoWindowPreviewConfig$VideoWindowPreviewRegion("REGION_TWO", 7);
        REGION_TWO = videoWindowPreviewConfig$VideoWindowPreviewRegion8;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion9 = new VideoWindowPreviewConfig$VideoWindowPreviewRegion("REGION_THREE", 8);
        REGION_THREE = videoWindowPreviewConfig$VideoWindowPreviewRegion9;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion10 = new VideoWindowPreviewConfig$VideoWindowPreviewRegion("REGION_FOUR", 9);
        REGION_FOUR = videoWindowPreviewConfig$VideoWindowPreviewRegion10;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion[] videoWindowPreviewConfig$VideoWindowPreviewRegionArr = {videoWindowPreviewConfig$VideoWindowPreviewRegion, videoWindowPreviewConfig$VideoWindowPreviewRegion2, videoWindowPreviewConfig$VideoWindowPreviewRegion3, videoWindowPreviewConfig$VideoWindowPreviewRegion4, videoWindowPreviewConfig$VideoWindowPreviewRegion5, videoWindowPreviewConfig$VideoWindowPreviewRegion6, videoWindowPreviewConfig$VideoWindowPreviewRegion7, videoWindowPreviewConfig$VideoWindowPreviewRegion8, videoWindowPreviewConfig$VideoWindowPreviewRegion9, videoWindowPreviewConfig$VideoWindowPreviewRegion10};
        $VALUES = videoWindowPreviewConfig$VideoWindowPreviewRegionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoWindowPreviewConfig$VideoWindowPreviewRegionArr);
    }

    public static VideoWindowPreviewConfig$VideoWindowPreviewRegion valueOf(String str) {
        return (VideoWindowPreviewConfig$VideoWindowPreviewRegion) Enum.valueOf(VideoWindowPreviewConfig$VideoWindowPreviewRegion.class, str);
    }

    public VideoWindowPreviewConfig$VideoWindowPreviewRegion(String str, int i) {
    }
}
