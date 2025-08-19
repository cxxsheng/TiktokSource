package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ResetScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResetScene[] $VALUES;
    public static final ResetScene DATA_HOLDER;
    public static final ResetScene INIT;

    public static EnumEntries<ResetScene> getEntries() {
        return $ENTRIES;
    }

    public static ResetScene[] values() {
        return (ResetScene[]) $VALUES.clone();
    }

    static {
        ResetScene resetScene = new ResetScene("INIT", 0);
        INIT = resetScene;
        ResetScene resetScene2 = new ResetScene("DATA_HOLDER", 1);
        DATA_HOLDER = resetScene2;
        ResetScene[] resetSceneArr = {resetScene, resetScene2};
        $VALUES = resetSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resetSceneArr);
    }

    public static ResetScene valueOf(String str) {
        return (ResetScene) Enum.valueOf(ResetScene.class, str);
    }

    public ResetScene(String str, int i) {
    }
}
