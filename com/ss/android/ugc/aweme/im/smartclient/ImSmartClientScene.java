package com.ss.android.ugc.aweme.im.smartclient;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class ImSmartClientScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImSmartClientScene[] $VALUES;
    public static final ImSmartClientScene HOMEPAGE_SCENE;
    public static final ImSmartClientScene INNER_PUSH_SCENE;
    public static final ImSmartClientScene MESSAGE_SCENE;
    public final String sceneName;

    public static EnumEntries<ImSmartClientScene> getEntries() {
        return $ENTRIES;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public static ImSmartClientScene[] values() {
        return (ImSmartClientScene[]) $VALUES.clone();
    }

    static {
        ImSmartClientScene imSmartClientScene = new ImSmartClientScene("MESSAGE_SCENE", 0, "message");
        MESSAGE_SCENE = imSmartClientScene;
        ImSmartClientScene imSmartClientScene2 = new ImSmartClientScene("INNER_PUSH_SCENE", 1, "inner_push");
        INNER_PUSH_SCENE = imSmartClientScene2;
        ImSmartClientScene imSmartClientScene3 = new ImSmartClientScene("HOMEPAGE_SCENE", 2, "home_page");
        HOMEPAGE_SCENE = imSmartClientScene3;
        ImSmartClientScene[] imSmartClientSceneArr = {imSmartClientScene, imSmartClientScene2, imSmartClientScene3};
        $VALUES = imSmartClientSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imSmartClientSceneArr);
    }

    public static ImSmartClientScene valueOf(String str) {
        return (ImSmartClientScene) Enum.valueOf(ImSmartClientScene.class, str);
    }

    public ImSmartClientScene(String str, int i, String str2) {
        this.sceneName = str2;
    }
}
