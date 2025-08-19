package com.ss.android.ugc.aweme.im.sdk.chat.ecommerce;

import X.C0M17;
import X.C1733910v74;
import X.C1733920v75;
import X.C1740710vI2;
import X.C1752030vaI;
import X.C1752300vaj;
import X.C1752310vak;
import X.InterfaceC1754250vds;
import X.InterfaceC2351151Gty;
import X.RunnableC1752270vag;
import Y.ACListenerS71S0100000_34;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.ecommerce.IMVideoPlayViewHolder;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class IMVideoPlayViewHolder extends RecyclerView.ViewHolder implements InterfaceC2351151Gty {
    public final View a;
    public FrameLayout b;
    public DmtStatusView c;
    public RemoteImageView d;
    public KeepSurfaceTextureView e;
    public ImageView f;
    public ImageView g;
    public String h;
    public String i;
    public C1752030vaI j;
    public Boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10648m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public C1752300vaj r;
    public final RunnableC1752270vag s;

    @Override // X.InterfaceC2351151Gty
    public final void LLD(boolean z) {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPlayComplete() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onProgressUpdate(int i, int i2) {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onVideoSizeChanged(int i, int i2) {
    }

    public final TTVideoPlayerManager i2() {
        return (TTVideoPlayerManager) this.p.getValue();
    }

    public final void h2() {
        TimonTransmit.android_view_View_removeCallbacks(this.a, this.s);
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.reset();
    }

    @Override // X.InterfaceC2351151Gty
    public final void onRenderStart() {
        C1733920v75 c1733920v75LIZIZ;
        RemoteImageView remoteImageView = this.d;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCoverIv");
            remoteImageView = null;
        }
        remoteImageView.setAlpha(0.0f);
        h2();
        C1733910v74 c1733910v74 = C1733910v74.a;
        String str = this.i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1733910v74.getClass();
        if (str != null && (c1733920v75LIZIZ = C1733910v74.LIZIZ(str)) != null) {
            c1733920v75LIZIZ.LJIIIIZZ = Long.valueOf(jCurrentTimeMillis);
        }
    }

    public final void j2() {
        if (Intrinsics.areEqual(this.k, Boolean.FALSE)) {
            Context context = this.a.getContext();
            if (context != null) {
                UIUtils.displayToast(C1740710vI2.LIZJ(), context.getString(R.string.__res_0x7f114529));
            }
            h2();
            l2(false);
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(this.a, this.s);
        TimonTransmit.android_view_View_postDelayed(this.a, this.s, 400L);
        if (Intrinsics.areEqual(this.k, Boolean.TRUE)) {
            KeepSurfaceTextureView keepSurfaceTextureView = this.e;
            if (keepSurfaceTextureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoTextureView");
                keepSurfaceTextureView = null;
            }
            if (keepSurfaceTextureView.c) {
                this.l = false;
                C1752310vak.LJ(this.i);
                i2().LJIIJJI();
                C1733910v74 c1733910v74 = C1733910v74.a;
                String str = this.i;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1733910v74.getClass();
                C1733910v74.LJFF(jCurrentTimeMillis, str);
                C1752310vak.LIZ(this.i, this.f10648m);
                return;
            }
        }
        this.l = true;
    }

    @Override // X.InterfaceC2351151Gty
    public final void m(boolean z) {
        h2();
        l2(z);
    }

    @Override // X.InterfaceC2351151Gty
    public final void onError(String str) {
        h2();
        Context context = this.a.getContext();
        if (context != null) {
            UIUtils.displayToast(C1740710vI2.LIZJ(), context.getString(R.string.__res_0x7f114cb0));
        }
        h2();
        l2(false);
    }

    public final void l2(boolean z) {
        ImageView imageView = null;
        if (z) {
            ImageView imageView2 = this.f;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playControlButton");
                imageView2 = null;
            }
            if (imageView2.getVisibility() == 0) {
                final ImageView imageView3 = this.f;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playControlButton");
                    imageView3 = null;
                }
                ImageView imageView4 = this.f;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playControlButton");
                    imageView4 = null;
                }
                if (imageView4.getVisibility() == 0 && imageView3 != null) {
                    imageView3.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.0Uan
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            imageView3.setVisibility(8);
                        }
                    }).start();
                    return;
                }
                return;
            }
            return;
        }
        ImageView imageView5 = this.f;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playControlButton");
            imageView5 = null;
        }
        if (imageView5.getVisibility() == 0) {
            return;
        }
        ImageView imageView6 = this.f;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playControlButton");
        } else {
            imageView = imageView6;
        }
        imageView.setScaleX(2.5f);
        imageView.setScaleY(2.5f);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.0vah
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        }).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v41, types: [X.0vag] */
    public IMVideoPlayViewHolder(View rootView) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        int iLJJJ = 0;
        this.j = new C1752030vaI(0);
        this.l = true;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 851));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 850));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 852));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS865S0100000_34(this, 853));
        this.q = lazy;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getLegacy().LJJJJJL()) {
            InterfaceC1754250vds legacy = platformAbility.getLegacy();
            Context context = rootView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iLJJJ = legacy.LJJJ(context);
        }
        View view = (View) lazy.getValue();
        FrameLayout frameLayout = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.bottomMargin = iLJJJ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.oe3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.gko);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.v_8_res_0x7f0a9226);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = remoteImageView;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCoverIv");
            remoteImageView = null;
        }
        remoteImageView.setAlpha(1.0f);
        RemoteImageView remoteImageView2 = this.d;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCoverIv");
            remoteImageView2 = null;
        }
        remoteImageView2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zbt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (KeepSurfaceTextureView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.na__res_0x7f0a59ae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.nab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        KeepSurfaceTextureView keepSurfaceTextureView = this.e;
        if (keepSurfaceTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTextureView");
            keepSurfaceTextureView = null;
        }
        keepSurfaceTextureView.setSurfaceTextureListener(new C0M17() { // from class: X.0vad
            @Override // X.C0M17, android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.a.i2().LJJII();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                TTVideoPlayerManager tTVideoPlayerManagerI2 = this.a.i2();
                KeepSurfaceTextureView keepSurfaceTextureView2 = this.a.e;
                if (keepSurfaceTextureView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoTextureView");
                    keepSurfaceTextureView2 = null;
                }
                tTVideoPlayerManagerI2.LJJI(keepSurfaceTextureView2.getSurface());
                IMVideoPlayViewHolder iMVideoPlayViewHolder = this.a;
                if (iMVideoPlayViewHolder.l) {
                    iMVideoPlayViewHolder.j2();
                }
            }
        });
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(rootView.getContext()));
        FrameLayout frameLayout2 = this.b;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playVideoLayout");
        } else {
            frameLayout = frameLayout2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS71S0100000_34(this, 37));
        platformAbility.getPad().executeOperationInPadMode(new ALambdaS559S0200000_34(rootView, this, 75));
        this.s = new Runnable() { // from class: X.0vag
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtStatusView dmtStatusView2 = this.a.c;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
                    dmtStatusView2 = null;
                }
                dmtStatusView2.showLoading();
            }
        };
    }

    public final void k2(float f, float f2, int i, int i2) {
        if (i > 0 && i2 > 0) {
            float f3 = i2 / i;
            float f4 = f2 / f;
            FrameLayout frameLayout = this.b;
            FrameLayout frameLayout2 = null;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playVideoLayout");
                frameLayout = null;
            }
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (f3 > f4 * 0.8f) {
                layoutParams.width = (int) (f2 / f3);
                layoutParams.height = (int) f2;
            } else {
                layoutParams.width = (int) f;
                layoutParams.height = (int) (f * f3);
            }
            FrameLayout frameLayout3 = this.b;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playVideoLayout");
            } else {
                frameLayout2 = frameLayout3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
        }
    }
}
