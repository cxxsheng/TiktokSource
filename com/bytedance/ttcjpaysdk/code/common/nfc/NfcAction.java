package com.bytedance.ttcjpaysdk.code.common.nfc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class NfcAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NfcAction[] $VALUES;
    public static final Companion Companion;
    public static final NfcAction PAY;
    public static final NfcAction RDT;
    public static final NfcAction ROUTE;
    public static final NfcAction UNKNOWN;
    public final String action;

    public static EnumEntries<NfcAction> getEntries() {
        return $ENTRIES;
    }

    public final String getAction() {
        return this.action;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public static NfcAction[] values() {
        return (NfcAction[]) $VALUES.clone();
    }

    static {
        NfcAction nfcAction = new NfcAction("PAY", 0, "pay");
        PAY = nfcAction;
        NfcAction nfcAction2 = new NfcAction("RDT", 1, "rdt");
        RDT = nfcAction2;
        NfcAction nfcAction3 = new NfcAction("ROUTE", 2, "route");
        ROUTE = nfcAction3;
        NfcAction nfcAction4 = new NfcAction("UNKNOWN", 3, "unknown");
        UNKNOWN = nfcAction4;
        NfcAction[] nfcActionArr = {nfcAction, nfcAction2, nfcAction3, nfcAction4};
        $VALUES = nfcActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nfcActionArr);
        Companion = new Companion(0);
    }

    public static NfcAction valueOf(String str) {
        return (NfcAction) Enum.valueOf(NfcAction.class, str);
    }

    public NfcAction(String str, int i, String str2) {
        this.action = str2;
    }
}
