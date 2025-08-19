package com.ss.android.ugc.aweme.discover.mixfeed.components.video.model.scene;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class VideoScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoScene[] $VALUES;
    public static final VideoScene AI_CHAT;
    public static final VideoScene UNKNOWN;
    public final String usageScene;

    public static EnumEntries<VideoScene> getEntries() {
        return $ENTRIES;
    }

    public final String getUsageScene() {
        return this.usageScene;
    }

    public static VideoScene[] values() {
        return (VideoScene[]) $VALUES.clone();
    }

    static {
        VideoScene videoScene = new VideoScene("UNKNOWN", 0, "unknown");
        UNKNOWN = videoScene;
        VideoScene videoScene2 = new VideoScene("AI_CHAT", 1, "ai_chat");
        AI_CHAT = videoScene2;
        VideoScene[] videoSceneArr = {videoScene, videoScene2};
        $VALUES = videoSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoSceneArr);
    }

    public static VideoScene valueOf(String str) {
        return (VideoScene) Enum.valueOf(VideoScene.class, str);
    }

    public VideoScene(String str, int i, String str2) {
        this.usageScene = str2;
    }
}
