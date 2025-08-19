package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C0XNL;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.relations.ImFullVideoSurfaceView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ImFullVideoSurfaceView extends TextureView {
    public SurfaceTexture a;
    public Surface b;
    public boolean c;
    public TextureView.SurfaceTextureListener d;

    public final Surface getSurface() {
        return this.b;
    }

    public final void LIZ() {
        SurfaceTexture surfaceTexture = this.a;
        if (surfaceTexture != null) {
            Intrinsics.checkNotNull(surfaceTexture);
            surfaceTexture.release();
            this.a = null;
        }
        Surface surface = this.b;
        if (surface != null) {
            Intrinsics.checkNotNull(surface);
            surface.release();
            this.b = null;
        }
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.d = surfaceTextureListener;
    }

    public final void setClipBorder(final float f) {
        setOutlineProvider(new ViewOutlineProvider() { // from class: X.0460
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.ImFullVideoSurfaceView", "com_ss_android_ugc_aweme_im_sdk_relations_ImFullVideoSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
            if (this.a != null && (surface = this.b) != null) {
                Intrinsics.checkNotNull(surface);
                if (surface.isValid()) {
                    if (!this.c) {
                        if (this.a != getSurfaceTexture()) {
                            SurfaceTexture surfaceTexture = this.a;
                            Intrinsics.checkNotNull(surfaceTexture);
                            setSurfaceTexture(surfaceTexture);
                            this.c = true;
                            TextureView.SurfaceTextureListener surfaceTextureListener = this.d;
                            if (surfaceTextureListener != null) {
                                Intrinsics.checkNotNull(surfaceTextureListener);
                                SurfaceTexture surfaceTexture2 = this.a;
                                Intrinsics.checkNotNull(surfaceTexture2);
                                surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture2, getWidth(), getHeight());
                                return;
                            }
                            return;
                        }
                        LIZ();
                        return;
                    }
                    return;
                }
            }
            LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImFullVideoSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZR9
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                ImFullVideoSurfaceView imFullVideoSurfaceView = this.a;
                imFullVideoSurfaceView.c = false;
                TextureView.SurfaceTextureListener surfaceTextureListener = imFullVideoSurfaceView.d;
                if (surfaceTextureListener == null) {
                    return false;
                }
                Intrinsics.checkNotNull(surfaceTextureListener);
                if (!surfaceTextureListener.onSurfaceTextureDestroyed(surface)) {
                    return false;
                }
                this.a.LIZ();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.d;
                if (surfaceTextureListener != null) {
                    Intrinsics.checkNotNull(surfaceTextureListener);
                    surfaceTextureListener.onSurfaceTextureUpdated(surface);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.d;
                if (surfaceTextureListener != null) {
                    Intrinsics.checkNotNull(surfaceTextureListener);
                    surfaceTextureListener.onSurfaceTextureSizeChanged(surface, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                TextureView.SurfaceTextureListener surfaceTextureListener;
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.a.LIZ();
                ImFullVideoSurfaceView imFullVideoSurfaceView = this.a;
                if (imFullVideoSurfaceView.a == null) {
                    imFullVideoSurfaceView.a = surface;
                    imFullVideoSurfaceView.b = new Surface(this.a.a);
                }
                ImFullVideoSurfaceView imFullVideoSurfaceView2 = this.a;
                imFullVideoSurfaceView2.c = true;
                SurfaceTexture surfaceTexture = imFullVideoSurfaceView2.a;
                if (surfaceTexture != null && (surfaceTextureListener = imFullVideoSurfaceView2.d) != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i, i2);
                }
            }
        });
    }
}
