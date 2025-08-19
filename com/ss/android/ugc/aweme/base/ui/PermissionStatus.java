package com.ss.android.ugc.aweme.base.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PermissionStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermissionStatus[] $VALUES;
    public static final PermissionStatus CLOSE_FRIEND;
    public static final PermissionStatus DEFAULT;
    public static final PermissionStatus FRIEND_VISIBLE;

    public static EnumEntries<PermissionStatus> getEntries() {
        return $ENTRIES;
    }

    public static PermissionStatus[] values() {
        return (PermissionStatus[]) $VALUES.clone();
    }

    static {
        PermissionStatus permissionStatus = new PermissionStatus("DEFAULT", 0);
        DEFAULT = permissionStatus;
        PermissionStatus permissionStatus2 = new PermissionStatus("FRIEND_VISIBLE", 1);
        FRIEND_VISIBLE = permissionStatus2;
        PermissionStatus permissionStatus3 = new PermissionStatus("CLOSE_FRIEND", 2);
        CLOSE_FRIEND = permissionStatus3;
        PermissionStatus[] permissionStatusArr = {permissionStatus, permissionStatus2, permissionStatus3};
        $VALUES = permissionStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionStatusArr);
    }

    public static PermissionStatus valueOf(String str) {
        return (PermissionStatus) Enum.valueOf(PermissionStatus.class, str);
    }

    public PermissionStatus(String str, int i) {
    }
}
