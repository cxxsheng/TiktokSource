package com.ss.android.excitingvideo.dynamicad.video;

import X.InterfaceC21475218uJ;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.ILynxVideoController;
import com.ss.android.ad.lynx.api.ILynxVideoStatusListener;
import com.ss.android.excitingvideo.dynamicad.video.LynxVideoController;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.model.VideoPlayModel;
import com.ss.android.excitingvideo.video.VideoStatusListener;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class LynxVideoController implements ILynxVideoController, IExcitingVideoController {
    public Context mContext;
    public VideoStatusListener mCustomVideoStatusListener;
    public boolean mHasInitPlay;
    public boolean mIsFullScreen;
    public boolean mIsMute;
    public boolean mIsPauseing;
    public boolean mIsPlaying;
    public ILynxVideoStatusListener mLynxVideoStatusListener;
    public int mPosition;
    public long mSeek;
    public VideoAd mVideoAd;
    public VideoCacheModel mVideoCacheModel;
    public InterfaceC21475218uJ mVideoController;
    public VideoPlayModel mVideoPlayModel;

    @Override // com.ss.android.excitingvideo.dynamicad.video.IExcitingVideoController
    public int getCurrentPosition() {
        return this.mVideoController.getCurrentPosition();
    }

    @Override // com.ss.android.excitingvideo.dynamicad.video.IExcitingVideoController
    public int getPlayCount() {
        return this.mVideoController.getPlayCount();
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public int getVideoDuration() {
        return this.mVideoController.getDuration();
    }

    @Override // com.ss.android.excitingvideo.dynamicad.video.IExcitingVideoController
    public boolean isVideoComplete() {
        return this.mVideoController.isVideoComplete();
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public boolean isVideoPause() {
        return this.mVideoController.isVideoPause();
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public boolean isVideoPlaying() {
        return this.mVideoController.isVideoPlaying();
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public void pause() {
        this.mVideoController.pause();
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public int getVideoHeight() {
        VideoPlayModel videoPlayModel = this.mVideoPlayModel;
        if (videoPlayModel != null) {
            return videoPlayModel.getHeight();
        }
        return 0;
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public int getVideoWidth() {
        VideoPlayModel videoPlayModel = this.mVideoPlayModel;
        if (videoPlayModel != null) {
            return videoPlayModel.getWidth();
        }
        return 0;
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public void mute() {
        this.mIsMute = true;
        this.mVideoController.setMute(true);
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public void release() {
        this.mIsPauseing = false;
        this.mIsPlaying = false;
        this.mVideoController.release();
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public void resume() {
        this.mIsPlaying = true;
        this.mIsPauseing = false;
        this.mVideoController.resume();
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public void vocal() {
        this.mIsMute = false;
        this.mVideoController.setMute(false);
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public void preload() {
        VideoPlayModel videoPlayModel = this.mVideoPlayModel;
        if (videoPlayModel != null && videoPlayModel.isValid()) {
            this.mVideoController.preload(this.mVideoPlayModel, this.mIsFullScreen);
        }
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public void play() {
        int i;
        VideoPlayModel videoPlayModel = this.mVideoPlayModel;
        if (videoPlayModel != null && videoPlayModel.isValid()) {
            VideoCacheModel videoCacheModel = this.mVideoCacheModel;
            if (videoCacheModel != null && (i = this.mPosition) != 0) {
                videoCacheModel.setCurrentVideoPosition(i);
            }
            if (!this.mIsPauseing) {
                if (!this.mHasInitPlay && !this.mIsPlaying) {
                    this.mIsPlaying = true;
                    this.mVideoController.play(this.mVideoPlayModel, this.mIsFullScreen);
                    return;
                }
                return;
            }
            this.mIsPauseing = false;
            resume();
            this.mLynxVideoStatusListener.onPlay();
        }
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public void seek(long j) {
        this.mSeek = j;
    }

    public void setCustomVideoStatusListener(VideoStatusListener videoStatusListener) {
        this.mCustomVideoStatusListener = videoStatusListener;
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public void setSpeed(float f) {
        this.mVideoController.setSpeed(f);
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public void setAutoPlay(boolean z) {
        if (z && !this.mHasInitPlay) {
            this.mVideoController.play(this.mVideoPlayModel, this.mIsFullScreen);
            this.mHasInitPlay = true;
        }
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoController
    public void setPlayStatus(String str) {
        InterfaceC21475218uJ interfaceC21475218uJ = this.mVideoController;
        if (interfaceC21475218uJ != null) {
            interfaceC21475218uJ.setPlayStatus(str);
        }
        if ("play".equals(str)) {
            play();
        } else {
            if (!"pause".equals(str)) {
                return;
            }
            pause();
        }
    }

    public void init(VideoPlayModel videoPlayModel, ILynxVideoStatusListener iLynxVideoStatusListener) {
        init(videoPlayModel, videoPlayModel.isVertical(), iLynxVideoStatusListener);
    }

    public LynxVideoController(Context context, InterfaceC21475218uJ interfaceC21475218uJ, VideoCacheModel videoCacheModel) {
        this.mContext = context;
        this.mVideoController = interfaceC21475218uJ;
        this.mVideoAd = videoCacheModel.getVideoAd();
        this.mVideoCacheModel = videoCacheModel;
    }

    public void init(VideoPlayModel videoPlayModel, boolean z, ILynxVideoStatusListener iLynxVideoStatusListener) {
        this.mVideoPlayModel = videoPlayModel;
        this.mIsFullScreen = z;
        this.mLynxVideoStatusListener = iLynxVideoStatusListener;
        if (iLynxVideoStatusListener != null) {
            this.mVideoController.setVideoStatusListener(new VideoStatusListener() { // from class: X.18uG
                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onStartPlay() {
                    VideoStatusListener videoStatusListener = this.LIZ.mCustomVideoStatusListener;
                    if (videoStatusListener != null) {
                        videoStatusListener.onStartPlay();
                    }
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onComplete() {
                    LynxVideoController lynxVideoController = this.LIZ;
                    lynxVideoController.mIsPauseing = false;
                    lynxVideoController.mIsPlaying = false;
                    lynxVideoController.mLynxVideoStatusListener.onComplete();
                    VideoStatusListener videoStatusListener = this.LIZ.mCustomVideoStatusListener;
                    if (videoStatusListener != null) {
                        videoStatusListener.onComplete();
                    }
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onPause() {
                    LynxVideoController lynxVideoController = this.LIZ;
                    lynxVideoController.mIsPauseing = true;
                    lynxVideoController.mIsPlaying = false;
                    lynxVideoController.mLynxVideoStatusListener.onPause();
                    VideoStatusListener videoStatusListener = this.LIZ.mCustomVideoStatusListener;
                    if (videoStatusListener != null) {
                        videoStatusListener.onPause();
                    }
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onPlay() {
                    this.LIZ.mLynxVideoStatusListener.onPlay();
                    LynxVideoController lynxVideoController = this.LIZ;
                    lynxVideoController.mVideoController.setMute(lynxVideoController.mIsMute);
                    LynxVideoController lynxVideoController2 = this.LIZ;
                    lynxVideoController2.seek(lynxVideoController2.mSeek);
                    VideoStatusListener videoStatusListener = this.LIZ.mCustomVideoStatusListener;
                    if (videoStatusListener != null) {
                        videoStatusListener.onPlay();
                    }
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onRenderFirstFrame(int i) {
                    this.LIZ.mLynxVideoStatusListener.onRenderFirstFrame(i);
                    VideoStatusListener videoStatusListener = this.LIZ.mCustomVideoStatusListener;
                    if (videoStatusListener != null) {
                        videoStatusListener.onRenderFirstFrame(i);
                    }
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onPlayProgress(int i, int i2) {
                    this.LIZ.mLynxVideoStatusListener.onProgress(i, i2);
                    int iCeil = (int) Math.ceil(i / 1000.0f);
                    VideoStatusListener videoStatusListener = this.LIZ.mCustomVideoStatusListener;
                    if (videoStatusListener != null) {
                        videoStatusListener.onPlayProgress(iCeil, i2);
                    }
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onError(int i, String str) throws JSONException {
                    LynxVideoController lynxVideoController = this.LIZ;
                    lynxVideoController.mIsPauseing = false;
                    lynxVideoController.mIsPlaying = false;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("error_code", Integer.valueOf(i));
                        jSONObject.putOpt("error_msg", str);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.vi.LynxVideoController$1", "oer", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    this.LIZ.mLynxVideoStatusListener.onError(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    VideoStatusListener videoStatusListener = this.LIZ.mCustomVideoStatusListener;
                    if (videoStatusListener != null) {
                        videoStatusListener.onError(i, str);
                    }
                }
            });
        }
    }
}
