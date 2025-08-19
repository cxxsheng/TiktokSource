package com.tt.miniapp.audio.audiocontext;

import X.C1795320wi7;
import android.app.Application;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.audio.audiocontext.AudioManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.audio.module.AudioStateModule;
import com.tt.miniapp.audio.module.NormalAudioStateModule;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.service.audiocross.AudioCrossServiceImpl;
import com.tt.miniapp.service.audiocross.BdpAudioCrossConfig;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.video.event.TTVideoEngineEventReporter;
import com.tt.miniapp.view.webcore.ComponentConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class TTVideoAudio extends AudioManager {
    public Handler audioHandler;
    public boolean enableAutoRelease;
    public boolean isTelPhoneRequestPlay;
    public android.media.AudioManager mAudioManager;
    public SparseArray<TTMedia> mSparseArray;
    public final List<Integer> mStashPlayingAudioList;
    public int telPhoneRequestPlayAudioId;

    public static class TTMedia extends AudioManager.BaseMedia {
        public boolean isPauseToSeek;
        public boolean isSeekEnd;
        public String miniAppId;
        public String shareMode;
        public TTVideoEngine videoEngine;
        public int seekTimeAfterStop = -1;
        public PlaybackParams playbackParams = new PlaybackParams();
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public String getTAG() {
        return "tma_TTVideoAudio";
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public void releaseAllPlayers() {
        this.audioHandler.post(new Runnable() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                TTVideoEngine tTVideoEngine;
                for (int i = 0; i < TTVideoAudio.this.mSparseArray.size(); i++) {
                    TTMedia tTMediaValueAt = TTVideoAudio.this.mSparseArray.valueAt(i);
                    if (tTMediaValueAt != null && (tTVideoEngine = tTMediaValueAt.videoEngine) != null) {
                        tTVideoEngine.release();
                        tTMediaValueAt.videoEngine = null;
                        TTVideoAudio tTVideoAudio = TTVideoAudio.this;
                        tTVideoAudio.sendMsgState(tTVideoAudio.mSparseArray.keyAt(i), "destroy");
                    }
                }
                TTVideoAudio.this.mSparseArray.clear();
                TTVideoAudio.this.playingAudioId.clear();
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(TTVideoAudio.this.getTAG(), "releaseAllPlayers");
                }
            }
        });
    }

    private String getCurrentMiniAppId() {
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            DebugUtil.logOrThrow(getTAG(), "mAppContext == null when getCurrentMiniAppId");
            return "";
        }
        return bdpAppContext.getAppInfo().getAppId();
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public synchronized void onEnterForeground() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(getTAG(), "onEnterForeground");
        }
        AudioManager.isAppInBackground = false;
        Iterator<Integer> it = this.mStashPlayingAudioList.iterator();
        while (it.hasNext()) {
            play(it.next().intValue(), null);
        }
        this.mStashPlayingAudioList.clear();
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public synchronized void onEnterBackground() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(getTAG(), "onEnterBackground");
        }
        AudioManager.isAppInBackground = true;
        int size = this.mSparseArray.size();
        this.mStashPlayingAudioList.clear();
        for (int i = 0; i < size; i++) {
            try {
                int iKeyAt = this.mSparseArray.keyAt(i);
                AudioManager.AudioState audioState = getAudioState(iKeyAt, null);
                if (audioState != null && !audioState.paused) {
                    this.mStashPlayingAudioList.add(Integer.valueOf(iKeyAt));
                    pause(iKeyAt, null);
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.au.audiocontext.ttv3", "oenba", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            }
        }
    }

    public class MiniAppAudioListener implements VideoEngineCallback {
        public int mAudioId;
        public TTMedia mMedia;

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ String getEncryptedLocalTime() {
            return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
            VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onAVBadInterlaced(Map map) {
            VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onBufferEnd(int i) {
            VideoEngineCallback.CC.$default$onBufferEnd(this, i);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onBufferStart(int i, int i2, int i3) {
            VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
            VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
            VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
            VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
            VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onFrameDraw(int i, Map map) {
            VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onInfoIdChanged(int i) {
            VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
            VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
            VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public void onRenderStart(TTVideoEngine tTVideoEngine) {
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onSARChanged(int i, int i2) {
            VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
            return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
            VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
            VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public void onVideoStatusException(int i) {
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
            VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
            VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public void onPrepare(TTVideoEngine tTVideoEngine) {
            TTMedia tTMedia = this.mMedia;
            tTMedia.isPreparing = true;
            tTMedia.state = 6;
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public void onCompletion(TTVideoEngine tTVideoEngine) {
            TTMedia tTMedia = this.mMedia;
            if (tTMedia == null) {
                return;
            }
            if (tTMedia.loop && !tTMedia.isPauseToSeek) {
                tTMedia.isSeekEnd = false;
                tTMedia.videoEngine.play();
                TTVideoAudio.this.sendMsgState(this.mMedia.audioId, "play");
                return;
            }
            tTMedia.isPauseToSeek = false;
            tTMedia.state = 3;
            TTVideoAudio.this.sendMsgState(this.mAudioId, "ended");
            if (!Objects.equals(TTVideoAudio.this.type, "backgroundAudio")) {
                TTVideoAudio.this.tryAutoReleaseAfterDelay(this.mAudioId);
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(TTVideoAudio.this.getTAG(), Integer.valueOf(this.mAudioId), "onCompletion");
            }
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public void onError(Error error) {
            int i = error.code;
            String str = error.description;
            TTMedia tTMedia = this.mMedia;
            if (tTMedia != null) {
                tTMedia.state = 7;
            }
            BdpLogger.e(TTVideoAudio.this.getTAG(), "audioId ", Integer.valueOf(this.mAudioId), " onError what ", Integer.valueOf(i), " extra ", str);
            TTVideoAudio tTVideoAudio = TTVideoAudio.this;
            int i2 = this.mAudioId;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("internal error: ");
            sb.append(str);
            tTVideoAudio.sendErrorMsg(i2, 10401, 91, "F", StringBuilderCache.release(sb));
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public void onPrepared(TTVideoEngine tTVideoEngine) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(TTVideoAudio.this.getTAG(), Integer.valueOf(this.mAudioId), "onPrepared");
            }
            TTMedia tTMedia = this.mMedia;
            if (tTMedia == null) {
                return;
            }
            if (!TextUtils.isEmpty(tTMedia.xToutiaoVideoModel)) {
                this.mMedia.buffer = 100;
            }
            String str = this.mMedia.src;
            if (str != null && !str.startsWith("http")) {
                this.mMedia.buffer = 100;
            }
            TTMedia tTMedia2 = this.mMedia;
            tTMedia2.isPreparing = false;
            if (tTMedia2.videoEngine != null) {
                tTMedia2.state = 1;
                TTVideoAudio.this.sendMsgState(this.mAudioId, "canplay");
            }
            if (AudioManager.isAppInBackground) {
                return;
            }
            TTMedia tTMedia3 = this.mMedia;
            if (tTMedia3.autoPlay || tTMedia3.startByUser) {
                tTMedia3.startByUser = false;
                tTMedia3.state = 2;
                TTVideoAudio.this.sendMsgState(this.mMedia.audioId, "play");
            }
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
            this.mMedia.buffer = i;
            if (DebugUtil.DEBUGLOG) {
                String tag = TTVideoAudio.this.getTAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBufferingUpdate:");
                sb.append(i);
                BdpLogger.d(tag, StringBuilderCache.release(sb));
            }
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
            if (DebugUtil.DEBUGLOG) {
                String tag = TTVideoAudio.this.getTAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadState:");
                sb.append(i);
                BdpLogger.d(tag, StringBuilderCache.release(sb));
            }
            if (i != 1) {
                if (i == 2) {
                    TTVideoAudio.this.onBufferStart(this.mAudioId);
                    return;
                }
                return;
            }
            TTVideoAudio.this.onBufferEnd(this.mAudioId);
        }

        @Override // com.ss.ttvideoengine.VideoEngineCallback
        public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            this.mMedia.state = 7;
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d(TTVideoAudio.this.getTAG(), "playbackState: STATE_ERROR");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    this.mMedia.state = 4;
                    TTVideoAudio.this.sendAudioStatus(this.mMedia, this.mAudioId);
                    if (!DebugUtil.DEBUGLOG) {
                        return;
                    }
                    BdpLogger.d(TTVideoAudio.this.getTAG(), "playbackState: STATE_PAUSED");
                    return;
                }
                this.mMedia.state = 2;
                TTVideoAudio.this.sendAudioStatus(this.mMedia, this.mAudioId);
                if (!DebugUtil.DEBUGLOG) {
                    return;
                }
                BdpLogger.d(TTVideoAudio.this.getTAG(), "playbackState: STATE_STARTED");
                return;
            }
            this.mMedia.state = 5;
            TTVideoAudio.this.sendAudioStatus(this.mMedia, this.mAudioId);
            if (!DebugUtil.DEBUGLOG) {
                return;
            }
            BdpLogger.d(TTVideoAudio.this.getTAG(), "playbackState: STATE_STOP");
        }

        public MiniAppAudioListener(int i, TTMedia tTMedia) {
            this.mAudioId = i;
            this.mMedia = tTMedia;
        }
    }

    public boolean containAudioId(int i) {
        if (this.mSparseArray.get(i) != null) {
            return true;
        }
        return false;
    }

    public void releaseBgAudio(final int i) {
        this.audioHandler.post(new Runnable() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                for (int i2 = 0; i2 < TTVideoAudio.this.mSparseArray.size(); i2++) {
                    TTMedia tTMediaValueAt = TTVideoAudio.this.mSparseArray.valueAt(i2);
                    if (tTMediaValueAt != null && tTMediaValueAt.audioId == i && tTMediaValueAt.videoEngine != null) {
                        if (tTMediaValueAt.state != 0) {
                            tTMediaValueAt.videoEngine.stop();
                        }
                        TTVideoAudio.this.releaseAudio(tTMediaValueAt.audioId, null);
                    }
                }
            }
        });
    }

    public boolean isMediaValid(int i) {
        TTMedia tTMedia = this.mSparseArray.get(i);
        if (tTMedia != null && tTMedia.videoEngine != null) {
            return true;
        }
        return false;
    }

    public boolean isPlaying(int i) {
        TTMedia tTMedia = this.mSparseArray.get(i);
        if (tTMedia == null || tTMedia.state != 2) {
            return false;
        }
        return true;
    }

    public void onBufferEnd(int i) {
        BdpLogger.i(getTAG(), "onBufferEnd audioId", Integer.valueOf(i));
    }

    public void onBufferStart(int i) {
        sendMsgState(i, "waiting");
        BdpLogger.i(getTAG(), "onBufferStart audioId", Integer.valueOf(i));
    }

    private void init(String str) {
        this.type = str;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication != null) {
            this.mAudioManager = (android.media.AudioManager) hostApplication.getSystemService("audio");
        }
        boolean z = true;
        if (SettingsDAO.getJSONObject(hostApplication, Settings.BDP_AUDIO_CONTROL).optInt("enable_auto_release", 0) != 1) {
            z = false;
        }
        this.enableAutoRelease = z;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AudioHandlerThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper()) { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_tt_miniapp_audio_audiocontext_TTVideoAudio$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_tt_miniapp_audio_audiocontext_TTVideoAudio$1_fork_by_async_handleMessage(Message message) {
                if (message.what == 1) {
                    Object obj = message.obj;
                    if ((obj instanceof Integer) && TTVideoAudio.this.enableAutoRelease) {
                        int iIntValue = ((Integer) obj).intValue();
                        if (DebugUtil.DEBUGLOG) {
                            String tag = TTVideoAudio.this.getTAG();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("audioId:");
                            sb.append(iIntValue);
                            BdpLogger.d(tag, StringBuilderCache.release(sb), "auto release start");
                        }
                        TTVideoAudio.this.releaseAudio(iIntValue, false, null);
                        if (DebugUtil.DEBUGLOG) {
                            String tag2 = TTVideoAudio.this.getTAG();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("audioId:");
                            sb2.append(iIntValue);
                            BdpLogger.d(tag2, StringBuilderCache.release(sb2), "auto release end");
                        }
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "TTVideoAudio_init_audioHandler");
        this.audioHandler = transmitHandler;
    }

    public void setVolume(TTMedia tTMedia) {
        TTVideoEngine tTVideoEngine;
        android.media.AudioManager audioManager;
        if (tTMedia != null && (tTVideoEngine = tTMedia.videoEngine) != null && (audioManager = (android.media.AudioManager) ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getSystemService("audio")) != null && !tTMedia.isBgAudio) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(getTAG(), "getMode ", Integer.valueOf(audioManager.getMode()));
            }
            if (audioManager.getMode() != 0) {
                audioManager.setMode(0);
            }
            float f = tTMedia.volume;
            if (f > 1.0f) {
                f = 1.0f;
            } else if (f < 0.0f) {
                f = 0.0f;
            }
            if (tTMedia.obeyMuteSwitch) {
                if (audioManager.getRingerMode() != 2) {
                    tTVideoEngine.setVolume(0.0f, 0.0f);
                    return;
                } else {
                    tTVideoEngine.setVolume(f, f);
                    return;
                }
            }
            tTVideoEngine.setVolume(f, f);
        }
    }

    public void tryAutoReleaseAfterDelay(int i) {
        if (!this.enableAutoRelease) {
            BdpLogger.i(getTAG(), "tryAutoReleaseAfterDelay enableAutoRelease:false");
            return;
        }
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryAutoReleaseAfterDelay:audioId=");
        sb.append(i);
        BdpLogger.i(tag, StringBuilderCache.release(sb));
        if (this.mSparseArray.get(i) == null) {
            return;
        }
        QmiHandler.removeMessages2(this.audioHandler, 1, Integer.valueOf(i));
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = Integer.valueOf(i);
        this.audioHandler.sendMessageDelayed(messageObtain, PageSessionHandleDelay.DEFAULT);
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public void releaseAudio(int i, AudioManager.TaskListener taskListener) {
        releaseAudio(i, false, taskListener);
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public void stop(int i, AudioManager.TaskListener taskListener) {
        stop(i, taskListener, false);
    }

    private void setAudioState(final NormalAudioStateModule normalAudioStateModule, final AudioManager.TaskListener taskListener) {
        this.audioHandler.post(new Runnable() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.11
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:119:0x033d A[PHI: r6
              0x033d: PHI (r6v54 float) = (r6v53 float), (r6v55 float) binds: [B:63:0x0199, B:118:0x033b] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 947
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.audio.audiocontext.TTVideoAudio.AnonymousClass11.run():void");
            }
        });
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public void pause(final int i, final AudioManager.TaskListener taskListener) {
        this.audioHandler.post(new Runnable() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (DebugUtil.DEBUGLOG) {
                    String tag = TTVideoAudio.this.getTAG();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("audioId:");
                    sb.append(i);
                    BdpLogger.d(tag, StringBuilderCache.release(sb), "pause");
                }
                TTMedia tTMedia = TTVideoAudio.this.mSparseArray.get(i);
                if (tTMedia == null) {
                    AudioManager.TaskListener taskListener2 = taskListener;
                    if (taskListener2 != null) {
                        taskListener2.onFail(1001, "audio init fail", null);
                    }
                    TTVideoAudio.this.sendErrorMsg(i, 21100, 1, "D", "pause: audio not exist");
                    if (DebugUtil.DEBUGLOG) {
                        String tag2 = TTVideoAudio.this.getTAG();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("pause fail :");
                        sb2.append(i);
                        sb2.append(" not exist");
                        BdpLogger.d(tag2, StringBuilderCache.release(sb2));
                        return;
                    }
                    return;
                }
                QmiHandler.removeMessages2(TTVideoAudio.this.audioHandler, 1, Integer.valueOf(i));
                if (tTMedia.videoEngine == null) {
                    AudioManager.TaskListener taskListener3 = taskListener;
                    if (taskListener3 != null) {
                        taskListener3.onFail(1002, "audio create fail", null);
                    }
                    TTVideoAudio.this.sendErrorMsg(i, 10401, 3, "F", "internal error: pause: operation not success");
                    return;
                }
                tTMedia.isSeekEnd = false;
                tTMedia.isPlayToSeek = false;
                if (tTMedia.state == 7) {
                    AudioManager.TaskListener taskListener4 = taskListener;
                    if (taskListener4 != null) {
                        taskListener4.onFail(1002, "audio state fail", null);
                    }
                    TTVideoAudio.this.sendErrorMsg(i, 10401, 91, "F", "internal error: pause: operation not success");
                    return;
                }
                try {
                    TTVideoAudio.this.sendMsgState(i, "pause");
                    tTMedia.videoEngine.pause();
                    tTMedia.state = 4;
                    AudioManager.TaskListener taskListener5 = taskListener;
                    if (taskListener5 != null) {
                        taskListener5.onSuccess();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.audiocontext.TTVideoAudio$8", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e(TTVideoAudio.this.getTAG(), "pause", e);
                    AudioManager.TaskListener taskListener6 = taskListener;
                    if (taskListener6 != null) {
                        taskListener6.onFail(1002, "audio pause fail", e);
                    }
                    TTVideoAudio.this.sendErrorMsg(i, 10401, 91, "F", "internal error: pause: operation not success");
                }
            }
        });
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public void play(final int i, final AudioManager.TaskListener taskListener) {
        this.audioHandler.post(new Runnable() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AudioManager.isAudioFocusChangePause = false;
                    if (DebugUtil.DEBUGLOG) {
                        String tag = TTVideoAudio.this.getTAG();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("audioId:");
                        sb.append(i);
                        BdpLogger.d(tag, StringBuilderCache.release(sb), "play");
                    }
                    TTMedia tTMedia = TTVideoAudio.this.mSparseArray.get(i);
                    if (tTMedia == null) {
                        AudioManager.TaskListener taskListener2 = taskListener;
                        if (taskListener2 != null) {
                            taskListener2.onFail(1001, "audio init fail", null);
                        }
                        TTVideoAudio.this.sendErrorMsg(i, 21100, 1, "D", "play: audio not exist");
                        if (DebugUtil.DEBUGLOG) {
                            String tag2 = TTVideoAudio.this.getTAG();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("play fail :");
                            sb2.append(i);
                            sb2.append(" not exist");
                            BdpLogger.d(tag2, StringBuilderCache.release(sb2));
                            return;
                        }
                        return;
                    }
                    QmiHandler.removeMessages2(TTVideoAudio.this.audioHandler, 1, Integer.valueOf(i));
                    TTVideoEngine tTVideoEngine = tTMedia.videoEngine;
                    if (tTVideoEngine == null) {
                        AudioManager.TaskListener taskListener3 = taskListener;
                        if (taskListener3 != null) {
                            taskListener3.onFail(1002, "audio create fail", null);
                        }
                        TTVideoAudio.this.sendErrorMsg(i, 10401, 91, "F", "internal error: play: operation not success");
                        return;
                    }
                    if (AudioManager.isAppInBackground) {
                        AudioManager.TaskListener taskListener4 = taskListener;
                        if (taskListener4 != null) {
                            taskListener4.onFail(1002, "app in background", null);
                        }
                        TTVideoAudio.this.sendErrorMsg(i, 10501, 94, "U", "app in background");
                        return;
                    }
                    String tag3 = TTVideoAudio.this.getTAG();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("media.state:");
                    sb3.append(tTMedia.state);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("seekTimeAfterStop:");
                    sb4.append(tTMedia.seekTimeAfterStop);
                    BdpLogger.i(tag3, StringBuilderCache.release(sb3), StringBuilderCache.release(sb4));
                    int i2 = tTMedia.seekTimeAfterStop;
                    if (i2 != -1) {
                        tTVideoEngine.setStartTime(i2);
                        tTMedia.seekTimeAfterStop = -1;
                    }
                    if (TTVideoAudio.this.requestFocusAndPlay(tTMedia, false)) {
                        if (tTMedia.state == 0 || tTMedia.state == 6) {
                            tTMedia.startByUser = true;
                        }
                        AudioManager.TaskListener taskListener5 = taskListener;
                        if (taskListener5 != null) {
                            taskListener5.onSuccess();
                            return;
                        }
                        return;
                    }
                    AudioManager.TaskListener taskListener6 = taskListener;
                    if (taskListener6 != null) {
                        taskListener6.onFail(1002, "request focus and play", null);
                    }
                    TTVideoAudio.this.sendErrorMsg(i, 10401, 91, "F", "internal error: play: request focus and play");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.audiocontext.TTVideoAudio$7", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e(TTVideoAudio.this.getTAG(), e);
                }
            }
        });
    }

    public TTVideoAudio(BdpAppContext bdpAppContext, String str) {
        super(bdpAppContext);
        this.mSparseArray = new SparseArray<>();
        this.mStashPlayingAudioList = new ArrayList();
        this.isTelPhoneRequestPlay = false;
        this.telPhoneRequestPlayAudioId = -1;
        init(str);
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public void setAudioState(AudioStateModule audioStateModule, AudioManager.TaskListener taskListener) {
        if (audioStateModule instanceof NormalAudioStateModule) {
            setAudioState((NormalAudioStateModule) audioStateModule, taskListener);
        } else {
            if (taskListener == null) {
                return;
            }
            taskListener.onFail(1000, "audio state module error", null);
        }
    }

    public static TTVideoEngine setTTVideoEnginePath(String str, TTVideoEngine tTVideoEngine) {
        if (!str.startsWith("file") && !str.startsWith("/") && !str.startsWith(".") && !str.startsWith("～")) {
            tTVideoEngine.setDirectURL(str);
            return tTVideoEngine;
        }
        tTVideoEngine.setLocalURL(str);
        return tTVideoEngine;
    }

    public TTVideoEngine buildTTVideoEngine(AudioStateModule audioStateModule, TTMedia tTMedia) {
        String currentMiniAppId;
        TTVideoEngineEventReporter.INSTANCE.init(this.mAppContext);
        int i = audioStateModule.audioId;
        HashMap map = new HashMap();
        boolean videoAsync = ComponentConfig.Companion.getVideoAsync();
        if (videoAsync) {
            map.put("enable_looper", Boolean.TRUE);
        }
        TTVideoEngine tTVideoEngine = new TTVideoEngine(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), 0, map);
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildTTVideoEngine async: ");
        sb.append(videoAsync);
        sb.append(" videoEngine:");
        sb.append(tTVideoEngine);
        BdpLogger.i(tag, StringBuilderCache.release(sb));
        tTVideoEngine.setVideoEngineCallback(new MiniAppAudioListener(i, tTMedia));
        tTVideoEngine.setIntOption(110, 1);
        tTVideoEngine.setTag("miniapp");
        if (TextUtils.isEmpty(tTMedia.miniAppId)) {
            currentMiniAppId = getCurrentMiniAppId();
        } else {
            currentMiniAppId = tTMedia.miniAppId;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("miniapp_appid:");
        sb2.append(currentMiniAppId);
        tTVideoEngine.setSubTag(StringBuilderCache.release(sb2));
        tTVideoEngine.setIntOption(415, 1);
        return tTVideoEngine;
    }

    public int createAudio(AudioStateModule audioStateModule, String str) {
        if (DebugUtil.DEBUGLOG) {
            String tag = getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("audioId:");
            sb.append(audioStateModule.audioId);
            BdpLogger.d(tag, StringBuilderCache.release(sb), "createAudio start");
        }
        TTVideoEngine.setHTTPDNSFirst(false);
        final TTMedia tTMedia = new TTMedia();
        tTMedia.state = 0;
        int i = audioStateModule.audioId;
        tTMedia.audioId = i;
        if (TextUtils.isEmpty(str)) {
            str = getCurrentMiniAppId();
        }
        tTMedia.miniAppId = str;
        tTMedia.videoEngine = buildTTVideoEngine(audioStateModule, tTMedia);
        if (DebugUtil.debug()) {
            TTVideoEngineLog.turnOn(1, 1);
        }
        TTVideoEngine tTVideoEngine = tTMedia.videoEngine;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append("");
        tTVideoEngine.setVideoID(StringBuilderCache.release(sb2));
        tTMedia.videoEngine.setDataSource(new DataSource() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.4
            @Override // com.ss.ttvideoengine.DataSource
            public String apiForFetcher(Map<String, String> map, int i2) {
                return null;
            }
        });
        tTMedia.mAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.5
            public AsyncContext _async_context;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_tt_miniapp_audio_audiocontext_TTVideoAudio$5_fork_by_transmit_onAudioFocusChange(i2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_tt_miniapp_audio_audiocontext_TTVideoAudio$5_fork_by_transmit_onAudioFocusChange(int i2) {
                if (i2 != -3 && i2 != -2 && i2 != -1) {
                    if (i2 == 1) {
                        TTVideoAudio tTVideoAudio = TTVideoAudio.this;
                        if (tTVideoAudio.isTelPhoneRequestPlay) {
                            tTVideoAudio.play(tTVideoAudio.telPhoneRequestPlayAudioId, null);
                            TTVideoAudio.this.isTelPhoneRequestPlay = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                TTMedia tTMedia2 = tTMedia;
                if (tTMedia2.videoEngine != null) {
                    TTVideoAudio.this.pause(tTMedia2.audioId, null);
                }
                AudioManager.isAudioFocusChangePause = true;
            }
        };
        this.mSparseArray.put(i, tTMedia);
        if (DebugUtil.DEBUGLOG) {
            String tag2 = getTAG();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("audioId:");
            sb3.append(i);
            BdpLogger.d(tag2, StringBuilderCache.release(sb3), "createAudio end");
        }
        return i;
    }

    public boolean requestFocusAndPlay(final TTMedia tTMedia, boolean z) {
        BDPAudioFocusRequest.Result resultConvertToRequestResult;
        LaunchInfo bindLaunchInfo;
        TTVideoEngine tTVideoEngine;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(getTAG(), "requestFocusAndPlay, isAutoPlay:", Boolean.valueOf(z));
        }
        BDPAudioFocusRequest.Companion companion = BDPAudioFocusRequest.Companion;
        BDPAudioFocusRequest.ShareMode shareModeConvertToShareMode = companion.convertToShareMode(tTMedia.shareMode);
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && shareModeConvertToShareMode != BDPAudioFocusRequest.ShareMode.DEFAULT) {
            resultConvertToRequestResult = ((MediaService) bdpAppContext.getService(MediaService.class)).acquireAudioFocus(new BDPAudioFocusRequest(BDPAudioFocusRequest.FocusType.GAIN_TRANSIENT, BDPAudioFocusRequest.Usage.USAGE_MEDIA, shareModeConvertToShareMode, new BDPAudioFocusRequest.OnAudioFocusChangedListener() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.12
                @Override // com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest.OnAudioFocusChangedListener
                public void onAudioFocusChanged(String str) {
                    BDPAudioFocusRequest.Companion companion2 = BDPAudioFocusRequest.Companion;
                    Integer numConvertToFocusState = companion2.convertToFocusState(companion2.convertToFocusTypeByValue(str));
                    if (numConvertToFocusState != null) {
                        tTMedia.mAudioFocusChangeListener.onAudioFocusChange(numConvertToFocusState.intValue());
                    }
                }
            }));
        } else if (!BdpAudioCrossConfig.INSTANCE.getBackgroundAudioManagerOpt() || shareModeConvertToShareMode != BDPAudioFocusRequest.ShareMode.SHARE || (bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(tTMedia.miniAppId)) == null || (resultConvertToRequestResult = ((MiniAppInnerIpcProvider) bindLaunchInfo.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).acquireAudioFocusAndListen(tTMedia.miniAppId, shareModeConvertToShareMode.getValue(), new IpcBaseCallback<String>() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.13
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                if (i == 0) {
                    BDPAudioFocusRequest.Companion companion2 = BDPAudioFocusRequest.Companion;
                    Integer numConvertToFocusState = companion2.convertToFocusState(companion2.convertToFocusTypeByValue(str2));
                    if (numConvertToFocusState != null) {
                        tTMedia.mAudioFocusChangeListener.onAudioFocusChange(numConvertToFocusState.intValue());
                    }
                }
            }
        })) == null) {
            resultConvertToRequestResult = companion.convertToRequestResult(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(this.mAudioManager, tTMedia.mAudioFocusChangeListener, 3, 2));
        }
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).pauseFeedPlayerAndCancelPlayTiming();
        if (resultConvertToRequestResult != BDPAudioFocusRequest.Result.FOCUS_REQUEST_GRANTED || (tTVideoEngine = tTMedia.videoEngine) == null) {
            return false;
        }
        tTMedia.isSeekEnd = false;
        tTVideoEngine.play();
        tTMedia.isPauseToSeek = false;
        tTMedia.isPlayToSeek = false;
        if (tTMedia.state != 0 && tTMedia.state != 6 && tTMedia.state != 2) {
            sendMsgState(tTMedia.audioId, "play");
            tTMedia.state = 2;
        }
        this.isTelPhoneRequestPlay = false;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(getTAG(), "requestFocusAndPlay success");
        }
        return true;
    }

    public void sendAudioStatus(TTMedia tTMedia, int i) {
        LaunchInfo bindLaunchInfo;
        AudioStatus audioStatus = new AudioStatus();
        if (tTMedia.state == 2) {
            audioStatus.state = AudioStatus.AudioStatusState.PLAYING;
        } else if (tTMedia.state != 4 && tTMedia.state != 5) {
            return;
        } else {
            audioStatus.state = AudioStatus.AudioStatusState.PAUSE;
        }
        if (tTMedia.videoEngine == null) {
            return;
        }
        audioStatus.audioType = AudioStatus.AudioType.getType(this.type);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.type);
        sb.append("_");
        sb.append(i);
        audioStatus.componentId = StringBuilderCache.release(sb);
        audioStatus.componentName = this.type;
        audioStatus.shareMode = BDPAudioFocusRequest.Companion.convertToShareMode(tTMedia.shareMode);
        audioStatus.backgroundAble = Boolean.valueOf(Objects.equals(this.type, "backgroundAudio"));
        audioStatus.pagePauseAble = Boolean.valueOf(Objects.equals(this.type, "innerAudio"));
        if (Objects.equals(this.type, "innerAudio")) {
            BdpAppContext bdpAppContext = this.mAppContext;
            if (bdpAppContext != null) {
                ((AudioCrossServiceImpl) bdpAppContext.getService(AudioCrossServiceImpl.class)).sendAudioStatus(audioStatus);
                return;
            }
            return;
        }
        if (!Objects.equals(this.type, "backgroundAudio") || (bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(tTMedia.miniAppId)) == null) {
            return;
        }
        ((MiniAppInnerIpcProvider) bindLaunchInfo.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).sendAudioStatus(tTMedia.miniAppId, audioStatus);
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public AudioManager.AudioState getAudioState(int i, AudioManager.TaskListener taskListener) {
        boolean z;
        TTMedia tTMedia = this.mSparseArray.get(i);
        if (tTMedia == null) {
            if (DebugUtil.DEBUGLOG) {
                String tag = getTAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAudioState fail :");
                sb.append(i);
                sb.append(" not exist");
                BdpLogger.d(tag, StringBuilderCache.release(sb));
            }
            if (taskListener != null) {
                taskListener.onFail(1001, "", null);
            }
            return null;
        }
        if (tTMedia.videoEngine == null) {
            if (taskListener != null) {
                taskListener.onFail(1000, "audio create fail", null);
            }
            return null;
        }
        AudioManager.AudioState audioState = new AudioManager.AudioState();
        audioState.src = tTMedia.src;
        audioState.xToutiaoToken = tTMedia.xToutiaoToken;
        audioState.xToutiaoVideoModel = tTMedia.xToutiaoVideoModel;
        try {
            if (tTMedia.isPreparing) {
                if (tTMedia.seekTimeAfterStop > 0 && tTMedia.state == 9) {
                    audioState.currentTime = tTMedia.seekTimeAfterStop;
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d(getTAG(), "stop, seek, get", Integer.valueOf(tTMedia.seekTimeAfterStop));
                    }
                }
            } else if (tTMedia.isSeekEnd) {
                audioState.currentTime = r11.getDuration();
            } else {
                audioState.currentTime = r11.getCurrentPlaybackTime();
            }
            audioState.duration = Math.max(r11.getDuration(), 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.audiocontext.ttv3", "gausta1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(getTAG(), "mediaPlayer is not Playing", e);
            audioState.duration = 0L;
            audioState.currentTime = 0L;
        }
        try {
            if (tTMedia.state == 8) {
                if (tTMedia.isPlayToSeek) {
                    audioState.paused = false;
                } else {
                    audioState.paused = true;
                }
            } else {
                if (tTMedia.state != 2) {
                    z = true;
                } else {
                    z = false;
                }
                audioState.paused = z;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.au.audiocontext.ttv3", "gausta1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(getTAG(), "mediaPlayer is not Playing", e2);
            audioState.paused = true;
        }
        audioState.buffered = (audioState.duration * tTMedia.buffer) / 100;
        audioState.obeyMuteSwitch = tTMedia.obeyMuteSwitch;
        audioState.autoplay = tTMedia.autoPlay;
        audioState.loop = tTMedia.loop;
        audioState.volume = tTMedia.volume;
        audioState.playbackRate = tTMedia.playbackParams.getSpeed();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(getTAG(), "audioId:" + i, "audioState ", audioState);
        }
        if (taskListener != null) {
            taskListener.onSuccess();
        }
        return audioState;
    }

    public void releaseAudio(final int i, final boolean z, final AudioManager.TaskListener taskListener) {
        this.audioHandler.post(new Runnable() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (DebugUtil.DEBUGLOG) {
                    String tag = TTVideoAudio.this.getTAG();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("audioId:");
                    sb.append(i);
                    BdpLogger.d(tag, StringBuilderCache.release(sb), "releaseAudio");
                }
                TTMedia tTMedia = TTVideoAudio.this.mSparseArray.get(i);
                if (tTMedia == null) {
                    AudioManager.TaskListener taskListener2 = taskListener;
                    if (taskListener2 != null) {
                        taskListener2.onFail(1001, "audio init fail", null);
                    }
                    TTVideoAudio.this.sendErrorMsg(i, 21100, 1, "D", "destroy: audio not exist");
                    return;
                }
                TTVideoEngine tTVideoEngine = tTMedia.videoEngine;
                if (tTVideoEngine == null) {
                    AudioManager.TaskListener taskListener3 = taskListener;
                    if (taskListener3 != null) {
                        taskListener3.onFail(1002, "audio create fail", null);
                    }
                    TTVideoAudio.this.sendErrorMsg(i, 10401, 91, "F", "internal error: destroy: operation not success");
                    return;
                }
                if (!z) {
                    TTVideoAudio.this.sendMsgState(i, "destroy");
                    if (DebugUtil.DEBUGLOG) {
                        String tag2 = TTVideoAudio.this.getTAG();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("audioId:");
                        sb2.append(i);
                        BdpLogger.d(tag2, StringBuilderCache.release(sb2), "sendMsgState D_DESTROY");
                    }
                }
                try {
                    tTVideoEngine.release();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(TTVideoAudio.this.mAudioManager, tTMedia.mAudioFocusChangeListener);
                    TTVideoAudio.this.mSparseArray.delete(i);
                    TTVideoAudio.this.playingAudioId.remove(i);
                    AudioManager.TaskListener taskListener4 = taskListener;
                    if (taskListener4 != null) {
                        taskListener4.onSuccess();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.audiocontext.TTVideoAudio$6", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e(TTVideoAudio.this.getTAG(), "releaseAudio", e);
                    AudioManager.TaskListener taskListener5 = taskListener;
                    if (taskListener5 != null) {
                        taskListener5.onFail(1002, "release fail", e);
                    }
                    TTVideoAudio.this.sendErrorMsg(i, 10401, 1, "F", "internal error: destroy: operation not success");
                }
            }
        });
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public void seek(final int i, final int i2, final AudioManager.TaskListener taskListener) {
        this.audioHandler.post(new Runnable() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (DebugUtil.DEBUGLOG) {
                    String tag = TTVideoAudio.this.getTAG();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("audioId:");
                    sb.append(i);
                    BdpLogger.d(tag, StringBuilderCache.release(sb), "seek");
                }
                final TTMedia tTMedia = TTVideoAudio.this.mSparseArray.get(i);
                if (tTMedia == null) {
                    AudioManager.TaskListener taskListener2 = taskListener;
                    if (taskListener2 != null) {
                        taskListener2.onFail(1001, "audio init fail", null);
                    }
                    TTVideoAudio.this.sendErrorMsg(i, 21100, 1, "D", "seek: audio not exist");
                    if (DebugUtil.DEBUGLOG) {
                        String tag2 = TTVideoAudio.this.getTAG();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("seek fail :");
                        sb2.append(i);
                        sb2.append(" not exist");
                        BdpLogger.d(tag2, StringBuilderCache.release(sb2));
                        return;
                    }
                    return;
                }
                if (tTMedia.videoEngine == null) {
                    AudioManager.TaskListener taskListener3 = taskListener;
                    if (taskListener3 != null) {
                        taskListener3.onFail(1002, "audio create fail", null);
                    }
                    TTVideoAudio.this.sendErrorMsg(i, 10401, 91, "F", "internal error: seek: operation not success");
                    return;
                }
                if (tTMedia.state == 5) {
                    TTVideoAudio.this.sendMsgState(i, "seeking");
                    tTMedia.videoEngine.setStartTime(i2);
                    tTMedia.seekTimeAfterStop = i2;
                    TTVideoAudio.this.sendMsgState(i, "seeked");
                    AudioManager.TaskListener taskListener4 = taskListener;
                    if (taskListener4 != null) {
                        taskListener4.onSuccess();
                        return;
                    }
                    return;
                }
                tTMedia.isSeekEnd = false;
                if (tTMedia.state == 2) {
                    tTMedia.isPlayToSeek = true;
                } else {
                    tTMedia.isPlayToSeek = false;
                }
                if ((!tTMedia.isPauseToSeek && tTMedia.state == 4) || ((tTMedia.isPauseToSeek && tTMedia.state == 9) || (tTMedia.isPauseToSeek && tTMedia.state == 5))) {
                    tTMedia.isPauseToSeek = true;
                } else {
                    tTMedia.isPauseToSeek = false;
                }
                if (i2 > tTMedia.videoEngine.getDuration() - 1000) {
                    tTMedia.isSeekEnd = true;
                }
                TTVideoAudio.this.sendMsgState(i, "seeking");
                try {
                    tTMedia.videoEngine.seekTo(i2, new SeekCompletionListener() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.10.1
                        @Override // com.ss.ttvideoengine.SeekCompletionListener
                        public void onCompletion(boolean z) {
                            if (DebugUtil.DEBUGLOG) {
                                String tag3 = TTVideoAudio.this.getTAG();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("D_SEEKED state:");
                                sb3.append(z);
                                BdpLogger.d(tag3, StringBuilderCache.release(sb3), Integer.valueOf(tTMedia.videoEngine.getCurrentPlaybackTime()));
                            }
                            if (z) {
                                if (tTMedia.videoEngine.getCurrentPlaybackTime() == -1) {
                                    tTMedia.seekTimeAfterStop = i2;
                                }
                            } else {
                                tTMedia.videoEngine.setStartTime(i2);
                                TTMedia tTMedia2 = tTMedia;
                                tTMedia2.seekTimeAfterStop = i2;
                                if (tTMedia2.isPlayToSeek) {
                                    tTMedia2.videoEngine.play();
                                } else {
                                    tTMedia2.videoEngine.pause();
                                }
                            }
                            AudioManager.TaskListener taskListener5 = taskListener;
                            if (taskListener5 != null) {
                                taskListener5.onSuccess();
                            }
                            AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                            TTVideoAudio.this.sendMsgState(i, "seeked");
                            TTMedia tTMedia3 = tTMedia;
                            if (tTMedia3.isPlayToSeek) {
                                tTMedia3.state = 2;
                            } else {
                                tTMedia3.state = 9;
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.audiocontext.TTVideoAudio$10", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e(TTVideoAudio.this.getTAG(), e);
                }
            }
        });
    }

    public void stop(final int i, final AudioManager.TaskListener taskListener, final boolean z) {
        this.audioHandler.post(new Runnable() { // from class: com.tt.miniapp.audio.audiocontext.TTVideoAudio.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                TTVideoEngine tTVideoEngine;
                if (DebugUtil.DEBUGLOG) {
                    String tag = TTVideoAudio.this.getTAG();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("audioId:");
                    sb.append(i);
                    BdpLogger.d(tag, StringBuilderCache.release(sb), "stop");
                }
                TTMedia tTMedia = TTVideoAudio.this.mSparseArray.get(i);
                if (tTMedia != null && (tTVideoEngine = tTMedia.videoEngine) != null) {
                    tTMedia.isSeekEnd = false;
                    tTMedia.isPauseToSeek = false;
                    tTMedia.isPlayToSeek = false;
                    try {
                        tTVideoEngine.stop();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.au.audiocontext.TTVideoAudio$9", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e(TTVideoAudio.this.getTAG(), e);
                    }
                    tTMedia.state = 5;
                    if (!z) {
                        TTVideoAudio.this.sendMsgState(i, "stop");
                    }
                    if (!Objects.equals(TTVideoAudio.this.type, "backgroundAudio")) {
                        TTVideoAudio.this.tryAutoReleaseAfterDelay(i);
                    }
                    AudioManager.TaskListener taskListener2 = taskListener;
                    if (taskListener2 != null) {
                        taskListener2.onSuccess();
                        return;
                    }
                    return;
                }
                AudioManager.TaskListener taskListener3 = taskListener;
                if (taskListener3 != null) {
                    taskListener3.onSuccess();
                }
                TTVideoAudio.this.sendErrorMsg(i, 21100, 1, "D", "stop: audio not exist");
                if (DebugUtil.DEBUGLOG) {
                    String tag2 = TTVideoAudio.this.getTAG();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("stop fail :");
                    sb2.append(i);
                    sb2.append(" not exist");
                    BdpLogger.d(tag2, StringBuilderCache.release(sb2));
                }
            }
        });
    }

    @Override // com.tt.miniapp.audio.audiocontext.AudioManager
    public void sendMsgState(int i, String str, Map<String, Object> map) {
        C1795320wi7 c1795320wi7 = new C1795320wi7();
        c1795320wi7.LIZ.put("audioId", Integer.valueOf(i));
        c1795320wi7.LIZ.put("state", str);
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if ("errorCode".equals(entry.getKey()) && (entry.getValue() instanceof Integer)) {
                    c1795320wi7.LIZ.put("errorCode", Integer.valueOf(((Integer) entry.getValue()).intValue()));
                } else if (BgAudioManagerClient.API_CALLBACK_ERRMSG.equals(entry.getKey()) && (entry.getValue() instanceof String)) {
                    c1795320wi7.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, entry.getValue());
                } else if ("errorType".equals(entry.getKey()) && (entry.getValue() instanceof String)) {
                    c1795320wi7.LIZ.put("errorType", entry.getValue());
                } else if ("errNo".equals(entry.getKey()) && (entry.getValue() instanceof Integer)) {
                    c1795320wi7.LIZ.put("errCode", Integer.valueOf(((Integer) entry.getValue()).intValue()));
                }
            }
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(getTAG(), "sendMsgState ", str);
        }
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            ((JsRuntimeService) this.mAppContext.getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.create(((CpApiService) bdpAppContext.getService(CpApiService.class)).getApiRuntime(), "onAudioStateChange", new BdpCpApiInvokeParam(c1795320wi7.LIZ)).build());
            BdpAnnieContainerService bdpAnnieContainerService = (BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class);
            if (bdpAnnieContainerService != null) {
                bdpAnnieContainerService.sendMsgToLynxTmaCore(this.mAppContext, "onAudioStateChange", new BdpCpApiInvokeParam(c1795320wi7.LIZ).toJson().toJson());
            }
        }
    }

    public void setReferer(TTVideoEngine tTVideoEngine, TTMedia tTMedia, NormalAudioStateModule normalAudioStateModule, boolean z) {
        String version;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AppbrandConstant.OpenApi.getInst().getRequestRefere());
            sb.append("?appid=");
            sb.append(tTMedia.miniAppId);
            sb.append("&version=");
            sb.append(normalAudioStateModule.getVersion());
            tTVideoEngine.setCustomHeader("referer", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(AppbrandConstant.OpenApi.getInst().getRequestRefere());
        sb2.append(tTMedia.miniAppId);
        sb2.append("/");
        if (TextUtils.equals(normalAudioStateModule.getVersionType(), SchemaInfo.VersionType.current.name())) {
            version = normalAudioStateModule.getVersion();
        } else {
            version = "0";
        }
        sb2.append(version);
        sb2.append("/page-frame.html");
        tTVideoEngine.setCustomHeader("referer", StringBuilderCache.release(sb2));
    }

    public void setHeader(TTVideoEngine tTVideoEngine, String str, TTMedia tTMedia, NormalAudioStateModule normalAudioStateModule) {
        JSONObject settingsNonNull;
        boolean zOptBoolean = false;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(getTAG(), "setHeader");
        }
        String strLIZ = CpRequestHelper.LIZ(this.mAppContext, str);
        if (!TextUtils.isEmpty(strLIZ)) {
            tTVideoEngine.setCustomHeader("Cookie", strLIZ);
        }
        if (TextUtils.equals(normalAudioStateModule.getReferrerPolicy(), "origin")) {
            if (Objects.equals(this.type, "backgroundAudio")) {
                settingsNonNull = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.INNER_REFERRER_POLICY, Settings.InnerReferrerPolicy.BACKGROUND_AUDIO_MANAGER});
            } else {
                settingsNonNull = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.INNER_REFERRER_POLICY, Settings.InnerReferrerPolicy.INNER_AUDIO_CONTEXT});
            }
            if (!MiniAppSettingsHelper.getListStringNonNull(settingsNonNull, Settings.InnerReferrerPolicy.ALLOW_LIST.toString()).contains(tTMedia.miniAppId)) {
                zOptBoolean = settingsNonNull.optBoolean(Settings.InnerReferrerPolicy.NEW_FORMAT.toString(), true);
            }
            setReferer(tTVideoEngine, tTMedia, normalAudioStateModule, zOptBoolean);
        } else if (!TextUtils.equals(normalAudioStateModule.getReferrerPolicy(), "no-referrer") && normalAudioStateModule.getAppConfigReferrerPolicy().equals("origin")) {
            setReferer(tTVideoEngine, tTMedia, normalAudioStateModule, false);
        }
        tTVideoEngine.setCustomHeader("User-Agent", CpRequestHelper.buildRequestUserAgent(this.mAppContext));
    }
}
