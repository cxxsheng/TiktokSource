package com.ss.android.ugc.aweme.apibean.miniluna.idl;

import X.C2199021AvB;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class VideoQuality {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoQuality[] $VALUES;
    public static final C2199021AvB Companion;
    public static final VideoQuality H_1080;
    public static final VideoQuality H_360;
    public static final VideoQuality H_480;
    public static final VideoQuality H_540;
    public static final VideoQuality H_720;
    public final String definition;

    public static EnumEntries<VideoQuality> getEntries() {
        return $ENTRIES;
    }

    public final String getDefinition() {
        return this.definition;
    }

    public static VideoQuality[] values() {
        return (VideoQuality[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1AvB] */
    static {
        VideoQuality videoQuality = new VideoQuality("H_360", 0, "360p");
        H_360 = videoQuality;
        VideoQuality videoQuality2 = new VideoQuality("H_480", 1, "480p");
        H_480 = videoQuality2;
        VideoQuality videoQuality3 = new VideoQuality("H_540", 2, "540p");
        H_540 = videoQuality3;
        VideoQuality videoQuality4 = new VideoQuality("H_720", 3, "720p");
        H_720 = videoQuality4;
        VideoQuality videoQuality5 = new VideoQuality("H_1080", 4, "1080p");
        H_1080 = videoQuality5;
        VideoQuality[] videoQualityArr = {videoQuality, videoQuality2, videoQuality3, videoQuality4, videoQuality5};
        $VALUES = videoQualityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoQualityArr);
        Companion = new Object() { // from class: X.1AvB
        };
    }

    public static VideoQuality valueOf(String str) {
        return (VideoQuality) Enum.valueOf(VideoQuality.class, str);
    }

    public VideoQuality(String str, int i, String str2) {
        this.definition = str2;
    }
}
