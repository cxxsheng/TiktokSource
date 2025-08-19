package com.bytedance.locallife.host.poi.plugin.poi.nearby;

import X.C1001580c3t;
import X.C1166604ab;
import X.C1906380zbF;
import X.C2401111IsM;
import X.InterfaceC1001910c4Q;
import X.InterfaceC1178070geY;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.poi.newdetail.PoiDetailNewPageManager;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes38.dex */
public final class PoiBusinessNearbyPlugin extends PoiDetailBizContainerPlugin {
    public InterfaceC1178070geY d;

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIZ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1178070geY interfaceC1178070geY = this.d;
        if (interfaceC1178070geY != null) {
            interfaceC1178070geY.onCreated();
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1178070geY interfaceC1178070geY = this.d;
        if (interfaceC1178070geY != null) {
            interfaceC1178070geY.onClose();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1178070geY interfaceC1178070geY = this.d;
        if (interfaceC1178070geY != null) {
            interfaceC1178070geY.onResume();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveOnEnterGrouponTabEvent(C1001580c3t event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1178070geY interfaceC1178070geY = this.d;
        if (interfaceC1178070geY != null) {
            interfaceC1178070geY.LJFF();
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        String str;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        EventBusWrapper.register(this);
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null) {
            LJI().g.LJJJJI().observe(ditoFragmentLJFF, new C1166604ab(new ALambdaS926S0100000_42(this, 125)));
            LJI().g.LJJJJIZL().observe(ditoFragmentLJFF, new C1166604ab(new ALambdaS926S0100000_42(this, 126)));
            LJI().g.LJJJJJ().observe(ditoFragmentLJFF, new C1166604ab(new ALambdaS926S0100000_42(this, NitaOptAB.OPEN_ALL)));
            Object obj = LJI().B.get("life_mall_subpage_open_id");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            if (!Intrinsics.areEqual(str, "") && LJFF() != null) {
                final DitoFragment ditoFragment = LJFF();
                Intrinsics.checkNotNull(ditoFragment);
                Intrinsics.checkNotNullParameter(ditoFragment, "ditoFragment");
                this.d = C2401111IsM.LIZIZ.LJZL(str, new InterfaceC1001910c4Q() { // from class: X.0zth
                    @Override // X.InterfaceC1001910c4Q
                    public final View getAnimView() {
                        return null;
                    }

                    @Override // X.InterfaceC1001910c4Q
                    public final boolean needPreCapture() {
                        return true;
                    }

                    @Override // X.InterfaceC1001910c4Q
                    public final NearbyHalfType getHalfType() {
                        return NearbyHalfType.POI_HALF;
                    }

                    @Override // X.InterfaceC1001910c4Q
                    public final View getContainer() {
                        return ditoFragment.getView();
                    }

                    @Override // X.InterfaceC1001910c4Q
                    public final void actualClose() {
                        DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif = ditoFragment.M;
                        if (dialogInterfaceOnCancelListenerC1334380kif != null) {
                            PoiDetailNewPageManager.LIZ(dialogInterfaceOnCancelListenerC1334380kif);
                        }
                    }

                    @Override // X.InterfaceC1001910c4Q
                    public final View getContentView() {
                        View view = ditoFragment.getView();
                        if (view != null) {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f94);
                        }
                        return null;
                    }
                });
                LJI().A.put("delay_close_by_nearby", Boolean.TRUE);
            }
        }
    }
}
