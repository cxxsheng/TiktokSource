package com.ss.android.ugc.aweme.profile.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class SCENE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SCENE[] $VALUES;
    public static final SCENE AVATAR;
    public static final SCENE BACKGROUND_IMAGE;
    public static final SCENE BRIEF;
    public static final SCENE NICKNAME;
    public static final SCENE VERIFY;
    public final int value;

    public static EnumEntries<SCENE> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SCENE[] values() {
        return (SCENE[]) $VALUES.clone();
    }

    static {
        SCENE scene = new SCENE("BACKGROUND_IMAGE", 0, 1);
        BACKGROUND_IMAGE = scene;
        SCENE scene2 = new SCENE("AVATAR", 1, 2);
        AVATAR = scene2;
        SCENE scene3 = new SCENE("BRIEF", 2, 3);
        BRIEF = scene3;
        SCENE scene4 = new SCENE("NICKNAME", 3, 4);
        NICKNAME = scene4;
        SCENE scene5 = new SCENE("VERIFY", 4, 5);
        VERIFY = scene5;
        SCENE[] sceneArr = {scene, scene2, scene3, scene4, scene5};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
    }

    public static SCENE valueOf(String str) {
        return (SCENE) Enum.valueOf(SCENE.class, str);
    }

    public SCENE(String str, int i, int i2) {
        this.value = i2;
    }
}
