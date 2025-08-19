package com.ss.android.ugc.aweme.privacy.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes41.dex */
public final class PermissionUsageScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermissionUsageScene[] $VALUES;
    public static final PermissionUsageScene BARRAGE;
    public static final PermissionUsageScene IM_FAIL_MSG;
    public static final PermissionUsageScene PERMISSION_DIALOG;
    public static final PermissionUsageScene SET_ITEM;
    public static final PermissionUsageScene SET_TOAST;
    public static final PermissionUsageScene SHARE_PANEL;
    public static final PermissionUsageScene STORY_FLOW;

    public static EnumEntries<PermissionUsageScene> getEntries() {
        return $ENTRIES;
    }

    public static PermissionUsageScene[] values() {
        return (PermissionUsageScene[]) $VALUES.clone();
    }

    static {
        PermissionUsageScene permissionUsageScene = new PermissionUsageScene("SET_ITEM", 0);
        SET_ITEM = permissionUsageScene;
        PermissionUsageScene permissionUsageScene2 = new PermissionUsageScene("BARRAGE", 1);
        BARRAGE = permissionUsageScene2;
        PermissionUsageScene permissionUsageScene3 = new PermissionUsageScene("PERMISSION_DIALOG", 2);
        PERMISSION_DIALOG = permissionUsageScene3;
        PermissionUsageScene permissionUsageScene4 = new PermissionUsageScene("SET_TOAST", 3);
        SET_TOAST = permissionUsageScene4;
        PermissionUsageScene permissionUsageScene5 = new PermissionUsageScene("SHARE_PANEL", 4);
        SHARE_PANEL = permissionUsageScene5;
        PermissionUsageScene permissionUsageScene6 = new PermissionUsageScene("IM_FAIL_MSG", 5);
        IM_FAIL_MSG = permissionUsageScene6;
        PermissionUsageScene permissionUsageScene7 = new PermissionUsageScene("STORY_FLOW", 6);
        STORY_FLOW = permissionUsageScene7;
        PermissionUsageScene[] permissionUsageSceneArr = {permissionUsageScene, permissionUsageScene2, permissionUsageScene3, permissionUsageScene4, permissionUsageScene5, permissionUsageScene6, permissionUsageScene7};
        $VALUES = permissionUsageSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionUsageSceneArr);
    }

    public static PermissionUsageScene valueOf(String str) {
        return (PermissionUsageScene) Enum.valueOf(PermissionUsageScene.class, str);
    }

    public PermissionUsageScene(String str, int i) {
    }
}
