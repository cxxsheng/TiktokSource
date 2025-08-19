package com.ss.android.ugc.aweme.im.sdk.chat.menu.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MenuBarAuditStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MenuBarAuditStatus[] $VALUES;
    public static final MenuBarAuditStatus AUDITING;
    public static final MenuBarAuditStatus EXPIRED;
    public static final MenuBarAuditStatus FAILED;
    public static final MenuBarAuditStatus SUCCESS;
    public final int status;

    public static EnumEntries<MenuBarAuditStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static MenuBarAuditStatus[] values() {
        return (MenuBarAuditStatus[]) $VALUES.clone();
    }

    static {
        MenuBarAuditStatus menuBarAuditStatus = new MenuBarAuditStatus("SUCCESS", 0, 1);
        SUCCESS = menuBarAuditStatus;
        MenuBarAuditStatus menuBarAuditStatus2 = new MenuBarAuditStatus("AUDITING", 1, 2);
        AUDITING = menuBarAuditStatus2;
        MenuBarAuditStatus menuBarAuditStatus3 = new MenuBarAuditStatus("FAILED", 2, 3);
        FAILED = menuBarAuditStatus3;
        MenuBarAuditStatus menuBarAuditStatus4 = new MenuBarAuditStatus("EXPIRED", 3, 4);
        EXPIRED = menuBarAuditStatus4;
        MenuBarAuditStatus[] menuBarAuditStatusArr = {menuBarAuditStatus, menuBarAuditStatus2, menuBarAuditStatus3, menuBarAuditStatus4};
        $VALUES = menuBarAuditStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(menuBarAuditStatusArr);
    }

    public static MenuBarAuditStatus valueOf(String str) {
        return (MenuBarAuditStatus) Enum.valueOf(MenuBarAuditStatus.class, str);
    }

    public MenuBarAuditStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
