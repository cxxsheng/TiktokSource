package com.bytedance.android.livesdk.player.extrarender.game;

import X.C0XNL;
import X.C0ZP7;
import X.C0ZP9;
import X.C0ZQ6;
import X.C903470ZPq;
import X.InterfaceC903780ZQv;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderController;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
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
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GameExtraRenderView extends FrameLayout implements InterfaceC903780ZQv {
    public static final /* synthetic */ int i = 0;
    public ExtraRenderController a;
    public final Lazy b;
    public FrameLayout c;
    public Surface d;
    public IRenderView e;
    public int f;
    public int g;
    public final Lazy h;

    @Override // X.InterfaceC903780ZQv
    public final View LIZ() {
        return this;
    }

    public final FrameLayout getBackgroundView() {
        return this.c;
    }

    public final ExtraRenderController getRenderController() {
        return this.a;
    }

    private final boolean getEnableSurface() {
        return ((C903470ZPq) this.a.LIZJ.getValue()).LJ();
    }

    private final C0ZQ6 getSurfaceHolderListener() {
        return (C0ZQ6) this.h.getValue();
    }

    @Override // X.InterfaceC903780ZQv
    public final boolean LIZIZ() {
        return this.e.getSelfView() instanceof SurfaceView;
    }

    public final FrameLayout getRenderViewWrapper() {
        return (FrameLayout) this.b.getValue();
    }

    public final TextureRenderView LJFF() {
        TextureRenderView textureRenderView = new TextureRenderView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textureRenderView, layoutParams);
        textureRenderView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZQ7
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture st, int i2, int i3) {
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
                ExtraRenderController renderController = this.a.getRenderController();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove extra surface@");
                Surface surface = this.a.d;
                if (surface != null) {
                    numValueOf = Integer.valueOf(surface.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" onSurfaceTextureDestroyed");
                renderController.LJJ(StringBuilderCache.release(sb), true);
                this.a.getRenderController().LIZ.g.removeExtraSurface(this.a.d, 1);
                this.a.d = null;
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture st, int i2, int i3) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(st, "st");
                this.a.d = new Surface(st);
                ExtraRenderController renderController = this.a.getRenderController();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set extra surface@");
                Surface surface = this.a.d;
                if (surface != null) {
                    numValueOf = Integer.valueOf(surface.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" onSurfaceTextureAvailable");
                renderController.LJJ(StringBuilderCache.release(sb), true);
                this.a.getRenderController().LIZ.g.setExtraSurface(this.a.d, 1);
            }
        });
        return textureRenderView;
    }

    public final void LIZJ() {
        if (getVisibility() != 0) {
            return;
        }
        Rect surfaceViewPos = getSurfaceViewPos();
        int iLJ = C0ZP9.LJ();
        if (surfaceViewPos != null && surfaceViewPos.centerX() < iLJ) {
            ExtraRenderController extraRenderController = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("abnormal case, unselected SurfaceView still on screen, try set gone/visible,");
            sb.append(surfaceViewPos);
            extraRenderController.LJJ(StringBuilderCache.release(sb), false);
            this.e.setVisibility(8);
            this.e.setVisibility(0);
        }
    }

    public final SurfaceRenderView LJ() {
        SurfaceRenderView surfaceRenderView = new SurfaceRenderView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceRenderView, layoutParams);
        surfaceRenderView.getHolder().removeCallback(getSurfaceHolderListener());
        SurfaceHolder holder = surfaceRenderView.getHolder();
        C0ZQ6 surfaceHolderListener = getSurfaceHolderListener();
        if (surfaceHolderListener != null) {
            CallbackContextCarrier.captureAndSet(surfaceHolderListener);
        }
        holder.addCallback(surfaceHolderListener);
        return surfaceRenderView;
    }

    private final Rect getSurfaceViewPos() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField;
        Object obj;
        View selfView = this.e.getSelfView();
        if (!LIZIZ()) {
            return null;
        }
        try {
            Class<? super Object> superclass = selfView.getClass().getSuperclass();
            if (superclass != null) {
                declaredField = superclass.getDeclaredField("mRTLastReportedPosition");
            } else {
                declaredField = null;
            }
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            if (declaredField == null) {
                obj = null;
            } else {
                obj = declaredField.get(selfView);
            }
            if (obj instanceof Rect) {
                return (Rect) obj;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.gam.gam156", "gsurvpos1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public final void setBackgroundView(FrameLayout frameLayout) {
        this.c = frameLayout;
    }

    public final void setRenderController(ExtraRenderController extraRenderController) {
        Intrinsics.checkNotNullParameter(extraRenderController, "<set-?>");
        this.a = extraRenderController;
    }

    public final void setScaleType(int i2) {
        this.e.setScaleType(i2);
    }

    @Override // android.view.View, X.InterfaceC903780ZQv
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (LIZIZ()) {
            this.e.setVisibility(i2);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.gam.gam156", "com_bytedance_android_livesdk_player_extrarender_game_GameExtraRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameExtraRenderView(Context context, ExtraRenderController renderController) {
        IRenderView iRenderViewLJFF;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderController, "renderController");
        this.a = renderController;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 46));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 420));
        setId(R.id._1bg_res_0x7f0ab1fc);
        SceneContextHookUtil.setViewInvokePoint(this, "com.bytedance.android.livesdk.player.extrarender.game.GameExtraRenderView.<init>()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        if (this.a.LJIIIZ() <= 2) {
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setVisibility(8);
            addView(frameLayout);
            this.c = frameLayout;
        }
        PlayerExtraRenderInfo playerExtraRenderInfo = this.a.LJFF;
        boolean z = playerExtraRenderInfo.LJIIIZ;
        C0ZP7 c0zp7 = playerExtraRenderInfo.LIZJ;
        int i2 = c0zp7.LIZLLL;
        int i3 = c0zp7.LJ;
        if (!z && getEnableSurface()) {
            iRenderViewLJFF = LJ();
        } else {
            iRenderViewLJFF = LJFF();
        }
        this.e = iRenderViewLJFF;
        LJI(i2, i3, true);
        if (z) {
            setScaleType(2);
        } else {
            setScaleType(3);
        }
        getRenderViewWrapper().addView(this.e.getSelfView());
        addView(getRenderViewWrapper());
        setVisibility(8);
        ExtraRenderController extraRenderController = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create and init extraRenderView@");
        sb.append(hashCode());
        sb.append(" useSurface: ");
        sb.append(this.e instanceof SurfaceRenderView);
        extraRenderController.LJJ(StringBuilderCache.release(sb), true);
    }

    public final void LJI(int i2, int i3, boolean z) {
        if (this.f != i2 || this.g != i3 || z) {
            this.f = i2;
            this.g = i3;
            this.e.setVideoSize(i2, i3);
        }
    }

    public final void LIZLLL(boolean z, Rect rect, Rect restoreRect) {
        Intrinsics.checkNotNullParameter(restoreRect, "restoreRect");
        C0ZP7 c0zp7 = this.a.LJFF.LIZJ;
        int i2 = c0zp7.LIZLLL;
        int i3 = c0zp7.LJ;
        if (z) {
            if (LIZIZ() && rect != null && !rect.isEmpty()) {
                this.a.LJJ("reset surfaceView to textureView for crop!", false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getRenderViewWrapper(), this.e.getSelfView());
                this.e = LJFF();
                LJI(i2, i3, true);
                getRenderViewWrapper().addView(this.e.getSelfView());
                return;
            }
            return;
        }
        if (LIZIZ() || !getEnableSurface()) {
            return;
        }
        this.a.LJJ("reset textureView to surfaceView for smooth show!", false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getRenderViewWrapper(), this.e.getSelfView());
        this.e = LJ();
        LJI(i2, i3, true);
        getRenderViewWrapper().addView(this.e.getSelfView());
    }
}
