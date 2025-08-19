package com.ss.android.ugc.aweme.privacy.permissionpanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class PermissionPanelScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermissionPanelScene[] $VALUES;
    public static final PermissionPanelScene DETAIL;
    public static final PermissionPanelScene DRAFT;
    public static final PermissionPanelScene EDIT_TITLE;
    public static final PermissionPanelScene LONG_PRESS_MENU;
    public static final PermissionPanelScene MODIFY;
    public static final PermissionPanelScene PUBLISH;
    public final int value;

    public static EnumEntries<PermissionPanelScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PermissionPanelScene[] values() {
        return (PermissionPanelScene[]) $VALUES.clone();
    }

    static {
        PermissionPanelScene permissionPanelScene = new PermissionPanelScene("PUBLISH", 0, 0);
        PUBLISH = permissionPanelScene;
        PermissionPanelScene permissionPanelScene2 = new PermissionPanelScene("DRAFT", 1, 1);
        DRAFT = permissionPanelScene2;
        PermissionPanelScene permissionPanelScene3 = new PermissionPanelScene("MODIFY", 2, 2);
        MODIFY = permissionPanelScene3;
        PermissionPanelScene permissionPanelScene4 = new PermissionPanelScene("DETAIL", 3, 3);
        DETAIL = permissionPanelScene4;
        PermissionPanelScene permissionPanelScene5 = new PermissionPanelScene("LONG_PRESS_MENU", 4, 4);
        LONG_PRESS_MENU = permissionPanelScene5;
        PermissionPanelScene permissionPanelScene6 = new PermissionPanelScene("EDIT_TITLE", 5, 5);
        EDIT_TITLE = permissionPanelScene6;
        PermissionPanelScene[] permissionPanelSceneArr = {permissionPanelScene, permissionPanelScene2, permissionPanelScene3, permissionPanelScene4, permissionPanelScene5, permissionPanelScene6};
        $VALUES = permissionPanelSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionPanelSceneArr);
    }

    public static PermissionPanelScene valueOf(String str) {
        return (PermissionPanelScene) Enum.valueOf(PermissionPanelScene.class, str);
    }

    public PermissionPanelScene(String str, int i, int i2) {
        this.value = i2;
    }
}
