package com.ss.android.ugc.aweme.video.urlselector;

import X.C03A7;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class VideoResolution {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoResolution[] $VALUES;
    public static final C03A7 Companion;
    public static final VideoResolution V1080;
    public static final VideoResolution V2K;
    public static final VideoResolution V480;
    public static final VideoResolution V4K;
    public static final VideoResolution V540;
    public static final VideoResolution V720;
    public static final VideoResolution VKnown;
    public final int minSide;

    public static EnumEntries<VideoResolution> getEntries() {
        return $ENTRIES;
    }

    public final int getMinSide() {
        return this.minSide;
    }

    public static VideoResolution[] values() {
        return (VideoResolution[]) $VALUES.clone();
    }

    static {
        VideoResolution videoResolution = new VideoResolution("V480", 0, 480);
        V480 = videoResolution;
        VideoResolution videoResolution2 = new VideoResolution("V540", 1, 540);
        V540 = videoResolution2;
        VideoResolution videoResolution3 = new VideoResolution("V720", 2, OpenOptimizeTakePhotoMaxW.OPTION_W);
        V720 = videoResolution3;
        VideoResolution videoResolution4 = new VideoResolution("V1080", 3, 1080);
        V1080 = videoResolution4;
        VideoResolution videoResolution5 = new VideoResolution("V2K", 4, 2160);
        V2K = videoResolution5;
        VideoResolution videoResolution6 = new VideoResolution("V4K", 5, 4096);
        V4K = videoResolution6;
        VideoResolution videoResolution7 = new VideoResolution("VKnown", 6, -1);
        VKnown = videoResolution7;
        VideoResolution[] videoResolutionArr = {videoResolution, videoResolution2, videoResolution3, videoResolution4, videoResolution5, videoResolution6, videoResolution7};
        $VALUES = videoResolutionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoResolutionArr);
        Companion = new C03A7();
    }

    public static VideoResolution valueOf(String str) {
        return (VideoResolution) Enum.valueOf(VideoResolution.class, str);
    }

    public VideoResolution(String str, int i, int i2) {
        this.minSide = i2;
    }
}
