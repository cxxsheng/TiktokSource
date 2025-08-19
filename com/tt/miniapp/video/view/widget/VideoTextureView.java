package com.tt.miniapp.video.view.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class VideoTextureView extends TextureView {
    public final String TAG;
    public Surface mCachedSurface;
    public String mObjectFit;
    public SurfaceTexture mSurfaceTexture;
    public TextureView.SurfaceTextureListener mSurfaceTextureListener;
    public boolean mTextureValid;
    public int mVideoHeight;
    public int mVideoWidth;
    public ViewOutlineProvider originOutlineProvider;
    public Boolean preClipToOutline;

    public boolean com_tt_miniapp_video_view_widget_VideoTextureView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_view_widget_VideoTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void initListener() {
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.tt.miniapp.video.view.widget.VideoTextureView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                TextureView.SurfaceTextureListener surfaceTextureListener = VideoTextureView.this.mSurfaceTextureListener;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                Surface surface;
                VideoTextureView videoTextureView = VideoTextureView.this;
                if (!videoTextureView.mTextureValid && (surface = videoTextureView.mCachedSurface) != null) {
                    surface.release();
                    VideoTextureView videoTextureView2 = VideoTextureView.this;
                    videoTextureView2.mCachedSurface = null;
                    videoTextureView2.mSurfaceTexture = null;
                }
                TextureView.SurfaceTextureListener surfaceTextureListener = VideoTextureView.this.mSurfaceTextureListener;
                if (surfaceTextureListener != null && surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture)) {
                    VideoTextureView.this.releaseSurface(false);
                    return true;
                }
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                TextureView.SurfaceTextureListener surfaceTextureListener = VideoTextureView.this.mSurfaceTextureListener;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                VideoTextureView videoTextureView = VideoTextureView.this;
                Surface surface = videoTextureView.mCachedSurface;
                if (surface != null && (!videoTextureView.mTextureValid || !surface.isValid())) {
                    VideoTextureView.this.mCachedSurface.release();
                    VideoTextureView videoTextureView2 = VideoTextureView.this;
                    videoTextureView2.mCachedSurface = null;
                    videoTextureView2.mSurfaceTexture = null;
                }
                VideoTextureView videoTextureView3 = VideoTextureView.this;
                if (videoTextureView3.mCachedSurface == null) {
                    videoTextureView3.mCachedSurface = new Surface(surfaceTexture);
                    VideoTextureView.this.mSurfaceTexture = surfaceTexture;
                } else {
                    try {
                        SurfaceTexture surfaceTexture2 = videoTextureView3.mSurfaceTexture;
                        if (surfaceTexture2 != null) {
                            videoTextureView3.setSurfaceTexture(surfaceTexture2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.vi.v.w.VideoTextureView$1", "onSurfaceTextureAvailable", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("video_TextureVideoView", e);
                    }
                }
                VideoTextureView videoTextureView4 = VideoTextureView.this;
                videoTextureView4.mTextureValid = true;
                TextureView.SurfaceTextureListener surfaceTextureListener = videoTextureView4.mSurfaceTextureListener;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(videoTextureView4.mSurfaceTexture, i, i2);
                }
            }
        });
    }

    public void restoreFromRoundRect() {
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.video.view.widget.VideoTextureView.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                VideoTextureView videoTextureView = VideoTextureView.this;
                ViewOutlineProvider viewOutlineProvider = videoTextureView.originOutlineProvider;
                if (viewOutlineProvider != null) {
                    videoTextureView.setOutlineProvider(viewOutlineProvider);
                }
                VideoTextureView videoTextureView2 = VideoTextureView.this;
                Boolean bool = videoTextureView2.preClipToOutline;
                if (bool != null) {
                    videoTextureView2.setClipToOutline(bool.booleanValue());
                }
            }
        });
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.mSurfaceTextureListener = surfaceTextureListener;
    }

    public VideoTextureView(Context context) {
        this(context, null);
    }

    public void setRoundRect(final float f) {
        if (f <= 0.0f) {
            return;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.video.view.widget.VideoTextureView.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                VideoTextureView videoTextureView = VideoTextureView.this;
                if (videoTextureView.originOutlineProvider == null) {
                    videoTextureView.originOutlineProvider = videoTextureView.getOutlineProvider();
                    VideoTextureView videoTextureView2 = VideoTextureView.this;
                    videoTextureView2.preClipToOutline = Boolean.valueOf(videoTextureView2.getClipToOutline());
                }
                VideoTextureView.this.setOutlineProvider(new ViewOutlineProvider() { // from class: com.tt.miniapp.video.view.widget.VideoTextureView.2.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        Rect rect = new Rect();
                        view.getGlobalVisibleRect(rect);
                        outline.setRoundRect(0, 0, rect.width(), rect.height(), f);
                    }
                });
                VideoTextureView.this.setClipToOutline(true);
            }
        });
    }

    public void releaseSurface(boolean z) {
        if (z) {
            SurfaceTexture surfaceTexture = this.mSurfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                this.mSurfaceTexture = null;
            }
            Surface surface = this.mCachedSurface;
            if (surface != null) {
                surface.release();
                this.mCachedSurface = null;
            }
        }
        this.mTextureValid = false;
        this.mCachedSurface = null;
        this.mSurfaceTexture = null;
    }

    public void setObjectFit(String str) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setObjectFit, ");
            sb.append(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" originObjectFit: ");
            sb2.append(this.mObjectFit);
            BdpLogger.d("video_TextureVideoView", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
        }
        if (!TextUtils.equals(this.mObjectFit, str) && str != null) {
            this.mObjectFit = str;
            requestLayout();
        }
    }

    public VideoTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "video_TextureVideoView";
        this.mObjectFit = "contain";
        initListener();
    }

    public static boolean com_tt_miniapp_video_view_widget_VideoTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(VideoTextureView videoTextureView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(videoTextureView.com_tt_miniapp_video_view_widget_VideoTextureView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, videoTextureView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.v.w.VideoTextureView", "com_tt_miniapp_video_view_widget_VideoTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setVideoSize(int i, int i2) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("video_TextureVideoView", "setVideoSize actualViewWidth:", Integer.valueOf(i), "actualViewHeight:", Integer.valueOf(i2));
        }
        if (this.mVideoWidth == i && this.mVideoHeight == i2) {
            return;
        }
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        requestLayout();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMeasure, videoWidth = ");
            sb.append(this.mVideoWidth);
            sb.append(" videoHeight = ");
            sb.append(this.mVideoHeight);
            BdpLogger.d("video_TextureVideoView", StringBuilderCache.release(sb));
        }
        if (TextUtils.equals(this.mObjectFit, "fill")) {
            super.onMeasure(i, i2);
            return;
        }
        if (this.mVideoWidth != 0 && this.mVideoHeight != 0) {
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            String str = this.mObjectFit;
            str.getClass();
            if (!str.equals("cover")) {
                float f = size;
                float f2 = size2;
                float f3 = f / f2;
                int i3 = this.mVideoWidth;
                int i4 = this.mVideoHeight;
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
            int i5 = this.mVideoWidth;
            int i6 = this.mVideoHeight;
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
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
