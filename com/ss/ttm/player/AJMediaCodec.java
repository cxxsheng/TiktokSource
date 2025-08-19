package com.ss.ttm.player;

import X.C0IQJ;
import X.C1784820wRB;
import X.C1784900wRJ;
import X.C393601Yd;
import X.HandlerThreadC1784780wR7;
import X.RunnableC1784810wRA;
import X.RunnableC1784830wRC;
import android.hardware.HardwareBuffer;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.AJMediaCodecLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttm.player.AJMediaCodec;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes30.dex */
public class AJMediaCodec {
    public static final Condition mSingleCodecCond;
    public static final ReentrantLock mSingleCodecLock;
    public Handler mAsyncHandler;
    public HandlerThread mAsyncThread;
    public MediaCodec.BufferInfo mBufferInfo;
    public DummySurface mDummySurface;
    public String mExceptionInfo;
    public ByteBuffer[] mInputBuffers;
    public boolean mInputBuffersValid;
    public MediaCodec mMediaCodec;
    public ByteBuffer[] mOutputBuffers;
    public MediaFormat mOutputMediaFormat;
    public static final ArrayList<MediaCodecInfo> mVideoHWDecoderCodecs = new ArrayList<>();
    public static final ArrayList<MediaCodecInfo> mVideoSWDecoderCodecs = new ArrayList<>();
    public static final ArrayList<MediaCodecInfo> mAudioSWDecoderCodecs = new ArrayList<>();
    public static final Object mCodecListLock = new Object();
    public static boolean mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround = false;
    public static boolean mDeviceNeedsSetOutputSurfaceWorkaround = false;
    public static boolean mIsInitDetected = false;
    public static boolean mIsByteVC1Blocklist = false;
    public static boolean mNeedByteVC1WorkAround = false;
    public static int mIsByteVC1BlocklistEnable = 1;
    public static int mEnableMediaCodecSyncClose = 0;
    public static final Object mAsyncLock = new Object();
    public static int mCodecInstanceNums = 0;
    public final AJMediaFormat mAJMediaFormat = new AJMediaFormat();
    public int mMcMode = 0;
    public long mHandler = 0;
    public int mPendingFlushCount = 0;
    public final Object mAsyncLock2 = new Object();
    public volatile boolean mCodecIsClosed = false;
    public MediaCodecInfo mCodecInfo = null;
    public String mCodecType = null;
    public int mSupportAdaptivePlayBack = -1;
    public int mFixedMemcpyCrash = 0;
    public int mEnableSingleCodec = 0;
    public int mDowngradeSw = 0;
    public int mHandleOutputBuffersChanged = 0;
    public int mHandleStopAsync = 0;
    public boolean mStopAsync = false;
    public int mEnableBlockMode = 0;
    public int mEnableUseCodec2 = 0;
    public ConcurrentHashMap<Integer, MediaCodec.LinearBlock> mBlockHashMap = new ConcurrentHashMap<>();
    public int mMCOperatingRateMode = 0;
    public int mMCPriority = 0;
    public int mEnableMCVppLevel = 0;
    public int mMCVppLevel = 0;
    public int mEnableMCVppDebug = 0;
    public int mHisiFrequenceValue = -1;
    public int mEnableQcomOrder = 0;
    public int mEnableQcomSliceDelivery = 0;
    public int mEnableQcomTimestampReorder = 0;
    public int mEnableQcomCpuAffinityMask = 0;
    public int mQcomCpuAffinityMaskValue = 0;
    public int mEnableQcomEarlyNotify = 0;
    public int mQcomEarlyNotifyValue = 0;
    public int mEnableLowLatency = 0;
    public int mEnableHisiLowLatency = 0;
    public int mDecoderType = 0;
    public int mLowLatencyType = 0;
    public int mEnableSetVideoScalingMode = 0;
    public int mMCOperatingRateBeforeOpen = -1;
    public int mImportanceValue = -1;
    public int mDisableAllowFrameDrop = 0;
    public int mSpecifyMaxInputSize = -1;
    public int mCreateCodecTimeoutMs = 0;
    public boolean mEnableCacheCodecAsync = false;

    public static native void _clearBufferIndex(long j);

    public static native void _clearBufferIndex2(long j);

    public static native void _onClosed2(long j);

    public static native void _onEmptyBuffer(long j, int i);

    public static native void _onEmptyBuffer2(long j, int i);

    public static native void _onError(long j);

    public static native void _onError2(long j, int i, String str);

    public static native void _onFilledBuffer(long j, int i, int i2, int i3, long j2, int i4);

    public static native void _onFilledBuffer2(long j, int i, int i2, int i3, long j2, int i4);

    public static native void _onFormatChanged(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9);

    public static native void _onFormatChanged2(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9);

    public static native void _setSurfaceCompleted(long j);

    public static native void _setSurfaceCompleted2(long j);

    public int createByCodecName(String str) {
        return com_ss_ttm_player_AJMediaCodec_com_ss_android_ugc_aweme_lancet_AJMediaCodecLancet_createByCodecName(this, str);
    }

    public String getBestCodecName(String str) {
        return com_ss_ttm_player_AJMediaCodec_com_ss_android_ugc_aweme_lancet_AJMediaCodecLancet_getBestCodecName(this, str);
    }

    public boolean MTKByteVC1NeedWorkAround() {
        return mNeedByteVC1WorkAround;
    }

    public String getErrorInfo() {
        return this.mExceptionInfo;
    }

    public int getOSVerion() {
        return C1784820wRB.LIZ;
    }

    private boolean supportSetSurface() {
        return !mDeviceNeedsSetOutputSurfaceWorkaround;
    }

    public ByteBuffer[] getInputBuffers() {
        if (this.mInputBuffersValid) {
            return this.mInputBuffers;
        }
        return null;
    }

    public ByteBuffer[] getOutputBuffers() {
        if (this.mInputBuffersValid) {
            return this.mOutputBuffers;
        }
        return null;
    }

