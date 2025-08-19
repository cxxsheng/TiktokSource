package com.ss.android.ugc.aweme.story.player.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.story.player.view.KeepSurfaceTextureView;
import defpackage.v2;

/* loaded from: classes16.dex */
public class KeepSurfaceTextureView extends TextureView {
    public SurfaceTexture a;
    public Surface b;
    public boolean c;
    public TextureView.SurfaceTextureListener d;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.pl.v.KeepSurfaceTextureView", "com_ss_android_ugc_aweme_story_player_view_KeepSurfaceTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZRA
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
