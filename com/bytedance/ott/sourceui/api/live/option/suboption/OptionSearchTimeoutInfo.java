package com.bytedance.ott.sourceui.api.live.option.suboption;

/* loaded from: classes48.dex */
public final class OptionSearchTimeoutInfo {
    public final Long inWifi;
    public final Long inWifiAndXsgOnly;
    public final Long inWifiXsg;

    public final Long getInWifi() {
        return this.inWifi;
    }

    public final Long getInWifiAndXsgOnly() {
        return this.inWifiAndXsgOnly;
    }

    public final Long getInWifiXsg() {
        return this.inWifiXsg;
    }

    public OptionSearchTimeoutInfo() {
        this(null, null, null);
    }

    public OptionSearchTimeoutInfo(Long l, Long l2, Long l3) {
        this.inWifi = l;
        this.inWifiXsg = l2;
        this.inWifiAndXsgOnly = l3;
    }
}
