package com.ss.android.ugc.aweme.im.sdk.msgdetail.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class Reason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Reason[] $VALUES;
    public static final Reason DECRYPT_ERROR;
    public static final Reason NET_ERROR;
    public static final Reason PARAM_ERROR;
    public static final Reason SAVE_ERROR;

    public static EnumEntries<Reason> getEntries() {
        return $ENTRIES;
    }

    public static Reason[] values() {
        return (Reason[]) $VALUES.clone();
    }

    static {
        Reason reason = new Reason("NET_ERROR", 0);
        NET_ERROR = reason;
        Reason reason2 = new Reason("DECRYPT_ERROR", 1);
        DECRYPT_ERROR = reason2;
        Reason reason3 = new Reason("PARAM_ERROR", 2);
        PARAM_ERROR = reason3;
        Reason reason4 = new Reason("SAVE_ERROR", 3);
        SAVE_ERROR = reason4;
        Reason[] reasonArr = {reason, reason2, reason3, reason4};
        $VALUES = reasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reasonArr);
    }

    public static Reason valueOf(String str) {
        return (Reason) Enum.valueOf(Reason.class, str);
    }

    public Reason(String str, int i) {
    }
}
