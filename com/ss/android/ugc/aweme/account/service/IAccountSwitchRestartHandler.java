package com.ss.android.ugc.aweme.account.service;

import X.C801430VPe;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public interface IAccountSwitchRestartHandler {
    void LIZ(C801430VPe c801430VPe);

    AvoidRestartData LIZIZ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SwitchFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SwitchFrom[] $VALUES;
        public static final SwitchFrom DOUYIN_PAY_CCM_ENTRY_PAGE;
        public static final SwitchFrom DOUYIN_PAY_SIGN;
        public static final SwitchFrom LIVE_MORE_FUNCTION_PANEL;
        public static final SwitchFrom LIVE_PERSONAL_CENTER;
        public final String value;

        public static EnumEntries<SwitchFrom> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static SwitchFrom[] values() {
            return (SwitchFrom[]) $VALUES.clone();
        }

        static {
            SwitchFrom switchFrom = new SwitchFrom("LIVE_MORE_FUNCTION_PANEL", 0, "live_more_function_panel");
            LIVE_MORE_FUNCTION_PANEL = switchFrom;
            SwitchFrom switchFrom2 = new SwitchFrom("LIVE_PERSONAL_CENTER", 1, "live_personal_center");
            LIVE_PERSONAL_CENTER = switchFrom2;
            SwitchFrom switchFrom3 = new SwitchFrom("DOUYIN_PAY_SIGN", 2, "cjpay_credit_sign");
            DOUYIN_PAY_SIGN = switchFrom3;
            SwitchFrom switchFrom4 = new SwitchFrom("DOUYIN_PAY_CCM_ENTRY_PAGE", 3, "ccm_entry_page");
            DOUYIN_PAY_CCM_ENTRY_PAGE = switchFrom4;
            SwitchFrom[] switchFromArr = {switchFrom, switchFrom2, switchFrom3, switchFrom4};
            $VALUES = switchFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(switchFromArr);
        }

        public static SwitchFrom valueOf(String str) {
            return (SwitchFrom) Enum.valueOf(SwitchFrom.class, str);
        }

        public SwitchFrom(String str, int i, String str2) {
            this.value = str2;
        }
    }
}
