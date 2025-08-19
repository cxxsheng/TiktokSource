package com.bytedance.pia.core.metrics;

import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* loaded from: classes47.dex */
public enum MetricsType {
    EXCEPTION(BgAudioManagerClient.API_CALLBACK_EXCEPTION),
    PV("pv"),
    NSR_PERFORMANCE("nsr_worker_performance");

    public final String value;

    public String getValue() {
        return this.value;
    }

    MetricsType(String str) {
        this.value = str;
    }
}
