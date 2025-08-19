package com.ss.android.ugc.aweme.framework.storage.util;

import X.C115M;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class SceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SceneType[] $VALUES;
    public static final C115M Companion;
    public static final SceneType FOLLOWER_LIST;
    public final int value = 1;

    public static EnumEntries<SceneType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SceneType[] values() {
        return (SceneType[]) $VALUES.clone();
    }

    static {
        SceneType sceneType = new SceneType();
        FOLLOWER_LIST = sceneType;
        SceneType[] sceneTypeArr = {sceneType};
        $VALUES = sceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneTypeArr);
        Companion = new C115M();
    }

    public static SceneType valueOf(String str) {
        return (SceneType) Enum.valueOf(SceneType.class, str);
    }
}
