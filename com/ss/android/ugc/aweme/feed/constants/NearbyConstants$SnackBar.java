package com.ss.android.ugc.aweme.feed.constants;

import java.util.HashSet;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes17.dex */
public final class NearbyConstants$SnackBar {
    public static final HashSet<String> LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TriggerScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TriggerScene[] $VALUES;
        public static final TriggerScene CLICK_POI;
        public static final TriggerScene COLLECT_ITEM;
        public static final TriggerScene COLLECT_POI;
        public static final TriggerScene MAKE_DEAL;
        public final int priority;
        public final String scene;

        public static EnumEntries<TriggerScene> getEntries() {
            return $ENTRIES;
        }

        public final int getPriority() {
            return this.priority;
        }

        public final String getScene() {
            return this.scene;
        }

        public static TriggerScene[] values() {
            return (TriggerScene[]) $VALUES.clone();
        }

        static {
            TriggerScene triggerScene = new TriggerScene("MAKE_DEAL", 0, "order", 4);
            MAKE_DEAL = triggerScene;
            TriggerScene triggerScene2 = new TriggerScene("COLLECT_ITEM", 1, "collect_product", 3);
            COLLECT_ITEM = triggerScene2;
            TriggerScene triggerScene3 = new TriggerScene("COLLECT_POI", 2, "collect_poi", 2);
            COLLECT_POI = triggerScene3;
            TriggerScene triggerScene4 = new TriggerScene("CLICK_POI", 3, "click_poi", 1);
            CLICK_POI = triggerScene4;
            TriggerScene[] triggerSceneArr = {triggerScene, triggerScene2, triggerScene3, triggerScene4};
            $VALUES = triggerSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(triggerSceneArr);
        }

        public static TriggerScene valueOf(String str) {
            return (TriggerScene) Enum.valueOf(TriggerScene.class, str);
        }

        public TriggerScene(String str, int i, String str2, int i2) {
            this.scene = str2;
            this.priority = i2;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("click_poi");
        hashSet.add("finish_video");
        LIZ = hashSet;
    }
}
