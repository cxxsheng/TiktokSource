package com.ss.android.ugc.aweme.dsp.common.api.bean.dsp;

import X.C2188411Ae4;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class DspScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DspScene[] $VALUES;
    public static final DspScene COLLECT_AND_RECOMMEND_MUSIC;
    public static final DspScene COMMENT_MUSIC_FULL_SONG;
    public static final C2188411Ae4 Companion;
    public static final DspScene FULL_SONG;
    public static final DspScene MUSIC_DETAIL_FULL_SONG;
    public static final DspScene UNKNOWN;
    public final int serverValue;

    public static EnumEntries<DspScene> getEntries() {
        return $ENTRIES;
    }

    public final int getServerValue() {
        return this.serverValue;
    }

    public static DspScene[] values() {
        return (DspScene[]) $VALUES.clone();
    }

    static {
        DspScene dspScene = new DspScene("UNKNOWN", 0, -1);
        UNKNOWN = dspScene;
        DspScene dspScene2 = new DspScene("FULL_SONG", 1, 4);
        FULL_SONG = dspScene2;
        DspScene dspScene3 = new DspScene("MUSIC_DETAIL_FULL_SONG", 2, 5);
        MUSIC_DETAIL_FULL_SONG = dspScene3;
        DspScene dspScene4 = new DspScene("COMMENT_MUSIC_FULL_SONG", 3, 6);
        COMMENT_MUSIC_FULL_SONG = dspScene4;
        DspScene dspScene5 = new DspScene("COLLECT_AND_RECOMMEND_MUSIC", 4, 7);
        COLLECT_AND_RECOMMEND_MUSIC = dspScene5;
        DspScene[] dspSceneArr = {dspScene, dspScene2, dspScene3, dspScene4, dspScene5};
        $VALUES = dspSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dspSceneArr);
        Companion = new C2188411Ae4();
    }

    public static DspScene valueOf(String str) {
        return (DspScene) Enum.valueOf(DspScene.class, str);
    }

    public DspScene(String str, int i, int i2) {
        this.serverValue = i2;
    }
}
