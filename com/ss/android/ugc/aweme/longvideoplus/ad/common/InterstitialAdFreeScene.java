package com.ss.android.ugc.aweme.longvideoplus.ad.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InterstitialAdFreeScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InterstitialAdFreeScene[] $VALUES;
    public static final InterstitialAdFreeScene FEED_SHARE;
    public static final InterstitialAdFreeScene LISTEN_AWEME;
    public static final InterstitialAdFreeScene NONE;
    public static final InterstitialAdFreeScene SMALL_WINDOW;
    public static final InterstitialAdFreeScene VIDEO_CAST;

    public static EnumEntries<InterstitialAdFreeScene> getEntries() {
        return $ENTRIES;
    }

    public static InterstitialAdFreeScene[] values() {
        return (InterstitialAdFreeScene[]) $VALUES.clone();
    }

    static {
        InterstitialAdFreeScene interstitialAdFreeScene = new InterstitialAdFreeScene("LISTEN_AWEME", 0);
        LISTEN_AWEME = interstitialAdFreeScene;
        InterstitialAdFreeScene interstitialAdFreeScene2 = new InterstitialAdFreeScene("VIDEO_CAST", 1);
        VIDEO_CAST = interstitialAdFreeScene2;
        InterstitialAdFreeScene interstitialAdFreeScene3 = new InterstitialAdFreeScene("SMALL_WINDOW", 2);
        SMALL_WINDOW = interstitialAdFreeScene3;
        InterstitialAdFreeScene interstitialAdFreeScene4 = new InterstitialAdFreeScene("FEED_SHARE", 3);
        FEED_SHARE = interstitialAdFreeScene4;
        InterstitialAdFreeScene interstitialAdFreeScene5 = new InterstitialAdFreeScene("NONE", 4);
        NONE = interstitialAdFreeScene5;
        InterstitialAdFreeScene[] interstitialAdFreeSceneArr = {interstitialAdFreeScene, interstitialAdFreeScene2, interstitialAdFreeScene3, interstitialAdFreeScene4, interstitialAdFreeScene5};
        $VALUES = interstitialAdFreeSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interstitialAdFreeSceneArr);
    }

    public static InterstitialAdFreeScene valueOf(String str) {
        return (InterstitialAdFreeScene) Enum.valueOf(InterstitialAdFreeScene.class, str);
    }

    public InterstitialAdFreeScene(String str, int i) {
    }
}