    public int getChannelCount() {
        MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger("channel-count");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "getChannelCount", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public int getSampleRate() {
        MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger("sample-rate");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "getSampleRate", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public int getSliceHeight() {
        MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger("slice-height");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "getSliceHeight", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public int getStride() {
        MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger("stride");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "getStride", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    private boolean isAdaptivePlaybackV19() {
        String str;
        MediaCodecInfo mediaCodecInfo = this.mCodecInfo;
        if (mediaCodecInfo != null && (str = this.mCodecType) != null) {
            try {
                return mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("adaptive-playback");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "isAdaptivePlaybackV19", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return true;
    }

    private int isLowLatencyDecode() {
        MediaCodecInfo mediaCodecInfo;
        String str;
        if (Build.VERSION.SDK_INT >= 30 && (mediaCodecInfo = this.mCodecInfo) != null && (str = this.mCodecType) != null) {
            try {
                return mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("low-latency") ? 1 : 0;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "isLowLatencyDecode", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    private boolean isMtkByteVC1BlockList() {
        String lowerCase = C1784820wRB.LIZLLL.toLowerCase(Locale.US);
        if (!lowerCase.startsWith("mt6763") && !lowerCase.startsWith("mt6757") && !lowerCase.startsWith("mt6739") && !lowerCase.startsWith("mt6750")) {
            return false;
        }
        return true;
    }

    private void releaseBlockHashMap() {
        ConcurrentHashMap<Integer, MediaCodec.LinearBlock> concurrentHashMap = this.mBlockHashMap;
        if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
            for (Map.Entry<Integer, MediaCodec.LinearBlock> entry : this.mBlockHashMap.entrySet()) {
                if (Build.VERSION.SDK_INT >= 30) {
                    entry.getValue().recycle();
                }
            }
            this.mBlockHashMap.clear();
        }
    }

    public int getColorFormat() {
        MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                int integer = mediaFormat.getInteger("color-format");
                if (integer != 21 && integer != 2130706688 && integer != 2141391872) {
                    return 0;
                }
                return 3;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "getColorFormat", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public int getColorTransfer() {
        MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                int integer = mediaFormat.getInteger("color-transfer");
                if (integer != 6) {
                    if (integer != 7) {
                        return 0;
                    }
                    return 18;
                }
                return 16;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "getColorTransfer", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public int isAdaptivePlayback() {
        int i = this.mSupportAdaptivePlayBack;
        if (i != -1) {
            return i;
        }
        this.mSupportAdaptivePlayBack = isAdaptivePlaybackV19() ? 1 : 0;
        if ("Q7-G1".equals(Build.MODEL) && "kunlun".equals(Build.HARDWARE)) {
            "GK6323V100C".equals(Build.BOARD);
        }
        return this.mSupportAdaptivePlayBack;
    }

    public void onSetSurfaceCompleted() {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSetSurfaceCompleted, closed = ");
        sb.append(this.mCodecIsClosed);
        StringBuilderCache.release(sb);
        if (this.mMcMode == 2) {
            obj = this.mAsyncLock2;
        } else {
            obj = mAsyncLock;
        }
        synchronized (obj) {
            if (this.mCodecIsClosed) {
                return;
            }
            if (this.mMcMode == 2) {
                _setSurfaceCompleted2(this.mHandler);
            } else {
                _setSurfaceCompleted(this.mHandler);
            }
        }
    }

    public int vendorOppoHWEnable() {
        if (C1784820wRB.LJ.equals("OPPO")) {
            try {
                return Integer.parseInt(getProperty("persist.sys.aweme.hdsupport", ProfileManager.VERSION));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "vendorOppoHWEnable", "java/lang/NumberFormatException", ProfileManager.VERSION);
                C0IQJ.LIZLLL(this, "JAJMediaCodec", "vendor oppo property abnormal");
                return 1;
            }
        }
        return 1;
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        mSingleCodecLock = reentrantLock;
        mSingleCodecCond = reentrantLock.newCondition();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063 A[Catch: all -> 0x007a, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:10:0x0018, B:15:0x0020, B:28:0x0048, B:30:0x0050, B:31:0x0052, B:39:0x006c, B:41:0x0074, B:36:0x0063, B:22:0x0036, B:25:0x003f, B:11:0x001a, B:12:0x001c), top: B:47:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean codecNeedsSetOutputSurfaceWorkaround() {
        /*
            java.lang.Class<com.ss.ttm.player.AJMediaCodec> r5 = com.ss.ttm.player.AJMediaCodec.class
            monitor-enter(r5)
            boolean r0 = com.ss.ttm.player.AJMediaCodec.mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround     // Catch: java.lang.Throwable -> L7a
            if (r0 != 0) goto L1c
            int r4 = X.C1784820wRB.LIZ     // Catch: java.lang.Throwable -> L7a
            r2 = 27
            r3 = 1
            if (r4 > r2) goto L1a
            java.lang.String r1 = "dangal"
            java.lang.String r0 = X.C1784820wRB.LIZIZ     // Catch: java.lang.Throwable -> L7a
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L1e
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L7a
        L1a:
            com.ss.ttm.player.AJMediaCodec.mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L7a
        L1c:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            goto L77
        L1e:
            if (r4 >= r2) goto L1a
            java.lang.String r2 = X.C1784820wRB.LIZIZ     // Catch: java.lang.Throwable -> L7a
            int r1 = r2.hashCode()     // Catch: java.lang.Throwable -> L7a
            r0 = 99329(0x18401, float:1.3919E-40)
            if (r1 == r0) goto L3f
            r0 = 3351335(0x332327, float:4.69622E-39)
            if (r1 == r0) goto L36
            r0 = 1865889110(0x6f373556, float:5.6700236E28)
            if (r1 != r0) goto L52
            goto L48
        L36:
            java.lang.String r0 = "mido"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L52
            goto L50
        L3f:
            java.lang.String r0 = "deb"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L52
            goto L50
        L48:
            java.lang.String r0 = "santoni"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L52
        L50:
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L7a
        L52:
            java.lang.String r2 = X.C1784820wRB.LIZJ     // Catch: java.lang.Throwable -> L7a
            int r1 = r2.hashCode()     // Catch: java.lang.Throwable -> L7a
            r0 = 2006354(0x1e9d52, float:2.811501E-39)
            if (r1 == r0) goto L63
            r0 = 2006367(0x1e9d5f, float:2.811519E-39)
            if (r1 != r0) goto L1a
            goto L6c
        L63:
            java.lang.String r0 = "AFTA"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L1a
            goto L74
        L6c:
            java.lang.String r0 = "AFTN"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L1a
        L74:
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L7a
            goto L1a
        L77:
            boolean r0 = com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround
            return r0
        L7a:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaCodec.codecNeedsSetOutputSurfaceWorkaround():boolean");
    }

    private void createDummySurface() {
        DummySurface dummySurfacePoll;
        boolean z = false;
        if (DummySurface.j && (dummySurfacePoll = DummySurface.i.poll()) != null) {
            dummySurfacePoll.d = false;
        } else {
            HandlerThreadC1784780wR7 handlerThreadC1784780wR7 = new HandlerThreadC1784780wR7();
            ThreadMethodProxy.start(handlerThreadC1784780wR7);
            TransmitHandler transmitHandler = new TransmitHandler(handlerThreadC1784780wR7.getLooper(), handlerThreadC1784780wR7);
            QmiHandler.setName2(transmitHandler, "DummySurface$DummySurfaceThread_init_handler");
            TransmitHandler transmitHandler2 = transmitHandler;
            handlerThreadC1784780wR7.c = transmitHandler2;
            handlerThreadC1784780wR7.b = new EGLSurfaceTexture(transmitHandler2);
            synchronized (handlerThreadC1784780wR7) {
                handlerThreadC1784780wR7.c.obtainMessage(1, 0, 0).sendToTarget();
                while (handlerThreadC1784780wR7.f == null && handlerThreadC1784780wR7.e == null && handlerThreadC1784780wR7.d == null) {
                    try {
                        handlerThreadC1784780wR7.wait();
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.dum", "in", "java/lang/InterruptedException", ProfileManager.VERSION);
                        z = true;
                    }
                }
            }
            if (z) {
                ThreadMethodProxy.currentThread().interrupt();
            }
            RuntimeException runtimeException = handlerThreadC1784780wR7.e;
            if (runtimeException == null) {
                Error error = handlerThreadC1784780wR7.d;
                if (error == null) {
                    dummySurfacePoll = handlerThreadC1784780wR7.f;
                    dummySurfacePoll.getClass();
                } else {
                    throw error;
                }
            } else {
                throw runtimeException;
            }
        }
        this.mDummySurface = dummySurfacePoll;
    }

    private boolean isHisiByteVC1BlockList() {
        String property = getProperty("ro.board.platform", null);
        if (C1784820wRB.LIZ == 26 && property != null) {
            if (property.startsWith("kirin960") || property.startsWith("hi3660")) {
                try {
                    if (Double.parseDouble(getProperty("ro.config.hw_codec_support", "0.0")) < 0.18041d) {
                        return true;
                    }
                    return false;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "isHisiByteVC1BlockList", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    C0IQJ.LIZLLL(this, "JAJMediaCodec", "vendor property abnormal");
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int flush() {
        C0IQJ.LIZIZ(this, "flush");
        try {
            this.mMediaCodec.flush();
            releaseBlockHashMap();
            int i = this.mMcMode;
            if (i == 1) {
                synchronized (mAsyncLock) {
                    this.mPendingFlushCount++;
                    this.mAsyncHandler.post(new RunnableC1784830wRC(this));
                }
            } else if (i == 2) {
                this.mPendingFlushCount++;
                this.mAsyncHandler.post(new RunnableC1784810wRA(this));
            }
            C0IQJ.LIZIZ(this, "flush done");
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "flu", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public int getFormatHeight() {
        MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                if (mediaFormat.containsKey("crop-right") && this.mOutputMediaFormat.containsKey("crop-left") && this.mOutputMediaFormat.containsKey("crop-bottom") && this.mOutputMediaFormat.containsKey("crop-top")) {
                    return (this.mOutputMediaFormat.getInteger("crop-bottom") - this.mOutputMediaFormat.getInteger("crop-top")) + 1;
                }
                return this.mOutputMediaFormat.getInteger("height");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "getFormatHeight", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public int getFormatWidth() {
        MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                if (mediaFormat.containsKey("crop-right") && this.mOutputMediaFormat.containsKey("crop-left") && this.mOutputMediaFormat.containsKey("crop-bottom") && this.mOutputMediaFormat.containsKey("crop-top")) {
                    return (this.mOutputMediaFormat.getInteger("crop-right") - this.mOutputMediaFormat.getInteger("crop-left")) + 1;
                }
                return this.mOutputMediaFormat.getInteger("width");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "getFormatWidth", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public int start() {
        C0IQJ.LIZIZ(this, "start");
        try {
            this.mMediaCodec.start();
            if (this.mMcMode == 0) {
                this.mInputBuffers = this.mMediaCodec.getInputBuffers();
                if (C1784820wRB.LIZ >= 21) {
                    this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                }
            } else {
                this.mInputBuffers = null;
                this.mOutputBuffers = null;
            }
            this.mInputBuffersValid = true;
            this.mBufferInfo = new MediaCodec.BufferInfo();
            C0IQJ.LIZIZ(this, "start end");
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "st", "java/lang/Exception", ProfileManager.VERSION);
            C0IQJ.LIZ(this, "JAJMediaCodec", "start failed, exception = " + e);
            handleCodecException(e);
            return -1;
        }
    }

    public int stop() {
        if (this.mHandleStopAsync == 1) {
            C0IQJ.LIZIZ(this, "stop async");
            this.mInputBuffersValid = false;
            this.mStopAsync = true;
            return 0;
        }
        if (!this.mInputBuffersValid) {
            return 0;
        }
        C0IQJ.LIZIZ(this, "stop");
        try {
            this.mInputBuffersValid = false;
            this.mMediaCodec.stop();
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "sto", "java/lang/Exception", ProfileManager.VERSION);
            C0IQJ.LIZ(this, "JAJMediaCodec", "stop failed, exception = " + e);
            handleCodecException(e);
            return -1;
        }
    }

    public AJMediaCodec() {
        boolean z = false;
        if (!mIsInitDetected) {
            if (C1784820wRB.LIZLLL.toLowerCase(Locale.US).startsWith("mt") && C1784820wRB.LIZ < 26) {
                z = true;
            }
            mNeedByteVC1WorkAround = z;
            if (isHisiByteVC1BlockList() || isMtkByteVC1BlockList()) {
                mIsByteVC1Blocklist = true;
            }
        }
        codecNeedsSetOutputSurfaceWorkaround();
        mIsInitDetected = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JAJMediaCodec#^workaround:");
        sb.append(mDeviceNeedsSetOutputSurfaceWorkaround);
        C0IQJ.LIZJ(this, "JAJMediaCodec", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void close() {
        /*
            r7 = this;
            java.lang.String r0 = "~JAJMediaCodec#{"
            X.C0IQJ.LIZIZ(r7, r0)
            android.media.MediaCodec r6 = r7.mMediaCodec
            if (r6 == 0) goto L8e
            int r0 = r7.mHandleStopAsync
            if (r0 != 0) goto L25
            r7.stop()
        L11:
            r4 = 0
            r7.mInputBuffers = r4
            r7.mOutputBuffers = r4
            int r2 = r7.mMcMode
            r1 = 23
            r3 = 1
            if (r2 != r3) goto L45
            int r0 = X.C1784820wRB.LIZ
            if (r0 < r1) goto L80
            java.lang.Object r2 = com.ss.ttm.player.AJMediaCodec.mAsyncLock
            monitor-enter(r2)
            goto L30
        L25:
            boolean r0 = r7.mStopAsync
            if (r0 == 0) goto L11
            r7.stopCodec(r6)
            r0 = 0
            r7.mStopAsync = r0
            goto L11
        L30:
            android.os.HandlerThread r0 = r7.mAsyncThread     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L37
            r0.quit()     // Catch: java.lang.Throwable -> L42
        L37:
            long r0 = r7.mHandler     // Catch: java.lang.Throwable -> L42
            _clearBufferIndex(r0)     // Catch: java.lang.Throwable -> L42
            r7.mCodecIsClosed = r3     // Catch: java.lang.Throwable -> L42
            r7.mMediaCodec = r4     // Catch: java.lang.Throwable -> L42
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
            goto L82
        L42:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
            throw r0
        L45:
            r0 = 2
            if (r2 != r0) goto L80
            int r0 = X.C1784820wRB.LIZ
            if (r0 < r1) goto L53
            android.os.HandlerThread r0 = r7.mAsyncThread
            if (r0 == 0) goto L53
            r0.quit()
        L53:
            r7.mCodecIsClosed = r3
            r7.mMediaCodec = r4
            X.0wRG r0 = new X.0wRG     // Catch: java.lang.Throwable -> L60
            r0.<init>()     // Catch: java.lang.Throwable -> L60
            X.C1A16.LIZ(r0)     // Catch: java.lang.Throwable -> L60
            goto L82
        L60:
            r4 = move-exception
            java.lang.String r3 = "c.s.ttm2.pl.AJMediaCodec"
            java.lang.String r2 = "clo"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "JAJMediaCodec"
            java.lang.String r0 = "onClosed in current thread"
            X.C0IQJ.LIZLLL(r7, r1, r0)
            java.lang.Object r2 = r7.mAsyncLock2
            monitor-enter(r2)
            long r0 = r7.mHandler     // Catch: java.lang.Throwable -> L7d
            _onClosed2(r0)     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7d
            goto L82
        L7d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7d
            throw r0
        L80:
            r7.mMediaCodec = r4
        L82:
            int r0 = com.ss.ttm.player.AJMediaCodec.mEnableMediaCodecSyncClose
            if (r0 <= 0) goto L97
            java.lang.String r0 = "sync releaseCodec"
            X.C0IQJ.LIZIZ(r7, r0)
            r7.releaseCodec(r6)
        L8e:
            java.lang.String r1 = "JAJMediaCodec"
            java.lang.String r0 = "~JAJMediaCodec#}"
            X.C0IQJ.LIZJ(r7, r1, r0)
            return
        L97:
            X.0wRD r5 = new X.0wRD
            r5.<init>()
            X.C1A16.LIZ(r5)     // Catch: java.lang.Throwable -> La0
            goto L8e
        La0:
            r4 = move-exception
            java.lang.String r3 = "c.s.ttm2.pl.AJMediaCodec"
            java.lang.String r2 = "clo"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "JAJMediaCodec"
            java.lang.String r0 = "new thread failed"
            X.C0IQJ.LIZLLL(r7, r1, r0)
            r5.run()
            goto L8e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaCodec.close():void");
    }

    public void setCreateCodecTimeoutMs(int i) {
        this.mCreateCodecTimeoutMs = i;
    }

    public void setEnableMediaCodecSyncClose(int i) {
        mEnableMediaCodecSyncClose = i;
    }

    public void setEnableVC1BlockList(int i) {
        mIsByteVC1BlocklistEnable = i;
    }

    public void setEnableCacheCodecAsync(int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mEnableCacheCodecAsync = z;
    }

    public int handleCodecException(Exception exc) {
        this.mExceptionInfo = exc.toString();
        if (C1784820wRB.LIZ >= 21) {
            return handleCodecExceptionV21(exc);
        }
        if (exc instanceof IllegalStateException) {
            return -10002;
        }
        return -10000;
    }

    public void setBlockMode(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttmn: EnableBlockModel ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.mEnableBlockMode = i;
    }

    public void setDowngradeSw(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttmn: downgradeSw ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.mDowngradeSw = i;
    }

    public void setHandleOutputBuffersChanged(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttmn: handleOutputBuffersChanged ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.mHandleOutputBuffersChanged = i;
    }

    public void setHandleStopAsync(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttmn: handleStopAsync ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.mHandleStopAsync = i;
    }

    public void setHandler(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttmn: setHandler ");
        sb.append(j);
        StringBuilderCache.release(sb);
        this.mHandler = j;
    }

    public void setSingleCodec(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttmn: EnableSingleCodec ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.mEnableSingleCodec = i;
    }

    public void setUseCodec2(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttmn: EnableUseCodec2 ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.mEnableUseCodec2 = i;
    }

    public static boolean codecNeedsFlushWorkaround(String str) {
        int i = C1784820wRB.LIZ;
        if (i >= 18) {
            if (i == 18) {
                if (!"OMX.SEC.avc.dec".equals(str) && !"OMX.SEC.avc.dec.secure".equals(str)) {
                    return false;
                }
                return true;
            }
            if (i != 19 || !C1784820wRB.LIZJ.startsWith("SM-G800")) {
                return false;
            }
            if (!"OMX.Exynos.avc.dec".equals(str) && !"OMX.Exynos.avc.dec.secure".equals(str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    private void stopCodec(MediaCodec mediaCodec) {
        if (mediaCodec == null) {
            return;
        }
        try {
            mediaCodec.stop();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "stopCodec", "java/lang/Exception", ProfileManager.VERSION);
            C0IQJ.LIZLLL(this, "JAJMediaCodec", "stop failed, exception = " + e);
        }
        C0IQJ.LIZIZ(this, "codec stop end");
    }

    public void decodeFRC(int i) {
        if (this.mMediaCodec != null && this.mInputBuffersValid && C1784820wRB.LIZ >= 23) {
            Bundle bundle = new Bundle();
            bundle.putInt("vivo.video-dec.dynamic-frc", i);
            try {
                this.mMediaCodec.setParameters(bundle);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "decodeFRC", "java/lang/Exception", ProfileManager.VERSION);
                C0IQJ.LIZLLL(this, "JAJMediaCodec", "setParameters failed ret = " + e);
            }
        }
    }

    public int dequeueInputBuffer(long j) {
        try {
            return this.mMediaCodec.dequeueInputBuffer(j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "dequeueInputBuffer", "java/lang/Exception", ProfileManager.VERSION);
            C0IQJ.LIZ(this, "JAJMediaCodec", "dequeueInputBuffer failed, exception: " + e);
            return handleCodecException(e);
        }
    }

    public ByteBuffer getInputBuffer(int i) {
        if (this.mInputBuffersValid) {
            try {
                return this.mMediaCodec.getInputBuffer(i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "getInputBuffer", "java/lang/Exception", ProfileManager.VERSION);
                C0IQJ.LIZ(this, "JAJMediaCodec", "getInputBuffer failed, exception = " + e);
            }
        }
        return null;
    }

    public void hisiFrenquenceChange(int i) {
        if (this.mMediaCodec != null && this.mInputBuffersValid && C1784820wRB.LIZ >= 23) {
            Bundle bundle = new Bundle();
            bundle.putInt("vendor.hisi-ext-frequence-request-video-dec.video-scene-for-frequence-req", i);
            try {
                this.mMediaCodec.setParameters(bundle);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "hisiFrenquenceChange", "java/lang/Exception", ProfileManager.VERSION);
                C0IQJ.LIZLLL(this, "JAJMediaCodec", "setParameters failed ret = " + e);
            }
        }
    }

    public void importanceChange(int i) {
        if (this.mMediaCodec != null && this.mInputBuffersValid && C1784820wRB.LIZ >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", i);
            try {
                this.mMediaCodec.setParameters(bundle);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "importanceChange", "java/lang/Exception", ProfileManager.VERSION);
                C0IQJ.LIZLLL(this, "JAJMediaCodec", "setParameters failed ret = " + e);
            }
        }
    }

    public ByteBuffer getInputBufferByQueueRequest(int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            if (this.mBlockHashMap.get(Integer.valueOf(i)) != null && this.mBlockHashMap.get(Integer.valueOf(i)).isMappable()) {
                return this.mBlockHashMap.get(Integer.valueOf(i)).map();
            }
            MediaCodec.LinearBlock linearBlockObtain = MediaCodec.LinearBlock.obtain(1048576, new String[]{this.mMediaCodec.getName()});
            this.mBlockHashMap.put(Integer.valueOf(i), linearBlockObtain);
            return linearBlockObtain.map();
        }
        return null;
    }

    public int handleCodecExceptionV21(Exception exc) {
        if (exc instanceof MediaCodec.CodecException) {
            MediaCodec.CodecException codecException = (MediaCodec.CodecException) exc;
            if (C1784820wRB.LIZ >= 23) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception codecExc isRecoverable: ");
                sb.append(codecException.isRecoverable());
                sb.append(", errorcode: ");
                sb.append(codecException.getErrorCode());
                StringBuilderCache.release(sb);
                if (!codecException.isRecoverable() && codecException.getErrorCode() != 1100 && codecException.getErrorCode() != 1101) {
                    return -10001;
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("exception codecExc isRecoverable: ");
                sb2.append(codecException.isRecoverable());
                StringBuilderCache.release(sb2);
                if (!codecException.isRecoverable()) {
                    return -10001;
                }
            }
        }
        if (exc instanceof IllegalStateException) {
            return -10002;
        }
        return -10000;
    }

    public void onFlushCompleted(Runnable runnable) {
        Object obj;
        if (this.mMcMode == 2) {
            obj = this.mAsyncLock2;
        } else {
            obj = mAsyncLock;
        }
        synchronized (obj) {
            if (this.mCodecIsClosed) {
                return;
            }
            int i = this.mPendingFlushCount - 1;
            this.mPendingFlushCount = i;
            if (i > 0) {
                return;
            }
            if (i < 0) {
                return;
            }
            if (this.mMcMode == 2) {
                _clearBufferIndex2(this.mHandler);
            } else {
                _clearBufferIndex(this.mHandler);
            }
            try {
                runnable.run();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "onFlushCompleted", "java/lang/Exception", ProfileManager.VERSION);
                if (e instanceof IllegalStateException) {
                    if (this.mMcMode == 2) {
                        _onError2(this.mHandler, -10002, "onFlushCompleted exception");
                    } else {
                        _onError(this.mHandler);
                    }
                } else {
                    C0IQJ.LIZ(this, "JAJMediaCodec", e.toString());
                }
            }
        }
    }

    public int setCallback(int i) {
        if (i != 0) {
            try {
                MediaCodec.Callback callback = new MediaCodec.Callback() { // from class: X.0wR9
                    @Override // android.media.MediaCodec.Callback
                    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i2) {
                        Object obj;
                        AJMediaCodec aJMediaCodec = this.LIZ;
                        if (mediaCodec == aJMediaCodec.mMediaCodec) {
                            if (aJMediaCodec.mMcMode == 2) {
                                obj = aJMediaCodec.mAsyncLock2;
                            } else {
                                obj = AJMediaCodec.mAsyncLock;
                            }
                            synchronized (obj) {
                                if (this.LIZ.mCodecIsClosed) {
                                    return;
                                }
                                AJMediaCodec aJMediaCodec2 = this.LIZ;
                                if (aJMediaCodec2.mMcMode == 2) {
                                    AJMediaCodec._onEmptyBuffer2(aJMediaCodec2.mHandler, i2);
                                } else {
                                    AJMediaCodec._onEmptyBuffer(aJMediaCodec2.mHandler, i2);
                                }
                            }
                        }
                    }

                    @Override // android.media.MediaCodec.Callback
                    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
                        Object obj;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ttmn: ");
                        sb.append(codecException);
                        sb.append(" closed = ");
                        sb.append(this.LIZ.mCodecIsClosed);
                        C0IQJ.LIZ(this, "JAJMediaCodec", StringBuilderCache.release(sb));
                        AJMediaCodec aJMediaCodec = this.LIZ;
                        if (aJMediaCodec.mMcMode == 2) {
                            obj = aJMediaCodec.mAsyncLock2;
                        } else {
                            obj = AJMediaCodec.mAsyncLock;
                        }
                        synchronized (obj) {
                            if (this.LIZ.mCodecIsClosed) {
                                return;
                            }
                            AJMediaCodec aJMediaCodec2 = this.LIZ;
                            if (aJMediaCodec2.mMcMode == 2) {
                                int iHandleCodecException = aJMediaCodec2.handleCodecException(codecException);
                                AJMediaCodec aJMediaCodec3 = this.LIZ;
                                AJMediaCodec._onError2(aJMediaCodec3.mHandler, iHandleCodecException, aJMediaCodec3.mExceptionInfo);
                            } else {
                                AJMediaCodec._onError(aJMediaCodec2.mHandler);
                            }
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc A[Catch: Exception -> 0x0151, TryCatch #2 {Exception -> 0x0151, blocks: (B:7:0x0029, B:9:0x0038, B:11:0x0040, B:13:0x0048, B:15:0x0050, B:19:0x005b, B:21:0x0061, B:22:0x0070, B:24:0x0078, B:25:0x0087, B:27:0x0091, B:37:0x00b6, B:39:0x00c4, B:41:0x00cc, B:45:0x00d8, B:48:0x00f0, B:50:0x00fc, B:51:0x0102, B:53:0x0110, B:54:0x0116, B:47:0x00e8, B:46:0x00e1, B:38:0x00be, B:28:0x0098, B:29:0x009f, B:55:0x0118, B:57:0x0120, B:59:0x012c, B:60:0x0132, B:62:0x0140, B:63:0x0146), top: B:103:0x0029 }] */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1 A[Catch: Exception -> 0x0151, TryCatch #2 {Exception -> 0x0151, blocks: (B:7:0x0029, B:9:0x0038, B:11:0x0040, B:13:0x0048, B:15:0x0050, B:19:0x005b, B:21:0x0061, B:22:0x0070, B:24:0x0078, B:25:0x0087, B:27:0x0091, B:37:0x00b6, B:39:0x00c4, B:41:0x00cc, B:45:0x00d8, B:48:0x00f0, B:50:0x00fc, B:51:0x0102, B:53:0x0110, B:54:0x0116, B:47:0x00e8, B:46:0x00e1, B:38:0x00be, B:28:0x0098, B:29:0x009f, B:55:0x0118, B:57:0x0120, B:59:0x012c, B:60:0x0132, B:62:0x0140, B:63:0x0146), top: B:103:0x0029 }] */
                    /* JADX WARN: Removed duplicated region for block: B:50:0x00fc A[Catch: Exception -> 0x0151, TryCatch #2 {Exception -> 0x0151, blocks: (B:7:0x0029, B:9:0x0038, B:11:0x0040, B:13:0x0048, B:15:0x0050, B:19:0x005b, B:21:0x0061, B:22:0x0070, B:24:0x0078, B:25:0x0087, B:27:0x0091, B:37:0x00b6, B:39:0x00c4, B:41:0x00cc, B:45:0x00d8, B:48:0x00f0, B:50:0x00fc, B:51:0x0102, B:53:0x0110, B:54:0x0116, B:47:0x00e8, B:46:0x00e1, B:38:0x00be, B:28:0x0098, B:29:0x009f, B:55:0x0118, B:57:0x0120, B:59:0x012c, B:60:0x0132, B:62:0x0140, B:63:0x0146), top: B:103:0x0029 }] */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x0110 A[Catch: Exception -> 0x0151, TryCatch #2 {Exception -> 0x0151, blocks: (B:7:0x0029, B:9:0x0038, B:11:0x0040, B:13:0x0048, B:15:0x0050, B:19:0x005b, B:21:0x0061, B:22:0x0070, B:24:0x0078, B:25:0x0087, B:27:0x0091, B:37:0x00b6, B:39:0x00c4, B:41:0x00cc, B:45:0x00d8, B:48:0x00f0, B:50:0x00fc, B:51:0x0102, B:53:0x0110, B:54:0x0116, B:47:0x00e8, B:46:0x00e1, B:38:0x00be, B:28:0x0098, B:29:0x009f, B:55:0x0118, B:57:0x0120, B:59:0x012c, B:60:0x0132, B:62:0x0140, B:63:0x0146), top: B:103:0x0029 }] */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x014d  */
                    /* JADX WARN: Removed duplicated region for block: B:67:0x014f  */
                    @Override // android.media.MediaCodec.Callback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onOutputFormatChanged(android.media.MediaCodec r19, android.media.MediaFormat r20) {
                        /*
                            Method dump skipped, instructions count: 505
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1784800wR9.onOutputFormatChanged(android.media.MediaCodec, android.media.MediaFormat):void");
                    }

                    @Override // android.media.MediaCodec.Callback
                    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i2, MediaCodec.BufferInfo bufferInfo) {
                        Object obj;
                        AJMediaCodec aJMediaCodec = this.LIZ;
                        if (mediaCodec == aJMediaCodec.mMediaCodec) {
                            if (aJMediaCodec.mMcMode == 2) {
                                obj = aJMediaCodec.mAsyncLock2;
                            } else {
                                obj = AJMediaCodec.mAsyncLock;
                            }
                            synchronized (obj) {
                                if (this.LIZ.mCodecIsClosed) {
                                    return;
                                }
                                AJMediaCodec aJMediaCodec2 = this.LIZ;
                                if (aJMediaCodec2.mMcMode == 2) {
                                    AJMediaCodec._onFilledBuffer2(aJMediaCodec2.mHandler, i2, bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                                } else {
                                    AJMediaCodec._onFilledBuffer(aJMediaCodec2.mHandler, i2, bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                                }
                            }
                        }
                    }
                };
                if (C1784820wRB.LIZ < 23) {
                    this.mMediaCodec.setCallback(callback);
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "AJMediaCodec_setCallback_mAsyncHandler");
                    this.mAsyncHandler = transmitHandler;
                } else {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("mc_async");
                    this.mAsyncThread = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler2 = new TransmitHandler(this.mAsyncThread.getLooper());
                    QmiHandler.setName2(transmitHandler2, "AJMediaCodec_setCallback_mAsyncHandler");
                    TransmitHandler transmitHandler3 = transmitHandler2;
                    this.mAsyncHandler = transmitHandler3;
                    this.mMediaCodec.setCallback(callback, transmitHandler3);
                }
                return 0;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "secal1", "java/lang/Exception", ProfileManager.VERSION);
                C0IQJ.LIZ(this, "JAJMediaCodec", "failed to set callback, exception = " + e);
                return -1;
            }
        }
        return 0;
    }

    public int setOutputSurface(Surface surface) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOutputSurface surface = ");
        sb.append(surface);
        C0IQJ.LIZIZ(this, StringBuilderCache.release(sb));
        if (!mDeviceNeedsSetOutputSurfaceWorkaround && this.mInputBuffersValid) {
            if (surface == null) {
                if (this.mDummySurface == null) {
                    createDummySurface();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("use dummy surface = ");
                sb2.append(this.mDummySurface);
                C0IQJ.LIZIZ(this, StringBuilderCache.release(sb2));
                surface = this.mDummySurface;
            }
            return setOutputSurfaceV23(this.mMediaCodec, surface);
        }
        return -1;
    }

    public void speedEnhance(float f) {
        if (this.mMediaCodec != null && this.mInputBuffersValid && C1784820wRB.LIZ >= 23) {
            if (f > 30.0f || (this.mMCOperatingRateMode == 1 && f >= 0.0f)) {
                Bundle bundle = new Bundle();
                bundle.putFloat("operating-rate", f);
                try {
                    this.mMediaCodec.setParameters(bundle);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "speedEnhance", "java/lang/Exception", ProfileManager.VERSION);
                    C0IQJ.LIZLLL(this, "JAJMediaCodec", "setParameters failed ret = " + e);
                }
            }
        }
    }

    public int write(AJMediaCodecFrame aJMediaCodecFrame) throws MediaCodec.CryptoException {
        if (aJMediaCodecFrame != null && aJMediaCodecFrame.data != null) {
            try {
                int iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(30000L);
                if (iDequeueInputBuffer >= 0) {
                    this.mInputBuffers[iDequeueInputBuffer].put(aJMediaCodecFrame.data);
                    this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, aJMediaCodecFrame.size, aJMediaCodecFrame.pts, 0);
                    return 0;
                }
                if (iDequeueInputBuffer != -1) {
                    return -1;
                }
                return 4;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "wr", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("write meet exception =");
                sb.append(e);
                C0IQJ.LIZ(this, "JAJMediaCodec", StringBuilderCache.release(sb));
            }
        }
        return -1;
    }

    public int com_ss_ttm_player_AJMediaCodec__createByCodecName$___twin___(String str) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createByCodecName = ");
        sb.append(str);
        C0IQJ.LIZIZ(this, StringBuilderCache.release(sb));
        try {
            boolean z2 = true;
            if (this.mEnableSingleCodec == 1) {
                try {
                    ReentrantLock reentrantLock = mSingleCodecLock;
                    reentrantLock.lock();
                    if (mCodecInstanceNums > 0) {
                        mSingleCodecCond.await(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS);
                    }
                    if (mCodecInstanceNums > 0) {
                        C0IQJ.LIZLLL(this, "JAJMediaCodec", "already create a media codec");
                        reentrantLock.unlock();
                        return -1;
                    }
                    long j = this.mCreateCodecTimeoutMs;
                    if (mEnableMediaCodecSyncClose > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    MediaCodec mediaCodecLIZ = C1784900wRJ.LIZ(j, str, z);
                    this.mMediaCodec = mediaCodecLIZ;
                    if (mediaCodecLIZ != null) {
                        mCodecInstanceNums++;
                    }
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    mSingleCodecLock.unlock();
                    throw th;
                }
            } else {
                long j2 = this.mCreateCodecTimeoutMs;
                if (mEnableMediaCodecSyncClose <= 0) {
                    z2 = false;
                }
                this.mMediaCodec = C1784900wRJ.LIZ(j2, str, z2);
            }
            if (this.mMediaCodec == null) {
                return -1;
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "com_ss_ttm_player_AJMediaCodec__createByCodecName$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            handleCodecException(e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createByCodecName failed, exception = ");
            sb2.append(e);
            C0IQJ.LIZ(this, "JAJMediaCodec", StringBuilderCache.release(sb2));
            return -1;
        }
    }

    public void releaseCodec(MediaCodec mediaCodec) {
        ReentrantLock reentrantLock;
        ReentrantLock reentrantLock2;
        if (mediaCodec == null) {
            return;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "relcod1", "java/lang/Exception", ProfileManager.VERSION);
            reentrantLock = mSingleCodecLock;
        }
        try {
            try {
                mediaCodec.release();
                if (this.mDummySurface != null) {
                    C0IQJ.LIZIZ(this, "release dummy surface:" + this.mDummySurface);
                    this.mDummySurface.release();
                    this.mDummySurface = null;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.ttm2.pl.AJMediaCodec", "relcod1", "java/lang/Exception", ProfileManager.VERSION);
                C0IQJ.LIZLLL(this, "JAJMediaCodec", "release failed, exception = " + e2);
                if (this.mDummySurface != null) {
                    C0IQJ.LIZIZ(this, "release dummy surface:" + this.mDummySurface);
                    this.mDummySurface.release();
                    this.mDummySurface = null;
                }
                if (this.mEnableSingleCodec == 1) {
                    try {
                        reentrantLock = mSingleCodecLock;
                        reentrantLock.lock();
                        mCodecInstanceNums--;
                        mSingleCodecCond.signal();
                    } finally {
                    }
                }
            }
            if (this.mEnableSingleCodec == 1) {
                try {
                    reentrantLock = mSingleCodecLock;
                    reentrantLock.lock();
                    mCodecInstanceNums--;
                    mSingleCodecCond.signal();
                    reentrantLock.unlock();
                } finally {
                }
            }
            releaseBlockHashMap();
            C0IQJ.LIZIZ(this, "codec release end");
        } catch (Throwable th) {
            if (this.mDummySurface != null) {
                C0IQJ.LIZIZ(this, "release dummy surface:" + this.mDummySurface);
                this.mDummySurface.release();
                this.mDummySurface = null;
            }
            if (this.mEnableSingleCodec == 1) {
                try {
                    try {
                        reentrantLock2 = mSingleCodecLock;
                        reentrantLock2.lock();
                        mCodecInstanceNums--;
                        mSingleCodecCond.signal();
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.ttm2.pl.AJMediaCodec", "relcod1", "java/lang/Exception", ProfileManager.VERSION);
                        reentrantLock2 = mSingleCodecLock;
                    }
                    reentrantLock2.unlock();
                } finally {
                }
            }
            releaseBlockHashMap();
            C0IQJ.LIZIZ(this, "codec release end");
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02d0 A[Catch: all -> 0x0392, TryCatch #0 {, blocks: (B:20:0x0071, B:22:0x007a, B:24:0x007e, B:27:0x0088, B:29:0x0092, B:31:0x0096, B:34:0x00a0, B:36:0x00a8, B:39:0x00b2, B:41:0x00b8, B:44:0x00c3, B:46:0x00c9, B:48:0x00d0, B:50:0x00ef, B:52:0x00f7, B:54:0x00ff, B:56:0x0107, B:58:0x0110, B:66:0x0125, B:68:0x012b, B:70:0x012f, B:72:0x0137, B:74:0x013d, B:76:0x0146, B:78:0x014f, B:80:0x0153, B:109:0x01cf, B:81:0x0158, B:83:0x015e, B:85:0x0166, B:87:0x016e, B:88:0x0173, B:90:0x0179, B:92:0x0190, B:94:0x0198, B:96:0x01a0, B:98:0x01a8, B:100:0x01b0, B:102:0x01b8, B:104:0x01c0, B:106:0x01c8, B:110:0x01d5, B:112:0x01db, B:114:0x01e3, B:116:0x0208, B:118:0x020e, B:121:0x021a, B:122:0x0222, B:123:0x0225, B:61:0x0116, B:63:0x011f, B:124:0x022a, B:125:0x022e, B:127:0x0234, B:130:0x0237, B:131:0x0264, B:133:0x026a, B:135:0x0274, B:180:0x035a, B:141:0x027e, B:144:0x0283, B:147:0x0297, B:153:0x02a9, B:158:0x02b2, B:160:0x02bc, B:169:0x02d9, B:176:0x030a, B:178:0x0310, B:179:0x033f, B:163:0x02c5, B:166:0x02d0, B:150:0x02a0, B:184:0x0365, B:185:0x0382, B:186:0x038e, B:188:0x0390), top: B:193:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0300 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0125 A[Catch: all -> 0x0392, TryCatch #0 {, blocks: (B:20:0x0071, B:22:0x007a, B:24:0x007e, B:27:0x0088, B:29:0x0092, B:31:0x0096, B:34:0x00a0, B:36:0x00a8, B:39:0x00b2, B:41:0x00b8, B:44:0x00c3, B:46:0x00c9, B:48:0x00d0, B:50:0x00ef, B:52:0x00f7, B:54:0x00ff, B:56:0x0107, B:58:0x0110, B:66:0x0125, B:68:0x012b, B:70:0x012f, B:72:0x0137, B:74:0x013d, B:76:0x0146, B:78:0x014f, B:80:0x0153, B:109:0x01cf, B:81:0x0158, B:83:0x015e, B:85:0x0166, B:87:0x016e, B:88:0x0173, B:90:0x0179, B:92:0x0190, B:94:0x0198, B:96:0x01a0, B:98:0x01a8, B:100:0x01b0, B:102:0x01b8, B:104:0x01c0, B:106:0x01c8, B:110:0x01d5, B:112:0x01db, B:114:0x01e3, B:116:0x0208, B:118:0x020e, B:121:0x021a, B:122:0x0222, B:123:0x0225, B:61:0x0116, B:63:0x011f, B:124:0x022a, B:125:0x022e, B:127:0x0234, B:130:0x0237, B:131:0x0264, B:133:0x026a, B:135:0x0274, B:180:0x035a, B:141:0x027e, B:144:0x0283, B:147:0x0297, B:153:0x02a9, B:158:0x02b2, B:160:0x02bc, B:169:0x02d9, B:176:0x030a, B:178:0x0310, B:179:0x033f, B:163:0x02c5, B:166:0x02d0, B:150:0x02a0, B:184:0x0365, B:185:0x0382, B:186:0x038e, B:188:0x0390), top: B:193:0x0071 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String com_ss_ttm_player_AJMediaCodec__getBestCodecName$___twin___(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 917
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaCodec.com_ss_ttm_player_AJMediaCodec__getBestCodecName$___twin___(java.lang.String):java.lang.String");
    }

    public static int ceilDivide(int i, int i2) {
        return ((i + i2) - 1) / i2;
    }

    public static int com_ss_ttm_player_AJMediaCodec_com_ss_android_ugc_aweme_lancet_AJMediaCodecLancet_createByCodecName(AJMediaCodec aJMediaCodec, String str) {
        String str2;
        int iCom_ss_ttm_player_AJMediaCodec__createByCodecName$___twin___ = aJMediaCodec.com_ss_ttm_player_AJMediaCodec__createByCodecName$___twin___(str);
        if (iCom_ss_ttm_player_AJMediaCodec__createByCodecName$___twin___ < 0 && (str2 = AJMediaCodecLancet.codecNameToTypeMap.get(str)) != null) {
            C393601Yd.LIZIZ(str2);
            AJMediaCodecLancet.codecNameToTypeMap.remove(str);
        }
        return iCom_ss_ttm_player_AJMediaCodec__createByCodecName$___twin___;
    }

    public static String com_ss_ttm_player_AJMediaCodec_com_ss_android_ugc_aweme_lancet_AJMediaCodecLancet_getBestCodecName(AJMediaCodec aJMediaCodec, String str) {
        String strLIZJ = C393601Yd.LIZJ(str);
        if (strLIZJ != null) {
            AJMediaCodecLancet.codecNameToTypeMap.put(strLIZJ, str);
            return strLIZJ;
        }
        String strCom_ss_ttm_player_AJMediaCodec__getBestCodecName$___twin___ = aJMediaCodec.com_ss_ttm_player_AJMediaCodec__getBestCodecName$___twin___(str);
        if (strCom_ss_ttm_player_AJMediaCodec__getBestCodecName$___twin___ != null) {
            C393601Yd.LIZLLL(str, strCom_ss_ttm_player_AJMediaCodec__getBestCodecName$___twin___);
            AJMediaCodecLancet.codecNameToTypeMap.put(strCom_ss_ttm_player_AJMediaCodec__getBestCodecName$___twin___, str);
        }
        return strCom_ss_ttm_player_AJMediaCodec__getBestCodecName$___twin___;
    }

    public void setMode(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttmn: mode ");
        sb.append(i);
        sb.append(", memcpyCrash ");
        sb.append(i2);
        StringBuilderCache.release(sb);
        this.mMcMode = i;
        this.mFixedMemcpyCrash = i2;
    }

    public static String getProperty(String str, String str2) {
        try {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str, str2});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "getProperty", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    private int renderOutputBufferV21(int i, long j) {
        try {
            this.mMediaCodec.releaseOutputBuffer(i, j);
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "renderOutputBufferV21", "java/lang/Exception", ProfileManager.VERSION);
            C0IQJ.LIZ(this, "JAJMediaCodec", "releaseOutputBufferV21 failed, exception = " + e);
            return -10000;
        }
    }

    private int setOutputSurfaceV23(MediaCodec mediaCodec, Surface surface) {
        try {
            mediaCodec.setOutputSurface(surface);
            if (this.mMcMode == 1 && this.mFixedMemcpyCrash == 1) {
                synchronized (mAsyncLock) {
                    this.mAsyncHandler.post(new Runnable() { // from class: X.0wRH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.onSetSurfaceCompleted();
                        }
                    });
                }
            }
            if (this.mMcMode == 2 && this.mFixedMemcpyCrash == 1) {
                this.mAsyncHandler.post(new Runnable() { // from class: X.0wRI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.onSetSurfaceCompleted();
                    }
                });
                return 0;
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "setOutputSurfaceV23", "java/lang/Exception", ProfileManager.VERSION);
            C0IQJ.LIZ(this, "JAJMediaCodec", "setOutputSurface failed, exception = " + e);
            handleCodecException(e);
            DummySurface dummySurface = this.mDummySurface;
            if (dummySurface != null) {
                if (surface == dummySurface) {
                    dummySurface.e = true;
                    dummySurface.f = true;
                } else {
                    dummySurface.f = true;
                }
            }
            if (e instanceof IllegalArgumentException) {
                return -10003;
            }
            return -1;
        }
    }

    public void setIntOption(int i, int i2) {
        switch (i) {
            case 1:
                this.mMCOperatingRateMode = i2;
                break;
            case 2:
                this.mMCPriority = i2;
                break;
            case 3:
                this.mEnableMCVppLevel = i2;
                break;
            case 4:
                this.mMCVppLevel = i2;
                break;
            case 5:
                this.mEnableMCVppDebug = i2;
                break;
            case 7:
                this.mHisiFrequenceValue = i2;
                break;
            case 8:
                this.mEnableQcomOrder = i2;
                break;
            case 9:
                this.mEnableQcomSliceDelivery = i2;
                break;
            case 10:
                this.mEnableQcomTimestampReorder = i2;
                break;
            case 11:
                this.mEnableQcomCpuAffinityMask = i2;
                break;
            case 12:
                this.mQcomCpuAffinityMaskValue = i2;
                break;
            case 13:
                this.mEnableQcomEarlyNotify = i2;
                break;
            case 14:
                this.mQcomEarlyNotifyValue = i2;
                break;
            case 15:
                this.mEnableLowLatency = i2;
                break;
            case 16:
                this.mEnableHisiLowLatency = i2;
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                this.mDecoderType = i2;
                break;
            case 18:
                this.mLowLatencyType = i2;
                break;
            case 19:
                this.mEnableSetVideoScalingMode = i2;
                break;
            case 20:
                this.mMCOperatingRateBeforeOpen = i2;
                break;
            case 21:
                this.mImportanceValue = i2;
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                this.mDisableAllowFrameDrop = i2;
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                this.mSpecifyMaxInputSize = i2;
                break;
        }
    }

    public int read(AJMediaCodecFrame aJMediaCodecFrame, long j) {
        do {
            try {
                int iDequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(this.mBufferInfo, j);
                if (iDequeueOutputBuffer < 0) {
                    if (iDequeueOutputBuffer == -3) {
                        try {
                            if (this.mEnableSetVideoScalingMode > 0) {
                                this.mMediaCodec.setVideoScalingMode(2);
                            }
                            this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "rea", "java/lang/Exception", ProfileManager.VERSION);
                            C0IQJ.LIZ(this, "JAJMediaCodec", "getOutputBuffers failed, exception = " + e);
                            return handleCodecException(e);
                        }
                    } else {
                        if (iDequeueOutputBuffer == -2) {
                            try {
                                if (this.mEnableSetVideoScalingMode > 0) {
                                    this.mMediaCodec.setVideoScalingMode(2);
                                }
                                this.mOutputMediaFormat = this.mMediaCodec.getOutputFormat();
                                C0IQJ.LIZIZ(this, "getOutputFormat = " + this.mOutputMediaFormat);
                                if (this.mOutputBuffers == null) {
                                    try {
                                        this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                                        return iDequeueOutputBuffer;
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.ttm2.pl.AJMediaCodec", "rea", "java/lang/Exception", ProfileManager.VERSION);
                                        C0IQJ.LIZ(this, "JAJMediaCodec", "getOutputBuffers failed, exception = " + e2);
                                        return handleCodecException(e2);
                                    }
                                }
                                return iDequeueOutputBuffer;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.ttm2.pl.AJMediaCodec", "rea", "java/lang/Exception", ProfileManager.VERSION);
                                C0IQJ.LIZ(this, "JAJMediaCodec", "getOutputFormat failed, exception =" + e3);
                                return handleCodecException(e3);
                            }
                        }
                        if (iDequeueOutputBuffer != -1) {
                            C0IQJ.LIZ(this, "JAJMediaCodec", "error, idx = " + iDequeueOutputBuffer);
                        }
                        return -1;
                    }
                } else {
                    aJMediaCodecFrame.data = this.mOutputBuffers[iDequeueOutputBuffer];
                    MediaCodec.BufferInfo bufferInfo = this.mBufferInfo;
                    aJMediaCodecFrame.pts = bufferInfo.presentationTimeUs;
                    aJMediaCodecFrame.index = iDequeueOutputBuffer;
                    aJMediaCodecFrame.size = bufferInfo.size;
                    aJMediaCodecFrame.flags = bufferInfo.flags;
                    return 0;
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.ttm2.pl.AJMediaCodec", "rea", "java/lang/Exception", ProfileManager.VERSION);
                C0IQJ.LIZ(this, "JAJMediaCodec", "dequeueOutputBuffer failed, exception = " + e4);
                return handleCodecException(e4);
            }
        } while (this.mHandleOutputBuffersChanged != 1);
        return -3;
    }

    public static void maybeSetInteger(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static void maybeSetCsdBuffers(MediaFormat mediaFormat, ByteBuffer byteBuffer, int i) {
        if (byteBuffer == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("csd-");
        sb.append(i);
        mediaFormat.setByteBuffer(StringBuilderCache.release(sb), byteBuffer);
    }

    public static int getMaxInputSize(String str, int i, int i2) {
        int iCeilDivide;
        int i3;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        if (!str.equals("video/3gpp") && !str.equals("video/mp4v-es")) {
            if (str.equals("video/avc")) {
                if ("BRAVIA 4K 2015".equals(C1784820wRB.LIZJ)) {
                    return -1;
                }
                iCeilDivide = ceilDivide(i, 16) * ceilDivide(i2, 16) * 16 * 16;
                i3 = 2;
            } else {
                if (!str.equals("video/x-vnd.on2.vp8")) {
                    if (!str.equals("video/hevc") && !str.equals("video/x-vnd.on2.vp9")) {
                        return -1;
                    }
                    iCeilDivide = i * i2;
                    i3 = 4;
                }
                iCeilDivide = i * i2;
                i3 = 2;
            }
        } else {
            iCeilDivide = i * i2;
            i3 = 2;
        }
        return (iCeilDivide * 3) / (i3 * 2);
    }

    public int releaseBuffer(int i, boolean z, long j, boolean z2) {
        if (z && this.mEnableSetVideoScalingMode > 0) {
            if (z2) {
                this.mMediaCodec.setVideoScalingMode(2);
            } else {
                this.mMediaCodec.setVideoScalingMode(1);
            }
        }
        if (C1784820wRB.LIZ >= 21 && z) {
            return renderOutputBufferV21(i, j);
        }
        try {
            this.mMediaCodec.releaseOutputBuffer(i, z);
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "releaseBuffer", "java/lang/Exception", ProfileManager.VERSION);
            C0IQJ.LIZ(this, "JAJMediaCodec", "releaseOutputBuffer failed, exception = " + e);
            return handleCodecException(e);
        }
    }

    public int queueInputBuffer(int i, int i2, int i3, long j, int i4) throws MediaCodec.CryptoException {
        try {
            this.mMediaCodec.queueInputBuffer(i, i2, i3, j, i4);
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "queueInputBuffer", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queueInputBuffer failed, exception = ");
            sb.append(e);
            C0IQJ.LIZ(this, "JAJMediaCodec", StringBuilderCache.release(sb));
            return handleCodecException(e);
        }
    }

    public int queueInputBufferByQueueRequest(int i, int i2, int i3, long j, int i4) {
        MediaCodec.LinearBlock linearBlock;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                MediaCodec.QueueRequest queueRequest = this.mMediaCodec.getQueueRequest(i);
                ConcurrentHashMap<Integer, MediaCodec.LinearBlock> concurrentHashMap = this.mBlockHashMap;
                if (concurrentHashMap != null && (linearBlock = concurrentHashMap.get(Integer.valueOf(i))) != null) {
                    queueRequest.setLinearBlock(linearBlock, 0, i3);
                }
                queueRequest.setFlags(i4);
                queueRequest.setPresentationTimeUs(j);
                queueRequest.queue();
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec", "queueInputBufferByQueueRequest", "java/lang/Exception", ProfileManager.VERSION);
            C0IQJ.LIZ(this, "JAJMediaCodec", "queueInputBuffer failed, exception: " + e);
            return handleCodecException(e);
        }
    }

    public int getOutputFrameByQueueRequest(int i, int i2, int i3, int i4, RenderTrait renderTrait, int i5) {
        HardwareBuffer hardwareBuffer;
        int integer;
        int integer2;
        if (Build.VERSION.SDK_INT >= 30 && renderTrait != null) {
            hardwareBuffer = this.mMediaCodec.getOutputFrame(i).getHardwareBuffer();
        } else {
            hardwareBuffer = null;
        }
        if (renderTrait != null && hardwareBuffer != null) {
            MediaFormat mediaFormat = this.mOutputMediaFormat;
            int integer3 = -1;
            if (mediaFormat != null) {
                integer = mediaFormat.getInteger("color-standard");
            } else {
                integer = -1;
            }
            if (i5 == 1) {
                MediaFormat mediaFormat2 = this.mOutputMediaFormat;
                if (mediaFormat2 != null) {
                    integer3 = mediaFormat2.getInteger("color-range");
                    integer2 = this.mOutputMediaFormat.getInteger("color-transfer");
                } else {
                    integer2 = -1;
                }
                if (integer > 0 && integer3 > 0 && integer2 > 0) {
                    integer = (integer << 16) | (integer2 << 22) | (integer3 << 27);
                }
            }
            AJMediaFormat aJMediaFormat = this.mAJMediaFormat;
            renderTrait.onDrawFrame(new AJCodecHardwareBuffer(hardwareBuffer, new int[]{0, 0, aJMediaFormat.width, aJMediaFormat.height}, integer));
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:218:0x0497 A[Catch: Exception -> 0x04bc, TryCatch #0 {Exception -> 0x04bc, blocks: (B:216:0x0488, B:218:0x0497, B:220:0x04a7, B:222:0x04b6), top: B:246:0x0488 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int configure(int r26, int r27, int r28, int r29, int r30, java.lang.String r31, java.nio.ByteBuffer r32, java.nio.ByteBuffer r33, java.nio.ByteBuffer r34, android.view.Surface r35, boolean r36, boolean r37, int r38, int r39, boolean r40, int r41, boolean r42, boolean r43, int r44, int r45, int r46) {
        /*
            Method dump skipped, instructions count: 1391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaCodec.configure(int, int, int, int, int, java.lang.String, java.nio.ByteBuffer, java.nio.ByteBuffer, java.nio.ByteBuffer, android.view.Surface, boolean, boolean, int, int, boolean, int, boolean, boolean, int, int, int):int");
    }
}
