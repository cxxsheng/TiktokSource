package com.ss.android.ugc.aweme.task.tribute.report;

import X.C1139620feX;
import X.InterfaceC1139630feY;
import Y.AConsumerS112S0100000_25;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.tribute.api.IPayTributeRequest;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1111200_25;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes19.dex */
public final class PayTributeReportManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String token, int i, long j, InterfaceC1139630feY callback, boolean z) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reporterProgress, token = ");
        sb.append(token);
        sb.append(", uniqueId = ");
        sb.append(j);
        sb.append(", isRetry = ");
        sb.append(z);
        sb.append(", increaseTime = ");
        sb.append(i);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("PayTributeReportManager", msg);
        long jCurrentTimeMillis = System.currentTimeMillis();
        IPayTributeRequest iPayTributeRequest = C1139620feX.LIZ;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("token", token);
        jsonObject.addProperty("unique_id", Long.valueOf(j));
        jsonObject.addProperty("incr_time", Integer.valueOf(i));
        C1139620feX.LIZ.reportAckTime(RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), jsonObject.toString())).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS0S1111200_25(token, z, callback, i, j, jCurrentTimeMillis, 0), 117), new AConsumerS112S0100000_25((Function1) new ALambdaS0S1111200_25(z, callback, jCurrentTimeMillis, token, i, j, 1), 117));
    }
}
