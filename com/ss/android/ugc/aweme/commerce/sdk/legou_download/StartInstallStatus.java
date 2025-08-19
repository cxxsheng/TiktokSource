package com.ss.android.ugc.aweme.commerce.sdk.legou_download;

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
    public static final StartInstallStatus DOWNLOADER_ERROR;
    public static final StartInstallStatus DOWNLOAD_TASK_NULL;
    public static final StartInstallStatus SUCCESS;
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
        StartInstallStatus startInstallStatus4 = new StartInstallStatus("DOWNLOADER_ERROR", 3, "inner_error");
        DOWNLOADER_ERROR = startInstallStatus4;
        StartInstallStatus startInstallStatus5 = new StartInstallStatus("APK_IS_NOT_EXIST", 4, "apk_is_not_exist");
        APK_IS_NOT_EXIST = startInstallStatus5;
        StartInstallStatus[] startInstallStatusArr = {startInstallStatus, startInstallStatus2, startInstallStatus3, startInstallStatus4, startInstallStatus5};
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
