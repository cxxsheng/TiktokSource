package com.bytedance.frameworks.baselib.netx.partner.monitor;

import X.C1292250jci;
import X.InterfaceC1292290jcm;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class PartnerMonitor implements InterfaceC1292290jcm {
    public static final PartnerMonitor LIZ = new PartnerMonitor();

    @Override // X.InterfaceC1292290jcm
    public final void LIZIZ(SsResponse<?> response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC1292290jcm
    public final void LJII(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.InterfaceC1292290jcm
    public final void LJIIIZ(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.InterfaceC1292290jcm
    public final void onException(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC1292290jcm
    public final void LIZLLL(Request request, SsResponse<?> ssResponse, Throwable th) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    public static void LJIIJ(C1292250jci c1292250jci, String str, String str2) throws JSONException {
        c1292250jci.LJI.clear();
        HashMap<String, Long> sumValue = c1292250jci.LJI;
        C1292250jci.LIZIZ(sumValue, c1292250jci.LIZJ);
        C1292250jci.LIZIZ(sumValue, c1292250jci.LIZLLL);
        C1292250jci.LIZIZ(sumValue, c1292250jci.LJ);
        C1292250jci.LIZIZ(sumValue, c1292250jci.LJFF);
        Intrinsics.checkNotNullParameter(sumValue, "$this$sumValue");
        Iterator<Map.Entry<String, Long>> it = sumValue.entrySet().iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += it.next().getValue().longValue();
        }
        JSONObject jSONObjectPut = new JSONObject().put("all_handler_duration", jLongValue).put("chain_proceed_duration", c1292250jci.LIZ).put("partner_interceptor_duration", c1292250jci.LIZIZ).put("partner_interceptor_self_duration", c1292250jci.LIZIZ - c1292250jci.LIZ).put("partner_process_duration", (c1292250jci.LIZIZ - jLongValue) - c1292250jci.LIZ);
        for (Map.Entry<String, Long> entry : c1292250jci.LIZJ.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(entry.getKey());
            sb.append('_');
            sb.append("request");
            sb.append("_duration");
            jSONObjectPut.put(StringBuilderCache.release(sb), entry.getValue().longValue());
        }
        for (Map.Entry<String, Long> entry2 : c1292250jci.LIZLLL.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(entry2.getKey());
            sb2.append('_');
            sb2.append("response");
            sb2.append("_duration");
            jSONObjectPut.put(StringBuilderCache.release(sb2), entry2.getValue().longValue());
        }
        for (Map.Entry<String, Long> entry3 : c1292250jci.LJ.entrySet()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(entry3.getKey());
            sb3.append('_');
            sb3.append(BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            sb3.append("_duration");
            jSONObjectPut.put(StringBuilderCache.release(sb3), entry3.getValue().longValue());
        }
        for (Map.Entry<String, Long> entry4 : c1292250jci.LJFF.entrySet()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(entry4.getKey());
            sb4.append('_');
            sb4.append("block");
            sb4.append("_duration");
            jSONObjectPut.put(StringBuilderCache.release(sb4), entry4.getValue().longValue());
        }
        ApmAgent.monitorEvent("network_partner_log", new JSONObject().put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str), jSONObjectPut, new JSONObject().put("x-tt-logid", str2));
    }
}
