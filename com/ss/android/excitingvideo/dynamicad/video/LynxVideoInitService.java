package com.ss.android.excitingvideo.dynamicad.video;

import android.content.Context;
import android.view.Surface;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.lynx.api.ILynxVideoController;
import com.ss.android.ad.lynx.api.ILynxVideoInitService;
import com.ss.android.ad.lynx.api.ILynxVideoStatusListener;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.model.VideoPlayModel;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.video.BaseVideoView;
import com.ss.android.excitingvideo.video.IVideoView;
import com.ss.android.excitingvideo.video.VideoController;
import com.ss.android.excitingvideo.video.VideoPlayerEvent;
import com.ss.ttvideoengine.TTVideoEngine;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class LynxVideoInitService implements ILynxVideoInitService {
    public Context mContext;
    public VideoController mExcitingVideoController;
    public LynxVideoController mLynxVideoController;
    public VideoAd mVideoAd;
    public BaseVideoView mVideoView;
    public ViewGroup mVideoViewContainer;

    @Override // com.ss.android.ad.lynx.api.ILynxVideoInitService
    public LynxVideoController getVideoController() {
        return this.mLynxVideoController;
    }

    public BaseVideoView getVideoView() {
        return this.mVideoView;
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoInitService
    public void setContainerLayout(ViewGroup viewGroup) {
        this.mVideoViewContainer = viewGroup;
        viewGroup.addView(this.mVideoView, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoInitService
    public void setEventTag(String str) {
        VideoController videoController = this.mExcitingVideoController;
        if (videoController != null && videoController.getMVideoPlayerEvent() != null) {
            this.mExcitingVideoController.getMVideoPlayerEvent().setEventTag(str);
        }
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoInitService
    public ILynxVideoController initController(JSONObject jSONObject, ILynxVideoStatusListener iLynxVideoStatusListener) {
        this.mLynxVideoController.init(VideoPlayModel.from(jSONObject), iLynxVideoStatusListener);
        return this.mLynxVideoController;
    }

    public LynxVideoInitService(Context context, final VideoCacheModel videoCacheModel, final int i, VideoPlayerEvent videoPlayerEvent) {
        this.mContext = context;
        this.mVideoAd = videoCacheModel.getVideoAd();
        BaseVideoView baseVideoView = new BaseVideoView(context);
        this.mVideoView = baseVideoView;
        baseVideoView.addRewardStateView();
        final BaseVideoView baseVideoView2 = this.mVideoView;
        final VideoAd videoAd = this.mVideoAd;
        VideoController videoController = new VideoController(baseVideoView2, videoCacheModel, videoAd, i) { // from class: X.18tZ
            public final VideoCacheModel a;

            @Override // com.ss.android.excitingvideo.video.VideoController, X.InterfaceC21475218uJ
            public final void play(VideoPlayModel videoPlayModel, boolean z) {
                C21453918qs preRenderVideoEngineBean;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PreRenderVideoController play() called with: videoPlayModel = ");
                sb.append(videoPlayModel);
                sb.append(", mHasPreloaded = ");
                sb.append(getMHasPreloaded());
                RewardLogUtils.debug(StringBuilderCache.release(sb));
                if (getMHasPreloaded()) {
                    VideoCacheModel videoCacheModel2 = this.a;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZIZ(this);
                    }
                    setMPlayStatus("play");
                    updateEnginePlayStatus();
                    execPlayCallback();
                    return;
                }
                super.play(videoPlayModel, z);
            }

            {
                C21453918qs preRenderVideoEngineBean;
                TTVideoEngine tTVideoEngine;
                Surface surface;
                this.a = videoCacheModel;
                if (videoCacheModel != null && (preRenderVideoEngineBean = videoCacheModel.getPreRenderVideoEngineBean()) != null && (tTVideoEngine = preRenderVideoEngineBean.LIZ) != null) {
                    setMVideoEngine(tTVideoEngine);
                    IVideoView mVideoView = getMVideoView();
                    if (mVideoView != null) {
                        TTVideoEngine mVideoEngine = getMVideoEngine();
                        if (mVideoEngine != null) {
                            surface = mVideoEngine.getSurface();
                        } else {
                            surface = null;
                        }
                        mVideoView.setSurface(surface);
                    }
                    setMHasPreloaded(true);
                }
            }
        };
        this.mExcitingVideoController = videoController;
        videoController.setVideoPlayerEvent(videoPlayerEvent);
        this.mLynxVideoController = new LynxVideoController(context, this.mExcitingVideoController, videoCacheModel);
    }
}
