package com.bytedance.dux.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class PadAdaptScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadAdaptScene[] $VALUES;
    public static final PadAdaptScene ACTION_PANEL;
    public static final PadAdaptScene BASIC_PANEL;
    public static final PadAdaptScene BOTTOM_NOTICE;
    public static final PadAdaptScene DIALOG;
    public static final PadAdaptScene FILTER_PANEL;
    public static final PadAdaptScene INFO_PANEL;
    public static final PadAdaptScene PANEL;
    public static final PadAdaptScene PICKER_PANEL;
    public static final PadAdaptScene PUSH;
    public static final PadAdaptScene SELECTION_PANEL;

    public static EnumEntries<PadAdaptScene> getEntries() {
        return $ENTRIES;
    }

    public static PadAdaptScene[] values() {
        return (PadAdaptScene[]) $VALUES.clone();
    }

    static {
        PadAdaptScene padAdaptScene = new PadAdaptScene("PUSH", 0);
        PUSH = padAdaptScene;
        PadAdaptScene padAdaptScene2 = new PadAdaptScene("BOTTOM_NOTICE", 1);
        BOTTOM_NOTICE = padAdaptScene2;
        PadAdaptScene padAdaptScene3 = new PadAdaptScene("DIALOG", 2);
        DIALOG = padAdaptScene3;
        PadAdaptScene padAdaptScene4 = new PadAdaptScene("PANEL", 3);
        PANEL = padAdaptScene4;
        PadAdaptScene padAdaptScene5 = new PadAdaptScene("INFO_PANEL", 4);
        INFO_PANEL = padAdaptScene5;
        PadAdaptScene padAdaptScene6 = new PadAdaptScene("PICKER_PANEL", 5);
        PICKER_PANEL = padAdaptScene6;
        PadAdaptScene padAdaptScene7 = new PadAdaptScene("ACTION_PANEL", 6);
        ACTION_PANEL = padAdaptScene7;
        PadAdaptScene padAdaptScene8 = new PadAdaptScene("FILTER_PANEL", 7);
        FILTER_PANEL = padAdaptScene8;
        PadAdaptScene padAdaptScene9 = new PadAdaptScene("BASIC_PANEL", 8);
        BASIC_PANEL = padAdaptScene9;
        PadAdaptScene padAdaptScene10 = new PadAdaptScene("SELECTION_PANEL", 9);
        SELECTION_PANEL = padAdaptScene10;
        PadAdaptScene[] padAdaptSceneArr = {padAdaptScene, padAdaptScene2, padAdaptScene3, padAdaptScene4, padAdaptScene5, padAdaptScene6, padAdaptScene7, padAdaptScene8, padAdaptScene9, padAdaptScene10};
        $VALUES = padAdaptSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padAdaptSceneArr);
    }

    public static PadAdaptScene valueOf(String str) {
        return (PadAdaptScene) Enum.valueOf(PadAdaptScene.class, str);
    }

    public PadAdaptScene(String str, int i) {
    }
}
