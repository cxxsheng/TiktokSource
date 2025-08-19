package com.ss.android.ugc.aweme.miniluna.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CheckScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckScene[] $VALUES;
    public static final CheckScene DOWNLOAD;
    public static final CheckScene IM_PAGE;
    public static final CheckScene PLAY;
    public final int serverKey;

    public static EnumEntries<CheckScene> getEntries() {
        return $ENTRIES;
    }

    public final int getServerKey() {
        return this.serverKey;
    }

    public static CheckScene[] values() {
        return (CheckScene[]) $VALUES.clone();
    }

    static {
        CheckScene checkScene = new CheckScene("PLAY", 0, 1);
        PLAY = checkScene;
        CheckScene checkScene2 = new CheckScene("DOWNLOAD", 1, 2);
        DOWNLOAD = checkScene2;
        CheckScene checkScene3 = new CheckScene("IM_PAGE", 2, 3);
        IM_PAGE = checkScene3;
        CheckScene[] checkSceneArr = {checkScene, checkScene2, checkScene3};
        $VALUES = checkSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(checkSceneArr);
    }

    public static CheckScene valueOf(String str) {
        return (CheckScene) Enum.valueOf(CheckScene.class, str);
    }

    public CheckScene(String str, int i, int i2) {
        this.serverKey = i2;
    }
}
