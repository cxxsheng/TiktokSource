package com.ss.android.ugc.aweme.im.sdk.group.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SceneType[] $VALUES;
    public static final SceneType HAS_FANS_GROUP;
    public static final SceneType NO_FANS_GROUP;
    public final int type;

    public static EnumEntries<SceneType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SceneType[] values() {
        return (SceneType[]) $VALUES.clone();
    }

    static {
        SceneType sceneType = new SceneType("HAS_FANS_GROUP", 0, 0);
        HAS_FANS_GROUP = sceneType;
        SceneType sceneType2 = new SceneType("NO_FANS_GROUP", 1, 1);
        NO_FANS_GROUP = sceneType2;
        SceneType[] sceneTypeArr = {sceneType, sceneType2};
        $VALUES = sceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneTypeArr);
    }

    public static SceneType valueOf(String str) {
        return (SceneType) Enum.valueOf(SceneType.class, str);
    }

    public SceneType(String str, int i, int i2) {
        this.type = i2;
    }
}
