package com.ss.android.ugc.aweme.mate.feedcard.insert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class FluencyScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FluencyScene[] $VALUES;
    public static final FluencyScene OBD_CARD_CLICK_ADD_MATE;
    public static final FluencyScene OBD_CARD_DISLIKE;
    public static final FluencyScene OBD_CARD_SELECTED;
    public static final FluencyScene OBD_CARD_UNSELECTED;
    public static final FluencyScene OBD_PAGE_SHOW;

    public static EnumEntries<FluencyScene> getEntries() {
        return $ENTRIES;
    }

    public static FluencyScene[] values() {
        return (FluencyScene[]) $VALUES.clone();
    }

    static {
        FluencyScene fluencyScene = new FluencyScene("OBD_PAGE_SHOW", 0);
        OBD_PAGE_SHOW = fluencyScene;
        FluencyScene fluencyScene2 = new FluencyScene("OBD_CARD_SELECTED", 1);
        OBD_CARD_SELECTED = fluencyScene2;
        FluencyScene fluencyScene3 = new FluencyScene("OBD_CARD_UNSELECTED", 2);
        OBD_CARD_UNSELECTED = fluencyScene3;
        FluencyScene fluencyScene4 = new FluencyScene("OBD_CARD_DISLIKE", 3);
        OBD_CARD_DISLIKE = fluencyScene4;
        FluencyScene fluencyScene5 = new FluencyScene("OBD_CARD_CLICK_ADD_MATE", 4);
        OBD_CARD_CLICK_ADD_MATE = fluencyScene5;
        FluencyScene[] fluencySceneArr = {fluencyScene, fluencyScene2, fluencyScene3, fluencyScene4, fluencyScene5};
        $VALUES = fluencySceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fluencySceneArr);
    }

    public static FluencyScene valueOf(String str) {
        return (FluencyScene) Enum.valueOf(FluencyScene.class, str);
    }

    public FluencyScene(String str, int i) {
    }
}
