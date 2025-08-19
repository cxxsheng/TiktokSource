package com.ss.android.ugc.aweme.pizza_impl.mob;

import X.C1790570waS;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class PzSLOMonitor extends BasePzSLO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(int i, String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("domain", domain);
        BasePzSLO.LIZIZ(i, "read_local_data", jSONObject);
    }

    public static void LJFF(List list, List list2) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PzSLOMonitor$reportUnSupportData$1(list, list2, null), 2, null);
    }

    public static void LJ(int i, int i2, String domain, String des) throws JSONException {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(des, "des");
        C1790570waS c1790570waS = C1790570waS.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("domain:");
        sb.append(domain);
        sb.append(" status:");
        sb.append(i);
        sb.append(" errorCode:");
        sb.append(i2);
        sb.append(" errorDes:");
        sb.append(des);
        c1790570waS.LIZJ("DomainDataCheck", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("domain", domain);
        jSONObject.put("error_code", i2);
        jSONObject.put("error_des", des);
        BasePzSLO.LIZIZ(i, "domain_data_request_finish", jSONObject);
    }

    public static void LIZJ(int i, String domain, String hash, long j, String cause, int i2, int i3) throws JSONException {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(cause, "cause");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("domain", domain);
        jSONObject.put("error_code", i2);
        jSONObject.put("cause", cause);
        jSONObject.put("domain_hash", hash);
        jSONObject.put("data_source", i3);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cost", j);
        BasePzSLO.LIZ("parse_local_data", i, jSONObject, jSONObject2, null);
    }
}
