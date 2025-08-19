package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SaveSateScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SaveSateScene[] $VALUES;
    public static final SaveSateScene DRAFT_AND_PUBLISH;
    public static final SaveSateScene OTHER_LOGIC;
    public static final SaveSateScene SETTINGS_LIST;
    public static final SaveSateScene SETTINGS_LIST_ANCHORS;
    public static final SaveSateScene SETTINGS_LIST_PERMISSION;
    public static final SaveSateScene TITLE_EDITOR;
    public final String uniqueKey;

    public static EnumEntries<SaveSateScene> getEntries() {
        return $ENTRIES;
    }

    public final String getUniqueKey() {
        return this.uniqueKey;
    }

    public static SaveSateScene[] values() {
        return (SaveSateScene[]) $VALUES.clone();
    }

    static {
        SaveSateScene saveSateScene = new SaveSateScene("SETTINGS_LIST", 0, "settings_list");
        SETTINGS_LIST = saveSateScene;
        SaveSateScene saveSateScene2 = new SaveSateScene("SETTINGS_LIST_ANCHORS", 1, "settings_list_anchors");
        SETTINGS_LIST_ANCHORS = saveSateScene2;
        SaveSateScene saveSateScene3 = new SaveSateScene("SETTINGS_LIST_PERMISSION", 2, "settings_list_permission");
        SETTINGS_LIST_PERMISSION = saveSateScene3;
        SaveSateScene saveSateScene4 = new SaveSateScene("TITLE_EDITOR", 3, "title_editor");
        TITLE_EDITOR = saveSateScene4;
        SaveSateScene saveSateScene5 = new SaveSateScene("DRAFT_AND_PUBLISH", 4, "draft_and_publish");
        DRAFT_AND_PUBLISH = saveSateScene5;
        SaveSateScene saveSateScene6 = new SaveSateScene("OTHER_LOGIC", 5, "other_logic");
        OTHER_LOGIC = saveSateScene6;
        SaveSateScene[] saveSateSceneArr = {saveSateScene, saveSateScene2, saveSateScene3, saveSateScene4, saveSateScene5, saveSateScene6};
        $VALUES = saveSateSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(saveSateSceneArr);
    }

    public static SaveSateScene valueOf(String str) {
        return (SaveSateScene) Enum.valueOf(SaveSateScene.class, str);
    }

    public SaveSateScene(String str, int i, String str2) {
        this.uniqueKey = str2;
    }
}
