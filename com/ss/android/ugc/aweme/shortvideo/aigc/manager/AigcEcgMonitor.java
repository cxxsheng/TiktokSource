package com.ss.android.ugc.aweme.shortvideo.aigc.manager;

import X.C0RLE;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ecg.Msg;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AigcEcgMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZJ(String tag, boolean z, Map map, int i) {
        String traceId;
        Map extra = map;
        if ((i & 2) != 0) {
            traceId = "";
        } else {
            traceId = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            extra = new LinkedHashMap();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (traceId.length() == 0) {
            traceId = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(traceId, "toString(...)");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append('_');
        sb.append(ThreadMethodProxy.currentThread().getName());
        Msg msg = new Msg(tag, "on_subscribe", StringBuilderCache.release(sb), System.currentTimeMillis(), 0L, new LinkedHashMap(), traceId);
        msg.getExtraMsg().putAll(extra);
        if (z) {
            CreativeMonitorExperiment.LJII("tool_performance_aigc_monitor", new ALambdaS900S0100000_16(msg, 411));
        }
        C1G59.LJIILJJIL(C0RLE.LIZIZ, tag, msg.getMsgJson().toString());
        return traceId;
    }

    public static void LIZLLL(long j, String tag, String traceId, Map extra, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append('_');
        sb.append(ThreadMethodProxy.currentThread().getName());
        Msg msg = new Msg(tag, "on_complete", StringBuilderCache.release(sb), System.currentTimeMillis(), j, new LinkedHashMap(), traceId);
        msg.getExtraMsg().putAll(extra);
        if (z) {
            CreativeMonitorExperiment.LJII("tool_performance_aigc_monitor", new ALambdaS900S0100000_16(msg, 412));
        }
        msg.getExtraMsg().putAll(extra);
        C1G59.LJIILJJIL(C0RLE.LIZIZ, tag, msg.getMsgJson().toString());
    }

    public static void LIZ(String tag, String str, long j, Integer num, String str2, boolean z, Map extra) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (str3 == null) {
            str3 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append('_');
        sb.append(ThreadMethodProxy.currentThread().getName());
        Msg msg = new Msg(tag, "on_error", StringBuilderCache.release(sb), System.currentTimeMillis(), j, new LinkedHashMap(), str3);
        if (num != null) {
            msg.getExtraMsg().put("error_code", Integer.valueOf(num.intValue()));
        }
        if (str2 != null) {
            msg.getExtraMsg().put("error_msg", str2);
        }
        msg.getExtraMsg().putAll(extra);
        if (z) {
            CreativeMonitorExperiment.LJII("tool_performance_aigc_monitor", new ALambdaS900S0100000_16(msg, 410));
        }
        C1G59.LJIILJJIL(C0RLE.LIZIZ, tag, msg.getMsgJson().toString());
    }
}
