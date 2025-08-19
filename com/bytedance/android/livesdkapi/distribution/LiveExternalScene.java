package com.bytedance.android.livesdkapi.distribution;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LiveExternalScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveExternalScene[] $VALUES;
    public static final LiveExternalScene SCENE_ECOM_SHOP_MULTI;
    public static final LiveExternalScene SCENE_PREVIEW_DETAIL;
    public final String scene;

    public static EnumEntries<LiveExternalScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static LiveExternalScene[] values() {
        return (LiveExternalScene[]) $VALUES.clone();
    }

    static {
        LiveExternalScene liveExternalScene = new LiveExternalScene("SCENE_ECOM_SHOP_MULTI", 0, "SCENE_ECOM_SHOP_MULTI");
        SCENE_ECOM_SHOP_MULTI = liveExternalScene;
        LiveExternalScene liveExternalScene2 = new LiveExternalScene("SCENE_PREVIEW_DETAIL", 1, "SCENE_PREVIEW_DETAIL");
        SCENE_PREVIEW_DETAIL = liveExternalScene2;
        LiveExternalScene[] liveExternalSceneArr = {liveExternalScene, liveExternalScene2};
        $VALUES = liveExternalSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveExternalSceneArr);
    }

    public static LiveExternalScene valueOf(String str) {
        return (LiveExternalScene) Enum.valueOf(LiveExternalScene.class, str);
    }

    public LiveExternalScene(String str, int i, String str2) {
        this.scene = str2;
    }
}
