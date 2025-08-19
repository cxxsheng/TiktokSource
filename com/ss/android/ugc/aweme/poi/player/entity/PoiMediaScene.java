package com.ss.android.ugc.aweme.poi.player.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class PoiMediaScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiMediaScene[] $VALUES;
    public static final PoiMediaScene SCENE_REC_FOOD;
    public static final PoiMediaScene SCENIC_BIG_PHOTO_LIST;
    public static final PoiMediaScene SCENIC_SPOT_FOOD;
    public final int scene;

    public static EnumEntries<PoiMediaScene> getEntries() {
        return $ENTRIES;
    }

    public final int getScene() {
        return this.scene;
    }

    public static PoiMediaScene[] values() {
        return (PoiMediaScene[]) $VALUES.clone();
    }

    static {
        PoiMediaScene poiMediaScene = new PoiMediaScene("SCENE_REC_FOOD", 0, 1);
        SCENE_REC_FOOD = poiMediaScene;
        PoiMediaScene poiMediaScene2 = new PoiMediaScene("SCENIC_SPOT_FOOD", 1, 2);
        SCENIC_SPOT_FOOD = poiMediaScene2;
        PoiMediaScene poiMediaScene3 = new PoiMediaScene("SCENIC_BIG_PHOTO_LIST", 2, 99999);
        SCENIC_BIG_PHOTO_LIST = poiMediaScene3;
        PoiMediaScene[] poiMediaSceneArr = {poiMediaScene, poiMediaScene2, poiMediaScene3};
        $VALUES = poiMediaSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiMediaSceneArr);
    }

    public static PoiMediaScene valueOf(String str) {
        return (PoiMediaScene) Enum.valueOf(PoiMediaScene.class, str);
    }

    public PoiMediaScene(String str, int i, int i2) {
        this.scene = i2;
    }
}
