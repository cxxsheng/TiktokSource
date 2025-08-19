package com.ss.android.ugc.awemepushapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class RedBadgeScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedBadgeScene[] $VALUES;
    public static final RedBadgeScene SCENE_COLD_LAUNCH;
    public static final RedBadgeScene SCENE_SWITCH_TO_BACKGROUND;
    public static final RedBadgeScene SCENE_SWITCH_TO_FOREGROUND;
    public final String scene;

    public static EnumEntries<RedBadgeScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static RedBadgeScene[] values() {
        return (RedBadgeScene[]) $VALUES.clone();
    }

    static {
        RedBadgeScene redBadgeScene = new RedBadgeScene("SCENE_COLD_LAUNCH", 0, "app_launch");
        SCENE_COLD_LAUNCH = redBadgeScene;
        RedBadgeScene redBadgeScene2 = new RedBadgeScene("SCENE_SWITCH_TO_BACKGROUND", 1, "switch_to_background");
        SCENE_SWITCH_TO_BACKGROUND = redBadgeScene2;
        RedBadgeScene redBadgeScene3 = new RedBadgeScene("SCENE_SWITCH_TO_FOREGROUND", 2, "switch_to_foreground");
        SCENE_SWITCH_TO_FOREGROUND = redBadgeScene3;
        RedBadgeScene[] redBadgeSceneArr = {redBadgeScene, redBadgeScene2, redBadgeScene3};
        $VALUES = redBadgeSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redBadgeSceneArr);
    }

    public static RedBadgeScene valueOf(String str) {
        return (RedBadgeScene) Enum.valueOf(RedBadgeScene.class, str);
    }

    public RedBadgeScene(String str, int i, String str2) {
        this.scene = str2;
    }
}
