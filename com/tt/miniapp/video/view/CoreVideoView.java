package com.tt.miniapp.video.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.video.callback.IVideoFullScreen;
import com.tt.miniapp.video.utils.VideoLogger;
import com.tt.miniapp.video.view.widget.VideoTextureView;
import defpackage.v2;

/* loaded from: classes43.dex */
public class CoreVideoView extends RelativeLayout implements TextureView.SurfaceTextureListener {
    public IVideoFullScreen mFullScreenListener;
    public boolean mIsFullScreen;
    public View mRootView;
    public VideoTextureView mVideoTextureView;
    public IVideoViewCallback mVideoViewCallback;
    public Drawable originParentBg;

    public boolean com_tt_miniapp_video_view_CoreVideoView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_view_CoreVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public VideoTextureView getRenderView() {
        return this.mVideoTextureView;
    }

    public boolean isFullScreen() {
        return this.mIsFullScreen;
    }

    public void exitFullScreen() {
        setFullScreen(false, 1);
    }

    public Bitmap getSnapshot() {
        VideoTextureView videoTextureView = this.mVideoTextureView;
        if (videoTextureView != null) {
            return videoTextureView.getBitmap();
        }
        return null;
    }

    public void restoreFromRoundRect() {
        View view;
        VideoTextureView videoTextureView = this.mVideoTextureView;
        if (videoTextureView != null) {
            videoTextureView.restoreFromRoundRect();
            if (this.originParentBg != null && (view = (View) getParent()) != null) {
                view.setBackground(this.originParentBg);
            }
        }
    }

    public void setFullScreenCallback(IVideoFullScreen iVideoFullScreen) {
        this.mFullScreenListener = iVideoFullScreen;
    }

    public void setVideoViewCallback(IVideoViewCallback iVideoViewCallback) {
        this.mVideoViewCallback = iVideoViewCallback;
    }

    public void setObjectFit(String str) {
        VideoTextureView videoTextureView = this.mVideoTextureView;
        if (videoTextureView != null) {
            videoTextureView.setObjectFit(str);
        }
    }

    public CoreVideoView(Context context) {
        this(context, null, 0);
    }

    public void enterFullScreen(int i) {
        if (i == 0) {
            setFullScreen(true, 1);
        } else {
            setFullScreen(true, 0);
        }
    }

    private void initViews(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2526, this);
        this.mRootView = viewInflate;
        VideoTextureView videoTextureView = (VideoTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqc);
        this.mVideoTextureView = videoTextureView;
        videoTextureView.setSurfaceTextureListener(this);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        VideoLogger.d("CoreVideoView", "onSurfaceTextureDestroyed");
        keepScreenOn(false);
        IVideoViewCallback iVideoViewCallback = this.mVideoViewCallback;
        if (iVideoViewCallback != null) {
            iVideoViewCallback.textureViewDestroyed(surfaceTexture);
        }
        return false;
    }

    public void setBlackForegroundOverlayVisibility(boolean z) {
        ColorDrawable colorDrawable;
        View view = this.mRootView;
        if (z) {
            colorDrawable = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
        } else {
            colorDrawable = null;
        }
        view.setForeground(colorDrawable);
    }

    public void setRoundRect(float f) {
        VideoTextureView videoTextureView = this.mVideoTextureView;
        if (videoTextureView != null) {
            videoTextureView.setRoundRect(f);
            View view = (View) getParent();
            if (view != null) {
                if (this.originParentBg == null) {
                    this.originParentBg = view.getBackground();
                }
                view.setBackground(null);
            }
        }
    }

    public void setSurfaceViewVisible(int i) {
        if (DebugUtil.DEBUGLOG) {
            VideoLogger.d("CoreVideoView", "setSurfaceViewVisible:", Integer.valueOf(i));
        }
        VideoTextureView videoTextureView = this.mVideoTextureView;
        if (videoTextureView != null) {
            videoTextureView.setVisibility(i);
        }
    }

    public void keepScreenOn(boolean z) {
        if (this.mVideoTextureView != null) {
            if (DebugUtil.DEBUGLOG) {
                VideoLogger.d("CoreVideoView", "setKeepScreenOn ", Boolean.valueOf(z));
            }
            this.mVideoTextureView.setKeepScreenOn(z);
        }
    }

    public void setVideoSize(int i, int i2) {
        this.mVideoTextureView.setVideoSize(i, i2);
    }

    private void setFullScreen(boolean z, int i) {
        if (this.mIsFullScreen != z) {
            this.mIsFullScreen = z;
            IVideoFullScreen iVideoFullScreen = this.mFullScreenListener;
            if (iVideoFullScreen != null) {
                iVideoFullScreen.onFullScreen(z, i);
            }
        }
    }

    public CoreVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_tt_miniapp_video_view_CoreVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CoreVideoView coreVideoView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(coreVideoView.com_tt_miniapp_video_view_CoreVideoView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, coreVideoView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.v.cor3", "com_tt_miniapp_video_view_CoreVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CoreVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initViews(context);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        VideoLogger.d("CoreVideoView", "onSurfaceTextureAvailable, width:", Integer.valueOf(i), "height:", Integer.valueOf(i2));
        keepScreenOn(true);
        IVideoViewCallback iVideoViewCallback = this.mVideoViewCallback;
        if (iVideoViewCallback != null) {
            iVideoViewCallback.textureViewCreated(surfaceTexture);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        VideoLogger.d("CoreVideoView", "onSurfaceTextureSizeChanged, width:", Integer.valueOf(i), "height:", Integer.valueOf(i2));
        IVideoViewCallback iVideoViewCallback = this.mVideoViewCallback;
        if (iVideoViewCallback != null) {
            iVideoViewCallback.textureViewSizeChanged(surfaceTexture, i, i2);
        }
    }
}
