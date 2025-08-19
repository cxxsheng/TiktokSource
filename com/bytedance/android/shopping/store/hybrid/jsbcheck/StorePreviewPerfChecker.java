package com.bytedance.android.shopping.store.hybrid.jsbcheck;

import X.C337620D5h;
import X.C371601Pr;
import X.C490101om;
import X.C602540NdR;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class StorePreviewPerfChecker {
    public static final Lazy<C371601Pr> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(408));
    public final String LIZ;
    public final IECLiveHybridComponent LIZIZ;
    public final String LIZJ;
    public final TransmitHandler LIZLLL;
    public final PreviewPerfMetric LJ;
    public C602540NdR LJFF;

    public static double LIZ(List list) {
        if (list.isEmpty()) {
            return 0.0d;
        }
        List listSorted = CollectionsKt___CollectionsKt.sorted(list);
        int size = listSorted.size();
        if (size % 2 == 1) {
            return ((Number) listSorted.get((size - 1) / 2)).doubleValue();
        }
        int i = size / 2;
        return (((Number) listSorted.get(i - 1)).doubleValue() + ((Number) listSorted.get(i)).doubleValue()) / 2;
    }

    public final void LIZIZ(ECStoreParam storeParam) {
        Boolean boolValueOf;
        JSONObject jSONObjectLJIJI;
        int iValueOf;
        boolean z;
        Map<String, Integer> mapLIZIZ;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        if (storeParam.isPreview()) {
            String str = this.LIZ;
            Lazy<C371601Pr> lazy = LJI;
            C371601Pr value = lazy.getValue();
            String strLIZLLL = null;
            if (value != null) {
                if (value.LIZ() > 0 && (mapLIZIZ = value.LIZIZ()) != null && mapLIZIZ.containsKey(str)) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
            if (C337620D5h.LJIIIIZZ(boolValueOf) && (jSONObjectLJIJI = C337620D5h.LJIJI(storeParam.getPassthroughHybrid())) != null && jSONObjectLJIJI.has("isv_unique_id")) {
                JSB jsb = this.LJ.getJsb();
                Lazy<Map<String, String>> lazy2 = StoreLynxJsbChecker.LJFF;
                String tabId = this.LIZJ;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                C490101om c490101om = StoreLynxJsbChecker.LJI.getValue().get(StoreLynxJsbChecker.LJFF.getValue().get(tabId));
                if (c490101om != null) {
                    strLIZLLL = c490101om.LIZLLL();
                }
                jsb.setSecurityConfigVersion(strLIZLLL);
                PreviewPerfMetric previewPerfMetric = this.LJ;
                C371601Pr value2 = lazy.getValue();
                if (value2 != null) {
                    iValueOf = Integer.valueOf(value2.LIZ());
                } else {
                    iValueOf = 0;
                }
                previewPerfMetric.setPerfDuration(iValueOf);
                this.LJFF = new C602540NdR(new ALambdaS898S0100000_14(this, 307));
                LIZJ(System.currentTimeMillis());
            }
        }
    }

    public final void LIZJ(final long j) {
        int iLIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        C371601Pr value = LJI.getValue();
        if (value != null) {
            iLIZ = value.LIZ();
        } else {
            iLIZ = 0;
        }
        if (jCurrentTimeMillis > iLIZ * 1000) {
            this.LJ.getCpuUsage().setAvg(Double.valueOf(CollectionsKt___CollectionsKt.averageOfDouble(this.LJ.getCpuUsage().getDetail())));
            this.LJ.getCpuUsage().setMedian(Double.valueOf(LIZ(this.LJ.getCpuUsage().getDetail())));
            this.LJ.getFps().setAvg(Double.valueOf(CollectionsKt___CollectionsKt.averageOfDouble(this.LJ.getFps().getDetail())));
            this.LJ.getFps().setMedian(Double.valueOf(LIZ(this.LJ.getFps().getDetail())));
            IECLiveHybridComponent iECLiveHybridComponent = this.LIZIZ;
            if (iECLiveHybridComponent != null) {
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
                String json = GsonProtectorUtils.toJson(gsonBuilder.create(), this.LJ);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                iECLiveHybridComponent.sendJsEvent("ecom.shop.preview_perf_metrics", json);
                return;
            }
            return;
        }
        final C602540NdR c602540NdR = this.LJFF;
        if (c602540NdR != null) {
            c602540NdR.start();
            this.LIZLLL.postDelayed(new Runnable() { // from class: X.0NdS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c602540NdR.stop();
                    this.LIZJ(j);
                }
            }, 1000L);
        }
    }

    public StorePreviewPerfChecker(String secShopId, IECLiveHybridComponent iECLiveHybridComponent, String tabId) {
        Intrinsics.checkNotNullParameter(secShopId, "secShopId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = secShopId;
        this.LIZIZ = iECLiveHybridComponent;
        this.LIZJ = tabId;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StorePreviewPerfChecker_<init>_uiHandler");
        this.LIZLLL = transmitHandler;
        this.LJ = new PreviewPerfMetric();
    }
}
