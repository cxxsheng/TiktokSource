package com.ss.android.ugc.aweme.basic.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NLynxShotScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NLynxShotScene[] $VALUES;
    public static final NLynxShotScene DIAMOND;
    public static final NLynxShotScene FEED;

    public static EnumEntries<NLynxShotScene> getEntries() {
        return $ENTRIES;
    }

    public static NLynxShotScene[] values() {
        return (NLynxShotScene[]) $VALUES.clone();
    }

    static {
        NLynxShotScene nLynxShotScene = new NLynxShotScene("DIAMOND", 0);
        DIAMOND = nLynxShotScene;
        NLynxShotScene nLynxShotScene2 = new NLynxShotScene("FEED", 1);
        FEED = nLynxShotScene2;
        NLynxShotScene[] nLynxShotSceneArr = {nLynxShotScene, nLynxShotScene2};
        $VALUES = nLynxShotSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nLynxShotSceneArr);
    }

    public static NLynxShotScene valueOf(String str) {
        return (NLynxShotScene) Enum.valueOf(NLynxShotScene.class, str);
    }

    public NLynxShotScene(String str, int i) {
    }
}
