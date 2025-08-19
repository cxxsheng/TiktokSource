package com.ss.android.ugc.aweme.inspire.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class CollectScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectScene[] $VALUES;
    public static final CollectScene EDIT_TEMPLATE_COLLECT_TAB;
    public static final CollectScene INSPIRE_COLLECT_TAB;
    public static final CollectScene PROFILE_COLLECT_TAB;
    public final int value;

    public static EnumEntries<CollectScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CollectScene[] values() {
        return (CollectScene[]) $VALUES.clone();
    }

    static {
        CollectScene collectScene = new CollectScene("INSPIRE_COLLECT_TAB", 0, 0);
        INSPIRE_COLLECT_TAB = collectScene;
        CollectScene collectScene2 = new CollectScene("PROFILE_COLLECT_TAB", 1, 1);
        PROFILE_COLLECT_TAB = collectScene2;
        CollectScene collectScene3 = new CollectScene("EDIT_TEMPLATE_COLLECT_TAB", 2, 2);
        EDIT_TEMPLATE_COLLECT_TAB = collectScene3;
        CollectScene[] collectSceneArr = {collectScene, collectScene2, collectScene3};
        $VALUES = collectSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectSceneArr);
    }

    public static CollectScene valueOf(String str) {
        return (CollectScene) Enum.valueOf(CollectScene.class, str);
    }

    public CollectScene(String str, int i, int i2) {
        this.value = i2;
    }
}
