package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1906380zbF;
import X.C1913900znN;
import X.C207611165u;
import X.C20795416Iz;
import X.C995430bty;
import Y.AObserverS271S0100000_42;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poi.event.PoiState;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiBusinessLifecycleEventPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        C1913900znN c1913900znN;
        DitoFragment ditoFragmentLJFF;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Object obj = LJI().A.get("PoiDetailNewPageParams");
        if (obj instanceof C1913900znN) {
            c1913900znN = (C1913900znN) obj;
        } else {
            c1913900znN = null;
        }
        Object obj2 = LJI().B.get("life_mall_sub_page");
        if (c1913900znN != null && 1 == c1913900znN.LIZ && (ditoFragmentLJFF = LJFF()) != null) {
            LJI().g.LJJJJJ().observe(ditoFragmentLJFF, new AObserverS271S0100000_42(this, 37));
        }
        if (Intrinsics.areEqual(obj2, ProfileManager.VERSION)) {
            HostServiceUtilsKt.LJJIJL().W6();
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        C1913900znN c1913900znN;
        PoiBundle poiBundleLJIJJLI;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Object obj = LJI().A.get("PoiDetailNewPageParams");
        if (obj instanceof C1913900znN) {
            c1913900znN = (C1913900znN) obj;
        } else {
            c1913900znN = null;
        }
        if (Intrinsics.areEqual(LJI().B.get("life_mall_sub_page"), ProfileManager.VERSION)) {
            HostServiceUtilsKt.LJJIJL().V6();
        }
        if (c1913900znN != null && 1 == c1913900znN.LIZ) {
            LJIJJLI();
            C207611165u.LIZ(new C995430bty(PoiState.CLOSE));
        }
        PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
        if (poiBundleLJIJJLI2 != null && Intrinsics.areEqual(poiBundleLJIJJLI2.isFromFeedAnchor, Boolean.TRUE)) {
            PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
            String str4 = "";
            if ((poiBundleLJIJJLI3 == null || (str = poiBundleLJIJJLI3.realAwemeId) == null) && ((poiBundleLJIJJLI = LJIJJLI()) == null || (str = poiBundleLJIJJLI.awemeid) == null)) {
                str = "";
            }
            PoiBundle poiBundleLJIJJLI4 = LJIJJLI();
            if (poiBundleLJIJJLI4 == null || (str2 = poiBundleLJIJJLI4.enterMethod) == null) {
                str2 = "";
            }
            PoiBundle poiBundleLJIJJLI5 = LJIJJLI();
            if (poiBundleLJIJJLI5 != null && (str3 = poiBundleLJIJJLI5.sessionId) != null) {
                str4 = str3;
            }
            C207611165u.LIZ(new C20795416Iz(str, str2, str4));
        }
    }
}
