package com.ss.android.ugc.aweme.common.follow;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class RecommendScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecommendScene[] $VALUES;
    public static final RecommendScene BIG_CARD;
    public static final RecommendScene CONTACTS;
    public static final RecommendScene DEFAULT;
    public static final RecommendScene HORIZONTAL;
    public static final RecommendScene VERTICAL;
    public final String value;

    public static EnumEntries<RecommendScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RecommendScene[] values() {
        return (RecommendScene[]) $VALUES.clone();
    }

    static {
        RecommendScene recommendScene = new RecommendScene("VERTICAL", 0, "recommend_card_vertical");
        VERTICAL = recommendScene;
        RecommendScene recommendScene2 = new RecommendScene("HORIZONTAL", 1, "recommend_card_horizontal");
        HORIZONTAL = recommendScene2;
        RecommendScene recommendScene3 = new RecommendScene("BIG_CARD", 2, "recommend_big_card");
        BIG_CARD = recommendScene3;
        RecommendScene recommendScene4 = new RecommendScene("CONTACTS", 3, "contact_list");
        CONTACTS = recommendScene4;
        RecommendScene recommendScene5 = new RecommendScene("DEFAULT", 4, "default");
        DEFAULT = recommendScene5;
        RecommendScene[] recommendSceneArr = {recommendScene, recommendScene2, recommendScene3, recommendScene4, recommendScene5};
        $VALUES = recommendSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recommendSceneArr);
    }

    public static RecommendScene valueOf(String str) {
        return (RecommendScene) Enum.valueOf(RecommendScene.class, str);
    }

    public RecommendScene(String str, int i, String str2) {
        this.value = str2;
    }
}
