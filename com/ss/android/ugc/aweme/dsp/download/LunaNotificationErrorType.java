package com.ss.android.ugc.aweme.dsp.download;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class LunaNotificationErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LunaNotificationErrorType[] $VALUES;
    public static final LunaNotificationErrorType DOWNLOADED_RESUME_COUNT_FREQ;
    public static final LunaNotificationErrorType DOWNLOADED_RESUME_TIME_FREQ;
    public static final LunaNotificationErrorType DOWNLOADING_RESUME_FREQ;
    public static final LunaNotificationErrorType INSTALLED;
    public static final LunaNotificationErrorType LAST_DOWNLOAD_ID_NULL;
    public static final LunaNotificationErrorType LAST_DOWNLOAD_STATUS_ERROR;
    public static final LunaNotificationErrorType LAST_DOWNLOAD_STATUS_PAUSE;
    public static final LunaNotificationErrorType NONE;
    public final String value;

    public static EnumEntries<LunaNotificationErrorType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LunaNotificationErrorType[] values() {
        return (LunaNotificationErrorType[]) $VALUES.clone();
    }

    static {
        LunaNotificationErrorType lunaNotificationErrorType = new LunaNotificationErrorType("NONE", 0, "none");
        NONE = lunaNotificationErrorType;
        LunaNotificationErrorType lunaNotificationErrorType2 = new LunaNotificationErrorType("INSTALLED", 1, "installed");
        INSTALLED = lunaNotificationErrorType2;
        LunaNotificationErrorType lunaNotificationErrorType3 = new LunaNotificationErrorType("LAST_DOWNLOAD_STATUS_PAUSE", 2, "last_download_status_pause");
        LAST_DOWNLOAD_STATUS_PAUSE = lunaNotificationErrorType3;
        LunaNotificationErrorType lunaNotificationErrorType4 = new LunaNotificationErrorType("LAST_DOWNLOAD_STATUS_ERROR", 3, "last_download_status_error");
        LAST_DOWNLOAD_STATUS_ERROR = lunaNotificationErrorType4;
        LunaNotificationErrorType lunaNotificationErrorType5 = new LunaNotificationErrorType("LAST_DOWNLOAD_ID_NULL", 4, "last_download_id_null");
        LAST_DOWNLOAD_ID_NULL = lunaNotificationErrorType5;
        LunaNotificationErrorType lunaNotificationErrorType6 = new LunaNotificationErrorType("DOWNLOADING_RESUME_FREQ", 5, "downloading_resume_freq");
        DOWNLOADING_RESUME_FREQ = lunaNotificationErrorType6;
        LunaNotificationErrorType lunaNotificationErrorType7 = new LunaNotificationErrorType("DOWNLOADED_RESUME_COUNT_FREQ", 6, "downloaded_resume_count_freq");
        DOWNLOADED_RESUME_COUNT_FREQ = lunaNotificationErrorType7;
        LunaNotificationErrorType lunaNotificationErrorType8 = new LunaNotificationErrorType("DOWNLOADED_RESUME_TIME_FREQ", 7, "downloaded_resume_time_freq");
        DOWNLOADED_RESUME_TIME_FREQ = lunaNotificationErrorType8;
        LunaNotificationErrorType[] lunaNotificationErrorTypeArr = {lunaNotificationErrorType, lunaNotificationErrorType2, lunaNotificationErrorType3, lunaNotificationErrorType4, lunaNotificationErrorType5, lunaNotificationErrorType6, lunaNotificationErrorType7, lunaNotificationErrorType8};
        $VALUES = lunaNotificationErrorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lunaNotificationErrorTypeArr);
    }

    public static LunaNotificationErrorType valueOf(String str) {
        return (LunaNotificationErrorType) Enum.valueOf(LunaNotificationErrorType.class, str);
    }

    public LunaNotificationErrorType(String str, int i, String str2) {
        this.value = str2;
    }
}
