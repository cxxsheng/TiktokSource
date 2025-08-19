package com.ss.android.ugc.aweme.social.gif;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class GifScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GifScene[] $VALUES;
    public static final GifScene QUICK_GIF;
    public static final GifScene SEARCH_GIF;

    public static EnumEntries<GifScene> getEntries() {
        return $ENTRIES;
    }

    public static GifScene[] values() {
        return (GifScene[]) $VALUES.clone();
    }

    static {
        GifScene gifScene = new GifScene("QUICK_GIF", 0);
        QUICK_GIF = gifScene;
        GifScene gifScene2 = new GifScene("SEARCH_GIF", 1);
        SEARCH_GIF = gifScene2;
        GifScene[] gifSceneArr = {gifScene, gifScene2};
        $VALUES = gifSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gifSceneArr);
    }

    public static GifScene valueOf(String str) {
        return (GifScene) Enum.valueOf(GifScene.class, str);
    }

    public GifScene(String str, int i) {
    }
}
