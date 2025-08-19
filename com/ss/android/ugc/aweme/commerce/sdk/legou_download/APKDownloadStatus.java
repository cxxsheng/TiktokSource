package com.ss.android.ugc.aweme.commerce.sdk.legou_download;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class APKDownloadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ APKDownloadStatus[] $VALUES;
    public static final APKDownloadStatus Canceled;
    public static final APKDownloadStatus Fail;
    public static final APKDownloadStatus FirstStart;
    public static final APKDownloadStatus FirstSuccess;
    public static final APKDownloadStatus InstallError;
    public static final APKDownloadStatus Installed;
    public static final APKDownloadStatus Pause;
    public static final APKDownloadStatus Prepare;
    public static final APKDownloadStatus Progress;
    public static final APKDownloadStatus Retry;
    public static final APKDownloadStatus RetryDelay;
    public static final APKDownloadStatus Start;
    public static final APKDownloadStatus Success;
    public static final APKDownloadStatus install;
    public final String value;

    public static EnumEntries<APKDownloadStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static APKDownloadStatus[] values() {
        return (APKDownloadStatus[]) $VALUES.clone();
    }

    static {
        APKDownloadStatus aPKDownloadStatus = new APKDownloadStatus("FirstStart", 0, "first_start");
        FirstStart = aPKDownloadStatus;
        APKDownloadStatus aPKDownloadStatus2 = new APKDownloadStatus("Start", 1, "start");
        Start = aPKDownloadStatus2;
        APKDownloadStatus aPKDownloadStatus3 = new APKDownloadStatus("Success", 2, "success");
        Success = aPKDownloadStatus3;
        APKDownloadStatus aPKDownloadStatus4 = new APKDownloadStatus("FirstSuccess", 3, "first_success");
        FirstSuccess = aPKDownloadStatus4;
        APKDownloadStatus aPKDownloadStatus5 = new APKDownloadStatus("Fail", 4, "fail");
        Fail = aPKDownloadStatus5;
        APKDownloadStatus aPKDownloadStatus6 = new APKDownloadStatus("Pause", 5, "pause");
        Pause = aPKDownloadStatus6;
        APKDownloadStatus aPKDownloadStatus7 = new APKDownloadStatus("RetryDelay", 6, "retry_delay");
        RetryDelay = aPKDownloadStatus7;
        APKDownloadStatus aPKDownloadStatus8 = new APKDownloadStatus("Retry", 7, "retry");
        Retry = aPKDownloadStatus8;
        APKDownloadStatus aPKDownloadStatus9 = new APKDownloadStatus("Canceled", 8, "canceled");
        Canceled = aPKDownloadStatus9;
        APKDownloadStatus aPKDownloadStatus10 = new APKDownloadStatus("Prepare", 9, "prepare");
        Prepare = aPKDownloadStatus10;
        APKDownloadStatus aPKDownloadStatus11 = new APKDownloadStatus("Progress", 10, "progress");
        Progress = aPKDownloadStatus11;
        APKDownloadStatus aPKDownloadStatus12 = new APKDownloadStatus("install", 11, "install");
        install = aPKDownloadStatus12;
        APKDownloadStatus aPKDownloadStatus13 = new APKDownloadStatus("Installed", 12, "installed");
        Installed = aPKDownloadStatus13;
        APKDownloadStatus aPKDownloadStatus14 = new APKDownloadStatus("InstallError", 13, "install_error");
        InstallError = aPKDownloadStatus14;
        APKDownloadStatus[] aPKDownloadStatusArr = {aPKDownloadStatus, aPKDownloadStatus2, aPKDownloadStatus3, aPKDownloadStatus4, aPKDownloadStatus5, aPKDownloadStatus6, aPKDownloadStatus7, aPKDownloadStatus8, aPKDownloadStatus9, aPKDownloadStatus10, aPKDownloadStatus11, aPKDownloadStatus12, aPKDownloadStatus13, aPKDownloadStatus14};
        $VALUES = aPKDownloadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aPKDownloadStatusArr);
    }

    public static APKDownloadStatus valueOf(String str) {
        return (APKDownloadStatus) Enum.valueOf(APKDownloadStatus.class, str);
    }

    public APKDownloadStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
