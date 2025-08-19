package com.ss.android.ugc.aweme.privacy.service.permission;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class PermissionAwemeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermissionAwemeType[] $VALUES;
    public static final PermissionAwemeType MOMENT;
    public static final PermissionAwemeType NORMAL;
    public static final PermissionAwemeType STORY;

    public static EnumEntries<PermissionAwemeType> getEntries() {
        return $ENTRIES;
    }

    public static PermissionAwemeType[] values() {
        return (PermissionAwemeType[]) $VALUES.clone();
    }

    static {
        PermissionAwemeType permissionAwemeType = new PermissionAwemeType("STORY", 0);
        STORY = permissionAwemeType;
        PermissionAwemeType permissionAwemeType2 = new PermissionAwemeType("MOMENT", 1);
        MOMENT = permissionAwemeType2;
        PermissionAwemeType permissionAwemeType3 = new PermissionAwemeType("NORMAL", 2);
        NORMAL = permissionAwemeType3;
        PermissionAwemeType[] permissionAwemeTypeArr = {permissionAwemeType, permissionAwemeType2, permissionAwemeType3};
        $VALUES = permissionAwemeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionAwemeTypeArr);
    }

    public static PermissionAwemeType valueOf(String str) {
        return (PermissionAwemeType) Enum.valueOf(PermissionAwemeType.class, str);
    }

    public PermissionAwemeType(String str, int i) {
    }
}
