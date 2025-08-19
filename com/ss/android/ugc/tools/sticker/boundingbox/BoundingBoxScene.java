package com.ss.android.ugc.tools.sticker.boundingbox;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class BoundingBoxScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BoundingBoxScene[] $VALUES;
    public static final BoundingBoxScene ADV;
    public static final BoundingBoxScene DEFAULT;
    public static final BoundingBoxScene SET_TIME;
    public static final BoundingBoxScene TEXT_EDIT;

    public static EnumEntries<BoundingBoxScene> getEntries() {
        return $ENTRIES;
    }

    public static BoundingBoxScene[] values() {
        return (BoundingBoxScene[]) $VALUES.clone();
    }

    static {
        BoundingBoxScene boundingBoxScene = new BoundingBoxScene("DEFAULT", 0);
        DEFAULT = boundingBoxScene;
        BoundingBoxScene boundingBoxScene2 = new BoundingBoxScene("SET_TIME", 1);
        SET_TIME = boundingBoxScene2;
        BoundingBoxScene boundingBoxScene3 = new BoundingBoxScene("ADV", 2);
        ADV = boundingBoxScene3;
        BoundingBoxScene boundingBoxScene4 = new BoundingBoxScene("TEXT_EDIT", 3);
        TEXT_EDIT = boundingBoxScene4;
        BoundingBoxScene[] boundingBoxSceneArr = {boundingBoxScene, boundingBoxScene2, boundingBoxScene3, boundingBoxScene4};
        $VALUES = boundingBoxSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(boundingBoxSceneArr);
    }

    public static BoundingBoxScene valueOf(String str) {
        return (BoundingBoxScene) Enum.valueOf(BoundingBoxScene.class, str);
    }

    public BoundingBoxScene(String str, int i) {
    }
}
