package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C167B;
import X.C1906380zbF;
import X.C207611165u;
import Y.AObserverS271S0100000_42;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiBusinessPopupPlugin extends PoiDetailBizContainerPlugin {
    public final C167B d = new C167B();
    public boolean e;
    public final TransmitHandler f;
    public final long g;

    public PoiBusinessPopupPlugin() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PoiBusinessPopupPlugin_<init>_mHandler");
        this.f = transmitHandler;
        this.g = 1200L;
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJI().g.LJJJJZI(1, "poi_detail_fmp_complete").observeForever(new AObserverS271S0100000_42(this, 38));
        LJI().g.LJJJJZI(1, "auto_open_modal_view").observeForever(new AObserverS271S0100000_42(this, 39));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C167B c167b = this.d;
        EventCenter.registerJsEventSubscriber("poi_detail_popup_register", c167b.LJI);
        C207611165u.LIZIZ(c167b);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C167B c167b = this.d;
        EventCenter.unregisterJsEventSubscriber("poi_detail_popup_register", c167b.LJI);
        C207611165u.LIZJ(c167b);
        for (Map.Entry entry : ((LinkedHashMap) c167b.LIZLLL).entrySet()) {
            EventCenter.unregisterJsEventSubscriber((String) entry.getKey(), (JsEventSubscriber) entry.getValue());
        }
        Iterator it = ((LinkedHashMap) c167b.LJ).entrySet().iterator();
        while (it.hasNext()) {
            C207611165u.LIZJ(((Map.Entry) it.next()).getValue());
        }
    }
}
