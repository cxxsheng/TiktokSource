package com.ss.android.ugc.aweme.payment.perf;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class LynxViewPageName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxViewPageName[] $VALUES;
    public static final LynxViewPageName ENT_BILL_CARD;
    public final String value = "ent_bill_card";

    public static EnumEntries<LynxViewPageName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LynxViewPageName[] values() {
        return (LynxViewPageName[]) $VALUES.clone();
    }

    static {
        LynxViewPageName lynxViewPageName = new LynxViewPageName();
        ENT_BILL_CARD = lynxViewPageName;
        LynxViewPageName[] lynxViewPageNameArr = {lynxViewPageName};
        $VALUES = lynxViewPageNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxViewPageNameArr);
    }

    public static LynxViewPageName valueOf(String str) {
        return (LynxViewPageName) Enum.valueOf(LynxViewPageName.class, str);
    }
}
