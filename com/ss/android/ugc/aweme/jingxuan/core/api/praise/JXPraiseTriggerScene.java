package com.ss.android.ugc.aweme.jingxuan.core.api.praise;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class JXPraiseTriggerScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JXPraiseTriggerScene[] $VALUES;
    public static final JXPraiseTriggerScene COLLECT;
    public static final JXPraiseTriggerScene DIGG;
    public static final JXPraiseTriggerScene SHARE;
    public final String key;

    public static EnumEntries<JXPraiseTriggerScene> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static JXPraiseTriggerScene[] values() {
        return (JXPraiseTriggerScene[]) $VALUES.clone();
    }

    static {
        JXPraiseTriggerScene jXPraiseTriggerScene = new JXPraiseTriggerScene("DIGG", 0, "like");
        DIGG = jXPraiseTriggerScene;
        JXPraiseTriggerScene jXPraiseTriggerScene2 = new JXPraiseTriggerScene("COLLECT", 1, "favourite");
        COLLECT = jXPraiseTriggerScene2;
        JXPraiseTriggerScene jXPraiseTriggerScene3 = new JXPraiseTriggerScene("SHARE", 2, "share");
        SHARE = jXPraiseTriggerScene3;
        JXPraiseTriggerScene[] jXPraiseTriggerSceneArr = {jXPraiseTriggerScene, jXPraiseTriggerScene2, jXPraiseTriggerScene3};
        $VALUES = jXPraiseTriggerSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jXPraiseTriggerSceneArr);
    }

    public static JXPraiseTriggerScene valueOf(String str) {
        return (JXPraiseTriggerScene) Enum.valueOf(JXPraiseTriggerScene.class, str);
    }

    public JXPraiseTriggerScene(String str, int i, String str2) {
        this.key = str2;
    }
}
