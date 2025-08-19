package com.ss.android.ugc.aweme.lvideo.theater.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class RecommendVideoScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecommendVideoScene[] $VALUES;
    public static final RecommendVideoScene PAD_THEATER;
    public static final RecommendVideoScene PHONE_THEATER;
    public final int sceneValue;

    public static EnumEntries<RecommendVideoScene> getEntries() {
        return $ENTRIES;
    }

    public final int getSceneValue() {
        return this.sceneValue;
    }

    public static RecommendVideoScene[] values() {
        return (RecommendVideoScene[]) $VALUES.clone();
    }

    static {
        RecommendVideoScene recommendVideoScene = new RecommendVideoScene("PHONE_THEATER", 0, 0);
        PHONE_THEATER = recommendVideoScene;
        RecommendVideoScene recommendVideoScene2 = new RecommendVideoScene("PAD_THEATER", 1, 1);
        PAD_THEATER = recommendVideoScene2;
        RecommendVideoScene[] recommendVideoSceneArr = {recommendVideoScene, recommendVideoScene2};
        $VALUES = recommendVideoSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recommendVideoSceneArr);
    }

    public static RecommendVideoScene valueOf(String str) {
        return (RecommendVideoScene) Enum.valueOf(RecommendVideoScene.class, str);
    }

    public RecommendVideoScene(String str, int i, int i2) {
        this.sceneValue = i2;
    }
}
