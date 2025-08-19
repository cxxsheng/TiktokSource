package com.ss.android.ugc.aweme.bullet.transcode.video.player;

import X.C1684770tpo;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class VideoTranscodePlayerScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoTranscodePlayerScene[] $VALUES;
    public static final C1684770tpo Companion;
    public static final VideoTranscodePlayerScene ORIGIN_PAGE;
    public static final VideoTranscodePlayerScene TRANSCODE_PAGE;
    public final String value;

    public static EnumEntries<VideoTranscodePlayerScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static VideoTranscodePlayerScene[] values() {
        return (VideoTranscodePlayerScene[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tpo] */
    static {
        VideoTranscodePlayerScene videoTranscodePlayerScene = new VideoTranscodePlayerScene("TRANSCODE_PAGE", 0, "video_transcode_page");
        TRANSCODE_PAGE = videoTranscodePlayerScene;
        VideoTranscodePlayerScene videoTranscodePlayerScene2 = new VideoTranscodePlayerScene("ORIGIN_PAGE", 1, "video_transcode_origin_page");
        ORIGIN_PAGE = videoTranscodePlayerScene2;
        VideoTranscodePlayerScene[] videoTranscodePlayerSceneArr = {videoTranscodePlayerScene, videoTranscodePlayerScene2};
        $VALUES = videoTranscodePlayerSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoTranscodePlayerSceneArr);
        Companion = new Object() { // from class: X.0tpo
        };
    }

    public static VideoTranscodePlayerScene valueOf(String str) {
        return (VideoTranscodePlayerScene) Enum.valueOf(VideoTranscodePlayerScene.class, str);
    }

    public VideoTranscodePlayerScene(String str, int i, String str2) {
        this.value = str2;
    }
}
