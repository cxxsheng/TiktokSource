package com.ss.android.ugc.aweme.search.component.ui.input.content;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class SendBtnType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SendBtnType[] $VALUES;
    public static final SendBtnType GONE;
    public static final SendBtnType HALF_ALPHA;
    public static final SendBtnType NORMAL;

    public static EnumEntries<SendBtnType> getEntries() {
        return $ENTRIES;
    }

    public static SendBtnType[] values() {
        return (SendBtnType[]) $VALUES.clone();
    }

    static {
        SendBtnType sendBtnType = new SendBtnType("NORMAL", 0);
        NORMAL = sendBtnType;
        SendBtnType sendBtnType2 = new SendBtnType("HALF_ALPHA", 1);
        HALF_ALPHA = sendBtnType2;
        SendBtnType sendBtnType3 = new SendBtnType("GONE", 2);
        GONE = sendBtnType3;
        SendBtnType[] sendBtnTypeArr = {sendBtnType, sendBtnType2, sendBtnType3};
        $VALUES = sendBtnTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sendBtnTypeArr);
    }

    public static SendBtnType valueOf(String str) {
        return (SendBtnType) Enum.valueOf(SendBtnType.class, str);
    }

    public SendBtnType(String str, int i) {
    }
}
