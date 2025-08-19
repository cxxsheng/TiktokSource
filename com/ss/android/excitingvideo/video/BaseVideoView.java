package com.ss.android.excitingvideo.video;

import X.C0XNL;
import X.C0ZRK;
import X.InterfaceC21433918ne;
import X.InterfaceC21434118ng;
import X.ViewOnClickListenerC21433818nd;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.model.ImageInfo;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.UIUtils;
import defpackage.v2;

/* loaded from: classes40.dex */
public class BaseVideoView extends FrameLayout implements TextureView.SurfaceTextureListener, IVideoView {
    public InterfaceC21433918ne mRewardStateCallBack;
    public ViewOnClickListenerC21433818nd mRewardStateView;
    public C0ZRK mVideoTextureView;
    public InterfaceC21434118ng mVideoViewCallback;

    public boolean com_ss_android_excitingvideo_video_BaseVideoView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_excitingvideo_video_BaseVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.excitingvideo.video.IVideoView
    public void dismissLoading() {
        ViewOnClickListenerC21433818nd viewOnClickListenerC21433818nd = this.mRewardStateView;
        if (viewOnClickListenerC21433818nd != null) {
            viewOnClickListenerC21433818nd.setVisibility(8);
        }
    }

    @Override // com.ss.android.excitingvideo.video.IVideoView
    public Context getApplicationContext() {
        return getContext().getApplicationContext();
    }

    @Override // com.ss.android.excitingvideo.video.IVideoView
    public Surface getSurface() {
        C0ZRK c0zrk = this.mVideoTextureView;
        if (c0zrk != null) {
            return c0zrk.getSurface();
        }
        return null;
    }

    @Override // com.ss.android.excitingvideo.video.IVideoView
    public void showLoading() {
        ViewOnClickListenerC21433818nd viewOnClickListenerC21433818nd = this.mRewardStateView;
        if (viewOnClickListenerC21433818nd != null) {
            viewOnClickListenerC21433818nd.setVisibility(0);
        }
    }

