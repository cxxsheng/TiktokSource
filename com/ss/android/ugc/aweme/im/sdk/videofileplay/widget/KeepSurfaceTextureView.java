package com.ss.android.ugc.aweme.im.sdk.videofileplay.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import defpackage.v2;

/* loaded from: classes16.dex */
public class KeepSurfaceTextureView extends TextureView {
    public SurfaceTexture a;
    public Surface b;
    public boolean c;
    public TextureView.SurfaceTextureListener d;

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    public Surface getSurface() {
        return this.b;
    }

    public final void LIZ() {
        SurfaceTexture surfaceTexture = this.a;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.a = null;
        }
        Surface surface = this.b;
        if (surface != null) {
            surface.release();
            this.b = null;
        }
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.d = surfaceTextureListener;
    }

    public void setClipBorder(final float f) {
        setOutlineProvider(new ViewOutlineProvider() { // from class: X.045s
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                outline.setRoundRect(new Rect(0, 0, rect.right - rect.left, rect.bottom - rect.top), f);
            }
        });
        setClipToOutline(true);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.videofileplay.w.KeepSurfaceTextureView", "com_ss_android_ugc_aweme_im_sdk_videofileplay_widget_KeepSurfaceTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        Surface surface;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            if (this.a != null && (surface = this.b) != null && surface.isValid()) {
                if (!this.c) {
                    if (this.a != getSurfaceTexture()) {
                        setSurfaceTexture(this.a);
                        this.c = true;
                        TextureView.SurfaceTextureListener surfaceTextureListener = this.d;
                        if (surfaceTextureListener != null) {
                            surfaceTextureListener.onSurfaceTextureAvailable(this.a, getWidth(), getHeight());
                            return;
                        }
                        return;
                    }
                    LIZ();
                    return;
                }
                return;
            }
            LIZ();
        }
    }

    public KeepSurfaceTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZRD
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.d;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                KeepSurfaceTextureView keepSurfaceTextureView = this.a;
                keepSurfaceTextureView.c = false;
                TextureView.SurfaceTextureListener surfaceTextureListener = keepSurfaceTextureView.d;
                if (surfaceTextureListener == null || !surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture)) {
                    return false;
                }
                this.a.LIZ();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.d;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                this.a.LIZ();
                KeepSurfaceTextureView keepSurfaceTextureView = this.a;
                if (keepSurfaceTextureView.a == null) {
                    keepSurfaceTextureView.a = surfaceTexture;
                    keepSurfaceTextureView.b = new Surface(this.a.a);
                }
                KeepSurfaceTextureView keepSurfaceTextureView2 = this.a;
                keepSurfaceTextureView2.c = true;
                TextureView.SurfaceTextureListener surfaceTextureListener = keepSurfaceTextureView2.d;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(keepSurfaceTextureView2.a, i, i2);
                }
            }
        });
    }
}
