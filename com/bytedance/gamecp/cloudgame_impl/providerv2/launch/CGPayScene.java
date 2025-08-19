package com.bytedance.gamecp.cloudgame_impl.providerv2.launch;

import X.C100X;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CGPayScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGPayScene[] $VALUES;
    public static final C100X Companion;
    public static final CGPayScene ENJOY_CARD;
    public final int value = 0;

    public static EnumEntries<CGPayScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGPayScene[] values() {
        return (CGPayScene[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.100X] */
    static {
        CGPayScene cGPayScene = new CGPayScene();
        ENJOY_CARD = cGPayScene;
        CGPayScene[] cGPaySceneArr = {cGPayScene};
        $VALUES = cGPaySceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGPaySceneArr);
        Companion = new Object() { // from class: X.100X
        };
    }

    public static CGPayScene valueOf(String str) {
        return (CGPayScene) Enum.valueOf(CGPayScene.class, str);
    }
}
