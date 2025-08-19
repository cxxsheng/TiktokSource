package com.bytedance.locallife.host.poi.plugin.poi.delivery;

import X.C1166504aa;
import X.C1906380zbF;
import X.C1908940zfN;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.service.IGoodsDetailService;
import com.ss.android.ugc.aweme.trade.goods.GoodsDetailServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiDeliverGoodsDetailPreloadPlugin extends PoiDetailBizContainerPlugin {
    public final TransmitHandler d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final IGoodsDetailService j;

    public PoiDeliverGoodsDetailPreloadPlugin() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PoiDeliverGoodsDetailPreloadPlugin_<init>_handler");
        this.d = transmitHandler;
        this.j = GoodsDetailServiceImpl.LJFF();
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJJJJZI(1, "session_update").observeForever(new C1166504aa(new ALambdaS915S0100000_31(this, 109)));
    }

    public final void LJJIIJZLJL() {
        final FragmentActivity activity;
        String str;
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (activity = ditoFragmentLJFF.getActivity()) != null && this.i && this.e && this.g && !this.h) {
            this.h = true;
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            if (poiBundleLJIJJLI != null) {
                str = poiBundleLJIJJLI.from;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "life_mall_channel")) {
                return;
            }
            this.d.postDelayed(new Runnable() { // from class: X.0omS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C966720b9f c966720b9fLIZLLL;
                    String[] strArrLIZ;
                    List list;
                    List listFilterNotNull;
                    C16PI c16pi = C16PK.LIZ;
                    if (c16pi != null && (c966720b9fLIZLLL = c16pi.LIZLLL()) != null && (strArrLIZ = c966720b9fLIZLLL.LIZ()) != null && (list = ArraysKt___ArraysKt.toList(strArrLIZ)) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null && !listFilterNotNull.isEmpty()) {
                        this.a.j.LIZLLL(activity, PoiBizCode.DELIVER.bizCode, DetailEnterPage.POI);
                    }
                }
            }, 1000L);
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().LJJJJZI(1, "poi_detail_fmp_complete").observeForever(new C1166504aa(new ALambdaS915S0100000_31(this, 108)));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (activity = ditoFragmentLJFF.getActivity()) != null) {
            this.j.LJ(activity, PoiBizCode.DELIVER.bizCode);
        }
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJI(C1908940zfN methodData) {
        Map<String, Object> data;
        Intrinsics.checkNotNullParameter(methodData, "methodData");
        DitoPageInfo ditoPageInfo = (DitoPageInfo) C1908940zfN.LIZ(methodData, DitoPageInfo.class);
        if (ditoPageInfo != null && (data = ditoPageInfo.getData()) != null && Intrinsics.areEqual(data.get("end_chunk_for_FMP"), Boolean.TRUE)) {
            this.f = true;
        }
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJII(C1908940zfN data) {
        boolean zAreEqual;
        Map<String, Object> data2;
        Intrinsics.checkNotNullParameter(data, "data");
        DitoPageInfo ditoPageInfo = (DitoPageInfo) C1908940zfN.LIZ(data, DitoPageInfo.class);
        if (ditoPageInfo != null && (data2 = ditoPageInfo.getData()) != null) {
            zAreEqual = Intrinsics.areEqual(data2.get("end_chunk_for_FMP"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            this.f = true;
        } else {
            if (!this.f) {
                return;
            }
            this.g = true;
            LJJIIJZLJL();
        }
    }
}
