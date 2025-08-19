package com.ss.android.ugc.aweme.privacy.permissionpanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class PermissionDialogExitWay {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermissionDialogExitWay[] $VALUES;
    public static final PermissionDialogExitWay AUTO;
    public static final PermissionDialogExitWay BACK_PRESSED;
    public static final PermissionDialogExitWay CLICK_BLANK;
    public static final PermissionDialogExitWay CLICK_CONFIRM;
    public static final PermissionDialogExitWay CLICK_CROSS;
    public static final PermissionDialogExitWay SLIDE_DOWN;
    public final String value;

    public static EnumEntries<PermissionDialogExitWay> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PermissionDialogExitWay[] values() {
        return (PermissionDialogExitWay[]) $VALUES.clone();
    }

    static {
        PermissionDialogExitWay permissionDialogExitWay = new PermissionDialogExitWay("CLICK_CONFIRM", 0, "click_confirm");
        CLICK_CONFIRM = permissionDialogExitWay;
        PermissionDialogExitWay permissionDialogExitWay2 = new PermissionDialogExitWay("CLICK_BLANK", 1, "click_blank");
        CLICK_BLANK = permissionDialogExitWay2;
        PermissionDialogExitWay permissionDialogExitWay3 = new PermissionDialogExitWay("SLIDE_DOWN", 2, "slide_down");
        SLIDE_DOWN = permissionDialogExitWay3;
        PermissionDialogExitWay permissionDialogExitWay4 = new PermissionDialogExitWay("BACK_PRESSED", 3, "back_pressed");
        BACK_PRESSED = permissionDialogExitWay4;
        PermissionDialogExitWay permissionDialogExitWay5 = new PermissionDialogExitWay("AUTO", 4, "auto");
        AUTO = permissionDialogExitWay5;
        PermissionDialogExitWay permissionDialogExitWay6 = new PermissionDialogExitWay("CLICK_CROSS", 5, "click_cross");
        CLICK_CROSS = permissionDialogExitWay6;
        PermissionDialogExitWay[] permissionDialogExitWayArr = {permissionDialogExitWay, permissionDialogExitWay2, permissionDialogExitWay3, permissionDialogExitWay4, permissionDialogExitWay5, permissionDialogExitWay6};
        $VALUES = permissionDialogExitWayArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionDialogExitWayArr);
    }

    public static PermissionDialogExitWay valueOf(String str) {
        return (PermissionDialogExitWay) Enum.valueOf(PermissionDialogExitWay.class, str);
    }

    public PermissionDialogExitWay(String str, int i, String str2) {
        this.value = str2;
    }
}
