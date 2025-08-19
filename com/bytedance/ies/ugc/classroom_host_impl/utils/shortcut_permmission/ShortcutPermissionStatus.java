package com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ShortcutPermissionStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShortcutPermissionStatus[] $VALUES;
    public static final ShortcutPermissionStatus ASK;
    public static final ShortcutPermissionStatus DENIED;
    public static final ShortcutPermissionStatus GRANTED;
    public static final ShortcutPermissionStatus UNKNOWN;

    public static EnumEntries<ShortcutPermissionStatus> getEntries() {
        return $ENTRIES;
    }

    public static ShortcutPermissionStatus[] values() {
        return (ShortcutPermissionStatus[]) $VALUES.clone();
    }

    static {
        ShortcutPermissionStatus shortcutPermissionStatus = new ShortcutPermissionStatus("DENIED", 0);
        DENIED = shortcutPermissionStatus;
        ShortcutPermissionStatus shortcutPermissionStatus2 = new ShortcutPermissionStatus("GRANTED", 1);
        GRANTED = shortcutPermissionStatus2;
        ShortcutPermissionStatus shortcutPermissionStatus3 = new ShortcutPermissionStatus("ASK", 2);
        ASK = shortcutPermissionStatus3;
        ShortcutPermissionStatus shortcutPermissionStatus4 = new ShortcutPermissionStatus("UNKNOWN", 3);
        UNKNOWN = shortcutPermissionStatus4;
        ShortcutPermissionStatus[] shortcutPermissionStatusArr = {shortcutPermissionStatus, shortcutPermissionStatus2, shortcutPermissionStatus3, shortcutPermissionStatus4};
        $VALUES = shortcutPermissionStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shortcutPermissionStatusArr);
    }

    public static ShortcutPermissionStatus valueOf(String str) {
        return (ShortcutPermissionStatus) Enum.valueOf(ShortcutPermissionStatus.class, str);
    }

    public ShortcutPermissionStatus(String str, int i) {
    }
}