    public void addRewardStateView() {
        this.mRewardStateView = new ViewOnClickListenerC21433818nd(getContext(), new InterfaceC21433918ne() { // from class: X.18nf
            @Override // X.InterfaceC21433918ne
            public final int LIZ() {
                InterfaceC21433918ne interfaceC21433918ne = this.LIZ.mRewardStateCallBack;
                if (interfaceC21433918ne != null) {
                    return interfaceC21433918ne.LIZ();
                }
                return 1;
            }

            @Override // X.InterfaceC21433918ne
            public final void close() {
                InterfaceC21433918ne interfaceC21433918ne = this.LIZ.mRewardStateCallBack;
                if (interfaceC21433918ne != null) {
                    interfaceC21433918ne.close();
                }
            }

            @Override // X.InterfaceC21433918ne
            public final void retry() {
                InterfaceC21433918ne interfaceC21433918ne = this.LIZ.mRewardStateCallBack;
                if (interfaceC21433918ne != null) {
                    interfaceC21433918ne.retry();
                }
            }

            @Override // X.InterfaceC21433918ne
            public void onStateChangeEvent(int i) {
                InterfaceC21433918ne interfaceC21433918ne = this.LIZ.mRewardStateCallBack;
                if (interfaceC21433918ne != null) {
                    interfaceC21433918ne.onStateChangeEvent(i);
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.mRewardStateView, layoutParams);
    }

    public void setRewardStateCallBack(InterfaceC21433918ne interfaceC21433918ne) {
        this.mRewardStateCallBack = interfaceC21433918ne;
    }

    @Override // com.ss.android.excitingvideo.video.IVideoView
    public void setVideoViewCallback(InterfaceC21434118ng interfaceC21434118ng) {
        this.mVideoViewCallback = interfaceC21434118ng;
    }

    public BaseVideoView(Context context) {
        super(context);
        initView(context);
    }

    @Override // com.ss.android.excitingvideo.video.IVideoView
    public void releaseSurface(boolean z) {
        C0ZRK c0zrk = this.mVideoTextureView;
        if (c0zrk != null) {
            c0zrk.LIZ(z);
        }
    }

    public void setPlaceHolderImage(ImageInfo imageInfo) {
        ViewOnClickListenerC21433818nd viewOnClickListenerC21433818nd = this.mRewardStateView;
        if (viewOnClickListenerC21433818nd != null) {
            viewOnClickListenerC21433818nd.setPlaceHolderImage(imageInfo);
        }
    }

    @Override // com.ss.android.excitingvideo.video.IVideoView
    public void setSurface(Surface surface) {
        C0ZRK c0zrk = this.mVideoTextureView;
        if (c0zrk != null) {
            c0zrk.setCachedSurface(surface);
        }
    }

    public void initStateView(int i) {
        if (this.mRewardStateView != null) {
            showLoading();
            this.mRewardStateView.LIZJ(i);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.mVideoTextureView.setKeepScreenOn(false);
        return !this.mVideoTextureView.c;
    }

    private void initView(Context context) {
        C0ZRK c0zrk = new C0ZRK(context);
        this.mVideoTextureView = c0zrk;
        c0zrk.setSurfaceTextureListener(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.mVideoTextureView, layoutParams);
    }

    public BaseVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    public void setLoadingDesc(String str, boolean z) {
        ProgressBar progressBar;
        ViewOnClickListenerC21433818nd viewOnClickListenerC21433818nd = this.mRewardStateView;
        if (viewOnClickListenerC21433818nd != null && (progressBar = viewOnClickListenerC21433818nd.a) != null && viewOnClickListenerC21433818nd.b != null) {
            if (!z) {
                progressBar.setVisibility(8);
            }
            if (!TextUtils.isEmpty(str)) {
                viewOnClickListenerC21433818nd.b.setText(str);
            }
        }
    }

    public static boolean com_ss_android_excitingvideo_video_BaseVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BaseVideoView baseVideoView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(baseVideoView.com_ss_android_excitingvideo_video_BaseVideoView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, baseVideoView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.vi.BaseVideoView", "com_ss_android_excitingvideo_video_BaseVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.excitingvideo.video.IVideoView
    public void setSize(int i, int i2) {
        boolean z;
        int i3;
        if (i > 0 && i2 > 0) {
            int i4 = 0;
            if ((i * 1.0f) / i2 > 1.0f) {
                z = true;
            } else {
                z = false;
            }
            ViewGroup.LayoutParams layoutParams = this.mVideoTextureView.getLayoutParams();
            if (layoutParams != null) {
                int realScreenSizeWidth = UIUtils.getRealScreenSizeWidth(getContext());
                int realScreenSizeHeight = UIUtils.getRealScreenSizeHeight(getContext());
                if (z) {
                    i3 = (int) (((realScreenSizeWidth * 1.0d) / i) * i2);
                    layoutParams.height = i3;
                } else {
                    i4 = (int) (((realScreenSizeHeight * 1.0d) / i2) * i);
                    layoutParams.width = i4;
                    i3 = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setSize() called with: width = [");
                sb.append(i);
                sb.append("], height = [");
                sb.append(i2);
                sb.append("], newWidth = [");
                sb.append(i4);
                sb.append("], newHeight = [");
                sb.append(i3);
                sb.append("], isVideoPlayHorizontal = ");
                sb.append(z);
                RewardLogUtils.debug(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mVideoTextureView, layoutParams);
            }
        }
    }

    public BaseVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.mVideoTextureView.setKeepScreenOn(true);
        InterfaceC21434118ng interfaceC21434118ng = this.mVideoViewCallback;
        if (interfaceC21434118ng != null) {
            interfaceC21434118ng.onSurfaceTextureAvailable(surfaceTexture, i, i2);
        }
    }
}
