package com.ss.android.ugc.aweme.recall;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class RecallPersonalRecommendScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecallPersonalRecommendScene[] $VALUES;
    public static final RecallPersonalRecommendScene HOME_NEARBY_DIALOG;
    public static final RecallPersonalRecommendScene HOME_RECOMMEND_DIALOG;
    public static final RecallPersonalRecommendScene PROFILE_BAR;

    public static EnumEntries<RecallPersonalRecommendScene> getEntries() {
        return $ENTRIES;
    }

    public static RecallPersonalRecommendScene[] values() {
        return (RecallPersonalRecommendScene[]) $VALUES.clone();
    }

    static {
        RecallPersonalRecommendScene recallPersonalRecommendScene = new RecallPersonalRecommendScene("HOME_RECOMMEND_DIALOG", 0);
        HOME_RECOMMEND_DIALOG = recallPersonalRecommendScene;
        RecallPersonalRecommendScene recallPersonalRecommendScene2 = new RecallPersonalRecommendScene("HOME_NEARBY_DIALOG", 1);
        HOME_NEARBY_DIALOG = recallPersonalRecommendScene2;
        RecallPersonalRecommendScene recallPersonalRecommendScene3 = new RecallPersonalRecommendScene("PROFILE_BAR", 2);
        PROFILE_BAR = recallPersonalRecommendScene3;
        RecallPersonalRecommendScene[] recallPersonalRecommendSceneArr = {recallPersonalRecommendScene, recallPersonalRecommendScene2, recallPersonalRecommendScene3};
        $VALUES = recallPersonalRecommendSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recallPersonalRecommendSceneArr);
    }

    public static RecallPersonalRecommendScene valueOf(String str) {
        return (RecallPersonalRecommendScene) Enum.valueOf(RecallPersonalRecommendScene.class, str);
    }

    public RecallPersonalRecommendScene(String str, int i) {
    }
}
