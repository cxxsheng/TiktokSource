package com.tt.miniapphost.cardhost;

import X.C0XNL;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class MiniAppTextureRenderView extends TextureView {
    public SurfaceTexture renderTexture;
    public Surface surface;
    public boolean textureAvailable;
    public TextureView.SurfaceTextureListener textureListener;

    public boolean com_tt_miniapphost_cardhost_MiniAppTextureRenderView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapphost_cardhost_MiniAppTextureRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final boolean shouldForceToKeepSurface() {
        return false;
    }

    public final Surface getSurface() {
        return this.surface;
    }

    public final boolean isTextureAvailable() {
        return this.textureAvailable;
    }

    public final void releaseSurface() {
        releaseSurface(true);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (shouldForceToKeepSurface()) {
            releaseSurface();
        }
    }

    private final void resume() {
        Surface surface;
        if (this.renderTexture != null && (surface = this.surface) != null) {
            Intrinsics.checkNotNull(surface);
            if (surface.isValid()) {
                if (!this.textureAvailable) {
                    if (this.renderTexture != getSurfaceTexture()) {
                        try {
                            SurfaceTexture surfaceTexture = this.renderTexture;
                            Intrinsics.checkNotNull(surfaceTexture);
                            setSurfaceTexture(surfaceTexture);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.min1.car59.min165", "res3", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        this.textureAvailable = true;
                        TextureView.SurfaceTextureListener surfaceTextureListener = this.textureListener;
                        if (surfaceTextureListener != null) {
                            Intrinsics.checkNotNull(surfaceTextureListener);
                            SurfaceTexture surfaceTexture2 = this.renderTexture;
                            Intrinsics.checkNotNull(surfaceTexture2);
                            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture2, getWidth(), getHeight());
                            return;
                        }
                        return;
                    }
                    releaseSurface(!shouldForceToKeepSurface());
                    return;
                }
                return;
            }
        }
        releaseSurface(!shouldForceToKeepSurface());
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.textureListener = surfaceTextureListener;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            resume();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppTextureRenderView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.tt.miniapphost.cardhost.MiniAppTextureRenderView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture texture) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                TextureView.SurfaceTextureListener surfaceTextureListener = MiniAppTextureRenderView.this.textureListener;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(texture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture texture) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                MiniAppTextureRenderView miniAppTextureRenderView = MiniAppTextureRenderView.this;
                miniAppTextureRenderView.textureAvailable = false;
                TextureView.SurfaceTextureListener surfaceTextureListener = miniAppTextureRenderView.textureListener;
                if (surfaceTextureListener != null) {
                    Intrinsics.checkNotNull(surfaceTextureListener);
                    if (!surfaceTextureListener.onSurfaceTextureDestroyed(texture)) {
                        return false;
                    }
                }
                if (MiniAppTextureRenderView.this.shouldForceToKeepSurface()) {
                    return false;
                }
                MiniAppTextureRenderView.this.releaseSurface();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture texture, int i, int i2) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                TextureView.SurfaceTextureListener surfaceTextureListener = MiniAppTextureRenderView.this.textureListener;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(texture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture texture, int i, int i2) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                MiniAppTextureRenderView.this.releaseSurface();
                MiniAppTextureRenderView miniAppTextureRenderView = MiniAppTextureRenderView.this;
                if (miniAppTextureRenderView.renderTexture == null) {
                    miniAppTextureRenderView.renderTexture = texture;
                    miniAppTextureRenderView.surface = new Surface(MiniAppTextureRenderView.this.renderTexture);
                }
                MiniAppTextureRenderView miniAppTextureRenderView2 = MiniAppTextureRenderView.this;
                miniAppTextureRenderView2.textureAvailable = true;
                TextureView.SurfaceTextureListener surfaceTextureListener = miniAppTextureRenderView2.textureListener;
                if (surfaceTextureListener != null) {
                    SurfaceTexture surfaceTexture = miniAppTextureRenderView2.renderTexture;
                    Intrinsics.checkNotNull(surfaceTexture);
                    surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i, i2);
                }
            }
        });
        setOpaque(false);
    }

    private final void releaseSurface(boolean z) {
        SurfaceTexture surfaceTexture = this.renderTexture;
        if (surfaceTexture != null && z) {
            surfaceTexture.release();
            this.renderTexture = null;
        }
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
            this.surface = null;
        }
    }

    public static boolean com_tt_miniapphost_cardhost_MiniAppTextureRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MiniAppTextureRenderView miniAppTextureRenderView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(miniAppTextureRenderView.com_tt_miniapphost_cardhost_MiniAppTextureRenderView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, miniAppTextureRenderView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.car59.min165", "com_tt_miniapphost_cardhost_MiniAppTextureRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
