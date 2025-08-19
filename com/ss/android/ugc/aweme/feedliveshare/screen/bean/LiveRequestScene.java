package com.ss.android.ugc.aweme.feedliveshare.screen.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class LiveRequestScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveRequestScene[] $VALUES;
    public static final LiveRequestScene FEED;
    public static final LiveRequestScene PANEL;
    public final int value;

    public static EnumEntries<LiveRequestScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LiveRequestScene[] values() {
        return (LiveRequestScene[]) $VALUES.clone();
    }

    static {
        LiveRequestScene liveRequestScene = new LiveRequestScene("PANEL", 0, 0);
        PANEL = liveRequestScene;
        LiveRequestScene liveRequestScene2 = new LiveRequestScene("FEED", 1, 1);
        FEED = liveRequestScene2;
        LiveRequestScene[] liveRequestSceneArr = {liveRequestScene, liveRequestScene2};
        $VALUES = liveRequestSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveRequestSceneArr);
    }

    public static LiveRequestScene valueOf(String str) {
        return (LiveRequestScene) Enum.valueOf(LiveRequestScene.class, str);
    }

    public LiveRequestScene(String str, int i, int i2) {
        this.value = i2;
    }
}
