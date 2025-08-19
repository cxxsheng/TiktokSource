package com.ss.android.ugc.gamora.recorder.inspire;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class InterceptEnterFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InterceptEnterFrom[] $VALUES;
    public static final InterceptEnterFrom AICREATION;
    public static final InterceptEnterFrom INSPIRE;
    public static final InterceptEnterFrom NONE;
    public final String value;

    public static EnumEntries<InterceptEnterFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static InterceptEnterFrom[] values() {
        return (InterceptEnterFrom[]) $VALUES.clone();
    }

    static {
        InterceptEnterFrom interceptEnterFrom = new InterceptEnterFrom("NONE", 0, "none");
        NONE = interceptEnterFrom;
        InterceptEnterFrom interceptEnterFrom2 = new InterceptEnterFrom("AICREATION", 1, "aicreation");
        AICREATION = interceptEnterFrom2;
        InterceptEnterFrom interceptEnterFrom3 = new InterceptEnterFrom("INSPIRE", 2, "inspire");
        INSPIRE = interceptEnterFrom3;
        InterceptEnterFrom[] interceptEnterFromArr = {interceptEnterFrom, interceptEnterFrom2, interceptEnterFrom3};
        $VALUES = interceptEnterFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interceptEnterFromArr);
    }

    public static InterceptEnterFrom valueOf(String str) {
        return (InterceptEnterFrom) Enum.valueOf(InterceptEnterFrom.class, str);
    }

    public InterceptEnterFrom(String str, int i, String str2) {
        this.value = str2;
    }
}
