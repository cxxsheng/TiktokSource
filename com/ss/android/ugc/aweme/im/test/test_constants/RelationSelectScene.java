package com.ss.android.ugc.aweme.im.test.test_constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class RelationSelectScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RelationSelectScene[] $VALUES;
    public static final RelationSelectScene CREATE_GROUP;
    public static final RelationSelectScene SEND_MSG;

    public static EnumEntries<RelationSelectScene> getEntries() {
        return $ENTRIES;
    }

    public static RelationSelectScene[] values() {
        return (RelationSelectScene[]) $VALUES.clone();
    }

    static {
        RelationSelectScene relationSelectScene = new RelationSelectScene("SEND_MSG", 0);
        SEND_MSG = relationSelectScene;
        RelationSelectScene relationSelectScene2 = new RelationSelectScene("CREATE_GROUP", 1);
        CREATE_GROUP = relationSelectScene2;
        RelationSelectScene[] relationSelectSceneArr = {relationSelectScene, relationSelectScene2};
        $VALUES = relationSelectSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(relationSelectSceneArr);
    }

    public static RelationSelectScene valueOf(String str) {
        return (RelationSelectScene) Enum.valueOf(RelationSelectScene.class, str);
    }

    public RelationSelectScene(String str, int i) {
    }
}
