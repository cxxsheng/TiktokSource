package com.minigame.merge.miniapp.video.view.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.video.view.widget.VideoTextureView;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;

/* loaded from: classes16.dex */
public class VideoTextureView extends TextureView {
    public TextureView.SurfaceTextureListener a;
    public boolean b;
    public Surface c;
    public SurfaceTexture d;
    public int e;
    public int f;
    public String g;

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.a = surfaceTextureListener;
    }

    public void setObjectFit(String str) {
        if (!TextUtils.equals(this.g, str) && str != null) {
            this.g = str;
            requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.v.w.VideoTextureView", "com_minigame_merge_miniapp_video_view_widget_VideoTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public VideoTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = "contain";
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZRJ
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                Surface surface;
                VideoTextureView videoTextureView = this.a;
                if (!videoTextureView.b && (surface = videoTextureView.c) != null) {
                    surface.release();
                    VideoTextureView videoTextureView2 = this.a;
                    videoTextureView2.c = null;
                    videoTextureView2.d = null;
                }
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.a;
                if (surfaceTextureListener != null && surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture)) {
                    VideoTextureView videoTextureView3 = this.a;
                    videoTextureView3.b = false;
                    videoTextureView3.c = null;
                    videoTextureView3.d = null;
                    return true;
                }
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                VideoTextureView videoTextureView = this.a;
                Surface surface = videoTextureView.c;
                if (surface != null && (!videoTextureView.b || !surface.isValid())) {
                    this.a.c.release();
                    VideoTextureView videoTextureView2 = this.a;
                    videoTextureView2.c = null;
                    videoTextureView2.d = null;
                }
                VideoTextureView videoTextureView3 = this.a;
                if (videoTextureView3.c == null) {
                    videoTextureView3.c = new Surface(surfaceTexture);
                    this.a.d = surfaceTexture;
                } else {
                    try {
                        SurfaceTexture surfaceTexture2 = videoTextureView3.d;
                        if (surfaceTexture2 != null) {
                            videoTextureView3.setSurfaceTexture(surfaceTexture2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.v.w.VideoTextureView$1", "onSurfaceTextureAvailable", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                VideoTextureView videoTextureView4 = this.a;
                videoTextureView4.b = true;
                TextureView.SurfaceTextureListener surfaceTextureListener = videoTextureView4.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(videoTextureView4.d, i, i2);
                }
            }
        });
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        AppBrandLogger.d("TextureVideoView", "onMeasure");
        if (TextUtils.equals(this.g, "fill")) {
            super.onMeasure(i, i2);
            return;
        }
        if (this.e != 0 && this.f != 0) {
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            String str = this.g;
            str.getClass();
            if (!str.equals("cover")) {
                float f = size;
                float f2 = size2;
                float f3 = f / f2;
                int i3 = this.e;
                int i4 = this.f;
                if (f3 > i3 / i4) {
                    size = (int) ((i3 / i4) * f2);
                } else {
                    size2 = (int) ((f * i4) / i3);
                }
                setMeasuredDimension(size, size2);
                return;
            }
            float f4 = size;
            float f5 = size2;
            float f6 = f4 / f5;
            int i5 = this.e;
            int i6 = this.f;
            if (f6 > i5 / i6) {
                size2 = (int) ((f4 * i6) / i5);
            } else {
                size = (int) ((i5 / i6) * f5);
            }
            setMeasuredDimension(size, size2);
            return;
        }
        setMeasuredDimension(i, i2);
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
