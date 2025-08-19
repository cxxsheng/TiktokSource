package com.ss.android.ugc.aweme.homepage.edit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PinTopDismissReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PinTopDismissReason[] $VALUES;
    public static final PinTopDismissReason CLOSE;
    public static final PinTopDismissReason CONFIRM;
    public static final PinTopDismissReason DISMISS_AUTO;
    public static final PinTopDismissReason DISMISS_ELSE;
    public static final PinTopDismissReason NO_CONFIRM;
    public static final PinTopDismissReason TAB_SWITCH;
    public final String mobType;

    public static EnumEntries<PinTopDismissReason> getEntries() {
        return $ENTRIES;
    }

    public final String getMobType() {
        return this.mobType;
    }

    public static PinTopDismissReason[] values() {
        return (PinTopDismissReason[]) $VALUES.clone();
    }

    static {
        PinTopDismissReason pinTopDismissReason = new PinTopDismissReason("CONFIRM", 0, "confirm");
        CONFIRM = pinTopDismissReason;
        PinTopDismissReason pinTopDismissReason2 = new PinTopDismissReason("NO_CONFIRM", 1, "no_confirm");
        NO_CONFIRM = pinTopDismissReason2;
        PinTopDismissReason pinTopDismissReason3 = new PinTopDismissReason("CLOSE", 2, "close");
        CLOSE = pinTopDismissReason3;
        PinTopDismissReason pinTopDismissReason4 = new PinTopDismissReason("TAB_SWITCH", 3, "tab_switch_dismiss");
        TAB_SWITCH = pinTopDismissReason4;
        PinTopDismissReason pinTopDismissReason5 = new PinTopDismissReason("DISMISS_AUTO", 4, "dismiss");
        DISMISS_AUTO = pinTopDismissReason5;
        PinTopDismissReason pinTopDismissReason6 = new PinTopDismissReason("DISMISS_ELSE", 5, "else_dismiss");
        DISMISS_ELSE = pinTopDismissReason6;
        PinTopDismissReason[] pinTopDismissReasonArr = {pinTopDismissReason, pinTopDismissReason2, pinTopDismissReason3, pinTopDismissReason4, pinTopDismissReason5, pinTopDismissReason6};
        $VALUES = pinTopDismissReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pinTopDismissReasonArr);
    }

    public static PinTopDismissReason valueOf(String str) {
        return (PinTopDismissReason) Enum.valueOf(PinTopDismissReason.class, str);
    }

    public PinTopDismissReason(String str, int i, String str2) {
        this.mobType = str2;
    }
}
