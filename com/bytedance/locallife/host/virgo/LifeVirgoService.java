package com.bytedance.locallife.host.virgo;

import X.C1511100pJh;
import X.C16IY;
import X.C16IZ;
import X.C20300514Oq;
import X.InterfaceC2340311GcU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LifeVirgoService implements InterfaceC2340311GcU {
    public static final LifeVirgoService LIZ = new LifeVirgoService();

    @Override // X.InterfaceC2340311GcU
    public final Map LIZIZ() {
        return VirgoServiceImpl.LJIIIIZZ().LIZIZ("life_live_shelf_api_preload", VirgoStrategyType.Smart);
    }

    @Override // X.InterfaceC2340311GcU
    public final void LIZJ(int i) {
        VirgoServiceImpl.LJIIIIZZ().LIZ("live_shelf_qps_level", Integer.valueOf(i), null);
    }

    @Override // X.InterfaceC2340311GcU
    public final void LIZ(String name) {
        JsonObject jsonObjectLJ;
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            jsonObjectLJ = C1511100pJh.LJ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("section", new C20300514Oq(name))), null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.vir.LifeVirgoService", "sendBroadcast", "java/lang/Exception", ProfileManager.VERSION);
            jsonObjectLJ = null;
        }
        C16IZ.LIZ().LJIILIIL();
        C16IY.LIZ.postMsg("life_live_unit_section", null, jsonObjectLJ, (LifeVirgoService$sendBroadcast$1) new Function3<String, Map<String, ? extends Object>, Map<String, ? extends Object>, Unit>() { // from class: com.bytedance.locallife.host.virgo.LifeVirgoService$sendBroadcast$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                return Unit.INSTANCE;
            }
        });
    }
}
