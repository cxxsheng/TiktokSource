package com.ss.android.ugc.aweme.ml.llm.download;

import android.os.SystemClock;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LangDownloadMetricUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(774));

    public static void LIZ(boolean z, String modelName, String reason, int i, int i2) {
        if ((i2 & 16) != 0) {
            i = -1;
        }
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!z) {
            SystemClock.currentThreadTimeMillis();
            ((Keva) LIZ.getValue()).getLong("last_update_time", -1L);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(reason);
        sb.append("");
        sb.append((String) null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("event_llm_trigger_download", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("success", String.valueOf(z)), TuplesKt.to("model", modelName), TuplesKt.to("downloaded_ratio", ""), TuplesKt.to("message", StringBuilderCache.release(sb)), TuplesKt.to("code", String.valueOf(i))), "com.ss.android.ugc.aweme.ml.llm.download.LangDownloadMetricUtil", "com.ss.android.ugc.aweme.ml.llm.download.LangDownloadMetricUtil", "triggerDownload", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Throwable;)V", "0");
    }
}
