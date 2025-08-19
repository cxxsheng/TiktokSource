package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class StartInstallStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StartInstallStatus[] $VALUES;
    public static final StartInstallStatus APK_IS_NOT_EXIST;
    public static final StartInstallStatus APP_BACKGROUND;
    public static final StartInstallStatus DOWNLOAD_TASK_NULL;
    public static final StartInstallStatus HAS_DO_INSTALLATION;
    public static final StartInstallStatus LUNA_INSTALLED;
    public static final StartInstallStatus SESSION_INSTALL_DEVICE_ERROR;
    public static final StartInstallStatus SUCCESS;
    public static final StartInstallStatus SYS_INSTALL_ERROR;
    public final String value;

    public static EnumEntries<StartInstallStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static StartInstallStatus[] values() {
        return (StartInstallStatus[]) $VALUES.clone();
    }

    static {
        StartInstallStatus startInstallStatus = new StartInstallStatus("SUCCESS", 0, "success");
        SUCCESS = startInstallStatus;
        StartInstallStatus startInstallStatus2 = new StartInstallStatus("APP_BACKGROUND", 1, "app_background");
        APP_BACKGROUND = startInstallStatus2;
        StartInstallStatus startInstallStatus3 = new StartInstallStatus("DOWNLOAD_TASK_NULL", 2, "download_task_null");
        DOWNLOAD_TASK_NULL = startInstallStatus3;
        StartInstallStatus startInstallStatus4 = new StartInstallStatus("LUNA_INSTALLED", 3, "luna_installed");
        LUNA_INSTALLED = startInstallStatus4;
        StartInstallStatus startInstallStatus5 = new StartInstallStatus("HAS_DO_INSTALLATION", 4, "has_do_installation");
        HAS_DO_INSTALLATION = startInstallStatus5;
        StartInstallStatus startInstallStatus6 = new StartInstallStatus("APK_IS_NOT_EXIST", 5, "apk_is_not_exist");
        APK_IS_NOT_EXIST = startInstallStatus6;
        StartInstallStatus startInstallStatus7 = new StartInstallStatus("SYS_INSTALL_ERROR", 6, "sys_install_error");
        SYS_INSTALL_ERROR = startInstallStatus7;
        StartInstallStatus startInstallStatus8 = new StartInstallStatus("SESSION_INSTALL_DEVICE_ERROR", 7, "session_install_device_error");
        SESSION_INSTALL_DEVICE_ERROR = startInstallStatus8;
        StartInstallStatus[] startInstallStatusArr = {startInstallStatus, startInstallStatus2, startInstallStatus3, startInstallStatus4, startInstallStatus5, startInstallStatus6, startInstallStatus7, startInstallStatus8};
        $VALUES = startInstallStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(startInstallStatusArr);
    }

    public static StartInstallStatus valueOf(String str) {
        return (StartInstallStatus) Enum.valueOf(StartInstallStatus.class, str);
    }

    public StartInstallStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
