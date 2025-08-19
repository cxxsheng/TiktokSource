package com.ss.android.ugc.awemepushapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PermissionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermissionType[] $VALUES;
    public static final PermissionType PERMISSION_TYPE_CUSTOMIZED;
    public static final PermissionType PERMISSION_TYPE_FUNCTIONAL;
    public static final PermissionType PERMISSION_TYPE_SINGLE_SCENE;
    public final String type;

    public static EnumEntries<PermissionType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PermissionType[] values() {
        return (PermissionType[]) $VALUES.clone();
    }

    static {
        PermissionType permissionType = new PermissionType("PERMISSION_TYPE_FUNCTIONAL", 0, "functional");
        PERMISSION_TYPE_FUNCTIONAL = permissionType;
        PermissionType permissionType2 = new PermissionType("PERMISSION_TYPE_CUSTOMIZED", 1, "customized");
        PERMISSION_TYPE_CUSTOMIZED = permissionType2;
        PermissionType permissionType3 = new PermissionType("PERMISSION_TYPE_SINGLE_SCENE", 2, "permission_single_scene");
        PERMISSION_TYPE_SINGLE_SCENE = permissionType3;
        PermissionType[] permissionTypeArr = {permissionType, permissionType2, permissionType3};
        $VALUES = permissionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionTypeArr);
    }

    public static PermissionType valueOf(String str) {
        return (PermissionType) Enum.valueOf(PermissionType.class, str);
    }

    public PermissionType(String str, int i, String str2) {
        this.type = str2;
    }
}
