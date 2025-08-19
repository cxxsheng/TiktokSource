package com.ss.android.ugc.aweme.hotspot.xtab.skylight;

import X.C1009330cGO;
import X.C1B1Z;
import X.C788130Up6;
import X.InterfaceC2202401B1n;
import X.InterfaceC2202451B1s;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotMemoryLeakFixAb;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.SkyLightState;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.SkyLightStateController;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SkyLightStateController implements ISkyLightController {
    public static volatile SkyLightStateController LIZLLL;
    public SkyLightState LIZ = SkyLightState.Init;
    public WeakReference<C1009330cGO> LIZIZ;
    public C1B1Z LIZJ;

    public static SkyLightStateController LJFF() {
        if (LIZLLL == null) {
            synchronized (SkyLightStateController.class) {
                if (LIZLLL == null) {
                    LIZLLL = new SkyLightStateController();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.xtab.skylight.ISkyLightController
    public final boolean LIZ() {
        if (this.LIZ != SkyLightState.Hide) {
            return true;
        }
        return false;
    }

    public static ISkyLightController LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISkyLightController.class, false);
        if (serviceFromMap != null) {
            return (ISkyLightController) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.hotspot.xtab.skylight.ISkyLightController
    public final void LIZJ(boolean z) {
        SkyLightState skyLightState = SkyLightState.Hide;
        this.LIZ = skyLightState;
        C1B1Z c1b1z = this.LIZJ;
        if (c1b1z != null) {
            c1b1z.LJFF = skyLightState;
            int iLIZJ = c1b1z.LIZJ();
            c1b1z.LJI = false;
            c1b1z.LIZLLL((c1b1z.LIZLLL + (UnitUtils.dp2px(50.0d) + ScreenUtils.getStatusBarHeight())) - iLIZJ, 0.0f, z, false);
            c1b1z.LJII.LIZIZ(c1b1z.LIZLLL, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1B1m] */
    @Override // com.ss.android.ugc.aweme.hotspot.xtab.skylight.ISkyLightController
    public final void LIZIZ(C1009330cGO c1009330cGO) {
        C1009330cGO c1009330cGO2;
        Fragment fragment;
        Lifecycle lifecycle;
        View viewLLLZLZ;
        C1009330cGO c1009330cGO3;
        Fragment fragment2;
        C1009330cGO c1009330cGO4;
        Fragment fragment3;
        Lifecycle lifecycle2;
        C1009330cGO c1009330cGO5;
        this.LIZIZ = new WeakReference<>(c1009330cGO);
        this.LIZ = SkyLightState.Init;
        if (this.LIZJ == null) {
            this.LIZJ = new C1B1Z(this.LIZIZ);
        }
        final C1B1Z c1b1z = this.LIZJ;
        if (c1b1z != null) {
            WeakReference<C1009330cGO> weakReference = c1b1z.LIZ;
            if (weakReference != null && (c1009330cGO5 = weakReference.get()) != null) {
                viewLLLZLZ = c1009330cGO5.LLLZLZ(R.id.r2a);
            } else {
                viewLLLZLZ = null;
            }
            c1b1z.LIZJ = viewLLLZLZ;
            if (viewLLLZLZ != null) {
                viewLLLZLZ.setBackgroundResource(R.color.__res_0x7f06015b);
            }
            ViewGroup viewGroup = c1b1z.LIZIZ;
            if (viewGroup != null) {
                viewGroup.setPadding(0, UnitUtils.dp2px(8.0d), 0, 0);
            }
            WeakReference<C1009330cGO> weakReference2 = c1b1z.LIZ;
            if (weakReference2 != null && (c1009330cGO4 = weakReference2.get()) != null && (fragment3 = c1009330cGO4.getFragment()) != null && (lifecycle2 = fragment3.getLifecycle()) != null) {
                lifecycle2.addObserver(new LifecycleEventObserver() { // from class: X.1B0i
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        ViewGroup viewGroup2;
                        ViewTreeObserver viewTreeObserver;
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            C1B1Z c1b1z2 = c1b1z;
                            AnimatorSet animatorSet = c1b1z2.LJIIIIZZ;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSet.removeAllListeners();
                            }
                            c1b1z2.LJIIIIZZ = null;
                            if (!HotspotMemoryLeakFixAb.LIZ() && (viewGroup2 = c1b1z2.LIZIZ) != null && (viewTreeObserver = viewGroup2.getViewTreeObserver()) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, c1b1z2.LJIIIZ);
                            }
                        }
                    }
                });
            }
            c1b1z.LJII.LIZJ();
            WeakReference<C1009330cGO> weakReference3 = c1b1z.LIZ;
            if (weakReference3 != null && (c1009330cGO3 = weakReference3.get()) != null && (fragment2 = c1009330cGO3.getFragment()) != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC2202401B1n interfaceC2202401B1n = (InterfaceC2202401B1n) C788130Up6.LJFF(InterfaceC2202401B1n.class, fragment2);
                if (interfaceC2202401B1n != 0) {
                    interfaceC2202401B1n.PC(new InterfaceC2202451B1s() { // from class: X.1B1m
                        @Override // X.InterfaceC2202451B1s
                        public final void LIZ() {
                            C1B1Z c1b1z2 = c1b1z;
                            c1b1z2.LJ = true;
                            c1b1z2.LIZ(0);
                        }
                    }, fragment2);
                }
            }
        }
        WeakReference<C1009330cGO> weakReference4 = this.LIZIZ;
        if (weakReference4 != null && (c1009330cGO2 = weakReference4.get()) != null && (fragment = c1009330cGO2.getFragment()) != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.1AIb
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        SkyLightStateController skyLightStateController = this.a;
                        skyLightStateController.LIZ = SkyLightState.Init;
                        skyLightStateController.LIZJ = null;
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.xtab.skylight.ISkyLightController
    public final void LIZLLL(boolean z, boolean z2) {
        C1B1Z c1b1z;
        SkyLightState skyLightState = this.LIZ;
        SkyLightState skyLightState2 = SkyLightState.Show;
        if (skyLightState != skyLightState2) {
            this.LIZ = skyLightState2;
            C1B1Z c1b1z2 = this.LIZJ;
            if (c1b1z2 != null) {
                c1b1z2.LIZIZ(0.0f, z);
                return;
            }
            return;
        }
        if (z2 && (c1b1z = this.LIZJ) != null) {
            c1b1z.LJII.LIZ(z);
        }
    }
}
