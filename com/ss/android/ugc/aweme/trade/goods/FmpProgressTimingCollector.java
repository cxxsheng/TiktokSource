package com.ss.android.ugc.aweme.trade.goods;

import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS12S0100200_9;
import kotlin.jvm.internal.ALambdaS130S1000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes32.dex */
public final class FmpProgressTimingCollector {
    public final Map<String, Long> LIZ = new ConcurrentHashMap();
    public volatile boolean LIZIZ;

    public final long LIZIZ(String str) {
        Long l = (Long) ((ConcurrentHashMap) this.LIZ).get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final void LIZJ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!this.LIZIZ && !((ConcurrentHashMap) this.LIZ).containsKey(eventName)) {
            new ALambdaS130S1000000_37(eventName, 7);
            ((ConcurrentHashMap) this.LIZ).put(eventName, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    public final Map<String, String> LIZ(long j, long j2) {
        this.LIZIZ = true;
        if (((ConcurrentHashMap) this.LIZ).isEmpty()) {
            return null;
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("waitDitoRspDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(LIZIZ("gotDitoResp") - j, 0L))), TuplesKt.to("clientRenderDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(j2 - LIZIZ("gotDitoResp"), 0L))), TuplesKt.to("updateBodyPostDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(LIZIZ("updateBodyData") - LIZIZ("updateBodyContainer"), 0L))), TuplesKt.to("footerRenderWaitDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(LIZIZ("startLoadFooter") - LIZIZ("gotDitoResp"), 0L))), TuplesKt.to("floatRenderWaitDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(LIZIZ("startLoadFloat") - LIZIZ("gotDitoResp"), 0L))), TuplesKt.to("headerRenderWaitDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(LIZIZ("startLoadHeader") - LIZIZ("gotDitoResp"), 0L))), TuplesKt.to("bodyRenderWaitDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(LIZIZ("startLoadBody") - LIZIZ("gotDitoResp"), 0L))));
        ((ConcurrentHashMap) this.LIZ).clear();
        new ALambdaS12S0100200_9(j2, j, mapMutableMapOf, 1);
        return mapMutableMapOf;
    }
}
