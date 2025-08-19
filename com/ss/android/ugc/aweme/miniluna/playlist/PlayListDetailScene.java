package com.ss.android.ugc.aweme.miniluna.playlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PlayListDetailScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayListDetailScene[] $VALUES;
    public static final PlayListDetailScene Default;
    public static final PlayListDetailScene MINI_DAILY_PLAYLIST;
    public static final PlayListDetailScene SOCIAL_RELATION;
    public final int value;

    public static EnumEntries<PlayListDetailScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PlayListDetailScene[] values() {
        return (PlayListDetailScene[]) $VALUES.clone();
    }

    static {
        PlayListDetailScene playListDetailScene = new PlayListDetailScene("Default", 0, 0);
        Default = playListDetailScene;
        PlayListDetailScene playListDetailScene2 = new PlayListDetailScene("MINI_DAILY_PLAYLIST", 1, 1);
        MINI_DAILY_PLAYLIST = playListDetailScene2;
        PlayListDetailScene playListDetailScene3 = new PlayListDetailScene("SOCIAL_RELATION", 2, 2);
        SOCIAL_RELATION = playListDetailScene3;
        PlayListDetailScene[] playListDetailSceneArr = {playListDetailScene, playListDetailScene2, playListDetailScene3};
        $VALUES = playListDetailSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playListDetailSceneArr);
    }

    public static PlayListDetailScene valueOf(String str) {
        return (PlayListDetailScene) Enum.valueOf(PlayListDetailScene.class, str);
    }

    public PlayListDetailScene(String str, int i, int i2) {
        this.value = i2;
    }
}
