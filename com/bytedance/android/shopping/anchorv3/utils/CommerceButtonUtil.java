package com.bytedance.android.shopping.anchorv3.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes53.dex */
public final class CommerceButtonUtil {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ButtonStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ButtonStatus[] $VALUES;
        public static final ButtonStatus APPOINTMENT;
        public static final ButtonStatus CAN_BUY;
        public static final ButtonStatus OFF_SALE;
        public static final ButtonStatus PRE_SELL;
        public static final ButtonStatus SEC_KILL;
        public static final ButtonStatus SELL_OUT;
        public final String type;

        public static EnumEntries<ButtonStatus> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static ButtonStatus[] values() {
            return (ButtonStatus[]) $VALUES.clone();
        }

        static {
            ButtonStatus buttonStatus = new ButtonStatus("CAN_BUY", 0, "0");
            CAN_BUY = buttonStatus;
            ButtonStatus buttonStatus2 = new ButtonStatus("SELL_OUT", 1, ProfileManager.VERSION);
            SELL_OUT = buttonStatus2;
            ButtonStatus buttonStatus3 = new ButtonStatus("PRE_SELL", 2, "2");
            PRE_SELL = buttonStatus3;
            ButtonStatus buttonStatus4 = new ButtonStatus("OFF_SALE", 3, "3");
            OFF_SALE = buttonStatus4;
            ButtonStatus buttonStatus5 = new ButtonStatus("SEC_KILL", 4, "4");
            SEC_KILL = buttonStatus5;
            ButtonStatus buttonStatus6 = new ButtonStatus("APPOINTMENT", 5, "5");
            APPOINTMENT = buttonStatus6;
            ButtonStatus[] buttonStatusArr = {buttonStatus, buttonStatus2, buttonStatus3, buttonStatus4, buttonStatus5, buttonStatus6};
            $VALUES = buttonStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(buttonStatusArr);
        }

        public static ButtonStatus valueOf(String str) {
            return (ButtonStatus) Enum.valueOf(ButtonStatus.class, str);
        }

        public ButtonStatus(String str, int i, String str2) {
            this.type = str2;
        }
    }
}
