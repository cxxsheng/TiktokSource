package com.ss.android.ugc.aweme.dsp.download;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class LunaAPKDownloadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LunaAPKDownloadStatus[] $VALUES;
    public static final LunaAPKDownloadStatus Canceled;
    public static final LunaAPKDownloadStatus Fail;
    public static final LunaAPKDownloadStatus FirstStart;
    public static final LunaAPKDownloadStatus FirstSuccess;
    public static final LunaAPKDownloadStatus Install;
    public static final LunaAPKDownloadStatus InstallError;
    public static final LunaAPKDownloadStatus InstallPermission;
    public static final LunaAPKDownloadStatus Installed;
    public static final LunaAPKDownloadStatus InstalledDelay;
    public static final LunaAPKDownloadStatus Installing;
    public static final LunaAPKDownloadStatus MarketInstall;
    public static final LunaAPKDownloadStatus Pause;
    public static final LunaAPKDownloadStatus Prepare;
    public static final LunaAPKDownloadStatus Progress;
    public static final LunaAPKDownloadStatus Retry;
    public static final LunaAPKDownloadStatus RetryDelay;
    public static final LunaAPKDownloadStatus Start;
    public static final LunaAPKDownloadStatus Success;
    public final String value;

    public static EnumEntries<LunaAPKDownloadStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LunaAPKDownloadStatus[] values() {
        return (LunaAPKDownloadStatus[]) $VALUES.clone();
    }

    static {
        LunaAPKDownloadStatus lunaAPKDownloadStatus = new LunaAPKDownloadStatus("FirstStart", 0, "first_start");
        FirstStart = lunaAPKDownloadStatus;
        LunaAPKDownloadStatus lunaAPKDownloadStatus2 = new LunaAPKDownloadStatus("Start", 1, "start");
        Start = lunaAPKDownloadStatus2;
        LunaAPKDownloadStatus lunaAPKDownloadStatus3 = new LunaAPKDownloadStatus("Success", 2, "success");
        Success = lunaAPKDownloadStatus3;
        LunaAPKDownloadStatus lunaAPKDownloadStatus4 = new LunaAPKDownloadStatus("FirstSuccess", 3, "first_success");
        FirstSuccess = lunaAPKDownloadStatus4;
        LunaAPKDownloadStatus lunaAPKDownloadStatus5 = new LunaAPKDownloadStatus("Fail", 4, "fail");
        Fail = lunaAPKDownloadStatus5;
        LunaAPKDownloadStatus lunaAPKDownloadStatus6 = new LunaAPKDownloadStatus("Pause", 5, "pause");
        Pause = lunaAPKDownloadStatus6;
        LunaAPKDownloadStatus lunaAPKDownloadStatus7 = new LunaAPKDownloadStatus("RetryDelay", 6, "retry_delay");
        RetryDelay = lunaAPKDownloadStatus7;
        LunaAPKDownloadStatus lunaAPKDownloadStatus8 = new LunaAPKDownloadStatus("Retry", 7, "retry");
        Retry = lunaAPKDownloadStatus8;
        LunaAPKDownloadStatus lunaAPKDownloadStatus9 = new LunaAPKDownloadStatus("Canceled", 8, "canceled");
        Canceled = lunaAPKDownloadStatus9;
        LunaAPKDownloadStatus lunaAPKDownloadStatus10 = new LunaAPKDownloadStatus("Prepare", 9, "prepare");
        Prepare = lunaAPKDownloadStatus10;
        LunaAPKDownloadStatus lunaAPKDownloadStatus11 = new LunaAPKDownloadStatus("Progress", 10, "progress");
        Progress = lunaAPKDownloadStatus11;
        LunaAPKDownloadStatus lunaAPKDownloadStatus12 = new LunaAPKDownloadStatus("Install", 11, "install");
        Install = lunaAPKDownloadStatus12;
        LunaAPKDownloadStatus lunaAPKDownloadStatus13 = new LunaAPKDownloadStatus("InstallPermission", 12, "install_permission");
        InstallPermission = lunaAPKDownloadStatus13;
        LunaAPKDownloadStatus lunaAPKDownloadStatus14 = new LunaAPKDownloadStatus("Installing", 13, "installing");
        Installing = lunaAPKDownloadStatus14;
        LunaAPKDownloadStatus lunaAPKDownloadStatus15 = new LunaAPKDownloadStatus("Installed", 14, "installed");
        Installed = lunaAPKDownloadStatus15;
        LunaAPKDownloadStatus lunaAPKDownloadStatus16 = new LunaAPKDownloadStatus("InstalledDelay", 15, "installed_delay");
        InstalledDelay = lunaAPKDownloadStatus16;
        LunaAPKDownloadStatus lunaAPKDownloadStatus17 = new LunaAPKDownloadStatus("InstallError", 16, "install_error");
        InstallError = lunaAPKDownloadStatus17;
        LunaAPKDownloadStatus lunaAPKDownloadStatus18 = new LunaAPKDownloadStatus("MarketInstall", 17, "market_install");
        MarketInstall = lunaAPKDownloadStatus18;
        LunaAPKDownloadStatus[] lunaAPKDownloadStatusArr = {lunaAPKDownloadStatus, lunaAPKDownloadStatus2, lunaAPKDownloadStatus3, lunaAPKDownloadStatus4, lunaAPKDownloadStatus5, lunaAPKDownloadStatus6, lunaAPKDownloadStatus7, lunaAPKDownloadStatus8, lunaAPKDownloadStatus9, lunaAPKDownloadStatus10, lunaAPKDownloadStatus11, lunaAPKDownloadStatus12, lunaAPKDownloadStatus13, lunaAPKDownloadStatus14, lunaAPKDownloadStatus15, lunaAPKDownloadStatus16, lunaAPKDownloadStatus17, lunaAPKDownloadStatus18};
        $VALUES = lunaAPKDownloadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lunaAPKDownloadStatusArr);
    }

    public static LunaAPKDownloadStatus valueOf(String str) {
        return (LunaAPKDownloadStatus) Enum.valueOf(LunaAPKDownloadStatus.class, str);
    }

    public LunaAPKDownloadStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
