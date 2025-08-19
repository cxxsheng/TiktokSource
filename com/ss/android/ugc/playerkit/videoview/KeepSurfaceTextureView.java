package com.ss.android.ugc.playerkit.videoview;

import X.C0XNL;
import X.C0ZR6;
import X.C13XX;
import X.C20067713Xc;
import X.C818160VwR;
import X.C908100Zd7;
import X.InterfaceC1670780tTF;
import X.InterfaceC20067813Xd;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IVideoSurfaceListener;
import com.ss.android.ugc.aweme.player.sdk.util.SurfaceWrapper;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* loaded from: classes36.dex */
public class KeepSurfaceTextureView extends TextureView implements InterfaceC20067813Xd, InterfaceC1670780tTF {
    public SurfaceTexture a;
    public SurfaceWrapper b;
    public boolean c;
    public boolean d;
    public C908100Zd7 e;
    public TextureView.SurfaceTextureListener f;

    public KeepSurfaceTextureView() {
        throw null;
    }

    public final /* synthetic */ void LIZ(String str, String str2, ViewGroup.LayoutParams layoutParams) {
        C0ZR6.LIZ(this, str, str2, layoutParams);
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIILIIL(String str, boolean z) {
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIJJ(C20067713Xc c20067713Xc) {
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    public final void LIZIZ() {
        LIZJ();
    }

    public Surface getSurface() {
        return this.b;
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIIJ() {
        LJJI("EngineRefreshSurfaceHelper: NativeWindow");
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = true;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = false;
    }

    @Override // X.InterfaceC1670780tTF
    public final void Kd() {
        C0ZR6.LIZ(this, "reqLy", "VideoScaling", getLayoutParams());
        super.requestLayout();
    }

    private void LIZJ() {
        SurfaceWrapper surfaceWrapper;
        WeakReference<IVideoSurfaceListener> weakReference;
        IVideoSurfaceListener iVideoSurfaceListener;
        SurfaceTexture surfaceTexture = this.a;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.a = null;
        }
        if (Config.getInstance() != null && Config.getInstance().isEnableSurfaceLifeCycleNotification() && (surfaceWrapper = this.b) != null && (weakReference = surfaceWrapper.a) != null && (iVideoSurfaceListener = weakReference.get()) != null) {
            iVideoSurfaceListener.LIZJ(this.b);
        }
        SurfaceWrapper surfaceWrapper2 = this.b;
        if (surfaceWrapper2 != null) {
            C13XX.LJFF(surfaceWrapper2);
            this.b.release();
            this.b = null;
        }
    }

    @Override // X.InterfaceC1670780tTF
    public C908100Zd7 getLogger() {
        if (this.e == null && getSurface() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSurface());
            sb.append("");
            this.e = new C908100Zd7(StringBuilderCache.release(sb));
        }
        return this.e;
    }

    public final void LJ() {
        SurfaceWrapper surfaceWrapper;
        if (this.a != null && (surfaceWrapper = this.b) != null && surfaceWrapper.isValid()) {
            if (!this.c) {
                if (this.a != getSurfaceTexture()) {
                    setSurfaceTexture(this.a);
                    this.c = true;
                    TextureView.SurfaceTextureListener surfaceTextureListener = this.f;
                    if (surfaceTextureListener != null) {
                        surfaceTextureListener.onSurfaceTextureAvailable(this.a, getWidth(), getHeight());
                    }
                    this.b.c = getWidth();
                    this.b.d = getHeight();
                    return;
                }
                LIZJ();
                return;
            }
            return;
        }
        LIZJ();
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.f = surfaceTextureListener;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Od(layoutParams, "UNKNOWN");
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        Md(f, "UNKNOWN");
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        Ld(f, "UNKNOWN");
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        Qd(f, "UNKNOWN");
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        Rd(f, "UNKNOWN");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        Nd(i, "UNKNOWN");
    }

    @Override // android.view.View
    public final void startAnimation(Animation animation) {
        Pd("UNKNOWN", animation);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0 && this.d) {
            LJ();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.KeepSurfaceTextureView", "com_ss_android_ugc_playerkit_videoview_KeepSurfaceTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJJI(String str) {
        TextureView.SurfaceTextureListener surfaceTextureListener;
        if (this.d && (surfaceTextureListener = getSurfaceTextureListener()) != null) {
            if (PlayerLog.LIZ) {
                PlayerLog.LIZIZ("KeepSurfaceTextureView", "refreshSurface.");
            }
            SurfaceWrapper surfaceWrapper = this.b;
            if (surfaceWrapper != null) {
                C13XX.LJFF(surfaceWrapper);
                this.b.release();
                this.b = null;
                if (this.a != null) {
                    this.b = new SurfaceWrapper(this.a, this);
                    surfaceTextureListener.onSurfaceTextureAvailable(this.a, getWidth(), getHeight());
                    this.b.c = getWidth();
                    this.b.d = getHeight();
                }
            }
        }
    }

    public KeepSurfaceTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Ld(float f, String str) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f);
            sb.append("");
            logger.LIZ("scaleY", str, StringBuilderCache.release(sb));
        }
        super.setScaleY(f);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Md(float f, String str) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f);
            sb.append("");
            logger.LIZ("scaleX", str, StringBuilderCache.release(sb));
        }
        super.setScaleX(f);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Nd(int i, String str) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("");
            logger.LIZ("visible", str, StringBuilderCache.release(sb));
        }
        super.setVisibility(i);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Pd(String str, Animation animation) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            logger.LIZ("stAnim", str, "");
        }
        super.startAnimation(animation);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Qd(float f, String str) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f);
            sb.append("");
            logger.LIZ("transX", str, StringBuilderCache.release(sb));
        }
        super.setTranslationX(f);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Rd(float f, String str) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f);
            sb.append("");
            logger.LIZ("transY", str, StringBuilderCache.release(sb));
        }
        super.setTranslationY(f);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Od(ViewGroup.LayoutParams layoutParams, String str) {
        LIZ("setLp", str, layoutParams);
        if (Looper.getMainLooper() != Looper.myLooper() && (this instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
            return;
        }
        super.setLayoutParams(layoutParams);
    }

    public KeepSurfaceTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.13qp
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                SimRadar.keyScan("KeepSurfaceTextureView", "onDestroyed", surfaceTexture);
                KeepSurfaceTextureView keepSurfaceTextureView = this.a;
                keepSurfaceTextureView.c = false;
                TextureView.SurfaceTextureListener surfaceTextureListener = keepSurfaceTextureView.f;
                if (surfaceTextureListener != null && surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture)) {
                    this.a.getClass();
                    this.a.LIZIZ();
                    return true;
                }
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                SurfaceWrapper surfaceWrapper;
                WeakReference<IVideoSurfaceListener> weakReference;
                IVideoSurfaceListener iVideoSurfaceListener;
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.f;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
                }
                if (Config.getInstance() != null && Config.getInstance().isEnableSurfaceLifeCycleNotification() && (surfaceWrapper = this.a.b) != null && (weakReference = surfaceWrapper.a) != null && (iVideoSurfaceListener = weakReference.get()) != null) {
                    iVideoSurfaceListener.LIZIZ();
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.f;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i2, i3);
                }
                SurfaceWrapper surfaceWrapper = this.a.b;
                if (surfaceWrapper != null) {
                    surfaceWrapper.c = i2;
                    surfaceWrapper.d = i3;
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
                SurfaceWrapper surfaceWrapper;
                WeakReference<IVideoSurfaceListener> weakReference;
                IVideoSurfaceListener iVideoSurfaceListener;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("width:");
                sb.append(i2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("height:");
                sb2.append(i3);
                SimRadar.keyScan("KeepSurfaceTextureView", "onAvailable", surfaceTexture, StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
                KeepSurfaceTextureView keepSurfaceTextureView = this.a;
                if (surfaceTexture != keepSurfaceTextureView.a) {
                    keepSurfaceTextureView.LIZIZ();
                }
                KeepSurfaceTextureView keepSurfaceTextureView2 = this.a;
                if (keepSurfaceTextureView2.a == null) {
                    keepSurfaceTextureView2.a = surfaceTexture;
                    keepSurfaceTextureView2.b = new SurfaceWrapper(this.a.a, this.a);
                    SurfaceWrapper surfaceWrapper2 = this.a.b;
                    surfaceWrapper2.c = i2;
                    surfaceWrapper2.d = i3;
                }
                KeepSurfaceTextureView keepSurfaceTextureView3 = this.a;
                keepSurfaceTextureView3.c = true;
                TextureView.SurfaceTextureListener surfaceTextureListener = keepSurfaceTextureView3.f;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(keepSurfaceTextureView3.a, i2, i3);
                }
                if (Config.getInstance() != null && Config.getInstance().isEnableSurfaceLifeCycleNotification() && (surfaceWrapper = this.a.b) != null && (weakReference = surfaceWrapper.a) != null && (iVideoSurfaceListener = weakReference.get()) != null) {
                    iVideoSurfaceListener.LIZ();
                }
            }
        });
    }
}
