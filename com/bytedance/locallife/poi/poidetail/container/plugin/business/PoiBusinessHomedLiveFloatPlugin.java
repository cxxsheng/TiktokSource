package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1022990ccQ;
import X.C1279420jI1;
import X.C1906380zbF;
import X.C1908520zeh;
import X.C1909230zfq;
import X.C1913900znN;
import Y.AObserverS267S0100000_37;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.poi.experiment.PoiHomedLiveWindowExperiment;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessHomedLiveFloatPlugin;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class PoiBusinessHomedLiveFloatPlugin extends PoiDetailBizContainerPlugin {
    public FrameLayout d;
    public long e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8059m;

    public final void LJJIIZ() {
        final FrameLayout frameLayout;
        final DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (frameLayout = this.d) != null && !this.j && this.i && this.e > 0 && this.f && !HostServiceUtilsKt.LJJLIIIJILLIZJL().isFloatWindowShowing()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PoiBusinessHomedLiveFloatPlugin_startLiveWindow");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0zsH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PoiBusinessHomedLiveFloatPlugin poiBusinessHomedLiveFloatPlugin = this.a;
                    if (!poiBusinessHomedLiveFloatPlugin.h && !poiBusinessHomedLiveFloatPlugin.k) {
                        HostServiceUtilsKt.LJJLIIIJILLIZJL().LJIIIZ(ditoFragmentLJFF, frameLayout, (C1916950zsI) this.a.f8059m.getValue());
                        this.a.g = true;
                    }
                }
            }, ((Number) PoiHomedLiveWindowExperiment.LIZIZ.getValue()).intValue());
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (this.h) {
            this.h = false;
            LJJIIZ();
        }
    }

    public PoiBusinessHomedLiveFloatPlugin(PoiBundle poiBundle) {
        this.f8059m = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(this, poiBundle, 77));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        DitoFragment ditoFragmentLJFF;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        this.h = true;
        if (this.g && (ditoFragmentLJFF = LJFF()) != null && (frameLayout = this.d) != null) {
            HostServiceUtilsKt.LJJLIIIJILLIZJL().LJIIL(frameLayout, ditoFragmentLJFF);
            this.g = false;
        }
        DitoFragment ditoFragmentLJFF2 = LJFF();
        if (ditoFragmentLJFF2 != null && ditoFragmentLJFF2.isFragmentFinishing() && this.g) {
            HostServiceUtilsKt.LJJLIIIJILLIZJL().LJIIJJI();
        }
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJIII(C1908520zeh data) {
        String strLIZ;
        DitoPageInfo pageInfo;
        Map<String, Object> data2;
        Intrinsics.checkNotNullParameter(data, "data");
        DitoPage ditoPage = data.LIZIZ;
        if (ditoPage != null && (pageInfo = ditoPage.getPageInfo()) != null && (data2 = pageInfo.getData()) != null) {
            strLIZ = C1022990ccQ.LIZ(data2, "industry_identity");
        } else {
            strLIZ = null;
        }
        boolean z = false;
        if (strLIZ != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "homed", false, 2, (Object) null)) {
            z = true;
        }
        this.i = z;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        FrameLayout frameLayoutKW;
        LifecycleOwner viewLifecycleOwner;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null) {
            frameLayoutKW = ditoFragmentLJFF.kW();
        } else {
            frameLayoutKW = null;
        }
        this.d = frameLayoutKW;
        C1913900znN c1913900znNLJIJJ = LJIJJ();
        if (c1913900znNLJIJJ != null && c1913900znNLJIJJ.LIZ()) {
            this.f = true;
            return;
        }
        DitoFragment ditoFragmentLJFF2 = LJFF();
        if (ditoFragmentLJFF2 == null || (viewLifecycleOwner = ditoFragmentLJFF2.getViewLifecycleOwner()) == null) {
            return;
        }
        LJI().g.LJJJJI().observe(viewLifecycleOwner, new AObserverS267S0100000_37(this, 139));
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJIIJ(C1908520zeh data) {
        long asLong;
        Map<String, DitoNode> nodes;
        DitoNode ditoNode;
        C1279420jI1 data2;
        JsonObject jsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.e == 0) {
            DitoPage ditoPage = data.LIZIZ;
            if (ditoPage != null && (nodes = ditoPage.getNodes()) != null && (ditoNode = nodes.get("zhi_bo_ru_kou_tempo_zu_jian")) != null && (data2 = ditoNode.getData()) != null && (jsonObject = data2.LIZ) != null && (jsonElement = jsonObject.get("room_id")) != null) {
                asLong = jsonElement.getAsLong();
            } else {
                asLong = 0;
            }
            this.e = asLong;
            if (asLong > 0) {
                LJJIIZ();
            }
        }
    }

    public final void LJJIIJZLJL(C1909230zfq c1909230zfq) {
        String str;
        String str2;
        String str3;
        String str4;
        c1909230zfq.LIZLLL("element_type", "poi_live_window");
        c1909230zfq.LIZLLL("page_name", "page_poi_page_aweme");
        c1909230zfq.LIZIZ(this.e, "room_id");
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        String str5 = null;
        if (poiBundleLJIJJLI != null) {
            str = poiBundleLJIJJLI.from;
        } else {
            str = null;
        }
        c1909230zfq.LIZLLL("enter_from", str);
        PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
        if (poiBundleLJIJJLI2 != null) {
            str2 = poiBundleLJIJJLI2.poiId;
        } else {
            str2 = null;
        }
        c1909230zfq.LIZLLL("poi_id", str2);
        PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
        if (poiBundleLJIJJLI3 != null) {
            str3 = poiBundleLJIJJLI3.enterId;
        } else {
            str3 = null;
        }
        c1909230zfq.LIZLLL("poi_enter_id", str3);
        PoiBundle poiBundleLJIJJLI4 = LJIJJLI();
        if (poiBundleLJIJJLI4 != null) {
            str4 = poiBundleLJIJJLI4.from;
        } else {
            str4 = null;
        }
        c1909230zfq.LIZLLL("poi_enter_page", str4);
        PoiBundle poiBundleLJIJJLI5 = LJIJJLI();
        if (poiBundleLJIJJLI5 != null) {
            str5 = poiBundleLJIJJLI5.enterMethod;
        }
        c1909230zfq.LIZLLL("poi_enter_method", str5);
    }
}
