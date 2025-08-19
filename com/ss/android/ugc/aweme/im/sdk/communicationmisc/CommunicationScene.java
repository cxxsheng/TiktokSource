package com.ss.android.ugc.aweme.im.sdk.communicationmisc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class CommunicationScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommunicationScene[] $VALUES;
    public static final CommunicationScene ColdLaunch;
    public static final CommunicationScene HotLaunch;
    public static final CommunicationScene UnkownScene;
    public final String sceneName;

    public static EnumEntries<CommunicationScene> getEntries() {
        return $ENTRIES;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public static CommunicationScene[] values() {
        return (CommunicationScene[]) $VALUES.clone();
    }

    static {
        CommunicationScene communicationScene = new CommunicationScene("UnkownScene", 0, "unkown_scene");
        UnkownScene = communicationScene;
        CommunicationScene communicationScene2 = new CommunicationScene("ColdLaunch", 1, "cold_launch");
        ColdLaunch = communicationScene2;
        CommunicationScene communicationScene3 = new CommunicationScene("HotLaunch", 2, "hot_launch");
        HotLaunch = communicationScene3;
        CommunicationScene[] communicationSceneArr = {communicationScene, communicationScene2, communicationScene3};
        $VALUES = communicationSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(communicationSceneArr);
    }

    public static CommunicationScene valueOf(String str) {
        return (CommunicationScene) Enum.valueOf(CommunicationScene.class, str);
    }

    public CommunicationScene(String str, int i, String str2) {
        this.sceneName = str2;
    }
}
