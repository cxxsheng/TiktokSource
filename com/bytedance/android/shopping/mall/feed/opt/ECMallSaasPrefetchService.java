package com.bytedance.android.shopping.mall.feed.opt;

import X.C0NBR;
import X.C587720Mud;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMallSaasPrefetchService {
    public final HashMap<String, Double> LIZ;
    public final TransmitHandler LIZIZ;
    public final ConcurrentHashMap<String, SaasHomepagePrefetch> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public ECMallSaasPrefetchService() {
        IHybridHostABService hostAB;
        Object value;
        HashMap<String, Double> map = new HashMap<>();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_gyl_saas_api_cache_duration", map)) != 0) {
            map = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_gyl_saas_api_cache_duration");
        sb.append(", Value: ");
        sb.append(map);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        this.LIZ = map;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECMallSaasPrefetchService_<init>_mainHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new ConcurrentHashMap<>();
    }

    public final boolean LIZ(String fetchId) {
        Intrinsics.checkNotNullParameter(fetchId, "fetchId");
        return this.LIZJ.containsKey(fetchId);
    }

    public final String LIZLLL(String str, C587720Mud extraParams) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        if (str != null && str.length() != 0 && extraParams.LIZIZ) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        } else {
            strValueOf = extraParams.LIZ;
        }
        final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ECMallSaasPrefetchService$startPrefetch$scope$1(this, strValueOf, str, extraParams, null), 2, null);
        this.LIZIZ.postDelayed(new Runnable() { // from class: X.0LPr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
            }
        }, PageSessionHandleDelay.DEFAULT);
        return strValueOf;
    }

    public static void LIZJ(String str, Map map) {
        String str2;
        String string;
        if (!Intrinsics.areEqual(str, "order_details_page") && !Intrinsics.areEqual(str, "payment_success_page")) {
            return;
        }
        String str3 = "";
        if (Intrinsics.areEqual(str, "order_details_page")) {
            str2 = "id";
        } else if (!Intrinsics.areEqual(str, "payment_success_page")) {
            str2 = "";
        } else {
            str2 = "order_id";
        }
        if (Intrinsics.areEqual(str, "order_details_page")) {
            str3 = "order_detail_001";
        } else if (Intrinsics.areEqual(str, "payment_success_page")) {
            str3 = "payment_success_001";
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object obj = linkedHashMap.get(str2);
        if (obj != null) {
            map.put("order_ids", obj);
        }
        try {
            String str4 = (String) linkedHashMap.get("entrance_info");
            Unit unit = null;
            if (str4 != null) {
                JSONObject jSONObject = new JSONObject(str4);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt != null) {
                        string = objOpt.toString();
                    } else {
                        string = null;
                    }
                    map.put(next, string);
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.op.ECMallSaasPrefetchService", "specialHandleParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        map.put("gyl_id", str3);
    }

    public final boolean LIZIZ(String fetchId, Function0 failed, Function2 success) {
        Intrinsics.checkNotNullParameter(fetchId, "fetchId");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(failed, "failed");
        SaasHomepagePrefetch saasHomepagePrefetch = this.LIZJ.get(fetchId);
        boolean z = true;
        if (saasHomepagePrefetch != null) {
            synchronized (saasHomepagePrefetch.LIZJ) {
                Pair<String, HomePageDTO> pair = saasHomepagePrefetch.LIZLLL;
                if (pair != null) {
                    success.invoke(pair.getFirst(), pair.getSecond());
                    saasHomepagePrefetch.LIZLLL = null;
                } else if (saasHomepagePrefetch.LJ) {
                    saasHomepagePrefetch.LJFF = success;
                    saasHomepagePrefetch.LJI = failed;
                    z = false;
                } else {
                    failed.invoke();
                }
            }
            this.LIZJ.remove(fetchId);
            return z;
        }
        failed.invoke();
        return true;
    }
}
