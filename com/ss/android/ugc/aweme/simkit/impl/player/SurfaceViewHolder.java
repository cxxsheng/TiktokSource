package com.ss.android.ugc.aweme.simkit.impl.player;

import X.C0XK3;
import X.C13XX;
import X.C20067713Xc;
import X.C20178013qZ;
import X.C20178513qe;
import X.InterfaceC1670780tTF;
import X.InterfaceC20067813Xd;
import X.InterfaceC20105613et;
import X.InterfaceC20177513qU;
import android.content.pm.ApplicationInfo;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.simkit.impl.player.SurfaceViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public class SurfaceViewHolder implements InterfaceC20105613et, InterfaceC20067813Xd {
    public final C0XK3 a;
    public volatile Surface b;
    public InterfaceC20177513qU c;
    public final C20178513qe d;

    @Override // X.InterfaceC20105613et
    public final void LIZJ() {
    }

    @Override // X.InterfaceC20105613et
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIILIIL(String str, boolean z) {
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJJI(String str) {
    }

    @Override // X.InterfaceC20105613et
    public final Surface getSurface() {
        return this.b;
    }

    @Override // X.InterfaceC20105613et
    public final View getView() {
        return this.a;
    }

    @Override // X.InterfaceC20105613et
    public final boolean LIZIZ() {
        if (this.b != null && this.b.isValid()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20105613et
    public final void release() {
        if (this.b != null) {
            this.b.release();
            this.b = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.13qb, android.view.View$OnLayoutChangeListener] */
    @Override // X.InterfaceC20067813Xd
    public final void LJIIJ() {
        String str;
        if (PlayerSettingCenter.isSupportRefreshSurfaceForWrappedVideoView()) {
            final C20178513qe c20178513qe = this.d;
            final C0XK3 surfaceView = this.a;
            c20178513qe.getClass();
            Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
            new Ref.ObjectRef();
            surfaceView.getHolder().getSurface();
            c20178513qe.LIZ = surfaceView.getContext().getApplicationInfo().targetSdkVersion;
            surfaceView.getContext().getApplicationInfo().targetSdkVersion = 24;
            ?? r0 = new View.OnLayoutChangeListener() { // from class: X.13qb
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    surfaceView.removeOnLayoutChangeListener(c20178513qe.LIZIZ);
                    C20178513qe c20178513qe2 = c20178513qe;
                    c20178513qe2.LIZIZ = null;
                    if (c20178513qe2.LIZ != -1) {
                        ApplicationInfo applicationInfo = surfaceView.getContext().getApplicationInfo();
                        C20178513qe c20178513qe3 = c20178513qe;
                        applicationInfo.targetSdkVersion = c20178513qe3.LIZ;
                        c20178513qe3.LIZ = -1;
                        InterfaceC20178913qi interfaceC20178913qi = c20178513qe3.LIZJ;
                        if (interfaceC20178913qi != null) {
                            interfaceC20178913qi.LIZ();
                        }
                        c20178513qe.LIZJ = null;
                    }
                }
            };
            c20178513qe.LIZIZ = r0;
            surfaceView.addOnLayoutChangeListener(r0);
            ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.width = surfaceView.getWidth() + 1;
            if (surfaceView instanceof InterfaceC1670780tTF) {
                InterfaceC1670780tTF interfaceC1670780tTF = (InterfaceC1670780tTF) surfaceView;
                if (PlayerSettingCenter.isFixSetLayoutParamsANR().booleanValue()) {
                    str = "SurfaceViewRefreshUtil.recreateSurface";
                } else {
                    str = "UNKNOWN";
                }
                interfaceC1670780tTF.Od(marginLayoutParams, str);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView, marginLayoutParams);
        }
    }

    @Override // X.InterfaceC20105613et
    public final void LJ(InterfaceC20177513qU interfaceC20177513qU) {
        this.c = interfaceC20177513qU;
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIJJ(C20067713Xc c20067713Xc) {
        if (PlayerSettingCenter.isSupportRefreshSurfaceForWrappedVideoView()) {
            this.d.LIZJ = c20067713Xc;
        }
    }

    public SurfaceViewHolder(C0XK3 c0xk3) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.a = c0xk3;
        c0xk3.setRelatedSurfaceHolder(this);
        if (PlayerSettingCenter.isSupportRefreshSurfaceForWrappedVideoView()) {
            if (PlayerSettingCenter.isEnableSetSurfaceOptimize()) {
                C13XX.LJII(c0xk3.getHolder().getSurface(), new C20178013qZ(c0xk3));
            } else {
                this.d = new C20178513qe();
            }
        }
        SurfaceHolder holder = c0xk3.getHolder();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.13qT
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(surfaceHolder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(SurfaceHolder surfaceHolder) {
                SimRadar.keyScan("SurfaceViewHolder", "onCreated", surfaceHolder.getSurface());
                if (this.a.b == null) {
                    this.a.b = surfaceHolder.getSurface();
                }
                InterfaceC20177513qU interfaceC20177513qU = this.a.c;
                if (interfaceC20177513qU != null) {
                    interfaceC20177513qU.LIZ();
                }
                if (PlayerSettingCenter.isSupportRefreshSurfaceForWrappedVideoView() && !PlayerSettingCenter.isEnableSetSurfaceOptimize()) {
                    Surface surface = surfaceHolder.getSurface();
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    C13XX.LIZ.put(surface, surfaceHolder);
                    Surface surface2 = surfaceHolder.getSurface();
                    SurfaceViewHolder listener = this.a;
                    Intrinsics.checkNotNullParameter(surface2, "surface");
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    C13XX.LIZJ.put(surface2, listener);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                SimRadar.keyScan("SurfaceViewHolder", "onDestroyed", surfaceHolder.getSurface());
                InterfaceC20177513qU interfaceC20177513qU = this.a.c;
                if (interfaceC20177513qU != null) {
                    interfaceC20177513qU.onSurfaceDestroy();
                }
                this.a.b = null;
                if (PlayerSettingCenter.isSupportRefreshSurfaceForWrappedVideoView()) {
                    if (PlayerSettingCenter.isEnableSetSurfaceOptimize()) {
                        C13XX.LJI(surfaceHolder.getSurface(), false);
                        return;
                    }
                    Surface surface = surfaceHolder.getSurface();
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    C13XX.LIZ.remove(surface);
                    Surface surface2 = surfaceHolder.getSurface();
                    Intrinsics.checkNotNullParameter(surface2, "surface");
                    C13XX.LIZJ.remove(surface2);
                    C13XX.LJFF(surfaceHolder.getSurface());
                }
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        holder.addCallback(callback);
    }

    @Override // X.InterfaceC20105613et
    public final void LIZ(FrameLayout frameLayout) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        C0XK3 c0xk3 = this.a;
        if (c0xk3 != null) {
            ViewParent parent = c0xk3.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c0xk3);
            }
        }
        frameLayout.addView(this.a, layoutParams);
    }
}
