package com.ss.android.ugc.aweme.mix.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class SCENE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SCENE[] $VALUES;
    public static final SCENE DETAIL;
    public static final SCENE DIALOG;
    public static final SCENE DOWNLOAD;

    public static EnumEntries<SCENE> getEntries() {
        return $ENTRIES;
    }

    public final boolean isDetail() {
        if (this == DETAIL) {
            return true;
        }
        return false;
    }

    public final boolean isDialog() {
        if (this == DIALOG) {
            return true;
        }
        return false;
    }

    public final boolean isDownload() {
        if (this == DOWNLOAD) {
            return true;
        }
        return false;
    }

    public static SCENE[] values() {
        return (SCENE[]) $VALUES.clone();
    }

    static {
        SCENE scene = new SCENE("DETAIL", 0);
        DETAIL = scene;
        SCENE scene2 = new SCENE("DIALOG", 1);
        DIALOG = scene2;
        SCENE scene3 = new SCENE("DOWNLOAD", 2);
        DOWNLOAD = scene3;
        SCENE[] sceneArr = {scene, scene2, scene3};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
    }

    public static SCENE valueOf(String str) {
        return (SCENE) Enum.valueOf(SCENE.class, str);
    }

    public SCENE(String str, int i) {
    }
}
