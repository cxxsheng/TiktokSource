package com.ss.android.ugc.aweme.playlet.cinema.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlayletCardScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayletCardScene[] $VALUES;
    public static final PlayletCardScene MixOnly;
    public static final PlayletCardScene MixWithAweme;
    public static final PlayletCardScene SeriesOnly;
    public static final PlayletCardScene SeriesWithAweme;
    public final int value;

    public static EnumEntries<PlayletCardScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PlayletCardScene[] values() {
        return (PlayletCardScene[]) $VALUES.clone();
    }

    static {
        PlayletCardScene playletCardScene = new PlayletCardScene("SeriesOnly", 0, 1);
        SeriesOnly = playletCardScene;
        PlayletCardScene playletCardScene2 = new PlayletCardScene("SeriesWithAweme", 1, 2);
        SeriesWithAweme = playletCardScene2;
        PlayletCardScene playletCardScene3 = new PlayletCardScene("MixOnly", 2, 3);
        MixOnly = playletCardScene3;
        PlayletCardScene playletCardScene4 = new PlayletCardScene("MixWithAweme", 3, 4);
        MixWithAweme = playletCardScene4;
        PlayletCardScene[] playletCardSceneArr = {playletCardScene, playletCardScene2, playletCardScene3, playletCardScene4};
        $VALUES = playletCardSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playletCardSceneArr);
    }

    public static PlayletCardScene valueOf(String str) {
        return (PlayletCardScene) Enum.valueOf(PlayletCardScene.class, str);
    }

    public PlayletCardScene(String str, int i, int i2) {
        this.value = i2;
    }
}
