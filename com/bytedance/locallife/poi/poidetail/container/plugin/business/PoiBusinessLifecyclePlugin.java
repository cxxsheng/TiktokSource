package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C028N;
import X.C02A7;
import X.C1906380zbF;
import X.C1913900znN;
import X.InterfaceC1912620zlJ;
import Y.AObserverS267S0100000_37;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiBusinessLifecyclePlugin extends PoiDetailBizContainerPlugin {
    public String d = "";

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJJIII().observeForever(new AObserverS267S0100000_37(this, 140));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIZ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event Name: page_create, ");
        sb.append(C02A7.LIZIZ(LJJIIJZLJL(true)));
        interfaceC1912620zlJLJIIIIZZ.LJII("PoiBusinessLifecyclePlugin", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event Name: page_destory, ");
        sb.append(C02A7.LIZIZ(LJJIIJZLJL(false)));
        interfaceC1912620zlJLJIIIIZZ.LJII("PoiBusinessLifecyclePlugin", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event Name: page_pause, ");
        sb.append(C02A7.LIZIZ(LJJIIJZLJL(false)));
        interfaceC1912620zlJLJIIIIZZ.LJII("PoiBusinessLifecyclePlugin", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event Name: page_resume, ");
        sb.append(C02A7.LIZIZ(LJJIIJZLJL(false)));
        interfaceC1912620zlJLJIIIIZZ.LJII("PoiBusinessLifecyclePlugin", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> LJJIIJZLJL(boolean z) {
        String str;
        PoiDetail poiDetailLJIL;
        String poiId;
        String str2;
        String str3;
        String str4;
        String backendType;
        HashMap<String, String> map = new HashMap<>();
        map.putAll(LJI().z);
        map.put("page", this.d);
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        String backendType2 = null;
        if (poiBundleLJIJJLI != null) {
            str = poiBundleLJIJJLI.sessionId;
        } else {
            str = null;
        }
        String str5 = "";
        if (str == null) {
            str = "";
        }
        map.put("session_id", str);
        PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
        if ((poiBundleLJIJJLI2 == null || (poiId = poiBundleLJIJJLI2.poiId) == null) && ((poiDetailLJIL = LJIL()) == null || (poiId = poiDetailLJIL.getPoiId()) == null)) {
            poiId = "";
        }
        map.put("poi_id", poiId);
        PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
        if (poiBundleLJIJJLI3 == null || (str2 = poiBundleLJIJJLI3.from) == null) {
            str2 = "";
        }
        map.put("enter_from", str2);
        if (z) {
            C1913900znN c1913900znNLJIJJ = LJIJJ();
            if (c1913900znNLJIJJ != null && c1913900znNLJIJJ.LIZ == 1) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            map.put("is_pop", str3);
            PoiBundle poiBundleLJIJJLI4 = LJIJJLI();
            if (poiBundleLJIJJLI4 == null || (str4 = poiBundleLJIJJLI4.backendType) == null) {
                str4 = "";
            }
            map.put("poi_backend_type", str4);
            PoiDetail poiDetailLJIL2 = LJIL();
            if (poiDetailLJIL2 != null) {
                backendType2 = poiDetailLJIL2.getBackendType();
            }
            if (C028N.LIZ(backendType2)) {
                PoiDetail poiDetailLJIL3 = LJIL();
                if (poiDetailLJIL3 == null || (backendType = poiDetailLJIL3.getBackendType()) == null) {
                    backendType = "";
                }
                map.put("poi_backend_type", backendType);
            }
            Object obj = LJI().A.get("schema_url");
            if ((obj instanceof String) && obj != 0) {
                str5 = obj;
            }
            map.put("schema", str5);
            map.put("poi_bundle", C02A7.LIZIZ(LJIJJLI()));
        }
        return map;
    }
}
