package com.ss.android.ugc.aweme.miniluna.vip.model;

import X.C2200281AxD;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PayChannel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PayChannel[] $VALUES;
    public static final PayChannel ALIPAY;
    public static final PayChannel BYTEPAY;
    public static final PayChannel CREDITPAY;
    public static final C2200281AxD Companion;
    public static final PayChannel UNKNOWN;
    public static final PayChannel WXPAY;
    public final String key;
    public final int value;

    public static EnumEntries<PayChannel> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getValue() {
        return this.value;
    }

    public static PayChannel[] values() {
        return (PayChannel[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1AxD] */
    static {
        PayChannel payChannel = new PayChannel("UNKNOWN", 0, "unknown", 0);
        UNKNOWN = payChannel;
        PayChannel payChannel2 = new PayChannel("ALIPAY", 1, "alipay", 3);
        ALIPAY = payChannel2;
        PayChannel payChannel3 = new PayChannel("WXPAY", 2, "weixinpay", 4);
        WXPAY = payChannel3;
        PayChannel payChannel4 = new PayChannel("BYTEPAY", 3, "bdpay", 5);
        BYTEPAY = payChannel4;
        PayChannel payChannel5 = new PayChannel("CREDITPAY", 4, "creditpay", 10);
        CREDITPAY = payChannel5;
        PayChannel[] payChannelArr = {payChannel, payChannel2, payChannel3, payChannel4, payChannel5};
        $VALUES = payChannelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(payChannelArr);
        Companion = new Object() { // from class: X.1AxD
        };
    }

    public static PayChannel valueOf(String str) {
        return (PayChannel) Enum.valueOf(PayChannel.class, str);
    }

    public PayChannel(String str, int i, String str2, int i2) {
        this.key = str2;
        this.value = i2;
    }
}
