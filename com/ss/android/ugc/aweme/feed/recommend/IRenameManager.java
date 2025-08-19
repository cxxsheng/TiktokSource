package com.ss.android.ugc.aweme.feed.recommend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes18.dex */
public interface IRenameManager {
    String LIZ(RecommendEntranceScene recommendEntranceScene);

    String LIZIZ();

    String LIZJ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RecommendEntranceScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RecommendEntranceScene[] $VALUES;
        public static final RecommendEntranceScene LONG_PRESS_PANEL;
        public static final RecommendEntranceScene SHARE_PANEL;

        public static EnumEntries<RecommendEntranceScene> getEntries() {
            return $ENTRIES;
        }

        public static RecommendEntranceScene[] values() {
            return (RecommendEntranceScene[]) $VALUES.clone();
        }

        static {
            RecommendEntranceScene recommendEntranceScene = new RecommendEntranceScene("LONG_PRESS_PANEL", 0);
            LONG_PRESS_PANEL = recommendEntranceScene;
            RecommendEntranceScene recommendEntranceScene2 = new RecommendEntranceScene("SHARE_PANEL", 1);
            SHARE_PANEL = recommendEntranceScene2;
            RecommendEntranceScene[] recommendEntranceSceneArr = {recommendEntranceScene, recommendEntranceScene2};
            $VALUES = recommendEntranceSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(recommendEntranceSceneArr);
        }

        public static RecommendEntranceScene valueOf(String str) {
            return (RecommendEntranceScene) Enum.valueOf(RecommendEntranceScene.class, str);
        }

        public RecommendEntranceScene(String str, int i) {
        }
    }
}
