package com.bytedance.locallife.poi.poidetail.container.plugin.monitor;

import X.C1906330zbA;
import X.C1906380zbF;
import X.C1908520zeh;
import Y.AObjectS174S0100000_37;
import Y.AObjectS21S0100100_37;
import Y.AObserverS267S0100000_37;
import android.util.SparseArray;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiMonitorChunkMonitorPlugin extends PoiDetailBizContainerPlugin {
    public static String o;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public int h;
    public int i;
    public String k;
    public DitoPageInfo l;
    public boolean n;
    public final SparseArray<PoiChainDurationMonitor> j = new SparseArray<>();

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS174S0100000_37 f8060m = new AObjectS174S0100000_37(this, 45);

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJJIII().observeForever(new AObserverS267S0100000_37(this, 154));
        LJ().LJJIJIL().observeForever(new AObjectS21S0100100_37(this, 3));
        LJI().g.LJJIJIIJI().observeForever(this.f8060m);
        LJI().g.LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 155));
    }

    public final PoiChainDurationMonitor LJJIIZ() {
        this.h++;
        String string = this.k;
        if (string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        }
        PoiChainDurationMonitor poiChainDurationMonitorLJJIIJZLJL = LJJIIJZLJL(this.h, LJI().LJIILIIL().LIZIZ, string, LJI().d);
        o = string;
        this.k = UUID.randomUUID().toString();
        this.j.put(this.h, poiChainDurationMonitorLJJIIJZLJL);
        return poiChainDurationMonitorLJJIIJZLJL;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIZILJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (this.n) {
            return;
        }
        this.n = true;
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            final PoiChainDurationMonitor poiChainDurationMonitorValueAt = this.j.valueAt(i);
            if (poiChainDurationMonitorValueAt != null) {
                DitoFragment ditoFragmentLJFF = LJFF();
                if (ditoFragmentLJFF != null && ditoFragmentLJFF.isFragmentFinishing()) {
                    C1906330zbA.LIZJ(poiChainDurationMonitorValueAt, ProfileManager.VERSION, null);
                } else {
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "PoiMonitorChunkMonitorPlugin_onFragmentStop");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0zWa
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                                PoiChainDurationMonitor poiChainDurationMonitor = poiChainDurationMonitorValueAt;
                                if (poiChainDurationMonitor != null) {
                                    C1906330zbA.LIZJ(poiChainDurationMonitor, "2", null);
                                    return;
                                }
                                return;
                            }
                            PoiChainDurationMonitor poiChainDurationMonitor2 = poiChainDurationMonitorValueAt;
                            if (poiChainDurationMonitor2 == null) {
                                return;
                            }
                            C1906330zbA.LIZJ(poiChainDurationMonitor2, "0", null);
                        }
                    }, 700L);
                }
            }
        }
    }

    public static void LJJIIZI(PoiChainDurationMonitor poiChainDurationMonitor, C1908520zeh c1908520zeh, String str) {
        DitoPageInfo pageInfo;
        Map<String, Object> data;
        Object obj;
        DitoPage ditoPage = c1908520zeh.LIZIZ;
        if (ditoPage != null && (pageInfo = ditoPage.getPageInfo()) != null && (data = pageInfo.getData()) != null && (obj = data.get("feedType")) != null) {
            poiChainDurationMonitor.LJII("feedType", obj.toString());
        }
        C1906330zbA.LJIIIZ(poiChainDurationMonitor, str, "");
    }

    public final PoiChainDurationMonitor LJJIIJZLJL(int i, long j, String str, String str2) {
        String backendType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("_chunk");
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(LJI().z);
        concurrentHashMap.put("is_first_open", String.valueOf(AbsDitoFmpPlugin.n ? 1 : 0));
        PoiDetail poiDetailLJIL = LJIL();
        if (poiDetailLJIL == null || (backendType = poiDetailLJIL.getBackendType()) == null) {
            backendType = "";
        }
        concurrentHashMap.put("poi_backend_type", backendType);
        concurrentHashMap.put("chunk_index", String.valueOf(i));
        PoiChainDurationMonitor poiChainDurationMonitor = new PoiChainDurationMonitor(strRelease, str, j, concurrentHashMap);
        AbsDitoFmpPlugin.n = false;
        return poiChainDurationMonitor;
    }
}
