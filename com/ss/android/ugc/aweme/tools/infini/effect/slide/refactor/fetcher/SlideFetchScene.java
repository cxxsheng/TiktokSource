package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.fetcher;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SlideFetchScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlideFetchScene[] $VALUES;
    public static final SlideFetchScene FETCH_DATA_LIST;
    public static final SlideFetchScene FETCH_INSERT_DATA;

    public static EnumEntries<SlideFetchScene> getEntries() {
        return $ENTRIES;
    }

    public static SlideFetchScene[] values() {
        return (SlideFetchScene[]) $VALUES.clone();
    }

    static {
        SlideFetchScene slideFetchScene = new SlideFetchScene("FETCH_DATA_LIST", 0);
        FETCH_DATA_LIST = slideFetchScene;
        SlideFetchScene slideFetchScene2 = new SlideFetchScene("FETCH_INSERT_DATA", 1);
        FETCH_INSERT_DATA = slideFetchScene2;
        SlideFetchScene[] slideFetchSceneArr = {slideFetchScene, slideFetchScene2};
        $VALUES = slideFetchSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slideFetchSceneArr);
    }

    public static SlideFetchScene valueOf(String str) {
        return (SlideFetchScene) Enum.valueOf(SlideFetchScene.class, str);
    }

    public SlideFetchScene(String str, int i) {
    }
}
