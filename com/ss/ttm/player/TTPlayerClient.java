package com.ss.ttm.player;

import X.AbstractC1783130wOS;
import X.C0IMC;
import X.C0IQJ;
import X.C1783120wOR;
import X.C1A16;
import X.C444110HMw;
import X.C469290ILs;
import X.InterfaceC2355401H1z;
import X.SurfaceHolderCallbackC2355381H1x;
import Y.ACallableS422S0100000_35;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.ImageReader;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.PowerManager;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes48.dex */
public class TTPlayerClient extends MediaPlayerClient implements Handler.Callback, InterfaceC2355401H1z {
    public static final String TAG = "TTPlayerClient";
    public String mBufferingInfo;
    public SurfaceHolderCallbackC2355381H1x mCallback;
    public int mCodecAndSurfaceReuse;
    public HashMap<Integer, Integer> mConfigParams;
    public boolean mConnectedCpu;
    public Context mContext;
    public int mCrashType;
    public final StringBuilder mCrashedInfo;
    public int mDisablePlayerStayAwake;
    public int mErrorCode;
    public Handler mHandler;
    public int mIgnoreSurfaceCreated;
    public MediaPlayer.OnLogListener mLogListener;
    public int mMediaCodecStopTimeOutMs;
    public MediaPlayer.OnBufferingUpdateListener mOnBufferingUpdateListener;
    public MediaPlayer.OnCompletionListener mOnCompletionListener;
    public MediaPlayer.OnErrorListener mOnErrorListener;
    public MediaPlayer.OnExternInfoListener mOnExternInfoListener;
    public MediaPlayer.OnInfoListener mOnInfoListener;
    public MediaPlayer.OnPreparedListener mOnPreparedListener;
    public MediaPlayer.onSARChangedListener mOnSARChangedListener;
    public MediaPlayer.OnSeekCompleteListener mOnSeekCompleteListener;
    public MediaPlayer.OnVideoSizeChangedListener mOnVideoSizeChangedListener;
    public AbstractC1783130wOS mPlayer;
    public final ReentrantReadWriteLock.ReadLock mReadLock;
    public final ReentrantReadWriteLock mReadWritedLock;
    public volatile boolean mRealsedSurface;
    public int mRtcPlay;
    public boolean mScreenOnWhilePlaying;
    public boolean mStayAwake;
    public SurfaceHolder mSurfaceHolder;
    public String mUri;
    public String mVoiceInfo;
    public PowerManager.WakeLock mWakeLock;
    public MediaPlayer mWrapper;
    public final ReentrantReadWriteLock.WriteLock mWriteLock;
    public boolean mSeekComplete = true;
    public LinkedList<String> mLogInfo = new LinkedList<>();
    public int mPlayLifeId = -1;
    public final ReentrantLock mReentrantLock = new ReentrantLock();
    public final ReentrantLock mReentrantLockInRtc = new ReentrantLock();

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getSelectedTrack(int i) {
        if (i == 2) {
            return 1;
        }
        if (i == 1) {
            return 0;
        }
        return i == 4 ? 2 : -1;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_ttm_player_TTPlayerClient_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // X.InterfaceC2355401H1z
    public void onSurfaceChanged(SurfaceHolder surfaceHolder) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public String getDataSource() {
        return this.mUri;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void prepare() {
        prepareAsync();
    }

    static {
        TTVersion.LIZ();
    }

    public boolean isValid() {
        AbstractC1783130wOS abstractC1783130wOS = this.mPlayer;
        if (abstractC1783130wOS == null || ((C1783120wOR) abstractC1783130wOS).LIZIZ == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getCurrentPosition() {
        this.mReadLock.lock();
        try {
            int iLIZIZ = 0;
            if (isValid()) {
                iLIZIZ = this.mPlayer.LIZIZ(2, 0);
            }
            return iLIZIZ;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getDuration() {
        this.mReadLock.lock();
        try {
            int iLIZIZ = 0;
            if (isValid()) {
                iLIZIZ = this.mPlayer.LIZIZ(1, 0);
            }
            return iLIZIZ;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getType() {
        int i;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.getClass();
                i = 1;
            } else {
                i = 0;
            }
            return i;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getVideoHeight() {
        this.mReadLock.lock();
        try {
            int iLIZIZ = 0;
            if (isValid()) {
                iLIZIZ = this.mPlayer.LIZIZ(4, 0);
            }
            return iLIZIZ;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getVideoWidth() {
        this.mReadLock.lock();
        try {
            int iLIZIZ = 0;
            if (isValid()) {
                iLIZIZ = this.mPlayer.LIZIZ(3, 0);
            }
            return iLIZIZ;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void updateSurfaceScreenOn() {
        boolean z;
        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
        if (surfaceHolder != null && this.mDisablePlayerStayAwake == 0) {
            if (this.mScreenOnWhilePlaying && this.mStayAwake) {
                z = true;
            } else {
                z = false;
            }
            surfaceHolder.setKeepScreenOn(z);
        }
    }

    public void close() {
        this.mRealsedSurface = true;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LIZ();
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public MediaPlayer.TrackInfo[] getTrackInfo() {
        MediaPlayer.TrackInfo[] trackInfoArrLJIIIZ;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                trackInfoArrLJIIIZ = ((C1783120wOR) this.mPlayer).LIZIZ.LJIIIZ();
            } else {
                trackInfoArrLJIIIZ = null;
            }
            return trackInfoArrLJIIIZ;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getVideoType() {
        this.mReadLock.lock();
        try {
            int iLIZIZ = 0;
            if (isValid()) {
                iLIZIZ = this.mPlayer.LIZIZ(11, 0);
            }
            return iLIZIZ;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public boolean isLooping() {
        this.mReadLock.lock();
        try {
            boolean z = false;
            if (isValid()) {
                if (this.mPlayer.LIZIZ(5, 0) == 1) {
                    z = true;
                }
            }
            return z;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public boolean isMute() {
        this.mReadLock.lock();
        try {
            boolean z = false;
            if (isValid()) {
                if (this.mPlayer.LIZIZ(12, 0) == 1) {
                    z = true;
                }
            }
            return z;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public boolean isPlaying() {
        this.mReadLock.lock();
        try {
            boolean z = false;
            if (isValid()) {
                if (this.mPlayer.LIZIZ(6, 0) == 1) {
                    z = true;
                }
            }
            return z;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void pause() {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIIJJI();
            }
            this.mReadLock.unlock();
            stayAwake(false);
        } catch (Throwable th) {
            this.mReadLock.unlock();
            throw th;
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void preDemux() {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIIL();
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void prepareAsync() {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mErrorCode = 0;
                this.mLogInfo.clear();
                if (this.mRealsedSurface) {
                    this.mPlayer.LJFF(this.mSurfaceHolder.getSurface(), 0);
                    this.mRealsedSurface = false;
                }
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIILIIL();
                updateLifeId();
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void prevClose() {
        this.mRealsedSurface = true;
        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.mCallback);
        }
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIILJJIL();
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void releaseAsync() {
        this.mRealsedSurface = true;
        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.mCallback);
        }
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIILJJIL();
            }
            this.mReadLock.unlock();
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.1H1y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.release();
                }
            }));
        } catch (Throwable th) {
            this.mReadLock.unlock();
            throw th;
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setupMediaCodec() {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJJJJIZL();
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void start() {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJJJJJ();
                updateLifeId();
                this.mRtcPlay = this.mPlayer.LIZIZ(800, 0);
            }
            this.mReadLock.unlock();
            stayAwake(true);
        } catch (Throwable th) {
            this.mReadLock.unlock();
            throw th;
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void release() {
        String playerErrorInfo;
        stayAwake(false);
        updateSurfaceScreenOn();
        this.mWriteLock.lock();
        try {
            AbstractC1783130wOS abstractC1783130wOS = this.mPlayer;
            this.mPlayer = null;
            this.mPlayLifeId = -1;
            if (abstractC1783130wOS != null) {
                C1783120wOR c1783120wOR = (C1783120wOR) abstractC1783130wOS;
                C469290ILs c469290ILs = c1783120wOR.LJ;
                if (c469290ILs != null) {
                    c469290ILs.LIZ();
                    c1783120wOR.LJ = null;
                }
                TTPlayer tTPlayer = c1783120wOR.LIZIZ;
                c1783120wOR.LIZIZ = null;
                tTPlayer.LJIILL();
            }
            SurfaceHolder surfaceHolder = this.mSurfaceHolder;
            if (surfaceHolder != null) {
                surfaceHolder.removeCallback(this.mCallback);
                this.mSurfaceHolder = null;
                this.mRealsedSurface = true;
            }
            Handler handler = this.mHandler;
            if (handler != null) {
                QmiHandler.removeCallbacksAndMessages2(handler, null);
                this.mHandler = null;
            }
            if (this.mLogListener != null && (playerErrorInfo = getPlayerErrorInfo()) != null && !playerErrorInfo.isEmpty()) {
                this.mLogListener.onLogInfo(this.mWrapper, playerErrorInfo);
            }
            this.mContext = null;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void reset() {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIILLIIL();
                SurfaceHolder surfaceHolder = this.mSurfaceHolder;
                if (surfaceHolder != null && this.mCodecAndSurfaceReuse == 0) {
                    this.mPlayer.LJFF(surfaceHolder.getSurface(), 0);
                }
                QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
                this.mErrorCode = 0;
                this.mLogInfo.clear();
                updateLifeId();
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void stop() {
        SurfaceHolder surfaceHolder;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                if (this.mConnectedCpu && this.mCodecAndSurfaceReuse == 1 && (surfaceHolder = this.mSurfaceHolder) != null) {
                    surfaceHolder.removeCallback(this.mCallback);
                    this.mSurfaceHolder = null;
                    this.mPlayer.LJFF(null, 0);
                    this.mConnectedCpu = false;
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("testlog: mConnected Cpu ");
                    sb.append(this.mConnectedCpu);
                    C0IQJ.LIZLLL(this, str, StringBuilderCache.release(sb));
                }
                ((C1783120wOR) this.mPlayer).LIZIZ.LJJJJJL();
            }
            this.mReadLock.unlock();
            stayAwake(false);
        } catch (Throwable th) {
            this.mReadLock.unlock();
            throw th;
        }
    }

    public void updateLifeId() {
        try {
            this.mReentrantLock.lock();
            this.mPlayLifeId = ((C1783120wOR) this.mPlayer).LIZIZ.LJ(35, -1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset.mPlayLifeId");
            sb.append(this.mPlayLifeId);
            StringBuilderCache.release(sb);
        } finally {
            if (this.mReentrantLock.isLocked()) {
                this.mReentrantLock.unlock();
            }
        }
    }

    private String getPlayerErrorInfo() {
        try {
            StringBuilder sb = new StringBuilder();
            LinkedList<String> linkedList = this.mLogInfo;
            if ((linkedList != null && linkedList.size() > 0) || this.mBufferingInfo != null || this.mVoiceInfo != null) {
                Context context = this.mContext;
                if (C444110HMw.LIZ == null) {
                    StringBuilder sb2 = new StringBuilder();
                    C444110HMw.LIZ = sb2;
                    C444110HMw.LIZ(context, sb2);
                }
                sb.append((CharSequence) C444110HMw.LIZ);
                sb.append("\r\n");
                sb.append("error");
                sb.append(Constants.COLON_SEPARATOR);
                sb.append("play error");
                Iterator<String> it = this.mLogInfo.iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append("\n");
                }
                String str = this.mBufferingInfo;
                if (str != null) {
                    sb.append(str);
                    sb.append("\n");
                    this.mBufferingInfo = null;
                }
                String str2 = this.mVoiceInfo;
                if (str2 != null) {
                    sb.append(str2);
                    sb.append("\n");
                    this.mVoiceInfo = null;
                }
            }
            return sb.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TTPlayerClient", "getPlayerErrorInfo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        r7 = X.C444210HNg.LIZ(r8, r3, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (r7 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        r1 = new java.io.File(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (r1.exists() == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        r10.mCrashType = 1;
        com.ss.ttm.player.TTPlayerConfiger.getValue(5, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        return r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String getPlayerCrashedInfo() {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.TTPlayerClient.getPlayerCrashedInfo():java.lang.String");
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnLogListener(MediaPlayer.OnLogListener onLogListener) {
        this.mLogListener = onLogListener;
    }

    public static long getDemuxerFactory(int i) {
        return TTPlayer.LIZJ(i);
    }

    private void sendSeekCompleted(int i) {
        MediaPlayer.OnSeekCompleteListener onSeekCompleteListener;
        if (!this.mSeekComplete && (onSeekCompleteListener = this.mOnSeekCompleteListener) != null) {
            this.mSeekComplete = true;
            if (i >= this.mPlayLifeId) {
                onSeekCompleteListener.onSeekComplete(this.mWrapper);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void deselectTrack(int i) {
        this.mReadLock.lock();
        AbstractC1783130wOS abstractC1783130wOS = this.mPlayer;
        if (abstractC1783130wOS != null) {
            if (i == 0) {
                abstractC1783130wOS.LIZJ(261, 1);
            } else {
                abstractC1783130wOS.LIZJ(65, i << 8);
            }
        }
        this.mReadLock.unlock();
    }

    public void onCrashedInfo(String str) {
        if (this.mCrashedInfo.length() < 1024) {
            StringBuilder sb = this.mCrashedInfo;
            sb.append(str);
            sb.append("\n");
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void selectTrack(int i) {
        this.mReadLock.lock();
        AbstractC1783130wOS abstractC1783130wOS = this.mPlayer;
        if (abstractC1783130wOS != null && i == 0) {
            abstractC1783130wOS.LIZJ(261, 0);
        }
        this.mReadLock.unlock();
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setFrameMetadataListener(FrameMetadataListener frameMetadataListener) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LIZJ = frameMetadataListener;
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setPanoVideoControlModel(int i) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LIZJ(11, i);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setScreenOnWhilePlaying(boolean z) {
        if (this.mScreenOnWhilePlaying != z) {
            if (z && this.mSurfaceHolder == null) {
                C0IQJ.LIZLLL(this, TAG, "setScreenOnWhilePlaying(true) is ineffective without a SurfaceHolder");
            }
            this.mScreenOnWhilePlaying = z;
            updateSurfaceScreenOn();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setStrategyParamsTransport(StrategyParamsTransport strategyParamsTransport) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJ = strategyParamsTransport;
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setSurface(Surface surface) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LJFF(surface, 0);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    private void sendCompletioned(int i) {
        try {
            this.mReentrantLock.lock();
            MediaPlayer.OnCompletionListener onCompletionListener = this.mOnCompletionListener;
            if (onCompletionListener != null && i >= this.mPlayLifeId) {
                onCompletionListener.onCompletion(this.mWrapper);
            }
        } finally {
            if (this.mReentrantLock.isLocked()) {
                this.mReentrantLock.unlock();
            }
        }
    }

    private void stayAwake(boolean z) {
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null) {
            if (z) {
                if (!wakeLock.isHeld()) {
                    this.mWakeLock.acquire();
                }
            } else if (this.mWakeLock.isHeld()) {
                this.mWakeLock.release();
            }
        }
        this.mStayAwake = z;
        updateSurfaceScreenOn();
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public Object getObjectOption(int i) {
        Object objLJI;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                objLJI = ((C1783120wOR) this.mPlayer).LIZIZ.LJI(i);
            } else {
                objLJI = null;
            }
            return objLJI;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public String getStringOption(int i) {
        if (i == 5001) {
            return getPlayerCrashedInfo();
        }
        String strLJII = null;
        if (i == 5002) {
            LinkedList<String> linkedList = this.mLogInfo;
            if (linkedList == null || linkedList.size() == 0) {
                return null;
            }
            return getPlayerErrorInfo();
        }
        this.mReadLock.lock();
        try {
            if (isValid()) {
                strLJII = ((C1783120wOR) this.mPlayer).LIZIZ.LJII(i);
            }
            return strLJII;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public String getSubtitleContent(int i) {
        String strLJIIIIZZ;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                strLJIIIIZZ = ((C1783120wOR) this.mPlayer).LIZIZ.LJIIIIZZ(i);
            } else {
                strLJIIIIZZ = null;
            }
            return strLJIIIIZZ;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void seekTo(int i) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mSeekComplete = false;
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIJ(i);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setABRStrategy(ABRStrategy aBRStrategy) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIJJ(aBRStrategy);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setAIBarrageInfo(MaskInfo maskInfo) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIJJLI(maskInfo);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setAudioProcessor(AudioProcessor audioProcessor) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIL(audioProcessor);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDataSource(IMediaDataSource iMediaDataSource) {
        if (iMediaDataSource != null) {
            this.mReadLock.lock();
            try {
                if (isValid()) {
                    ((C1783120wOR) this.mPlayer).LIZIZ.LJJ(iMediaDataSource);
                }
                return;
            } finally {
                this.mReadLock.unlock();
            }
        }
        throw new IllegalArgumentException("null mediadatasource pointer.");
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setIsMute(boolean z) {
        int i;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                AbstractC1783130wOS abstractC1783130wOS = this.mPlayer;
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                abstractC1783130wOS.LIZJ(12, i);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setLoadControl(LoadControl loadControl) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJJIJ(loadControl);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setLooping(boolean z) {
        int i;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                AbstractC1783130wOS abstractC1783130wOS = this.mPlayer;
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                ((C1783120wOR) abstractC1783130wOS).LIZIZ.LJJIJIL(i);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setMaskInfo(MaskInfo maskInfo) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJJIJL(maskInfo);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setMediaTransport(MediaTransport mediaTransport) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJJIJLIJ(mediaTransport);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnBufferingUpdateListener(MediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener) {
        this.mOnBufferingUpdateListener = onBufferingUpdateListener;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LIZLLL(3L);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        this.mOnCompletionListener = onCompletionListener;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LIZLLL(13L);
                this.mPlayer.LIZLLL(111L);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        this.mOnErrorListener = onErrorListener;
        long[] jArr = {0, 45};
        this.mReadLock.lock();
        try {
            if (isValid()) {
                int i = 0;
                do {
                    this.mPlayer.LIZLLL(jArr[i]);
                    i++;
                } while (i < 2);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        this.mOnPreparedListener = onPreparedListener;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LIZLLL(2L);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnSARChangedListener(MediaPlayer.onSARChangedListener onsarchangedlistener) {
        this.mOnSARChangedListener = onsarchangedlistener;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LIZLLL(23L);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnSeekCompleteListener(MediaPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        this.mOnSeekCompleteListener = onSeekCompleteListener;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LIZLLL(12L);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnVideoSizeChangedListener(MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        this.mOnVideoSizeChangedListener = onVideoSizeChangedListener;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LIZLLL(6L);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setPlaybackParams(PlaybackParams playbackParams) {
        this.mReadLock.lock();
        try {
            if (isValid() && playbackParams != null && playbackParams.getSpeed() != -1.0f) {
                AbstractC1783130wOS abstractC1783130wOS = this.mPlayer;
                ((C1783120wOR) abstractC1783130wOS).LIZIZ.LJJII(60, playbackParams.getSpeed());
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setSubInfo(SubInfo subInfo) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJJJI(subInfo);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setWindowClient(C0IMC c0imc) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).getClass();
                if (c0imc instanceof TTWindowClient) {
                    ((TTWindowClient) c0imc).getClass();
                    throw null;
                }
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void takeScreenshot(MediaPlayer.OnScreenshotListener onScreenshotListener) {
        if (this.mPlayer != null && onScreenshotListener != null) {
            this.mReadLock.lock();
            try {
                if (isValid()) {
                    this.mPlayer.LIZLLL(15L);
                    AbstractC1783130wOS abstractC1783130wOS = this.mPlayer;
                    ((C1783120wOR) abstractC1783130wOS).LIZIZ.LIZLLL = onScreenshotListener;
                    ((C1783120wOR) abstractC1783130wOS).LIZIZ.LJJJJLI();
                }
            } finally {
                this.mReadLock.unlock();
            }
        }
    }

    public boolean com_ss_ttm_player_TTPlayerClient_fork_by_async_handleMessage(Message message) {
        String str;
        if (message.what != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleMessage send message prev.thread id:");
            sb.append(ThreadMethodProxy.currentThread().getId());
            StringBuilderCache.release(sb);
        }
        int i = message.arg2;
        int i2 = message.what;
        int i3 = message.arg1;
        Object obj = message.obj;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        handleNotify(i, i2, i3, str);
        if (message.what != 3) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleMessage send message after.thread id:");
            sb2.append(ThreadMethodProxy.currentThread().getId());
            StringBuilderCache.release(sb2);
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC2355401H1z
    public void onSurfaceCreated(SurfaceHolder surfaceHolder) {
        this.mSurfaceHolder = surfaceHolder;
        if (this.mRealsedSurface || this.mIgnoreSurfaceCreated == 1) {
            return;
        }
        this.mReadLock.lock();
        try {
            if (isValid()) {
                SurfaceHolder surfaceHolder2 = this.mSurfaceHolder;
                if (surfaceHolder != surfaceHolder2) {
                    if (surfaceHolder2 != null) {
                        surfaceHolder2.removeCallback(this.mCallback);
                    }
                    this.mSurfaceHolder = surfaceHolder;
                    if (surfaceHolder != null) {
                        android_view_SurfaceHolder_fork_by_transmit_addCallback(surfaceHolder, this.mCallback);
                    }
                }
                this.mPlayer.LJFF(surfaceHolder.getSurface(), 0);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // X.InterfaceC2355401H1z
    public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) throws ExecutionException, InterruptedException, TimeoutException {
        Future futureSubmit;
        if (this.mRealsedSurface) {
            return;
        }
        if (this.mMediaCodecStopTimeOutMs > 0) {
            ACallableS422S0100000_35 aCallableS422S0100000_35 = new ACallableS422S0100000_35(this, 16);
            synchronized (C1A16.class) {
                futureSubmit = C1A16.LIZIZ().submit(aCallableS422S0100000_35);
            }
            try {
                futureSubmit.get(this.mMediaCodecStopTimeOutMs, TimeUnit.MILLISECONDS);
                return;
            } catch (InterruptedException | ExecutionException | TimeoutException e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TTPlayerClient", "onSurfaceDestroyed", "java/lang/InterruptedException", ProfileManager.VERSION);
                C0IQJ.LIZ(this, TAG, "set surface time out");
                return;
            }
        }
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LJFF(null, 0);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDataSource(String str) {
        if (str.toLowerCase(Locale.US).indexOf("://") <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(str);
            this.mUri = StringBuilderCache.release(sb);
        } else {
            this.mUri = str;
        }
        this.mReadLock.lock();
        try {
            if (isValid()) {
                AbstractC1783130wOS abstractC1783130wOS = this.mPlayer;
                ((C1783120wOR) abstractC1783130wOS).LIZIZ.LJJI(this.mUri);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDisplay(SurfaceHolder surfaceHolder) {
        Surface surface;
        SurfaceHolder surfaceHolder2;
        if (this.mCodecAndSurfaceReuse != 0 && (surfaceHolder2 = this.mSurfaceHolder) == surfaceHolder && surfaceHolder2 != null) {
            return;
        }
        SurfaceHolder surfaceHolder3 = this.mSurfaceHolder;
        if (surfaceHolder3 != null) {
            surfaceHolder3.removeCallback(this.mCallback);
        }
        this.mSurfaceHolder = surfaceHolder;
        if (surfaceHolder != null) {
            android_view_SurfaceHolder_fork_by_transmit_addCallback(surfaceHolder, this.mCallback);
            surface = this.mSurfaceHolder.getSurface();
        } else {
            surface = null;
        }
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LJFF(surface, 0);
            }
            this.mReadLock.unlock();
            updateSurfaceScreenOn();
        } catch (Throwable th) {
            this.mReadLock.unlock();
            throw th;
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnExternInfoListener(MediaPlayer.OnExternInfoListener onExternInfoListener) {
        this.mOnExternInfoListener = onExternInfoListener;
        long[] jArr = {63, 59, 19, 33, 40, 43, 44, 68, 85, 87, 90};
        this.mReadLock.lock();
        try {
            if (isValid()) {
                int i = 0;
                do {
                    this.mPlayer.LIZLLL(jArr[i]);
                    i++;
                } while (i < 11);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        this.mOnInfoListener = onInfoListener;
        long[] jArr = {1, 4, 5, 7, 8, 9, 10, 21, 22, 20, 24, 25, 26, 28, 27, 29, 32, 34, 35, 36, 37, 38, 39, 41, 42, 50, 49, 47, 51, 52, 53, 54, 30, 57, 58, 61, 62, 65, 66, 67, 70, 71, 72, 73, 82, 84, 88, 91, 92};
        this.mReadLock.lock();
        try {
            if (isValid()) {
                int i = 0;
                do {
                    this.mPlayer.LIZLLL(jArr[i]);
                    i++;
                } while (i < 49);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void setDataSource(FileDescriptor fileDescriptor) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorDup = ParcelFileDescriptor.dup(fileDescriptor);
        try {
            AbstractC1783130wOS abstractC1783130wOS = this.mPlayer;
            if (abstractC1783130wOS != null) {
                ((C1783120wOR) abstractC1783130wOS).LIZIZ.LJJIFFI(parcelFileDescriptorDup.getFd());
            }
        } finally {
            if (parcelFileDescriptorDup != null) {
                parcelFileDescriptorDup.close();
            }
        }
    }

    public static TTPlayerClient create(MediaPlayer mediaPlayer, Context context) {
        return create(mediaPlayer, context, null, null);
    }

    public static void setGlobalStringOptionForKey(int i, String str) {
        if (i == 40050) {
            TTPlayerConfiger.setValue(77, str);
        }
        if (C1783120wOR.LJII) {
            TTPlayer.LJJIIJZLJL(i, str);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setCacheFile(String str, int i) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.getClass();
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LJ(onImageAvailableListener, handler);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setSurfaceTimeOut(Surface surface, int i) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mPlayer.LJFF(surface, i);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    private void sendErrorInfo(int i, int i2) {
        try {
            this.mReentrantLock.lock();
            MediaPlayer.OnErrorListener onErrorListener = this.mOnErrorListener;
            if (onErrorListener != null && i2 >= this.mPlayLifeId) {
                int i3 = this.mErrorCode;
                if (i3 == 0) {
                    if (i == 0) {
                        i = -1048575;
                    }
                } else {
                    i = i3;
                }
                onErrorListener.onError(this.mWrapper, i, 0);
            }
        } finally {
            if (this.mReentrantLock.isLocked()) {
                this.mReentrantLock.unlock();
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public float getFloatOption(int i, float f) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                f = ((C1783120wOR) this.mPlayer).LIZIZ.LIZLLL(i, f);
            }
            return f;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getIntOption(int i, int i2) {
        if (i == 5000) {
            return this.mErrorCode;
        }
        if (i == 26) {
            return this.mCrashType;
        }
        this.mReadLock.lock();
        try {
            if (isValid()) {
                i2 = this.mPlayer.LIZIZ(i, i2);
            }
            return i2;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public long getLongOption(int i, long j) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                j = ((C1783120wOR) this.mPlayer).LIZIZ.LJFF(i, j);
            }
            return j;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void rotateCamera(float f, float f2) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIIZILJ(f, f2);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int setFloatOption(int i, float f) {
        int iLJJII;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                iLJJII = ((C1783120wOR) this.mPlayer).LIZIZ.LJJII(i, f);
            } else {
                iLJJII = -1;
            }
            return iLJJII;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int setFloatOptionArray(int[] iArr, float[] fArr) {
        int iLJJIII;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                iLJJIII = ((C1783120wOR) this.mPlayer).LIZIZ.LJJIII(iArr, fArr);
            } else {
                iLJJIII = -1;
            }
            return iLJJIII;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int setIntOptionArray(int[] iArr, int[] iArr2) {
        int iLJJIIZI;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                iLJJIIZI = ((C1783120wOR) this.mPlayer).LIZIZ.LJJIIZI(iArr, iArr2);
            } else {
                iLJJIIZI = -1;
            }
            return iLJJIIZI;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int setLongOption(int i, long j) {
        int iLJJIJIIJI;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                iLJJIJIIJI = ((C1783120wOR) this.mPlayer).LIZIZ.LJJIJIIJI(i, j);
            } else {
                iLJJIJIIJI = -1;
            }
            return iLJJIJIIJI;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int setLongOptionArray(int[] iArr, long[] jArr) {
        int iLJJIJIIJIL;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                iLJJIJIIJIL = ((C1783120wOR) this.mPlayer).LIZIZ.LJJIJIIJIL(iArr, jArr);
            } else {
                iLJJIJIIJIL = -1;
            }
            return iLJJIJIIJIL;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int setStringOption(int i, String str) {
        int iLJJIZ;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                iLJJIZ = ((C1783120wOR) this.mPlayer).LIZIZ.LJJIZ(i, str);
            } else {
                iLJJIZ = -1;
            }
            return iLJJIZ;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int setStringOptionArray(int[] iArr, String[] strArr) {
        int iLJJJ;
        this.mReadLock.lock();
        try {
            if (isValid()) {
                iLJJJ = ((C1783120wOR) this.mPlayer).LIZIZ.LJJJ(iArr, strArr);
            } else {
                iLJJJ = -1;
            }
            return iLJJJ;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setTraitObject(int i, TraitObject traitObject) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJJJIL(i, traitObject);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setVolume(float f, float f2) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJJJJI(f, f2);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setWakeMode(Context context, int i) {
        boolean z;
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null) {
            if (wakeLock.isHeld()) {
                this.mWakeLock.release();
                z = true;
            } else {
                z = false;
            }
            this.mWakeLock = null;
        } else {
            z = false;
        }
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(i | 536870912, TTPlayerClient.class.getName());
        this.mWakeLock = wakeLockNewWakeLock;
        if (wakeLockNewWakeLock != null) {
            wakeLockNewWakeLock.setReferenceCounted(false);
            if (z) {
                this.mWakeLock.acquire();
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void switchStream(int i, int i2) {
        if (this.mPlayer != null) {
            this.mReadLock.lock();
            try {
                if (isValid()) {
                    ((C1783120wOR) this.mPlayer).LIZIZ.LJJJJL(i, i2);
                }
            } finally {
                this.mReadLock.unlock();
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void seekTo(int i, int i2) {
        this.mReadLock.lock();
        try {
            if (isValid()) {
                this.mSeekComplete = false;
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIJI(i, i2);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0077 A[PHI: r3
      0x0077: PHI (r3v1 int) = (r3v0 int), (r3v2 int), (r3v2 int) binds: [B:31:0x0053, B:40:0x0066, B:42:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.ttm.player.MediaPlayerClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int setIntOption(int r5, int r6) {
        /*
            r4 = this;
            r0 = 1301(0x515, float:1.823E-42)
            r3 = 0
            if (r5 != r0) goto L27
            android.os.Looper r0 = android.os.Looper.myLooper()
            java.lang.String r2 = "TTPlayerClient_setIntOption_mHandler"
            if (r0 == 0) goto L18
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            r0.<init>(r4)
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r0, r2)
            r4.mHandler = r0
            return r3
        L18:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0, r4)
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r2)
            r4.mHandler = r1
            return r3
        L27:
            r0 = 41
            if (r5 != r0) goto L2e
            com.ss.ttm.net.AVResolver.LJFF = r6
            return r3
        L2e:
            r0 = 5003(0x138b, float:7.01E-42)
            if (r5 != r0) goto L35
            r4.mDisablePlayerStayAwake = r6
            return r3
        L35:
            r0 = 952(0x3b8, float:1.334E-42)
            if (r5 != r0) goto L3c
            r4.mMediaCodecStopTimeOutMs = r6
            return r3
        L3c:
            r0 = 1007(0x3ef, float:1.411E-42)
            if (r5 != r0) goto L48
            r4.mCodecAndSurfaceReuse = r6
        L42:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r4.mReadLock
            r0.lock()
            goto L87
        L48:
            r0 = 1036(0x40c, float:1.452E-42)
            if (r5 != r0) goto L4f
            r4.mIgnoreSurfaceCreated = r6
            goto L42
        L4f:
            r0 = 984(0x3d8, float:1.379E-42)
            if (r5 != r0) goto L79
            if (r6 == 0) goto L77
            r0 = 1
            if (r6 != r0) goto L5d
            r6 = 16777216(0x1000000, float:2.3509887E-38)
        L5a:
            X.C0IQJ.LJFF = r6
            goto L42
        L5d:
            r0 = 2
            if (r6 != r0) goto L63
            r6 = 33554432(0x2000000, float:9.403955E-38)
            goto L5a
        L63:
            r0 = 3
            r3 = 34603008(0x2100000, float:1.0579449E-37)
            if (r6 == r0) goto L77
            r0 = 4
            if (r6 == r0) goto L77
            r0 = 5
            if (r6 != r0) goto L71
            r6 = 50331648(0x3000000, float:3.761582E-37)
            goto L5a
        L71:
            r0 = 6
            if (r6 != r0) goto L5a
            r6 = 67108864(0x4000000, float:1.5046328E-36)
            goto L5a
        L77:
            r6 = r3
            goto L5a
        L79:
            r0 = 1501(0x5dd, float:2.103E-42)
            if (r5 != r0) goto L80
            X.C0IQJ.LJFF = r6
            goto L42
        L80:
            r0 = 1502(0x5de, float:2.105E-42)
            if (r5 != r0) goto L42
            X.C0IQJ.LJFF = r6
            goto L42
        L87:
            boolean r0 = r4.isValid()     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L94
            X.0wOS r0 = r4.mPlayer     // Catch: java.lang.Throwable -> L9b
            int r1 = r0.LIZJ(r5, r6)     // Catch: java.lang.Throwable -> L9b
            goto L95
        L94:
            r1 = -1
        L95:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r4.mReadLock
            r0.unlock()
            return r1
        L9b:
            r1 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r4.mReadLock
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.TTPlayerClient.setIntOption(int, int):int");
    }

    public static void setGlobalIntOptionForKey(int i, int i2) {
        if (i != 1015) {
            if (i != 1016) {
                if (i != 1306) {
                    if (i != 1307) {
                        if (i != 40002) {
                            if (i != 40007) {
                                switch (i) {
                                    case 1356:
                                        TTPlayerConfiger.setValue(44, i2);
                                        break;
                                    case 1357:
                                        TTPlayerConfiger.setValue(45, i2);
                                        break;
                                    case 1358:
                                        TTPlayerConfiger.setValue(46, i2);
                                        break;
                                    case 1359:
                                        TTPlayerConfiger.setValue(47, i2);
                                        break;
                                    case 1360:
                                        TTPlayerConfiger.setValue(50, i2);
                                        break;
                                    case 1361:
                                        TTPlayerConfiger.setValue(51, i2);
                                        break;
                                    default:
                                        switch (i) {
                                            case 40013:
                                                TTPlayerConfiger.setValue(55, i2);
                                                break;
                                            case 40014:
                                                TTPlayerConfiger.setValue(56, i2);
                                                break;
                                            case 40015:
                                                TTPlayerConfiger.setValue(57, i2);
                                                break;
                                            case 40016:
                                                TTPlayerConfiger.setValue(58, i2);
                                                break;
                                            case 40017:
                                                TTPlayerConfiger.setValue(59, i2);
                                                break;
                                            case 40018:
                                                TTPlayerConfiger.setValue(60, i2);
                                                break;
                                            case 40019:
                                                TTPlayerConfiger.setValue(61, i2);
                                                break;
                                            case 40020:
                                                TTPlayerConfiger.setValue(62, i2);
                                                break;
                                            case 40021:
                                                TTPlayerConfiger.setValue(63, i2);
                                                break;
                                            case 40022:
                                                TTPlayerConfiger.setValue(64, i2);
                                                break;
                                            case 40023:
                                                TTPlayerConfiger.setValue(65, i2);
                                                break;
                                            case 40024:
                                                TTPlayerConfiger.setValue(66, i2);
                                                break;
                                            case 40025:
                                                TTPlayerConfiger.setValue(67, i2);
                                                break;
                                            case 40026:
                                                TTPlayerConfiger.setValue(68, i2);
                                                break;
                                            case 40027:
                                                TTPlayerConfiger.setValue(69, i2);
                                                break;
                                            case 40028:
                                                TTPlayerConfiger.setValue(70, i2);
                                                break;
                                            case 40029:
                                                TTPlayerConfiger.setValue(71, i2);
                                                break;
                                            case 40030:
                                                TTPlayerConfiger.setValue(72, i2);
                                                break;
                                            case 40031:
                                                TTPlayerConfiger.setValue(73, i2);
                                                break;
                                            default:
                                                switch (i) {
                                                    case 40034:
                                                        TTPlayerConfiger.setValue(75, i2);
                                                        break;
                                                    case 40035:
                                                        TTPlayerConfiger.setValue(79, i2);
                                                        break;
                                                    case 40036:
                                                        TTPlayerConfiger.setValue(80, i2);
                                                        break;
                                                    case 40037:
                                                        TTPlayerConfiger.setValue(81, i2);
                                                        break;
                                                    case 40038:
                                                        TTPlayerConfiger.setValue(82, i2);
                                                        break;
                                                    case 40039:
                                                        TTPlayerConfiger.setValue(84, i2);
                                                        break;
                                                    case 40040:
                                                        TTPlayerConfiger.setValue(85, i2);
                                                        break;
                                                    case 40041:
                                                        TTPlayerConfiger.setValue(86, i2);
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case 40051:
                                                                TTPlayerConfiger.setValue(78, i2);
                                                                break;
                                                            case 40052:
                                                                TTPlayerConfiger.setValue(83, i2);
                                                                break;
                                                        }
                                                }
                                        }
                                }
                            } else {
                                TTPlayerConfiger.setValue(54, i2);
                            }
                        } else {
                            TTPlayerConfiger.setValue(49, i2);
                        }
                    } else {
                        TTPlayerConfiger.setValue(53, i2);
                    }
                } else {
                    TTPlayerConfiger.setValue(52, i2);
                }
            } else {
                TTPlayerConfiger.setValue(32, i2);
            }
        } else {
            TTPlayerConfiger.setValue(31, i2);
        }
        if (C1783120wOR.LJII) {
            TTPlayer.LJJIIJ(i, i2);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDataSource(Context context, Uri uri) throws IOException {
        if (uri == null) {
            return;
        }
        if (MiPushMessage.KEY_CONTENT.equals(uri.getScheme()) && "settings".equals(uri.getAuthority()) && (uri = RingtoneManager.getActualDefaultRingtoneUri(context, RingtoneManager.getDefaultType(uri))) == null) {
            throw new FileNotFoundException("Can't resolve default ringtone");
        }
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = null;
        try {
            try {
                assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    return;
                }
                setDataSource(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                assetFileDescriptorOpenAssetFileDescriptor.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TTPlayerClient", "sedso", "java/io/IOException", ProfileManager.VERSION);
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                }
                setDataSource(uri.toString());
            } catch (SecurityException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.ttm2.pl.TTPlayerClient", "sedso", "java/lang/SecurityException", ProfileManager.VERSION);
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                }
                setDataSource(uri.toString());
            }
        } catch (Throwable th) {
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                assetFileDescriptorOpenAssetFileDescriptor.close();
            }
            throw th;
        }
    }

    private void notifyInfo(int i, int i2) {
        int i3;
        if (this.mOnInfoListener == null) {
            return;
        }
        if (i != 4) {
            if (i != 5) {
                if (i != 41) {
                    if (i != 42) {
                        if (i != 57) {
                            if (i != 58) {
                                if (i != 61) {
                                    if (i != 62) {
                                        switch (i) {
                                            case 7:
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("handleNotify --------------->>>>>>info rendering start:what:");
                                                sb.append(i);
                                                sb.append("");
                                                StringBuilderCache.release(sb);
                                                i3 = 3;
                                                break;
                                            case 8:
                                                i3 = 801;
                                                break;
                                            case 9:
                                                i3 = 802;
                                                break;
                                            case 10:
                                                i3 = 901;
                                                break;
                                            default:
                                                switch (i) {
                                                    case 20:
                                                        i3 = 251658243;
                                                        break;
                                                    case 21:
                                                        i3 = 251658244;
                                                        break;
                                                    case MotionEventCompat.AXIS_GAS /* 22 */:
                                                        i3 = 251658245;
                                                        break;
                                                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                        i3 = 251658246;
                                                        break;
                                                    case 24:
                                                        i3 = 251658247;
                                                        break;
                                                    case MotionEventCompat.AXIS_TILT /* 25 */:
                                                        i3 = 251658248;
                                                        break;
                                                    case 26:
                                                        i3 = 251658249;
                                                        break;
                                                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("handleNotify --------------->>>>>>info video render stall:what:");
                                                        sb2.append(i);
                                                        sb2.append("");
                                                        StringBuilderCache.release(sb2);
                                                        i3 = 251658250;
                                                        break;
                                                    case 28:
                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                        sb3.append("handleNotify --------------->>>>>>info audio render stall:what:");
                                                        sb3.append(i);
                                                        sb3.append("");
                                                        StringBuilderCache.release(sb3);
                                                        i3 = 251658251;
                                                        break;
                                                    case 29:
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("handleNotify --------------->>>>>>info audio rendering start:what:");
                                                        sb4.append(i);
                                                        sb4.append("");
                                                        StringBuilderCache.release(sb4);
                                                        i3 = 251658252;
                                                        break;
                                                    case 30:
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("handleNotify --------------->>>>>>info ready for display:what:");
                                                        sb5.append(i);
                                                        sb5.append("");
                                                        StringBuilderCache.release(sb5);
                                                        i3 = -268435390;
                                                        break;
                                                    case 32:
                                                        i3 = 251658253;
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                                        StringBuilder sb6 = StringBuilderCache.get();
                                                        sb6.append("handleNotify --------------->>>>>>info preBuffering  start:what:");
                                                        sb6.append(i);
                                                        sb6.append("");
                                                        StringBuilderCache.release(sb6);
                                                        i3 = -268435408;
                                                        break;
                                                    case 82:
                                                        i3 = -268435384;
                                                        break;
                                                    case 84:
                                                        i3 = -268435383;
                                                        break;
                                                    case 88:
                                                        i3 = -268435382;
                                                        break;
                                                    case 91:
                                                        i3 = -268435381;
                                                        break;
                                                    case 92:
                                                        i3 = -268435380;
                                                        break;
                                                    case 111:
                                                        i3 = -268435379;
                                                        break;
                                                    case 1000:
                                                        i3 = 16777217;
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                                                StringBuilder sb7 = StringBuilderCache.get();
                                                                sb7.append("handleNotify --------------->>>>>>info video demuxer stall:what:");
                                                                sb7.append(i);
                                                                sb7.append("");
                                                                StringBuilderCache.release(sb7);
                                                                i3 = -268435442;
                                                                break;
                                                            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                                                StringBuilder sb8 = StringBuilderCache.get();
                                                                sb8.append("handleNotify --------------->>>>>>info audio demuxer stall:what:");
                                                                sb8.append(i);
                                                                sb8.append("");
                                                                StringBuilderCache.release(sb8);
                                                                i3 = -268435441;
                                                                break;
                                                            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                                                                StringBuilder sb9 = StringBuilderCache.get();
                                                                sb9.append("handleNotify --------------->>>>>>info video decode stall:what:");
                                                                sb9.append(i);
                                                                sb9.append("");
                                                                StringBuilderCache.release(sb9);
                                                                i3 = -268435440;
                                                                break;
                                                            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                                                StringBuilder sb10 = StringBuilderCache.get();
                                                                sb10.append("handleNotify --------------->>>>>>info audio decode stall:what:");
                                                                sb10.append(i);
                                                                sb10.append("");
                                                                StringBuilderCache.release(sb10);
                                                                i3 = -268435439;
                                                                break;
                                                            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                                                i3 = -268435438;
                                                                break;
                                                            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                                                                StringBuilder sb11 = StringBuilderCache.get();
                                                                sb11.append("handleNotify --------------->>>>>>info audio pts back:what:");
                                                                sb11.append(i);
                                                                sb11.append("");
                                                                StringBuilderCache.release(sb11);
                                                                i3 = -268435437;
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case 49:
                                                                        i3 = -268435392;
                                                                        break;
                                                                    case 50:
                                                                        i3 = -268435391;
                                                                        break;
                                                                    case 51:
                                                                        i3 = -268435407;
                                                                        break;
                                                                    case 52:
                                                                        i3 = -268435406;
                                                                        break;
                                                                    case 53:
                                                                        StringBuilder sb12 = StringBuilderCache.get();
                                                                        sb12.append("handleNotify --------------->>>>>>formater start:what:");
                                                                        sb12.append(i);
                                                                        sb12.append("");
                                                                        StringBuilderCache.release(sb12);
                                                                        i3 = -268435405;
                                                                        break;
                                                                    case 54:
                                                                        StringBuilder sb13 = StringBuilderCache.get();
                                                                        sb13.append("handleNotify --------------->>>>>>decoder start:what:");
                                                                        sb13.append(i);
                                                                        sb13.append("");
                                                                        StringBuilderCache.release(sb13);
                                                                        i3 = -268435404;
                                                                        break;
                                                                    default:
                                                                        switch (i) {
                                                                            case 65:
                                                                                i3 = -268435435;
                                                                                break;
                                                                            case 66:
                                                                                i3 = -268435434;
                                                                                break;
                                                                            case 67:
                                                                                i3 = -268435389;
                                                                                break;
                                                                            default:
                                                                                switch (i) {
                                                                                    case 70:
                                                                                        i3 = -268435388;
                                                                                        break;
                                                                                    case 71:
                                                                                        i3 = -268435387;
                                                                                        break;
                                                                                    case 72:
                                                                                        i3 = -268435386;
                                                                                        break;
                                                                                    case 73:
                                                                                        i3 = -268435385;
                                                                                        break;
                                                                                    default:
                                                                                        i3 = -1;
                                                                                        break;
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                    } else {
                                        i3 = -268435436;
                                    }
                                } else {
                                    i3 = -268435401;
                                }
                            } else {
                                i3 = -268435402;
                            }
                        } else {
                            i3 = -268435403;
                        }
                    } else {
                        StringBuilder sb14 = StringBuilderCache.get();
                        sb14.append("handleNotify --------------->>>>>>info rtc audio decode stall:what:");
                        sb14.append(i);
                        sb14.append("");
                        StringBuilderCache.release(sb14);
                        i3 = -268435423;
                    }
                } else {
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append("handleNotify --------------->>>>>>info rtc video decode stall:what:");
                    sb15.append(i);
                    sb15.append("");
                    StringBuilderCache.release(sb15);
                    i3 = -268435424;
                }
            } else {
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append("handleNotify --------------->>>>>>info buffering  end:what:");
                sb16.append(i);
                sb16.append("");
                StringBuilderCache.release(sb16);
                i3 = 702;
            }
        } else {
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append("handleNotify --------------->>>>>>info buffering  start:what:");
            sb17.append(i);
            sb17.append("");
            StringBuilderCache.release(sb17);
            i3 = 701;
        }
        this.mOnInfoListener.onInfo(this.mWrapper, i3, i2);
    }

    public static TTPlayerClient create(MediaPlayer mediaPlayer, Context context, HashMap<Integer, Integer> map) {
        return create(mediaPlayer, context, map, null);
    }

    private void onExternInfo(int i, int i2, String str) {
        if (this.mRtcPlay != 0) {
            try {
                this.mReentrantLockInRtc.lock();
                MediaPlayer.OnExternInfoListener onExternInfoListener = this.mOnExternInfoListener;
                if (onExternInfoListener != null && str != null) {
                    onExternInfoListener.onExternInfo(this.mWrapper, i, str);
                    this.mOnExternInfoListener.onExternInfo2(this.mWrapper, i, i2, str);
                }
                return;
            } finally {
                this.mReentrantLockInRtc.unlock();
            }
        }
        MediaPlayer.OnExternInfoListener onExternInfoListener2 = this.mOnExternInfoListener;
        if (onExternInfoListener2 != null && str != null) {
            onExternInfoListener2.onExternInfo(this.mWrapper, i, str);
            this.mOnExternInfoListener.onExternInfo2(this.mWrapper, i, i2, str);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void mouseEvent(int i, int i2, int i3) {
        int i4 = 1;
        if (i != 0) {
            if (i != 1) {
                i4 = 2;
                if (i != 2) {
                    i4 = 0;
                }
            } else {
                i4 = 3;
            }
        }
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJIIJ(i4, i2, i3);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void onPlayLogInfo(int i, int i2, String str) {
        if (i == 2) {
            if (i2 == 1) {
                this.mVoiceInfo = str;
                return;
            } else {
                if (i2 != 0) {
                    return;
                }
                this.mBufferingInfo = str;
                return;
            }
        }
        if (i == 0) {
            this.mErrorCode = i2;
        }
        if (str != null) {
            if (this.mLogInfo.size() > 40) {
                this.mLogInfo.removeFirst();
            }
            this.mLogInfo.addLast(String.format(Locale.US, "%s&&time:%d", str, Long.valueOf(System.currentTimeMillis())));
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1H1x] */
    public TTPlayerClient(Context context, HashMap<Integer, Integer> map, C469290ILs c469290ILs) {
        this.mRealsedSurface = false;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWritedLock = reentrantReadWriteLock;
        this.mReadLock = reentrantReadWriteLock.readLock();
        this.mWriteLock = reentrantReadWriteLock.writeLock();
        this.mErrorCode = 0;
        this.mRtcPlay = 0;
        this.mCrashedInfo = new StringBuilder(1024);
        this.mCrashType = -1;
        this.mDisablePlayerStayAwake = 0;
        this.mMediaCodecStopTimeOutMs = -1;
        this.mCodecAndSurfaceReuse = 0;
        this.mIgnoreSurfaceCreated = 0;
        this.mConnectedCpu = false;
        this.mConfigParams = map;
        this.mRealsedSurface = false;
        this.mCallback = new SurfaceHolder.Callback(this) { // from class: X.1H1x
            public AsyncContext _async_context;
            public final InterfaceC2355401H1z a;

            {
                this.a = this;
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                InterfaceC2355401H1z interfaceC2355401H1z = this.a;
                if (interfaceC2355401H1z != null) {
                    interfaceC2355401H1z.onSurfaceDestroyed(surfaceHolder);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    InterfaceC2355401H1z interfaceC2355401H1z = this.a;
                    if (interfaceC2355401H1z != null) {
                        interfaceC2355401H1z.onSurfaceCreated(surfaceHolder);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                InterfaceC2355401H1z interfaceC2355401H1z = this.a;
                if (interfaceC2355401H1z != null) {
                    interfaceC2355401H1z.onSurfaceChanged(surfaceHolder);
                }
            }
        };
        this.mContext = context;
        if (Looper.myLooper() != null) {
            TransmitHandler transmitHandler = new TransmitHandler(this);
            QmiHandler.setName2(transmitHandler, "TTPlayerClient_<init>_mHandler");
            this.mHandler = transmitHandler;
        } else {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
            QmiHandler.setName2(transmitHandler2, "TTPlayerClient_<init>_mHandler");
            this.mHandler = transmitHandler2;
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDataSource(Context context, Uri uri, Map<String, String> map) {
        if (uri == null) {
            return;
        }
        setDataSource(context, uri);
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\r\n");
            }
            this.mReadLock.lock();
            try {
                if (isValid()) {
                    AbstractC1783130wOS abstractC1783130wOS = this.mPlayer;
                    ((C1783120wOR) abstractC1783130wOS).LIZIZ.LJJIZ(20, sb.toString());
                }
            } finally {
                this.mReadLock.unlock();
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDataSource(FileDescriptor fileDescriptor, long j, long j2) throws IOException {
        setDataSource(fileDescriptor);
        this.mReadLock.lock();
        try {
            if (isValid()) {
                ((C1783120wOR) this.mPlayer).LIZIZ.LJJIJIIJI(135, j);
                ((C1783120wOR) this.mPlayer).LIZIZ.LJJIJIIJI(136, j2);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    public static synchronized TTPlayerClient create(MediaPlayer mediaPlayer, Context context, HashMap<Integer, Integer> map, C469290ILs c469290ILs) {
        TTPlayerClient tTPlayerClient;
        TTVersion.LIZ();
        if (context != null) {
            context = context.getApplicationContext();
        }
        tTPlayerClient = new TTPlayerClient(context, map, c469290ILs);
        tTPlayerClient.mPlayer = AbstractC1783130wOS.LIZ(context, tTPlayerClient, map, c469290ILs);
        tTPlayerClient.mWrapper = mediaPlayer;
        return tTPlayerClient;
    }

    public void onPlayerNotify(int i, int i2, int i3, String str) {
        if (i2 != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayerNotify send message start .thread id:");
            sb.append(ThreadMethodProxy.currentThread().getId());
            StringBuilderCache.release(sb);
        }
        onPlayerNotifyWithoutLock(i, i2, i3, str);
    }

    private void onPlayerNotifyWithoutLock(int i, int i2, int i3, String str) {
        if (this.mHandler == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayerNotify send message play is null:thread id");
            sb.append(ThreadMethodProxy.currentThread().getId());
            StringBuilderCache.release(sb);
            return;
        }
        if (i2 == 40 && str != null) {
            handleNotify(i, i2, i3, str);
            return;
        }
        if (i2 != 3) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPlayerNotify send message prev.thread id:");
            sb2.append(ThreadMethodProxy.currentThread().getId());
            StringBuilderCache.release(sb2);
        }
        Message messageObtainMessage = this.mHandler.obtainMessage(i2, i3, i);
        messageObtainMessage.obj = str;
        messageObtainMessage.sendToTarget();
        if (i2 != 3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onPlayerNotify send message after.thread id:");
            sb3.append(ThreadMethodProxy.currentThread().getId());
            StringBuilderCache.release(sb3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void handleNotify(int i, int i2, int i3, String str) {
        if (i2 != 0) {
            if (i2 != 12) {
                if (i2 != 13) {
                    if (i2 != 84) {
                        if (i2 != 85) {
                            switch (i2) {
                                case 32:
                                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                                case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                                case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                case 49:
                                case 82:
                                case 88:
                                case 91:
                                case 92:
                                case 111:
                                case 1000:
                                    break;
                                case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                case 40:
                                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                case 87:
                                case 90:
                                    break;
                                case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                                    break;
                                case 20000:
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("handleNotify -------------->>>>>>>Completed:what:");
                                    sb.append(i2);
                                    sb.append(",parameter:");
                                    sb.append(i3);
                                    StringBuilderCache.release(sb);
                                    if (this.mErrorCode == -2139062143) {
                                        return;
                                    }
                                    this.mErrorCode = -2139062143;
                                    this.mWriteLock.lock();
                                    try {
                                        if (this.mPlayer != null) {
                                            this.mPlayer = null;
                                            this.mWriteLock.unlock();
                                            HashMap<Integer, Integer> map = this.mConfigParams;
                                            if (map != null && map.get(100).intValue() == 1) {
                                                this.mConfigParams.put(7, 1);
                                            } else {
                                                TTPlayerConfiger.setValue(7, true);
                                            }
                                            stayAwake(false);
                                            sendSeekCompleted(i);
                                            sendErrorInfo(i3, i);
                                            sendCompletioned(i);
                                            return;
                                        }
                                        return;
                                    } finally {
                                        this.mWriteLock.unlock();
                                    }
                                default:
                                    switch (i2) {
                                        case 2:
                                            if (this.mOnPreparedListener == null) {
                                                return;
                                            }
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("handleNotify --------------->>>>>>Prepared:what:");
                                            sb2.append(i2);
                                            sb2.append(",parameter:");
                                            sb2.append(i3);
                                            StringBuilderCache.release(sb2);
                                            this.mOnPreparedListener.onPrepared(this.mWrapper);
                                            return;
                                        case 3:
                                            if (i3 == 100) {
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("handleNotify -------------->>>>>>>update buffer:what:");
                                                sb3.append(i2);
                                                sb3.append(",parameter:");
                                                sb3.append(i3);
                                                StringBuilderCache.release(sb3);
                                            }
                                            MediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener = this.mOnBufferingUpdateListener;
                                            if (onBufferingUpdateListener == null) {
                                                return;
                                            }
                                            onBufferingUpdateListener.onBufferingUpdate(this.mWrapper, i3);
                                            return;
                                        case 4:
                                        case 5:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                            break;
                                        case 6:
                                            MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener = this.mOnVideoSizeChangedListener;
                                            if (onVideoSizeChangedListener == null) {
                                                return;
                                            }
                                            onVideoSizeChangedListener.onVideoSizeChanged(this.mWrapper, 65535 & i3, i3 >> 16);
                                            return;
                                        default:
                                            switch (i2) {
                                                case 19:
                                                    break;
                                                case 20:
                                                case 21:
                                                case MotionEventCompat.AXIS_GAS /* 22 */:
                                                case 24:
                                                case MotionEventCompat.AXIS_TILT /* 25 */:
                                                case 26:
                                                case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                                case 28:
                                                case 29:
                                                case 30:
                                                    break;
                                                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append("handleNotify --------------->>>>>>IsSARChange:what:");
                                                    sb4.append(i2);
                                                    sb4.append(",num:");
                                                    int i4 = 65535 & i3;
                                                    sb4.append(i4);
                                                    sb4.append(",den:");
                                                    int i5 = i3 >> 16;
                                                    sb4.append(i5);
                                                    StringBuilderCache.release(sb4);
                                                    MediaPlayer.onSARChangedListener onsarchangedlistener = this.mOnSARChangedListener;
                                                    if (onsarchangedlistener == null) {
                                                        return;
                                                    }
                                                    onsarchangedlistener.onSARChanged(this.mWrapper, i4, i5);
                                                    return;
                                                default:
                                                    switch (i2) {
                                                        default:
                                                            switch (i2) {
                                                                case 57:
                                                                case 58:
                                                                    break;
                                                                case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                                                                    break;
                                                                default:
                                                                    switch (i2) {
                                                                        case 61:
                                                                        case BaseNotice.CREATOR /* 62 */:
                                                                            break;
                                                                        case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                                                                            break;
                                                                        default:
                                                                            switch (i2) {
                                                                                case 65:
                                                                                case 66:
                                                                                case 67:
                                                                                    break;
                                                                                case 68:
                                                                                    break;
                                                                                default:
                                                                                    switch (i2) {
                                                                                        case 70:
                                                                                        case 71:
                                                                                        case 72:
                                                                                            break;
                                                                                        case 73:
                                                                                            this.mConnectedCpu = true;
                                                                                            notifyInfo(i2, i3);
                                                                                            return;
                                                                                        default:
                                                                                            return;
                                                                                    }
                                                                            }
                                                                    }
                                                            }
                                                        case 51:
                                                        case 52:
                                                        case 53:
                                                        case 54:
                                                            notifyInfo(i2, i3);
                                                            return;
                                                    }
                                            }
                                    }
                            }
                        }
                        onExternInfo(i2, i3, str);
                        return;
                    }
                    notifyInfo(i2, i3);
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("handleNotify -------------->>>>>>>Completed:what:");
                sb5.append(i2);
                sb5.append(",parameter:");
                sb5.append(i3);
                StringBuilderCache.release(sb5);
                stayAwake(false);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("life:");
                sb6.append(i);
                sb6.append(",plifeId:");
                sb6.append(this.mPlayLifeId);
                StringBuilderCache.release(sb6);
                sendSeekCompleted(i);
                sendCompletioned(i);
                return;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("handleNotify -------------->>>>>>>update seek complete:what:");
            sb7.append(i2);
            sb7.append(",parameter:");
            sb7.append(i3);
            StringBuilderCache.release(sb7);
            sendSeekCompleted(i);
            return;
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("handleNotify -------------->>>>>>>Error:what:");
        sb8.append(i2);
        sb8.append(",parameter:");
        sb8.append(i3);
        StringBuilderCache.release(sb8);
        stayAwake(false);
        if (i3 == -499989) {
            HashMap<Integer, Integer> map2 = this.mConfigParams;
            if (map2 != null && map2.get(100).intValue() == 1) {
                this.mConfigParams.put(8, 1);
            } else {
                TTPlayerConfiger.setValue(8, true);
            }
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("life:");
        sb9.append(i);
        sb9.append(",plifeId:");
        sb9.append(this.mPlayLifeId);
        StringBuilderCache.release(sb9);
        sendSeekCompleted(i);
        sendErrorInfo(i3, i);
    }
}
