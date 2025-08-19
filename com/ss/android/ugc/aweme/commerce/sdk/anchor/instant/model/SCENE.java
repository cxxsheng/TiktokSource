package com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SCENE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SCENE[] $VALUES;
    public static final SCENE VIDEO_ANCHOR;
    public final int scene = 1;

    public static EnumEntries<SCENE> getEntries() {
        return $ENTRIES;
    }

    public final int getScene() {
        return this.scene;
    }

    public static SCENE[] values() {
        return (SCENE[]) $VALUES.clone();
    }

    static {
        SCENE scene = new SCENE();
        VIDEO_ANCHOR = scene;
        SCENE[] sceneArr = {scene};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
    }

    public static SCENE valueOf(String str) {
        return (SCENE) Enum.valueOf(SCENE.class, str);
    }
}
