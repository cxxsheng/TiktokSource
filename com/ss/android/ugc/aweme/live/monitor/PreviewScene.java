package com.ss.android.ugc.aweme.live.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class PreviewScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewScene[] $VALUES;
    public static final PreviewScene COMMON_FEED;
    public static final PreviewScene FAMILIAR_FEED;
    public static final PreviewScene FOLLOW_FEED;
    public static final PreviewScene LIVE_XTAB_FEED;
    public static final PreviewScene NEARBY_FEED;
    public static final PreviewScene OTHER_FEED;
    public static final PreviewScene RECOMMEND_FEED;
    public static final PreviewScene SHARE_LIVE_FEED;
    public final String scene;

    public static EnumEntries<PreviewScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static PreviewScene[] values() {
        return (PreviewScene[]) $VALUES.clone();
    }

    static {
        PreviewScene previewScene = new PreviewScene("RECOMMEND_FEED", 0, "recommend_feed");
        RECOMMEND_FEED = previewScene;
        PreviewScene previewScene2 = new PreviewScene("FOLLOW_FEED", 1, "follow_feed");
        FOLLOW_FEED = previewScene2;
        PreviewScene previewScene3 = new PreviewScene("LIVE_XTAB_FEED", 2, "live_xtab_feed");
        LIVE_XTAB_FEED = previewScene3;
        PreviewScene previewScene4 = new PreviewScene("NEARBY_FEED", 3, "nearby_feed");
        NEARBY_FEED = previewScene4;
        PreviewScene previewScene5 = new PreviewScene("FAMILIAR_FEED", 4, "familiar_feed");
        FAMILIAR_FEED = previewScene5;
        PreviewScene previewScene6 = new PreviewScene("COMMON_FEED", 5, "common_feed");
        COMMON_FEED = previewScene6;
        PreviewScene previewScene7 = new PreviewScene("SHARE_LIVE_FEED", 6, "share_live_feed");
        SHARE_LIVE_FEED = previewScene7;
        PreviewScene previewScene8 = new PreviewScene("OTHER_FEED", 7, "other_feed");
        OTHER_FEED = previewScene8;
        PreviewScene[] previewSceneArr = {previewScene, previewScene2, previewScene3, previewScene4, previewScene5, previewScene6, previewScene7, previewScene8};
        $VALUES = previewSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewSceneArr);
    }

    public static PreviewScene valueOf(String str) {
        return (PreviewScene) Enum.valueOf(PreviewScene.class, str);
    }

    public PreviewScene(String str, int i, String str2) {
        this.scene = str2;
    }
}
