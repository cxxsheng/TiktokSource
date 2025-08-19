package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class LunaAPKInstallType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LunaAPKInstallType[] $VALUES;
    public static final LunaAPKInstallType DEFAULT_INSTALL;
    public static final LunaAPKInstallType SESSION_INSTALL;
    public final String value;

    public static EnumEntries<LunaAPKInstallType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LunaAPKInstallType[] values() {
        return (LunaAPKInstallType[]) $VALUES.clone();
    }

    static {
        LunaAPKInstallType lunaAPKInstallType = new LunaAPKInstallType("DEFAULT_INSTALL", 0, "default_install");
        DEFAULT_INSTALL = lunaAPKInstallType;
        LunaAPKInstallType lunaAPKInstallType2 = new LunaAPKInstallType("SESSION_INSTALL", 1, "session_install");
        SESSION_INSTALL = lunaAPKInstallType2;
        LunaAPKInstallType[] lunaAPKInstallTypeArr = {lunaAPKInstallType, lunaAPKInstallType2};
        $VALUES = lunaAPKInstallTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lunaAPKInstallTypeArr);
    }

    public static LunaAPKInstallType valueOf(String str) {
        return (LunaAPKInstallType) Enum.valueOf(LunaAPKInstallType.class, str);
    }

    public LunaAPKInstallType(String str, int i, String str2) {
        this.value = str2;
    }
}
