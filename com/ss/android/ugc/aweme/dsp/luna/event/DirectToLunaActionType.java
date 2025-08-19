package com.ss.android.ugc.aweme.dsp.luna.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class DirectToLunaActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DirectToLunaActionType[] $VALUES;
    public static final DirectToLunaActionType CANCEL;
    public static final DirectToLunaActionType CONFIRM;
    public static final DirectToLunaActionType DOWNLOAD;
    public static final DirectToLunaActionType DOWNLOAD_PAUSE;
    public static final DirectToLunaActionType DURATION_DOWNLOAD;
    public final String value;

    public static EnumEntries<DirectToLunaActionType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DirectToLunaActionType[] values() {
        return (DirectToLunaActionType[]) $VALUES.clone();
    }

    static {
        DirectToLunaActionType directToLunaActionType = new DirectToLunaActionType("CANCEL", 0, "cancel");
        CANCEL = directToLunaActionType;
        DirectToLunaActionType directToLunaActionType2 = new DirectToLunaActionType("CONFIRM", 1, "confirm");
        CONFIRM = directToLunaActionType2;
        DirectToLunaActionType directToLunaActionType3 = new DirectToLunaActionType("DOWNLOAD", 2, "download");
        DOWNLOAD = directToLunaActionType3;
        DirectToLunaActionType directToLunaActionType4 = new DirectToLunaActionType("DOWNLOAD_PAUSE", 3, "download_pause");
        DOWNLOAD_PAUSE = directToLunaActionType4;
        DirectToLunaActionType directToLunaActionType5 = new DirectToLunaActionType("DURATION_DOWNLOAD", 4, "duration_download");
        DURATION_DOWNLOAD = directToLunaActionType5;
        DirectToLunaActionType[] directToLunaActionTypeArr = {directToLunaActionType, directToLunaActionType2, directToLunaActionType3, directToLunaActionType4, directToLunaActionType5};
        $VALUES = directToLunaActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directToLunaActionTypeArr);
    }

    public static DirectToLunaActionType valueOf(String str) {
        return (DirectToLunaActionType) Enum.valueOf(DirectToLunaActionType.class, str);
    }

    public DirectToLunaActionType(String str, int i, String str2) {
        this.value = str2;
    }
}
