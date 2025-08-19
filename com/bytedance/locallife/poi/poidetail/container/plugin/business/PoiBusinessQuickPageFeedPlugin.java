package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.AbstractC1914740zoj;
import X.C1906380zbF;
import X.C1913900znN;
import X.InterfaceC1914730zoi;
import Y.AObserverS267S0100000_37;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.bytedance.locallife.poi.newdetail.PoiDetailNewPageManager;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiBusinessQuickPageFeedPlugin extends PoiDetailBizContainerPlugin {
    public boolean e;
    public boolean d = true;
    public boolean f = true;

    public final PoiDetailBizContainerFragment LJJIIJZLJL() {
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF instanceof PoiDetailBizContainerFragment) {
            return (PoiDetailBizContainerFragment) ditoFragmentLJFF;
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1913900znN c1913900znNLJIJJ = LJIJJ();
        if (c1913900znNLJIJJ != null && c1913900znNLJIJJ.LIZ()) {
            return;
        }
        PoiDetailNewPageManager.LIZIZ = true;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1913900znN c1913900znNLJIJJ = LJIJJ();
        if (c1913900znNLJIJJ != null && c1913900znNLJIJJ.LIZ()) {
            return;
        }
        PoiDetailNewPageManager.LIZIZ = false;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILLIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1913900znN c1913900znNLJIJJ = LJIJJ();
        if (c1913900znNLJIJJ != null && c1913900znNLJIJJ.LIZ()) {
            return;
        }
        PoiDetailNewPageManager.LIZJ = true;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIZILJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1913900znN c1913900znNLJIJJ = LJIJJ();
        if (c1913900znNLJIJJ != null && c1913900znNLJIJJ.LIZ()) {
            return;
        }
        PoiDetailNewPageManager.LIZJ = false;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        boolean zLIZ;
        InterfaceC1914730zoi interfaceC1914730zoi;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1913900znN c1913900znNLJIJJ = LJIJJ();
        if (c1913900znNLJIJJ != null && (interfaceC1914730zoi = c1913900znNLJIJJ.LJFF) != null) {
            zLIZ = interfaceC1914730zoi.LIZ();
        } else {
            zLIZ = true;
        }
        this.e = !zLIZ;
        Object obj = LJI().B.get("key_user_manual_pause");
        String str = ProfileManager.VERSION;
        if (obj != null) {
            this.e = Intrinsics.areEqual(obj, ProfileManager.VERSION);
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = LJI().A;
        if (!this.e) {
            str = "0";
        }
        concurrentHashMap.put("key_user_manual_pause", str);
        LJ().LJJJJ().observeForever(new AObserverS267S0100000_37(this, 142));
        LJ().LJJJJZI(1, "onWindowFocusChanged").observeForever(new AObserverS267S0100000_37(this, 143));
        LJ().LJJJJZI(1, "onOuterSpaceClick").observeForever(new AObserverS267S0100000_37(this, 144));
        LJ().LJJJJI().observeForever(new AObserverS267S0100000_37(this, 145));
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = LJI().a.gW();
        if ((abstractInteractBehaviorGW instanceof CustomBottomBehavior) && abstractInteractBehaviorGW != null) {
            abstractInteractBehaviorGW.f = new AbstractC1914740zoj() { // from class: X.0zoh
                @Override // X.AbstractC1914740zoj
                public final void LIZ(Function0<Unit> closeFunc) {
                    FragmentActivity activity;
                    int iHashCode;
                    Intrinsics.checkNotNullParameter(closeFunc, "closeFunc");
                    if (HostServiceUtilsKt.LIZIZ().LJJIL(closeFunc)) {
                        return;
                    }
                    closeFunc.invoke();
                    C16BM c16bmLIZIZ = HostServiceUtilsKt.LIZIZ();
                    PoiDetailBizContainerFragment poiDetailBizContainerFragmentLJJIIJZLJL = this.LIZ.LJJIIJZLJL();
                    if (poiDetailBizContainerFragmentLJJIIJZLJL != null) {
                        activity = poiDetailBizContainerFragmentLJJIIJZLJL.getActivity();
                    } else {
                        activity = null;
                    }
                    if (activity != null) {
                        iHashCode = activity.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    c16bmLIZIZ.LJ(iHashCode, false);
                }

                @Override // X.AbstractC1914740zoj
                public final void LIZIZ(Function0<Unit> showFunc) {
                    int iHashCode;
                    FragmentActivity activity;
                    Intrinsics.checkNotNullParameter(showFunc, "showFunc");
                    if (HostServiceUtilsKt.LIZIZ().LJJIL(showFunc)) {
                        return;
                    }
                    showFunc.invoke();
                    C16BM c16bmLIZIZ = HostServiceUtilsKt.LIZIZ();
                    PoiDetailBizContainerFragment poiDetailBizContainerFragmentLJJIIJZLJL = this.LIZ.LJJIIJZLJL();
                    if (poiDetailBizContainerFragmentLJJIIJZLJL != null && (activity = poiDetailBizContainerFragmentLJJIIJZLJL.getActivity()) != null) {
                        iHashCode = activity.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    c16bmLIZIZ.LJ(iHashCode, true);
                }
            };
        }
    }
}
