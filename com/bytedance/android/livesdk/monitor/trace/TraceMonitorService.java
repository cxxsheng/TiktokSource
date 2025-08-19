package com.bytedance.android.livesdk.monitor.trace;

import com.bytedance.android.live.base.UplinkService;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface TraceMonitorService {
    @UplinkService(10009)
    @POST
    Observable<Unit> monitorEvent(@Header("IM-Uplink-Rate-Limit-Keys") String str, @Body JSONObject jSONObject);
}
