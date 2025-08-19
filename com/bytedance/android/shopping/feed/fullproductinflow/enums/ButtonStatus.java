package com.bytedance.android.shopping.feed.fullproductinflow.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ButtonStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonStatus[] $VALUES;
    public static final ButtonStatus CAN_BUY;
    public static final ButtonStatus CAN_NOT_BUY;
    public static final ButtonStatus UN_KNOWN;
    public final int status;

    public static EnumEntries<ButtonStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static ButtonStatus[] values() {
        return (ButtonStatus[]) $VALUES.clone();
    }

    static {
        ButtonStatus buttonStatus = new ButtonStatus("UN_KNOWN", 0, 0);
        UN_KNOWN = buttonStatus;
        ButtonStatus buttonStatus2 = new ButtonStatus("CAN_BUY", 1, 1);
        CAN_BUY = buttonStatus2;
        ButtonStatus buttonStatus3 = new ButtonStatus("CAN_NOT_BUY", 2, 2);
        CAN_NOT_BUY = buttonStatus3;
        ButtonStatus[] buttonStatusArr = {buttonStatus, buttonStatus2, buttonStatus3};
        $VALUES = buttonStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonStatusArr);
    }

    public static ButtonStatus valueOf(String str) {
        return (ButtonStatus) Enum.valueOf(ButtonStatus.class, str);
    }

    public ButtonStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
