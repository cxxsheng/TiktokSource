package com.ss.android.ugc.aweme.im.abtest;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FillingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FillingType[] $VALUES;
    public static final FillingType COUNT;
    public static final FillingType PASSIVE_USER;
    public static final FillingType SENDER;
    public final String value;

    public static EnumEntries<FillingType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static FillingType[] values() {
        return (FillingType[]) $VALUES.clone();
    }

    static {
        FillingType fillingType = new FillingType("COUNT", 0, "msg_count");
        COUNT = fillingType;
        FillingType fillingType2 = new FillingType("SENDER", 1, "sender");
        SENDER = fillingType2;
        FillingType fillingType3 = new FillingType("PASSIVE_USER", 2, "passive_user");
        PASSIVE_USER = fillingType3;
        FillingType[] fillingTypeArr = {fillingType, fillingType2, fillingType3};
        $VALUES = fillingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fillingTypeArr);
    }

    public static FillingType valueOf(String str) {
        return (FillingType) Enum.valueOf(FillingType.class, str);
    }

    public FillingType(String str, int i, String str2) {
        this.value = str2;
    }
}
