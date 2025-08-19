package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InfoOtherScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfoOtherScene[] $VALUES;
    public static final InfoOtherScene CONVERSATION_SETTINGS;
    public static final InfoOtherScene GROUP_LINK;
    public final String scene;

    public static EnumEntries<InfoOtherScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static InfoOtherScene[] values() {
        return (InfoOtherScene[]) $VALUES.clone();
    }

    static {
        InfoOtherScene infoOtherScene = new InfoOtherScene("CONVERSATION_SETTINGS", 0, "conversation_settings");
        CONVERSATION_SETTINGS = infoOtherScene;
        InfoOtherScene infoOtherScene2 = new InfoOtherScene("GROUP_LINK", 1, "group_link");
        GROUP_LINK = infoOtherScene2;
        InfoOtherScene[] infoOtherSceneArr = {infoOtherScene, infoOtherScene2};
        $VALUES = infoOtherSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infoOtherSceneArr);
    }

    public static InfoOtherScene valueOf(String str) {
        return (InfoOtherScene) Enum.valueOf(InfoOtherScene.class, str);
    }

    public InfoOtherScene(String str, int i, String str2) {
        this.scene = str2;
    }
}
