package com.ss.android.ugc.aweme.im.picker.rips.list.content;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class PayloadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PayloadType[] $VALUES;
    public static final PayloadType BUTTON_STATE;
    public static final PayloadType CHECKBOX;
    public static final PayloadType IS_ENABLE;
    public final int type;

    public static EnumEntries<PayloadType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PayloadType[] values() {
        return (PayloadType[]) $VALUES.clone();
    }

    static {
        PayloadType payloadType = new PayloadType("CHECKBOX", 0, 0);
        CHECKBOX = payloadType;
        PayloadType payloadType2 = new PayloadType("IS_ENABLE", 1, 1);
        IS_ENABLE = payloadType2;
        PayloadType payloadType3 = new PayloadType("BUTTON_STATE", 2, 2);
        BUTTON_STATE = payloadType3;
        PayloadType[] payloadTypeArr = {payloadType, payloadType2, payloadType3};
        $VALUES = payloadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(payloadTypeArr);
    }

    public static PayloadType valueOf(String str) {
        return (PayloadType) Enum.valueOf(PayloadType.class, str);
    }

    public PayloadType(String str, int i, int i2) {
        this.type = i2;
    }
}
