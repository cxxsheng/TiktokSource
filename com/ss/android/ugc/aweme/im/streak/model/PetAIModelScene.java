package com.ss.android.ugc.aweme.im.streak.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class PetAIModelScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PetAIModelScene[] $VALUES;
    public static final PetAIModelScene AVATAR;
    public static final PetAIModelScene BOTH;
    public static final PetAIModelScene NAME;
    public final int value;

    public static EnumEntries<PetAIModelScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PetAIModelScene[] values() {
        return (PetAIModelScene[]) $VALUES.clone();
    }

    static {
        PetAIModelScene petAIModelScene = new PetAIModelScene("NAME", 0, 1);
        NAME = petAIModelScene;
        PetAIModelScene petAIModelScene2 = new PetAIModelScene("AVATAR", 1, 2);
        AVATAR = petAIModelScene2;
        PetAIModelScene petAIModelScene3 = new PetAIModelScene("BOTH", 2, 3);
        BOTH = petAIModelScene3;
        PetAIModelScene[] petAIModelSceneArr = {petAIModelScene, petAIModelScene2, petAIModelScene3};
        $VALUES = petAIModelSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(petAIModelSceneArr);
    }

    public static PetAIModelScene valueOf(String str) {
        return (PetAIModelScene) Enum.valueOf(PetAIModelScene.class, str);
    }

    public final boolean isContain(PetAIModelScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if ((scene.value & this.value) != 0) {
            return true;
        }
        return false;
    }

    public PetAIModelScene(String str, int i, int i2) {
        this.value = i2;
    }
}
