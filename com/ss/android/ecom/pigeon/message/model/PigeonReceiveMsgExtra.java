package com.ss.android.ecom.pigeon.message.model;

import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReceiveMsgExtra;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonReceiveMsgExtra {
    public final IMProxyReceiveMsgExtra LIZ;
    public final Map<String, Long> LIZIZ;
    public long LIZJ;

    public final long getPaasReceiveMsgTsMs() {
        return this.LIZJ;
    }

    public final Map<String, Long> getTraceDurationMap() {
        return this.LIZIZ;
    }

    public PigeonReceiveMsgExtra(IMProxyReceiveMsgExtra proxyReceiveMsgExtra, Map<String, Long> traceDurationMap) {
        Intrinsics.checkNotNullParameter(proxyReceiveMsgExtra, "proxyReceiveMsgExtra");
        Intrinsics.checkNotNullParameter(traceDurationMap, "traceDurationMap");
        this.LIZ = proxyReceiveMsgExtra;
        this.LIZIZ = traceDurationMap;
    }
}
