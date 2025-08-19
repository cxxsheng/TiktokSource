package com.ss.android.ugc.aweme.im.sdk.module.widget.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class ResFetchScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResFetchScene[] $VALUES;
    public static final ResFetchScene WIDGET;
    public final String value = "widget";

    public static EnumEntries<ResFetchScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ResFetchScene[] values() {
        return (ResFetchScene[]) $VALUES.clone();
    }

    static {
        ResFetchScene resFetchScene = new ResFetchScene();
        WIDGET = resFetchScene;
        ResFetchScene[] resFetchSceneArr = {resFetchScene};
        $VALUES = resFetchSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resFetchSceneArr);
    }

    public static ResFetchScene valueOf(String str) {
        return (ResFetchScene) Enum.valueOf(ResFetchScene.class, str);
    }
}
