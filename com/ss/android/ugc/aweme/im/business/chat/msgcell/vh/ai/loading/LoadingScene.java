package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class LoadingScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadingScene[] $VALUES;
    public static final LoadingScene Delete;
    public static final LoadingScene MsgArrive;
    public static final LoadingScene MsgSend;
    public static final LoadingScene MsgUpdate;
    public static final LoadingScene OpenChat;
    public static final LoadingScene Recall;
    public static final LoadingScene Refresh;
    public static final LoadingScene SayHello;

    public static EnumEntries<LoadingScene> getEntries() {
        return $ENTRIES;
    }

    public static LoadingScene[] values() {
        return (LoadingScene[]) $VALUES.clone();
    }

    static {
        LoadingScene loadingScene = new LoadingScene("MsgUpdate", 0);
        MsgUpdate = loadingScene;
        LoadingScene loadingScene2 = new LoadingScene("MsgSend", 1);
        MsgSend = loadingScene2;
        LoadingScene loadingScene3 = new LoadingScene("MsgArrive", 2);
        MsgArrive = loadingScene3;
        LoadingScene loadingScene4 = new LoadingScene("OpenChat", 3);
        OpenChat = loadingScene4;
        LoadingScene loadingScene5 = new LoadingScene("SayHello", 4);
        SayHello = loadingScene5;
        LoadingScene loadingScene6 = new LoadingScene("Refresh", 5);
        Refresh = loadingScene6;
        LoadingScene loadingScene7 = new LoadingScene("Recall", 6);
        Recall = loadingScene7;
        LoadingScene loadingScene8 = new LoadingScene("Delete", 7);
        Delete = loadingScene8;
        LoadingScene[] loadingSceneArr = {loadingScene, loadingScene2, loadingScene3, loadingScene4, loadingScene5, loadingScene6, loadingScene7, loadingScene8};
        $VALUES = loadingSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadingSceneArr);
    }

    public static LoadingScene valueOf(String str) {
        return (LoadingScene) Enum.valueOf(LoadingScene.class, str);
    }

    public LoadingScene(String str, int i) {
    }
}
