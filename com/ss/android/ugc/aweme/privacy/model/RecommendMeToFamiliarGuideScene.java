package com.ss.android.ugc.aweme.privacy.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class RecommendMeToFamiliarGuideScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecommendMeToFamiliarGuideScene[] $VALUES;
    public static final RecommendMeToFamiliarGuideScene DEFAULT;
    public static final RecommendMeToFamiliarGuideScene PUBLISH_SUCCESS;
    public static final RecommendMeToFamiliarGuideScene SELF_DETAIL_PAGE;

    public static EnumEntries<RecommendMeToFamiliarGuideScene> getEntries() {
        return $ENTRIES;
    }

    public static RecommendMeToFamiliarGuideScene[] values() {
        return (RecommendMeToFamiliarGuideScene[]) $VALUES.clone();
    }

    static {
        RecommendMeToFamiliarGuideScene recommendMeToFamiliarGuideScene = new RecommendMeToFamiliarGuideScene("DEFAULT", 0);
        DEFAULT = recommendMeToFamiliarGuideScene;
        RecommendMeToFamiliarGuideScene recommendMeToFamiliarGuideScene2 = new RecommendMeToFamiliarGuideScene("PUBLISH_SUCCESS", 1);
        PUBLISH_SUCCESS = recommendMeToFamiliarGuideScene2;
        RecommendMeToFamiliarGuideScene recommendMeToFamiliarGuideScene3 = new RecommendMeToFamiliarGuideScene("SELF_DETAIL_PAGE", 2);
        SELF_DETAIL_PAGE = recommendMeToFamiliarGuideScene3;
        RecommendMeToFamiliarGuideScene[] recommendMeToFamiliarGuideSceneArr = {recommendMeToFamiliarGuideScene, recommendMeToFamiliarGuideScene2, recommendMeToFamiliarGuideScene3};
        $VALUES = recommendMeToFamiliarGuideSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recommendMeToFamiliarGuideSceneArr);
    }

    public static RecommendMeToFamiliarGuideScene valueOf(String str) {
        return (RecommendMeToFamiliarGuideScene) Enum.valueOf(RecommendMeToFamiliarGuideScene.class, str);
    }

    public RecommendMeToFamiliarGuideScene(String str, int i) {
    }
}
