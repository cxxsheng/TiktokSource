package com.ss.android.ugc.aweme.dsp.download;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LunaNotificationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LunaNotificationType[] $VALUES;
    public static final LunaNotificationType COLD_START_APK_CACHE;
    public static final LunaNotificationType COLD_START_DOWNLOAD;
    public static final LunaNotificationType COLD_START_FILE_CACHE;
    public final String value;

    public static EnumEntries<LunaNotificationType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LunaNotificationType[] values() {
        return (LunaNotificationType[]) $VALUES.clone();
    }

    static {
        LunaNotificationType lunaNotificationType = new LunaNotificationType("COLD_START_FILE_CACHE", 0, "cold_start_file_cache");
        COLD_START_FILE_CACHE = lunaNotificationType;
        LunaNotificationType lunaNotificationType2 = new LunaNotificationType("COLD_START_APK_CACHE", 1, "cold_start_apk_cache");
        COLD_START_APK_CACHE = lunaNotificationType2;
        LunaNotificationType lunaNotificationType3 = new LunaNotificationType("COLD_START_DOWNLOAD", 2, "cold_start_download");
        COLD_START_DOWNLOAD = lunaNotificationType3;
        LunaNotificationType[] lunaNotificationTypeArr = {lunaNotificationType, lunaNotificationType2, lunaNotificationType3};
        $VALUES = lunaNotificationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lunaNotificationTypeArr);
    }

    public static LunaNotificationType valueOf(String str) {
        return (LunaNotificationType) Enum.valueOf(LunaNotificationType.class, str);
    }

    public LunaNotificationType(String str, int i, String str2) {
        this.value = str2;
    }
}
