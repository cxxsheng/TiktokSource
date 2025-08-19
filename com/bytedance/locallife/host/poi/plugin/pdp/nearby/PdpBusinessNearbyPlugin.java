package com.bytedance.locallife.host.poi.plugin.pdp.nearby;

import X.C1001580c3t;
import X.C1166404aZ;
import X.C1906380zbF;
import X.C2401111IsM;
import X.InterfaceC1001910c4Q;
import X.InterfaceC1178070geY;
import X.InterfaceC1917900ztp;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes38.dex */
public final class PdpBusinessNearbyPlugin extends AbsDitoLifeCyclePlugin {
    public InterfaceC1178070geY d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 100));

    public final void LJIJI() {
        String str;
        if (((Boolean) this.e.getValue()).booleanValue()) {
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
                final DitoFragment fragment = LJFF();
                Intrinsics.checkNotNull(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.d = C2401111IsM.LIZIZ.LJZL(str, new InterfaceC1001910c4Q() { // from class: X.16Lq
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
                        return NearbyHalfType.GOODS_HALF;
                    }

                    @Override // X.InterfaceC1001910c4Q
                    public final View getContainer() {
                        return fragment.getView();
                    }

                    @Override // X.InterfaceC1001910c4Q
                    public final void actualClose() {
                        Fragment parentFragment = fragment.getParentFragment();
                        if (parentFragment instanceof C16M7) {
                            ((GoodsDetailDialogFragment) parentFragment).wV();
                        }
                    }

                    @Override // X.InterfaceC1001910c4Q
                    public final View getContentView() {
                        View view = fragment.getView();
                        if (view != null) {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f94);
                        }
                        return null;
                    }
                });
            }
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIZ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1178070geY interfaceC1178070geY = this.d;
        if (interfaceC1178070geY != null) {
            interfaceC1178070geY.onCreated();
        }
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
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (this.d != null) {
            InterfaceC1917900ztp interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL();
            if (interfaceC1917900ztpLLJLL != null) {
                interfaceC1917900ztpLLJLL.j51(NearbyHalfType.GOODS_HALF);
            }
            InterfaceC1178070geY interfaceC1178070geY = this.d;
            if (interfaceC1178070geY != null) {
                interfaceC1178070geY.onClose();
            }
        }
        if (((Boolean) this.e.getValue()).booleanValue()) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        InterfaceC1917900ztp interfaceC1917900ztpLLJLL;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        try {
            if (Intrinsics.areEqual(LJI().B.get("life_mall_sub_page"), ProfileManager.VERSION) && (interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL()) != null) {
                interfaceC1917900ztpLLJLL.Ff0(NearbyHalfType.GOODS_HALF);
            }
            LJIJI();
            InterfaceC1178070geY interfaceC1178070geY = this.d;
            if (interfaceC1178070geY != null) {
                interfaceC1178070geY.LIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.p.plu.pd.nea.pdp7", "ofrvc", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        try {
            if (((Boolean) this.e.getValue()).booleanValue()) {
                EventBusWrapper.register(this);
                DitoFragment ditoFragmentLJFF = LJFF();
                if (ditoFragmentLJFF != null) {
                    LJI().g.LJJJJI().observe(ditoFragmentLJFF, new C1166404aZ(new ALambdaS926S0100000_42(this, BuildConfig.VERSION_CODE)));
                    LJI().g.LJJJJIZL().observe(ditoFragmentLJFF, new C1166404aZ(new ALambdaS926S0100000_42(this, 122)));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.p.plu.pd.nea.pdp7", "ofrc", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
