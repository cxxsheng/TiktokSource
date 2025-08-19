package com.ss.android.excitingvideo.video;

import X.C0IRA;
import X.C0IRB;
import X.C21473918u6;
import X.C21475418uL;
import X.C21475918uQ;
import X.C21478918uu;
import X.C2351041Gtn;
import X.InterfaceC21434118ng;
import X.InterfaceC21475218uJ;
import Y.ARunnableS21S0110000_44;
import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoPlayModel;
import com.ss.android.excitingvideo.monitor.MonitorParams;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS131S0201000_44;
import kotlin.jvm.internal.ALambdaS187S0101000_44;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class VideoController extends C2351041Gtn implements InterfaceC21475218uJ, VideoInfoListener, C0IRB, InterfaceC21434118ng {
    public static final C21478918uu Companion = new Object() { // from class: X.18uu
    };
    public long firstTimeInvokePlay;
    public boolean isSurfaceValid;
    public Context mContext;
    public int mEnterFrom;
    public boolean mExecutingActions;
    public C0IRA mHandler;
    public boolean mHasInvokeOnRenderFirstFrame;
    public boolean mHasPlayed;
    public boolean mHasPreloaded;
    public int mLastProgess;
    public long mLastProgessUpdateTime;
    public final ArrayList<Runnable> mPendingActions;
    public int mPlayCount;
    public String mPlayStatus;
    public String mSubTag;
    public VideoAd mVideoAd;
    public TTVideoEngine mVideoEngine;
    public int mVideoHeight;
    public C21475918uQ mVideoPlaySourceManager;
    public VideoPlayerEvent mVideoPlayerEvent;
    public VideoStatusListener mVideoStatusListener;
    public IVideoView mVideoView;
    public int mVideoWidth;

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onBufferingUpdate(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // com.ss.ttvideoengine.VideoInfoListener
    public boolean onFetchedVideoInfo(VideoModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return false;
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onStreamChanged(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onVideoSizeChanged(TTVideoEngine engine, int i, int i2) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final boolean getMHasPreloaded() {
        return this.mHasPreloaded;
    }

    public final String getMPlayStatus() {
        return this.mPlayStatus;
    }

    public final VideoAd getMVideoAd() {
        return this.mVideoAd;
    }

    public final TTVideoEngine getMVideoEngine() {
        return this.mVideoEngine;
    }

    public final VideoPlayerEvent getMVideoPlayerEvent() {
        return this.mVideoPlayerEvent;
    }

    public final IVideoView getMVideoView() {
        return this.mVideoView;
    }

    @Override // X.InterfaceC21475218uJ
    public int getPlayCount() {
        return this.mPlayCount;
    }

    public boolean isVideoRelease() {
        if (this.mVideoEngine == null) {
            return true;
        }
        return false;
    }

    private final boolean isMainThread() {
        return Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
    }

    private final void setCalledPlay() {
        VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
        if (videoPlayerEvent != null) {
            videoPlayerEvent.setCalledPlay(true);
        }
    }

    private final void setVideoEngineCallback() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setVideoEngineSimpleCallback(this);
        }
        TTVideoEngine tTVideoEngine2 = this.mVideoEngine;
        if (tTVideoEngine2 != null) {
            tTVideoEngine2.setVideoInfoListener(this);
        }
    }

    @Override // X.InterfaceC21475218uJ
    public int getCurrentPosition() {
        int currentPlaybackTime;
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            currentPlaybackTime = tTVideoEngine.getCurrentPlaybackTime();
        } else {
            currentPlaybackTime = 0;
        }
        return currentPlaybackTime / 1000;
    }

    @Override // X.InterfaceC21475218uJ
    public int getDuration() {
        int duration;
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            duration = tTVideoEngine.getDuration();
        } else {
            duration = 0;
        }
        return duration / 1000;
    }

    public float getMaxVolume() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getMaxVolume();
        }
        return 0.0f;
    }

    public float getVolume() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getVolume();
        }
        return 0.0f;
    }

    @Override // X.InterfaceC21475218uJ
    public boolean isVideoComplete() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21475218uJ
    public boolean isVideoPause() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() != 2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21475218uJ
    public boolean isVideoPlaying() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() != 1) {
            return false;
        }
        return true;
    }

    public final void execPlayCallback() {
        runOnUIThread(new ALambdaS875S0100000_44(this, 68));
        VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
        if (videoPlayerEvent != null) {
            videoPlayerEvent.onLoadStart();
        }
    }

    @Override // X.InterfaceC21475218uJ
    public void pause() {
        if (this.mVideoEngine != null) {
            if (!this.mHasInvokeOnRenderFirstFrame || isVideoPlaying()) {
                TTVideoEngine tTVideoEngine = this.mVideoEngine;
                if (tTVideoEngine != null) {
                    tTVideoEngine.pause();
                }
                C0IRA c0ira = this.mHandler;
                if (c0ira != null) {
                    QmiHandler.removeMessages2(c0ira, 101);
                }
            }
        }
    }

    @Override // X.InterfaceC21475218uJ
    public void release() {
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView != null) {
            iVideoView.releaseSurface(false);
        }
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
            if (videoPlayerEvent != null) {
                videoPlayerEvent.onRelease(tTVideoEngine.getCurrentPlaybackTime());
            }
            tTVideoEngine.releaseAsync();
            this.mVideoEngine = null;
        }
        this.mVideoStatusListener = null;
    }

    @Override // X.InterfaceC21475218uJ
    public void resume() {
        TTVideoEngine tTVideoEngine;
        if (this.mVideoEngine != null && isVideoPause() && (tTVideoEngine = this.mVideoEngine) != null) {
            VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
            if (videoPlayerEvent != null) {
                videoPlayerEvent.onPlayContinue();
            }
            setCalledPlay();
            tTVideoEngine.play();
        }
    }

    private final void execPendingActions() {
        if (this.mExecutingActions || this.mPendingActions.isEmpty()) {
            return;
        }
        this.mExecutingActions = true;
        Iterator it = new ArrayList(this.mPendingActions).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.mPendingActions.clear();
        this.mExecutingActions = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getVideoHeight() {
        /*
            r1 = this;
            com.ss.ttvideoengine.TTVideoEngine r0 = r1.mVideoEngine
            if (r0 == 0) goto L1b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getVideoHeight()
            if (r0 <= 0) goto L1b
            com.ss.ttvideoengine.TTVideoEngine r0 = r1.mVideoEngine
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getVideoHeight()
            r1.mVideoHeight = r0
        L18:
            int r0 = r1.mVideoHeight
            return r0
        L1b:
            X.18uQ r0 = r1.mVideoPlaySourceManager
            if (r0 == 0) goto L18
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.excitingvideo.model.VideoPlayModel r0 = r0.LIZIZ
            int r0 = r0.getHeight()
            if (r0 <= 0) goto L18
            X.18uQ r0 = r1.mVideoPlaySourceManager
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.excitingvideo.model.VideoPlayModel r0 = r0.LIZIZ
            int r0 = r0.getHeight()
            r1.mVideoHeight = r0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.video.VideoController.getVideoHeight():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getVideoWidth() {
        /*
            r1 = this;
            com.ss.ttvideoengine.TTVideoEngine r0 = r1.mVideoEngine
            if (r0 == 0) goto L1b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getVideoWidth()
            if (r0 <= 0) goto L1b
            com.ss.ttvideoengine.TTVideoEngine r0 = r1.mVideoEngine
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getVideoWidth()
            r1.mVideoWidth = r0
        L18:
            int r0 = r1.mVideoWidth
            return r0
        L1b:
            X.18uQ r0 = r1.mVideoPlaySourceManager
            if (r0 == 0) goto L18
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.excitingvideo.model.VideoPlayModel r0 = r0.LIZIZ
            int r0 = r0.getWidth()
            if (r0 <= 0) goto L18
            X.18uQ r0 = r1.mVideoPlaySourceManager
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.excitingvideo.model.VideoPlayModel r0 = r0.LIZIZ
            int r0 = r0.getWidth()
            r1.mVideoWidth = r0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.video.VideoController.getVideoWidth():int");
    }

    public final void updateEnginePlayStatus() {
        TTVideoEngine tTVideoEngine;
        if (this.mVideoEngine != null) {
            if (Intrinsics.areEqual("play", this.mPlayStatus)) {
                if (((this.mHasPreloaded && !this.mHasPlayed) || this.mPlayCount > 0) && (tTVideoEngine = this.mVideoEngine) != null) {
                    tTVideoEngine.play();
                    setCalledPlay();
                    if (this.firstTimeInvokePlay == 0) {
                        this.firstTimeInvokePlay = System.currentTimeMillis();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual("pause", this.mPlayStatus)) {
                return;
            }
            pause();
        }
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMHasPreloaded(boolean z) {
        this.mHasPreloaded = z;
    }

    public final void setMPlayStatus(String str) {
        this.mPlayStatus = str;
    }

    public final void setMVideoAd(VideoAd videoAd) {
        this.mVideoAd = videoAd;
    }

    public final void setMVideoEngine(TTVideoEngine tTVideoEngine) {
        this.mVideoEngine = tTVideoEngine;
    }

    public final void setMVideoPlayerEvent(VideoPlayerEvent videoPlayerEvent) {
        this.mVideoPlayerEvent = videoPlayerEvent;
    }

    public final void setMVideoView(IVideoView iVideoView) {
        this.mVideoView = iVideoView;
    }

    @Override // X.InterfaceC21475218uJ
    public void setPlayStatus(String str) {
        this.mPlayStatus = str;
    }

    public final void setVideoPlayerEvent(VideoPlayerEvent videoPlayerEvent) {
        this.mVideoPlayerEvent = videoPlayerEvent;
    }

    @Override // X.InterfaceC21475218uJ
    public void setVideoStatusListener(VideoStatusListener videoStatusListener) {
        this.mVideoStatusListener = videoStatusListener;
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onVideoStatusException(int i) {
        VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
        if (videoPlayerEvent != null) {
            videoPlayerEvent.onVideoStatusException(i);
        }
    }

    @Override // X.InterfaceC21475218uJ
    public void setMute(boolean z) {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIsMute(z);
        }
    }

    public void setVolume(float f) {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setVolume(f, f);
        }
    }

    private final void execAction(Runnable runnable) {
        if (runnable != null) {
            if (this.isSurfaceValid) {
                runnable.run();
            } else {
                this.mPendingActions.add(runnable);
            }
        }
    }

    public static final void runOnUIThread$lambda$8(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onRenderStart(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        runOnUIThread(new ALambdaS569S0200000_44(this, engine, 7));
    }

    @Override // X.InterfaceC21475218uJ
    public void setSpeed(float f) {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            PlaybackParams playbackParams = new PlaybackParams();
            playbackParams.setSpeed(f);
            tTVideoEngine.setPlaybackParams(playbackParams);
        }
    }

    private final void createVideoEngine(boolean z) {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.releaseAsync();
        }
        this.mVideoEngine = C21473918u6.LIZ(this.mContext, this.mVideoAd, this.mSubTag, z, this.mEnterFrom);
    }

    private final void runOnUIThread(Function0<Unit> function0) {
        if (isMainThread()) {
            function0.invoke();
            return;
        }
        C0IRA c0ira = this.mHandler;
        if (c0ira == null) {
            return;
        }
        c0ira.post(new ARunnableS380S0100000_44(function0, 32));
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onBufferEnd(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoController onBufferEnd() called with: code = ");
        sb.append(i);
        RewardLogUtils.debug(StringBuilderCache.release(sb));
        VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
        if (videoPlayerEvent != null) {
            videoPlayerEvent.onBufferEnd(i);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onCompletion(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.mPlayCount++;
        runOnUIThread(new ALambdaS875S0100000_44(this, 70));
        VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
        if (videoPlayerEvent != null) {
            videoPlayerEvent.onPlayOver();
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onPrepare(TTVideoEngine engine) {
        MonitorParams monitorParams;
        Intrinsics.checkNotNullParameter(engine, "engine");
        Resolution currentResolution = engine.getCurrentResolution();
        VideoAd videoAd = this.mVideoAd;
        String string = null;
        if (videoAd != null && (monitorParams = videoAd.getMonitorParams()) != null) {
            if (currentResolution != null) {
                string = currentResolution.toString();
            }
            monitorParams.setResolution(string);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoController onPrepare: currentResolution ");
        sb.append(currentResolution);
        RewardLogUtils.debug(StringBuilderCache.release(sb));
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onPrepared(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoController onPrepared: ");
        sb.append(this.mPlayStatus);
        RewardLogUtils.debug(StringBuilderCache.release(sb));
        updateEnginePlayStatus();
        VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
        if (videoPlayerEvent != null) {
            videoPlayerEvent.onLoadFinish();
        }
    }

    public final void onRenderStartMainThread(TTVideoEngine tTVideoEngine) {
        this.mHasPlayed = true;
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView != null) {
            iVideoView.dismissLoading();
        }
        VideoStatusListener videoStatusListener = this.mVideoStatusListener;
        if (videoStatusListener != null) {
            videoStatusListener.onPlay();
        }
        VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
        if (videoPlayerEvent != null) {
            videoPlayerEvent.onPlay();
        }
        if (!this.mHasInvokeOnRenderFirstFrame) {
            this.mHasInvokeOnRenderFirstFrame = true;
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.firstTimeInvokePlay);
            runOnUIThread(new ALambdaS187S0101000_44(this, iCurrentTimeMillis, 0));
            VideoPlayerEvent videoPlayerEvent2 = this.mVideoPlayerEvent;
            if (videoPlayerEvent2 != null) {
                videoPlayerEvent2.onRenderFirstFrame(iCurrentTimeMillis);
            }
        }
    }

    private final void playVideo(boolean z) {
        try {
            if (!z) {
                setCalledPlay();
                TTVideoEngine tTVideoEngine = this.mVideoEngine;
                if (tTVideoEngine != null) {
                    tTVideoEngine.play();
                }
                if (this.firstTimeInvokePlay == 0) {
                    this.firstTimeInvokePlay = System.currentTimeMillis();
                }
            } else {
                TTVideoEngine tTVideoEngine2 = this.mVideoEngine;
                if (tTVideoEngine2 != null) {
                    tTVideoEngine2.prepare();
                }
            }
            execPlayCallback();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.vi.VideoController", "plvi", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.error("playVideo exception: " + e);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onError(Error error) {
        C21475918uQ c21475918uQ;
        Intrinsics.checkNotNullParameter(error, "error");
        VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
        if (videoPlayerEvent != null) {
            videoPlayerEvent.monitorLoadError(error.code, error.description);
        }
        boolean z = true;
        if (!this.mHasInvokeOnRenderFirstFrame && (c21475918uQ = this.mVideoPlaySourceManager) != null && c21475918uQ.LIZ()) {
            c21475918uQ.LIZ.play();
            return;
        }
        runOnUIThread(new ALambdaS569S0200000_44(this, error, 6));
        VideoPlayerEvent videoPlayerEvent2 = this.mVideoPlayerEvent;
        if (videoPlayerEvent2 != null) {
            if (getCurrentPosition() <= 0) {
                z = false;
            }
            videoPlayerEvent2.onLoadError(z, error.code, error.description);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    @Override // X.C0IRB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleMsg(android.os.Message r8) {
        /*
            r7 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r1 = r8.what
            r5 = 101(0x65, float:1.42E-43)
            if (r1 == r5) goto L29
            r0 = 102(0x66, float:1.43E-43)
            if (r1 != r0) goto L28
            kotlin.jvm.internal.ALambdaS875S0100000_44 r1 = new kotlin.jvm.internal.ALambdaS875S0100000_44
            r0 = 69
            r1.<init>(r7, r0)
            r7.runOnUIThread(r1)
            com.ss.ttvideoengine.TTVideoEngine r0 = r7.mVideoEngine
            if (r0 == 0) goto L28
            com.ss.android.excitingvideo.video.VideoPlayerEvent r1 = r7.mVideoPlayerEvent
            if (r1 == 0) goto L28
            int r0 = r0.getCurrentPlaybackTime()
            r1.onPlayPause(r0)
        L28:
            return
        L29:
            com.ss.ttvideoengine.TTVideoEngine r0 = r7.mVideoEngine
            if (r0 == 0) goto L76
            java.lang.Object r1 = r8.obj
            if (r1 == 0) goto La7
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto La7
            r2 = 1
        L3f:
            com.ss.ttvideoengine.TTVideoEngine r0 = r7.mVideoEngine
            if (r0 == 0) goto La5
            int r6 = r0.getCurrentPlaybackTime()
        L47:
            com.ss.ttvideoengine.TTVideoEngine r0 = r7.mVideoEngine
            if (r0 == 0) goto L60
            int r1 = r0.getDuration()
            if (r1 <= 0) goto L60
            if (r2 == 0) goto L57
            r0 = 500(0x1f4, float:7.0E-43)
            if (r6 >= r0) goto L60
        L57:
            boolean r0 = r7.isVideoPlaying()
            if (r0 == 0) goto L60
            r7.onProgressAndTimeUpdate(r6, r1)
        L60:
            boolean r0 = r7.isVideoPlaying()
            if (r0 == 0) goto L76
            long r3 = r7.mLastProgessUpdateTime
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L8f
            long r0 = java.lang.System.currentTimeMillis()
            r7.mLastProgessUpdateTime = r0
            r7.mLastProgess = r6
        L76:
            boolean r0 = r7.isVideoPlaying()
            if (r0 == 0) goto L28
            X.0IRA r3 = r7.mHandler
            if (r3 == 0) goto L28
            android.os.Message r2 = r3.obtainMessage(r5)
            java.lang.String r0 = "obtainMessage(MSG_UPDATE_PROGRESS)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r0 = 500(0x1f4, double:2.47E-321)
            r3.sendMessageDelayed(r2, r0)
            return
        L8f:
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r7.mLastProgessUpdateTime
            long r3 = r3 - r0
            r1 = 5000(0x1388, double:2.4703E-320)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L76
            r7.mLastProgess = r6
            long r0 = java.lang.System.currentTimeMillis()
            r7.mLastProgessUpdateTime = r0
            goto L76
        La5:
            r6 = 0
            goto L47
        La7:
            r2 = 0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.video.VideoController.handleMsg(android.os.Message):void");
    }

    @Override // X.InterfaceC21475218uJ
    public void preload(VideoPlayModel videoPlayModel, boolean z) {
        play(videoPlayModel, z, true);
    }

    public static final void initVideoEngineAndPlay$lambda$2(VideoController this$0, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.playVideo(z);
    }

    private final void onProgressAndTimeUpdate(final int i, final int i2) {
        runOnUIThread(new Function0<Unit>() { // from class: com.ss.android.excitingvideo.video.VideoController.onProgressAndTimeUpdate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                VideoStatusListener videoStatusListener = VideoController.this.mVideoStatusListener;
                if (videoStatusListener != null) {
                    videoStatusListener.onPlayProgress(i, i2);
                }
                return Unit.INSTANCE;
            }
        });
        VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
        if (videoPlayerEvent != null) {
            videoPlayerEvent.onPlayEffective(i);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onLoadStateChanged(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        runOnUIThread(new ALambdaS131S0201000_44(this, engine, i, 1));
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onABRPredictBitrate(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoController onABRPredictBitrate() called with: mediaType = ");
        sb.append(i);
        sb.append(", bitrate = ");
        sb.append(i2);
        RewardLogUtils.debug(StringBuilderCache.release(sb));
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onFrameDraw(int i, Map<Object, Object> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoController onFrameDraw() called with: frameCount = ");
        sb.append(i);
        sb.append(", map = ");
        sb.append(map);
        RewardLogUtils.debug(StringBuilderCache.release(sb));
    }

    public final void onLoadStateChangedMainThread(TTVideoEngine tTVideoEngine, int i) {
        IVideoView iVideoView;
        if (i != 1) {
            if (i == 2 && (iVideoView = this.mVideoView) != null) {
                iVideoView.showLoading();
                return;
            }
            return;
        }
        IVideoView iVideoView2 = this.mVideoView;
        if (iVideoView2 == null) {
            return;
        }
        iVideoView2.dismissLoading();
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onSARChanged(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoController onSARChanged() called with: num = ");
        sb.append(i);
        sb.append(", den = ");
        sb.append(i2);
        RewardLogUtils.debug(StringBuilderCache.release(sb));
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onVideoStreamBitrateChanged(Resolution resolution, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoController onVideoStreamBitrateChanged() called with: resolution = ");
        sb.append(resolution);
        sb.append(", bitrate = ");
        sb.append(i);
        RewardLogUtils.debug(StringBuilderCache.release(sb));
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onVideoURLRouteFailed(Error error, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoController onVideoURLRouteFailed() called with: error = ");
        sb.append(error);
        sb.append(", url = ");
        sb.append(str);
        RewardLogUtils.debug(StringBuilderCache.release(sb));
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onPlaybackStateChanged(TTVideoEngine engine, int i) {
        C0IRA c0ira;
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (c0ira = this.mHandler) != null) {
                    c0ira.sendEmptyMessage(102);
                    return;
                }
                return;
            }
            C0IRA c0ira2 = this.mHandler;
            if (c0ira2 == null) {
                return;
            }
            c0ira2.sendEmptyMessage(101);
            return;
        }
        this.mPendingActions.clear();
    }

    public void play(VideoPlayModel videoPlayModel, boolean z) {
        if ((this.mPlayCount != 0 || this.mHasPreloaded) && !TextUtils.isEmpty(this.mPlayStatus)) {
            if (this.mPlayCount > 0) {
                updateEnginePlayStatus();
                return;
            }
            return;
        }
        play(videoPlayModel, z, false);
    }

    private final void play(VideoPlayModel videoPlayModel, boolean z, boolean z2) {
        if (videoPlayModel != null && videoPlayModel.isValid()) {
            this.mHasPreloaded = z2;
            IVideoView iVideoView = this.mVideoView;
            if (iVideoView != null) {
                iVideoView.showLoading();
            }
            initVideoEngineAndPlay(videoPlayModel, z, z2);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onBufferStart(int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoController onBufferStart() called with: reason = ");
        sb.append(i);
        sb.append(", afterFirstFrame = ");
        sb.append(i2);
        sb.append(", action = ");
        sb.append(i3);
        RewardLogUtils.debug(StringBuilderCache.release(sb));
        VideoPlayerEvent videoPlayerEvent = this.mVideoPlayerEvent;
        if (videoPlayerEvent != null) {
            videoPlayerEvent.onBufferStart(i, i2, i3);
        }
    }

    @Override // X.InterfaceC21434118ng
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
        Surface surface2;
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.isSurfaceValid = true;
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView == null || (surface2 = iVideoView.getSurface()) == null) {
            surface2 = new Surface(surface);
        }
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setSurface(surface2);
            execPendingActions();
        }
    }

    private final void initVideoEngineAndPlay(VideoPlayModel videoPlayModel, boolean z, boolean z2) {
        Surface surface;
        createVideoEngine(z);
        setVideoEngineCallback();
        VideoPreloadManager.setPreloadOptions(this.mVideoEngine, this.mVideoAd, this.mEnterFrom);
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        Intrinsics.checkNotNull(tTVideoEngine);
        this.mVideoPlaySourceManager = C21473918u6.LIZLLL(tTVideoEngine, videoPlayModel);
        C21475418uL.LIZIZ(this.mVideoEngine, this.mVideoAd);
        this.mHasInvokeOnRenderFirstFrame = false;
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView != null && (surface = iVideoView.getSurface()) != null && surface.isValid()) {
            TTVideoEngine tTVideoEngine2 = this.mVideoEngine;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.setSurface(surface);
            }
            playVideo(z2);
            return;
        }
        execAction(new ARunnableS21S0110000_44(this, z2, 1));
    }

    public VideoController(IVideoView iVideoView, VideoAd videoAd, String subTag, int i) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C0IRA c0ira = new C0IRA(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(c0ira, "VideoController_<init>_mHandler");
        this.mHandler = c0ira;
        this.mPendingActions = new ArrayList<>();
        if (iVideoView != null) {
            this.mVideoAd = videoAd;
            this.mSubTag = C21473918u6.LIZIZ(videoAd, subTag);
            this.mEnterFrom = i;
            this.mVideoView = iVideoView;
            iVideoView.setVideoViewCallback(this);
            IVideoView iVideoView2 = this.mVideoView;
            if (iVideoView2 != null) {
                applicationContext = iVideoView2.getApplicationContext();
            } else {
                applicationContext = null;
            }
            this.mContext = applicationContext;
            if (videoAd != null) {
                this.mVideoWidth = videoAd.getWidth();
                this.mVideoHeight = videoAd.getHeight();
                return;
            }
            return;
        }
        "IVideoView 不能为空".toString();
        throw new IllegalArgumentException("IVideoView 不能为空");
    }
}
