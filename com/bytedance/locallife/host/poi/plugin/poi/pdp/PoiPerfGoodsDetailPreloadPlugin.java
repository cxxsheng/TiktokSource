package com.bytedance.locallife.host.poi.plugin.poi.pdp;

import X.C1490480omR;
import X.C1490550omY;
import X.C16PI;
import X.C16PK;
import X.C1906380zbF;
import X.C1908940zfN;
import X.C1912220zkf;
import X.C506920Jnb;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.host.poi.plugin.poi.pdp.PoiPerfGoodsDetailPreloadPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.common.optimization.PageEnum;
import com.ss.android.ugc.aweme.poi.common.optimization.WholeProcessOptimizationWrapper;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.service.IGoodsDetailService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.trade.goods.GoodsDetailServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiPerfGoodsDetailPreloadPlugin extends PoiDetailBizContainerPlugin {
    public final TransmitHandler d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final IGoodsDetailService j;

    public PoiPerfGoodsDetailPreloadPlugin() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PoiPerfGoodsDetailPreloadPlugin_<init>_mHandler");
        this.d = transmitHandler;
        this.j = GoodsDetailServiceImpl.LJFF();
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJJJJZI(1, "session_update").observeForever(new C506920Jnb(new ALambdaS915S0100000_31(this, 111)));
    }

    public final void LJJIIJZLJL() {
        final FragmentActivity activity;
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (activity = ditoFragmentLJFF.getActivity()) != null) {
            if (this.i) {
                C16PI c16pi = C16PK.LIZ;
                C1490550omY c1490550omY = (C1490550omY) HostServiceUtilsKt.LJIJJ().LIZJ("deliver_goods_detail_preload_ab", C1490550omY.class, C1490480omR.LIZ);
                if (c1490550omY != null && c1490550omY.LIZIZ()) {
                    return;
                }
            }
            if (this.e && this.g && !this.h) {
                this.h = true;
                this.d.postDelayed(new Runnable() { // from class: X.0omP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PoiPerfGoodsDetailPreloadPlugin poiPerfGoodsDetailPreloadPlugin = this.a;
                        poiPerfGoodsDetailPreloadPlugin.j.LIZLLL(activity, C1912220zkf.LIZLLL(poiPerfGoodsDetailPreloadPlugin.LJI()), DetailEnterPage.POI);
                    }
                }, 1000L);
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0omQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        WholeProcessOptimizationWrapper wholeProcessOptimizationWrapper = WholeProcessOptimizationWrapper.LIZ;
                        PoiBundle poiBundleLJIJJLI = this.a.LJIJJLI();
                        if (poiBundleLJIJJLI != null) {
                            str = poiBundleLJIJJLI.bizCode;
                        } else {
                            str = null;
                        }
                        WholeProcessOptimizationWrapper.LJII("open_dito_pdp", str, PageEnum.POI);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().LJJJJZI(1, "poi_detail_fmp_complete").observeForever(new C506920Jnb(new ALambdaS915S0100000_31(this, 110)));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (activity = ditoFragmentLJFF.getActivity()) != null) {
            this.j.LJ(activity, C1912220zkf.LIZLLL(LJI()));
        }
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJI(C1908940zfN data) {
        Map<String, Object> data2;
        Intrinsics.checkNotNullParameter(data, "data");
        DitoPageInfo ditoPageInfo = (DitoPageInfo) C1908940zfN.LIZ(data, DitoPageInfo.class);
        if (ditoPageInfo != null && (data2 = ditoPageInfo.getData()) != null && Intrinsics.areEqual(data2.get("end_chunk_for_FMP"), Boolean.TRUE)) {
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
