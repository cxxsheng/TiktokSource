package com.ss.android.ugc.aweme.tools.biz.effect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class GenericEffectMessageScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GenericEffectMessageScene[] $VALUES;
    public static final GenericEffectMessageScene EDIT;
    public static final GenericEffectMessageScene RECORD;

    public static EnumEntries<GenericEffectMessageScene> getEntries() {
        return $ENTRIES;
    }

    public static GenericEffectMessageScene[] values() {
        return (GenericEffectMessageScene[]) $VALUES.clone();
    }

    static {
        GenericEffectMessageScene genericEffectMessageScene = new GenericEffectMessageScene("RECORD", 0);
        RECORD = genericEffectMessageScene;
        GenericEffectMessageScene genericEffectMessageScene2 = new GenericEffectMessageScene("EDIT", 1);
        EDIT = genericEffectMessageScene2;
        GenericEffectMessageScene[] genericEffectMessageSceneArr = {genericEffectMessageScene, genericEffectMessageScene2};
        $VALUES = genericEffectMessageSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(genericEffectMessageSceneArr);
    }

    public static GenericEffectMessageScene valueOf(String str) {
        return (GenericEffectMessageScene) Enum.valueOf(GenericEffectMessageScene.class, str);
    }

    public GenericEffectMessageScene(String str, int i) {
    }
}
