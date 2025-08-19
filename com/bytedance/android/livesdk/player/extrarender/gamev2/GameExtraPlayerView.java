package com.bytedance.android.livesdk.player.extrarender.gamev2;

import X.C0XNL;
import X.C0ZP7;
import X.C0ZQ1;
import X.InterfaceC903780ZQv;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.extrarender.gamev2.GameExtraPlayerController;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GameExtraPlayerView extends FrameLayout implements InterfaceC903780ZQv {
    public GameExtraPlayerController a;
    public Surface b;
    public IRenderView c;
    public int d;
    public int e;
    public final Lazy f;

    @Override // X.InterfaceC903780ZQv
    public final View LIZ() {
        return this;
    }

    public final GameExtraPlayerController getController() {
        return this.a;
    }

    private final C0ZQ1 getSurfaceHolderListener() {
        return (C0ZQ1) this.f.getValue();
    }

    @Override // X.InterfaceC903780ZQv
    public final boolean LIZIZ() {
        return this.c.getSelfView() instanceof SurfaceView;
    }

    public final TextureRenderView LIZLLL() {
        TextureRenderView textureRenderView = new TextureRenderView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textureRenderView, layoutParams);
        textureRenderView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZQ4
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture st, int i, int i2) {
                Intrinsics.checkNotNullParameter(st, "st");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture st) {
                Intrinsics.checkNotNullParameter(st, "st");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture st) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(st, "st");
                GameExtraPlayerController controller = this.a.getController();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove extra surface@");
                Surface surface = this.a.b;
                if (surface != null) {
                    numValueOf = Integer.valueOf(surface.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" onSurfaceTextureDestroyed");
                controller.LJIIJ(StringBuilderCache.release(sb), true);
                this.a.getController().LIZ.g.removeExtraSurface(this.a.b, 1);
                this.a.b = null;
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture st, int i, int i2) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(st, "st");
                this.a.b = new Surface(st);
                GameExtraPlayerController controller = this.a.getController();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set extra surface@");
                Surface surface = this.a.b;
                if (surface != null) {
                    numValueOf = Integer.valueOf(surface.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" onSurfaceTextureAvailable");
                controller.LJIIJ(StringBuilderCache.release(sb), true);
                this.a.getController().LIZ.g.setExtraSurface(this.a.b, 1);
            }
        });
        return textureRenderView;
    }

    public final SurfaceRenderView LIZJ() {
        SurfaceRenderView surfaceRenderView = new SurfaceRenderView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceRenderView, layoutParams);
        surfaceRenderView.getHolder().removeCallback(getSurfaceHolderListener());
        SurfaceHolder holder = surfaceRenderView.getHolder();
        C0ZQ1 surfaceHolderListener = getSurfaceHolderListener();
        if (surfaceHolderListener != null) {
            CallbackContextCarrier.captureAndSet(surfaceHolderListener);
        }
        holder.addCallback(surfaceHolderListener);
        return surfaceRenderView;
    }

    public final void setController(GameExtraPlayerController gameExtraPlayerController) {
        Intrinsics.checkNotNullParameter(gameExtraPlayerController, "<set-?>");
        this.a = gameExtraPlayerController;
    }

    public final void setScaleType(int i) {
        this.c.setScaleType(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.gam77.gam139", "com_bytedance_android_livesdk_player_extrarender_gamev2_GameExtraPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, X.InterfaceC903780ZQv
    public void setVisibility(int i) {
        if (i == getVisibility()) {
            return;
        }
        super.setVisibility(i);
        if (LIZIZ()) {
            GameExtraPlayerController gameExtraPlayerController = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surface_view visibility change: ");
            sb.append(i);
            gameExtraPlayerController.LJIIJ(StringBuilderCache.release(sb), false);
            this.c.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameExtraPlayerView(Context context, GameExtraPlayerController controller) {
        IRenderView iRenderViewLIZLLL;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a = controller;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 424));
        setId(R.id._1bg_res_0x7f0ab1fc);
        SceneContextHookUtil.setViewInvokePoint(this, "com.bytedance.android.livesdk.player.extrarender.gamev2.GameExtraPlayerView.<init>()");
        if (!this.a.LJ.LJ) {
            iRenderViewLIZLLL = LIZJ();
        } else {
            iRenderViewLIZLLL = LIZLLL();
        }
        this.c = iRenderViewLIZLLL;
        setScaleType(2);
        C0ZP7 c0zp7 = this.a.LJ.LIZLLL;
        LJ(c0zp7.LIZLLL, c0zp7.LJ, true);
        addView(this.c.getSelfView());
        GameExtraPlayerController gameExtraPlayerController = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create and init GameExtraPlayerView@");
        sb.append(hashCode());
        sb.append(" useSurface: ");
        sb.append(this.c instanceof SurfaceRenderView);
        gameExtraPlayerController.LJIIJ(StringBuilderCache.release(sb), true);
    }

    public final void LJ(int i, int i2, boolean z) {
        if (this.d != i || this.e != i2 || z) {
            this.d = i;
            this.e = i2;
            this.c.setVideoSize(i, i2);
            GameExtraPlayerController gameExtraPlayerController = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set extra video size: (");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            sb.append(')');
            gameExtraPlayerController.LJIIJ(StringBuilderCache.release(sb), false);
        }
    }
}
