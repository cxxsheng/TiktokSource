package com.ss.avframework.livestreamv2.utils.VideoDumpDebug;

import X.C625770OZo;
import X.RunnableC626590Ob8;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.Transport;
import com.ss.avframework.livestreamv2.LiveStream;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.utils.VideoDumpProxy;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JsonUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiveStreamVideoDump extends LiveStream {
    public AsyncContext _async_context;
    public boolean disableSwitchVideoCapture;
    public boolean mDumpLocal;
    public String mDumpLocalUrl;
    public int mInputFileIndex;
    public int mLoopCount;
    public JSONArray mMultipleSdkParams;
    public JSONObject mOriginSdkParams;
    public boolean mPushing;
    public final ArrayList<String> mRawInputFiles;
    public ReadRawFileRunnable mReadRawFileRunnable;
    public HandlerThread mReadRawFileThread;
    public Handler mReadRawFileThreadHandler;
    public int mSdkParamsIndex;
    public double mVideoCaptureDuration;
    public final Runnable mVideoCaptureTimer;
    public boolean mVideoCapturing;
    public final VideoDumpProxy.VideoDumpEventListener mVideoDumpEventListener;

    private boolean isExternalVideoCapture() {
        if (this.mLiveStreamBuilder.getVideoCaptureDevice() == 4) {
            return true;
        }
        return false;
    }

    private boolean isScreenVideoCapture() {
        if (this.mLiveStreamBuilder.getVideoCaptureDevice() == 3) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$postReadRawFileRunnable$2() {
        Handler handler = this.mWorkThreadHandler;
        if (handler != null) {
            handler.post(new RunnableC626590Ob8(this));
        }
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream
    public Transport createTransport() {
        if (this.mDumpLocal) {
            return new EncodedVideoDumper();
        }
        return super.createTransport();
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream
    public String getLiveStreamUrl() {
        if (this.mDumpLocal) {
            return this.mDumpLocalUrl;
        }
        return super.getLiveStreamUrl();
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream
    public void onRtmpConncted() {
        super.onRtmpConncted();
        AVLog.debugTrace(new Object[0]);
        AVLog.iow("LiveStreamVideoDump", "rtmp push stream connected");
        this.mPushing = true;
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream, X.InterfaceC625910Oa2
    public void onVideoCaptureStarted() {
        super.onVideoCaptureStarted();
        AVLog.debugTrace(new Object[0]);
        AVLog.iow("LiveStreamVideoDump", "video capture started");
        this.mVideoCapturing = true;
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream, X.InterfaceC625910Oa2
    public void onVideoCaptureStopped() {
        super.onVideoCaptureStopped();
        AVLog.debugTrace(new Object[0]);
        AVLog.iow("LiveStreamVideoDump", "video capture stopped");
        this.mVideoCapturing = false;
    }

    public boolean shouldQuit() {
        if (this.mStatus.get() != 7 && this.mStatus.get() != 8) {
            return false;
        }
        return true;
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream, com.ss.avframework.livestreamv2.ILiveStream
    public void stopVideoCapture() {
        AVLog.debugTrace(new Object[0]);
        super.stopVideoCapture();
        this.mWorkThreadHandler.post(new Runnable() { // from class: X.0ObC
            @Override // java.lang.Runnable
            public final void run() {
                this.a.stopRawFileReadThread();
            }
        });
    }

    private String getTimeTag() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(new Date()));
        sb.append(String.format("%03d", Long.valueOf(System.currentTimeMillis() % 1000)));
        return StringBuilderCache.release(sb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restartVideoCaptureAndPushStream() {
        AVLog.debugTrace(new Object[0]);
        if (shouldQuit()) {
            return;
        }
        final boolean z = this.mVideoCapturing;
        final boolean z2 = this.mPushing;
        doStop(null);
        doStopVideoSource();
        Runnable runnable = new Runnable() { // from class: X.0Ob7
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$restartVideoCaptureAndPushStream$3(z, z2);
            }
        };
        if (this.mLiveStreamBuilder.isDropFramesDisabled()) {
            this.mWorkThreadHandler.postDelayed(runnable, PageSessionHandleDelay.DEFAULT);
        } else {
            runnable.run();
        }
    }

    private void startRawFileReadThread() {
        if (this.mReadRawFileThread == null) {
            AVLog.debugTrace(new Object[0]);
            GLThread gLThread = new GLThread("LSReadRawFileThread");
            this.mReadRawFileThread = gLThread;
            ThreadMethodProxy.start(gLThread);
            TransmitHandler transmitHandler = new TransmitHandler(this.mReadRawFileThread.getLooper());
            QmiHandler.setName2(transmitHandler, "LiveStreamVideoDump_startRawFileReadThread_mReadRawFileThreadHandler");
            this.mReadRawFileThreadHandler = transmitHandler;
        }
        postReadRawFileRunnable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRawFileReadThread() {
        AVLog.debugTrace(new Object[0]);
        ReadRawFileRunnable readRawFileRunnable = this.mReadRawFileRunnable;
        if (readRawFileRunnable != null) {
            readRawFileRunnable.mReading = false;
        }
        HandlerThread handlerThread = this.mReadRawFileThread;
        if (handlerThread != null) {
            try {
                handlerThread.quitSafely();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.ut.vid3.liv25", "storafireath", "java/lang/Throwable", ProfileManager.VERSION);
                this.mReadRawFileThread.quit();
            }
            this.mReadRawFileThread = null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream
    public void doStopVideoSource() throws InterruptedException {
        AVLog.debugTrace(new Object[0]);
        QmiHandler.removeCallbacks2(this.mWorkThreadHandler, this.mVideoCaptureTimer);
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null) {
            c625770OZo.stop();
        }
        while (this.mVideoCapturing) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.liv25", "dostoviso", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
        }
        super.doStopVideoSource();
    }

    private String getVideoDumpDir() {
        String strSubstring;
        int i;
        try {
            strSubstring = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(this.mLiveStreamBuilder.getSdkParams(), "PushBase"), "dumpLocalDir");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.liv25", "gvidumdir", "java/lang/Exception", ProfileManager.VERSION);
            strSubstring = null;
        }
        if (TextUtils.isEmpty(strSubstring) && isExternalVideoCapture() && (i = this.mInputFileIndex) >= 0 && i < this.mRawInputFiles.size()) {
            String str = this.mRawInputFiles.get(this.mInputFileIndex);
            strSubstring = str.substring(0, str.lastIndexOf(47));
        }
        if (TextUtils.isEmpty(strSubstring)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory() + "/LiveStreamDemo";
        }
        return strSubstring;
    }

    private String getVideoSourceString() {
        if (this.mLiveStreamBuilder.getEnableExternalCamera()) {
            return "ExternCamera";
        }
        int videoCaptureDevice = this.mLiveStreamBuilder.getVideoCaptureDevice();
        if (videoCaptureDevice != 1) {
            if (videoCaptureDevice != 2) {
                if (videoCaptureDevice != 3) {
                    if (videoCaptureDevice != 4) {
                        if (videoCaptureDevice != 5) {
                            return "null";
                        }
                        return "Black";
                    }
                    int i = this.mInputFileIndex;
                    if (i >= 0 && i < this.mRawInputFiles.size()) {
                        String str = this.mRawInputFiles.get(this.mInputFileIndex);
                        String strSubstring = str.substring(str.lastIndexOf(47) + 1, str.lastIndexOf(46));
                        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("_*\\d+x\\d+[x_]\\d+").matcher(strSubstring);
                        if (matcher.find()) {
                            return strSubstring.substring(0, matcher.start());
                        }
                        return strSubstring;
                    }
                    return "Black";
                }
                return "Screen";
            }
            return "CameraBack";
        }
        return "CameraFront";
    }

    private boolean refreshVideoParams() {
        AVLog.debugTrace(new Object[0]);
        if (isExternalVideoCapture()) {
            if (this.mInputFileIndex + 1 < this.mRawInputFiles.size()) {
                this.mInputFileIndex++;
            } else if (this.mMultipleSdkParams == null && !this.mDumpLocal && this.mRawInputFiles.size() > 0) {
                this.mInputFileIndex = 0;
            }
            initParams();
            return true;
        }
        JSONArray jSONArray = this.mMultipleSdkParams;
        if (jSONArray == null || this.mSdkParamsIndex + 1 >= jSONArray.length()) {
            return false;
        }
        this.mSdkParamsIndex++;
        applyMultipleSdkParams();
        return true;
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream
    public void doStartVideoSource() {
        AVLog.debugTrace(new Object[0]);
        if (isExternalVideoCapture()) {
            startRawFileReadThread();
        } else {
            double d = this.mVideoCaptureDuration;
            if (d > 0.0d) {
                this.mWorkThreadHandler.postDelayed(this.mVideoCaptureTimer, (long) (d * 1000.0d));
                AVLog.debugTrace("postDelayed", this.mVideoCaptureTimer, Double.valueOf(this.mVideoCaptureDuration));
            }
        }
        super.doStartVideoSource();
        IFilterManager iFilterManager = this.mFilterManager;
        if (iFilterManager != null) {
            iFilterManager.enable(!this.mLiveStreamBuilder.isEffectDisabled());
            this.mFilterManager.forceOutput2DTex(!this.mLiveStreamBuilder.is2DTransDisabled());
        }
    }

    public class ReadRawFileRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final Runnable mAfterRun;
        public ByteBuffer mBuffer;
        public final int mCaptureFps;
        public final int mCaptureHeight;
        public final int mCaptureWidth;
        public final String mRawFilePath;
        public boolean mReading;

        @Override // java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            RandomAccessFile randomAccessFile;
            if (LiveStreamVideoDump.this.mLiveStreamBuilder.isDropFramesDisabled()) {
                while (true) {
                    LiveStreamVideoDump liveStreamVideoDump = LiveStreamVideoDump.this;
                    if (liveStreamVideoDump.mPushing || liveStreamVideoDump.shouldQuit()) {
                        break;
                    }
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.LiveStreamVideoDump$ReadRawFileRunnable", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                    }
                }
            }
            if (LiveStreamVideoDump.this.shouldQuit()) {
                AVLog.iow("LiveStreamVideoDump", "mStatus is " + LiveStreamVideoDump.this.mStatus.get() + ", don't start read raw file");
                return;
            }
            this.mReading = true;
            String str = this.mRawFilePath;
            if (str == null || (!str.endsWith(".yuv") && !this.mRawFilePath.endsWith(".rgba"))) {
                AVLog.iow("LiveStreamVideoDump", "skip raw file Path: " + this.mRawFilePath);
                this.mReading = false;
            }
            AVLog.iow("LiveStreamVideoDump", "now start read raw file");
            try {
                randomAccessFile = new RandomAccessFile(this.mRawFilePath, "r");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.av.liv2.ut.vid3.LiveStreamVideoDump$ReadRawFileRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                this.mReading = false;
                randomAccessFile = null;
            }
            try {
                do {
                    try {
                        randomAccessFile.seek(0L);
                        if (this.mRawFilePath.endsWith(".yuv")) {
                            readYuvAndPush(randomAccessFile);
                        } else if (this.mRawFilePath.endsWith(".rgba")) {
                            readArgbAndPush(randomAccessFile);
                        }
                        LiveStreamVideoDump liveStreamVideoDump2 = LiveStreamVideoDump.this;
                        int i = liveStreamVideoDump2.mLoopCount;
                        if (i > 0) {
                            liveStreamVideoDump2.mLoopCount = i - 1;
                        }
                        if (liveStreamVideoDump2.mLoopCount != 0 && !liveStreamVideoDump2.shouldQuit()) {
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.av.liv2.ut.vid3.LiveStreamVideoDump$ReadRawFileRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        if (randomAccessFile != null) {
                            break;
                        }
                    }
                    break;
                } while (this.mReading);
                break;
                randomAccessFile.close();
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.av.liv2.ut.vid3.LiveStreamVideoDump$ReadRawFileRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
            }
            Runnable runnable = this.mAfterRun;
            if (runnable != null) {
                runnable.run();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00de A[Catch: InterruptedException -> 0x00e6, TryCatch #0 {InterruptedException -> 0x00e6, blocks: (B:30:0x00d0, B:32:0x00de, B:33:0x00df), top: B:38:0x00d0 }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00e3  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void readArgbAndPush(java.io.RandomAccessFile r24) throws java.lang.InterruptedException, java.io.IOException {
            /*
                Method dump skipped, instructions count: 241
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.utils.VideoDumpDebug.LiveStreamVideoDump.ReadRawFileRunnable.readArgbAndPush(java.io.RandomAccessFile):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0089 A[Catch: InterruptedException -> 0x0091, TryCatch #0 {InterruptedException -> 0x0091, blocks: (B:21:0x007b, B:23:0x0089, B:24:0x008a), top: B:29:0x007b }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x008e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void readYuvAndPush(java.io.RandomAccessFile r21) throws java.lang.InterruptedException, java.io.IOException {
            /*
                r20 = this;
                java.lang.String r6 = "1"
                java.lang.String r5 = "readYuvAndPush"
                java.lang.String r4 = "c.s.av.liv2.ut.vid3.LiveStreamVideoDump$ReadRawFileRunnable"
                r3 = 1000000(0xf4240, float:1.401298E-39)
                r7 = r20
                int r0 = r7.mCaptureFps
                int r3 = r3 / r0
                int r1 = r7.mCaptureWidth
                int r0 = r7.mCaptureHeight
                int r1 = r1 * r0
                int r0 = r1 * 3
                int r2 = r0 / 2
                java.nio.ByteBuffer r0 = r7.mBuffer
                if (r0 == 0) goto L21
                int r0 = r0.capacity()
                if (r0 >= r2) goto L27
            L21:
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocateDirect(r2)
                r7.mBuffer = r0
            L27:
                boolean r0 = r7.mReading
                if (r0 == 0) goto L98
                com.ss.avframework.livestreamv2.utils.VideoDumpDebug.LiveStreamVideoDump r0 = com.ss.avframework.livestreamv2.utils.VideoDumpDebug.LiveStreamVideoDump.this
                boolean r0 = r0.shouldQuit()
                if (r0 != 0) goto L98
                java.nio.ByteBuffer r0 = r7.mBuffer
                r0.clear()
                java.nio.ByteBuffer r0 = r7.mBuffer     // Catch: java.lang.Exception -> L58
                byte[] r1 = r0.array()     // Catch: java.lang.Exception -> L58
                java.nio.ByteBuffer r0 = r7.mBuffer     // Catch: java.lang.Exception -> L58
                int r0 = r0.arrayOffset()     // Catch: java.lang.Exception -> L58
                r8 = r21
                int r8 = r8.read(r1, r0, r2)     // Catch: java.lang.Exception -> L5a
                if (r8 <= 0) goto L98
                java.nio.ByteBuffer r1 = r7.mBuffer     // Catch: java.lang.Exception -> L5a
                r0 = 0
                r1.position(r0)     // Catch: java.lang.Exception -> L5a
                java.nio.ByteBuffer r0 = r7.mBuffer     // Catch: java.lang.Exception -> L5a
                r0.limit(r8)     // Catch: java.lang.Exception -> L5a
                goto L63
            L58:
                r1 = move-exception
                goto L5b
            L5a:
                r1 = move-exception
            L5b:
                java.lang.String r0 = "java/lang/Exception"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            L63:
                long r18 = com.ss.avframework.utils.TimeUtils.nanoTime()
                r11 = 1000(0x3e8, double:4.94E-321)
                long r18 = r18 / r11
                com.ss.avframework.livestreamv2.utils.VideoDumpDebug.LiveStreamVideoDump r13 = com.ss.avframework.livestreamv2.utils.VideoDumpDebug.LiveStreamVideoDump.this
                java.nio.ByteBuffer r14 = r7.mBuffer
                int r15 = r7.mCaptureWidth
                int r0 = r7.mCaptureHeight
                r17 = 0
                r16 = r0
                r13.pushVideoFrame(r14, r15, r16, r17, r18)
                long r0 = (long) r3
                long r8 = com.ss.avframework.utils.TimeUtils.nanoTime()     // Catch: java.lang.InterruptedException -> L91
                long r8 = r8 / r11
                long r8 = r8 - r18
                long r0 = r0 - r8
                r9 = 10000(0x2710, double:4.9407E-320)
                int r8 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
                if (r8 <= 0) goto L8e
                long r0 = r0 / r11
            L8a:
                java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L91
                goto L27
            L8e:
                r0 = 10
                goto L8a
            L91:
                r1 = move-exception
                java.lang.String r0 = "java/lang/InterruptedException"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
                goto L27
            L98:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.utils.VideoDumpDebug.LiveStreamVideoDump.ReadRawFileRunnable.readYuvAndPush(java.io.RandomAccessFile):void");
        }

        public ReadRawFileRunnable(String str, int i, int i2, int i3, Runnable runnable) {
            this.mRawFilePath = str;
            this.mCaptureWidth = i;
            this.mCaptureHeight = i2;
            this.mCaptureFps = i3;
            this.mAfterRun = runnable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyMultipleSdkParams() {
        JSONObject jSONObjectOptJSONObject;
        AVLog.debugTrace(new Object[0]);
        JSONArray jSONArray = this.mMultipleSdkParams;
        if (jSONArray != null && this.mSdkParamsIndex >= jSONArray.length()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultipleSdkParams is processed to end: mSdkParamsIndex is ");
            sb.append(this.mSdkParamsIndex);
            sb.append(", mMultipleSdkParams.length() is ");
            sb.append(this.mMultipleSdkParams.length());
            AVLog.iow("LiveStreamVideoDump", StringBuilderCache.release(sb));
            return;
        }
        JSONArray jSONArray2 = this.mMultipleSdkParams;
        if (jSONArray2 != null && (jSONObjectOptJSONObject = jSONArray2.optJSONObject(this.mSdkParamsIndex)) != null && jSONObjectOptJSONObject.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mOriginSdkParams));
                JsonUtils.mergeJson(jSONObject, jSONObjectOptJSONObject);
                this.mLiveStreamBuilder.setupSdkParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                VideoDumpProxy.VideoDumpEventListener videoDumpEventListener = this.mVideoDumpEventListener;
                if (videoDumpEventListener != null) {
                    videoDumpEventListener.onInfo(1, this.mLiveStreamBuilder.getDumpFrameParams());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.liv25", "app1mul1sdp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.mRawInputFiles.clear();
        this.mInputFileIndex = 0;
        if (isExternalVideoCapture()) {
            parseRawVideoList();
            if (this.mRawInputFiles.isEmpty()) {
                throw new AndroidRuntimeException("Video capture device is VIDEO_CAPTURE_DEVICE_EXTERN, but there is no valid raw file path.");
            }
        }
        this.mVideoCaptureDuration = 0.0d;
        if (!isExternalVideoCapture()) {
            try {
                this.mVideoCaptureDuration = JSONObjectProtectorUtils.getDouble(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(this.mLiveStreamBuilder.getSdkParams(), "CaptureBase"), "videoCapture"), "videoCaptureDuration");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.av.liv2.ut.vid3.liv25", "app1mul1sdp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        initParams();
    }

    private String formDumpLocalUrl() {
        boolean z;
        String str;
        String strRelease;
        if (this.mLiveStreamBuilder.getVideoEncoder() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.mLiveStreamBuilder.isEnableVideoEncodeAccelera()) {
            str = "hard";
        } else {
            str = "soft";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(".");
        sb.append("h265");
        String strRelease2 = StringBuilderCache.release(sb);
        if (!z) {
            strRelease2 = ".h264";
        }
        try {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('_');
            sb2.append(JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(this.mLiveStreamBuilder.getSdkParams(), "PushBase"), "dumpLocalTag"));
            strRelease = StringBuilderCache.release(sb2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.liv25", "for4dumlocur", "java/lang/Exception", ProfileManager.VERSION);
            strRelease = "";
        }
        int[] iArr = {this.mLiveStreamBuilder.getVideoWidth(), this.mLiveStreamBuilder.getVideoHeight(), this.mLiveStreamBuilder.getVideoFps()};
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(getVideoDumpDir());
        sb3.append('/');
        sb3.append(getVideoSourceString());
        sb3.append(strRelease);
        sb3.append("_");
        sb3.append(str);
        sb3.append('_');
        sb3.append(iArr[0]);
        sb3.append('x');
        sb3.append(iArr[1]);
        sb3.append('x');
        sb3.append(iArr[2]);
        sb3.append("fps_");
        sb3.append(getTimeTag());
        sb3.append(strRelease2);
        return StringBuilderCache.release(sb3);
    }

    private void parseRawVideoList() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject sdkParams = this.mLiveStreamBuilder.getSdkParams();
        if (sdkParams != null && (jSONObjectOptJSONObject = sdkParams.optJSONObject("CaptureBase")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("videoCapture")) != null) {
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("rawFiles");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                    String rawFileAbsolutePath = getRawFileAbsolutePath(jSONArrayOptJSONArray2.optString(i));
                    if (!TextUtils.isEmpty(rawFileAbsolutePath)) {
                        this.mRawInputFiles.add(rawFileAbsolutePath);
                    }
                }
            }
            if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("rawFileDirs")) != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i2);
                    if (!TextUtils.isEmpty(strOptString)) {
                        File file = new File(strOptString);
                        if (file.exists() && file.isDirectory()) {
                            File[] fileArrListFiles = file.listFiles();
                            if (fileArrListFiles != null) {
                                for (File file2 : fileArrListFiles) {
                                    String rawFileAbsolutePath2 = getRawFileAbsolutePath(file2.getAbsolutePath());
                                    if (!TextUtils.isEmpty(rawFileAbsolutePath2)) {
                                        this.mRawInputFiles.add(rawFileAbsolutePath2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void postReadRawFileRunnable() {
        int i;
        if (shouldQuit()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid mStatus ");
            sb.append(this.mStatus.get());
            AVLog.ioe("LiveStreamVideoDump", StringBuilderCache.release(sb));
            return;
        }
        if (isExternalVideoCapture() && (i = this.mInputFileIndex) >= 0 && i <= this.mRawInputFiles.size()) {
            if (this.mReadRawFileThreadHandler != null) {
                AVLog.debugTrace(new Object[0]);
                ReadRawFileRunnable readRawFileRunnable = new ReadRawFileRunnable(this.mRawInputFiles.get(this.mInputFileIndex), this.mLiveStreamBuilder.getVideoCaptureWidth(), this.mLiveStreamBuilder.getVideoCaptureHeight(), this.mLiveStreamBuilder.getVideoCaptureFps(), new Runnable() { // from class: X.0ObA
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$postReadRawFileRunnable$2();
                    }
                });
                this.mReadRawFileRunnable = readRawFileRunnable;
                this.mReadRawFileThreadHandler.post(readRawFileRunnable);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("external video capture: ");
        sb2.append(isExternalVideoCapture());
        sb2.append(", mInputFileIndex: ");
        sb2.append(this.mInputFileIndex);
        sb2.append(", mRawInputFiles.size(): ");
        sb2.append(this.mRawInputFiles.size());
        AVLog.ioe("LiveStreamVideoDump", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void initParams() {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.utils.VideoDumpDebug.LiveStreamVideoDump.initParams():void");
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream
    public void destroyEncodeStream(String str) {
        super.destroyEncodeStream(str);
        AVLog.debugTrace(new Object[0]);
        AVLog.iow("LiveStreamVideoDump", "rtmp push stream stopped");
        this.mPushing = false;
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream, com.ss.avframework.livestreamv2.ILiveStream
    public void switchVideoCapture(final int i) {
        AVLog.debugTrace(new Object[0]);
        if (this.disableSwitchVideoCapture) {
            AVLog.debugTrace("return because switch video capture is disabled.");
        } else {
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0Ob9
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$switchVideoCapture$1(i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchVideoCapture$1(final int i) {
        if (shouldQuit()) {
            return;
        }
        final boolean z = this.mVideoCapturing;
        final boolean z2 = this.mPushing;
        doStop(null);
        doStopVideoSource();
        Runnable runnable = new Runnable() { // from class: X.0Ob6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$null$0(i, z, z2);
            }
        };
        if (this.mLiveStreamBuilder.isDropFramesDisabled()) {
            this.mWorkThreadHandler.postDelayed(runnable, PageSessionHandleDelay.DEFAULT);
        } else {
            runnable.run();
        }
    }

    private String getRawFileAbsolutePath(String str) {
        if (TextUtils.isEmpty(str) || (!str.endsWith(".yuv") && !str.endsWith(".rgba"))) {
            return null;
        }
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            String absolutePath = file.getAbsolutePath();
            if (TextUtils.isEmpty(absolutePath)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get raw file absolute path fail: ");
                sb.append(str);
                AVLog.iow("LiveStreamVideoDump", StringBuilderCache.release(sb));
                return null;
            }
            return absolutePath;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("raw file not exists or is not a file: ");
        sb2.append(str);
        AVLog.iow("LiveStreamVideoDump", StringBuilderCache.release(sb2));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$restartVideoCaptureAndPushStream$3(boolean z, boolean z2) {
        AVLog.debugTrace("do restart");
        if (refreshVideoParams() && !shouldQuit()) {
            if (z) {
                doStartVideoSource();
            }
            if (z2) {
                doStart();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$null$0(int i, boolean z, boolean z2) {
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (!shouldQuit() && liveStreamBuilder != null) {
            liveStreamBuilder.setVideoCaptureDevice(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Switch video capture to ");
            sb.append(i);
            AVLog.ioi("LiveStreamVideoDump", StringBuilderCache.release(sb));
            initParams();
            if (z) {
                doStartVideoSource();
            }
            if (z2) {
                doStart();
            }
        }
    }

    public LiveStreamVideoDump(LiveStreamBuilder liveStreamBuilder, Handler handler, Handler handler2, AudioDeviceModule audioDeviceModule, IVideoEffectProcessor iVideoEffectProcessor, VideoDumpProxy.VideoDumpEventListener videoDumpEventListener) {
        super(liveStreamBuilder, handler, handler2, audioDeviceModule, iVideoEffectProcessor);
        this.mRawInputFiles = new ArrayList<>();
        this.mInputFileIndex = 0;
        this.mLoopCount = 0;
        this.mVideoCaptureTimer = new RunnableC626590Ob8(this);
        this.mOriginSdkParams = null;
        this.mMultipleSdkParams = null;
        this.mSdkParamsIndex = 0;
        this.mDumpLocalUrl = "";
        this.mVideoDumpEventListener = videoDumpEventListener;
        JSONObject sdkParams = liveStreamBuilder.getSdkParams();
        this.mOriginSdkParams = sdkParams;
        if (!sdkParams.isNull("MultipleSdkParams")) {
            JSONArray jSONArrayOptJSONArray = this.mOriginSdkParams.optJSONArray("MultipleSdkParams");
            this.mMultipleSdkParams = jSONArrayOptJSONArray;
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() <= 0) {
                this.mMultipleSdkParams = null;
            }
        }
        this.mWorkThreadHandler.post(new Runnable() { // from class: X.0ObB
            @Override // java.lang.Runnable
            public final void run() {
                this.a.applyMultipleSdkParams();
            }
        });
    }
}
