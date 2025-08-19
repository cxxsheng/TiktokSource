package com.bytedance.android.livesdk.livecommerce.promotionlist.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class LivePromotionListScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePromotionListScene[] $VALUES;
    public static final LivePromotionListScene INSTANT_RETAIL_FUSION;
    public static final LivePromotionListScene NORMAL;
    public final int scene;

    public static EnumEntries<LivePromotionListScene> getEntries() {
        return $ENTRIES;
    }

    public final int getScene() {
        return this.scene;
    }

    public static LivePromotionListScene[] values() {
        return (LivePromotionListScene[]) $VALUES.clone();
    }

    static {
        LivePromotionListScene livePromotionListScene = new LivePromotionListScene("NORMAL", 0, 0);
        NORMAL = livePromotionListScene;
        LivePromotionListScene livePromotionListScene2 = new LivePromotionListScene("INSTANT_RETAIL_FUSION", 1, 1);
        INSTANT_RETAIL_FUSION = livePromotionListScene2;
        LivePromotionListScene[] livePromotionListSceneArr = {livePromotionListScene, livePromotionListScene2};
        $VALUES = livePromotionListSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(livePromotionListSceneArr);
    }

    public static LivePromotionListScene valueOf(String str) {
        return (LivePromotionListScene) Enum.valueOf(LivePromotionListScene.class, str);
    }

    public LivePromotionListScene(String str, int i, int i2) {
        this.scene = i2;
    }
}
