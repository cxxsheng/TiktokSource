package com.ss.avframework.codec;

import O.O;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.util.AndroidRuntimeException;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.codec.MediaCodecUtils;
import com.ss.avframework.engine.VideoEncoder;
import com.ss.avframework.opengl.GLSurface;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.YuvHelper;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.ScopeMonitor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.TimeUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class HardwareVideoEncoder extends VideoEncoder {
    public int adjustedBitrate;
    public int bitrateMode;
    public MediaCodec codec;
    public String codecName;
    public String codecType;
    public boolean constTimePeriod;
    public EGLDisplay currDisplay;
    public EGLSurface currSurface;
    public GlRenderDrawer drawer;
    public boolean enableBFrame;
    public GLSurface encoder_surface;
    public long forcedKeyFrameNs;
    public long frameInCount;
    public long frameOutCount;
    public int frameQP;
    public int frameQPEnabled;
    public int height;
    public MediaCodecInfo info;
    public int keyFrameIntervalSec;
    public long lastKeyFrameNs;
    public boolean lossless;
    public HardwareVideoEncodeRoi mRoi;
    public MediaCodecUtils.HardwareEncoderSelector mSelector;
    public ThreadUtils.ThreadChecker mThreadChecker;
    public boolean noDropFrame;
    public SafeHandlerThread outputThread;
    public byte[] pps;
    public boolean realHasBFrame;
    public volatile boolean requestIDRFrame;
    public byte[] sps;
    public Integer surfaceColorFormat;
    public Surface textureInputSurface;
    public boolean useSurfaceMode;
    public byte[] vps_sps_pps;
    public int width;
    public Integer yuvColorFormat;
    public YuvFormat yuvFormat;
    public double roiBitrateRatio = -1.0d;
    public double bitrateRatio = -1.0d;
    public double bFrameBitrateRatio = -1.0d;
    public DtsQueue mDtsQueue = new DtsQueue();
    public int mIsMultiSlice = -1;
    public int fps = 0;
    public byte[] configbyte = null;
    public boolean mSwap = false;
    public final EncoderSummary mSummary = new EncoderSummary();

    @Override // com.ss.avframework.engine.VideoEncoder
    public void RequestIDRFrame() {
        AVLog.iow("HardwareVideoEncoder", "RequestIDRFrame");
        this.requestIDRFrame = true;
    }

    public byte[] getExtraData() {
        byte[] bArr = this.configbyte;
        if (bArr != null) {
            return bArr;
        }
        return new byte[0];
    }

    private void getFrameQP() {
        int i = this.frameQPEnabled;
        if (i != 1) {
            this.frameQP = i;
        } else {
            this.frameQP = this.codec.getOutputFormat().getInteger("video-qp-average");
        }
    }

    public boolean setupCodecType() {
        boolean zHasCodecForType = MediaCodecUtils.hasCodecForType(this.codecType);
        if (zHasCodecForType) {
            this.mSummary.onInitStep(10);
            return zHasCodecForType;
        }
        this.mSummary.onInitFail(10);
        return zHasCodecForType;
    }

    public class EncoderSummary {
        public Throwable e;
        public int encodeStatus;
        public long firstConfigTime;
        public long firstKeyFrameTime;
        public boolean gotConfig;
        public boolean gotKeyFrame;
        public int initStatus;
        public long initSuccessTime;
        public int inputFrameCount;
        public int outputFrameCount;
        public final JSONObject initParams = new JSONObject();
        public final JSONArray failedCodecs = new JSONArray();

        public void onFailedCodec() {
            try {
                JSONObject jSONObject = new JSONObject();
                fillCodecInfo(jSONObject);
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "codecInfos");
                fillInitStatus(jSONObject2);
                this.failedCodecs.put(jSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.HardwareVideoEncoder$EncoderSummary", "onFailedCodec", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        public String toString() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                fillDeviceInfo(jSONObject);
                fillInitStatus(jSONObject);
                fillInitParams(jSONObject);
                fillCodecInfo(jSONObject);
                jSONObject.put("codecType", HardwareVideoEncoder.this.codecType);
                if (this.failedCodecs.length() > 0) {
                    jSONObject.put("failedCodecs", this.failedCodecs);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.HardwareVideoEncoder$EncoderSummary", "tstr", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (this.initStatus != 200) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            jSONObject.put("firstConfigDelay", this.firstConfigTime - this.initSuccessTime);
            jSONObject.put("firstKeyFrameDelay", this.firstKeyFrameTime - this.initSuccessTime);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.initSuccessTime;
            jSONObject.put("duration", jCurrentTimeMillis);
            if (jCurrentTimeMillis >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                float f = jCurrentTimeMillis;
                jSONObject.put("inputFps", (this.inputFrameCount * 1000.0f) / f);
                jSONObject.put("outputFps", (this.outputFrameCount * 1000.0f) / f);
            } else {
                jSONObject.put("inputFrames", this.inputFrameCount);
                jSONObject.put("outputFrames", this.outputFrameCount);
            }
            jSONObject.put("encodeStatus", this.encodeStatus);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }

        public void onInitFail(int i) {
            onInitFail(i, null);
        }

        public void onInitStep(int i) {
            this.initStatus = Math.abs(i);
        }

        public void summaryEncoder(String str) {
            AVLog.logKibana(5, str, toString(), null);
        }

        public EncoderSummary() {
        }

        private void fillInitStatus(JSONObject jSONObject) throws JSONException {
            jSONObject.put("initStatus", this.initStatus);
            Throwable th = this.e;
            if (th != null) {
                jSONObject.put("initException", th.getMessage());
            }
        }

        private void fillDeviceInfo(JSONObject jSONObject) throws JSONException {
            try {
                jSONObject.put("device_name", Build.MODEL).put("gpu_render", GLThreadManager.getGPURender()).put("gpu_vendor", GLThreadManager.getGPUVendor()).put("os_version", Build.VERSION.RELEASE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.HardwareVideoEncoder$EncoderSummary", "fillDeviceInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        public void reportEncoderCreate(String str) {
            JSONObject jSONObject = new JSONObject();
            try {
                fillDeviceInfo(jSONObject);
                fillInitStatus(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.HardwareVideoEncoder$EncoderSummary", "reportEncoderCreate", "java/lang/Exception", ProfileManager.VERSION);
            }
            AVLog.logKibana(5, str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
        }

        private void fillCodecInfo(JSONObject jSONObject) throws JSONException {
            try {
                MediaCodecInfo mediaCodecInfo = HardwareVideoEncoder.this.info;
                if (mediaCodecInfo == null) {
                    return;
                }
                JSONObject json = MediaCodecUtils.toJSON(mediaCodecInfo);
                json.put("useSurfaceMode", HardwareVideoEncoder.this.useSurfaceMode);
                HardwareVideoEncoder hardwareVideoEncoder = HardwareVideoEncoder.this;
                if (hardwareVideoEncoder.useSurfaceMode) {
                    json.put("surfaceColorFormat", hardwareVideoEncoder.surfaceColorFormat);
                } else {
                    json.put("yuvColorFormat", hardwareVideoEncoder.yuvColorFormat);
                    json.put("yuvFormat", HardwareVideoEncoder.this.yuvFormat);
                }
                jSONObject.put("codecInfos", json);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.HardwareVideoEncoder$EncoderSummary", "fillCodecInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        private void fillInitParams(JSONObject jSONObject) throws JSONException {
            int i;
            try {
                if (this.initParams.length() <= 0) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.initParams));
                jSONObject2.put("width", HardwareVideoEncoder.this.width);
                jSONObject2.put("height", HardwareVideoEncoder.this.height);
                jSONObject2.put("fps", HardwareVideoEncoder.this.fps);
                HardwareVideoEncoder hardwareVideoEncoder = HardwareVideoEncoder.this;
                if (hardwareVideoEncoder.constTimePeriod) {
                    i = -1;
                } else {
                    i = hardwareVideoEncoder.keyFrameIntervalSec;
                }
                jSONObject2.put("gopSec", i);
                jSONObject2.put("bitrateRatio", HardwareVideoEncoder.this.bitrateRatio);
                jSONObject2.put("enableBFrame", HardwareVideoEncoder.this.enableBFrame);
                jSONObject2.put("realHasBFrame", HardwareVideoEncoder.this.realHasBFrame);
                jSONObject2.put("bFrameBitrateRatio", HardwareVideoEncoder.this.bFrameBitrateRatio);
                jSONObject2.put("bitrateMode", HardwareVideoEncoder.this.bitrateMode);
                jSONObject.put("initParams", jSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.HardwareVideoEncoder$EncoderSummary", "fillInitParams", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        public void parseInitParams(TEBundle tEBundle) throws JSONException {
            String str;
            int i;
            try {
                this.initParams.put("profileLevel", tEBundle.getInt("video_profileLevel"));
                JSONObject jSONObject = this.initParams;
                if (tEBundle.getInt("configuration_type") == 0) {
                    str = "avcc";
                } else {
                    str = "annex-b";
                }
                jSONObject.put("configurationType", str);
                this.initParams.put("fixHWEncDts", tEBundle.getBool("video_fix_hardware_enc_dts"));
                this.initParams.put("enablePerfPrior", tEBundle.getBool("video_encode_perf_prior"));
                this.initParams.put("enableQP", tEBundle.getBool("enable_video_qp_range"));
                TEBundle bundle = tEBundle.getBundle("roi_settings");
                if (bundle != null) {
                    i = bundle.getInt("roi_on");
                } else {
                    i = 0;
                }
                this.initParams.put("enableROI", i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.HardwareVideoEncoder$EncoderSummary", "parseInitParams", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        public void onInitFail(int i, Throwable th) {
            this.initStatus = -Math.abs(i);
            this.e = th;
        }
    }

    @Override // com.ss.avframework.engine.VideoEncoder
    public String getEncoderInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("codec_name", this.info.getName());
            jSONObject.put("hardware", true);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.cod1.har", "genc2i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public void resetEncodeThread() {
        if (ThreadMethodProxy.currentThread() != this.mThreadChecker.getThread()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resetEncodeThread: ");
            sb.append(ThreadMethodProxy.currentThread());
            sb.append(";");
            sb.append(this.mThreadChecker.getThread());
            AVLog.iow("HardwareVideoEncoder", StringBuilderCache.release(sb));
            this.mThreadChecker.detachThread();
        }
    }

    private int signalEndOfInputStream() throws MediaCodec.CryptoException {
        String str;
        long j;
        MediaCodec mediaCodec = this.codec;
        if (mediaCodec == null) {
            return 0;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.cod1.har", "sig1endofinpstr1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            if (this.useSurfaceMode) {
                str = "Texture";
            } else {
                str = "Yuv";
            }
            sb.append(str);
            sb.append(" codec signalEndOfInputStream failed: ");
            sb.append(e.getMessage());
            AVLog.ioe("HardwareVideoEncoder", StringBuilderCache.release(sb));
        }
        if (this.useSurfaceMode) {
            GLSurface gLSurface = this.encoder_surface;
            if (gLSurface != null) {
                gLSurface.nativeSwapBuffers();
            }
            this.codec.signalEndOfInputStream();
            AVLog.ioi("HardwareVideoEncoder", "Texture codec signalEndOfInputStream ok");
            return 0;
        }
        if (this.noDropFrame) {
            j = -1;
        } else {
            j = 0;
        }
        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(j);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer byteBuffer = this.codec.getInputBuffers()[iDequeueInputBuffer];
            if (byteBuffer != null) {
                byteBuffer.position(0);
                byteBuffer.limit(0);
            }
            this.codec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
            AVLog.ioi("HardwareVideoEncoder", "Yuv codec signalEndOfInputStream ok");
            return 0;
        }
        return 0;
    }

    @Override // com.ss.avframework.engine.VideoEncoder, com.bytedance.velivepusher.engine.NativeObject
    public void release() {
        ThreadUtils.ThreadChecker threadChecker = this.mThreadChecker;
        if (threadChecker == null) {
            return;
        }
        threadChecker.checkIsOnValidThread();
        signalEndOfInputStream();
        MediaCodec mediaCodec = this.codec;
        SafeHandlerThread safeHandlerThread = this.outputThread;
        if (safeHandlerThread != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(safeHandlerThread.getHandler(), new Runnable() { // from class: com.ss.avframework.codec.HardwareVideoEncoder.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    HardwareVideoEncoder.this.codec = null;
                }
            });
        }
        releaseCodec(mediaCodec);
        SafeHandlerThread safeHandlerThread2 = this.outputThread;
        if (safeHandlerThread2 != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread2);
        }
        if (this.noDropFrame) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("input frame count ");
            sb.append(this.frameInCount);
            sb.append(", output frame count ");
            sb.append(this.frameOutCount);
            AVLog.ioi("HardwareVideoEncoder", StringBuilderCache.release(sb));
        }
    }

    public void deliverEncodedImage() {
        int iDequeueOutputBuffer;
        boolean z;
        long j;
        long j2;
        try {
            if (this.codec == null) {
                return;
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            try {
                MediaCodec mediaCodec = this.codec;
                if (this.noDropFrame) {
                    j2 = -1;
                } else {
                    j2 = 0;
                }
                iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.har", "del3enc3im", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                iDequeueOutputBuffer = -1;
            }
            while (iDequeueOutputBuffer >= 0) {
                this.mSummary.outputFrameCount++;
                ByteBuffer byteBuffer = this.codec.getOutputBuffers()[iDequeueOutputBuffer];
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.size);
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                if (!byteBufferSlice.isDirect()) {
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
                    byteBufferAllocateDirect.position(0);
                    byteBufferAllocateDirect.put(byteBufferSlice);
                    byteBufferAllocateDirect.position(0);
                    byteBufferSlice = byteBufferAllocateDirect;
                }
                int i = bufferInfo.flags;
                if ((i & 2) != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Config frame generated. Offset: ");
                    sb.append(bufferInfo.offset);
                    sb.append(". Size: ");
                    sb.append(bufferInfo.size);
                    AVLog.d("HardwareVideoEncoder", StringBuilderCache.release(sb));
                    EncoderSummary encoderSummary = this.mSummary;
                    if (!encoderSummary.gotConfig) {
                        encoderSummary.gotConfig = true;
                        encoderSummary.firstConfigTime = System.currentTimeMillis();
                    }
                    if (this.configbyte == null) {
                        byte[] bArr = new byte[bufferInfo.size];
                        this.configbyte = bArr;
                        byteBufferSlice.get(bArr);
                        byteBufferSlice.position(0);
                    }
                    z = false;
                    try {
                        nativeEncoded(byteBufferSlice, bufferInfo.size, bufferInfo.flags, 0, 0L, 0L);
                    } catch (IllegalStateException e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.av.cod1.har", "del3enc3im", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("deliverOutput failed\n");
                        sb2.append(e.getMessage());
                        AVLog.e("HardwareVideoEncoder", StringBuilderCache.release(sb2));
                    }
                } else {
                    z = false;
                    if (i == 4) {
                        return;
                    }
                    if (i == 1) {
                        EncoderSummary encoderSummary2 = this.mSummary;
                        if (!encoderSummary2.gotKeyFrame) {
                            encoderSummary2.gotKeyFrame = true;
                            encoderSummary2.firstKeyFrameTime = System.currentTimeMillis();
                        }
                        if (this.configbyte != null) {
                            if (this.codecType.equals("video/avc")) {
                                if (bufferInfo.size > this.configbyte.length) {
                                    byte b = byteBufferSlice.get(4);
                                    byte[] bArr2 = this.configbyte;
                                    if (b == bArr2[4] && isKeyFrame(byteBufferSlice.get(bArr2.length + 4))) {
                                        byteBufferSlice.position(this.configbyte.length);
                                        byteBufferSlice.limit(byteBufferSlice.limit() - this.configbyte.length);
                                        byteBufferSlice = byteBufferSlice.slice();
                                    }
                                }
                            } else if (this.codecType.equals(MediaCodecUtils.ByteVC1Mime) && bufferInfo.size > this.configbyte.length) {
                                byte b2 = byteBufferSlice.get(4);
                                byte[] bArr3 = this.configbyte;
                                if (b2 == bArr3[4] && isKeyFrame(byteBufferSlice.get(bArr3.length + 4))) {
                                    byteBufferSlice.position(this.configbyte.length);
                                    byteBufferSlice.limit(byteBufferSlice.limit() - this.configbyte.length);
                                    byteBufferSlice = byteBufferSlice.slice();
                                }
                            }
                        }
                    }
                    if (byteBufferSlice.limit() > 4 && isKeyFrame(byteBufferSlice.get(4))) {
                        bufferInfo.flags |= 1;
                    }
                    if (this.noDropFrame) {
                        this.frameOutCount++;
                    }
                    checkMultiSlice(byteBufferSlice);
                    getFrameQP();
                    this.mDtsQueue.encoded(byteBufferSlice, bufferInfo);
                }
                this.codec.releaseOutputBuffer(iDequeueOutputBuffer, z);
                MediaCodec mediaCodec2 = this.codec;
                if (this.noDropFrame) {
                    j = -1;
                } else {
                    j = 0;
                }
                iDequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(bufferInfo, j);
            }
            if (iDequeueOutputBuffer == -2 && this.frameQPEnabled != 1) {
                MediaFormat outputFormat = this.codec.getOutputFormat();
                ByteBuffer byteBuffer2 = outputFormat.getByteBuffer("csd-0");
                ByteBuffer byteBuffer3 = outputFormat.getByteBuffer("csd-1");
                if (this.codecType.equals("video/avc") && byteBuffer2 != null && byteBuffer3 != null) {
                    this.sps = (byte[]) byteBuffer2.array().clone();
                    byte[] bArr4 = (byte[]) byteBuffer3.array().clone();
                    this.pps = bArr4;
                    byte[] bArr5 = this.sps;
                    byte[] bArr6 = new byte[bArr5.length + bArr4.length];
                    this.configbyte = bArr6;
                    System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
                    byte[] bArr7 = this.pps;
                    System.arraycopy(bArr7, 0, this.configbyte, this.sps.length, bArr7.length);
                    return;
                }
                if (this.codecType.equals(MediaCodecUtils.ByteVC1Mime) && byteBuffer2 != null) {
                    byte[] bArr8 = (byte[]) byteBuffer2.array().clone();
                    this.vps_sps_pps = bArr8;
                    byte[] bArr9 = new byte[bArr8.length];
                    this.configbyte = bArr9;
                    System.arraycopy(bArr8, 0, bArr9, 0, bArr8.length);
                }
            }
        } catch (IllegalStateException e3) {
            e = e3;
            CatcherTrace.reportThrowable(e, "c.s.av.cod1.har", "del3enc3im", "java/lang/IllegalStateException", ProfileManager.VERSION);
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("deliverOutput failed\n");
            sb22.append(e.getMessage());
            AVLog.e("HardwareVideoEncoder", StringBuilderCache.release(sb22));
        }
    }

    public class EncodedFrame {
        public ByteBuffer encodedData;
        public MediaCodec.BufferInfo encodedInfo;

        public EncodedFrame() {
        }
    }

    public class DtsQueue {
        public int bFrameCount;
        public long lastPtsIn;
        public long lastPtsInQueue;
        public final ArrayList<Long> ptsInQueue;
        public final LinkedList<Long> ptsOutQueue;
        public StringBuilder sb;

        public void savePtsIn(long j) {
            if (this.bFrameCount < 0) {
                this.ptsInQueue.add(Long.valueOf(j));
            }
        }

        public DtsQueue() {
            this.ptsInQueue = new ArrayList<>();
            this.ptsOutQueue = new LinkedList<>();
            this.bFrameCount = -1;
        }

        public synchronized long getPtsIn(long j) {
            long j2 = this.lastPtsIn;
            this.lastPtsIn = j;
            if (j <= this.lastPtsInQueue) {
                if (this.sb == null) {
                    this.sb = new StringBuilder();
                }
                this.sb.setLength(0);
                StringBuilder sb = this.sb;
                sb.append("pts input is not monotonically increasing: last pts in queue ");
                sb.append(this.lastPtsInQueue);
                sb.append(", last pts input ");
                sb.append(j2);
                sb.append(", current pts input ");
                sb.append(j);
                String string = this.sb.toString();
                int iLogToIODevice2 = AVLog.logToIODevice2(6, "HardwareVideoEncoder", string, (Throwable) null, 14, 60000);
                if (iLogToIODevice2 > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[repeat ");
                    sb2.append(iLogToIODevice2);
                    sb2.append(" times] ");
                    sb2.append(string);
                    AVLog.logKibana(6, "HardwareVideoEncoder", StringBuilderCache.release(sb2), null);
                }
                j = this.lastPtsInQueue + ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            }
            this.lastPtsInQueue = j;
            savePtsIn(j);
            return j;
        }

        public void encoded(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            long j = bufferInfo.presentationTimeUs;
            boolean z = true;
            if ((bufferInfo.flags & 1) == 0) {
                z = false;
            }
            checkBFrameCount(j, z);
            HardwareVideoEncoder.this.nativeEncoded(byteBuffer, byteBuffer.limit(), bufferInfo.flags, 0, j, j);
        }

        public synchronized int checkBFrameCount(long j, boolean z) {
            String str;
            if (this.bFrameCount < 0) {
                if (!z) {
                    if (this.ptsOutQueue.isEmpty()) {
                        return this.bFrameCount;
                    }
                    long jLongValue = this.ptsOutQueue.get(0).longValue();
                    int iIndexOf = this.ptsInQueue.indexOf(Long.valueOf(jLongValue));
                    int iIndexOf2 = this.ptsInQueue.indexOf(Long.valueOf(j));
                    if (iIndexOf >= 0 && iIndexOf2 >= 0) {
                        int i = iIndexOf + 1;
                        if (iIndexOf2 > i) {
                            this.bFrameCount = (iIndexOf2 - iIndexOf) - 1;
                            StringBuilder sb = new StringBuilder("Encoder output pts disorder. ");
                            sb.append("pts between I frame ");
                            sb.append(this.ptsInQueue.get(iIndexOf).longValue() / 1000);
                            sb.append("ms and P frame ");
                            sb.append(this.ptsInQueue.get(iIndexOf2).longValue() / 1000);
                            sb.append("ms: ");
                            while (i < iIndexOf2) {
                                sb.append(this.ptsInQueue.get(i).longValue() / 1000);
                                i++;
                                if (i >= iIndexOf2) {
                                    str = "ms.";
                                } else {
                                    str = "ms, ";
                                }
                                sb.append(str);
                            }
                            AVLog.logKibana(5, "HardwareVideoEncoder", sb.toString(), null);
                        } else {
                            this.bFrameCount = 0;
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Can't find I frame pts ");
                        sb2.append(jLongValue);
                        sb2.append(" or P frame pts ");
                        sb2.append(j);
                        sb2.append(" in ptsInQueue.");
                        AVLog.logKibana(6, "HardwareVideoEncoder", StringBuilderCache.release(sb2), null);
                        this.bFrameCount = 0;
                        return 0;
                    }
                }
                this.ptsOutQueue.offer(Long.valueOf(j));
            }
            return this.bFrameCount;
        }
    }

    public class DtsQueueFixed extends DtsQueue {
        public final LinkedList<EncodedFrame> encodedFrameList;
        public long lastDtsOut;
        public int minusIntervalCount;
        public final LinkedList<Long> ptsInQueue;

        @Override // com.ss.avframework.codec.HardwareVideoEncoder.DtsQueue
        public void savePtsIn(long j) {
            super.savePtsIn(j);
            this.ptsInQueue.offer(Long.valueOf(j));
        }

        public DtsQueueFixed() {
            super();
            this.encodedFrameList = new LinkedList<>();
            this.ptsInQueue = new LinkedList<>();
            this.minusIntervalCount = -1;
        }

        @Override // com.ss.avframework.codec.HardwareVideoEncoder.DtsQueue
        public void encoded(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            long j = bufferInfo.presentationTimeUs;
            boolean z = true;
            if ((bufferInfo.flags & 1) == 0) {
                z = false;
            }
            int iCheckBFrameCount = checkBFrameCount(j, z);
            if (iCheckBFrameCount < 0) {
                EncodedFrame encodedFrame = new EncodedFrame();
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.limit());
                encodedFrame.encodedData = byteBufferAllocateDirect;
                byteBufferAllocateDirect.put(byteBuffer);
                encodedFrame.encodedInfo = bufferInfo;
                this.encodedFrameList.offer(encodedFrame);
                return;
            }
            EncodedFrame encodedFramePollFirst = this.encodedFrameList.pollFirst();
            while (encodedFramePollFirst != null) {
                encodedWithBFrameCount(encodedFramePollFirst.encodedData, encodedFramePollFirst.encodedInfo, iCheckBFrameCount);
                encodedFramePollFirst = this.encodedFrameList.pollFirst();
            }
            encodedWithBFrameCount(byteBuffer, bufferInfo, iCheckBFrameCount);
        }

        private void encodedWithBFrameCount(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i) {
            long j;
            long jLongValue;
            long j2 = bufferInfo.presentationTimeUs;
            if (i >= 0) {
                if (i == 0) {
                    HardwareVideoEncoder.this.nativeEncoded(byteBuffer, byteBuffer.limit(), bufferInfo.flags, 0, j2, j2);
                    return;
                }
                synchronized (this) {
                    long j3 = 1000000 / HardwareVideoEncoder.this.fps;
                    if (this.minusIntervalCount < 0) {
                        this.minusIntervalCount = (i + 1) / 2;
                    }
                    if (!this.ptsInQueue.isEmpty()) {
                        if (this.minusIntervalCount > 0) {
                            long jLongValue2 = this.ptsInQueue.getFirst().longValue();
                            int i2 = this.minusIntervalCount;
                            jLongValue = jLongValue2 - (i2 * j3);
                            this.minusIntervalCount = i2 - 1;
                        } else {
                            jLongValue = this.ptsInQueue.poll().longValue();
                        }
                        j = jLongValue - 100000;
                    } else {
                        j = this.lastDtsOut + j3;
                    }
                    if (j < this.lastDtsOut) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("last dts out: ");
                        sb.append(this.lastDtsOut);
                        sb.append(", current dts out: ");
                        sb.append(j);
                        AVLog.logToIODevice2(6, "HardwareVideoEncoder", StringBuilderCache.release(sb), (Throwable) null, 12, 30000);
                        j = this.lastDtsOut + ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                    }
                    if (j > j2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("pts out: ");
                        sb2.append(j2);
                        sb2.append(", dts out: ");
                        sb2.append(j);
                        AVLog.logToIODevice2(6, "HardwareVideoEncoder", StringBuilderCache.release(sb2), (Throwable) null, 13, 30000);
                        j = j2;
                    }
                    this.lastDtsOut = j;
                }
                HardwareVideoEncoder.this.nativeEncoded(byteBuffer, byteBuffer.limit(), bufferInfo.flags, 0, j2, j);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("why bFrameCount < 0? ");
            sb3.append(i);
            throw new AndroidRuntimeException(StringBuilderCache.release(sb3));
        }
    }

    private synchronized int mapProfileLevel(int i) {
        int i2;
        i2 = 2;
        if (i != 2) {
            if (i != 3) {
                i2 = 1;
            } else {
                i2 = 8;
            }
        }
        return i2;
    }

    @Override // com.ss.avframework.engine.VideoEncoder
    public int getIntValue(String str) {
        if ("video_encoder_get_frame_qp".equals(str)) {
            return this.frameQP;
        }
        return 0;
    }

    private int bitrateWithRatio(int i) {
        double d = i;
        double d2 = this.bitrateRatio;
        if (d2 > 0.0d) {
            d *= d2;
        }
        if (this.realHasBFrame) {
            double d3 = this.bFrameBitrateRatio;
            if (d3 > 0.0d) {
                d *= d3;
            }
        }
        double d4 = this.roiBitrateRatio;
        if (d4 > 0.0d) {
            d *= d4;
        }
        return (int) d;
    }

    private boolean shouldForceKeyFrame(long j) {
        long j2 = this.forcedKeyFrameNs;
        if (j2 > 0 && j > this.lastKeyFrameNs + j2) {
            return true;
        }
        return false;
    }

    public enum YuvFormat {
        I420 { // from class: com.ss.avframework.codec.HardwareVideoEncoder.YuvFormat.1
            @Override // com.ss.avframework.codec.HardwareVideoEncoder.YuvFormat
            public void fillBuffer(ByteBuffer byteBuffer, VideoFrame.Buffer buffer) {
                VideoFrame.I420Buffer i420 = buffer.toI420();
                YuvHelper.I420Copy(i420.getDataY(), i420.getStrideY(), i420.getDataU(), i420.getStrideU(), i420.getDataV(), i420.getStrideV(), byteBuffer, i420.getWidth(), i420.getHeight());
                i420.release();
            }
        },
        NV12 { // from class: com.ss.avframework.codec.HardwareVideoEncoder.YuvFormat.2
            @Override // com.ss.avframework.codec.HardwareVideoEncoder.YuvFormat
            public void fillBuffer(ByteBuffer byteBuffer, VideoFrame.Buffer buffer) {
                VideoFrame.I420Buffer i420 = buffer.toI420();
                YuvHelper.I420ToNV12(i420.getDataY(), i420.getStrideY(), i420.getDataU(), i420.getStrideU(), i420.getDataV(), i420.getStrideV(), byteBuffer, i420.getWidth(), i420.getHeight());
                i420.release();
            }
        };

        public abstract void fillBuffer(ByteBuffer byteBuffer, VideoFrame.Buffer buffer);

        public static YuvFormat valueOf(int i) {
            if (i != 19) {
                if (i != 21 && i != 2141391872 && i != 2141391876) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported colorFormat: ");
                    sb.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return NV12;
            }
            return I420;
        }
    }

    private boolean isKeyFrame(byte b) {
        if (this.codecType.equals("video/avc")) {
            if ((b & 31) == 5) {
                return true;
            }
            return false;
        }
        if (!this.codecType.equals(MediaCodecUtils.ByteVC1Mime)) {
            return false;
        }
        int i = (b & 126) >> 1;
        if (i == 16 || i == 17 || i == 18 || i == 19 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    private void requestKeyFrame(long j) {
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            MediaCodec mediaCodec = this.codec;
            if (mediaCodec != null) {
                mediaCodec.setParameters(bundle);
            }
            this.lastKeyFrameNs = j;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.cod1.har", "rekfra", "java/lang/IllegalStateException", ProfileManager.VERSION);
            AVLog.e("HardwareVideoEncoder", O.C("requestKeyFrame failed\n", e.getMessage()));
        }
    }

    private void parseEncoderStrategy(TEBundle tEBundle) {
        if (tEBundle.contains("videoEncoderStrategy")) {
            try {
                JSONObject jSONObject = new JSONObject(tEBundle.getString("videoEncoderStrategy"));
                if (!jSONObject.isNull("bitrateRatio")) {
                    this.bitrateRatio = JSONObjectProtectorUtils.getDouble(jSONObject, "bitrateRatio");
                }
                if (!jSONObject.isNull("enableBFrame")) {
                    this.enableBFrame = JSONObjectProtectorUtils.getBoolean(jSONObject, "enableBFrame");
                }
                if (!jSONObject.isNull("bFrameBitrateRatio")) {
                    this.bFrameBitrateRatio = JSONObjectProtectorUtils.getDouble(jSONObject, "bFrameBitrateRatio");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.cod1.har", "paenc2str3", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void releaseCodec(MediaCodec mediaCodec) {
        AVLog.iod("HardwareVideoEncoder", "Releasing MediaCodec on output thread");
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                mediaCodec.release();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.har", "relcod1", "java/lang/Exception", ProfileManager.VERSION);
                AVLog.ioe("HardwareVideoEncoder", "codecTexture stop failed: " + e);
            }
        }
        GlRenderDrawer glRenderDrawer = this.drawer;
        if (glRenderDrawer != null) {
            glRenderDrawer.release();
            this.drawer = null;
        }
        if (this.encoder_surface != null) {
            GLES20.glFinish();
            this.encoder_surface.release();
            this.encoder_surface = null;
        }
        Surface surface = this.textureInputSurface;
        if (surface != null) {
            surface.release();
            this.textureInputSurface = null;
        }
        AVLog.iod("HardwareVideoEncoder", "Release on output thread done");
    }

    @Override // com.ss.avframework.engine.VideoEncoder
    public int Encode(VideoFrame videoFrame) throws MediaCodec.CryptoException {
        int iEncodeByteBuffer;
        int i;
        ScopeMonitor.CalcElapse(11, videoFrame.getBuffer().getCaptureMs(), TimeUtils.currentTimeMs());
        if (this.codec == null) {
            this.mSummary.encodeStatus = -1;
            return -1;
        }
        this.mThreadChecker.checkIsOnValidThread();
        this.mSummary.inputFrameCount++;
        boolean z = videoFrame.getBuffer() instanceof VideoFrame.TextureBuffer;
        if (z != this.useSurfaceMode) {
            this.mSummary.encodeStatus = -2;
            return -2;
        }
        SafeHandlerThread safeHandlerThread = this.outputThread;
        if (safeHandlerThread != null) {
            safeHandlerThread.post(new Runnable() { // from class: com.ss.avframework.codec.HardwareVideoEncoder.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    HardwareVideoEncoder.this.deliverEncodedImage();
                }
            });
        }
        if (z) {
            iEncodeByteBuffer = encodeTextureBuffer(videoFrame);
        } else {
            iEncodeByteBuffer = encodeByteBuffer(videoFrame);
        }
        EncoderSummary encoderSummary = this.mSummary;
        if (iEncodeByteBuffer < 0) {
            i = iEncodeByteBuffer - 100;
        } else {
            i = iEncodeByteBuffer;
        }
        encoderSummary.encodeStatus = i;
        return iEncodeByteBuffer;
    }

    private void checkMultiSlice(ByteBuffer byteBuffer) {
        int i;
        int i2;
        if (this.mIsMultiSlice >= 0) {
            return;
        }
        if (this.codecType.equals("video/avc")) {
            this.mIsMultiSlice = 0;
            return;
        }
        if (!this.codecType.equals(MediaCodecUtils.ByteVC1Mime)) {
            return;
        }
        int i3 = 0;
        for (int iPosition = byteBuffer.position(); iPosition != byteBuffer.limit(); iPosition++) {
            byte b = byteBuffer.get(iPosition);
            if (b == 0) {
                i3++;
                if (i3 > 3) {
                    this.mIsMultiSlice = 2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Lack of anti-conflict byte detected: model ");
                    sb.append(Build.MODEL);
                    AVLog.logKibana(5, "HardwareVideoEncoder", StringBuilderCache.release(sb), null);
                    return;
                }
            } else {
                if (b == 1 && ((i3 == 2 || i3 == 3) && ((i = (byteBuffer.get(iPosition + 1) & 126) >> 1) <= 9 || (i >= 16 && i <= 21)))) {
                    if (((byteBuffer.get(iPosition + 3) >> 7) & 1) == 0) {
                        i2 = 1;
                    } else {
                        int i4 = this.mIsMultiSlice;
                        i2 = i4 == -2 ? 0 : i4 - 1;
                    }
                    this.mIsMultiSlice = i2;
                    if (i2 == 1) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Multi-slice detected: model ");
                        sb2.append(Build.MODEL);
                        sb2.append(", width ");
                        sb2.append(this.width);
                        sb2.append(", height ");
                        sb2.append(this.height);
                        sb2.append(", fps ");
                        sb2.append(this.fps);
                        sb2.append(", bitrate ");
                        sb2.append(this.adjustedBitrate / 1000);
                        sb2.append("kbps");
                        AVLog.logKibana(5, "HardwareVideoEncoder", StringBuilderCache.release(sb2), null);
                    }
                    if (this.mIsMultiSlice >= 0) {
                        return;
                    }
                }
                i3 = 0;
            }
        }
    }

    private int encodeByteBuffer(VideoFrame videoFrame) throws MediaCodec.CryptoException {
        long j;
        if (this.noDropFrame) {
            this.frameInCount++;
        }
        long ptsIn = this.mDtsQueue.getPtsIn(videoFrame.getTimestampNs() / 1000) * 1000;
        long j2 = (500 + ptsIn) / 1000;
        try {
            MediaCodec mediaCodec = this.codec;
            if (this.noDropFrame) {
                j = -1;
            } else {
                j = 0;
            }
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(j);
            if (iDequeueInputBuffer == -1) {
                return 0;
            }
            VideoFrame.Buffer buffer = videoFrame.getBuffer();
            int height = ((buffer.getHeight() * buffer.getWidth()) * 3) / 2;
            try {
                this.yuvFormat.fillBuffer(this.codec.getInputBuffers()[iDequeueInputBuffer], buffer);
                if (this.requestIDRFrame) {
                    requestKeyFrame(ptsIn);
                    this.requestIDRFrame = false;
                }
                HardwareVideoEncodeRoi hardwareVideoEncodeRoi = this.mRoi;
                if (hardwareVideoEncodeRoi != null) {
                    try {
                        hardwareVideoEncodeRoi.encodeWithRoi(this.codec, videoFrame, this.adjustedBitrate);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.cod1.har", "encbytbuf", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                try {
                    this.codec.queueInputBuffer(iDequeueInputBuffer, 0, height, j2, 0);
                    return 0;
                } catch (IllegalStateException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.av.cod1.har", "encbytbuf", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("queueInputBuffer failed\n");
                    sb.append(e2);
                    AVLog.e("HardwareVideoEncoder", StringBuilderCache.release(sb));
                    return -4;
                }
            } catch (IllegalStateException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.av.cod1.har", "encbytbuf", "java/lang/IllegalStateException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getInputBuffers failed\n");
                sb2.append(e3);
                AVLog.e("HardwareVideoEncoder", StringBuilderCache.release(sb2));
                return -3;
            }
        } catch (IllegalStateException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.av.cod1.har", "encbytbuf", "java/lang/IllegalStateException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("dequeueInputBuffer failed\n");
            sb3.append(e4.getMessage());
            AVLog.e("HardwareVideoEncoder", StringBuilderCache.release(sb3));
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048 A[Catch: RuntimeException -> 0x00c8, TryCatch #0 {RuntimeException -> 0x00c8, blocks: (B:5:0x0013, B:9:0x002d, B:16:0x003e, B:17:0x0043, B:19:0x0048, B:20:0x004d, B:22:0x0056, B:24:0x0077, B:25:0x007a, B:27:0x0096, B:31:0x00bf, B:28:0x009c, B:30:0x00a4, B:32:0x00c3), top: B:38:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056 A[Catch: RuntimeException -> 0x00c8, TryCatch #0 {RuntimeException -> 0x00c8, blocks: (B:5:0x0013, B:9:0x002d, B:16:0x003e, B:17:0x0043, B:19:0x0048, B:20:0x004d, B:22:0x0056, B:24:0x0077, B:25:0x007a, B:27:0x0096, B:31:0x00bf, B:28:0x009c, B:30:0x00a4, B:32:0x00c3), top: B:38:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0096 A[Catch: RuntimeException -> 0x00c8, TryCatch #0 {RuntimeException -> 0x00c8, blocks: (B:5:0x0013, B:9:0x002d, B:16:0x003e, B:17:0x0043, B:19:0x0048, B:20:0x004d, B:22:0x0056, B:24:0x0077, B:25:0x007a, B:27:0x0096, B:31:0x00bf, B:28:0x009c, B:30:0x00a4, B:32:0x00c3), top: B:38:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c A[Catch: RuntimeException -> 0x00c8, TryCatch #0 {RuntimeException -> 0x00c8, blocks: (B:5:0x0013, B:9:0x002d, B:16:0x003e, B:17:0x0043, B:19:0x0048, B:20:0x004d, B:22:0x0056, B:24:0x0077, B:25:0x007a, B:27:0x0096, B:31:0x00bf, B:28:0x009c, B:30:0x00a4, B:32:0x00c3), top: B:38:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3 A[Catch: RuntimeException -> 0x00c8, TryCatch #0 {RuntimeException -> 0x00c8, blocks: (B:5:0x0013, B:9:0x002d, B:16:0x003e, B:17:0x0043, B:19:0x0048, B:20:0x004d, B:22:0x0056, B:24:0x0077, B:25:0x007a, B:27:0x0096, B:31:0x00bf, B:28:0x009c, B:30:0x00a4, B:32:0x00c3), top: B:38:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int encodeTextureBuffer(com.ss.avframework.buffer.VideoFrame r19) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.codec.HardwareVideoEncoder.encodeTextureBuffer(com.ss.avframework.buffer.VideoFrame):int");
    }

    @Override // com.ss.avframework.engine.VideoEncoder
    public void SetBitrate(int i) {
        if (!this.lossless && this.codec != null) {
            try {
                int iBitrateWithRatio = bitrateWithRatio(i);
                Bundle bundle = new Bundle();
                bundle.putInt("video-bitrate", iBitrateWithRatio);
                this.codec.setParameters(bundle);
                this.adjustedBitrate = i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update bitrate: ");
                sb.append(bitrateWithRatioLog(i, iBitrateWithRatio));
                AVLog.ioi("HardwareVideoEncoder", StringBuilderCache.release(sb));
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.har", "set15bit1", "java/lang/IllegalStateException", ProfileManager.VERSION);
                try {
                    int iBitrateWithRatio2 = bitrateWithRatio(this.adjustedBitrate);
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("video-bitrate", iBitrateWithRatio2);
                    this.codec.setParameters(bundle2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("reset bitrate: ");
                    sb2.append(bitrateWithRatioLog(this.adjustedBitrate, iBitrateWithRatio2));
                    AVLog.ioi("HardwareVideoEncoder", StringBuilderCache.release(sb2));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.av.cod1.har", "set15bit1", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("update bitrate failed");
                    sb3.append(e);
                    AVLog.e("HardwareVideoEncoder", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Update bitrate failed new bitrate ");
                    sb4.append(i);
                    sb4.append(" old bitrate ");
                    sb4.append(this.adjustedBitrate);
                    sb4.append(" cause:");
                    sb4.append(e.getMessage());
                    AVLog.ioe("HardwareVideoEncoder", StringBuilderCache.release(sb4));
                }
            }
        }
    }

    @Override // com.ss.avframework.engine.VideoEncoder
    public boolean InitEncoder(final TEBundle tEBundle) throws JSONException {
        DtsQueue dtsQueueFixed;
        String str;
        boolean z;
        this.mSummary.onInitStep(31);
        this.mSummary.parseInitParams(tEBundle);
        if (this.mThreadChecker == null) {
            this.mThreadChecker = new ThreadUtils.ThreadChecker();
        }
        this.width = tEBundle.getInt("video_width");
        this.height = tEBundle.getInt("video_height");
        int i = tEBundle.getInt("video_fps");
        this.fps = i;
        if (i <= 0) {
            i = 25;
        }
        this.fps = i;
        this.noDropFrame = tEBundle.getBool("video_no_drop_frame");
        this.enableBFrame = tEBundle.getBool("enableBFrame");
        if (tEBundle.getInt("video_enable_hard_enc_bframe") >= 0) {
            if (tEBundle.getInt("video_enable_hard_enc_bframe") > 0) {
                z = true;
            } else {
                z = false;
            }
            this.enableBFrame = z;
        }
        if (tEBundle.contains("video_const_time_period_gop")) {
            this.constTimePeriod = tEBundle.getBool("video_const_time_period_gop");
        }
        boolean bool = tEBundle.getBool("video_lossless_encode");
        this.lossless = bool;
        if (bool) {
            this.adjustedBitrate = ((((this.width * this.height) * this.fps) * 3) / 2) * 8;
        } else {
            this.adjustedBitrate = (int) tEBundle.getLong("video_bitrate");
        }
        this.keyFrameIntervalSec = tEBundle.getInt("video_gop") / this.fps;
        this.forcedKeyFrameNs = ((r0 * 1000) * 1000) / 1000;
        parseEncoderStrategy(tEBundle);
        if (tEBundle.getInt("configuration_type") == 0) {
            AVLog.ioe("HardwareVideoEncoder", "Value of TEBundle.kKeyVideoConfigurationType error, should be 1 (Annex-B)");
            this.mSummary.onInitFail(31);
            return false;
        }
        if (!tEBundle.getBool("video_fix_hardware_enc_dts") && !this.enableBFrame) {
            dtsQueueFixed = new DtsQueue();
        } else {
            dtsQueueFixed = new DtsQueueFixed();
        }
        this.mDtsQueue = dtsQueueFixed;
        boolean bool2 = tEBundle.getBool("video_encode_perf_prior");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoEncodePerfPrior ");
        if (bool2) {
            str = "enabled";
        } else {
            str = "disabled";
        }
        sb.append(str);
        AVLog.iow("HardwareVideoEncoder", StringBuilderCache.release(sb));
        if (!bool2) {
            return initEncoderWithInfo(tEBundle, MediaCodecUtils.findCodecForType(this.codecType, true));
        }
        if (this.mSelector == null) {
            this.mSelector = new MediaCodecUtils.HardwareEncoderSelector(this.codecType);
        }
        return this.mSelector.selectEncoder(new MediaCodecUtils.HardwareEncoderSelector.CodecInfoHandler() { // from class: X.0OgI
            @Override // com.ss.avframework.codec.MediaCodecUtils.HardwareEncoderSelector.CodecInfoHandler
            public final boolean initEncoderWithCodecInfo(MediaCodecInfo mediaCodecInfo) {
                return this.LIZ.lambda$InitEncoder$0(tEBundle, mediaCodecInfo);
            }
        });
    }

    private boolean createEncoderInternal(TEBundle tEBundle) throws IOException {
        int i;
        int i2;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel;
        this.lastKeyFrameNs = -1L;
        this.mSummary.onInitStep(51);
        try {
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.codecType, this.width, this.height);
            mediaFormatCreateVideoFormat.setInteger("bitrate", this.adjustedBitrate);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", this.fps);
            if (this.constTimePeriod) {
                i = -1;
            } else {
                i = this.keyFrameIntervalSec;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Using constant time period [");
            sb.append(this.constTimePeriod);
            sb.append("] with i frame interval [");
            sb.append(i);
            sb.append("s]");
            AVLog.iow("HardwareVideoEncoder", StringBuilderCache.release(sb));
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", i);
            if (this.enableBFrame) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            mediaFormatCreateVideoFormat.setInteger("max-bframes", i2);
            mediaFormatCreateVideoFormat.setInteger("bitrate-mode", getBitrateMode(tEBundle, true));
            if (this.codecType.equals("video/avc")) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = this.info.getCapabilitiesForType(this.codecType).profileLevels;
                int length = codecProfileLevelArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        codecProfileLevel = codecProfileLevelArr[i3];
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Profile = ");
                        sb2.append(codecProfileLevel.profile);
                        sb2.append(", Level = ");
                        sb2.append(codecProfileLevel.level);
                        AVLog.d("HardwareVideoEncoder", StringBuilderCache.release(sb2));
                        int i4 = codecProfileLevel.profile;
                        if (i4 == 1) {
                            AVLog.d("HardwareVideoEncoder", "Support Baseline Profile!");
                        } else if (i4 == 2) {
                            AVLog.d("HardwareVideoEncoder", "Support Main Profile!");
                        } else if (i4 == 8) {
                            AVLog.d("HardwareVideoEncoder", "Support High Profile!");
                        }
                        if (codecProfileLevel.profile == mapProfileLevel(tEBundle.getInt("video_profileLevel"))) {
                            break;
                        }
                        i3++;
                    } else {
                        codecProfileLevel = null;
                        break;
                    }
                }
                int i5 = Build.VERSION.SDK_INT;
                if (codecProfileLevel != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Set Profile: ");
                    sb3.append(codecProfileLevel.profile);
                    sb3.append(", Level = ");
                    sb3.append(codecProfileLevel.level);
                    AVLog.d("HardwareVideoEncoder", StringBuilderCache.release(sb3));
                    mediaFormatCreateVideoFormat.setInteger("profile", codecProfileLevel.profile);
                    mediaFormatCreateVideoFormat.setInteger("level", codecProfileLevel.level);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Android SDK version ");
                    sb4.append(i5);
                    sb4.append(", dstProfileLevel ");
                    sb4.append(codecProfileLevel);
                    this.mSummary.onInitFail(51, new Throwable(StringBuilderCache.release(sb4)));
                    return false;
                }
            } else if (this.codecType.equals(MediaCodecUtils.ByteVC1Mime)) {
                if (tEBundle.getInt("video_profileLevel") != 5) {
                    mediaFormatCreateVideoFormat.setInteger("profile", 1);
                } else {
                    mediaFormatCreateVideoFormat.setInteger("profile", 2);
                }
                mediaFormatCreateVideoFormat.setInteger("level", 256);
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Unsupported codec type: ");
                sb5.append(this.codecType);
                AVLog.ioe("HardwareVideoEncoder", StringBuilderCache.release(sb5));
                this.mSummary.onInitFail(52);
                return false;
            }
            try {
                if (this.mRoi == null) {
                    this.mRoi = HardwareVideoEncodeRoi.createRoiProcessor(this.codecName, tEBundle);
                }
                HardwareVideoEncodeRoi hardwareVideoEncodeRoi = this.mRoi;
                if (hardwareVideoEncodeRoi != null) {
                    hardwareVideoEncodeRoi.configureRoi(mediaFormatCreateVideoFormat);
                }
                setupEncodeQPIfNeeded(this.codecName, mediaFormatCreateVideoFormat, tEBundle);
                checkGetFrameQPEnable(tEBundle, mediaFormatCreateVideoFormat);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.har", "cenc2int1", "java/lang/Exception", ProfileManager.VERSION);
                AVLog.ioe("HardwareVideoEncoder", "init roi or qp range failed. ", e);
            }
            if (this.useSurfaceMode) {
                this.mSummary.onInitStep(52);
                mediaFormatCreateVideoFormat.setInteger("color-format", this.surfaceColorFormat.intValue());
                MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(this.codecName);
                this.codec = mediaCodecCreateByCodecName;
                mediaCodecCreateByCodecName.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                this.mSummary.onInitStep(53);
                try {
                    this.textureInputSurface = this.codec.createInputSurface();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.av.cod1.har", "cenc2int1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                this.drawer = new GlRenderDrawer();
                GLSurface gLSurface = new GLSurface();
                this.encoder_surface = gLSurface;
                gLSurface.nativeSurfaceCreate(this.width, this.height, this.textureInputSurface);
                this.encoder_surface.nativeMakeCurrent();
                this.mSummary.onInitStep(54);
                this.currDisplay = EGL14.eglGetCurrentDisplay();
                EGLSurface eGLSurfaceEglGetCurrentSurface = EGL14.eglGetCurrentSurface(12378);
                this.currSurface = eGLSurfaceEglGetCurrentSurface;
                if (eGLSurfaceEglGetCurrentSurface != null && this.currDisplay != null) {
                    this.mSummary.onInitStep(55);
                    this.codec.start();
                } else {
                    throw new IllegalStateException("currSurface " + this.currSurface + ", currDisplay " + this.currDisplay);
                }
            } else {
                this.mSummary.onInitStep(56);
                mediaFormatCreateVideoFormat.setInteger("color-format", this.yuvColorFormat.intValue());
                MediaCodec mediaCodecCreateByCodecName2 = MediaCodec.createByCodecName(this.codecName);
                this.codec = mediaCodecCreateByCodecName2;
                mediaCodecCreateByCodecName2.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                this.mSummary.onInitStep(57);
                this.codec.start();
            }
            AVLog.d("HardwareVideoEncoder", "Format: " + mediaFormatCreateVideoFormat);
            try {
                HardwareVideoEncodeRoi hardwareVideoEncodeRoi2 = this.mRoi;
                if (hardwareVideoEncodeRoi2 != null) {
                    hardwareVideoEncodeRoi2.checkSupportRoi(this.codec, tEBundle);
                    this.roiBitrateRatio = this.mRoi.getRoiSettingBitrateRatio();
                } else {
                    this.roiBitrateRatio = HardwareVideoEncodeRoi.getRoiSettingBitrateRatio(tEBundle);
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.av.cod1.har", "cenc2int1", "java/lang/Exception", ProfileManager.VERSION);
            }
            SetBitrate(this.adjustedBitrate);
            SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LSHwEncoderReadThread");
            this.outputThread = safeHandlerThreadLockThread;
            ThreadMethodProxy.start(safeHandlerThreadLockThread);
            this.mSummary.onInitStep(CameraPositionSearchWaitTime.DEFAULT);
            this.mSummary.initSuccessTime = System.currentTimeMillis();
            return true;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.av.cod1.har", "cenc2int1", "java/lang/Exception", ProfileManager.VERSION);
            this.mSummary.onInitFail(54, e4);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("initEncodeInternal failed: ");
            sb6.append(e4.getMessage());
            AVLog.ioe("HardwareVideoEncoder", StringBuilderCache.release(sb6));
            MediaCodec mediaCodec = this.codec;
            this.codec = null;
            releaseCodec(mediaCodec);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$InitEncoder$0(TEBundle tEBundle, MediaCodecInfo mediaCodecInfo) {
        boolean zInitEncoderWithInfo = initEncoderWithInfo(tEBundle, mediaCodecInfo);
        if (!zInitEncoderWithInfo) {
            this.mSummary.onFailedCodec();
        }
        return zInitEncoderWithInfo;
    }

    private String bitrateWithRatioLog(int i, int i2) {
        return String.format(Locale.getDefault(), "%d = %d * %.2f * %.2f * %.2f", Integer.valueOf(i2), Integer.valueOf(i), Double.valueOf(this.bitrateRatio), Double.valueOf(this.bFrameBitrateRatio), Double.valueOf(this.roiBitrateRatio));
    }

    private void checkGetFrameQPEnable(TEBundle tEBundle, MediaFormat mediaFormat) {
        if (!tEBundle.getBool("video_encoder_get_frame_qp")) {
            this.frameQPEnabled = -1;
        } else if (!this.info.getCapabilitiesForType(this.codecType).isFeatureSupported("encoding-statistics")) {
            this.frameQPEnabled = -2;
        } else {
            this.frameQPEnabled = 1;
            mediaFormat.setInteger("video-encoding-statistics-level", 1);
        }
        AVLog.iow("HardwareVideoEncoder", "frameQPEnabled " + this.frameQPEnabled);
    }

    private int getBitrateMode(TEBundle tEBundle, boolean z) {
        MediaCodecInfo.EncoderCapabilities encoderCapabilities;
        this.bitrateMode = -1;
        if (tEBundle.contains("video_hard_enc_bitrate_mode")) {
            this.bitrateMode = tEBundle.getInt("video_hard_enc_bitrate_mode");
        }
        int i = this.bitrateMode;
        if (i < 0 || i > 2) {
            this.bitrateMode = 1;
        }
        String[] strArr = {"CQ", "VBR", "CBR"};
        MediaCodecInfo.CodecCapabilities capabilitiesForType = this.info.getCapabilitiesForType(this.codecType);
        if (capabilitiesForType != null && (encoderCapabilities = capabilitiesForType.getEncoderCapabilities()) != null && !encoderCapabilities.isBitrateModeSupported(this.bitrateMode)) {
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Set bitrate mode fail: ");
                sb.append(strArr[this.bitrateMode]);
                sb.append(" unsupported.");
                AVLog.iow("HardwareVideoEncoder", StringBuilderCache.release(sb));
            }
            this.bitrateMode = 1;
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Set bitrate mode: ");
            sb2.append(strArr[this.bitrateMode]);
            AVLog.iow("HardwareVideoEncoder", StringBuilderCache.release(sb2));
        }
        return this.bitrateMode;
    }

    private boolean initEncoderWithInfo(TEBundle tEBundle, MediaCodecInfo mediaCodecInfo) {
        this.mSummary.onInitStep(41);
        this.info = mediaCodecInfo;
        if (mediaCodecInfo == null) {
            this.mSummary.onInitFail(41);
            return false;
        }
        String name = mediaCodecInfo.getName();
        Integer numSelectColorFormat = MediaCodecUtils.selectColorFormat(MediaCodecUtils.TEXTURE_COLOR_FORMATS, this.info.getCapabilitiesForType(this.codecType), name);
        Integer numSelectColorFormat2 = MediaCodecUtils.selectColorFormat(MediaCodecUtils.ENCODER_COLOR_FORMATS, this.info.getCapabilitiesForType(this.codecType), name);
        setupCodecName(name, numSelectColorFormat, numSelectColorFormat2);
        boolean z = !tEBundle.getBool("video_is_yuv_frame");
        this.useSurfaceMode = z;
        if (!z ? numSelectColorFormat2 != null : numSelectColorFormat != null) {
            return createEncoderInternal(tEBundle);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("useSurfaceMode ");
        sb.append(this.useSurfaceMode);
        sb.append(", surfaceColorFormat ");
        sb.append(numSelectColorFormat);
        sb.append(", yuvColorFormat ");
        sb.append(numSelectColorFormat2);
        AVLog.ioe("HardwareVideoEncoder", StringBuilderCache.release(sb));
        this.mSummary.onInitFail(42);
        return false;
    }

    private void setupCodecName(String str, Integer num, Integer num2) {
        this.codecName = str;
        this.surfaceColorFormat = num;
        this.yuvColorFormat = num2;
        this.yuvFormat = YuvFormat.valueOf(num2.intValue());
    }

    private void setupEncodeQPIfNeeded(String str, MediaFormat mediaFormat, TEBundle tEBundle) {
        if (!tEBundle.contains("enable_video_qp_range")) {
            AVLog.ioe("HardwareVideoEncoder", "setup qp error. enable_video_qp_range is null.");
            return;
        }
        if (!tEBundle.contains("video_qp_settings")) {
            AVLog.ioe("HardwareVideoEncoder", "setup qp error. video_qp_settings is null.");
            return;
        }
        boolean bool = tEBundle.getBool("enable_video_qp_range");
        String string = tEBundle.getString("video_qp_settings");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setup qp config. enable_video_qp_range:");
        sb.append(bool);
        sb.append(" video_qp_settings:");
        sb.append(string);
        AVLog.ioi("HardwareVideoEncoder", StringBuilderCache.release(sb));
        if (bool) {
            Chipset.create(str).setupQPConfig(mediaFormat, string);
        }
    }
}
