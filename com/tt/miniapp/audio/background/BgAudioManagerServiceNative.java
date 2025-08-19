package com.tt.miniapp.audio.background;

import android.app.Application;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.audio.audiocontext.AudioManager;
import com.tt.miniapp.audio.audiocontext.BackgroundAudio;
import com.tt.miniapp.audio.audiocontext.TTVideoAudio;
import com.tt.miniapp.audio.module.AudioStateModule;
import com.tt.miniapp.audio.module.BackgroundAudioStateModule;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BgAudioManagerServiceNative {
    public static BgAudioManagerServiceNative sInstance;
    public AudioManager mAudioManager;
    public volatile BgAudioControlCell mCurrentBgAudioControlCell;
    public boolean mIsRing;
    public String mPlayingBgAudioProcessName;
    public AtomicInteger mId = new AtomicInteger(0);
    public boolean mKeepAlive = false;
    public final SparseArray<BgAudioControlCell> mMiniAppProcessBgAudios = new SparseArray<>();
    public final List<BgAudioPlayStateListener> mHostPlayStateListeners = new ArrayList();
    public int mCurrentPlayAudioId = -1;
    public final GetProgressTask mGetProgressTask = new GetProgressTask();
    public final AtomicBoolean mListeningPhoneState = new AtomicBoolean(false);
    public final BdpDeviceService.AudioModeChangedListener modeChangeListener = new BdpDeviceService.AudioModeChangedListener() { // from class: com.tt.miniapp.audio.background.BgAudioManagerServiceNative.4
        @Override // com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService.AudioModeChangedListener
        public void onModeChanged(int i) {
            if (i == 0) {
                BgAudioManagerServiceNative bgAudioManagerServiceNative = BgAudioManagerServiceNative.this;
                int i2 = bgAudioManagerServiceNative.mCurrentPlayAudioId;
                if (i2 >= 0 && bgAudioManagerServiceNative.mIsRing) {
                    TTVideoAudio tTVideoAudio = bgAudioManagerServiceNative.mTtVideoAudio;
                    tTVideoAudio.isTelPhoneRequestPlay = true;
                    tTVideoAudio.telPhoneRequestPlayAudioId = i2;
                    tTVideoAudio.play(i2, null);
                }
                BgAudioManagerServiceNative.this.mIsRing = false;
                return;
            }
            BgAudioManagerServiceNative.this.mIsRing = true;
        }
    };
    public final TTVideoAudio mTtVideoAudio = new BackgroundAudio(null, new AudioManager.BgSendMsgStateListener() { // from class: com.tt.miniapp.audio.background.BgAudioManagerServiceNative.1
        @Override // com.tt.miniapp.audio.audiocontext.AudioManager.BgSendMsgStateListener
        public void onSendMsgState(int i, String str, Map<String, Object> map) {
            BgAudioManagerServiceNative.this.onEvent(i, str, map);
        }
    });

    public class GetProgressTask implements Runnable {
        public CallbackRunnable _d_p;

        public void stop() {
            BdpPool.cancelRunnable(this);
        }

        public void start() {
            BdpPool.cancelRunnable(this);
            BdpPool.runOnMain(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BgAudioManagerServiceNative.this.mCurrentBgAudioControlCell == null) {
                ThreadUtil.runOnUIThread(this, 1000L);
                return;
            }
            BgAudioManagerServiceNative bgAudioManagerServiceNative = BgAudioManagerServiceNative.this;
            AudioManager.AudioState audioState = bgAudioManagerServiceNative.mTtVideoAudio.getAudioState(bgAudioManagerServiceNative.mCurrentBgAudioControlCell.mAudioId, null);
            if (audioState != null) {
                long j = audioState.duration;
                if (j != 0) {
                    int i = (int) ((audioState.currentTime * 100) / j);
                    if (i > 100) {
                        i = 100;
                    }
                    BgAudioManagerServiceNative.this.mCurrentBgAudioControlCell.notifyProgressChange(i);
                    ThreadUtil.runOnUIThread(this, 1000L);
                    return;
                }
            }
            ThreadUtil.runOnUIThread(this, 1000L);
        }

        public GetProgressTask() {
        }
    }

    public class BgAudioControlCell {
        public final int mAudioId;
        public BgAudioCallExtra mBgAudioCallExtra;
        public BgAudioModel mBgAudioModel;
        public BgAudioPlayStateListener mBgAudioPlayStateListener;

        public String getMiniAppProcessName() {
            BgAudioCallExtra bgAudioCallExtra = this.mBgAudioCallExtra;
            if (bgAudioCallExtra != null) {
                return bgAudioCallExtra.callProcessName;
            }
            return null;
        }

        public void notifyProgressDied() {
            boolean z;
            if (BgAudioManagerServiceNative.this.mCurrentBgAudioControlCell == this) {
                BgAudioManagerServiceNative.this.mCurrentBgAudioControlCell = null;
                z = true;
            } else {
                z = false;
            }
            BgAudioPlayStateListener bgAudioPlayStateListener = this.mBgAudioPlayStateListener;
            if (bgAudioPlayStateListener != null) {
                bgAudioPlayStateListener.onBgPlayProcessDied(this.mBgAudioModel, z);
            }
            synchronized (BgAudioManagerServiceNative.class) {
                int size = BgAudioManagerServiceNative.this.mHostPlayStateListeners.size();
                for (int i = 0; i < size; i++) {
                    BgAudioManagerServiceNative.this.mHostPlayStateListeners.get(i).onBgPlayProcessDied(this.mBgAudioModel, z);
                }
            }
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{mAudioId: ");
            sb.append(this.mAudioId);
            sb.append(", mBgAudioCallExtra: ");
            sb.append(this.mBgAudioCallExtra);
            sb.append(", mBgAudioModel: ");
            sb.append(this.mBgAudioModel);
            sb.append(", mBgAudioPlayStateListener:");
            sb.append(this.mBgAudioPlayStateListener);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public void notifyProgressChange(int i) {
            BgAudioPlayStateListener bgAudioPlayStateListener = this.mBgAudioPlayStateListener;
            if (bgAudioPlayStateListener != null) {
                bgAudioPlayStateListener.onProgressChange(i, this.mBgAudioModel);
            }
            synchronized (BgAudioManagerServiceNative.class) {
                int size = BgAudioManagerServiceNative.this.mHostPlayStateListeners.size();
                for (int i2 = 0; i2 < size; i2++) {
                    BgAudioManagerServiceNative.this.mHostPlayStateListeners.get(i2).onProgressChange(i, this.mBgAudioModel);
                }
            }
        }

        public void updateBgAudioModel(BgAudioModel bgAudioModel) {
            this.mBgAudioModel = bgAudioModel;
            BgAudioManagerServiceNative.this.mCurrentBgAudioControlCell = this;
            BgAudioPlayStateListener bgAudioPlayStateListener = this.mBgAudioPlayStateListener;
            if (bgAudioPlayStateListener != null) {
                bgAudioPlayStateListener.onTriggerPlay(this.mBgAudioModel);
            }
            synchronized (BgAudioManagerServiceNative.class) {
                int size = BgAudioManagerServiceNative.this.mHostPlayStateListeners.size();
                for (int i = 0; i < size; i++) {
                    BgAudioManagerServiceNative.this.mHostPlayStateListeners.get(i).onTriggerPlay(this.mBgAudioModel);
                }
            }
        }

        public BgAudioControlCell(int i) {
            this.mAudioId = i;
        }

        public void notifyStateChange(String str, Map<String, Object> map) {
            boolean z;
            if (BgAudioManagerServiceNative.this.mCurrentBgAudioControlCell == this) {
                z = true;
            } else {
                z = false;
            }
            BgAudioPlayStateListener bgAudioPlayStateListener = this.mBgAudioPlayStateListener;
            if (bgAudioPlayStateListener != null) {
                bgAudioPlayStateListener.onPlayStateChange(str, this.mBgAudioModel, z, map);
            }
            synchronized (BgAudioManagerServiceNative.class) {
                int size = BgAudioManagerServiceNative.this.mHostPlayStateListeners.size();
                for (int i = 0; i < size; i++) {
                    BgAudioManagerServiceNative.this.mHostPlayStateListeners.get(i).onPlayStateChange(str, this.mBgAudioModel, z, map);
                }
            }
        }
    }

    public boolean stopCurrentBg() {
        if (this.mCurrentBgAudioControlCell == null) {
            return false;
        }
        stop(this.mCurrentBgAudioControlCell.mAudioId);
        return true;
    }

    public static BgAudioManagerServiceNative getInst() {
        if (sInstance == null) {
            synchronized (BgAudioManagerServiceNative.class) {
                sInstance = new BgAudioManagerServiceNative();
            }
        }
        return sInstance;
    }

    public boolean playNext() {
        if (this.mCurrentBgAudioControlCell == null) {
            BdpLogger.e("BgAudioManagerServiceNative", "playPrevious mCurrentBgAudioControlCell == null");
            return false;
        }
        BgAudioPlayStateListener bgAudioPlayStateListener = this.mCurrentBgAudioControlCell.mBgAudioPlayStateListener;
        if (bgAudioPlayStateListener == null) {
            return false;
        }
        bgAudioPlayStateListener.onPlayStateChange("next", null, true, null);
        return true;
    }

    public boolean playPrevious() {
        if (this.mCurrentBgAudioControlCell == null) {
            BdpLogger.e("BgAudioManagerServiceNative", "playPrevious mCurrentBgAudioControlCell == null");
            return false;
        }
        BgAudioPlayStateListener bgAudioPlayStateListener = this.mCurrentBgAudioControlCell.mBgAudioPlayStateListener;
        if (bgAudioPlayStateListener == null) {
            return false;
        }
        bgAudioPlayStateListener.onPlayStateChange("prev", null, true, null);
        return true;
    }

    public boolean switchCurrentBgPlayState() {
        if (this.mCurrentBgAudioControlCell == null) {
            return false;
        }
        int i = this.mCurrentBgAudioControlCell.mAudioId;
        if (this.mTtVideoAudio.isPlaying(i)) {
            pause(i);
            return true;
        }
        play(i);
        return true;
    }

    private void listenPhoneState() {
        if (!this.mListeningPhoneState.compareAndSet(false, true)) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("BgAudioManagerServiceNative", "isListeningPhoneState");
            }
        } else {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("BgAudioManagerServiceNative", "startListenPhoneState");
            }
            ThreadMethodProxy.start(ThreadUtil.getThread(new Runnable() { // from class: com.tt.miniapp.audio.background.BgAudioManagerServiceNative.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                    Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                    BgAudioManagerServiceNative.this.mAudioManager = (android.media.AudioManager) hostApplication.getSystemService("audio");
                    BdpDeviceService bdpDeviceService = (BdpDeviceService) BdpManager.getInst().getService(BdpDeviceService.class);
                    BgAudioManagerServiceNative bgAudioManagerServiceNative = BgAudioManagerServiceNative.this;
                    bdpDeviceService.addAudioModeChangedListener(bgAudioManagerServiceNative.mAudioManager, bgAudioManagerServiceNative.modeChangeListener);
                }
            }, "BgListenerPhoneState"));
        }
    }

    public BgAudioManagerServiceNative() {
        MiniAppLaunchInfoPool.getAppXProcessMonitor().addStatusListener(new ProcessStatusListener() { // from class: com.tt.miniapp.audio.background.BgAudioManagerServiceNative.2
            @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
            public void onAlive(ProcessMonitor processMonitor) {
            }

            @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
            public void onDied(List<String> list, ProcessMonitor processMonitor) {
                BgAudioManagerServiceNative.this.onProcessDied(processMonitor.processName);
            }
        });
    }

    public void play(int i) {
        this.mTtVideoAudio.play(i, null);
    }

    public void pause(int i) {
        this.mCurrentPlayAudioId = -1;
        this.mTtVideoAudio.pause(i, null);
    }

    public void registerHostPlayStateListener(BgAudioPlayStateListener bgAudioPlayStateListener) {
        if (bgAudioPlayStateListener == null) {
            return;
        }
        synchronized (BgAudioManagerServiceNative.class) {
            this.mHostPlayStateListeners.add(bgAudioPlayStateListener);
        }
    }

    public void setKeepAlive(boolean z) {
        this.mKeepAlive = z;
        if (!z) {
            this.mTtVideoAudio.isPlaying(this.mCurrentPlayAudioId);
        }
    }

    public void stop(int i) {
        this.mCurrentPlayAudioId = -1;
        this.mTtVideoAudio.stop(i, null);
    }

    public void unregisterHostPlayStateListener(BgAudioPlayStateListener bgAudioPlayStateListener) {
        if (bgAudioPlayStateListener == null) {
            return;
        }
        synchronized (BgAudioManagerServiceNative.class) {
            this.mHostPlayStateListeners.remove(bgAudioPlayStateListener);
        }
    }

    private synchronized BgAudioControlCell getMiniAppProcessBgAudioModel(int i) {
        BgAudioControlCell bgAudioControlCell = this.mMiniAppProcessBgAudios.get(i);
        if (bgAudioControlCell != null) {
            return bgAudioControlCell;
        }
        BgAudioControlCell bgAudioControlCell2 = new BgAudioControlCell(i);
        this.mMiniAppProcessBgAudios.put(i, bgAudioControlCell2);
        return bgAudioControlCell2;
    }

    public boolean needKeepAlive(int i) {
        String miniAppProcessName = getMiniAppProcessBgAudioModel(i).getMiniAppProcessName();
        if (miniAppProcessName == null) {
            return false;
        }
        return TextUtils.equals(this.mPlayingBgAudioProcessName, miniAppProcessName);
    }

    public BgAudioState getAudioState(int i) {
        AudioManager.AudioState audioState = this.mTtVideoAudio.getAudioState(i, null);
        if (audioState == null) {
            BdpLogger.e("BgAudioManagerServiceNative", "getAudioState fail, audioState is null");
            return null;
        }
        BgAudioState bgAudioState = new BgAudioState();
        bgAudioState.duration = (int) audioState.duration;
        bgAudioState.currentTime = (int) audioState.currentTime;
        bgAudioState.paused = audioState.paused;
        bgAudioState.buffered = audioState.buffered;
        bgAudioState.volume = Math.round(audioState.volume);
        return bgAudioState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 31) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0043, code lost:
    
        ((com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService) com.bytedance.bdp.bdpbase.manager.BdpManager.getInst().getService(com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService.class)).removeOnModeChangedListener(r8.mAudioManager, r8.modeChangeListener);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0056, code lost:
    
        r8.mTtVideoAudio.releaseBgAudio(r4.mAudioId);
        r4.notifyProgressDied();
        r8.mMiniAppProcessBgAudios.removeAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002e, code lost:
    
        if (com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        com.bytedance.bdp.appbase.base.log.BdpLogger.d("BgAudioManagerServiceNative", "onBgPlayProcessDied processName:", r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void onProcessDied(java.lang.String r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            java.lang.String r2 = "BgAudioManagerServiceNative"
            r7 = 2
            java.lang.Object[] r1 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = "onProcessDied processName:"
            r6 = 0
            r1[r6] = r0     // Catch: java.lang.Throwable -> L6b
            r5 = 1
            r1[r5] = r9     // Catch: java.lang.Throwable -> L6b
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)     // Catch: java.lang.Throwable -> L6b
            android.util.SparseArray<com.tt.miniapp.audio.background.BgAudioManagerServiceNative$BgAudioControlCell> r0 = r8.mMiniAppProcessBgAudios     // Catch: java.lang.Throwable -> L6b
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L6b
            r3 = 0
        L18:
            if (r3 >= r1) goto L69
            android.util.SparseArray<com.tt.miniapp.audio.background.BgAudioManagerServiceNative$BgAudioControlCell> r0 = r8.mMiniAppProcessBgAudios     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r4 = r0.valueAt(r3)     // Catch: java.lang.Throwable -> L6b
            com.tt.miniapp.audio.background.BgAudioManagerServiceNative$BgAudioControlCell r4 = (com.tt.miniapp.audio.background.BgAudioManagerServiceNative.BgAudioControlCell) r4     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = r4.getMiniAppProcessName()     // Catch: java.lang.Throwable -> L6b
            boolean r0 = android.text.TextUtils.equals(r0, r9)     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L66
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L3d
            java.lang.String r2 = "BgAudioManagerServiceNative"
            java.lang.Object[] r1 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = "onBgPlayProcessDied processName:"
            r1[r6] = r0     // Catch: java.lang.Throwable -> L6b
            r1[r5] = r9     // Catch: java.lang.Throwable -> L6b
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r2, r1)     // Catch: java.lang.Throwable -> L6b
        L3d:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L6b
            r0 = 31
            if (r1 < r0) goto L56
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()     // Catch: java.lang.Throwable -> L6b
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService> r0 = com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r2 = r1.getService(r0)     // Catch: java.lang.Throwable -> L6b
            com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService r2 = (com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService) r2     // Catch: java.lang.Throwable -> L6b
            android.media.AudioManager r1 = r8.mAudioManager     // Catch: java.lang.Throwable -> L6b
            com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService$AudioModeChangedListener r0 = r8.modeChangeListener     // Catch: java.lang.Throwable -> L6b
            r2.removeOnModeChangedListener(r1, r0)     // Catch: java.lang.Throwable -> L6b
        L56:
            com.tt.miniapp.audio.audiocontext.TTVideoAudio r1 = r8.mTtVideoAudio     // Catch: java.lang.Throwable -> L6b
            int r0 = r4.mAudioId     // Catch: java.lang.Throwable -> L6b
            r1.releaseBgAudio(r0)     // Catch: java.lang.Throwable -> L6b
            r4.notifyProgressDied()     // Catch: java.lang.Throwable -> L6b
            android.util.SparseArray<com.tt.miniapp.audio.background.BgAudioManagerServiceNative$BgAudioControlCell> r0 = r8.mMiniAppProcessBgAudios     // Catch: java.lang.Throwable -> L6b
            r0.removeAt(r3)     // Catch: java.lang.Throwable -> L6b
            goto L69
        L66:
            int r3 = r3 + 1
            goto L18
        L69:
            monitor-exit(r8)
            return
        L6b:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.audio.background.BgAudioManagerServiceNative.onProcessDied(java.lang.String):void");
    }

    public void seek(int i, int i2) {
        this.mTtVideoAudio.seek(i, i2, null);
    }

    public synchronized int obtainManager(int i, BgAudioCallExtra bgAudioCallExtra) {
        listenPhoneState();
        if (this.mTtVideoAudio.containAudioId(i)) {
            return i;
        }
        int iIncrementAndGet = this.mId.incrementAndGet();
        getMiniAppProcessBgAudioModel(iIncrementAndGet).mBgAudioCallExtra = bgAudioCallExtra;
        return iIncrementAndGet;
    }

    public void register(int i, BgAudioPlayStateListener bgAudioPlayStateListener) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BgAudioManagerServiceNative", "register id:", Integer.valueOf(i), "listener:", bgAudioPlayStateListener);
        }
        getMiniAppProcessBgAudioModel(i).mBgAudioPlayStateListener = bgAudioPlayStateListener;
    }

    public void setAudioModel(int i, BgAudioModel bgAudioModel) {
        BdpLogger.i("BgAudioManagerServiceNative", "setAudioModel model:", bgAudioModel);
        if (bgAudioModel == null) {
            BdpLogger.e("BgAudioManagerServiceNative", "audioId:", Integer.valueOf(i), "model is null");
            return;
        }
        getMiniAppProcessBgAudioModel(i).updateBgAudioModel(bgAudioModel);
        try {
            this.mTtVideoAudio.setAudioState((AudioStateModule) new BackgroundAudioStateModule(i, bgAudioModel), (AudioManager.TaskListener) null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga2", "seaumod", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BgAudioManagerServiceNative", e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0028 A[Catch: all -> 0x0077, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x0025, B:5:0x0028, B:7:0x002c, B:8:0x002f, B:9:0x0034, B:10:0x0038, B:13:0x0041, B:15:0x0049, B:16:0x0059, B:19:0x0062, B:22:0x006c), top: B:30:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void onEvent(int r5, java.lang.String r6, java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r3 = "BgAudioManagerServiceNative"
            r0 = 4
            java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "onEvent state:"
            r0 = 0
            r2[r0] = r1     // Catch: java.lang.Throwable -> L77
            r0 = 1
            r2[r0] = r6     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "audioId:"
            r0 = 2
            r2[r0] = r1     // Catch: java.lang.Throwable -> L77
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L77
            r0 = 3
            r2[r0] = r1     // Catch: java.lang.Throwable -> L77
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r2)     // Catch: java.lang.Throwable -> L77
            com.tt.miniapp.audio.background.BgAudioManagerServiceNative$BgAudioControlCell r1 = r4.getMiniAppProcessBgAudioModel(r5)     // Catch: java.lang.Throwable -> L77
            int r0 = r6.hashCode()     // Catch: java.lang.Throwable -> L77
            switch(r0) {
                case -906224361: goto L38;
                case 3443508: goto L41;
                case 550609668: goto L59;
                case 1116313165: goto L62;
                case 1971820138: goto L6c;
                default: goto L28;
            }     // Catch: java.lang.Throwable -> L77
        L28:
            boolean r0 = r4.mKeepAlive     // Catch: java.lang.Throwable -> L77
            if (r0 != 0) goto L2f
            r0 = 0
            r4.mPlayingBgAudioProcessName = r0     // Catch: java.lang.Throwable -> L77
        L2f:
            com.tt.miniapp.audio.background.BgAudioManagerServiceNative$GetProgressTask r0 = r4.mGetProgressTask     // Catch: java.lang.Throwable -> L77
            r0.stop()     // Catch: java.lang.Throwable -> L77
        L34:
            r1.notifyStateChange(r6, r7)     // Catch: java.lang.Throwable -> L77
            goto L75
        L38:
            java.lang.String r0 = "seeked"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L28
            goto L34
        L41:
            java.lang.String r0 = "play"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L28
            r4.mCurrentPlayAudioId = r5     // Catch: java.lang.Throwable -> L77
            r4.mCurrentBgAudioControlCell = r1     // Catch: java.lang.Throwable -> L77
            java.lang.String r0 = r1.getMiniAppProcessName()     // Catch: java.lang.Throwable -> L77
            r4.mPlayingBgAudioProcessName = r0     // Catch: java.lang.Throwable -> L77
            com.tt.miniapp.audio.background.BgAudioManagerServiceNative$GetProgressTask r0 = r4.mGetProgressTask     // Catch: java.lang.Throwable -> L77
            r0.start()     // Catch: java.lang.Throwable -> L77
            goto L34
        L59:
            java.lang.String r0 = "canplay"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L28
            goto L34
        L62:
            java.lang.String r0 = "waiting"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L28
            goto L34
        L6c:
            java.lang.String r0 = "seeking"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L28
            goto L34
        L75:
            monitor-exit(r4)
            return
        L77:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.audio.background.BgAudioManagerServiceNative.onEvent(int, java.lang.String, java.util.Map):void");
    }

    public void openCurrentBgPlayMiniApp(String str, String str2, String str3) {
        boolean z;
        String str4;
        String strOptString;
        SchemaInfo.Host host;
        JSONObject jSONObject;
        String str5 = str3;
        String str6 = str;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BgAudioManagerServiceNative", "openCurrentBgPlayMiniApp");
        }
        if (this.mCurrentBgAudioControlCell == null) {
            BdpLogger.e("BgAudioManagerServiceNative", "mCurrentBgAudioControlCell == null");
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (this.mCurrentBgAudioControlCell.mBgAudioCallExtra != null) {
            str4 = this.mCurrentBgAudioControlCell.mBgAudioCallExtra.callAppId;
            z = this.mCurrentBgAudioControlCell.mBgAudioCallExtra.isGame;
        } else {
            z = false;
            str4 = null;
        }
        if (TextUtils.isEmpty(str4)) {
            BdpLogger.e("BgAudioManagerServiceNative", "TextUtils.isEmpty(appId) mCurrentBgAudioControlCell:", this.mCurrentBgAudioControlCell);
            return;
        }
        if (this.mCurrentBgAudioControlCell.mBgAudioModel != null && (jSONObject = this.mCurrentBgAudioControlCell.mBgAudioModel.mAudioPage) != null) {
            strOptString = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            try {
                jSONObject2 = new JSONObject(jSONObject.optString("query"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga2", "opcubgplmiapp", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("BgAudioManagerServiceNative", "openCurrentBgPlayMiniApp", e);
            }
        } else {
            strOptString = null;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(str4);
        if (z) {
            host = SchemaInfo.Host.MICROGAME;
        } else {
            host = SchemaInfo.Host.MICROAPP;
        }
        builder.host(host);
        String str7 = "";
        if (TextUtils.isEmpty(str6)) {
            str6 = "";
        }
        builder.scene(str6);
        if (TextUtils.isEmpty(str5)) {
            str5 = "";
        }
        builder.bdpLogLocation(str5);
        if (!TextUtils.isEmpty(str2)) {
            str7 = str2;
        }
        builder.bdpLogLaunchFrom(str7);
        if (!TextUtils.isEmpty(strOptString)) {
            if (!z) {
                builder.startPageAndQuery(strOptString, jSONObject2);
            } else {
                builder.startPage(strOptString);
                builder.query(jSONObject2);
            }
        }
        String schema = builder.build().toSchema();
        if (TextUtils.isEmpty(schema)) {
            return;
        }
        ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(schema, null, null);
    }
}
