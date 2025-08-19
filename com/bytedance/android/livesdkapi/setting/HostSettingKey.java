package com.bytedance.android.livesdkapi.setting;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class HostSettingKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HostSettingKey[] $VALUES;
    public static final HostSettingKey LIVE_EXCHANGE_AUTHORIZATION_ALERT_TEXT;
    public static final HostSettingKey LIVE_EXCHANGE_AUTHORIZE_ENABLE;
    public static final HostSettingKey LIVE_HARDWARD_DECODE_BYTEVC1_ENABLE;
    public static final HostSettingKey LIVE_HARDWARE_DECODE_H264_ENABLE;
    public static final HostSettingKey LIVE_SAAS_CASH_EXCHANGE_ENABLE;
    public static final HostSettingKey LIVE_SAAS_CASH_EXCHANGE_ENTER_TEXT;
    public static final HostSettingKey LIVE_SAAS_CASH_EXCHANGE_NEW_STYLE;
    public static final HostSettingKey LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TEXT;
    public static final HostSettingKey LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TITLE;
    public static final HostSettingKey LIVE_SAAS_CASH_EXCHANGE_TIPS;
    public static final HostSettingKey LIVE_SAAS_EXCHANGE_HOST_NAME;
    public final String key;

    public static EnumEntries<HostSettingKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static HostSettingKey[] values() {
        return (HostSettingKey[]) $VALUES.clone();
    }

    static {
        HostSettingKey hostSettingKey = new HostSettingKey("LIVE_SAAS_CASH_EXCHANGE_ENABLE", 0, "live_saas_cash_exchange_enable");
        LIVE_SAAS_CASH_EXCHANGE_ENABLE = hostSettingKey;
        HostSettingKey hostSettingKey2 = new HostSettingKey("LIVE_SAAS_CASH_EXCHANGE_NEW_STYLE", 1, "live_saas_cash_exchange_new_style");
        LIVE_SAAS_CASH_EXCHANGE_NEW_STYLE = hostSettingKey2;
        HostSettingKey hostSettingKey3 = new HostSettingKey("LIVE_SAAS_CASH_EXCHANGE_ENTER_TEXT", 2, "live_saas_cash_exchange_enter_text");
        LIVE_SAAS_CASH_EXCHANGE_ENTER_TEXT = hostSettingKey3;
        HostSettingKey hostSettingKey4 = new HostSettingKey("LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TITLE", 3, "live_saas_cash_exchange_pay_dialog_title");
        LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TITLE = hostSettingKey4;
        HostSettingKey hostSettingKey5 = new HostSettingKey("LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TEXT", 4, "live_saas_cash_exchange_pay_dialog_text");
        LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TEXT = hostSettingKey5;
        HostSettingKey hostSettingKey6 = new HostSettingKey("LIVE_SAAS_CASH_EXCHANGE_TIPS", 5, "live_saas_cash_exchange_tips");
        LIVE_SAAS_CASH_EXCHANGE_TIPS = hostSettingKey6;
        HostSettingKey hostSettingKey7 = new HostSettingKey("LIVE_EXCHANGE_AUTHORIZE_ENABLE", 6, "live_saas_cash_exchange_enable_authorize");
        LIVE_EXCHANGE_AUTHORIZE_ENABLE = hostSettingKey7;
        HostSettingKey hostSettingKey8 = new HostSettingKey("LIVE_EXCHANGE_AUTHORIZATION_ALERT_TEXT", 7, "live_saas_cash_exchange_authorize_alert_text");
        LIVE_EXCHANGE_AUTHORIZATION_ALERT_TEXT = hostSettingKey8;
        HostSettingKey hostSettingKey9 = new HostSettingKey("LIVE_SAAS_EXCHANGE_HOST_NAME", 8, "live_saas_exchange_host_name");
        LIVE_SAAS_EXCHANGE_HOST_NAME = hostSettingKey9;
        HostSettingKey hostSettingKey10 = new HostSettingKey("LIVE_HARDWARE_DECODE_H264_ENABLE", 9, "live_hardware_decode_h264_enable");
        LIVE_HARDWARE_DECODE_H264_ENABLE = hostSettingKey10;
        HostSettingKey hostSettingKey11 = new HostSettingKey("LIVE_HARDWARD_DECODE_BYTEVC1_ENABLE", 10, "live_hardward_decode_bytevc1_enable");
        LIVE_HARDWARD_DECODE_BYTEVC1_ENABLE = hostSettingKey11;
        HostSettingKey[] hostSettingKeyArr = {hostSettingKey, hostSettingKey2, hostSettingKey3, hostSettingKey4, hostSettingKey5, hostSettingKey6, hostSettingKey7, hostSettingKey8, hostSettingKey9, hostSettingKey10, hostSettingKey11};
        $VALUES = hostSettingKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hostSettingKeyArr);
    }

    public static HostSettingKey valueOf(String str) {
        return (HostSettingKey) Enum.valueOf(HostSettingKey.class, str);
    }

    public HostSettingKey(String str, int i, String str2) {
        this.key = str2;
    }
}
