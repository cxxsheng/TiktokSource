package com.ss.android.ugc.aweme.feed.recommenduser.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RemoveScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RemoveScene[] $VALUES;
    public static final RemoveScene DISLIKE_THIS;
    public static final RemoveScene FOLLOW_THIS;
    public static final RemoveScene SWAP_TO_NEXT;

    public static EnumEntries<RemoveScene> getEntries() {
        return $ENTRIES;
    }

    public static RemoveScene[] values() {
        return (RemoveScene[]) $VALUES.clone();
    }

    static {
        RemoveScene removeScene = new RemoveScene("SWAP_TO_NEXT", 0);
        SWAP_TO_NEXT = removeScene;
        RemoveScene removeScene2 = new RemoveScene("FOLLOW_THIS", 1);
        FOLLOW_THIS = removeScene2;
        RemoveScene removeScene3 = new RemoveScene("DISLIKE_THIS", 2);
        DISLIKE_THIS = removeScene3;
        RemoveScene[] removeSceneArr = {removeScene, removeScene2, removeScene3};
        $VALUES = removeSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(removeSceneArr);
    }

    public static RemoveScene valueOf(String str) {
        return (RemoveScene) Enum.valueOf(RemoveScene.class, str);
    }

    public RemoveScene(String str, int i) {
    }
}
