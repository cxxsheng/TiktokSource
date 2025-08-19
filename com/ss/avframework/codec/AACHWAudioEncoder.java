package com.ss.avframework.codec;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.engine.AudioEncoder;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class AACHWAudioEncoder extends AudioEncoder {
    public static final String TAG = "AACHWAudioEncoder";
    public int mBitWidth;
    public int mBitrateBps;
    public int mChannelCount;
    public MediaCodec mCodec;
    public Runnable mEncodeRunnable;
    public SafeHandlerThread mEncodeThread;
    public Handler mHandler;
    public int mProfile;
    public int mSampleRateHz;
    public final String mCodecMime = "audio/mp4a-latm";
    public final Queue<AudioFrameBuffer> mBufferQueue = new LinkedList();
    public final MediaCodec.BufferInfo mBufferInfo = new MediaCodec.BufferInfo();
    public final int MAX_BUFFER_SIZE = 50;
    public final int FRAME_PARAM_ERROR = -101;
    public final int FRAME_SIZE_ERROR = -102;
    public final int NO_AVAILABLE_BUFFER_ERROR = -103;
    public final int POST_RUNNABLE_ERROR = -104;
    public final int BYTEBUFFER_OPERATION_ERROR = -105;
    public boolean mHardware = true;

    public static String GetSupportedFormats() {
        return "audio_type=audio/mp4a-latm";
    }

    public int convertAacProfile(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 3) {
            return i != 4 ? -1 : 29;
        }
        return 5;
    }

    @Override // com.ss.avframework.engine.AudioEncoder
    public String getEncoderInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            MediaCodec mediaCodec = this.mCodec;
            if (mediaCodec != null) {
                jSONObject.put("codec_name", mediaCodec.getName());
            }
            jSONObject.put("hardware", this.mHardware);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.cod1.AACHWAudioEncoder", "genc2i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public AudioFrameBuffer pollFilledFrameBuffer() {
        AudioFrameBuffer audioFrameBuffer = null;
        for (AudioFrameBuffer audioFrameBuffer2 : this.mBufferQueue) {
            if (audioFrameBuffer2.mUsed == 1 && (audioFrameBuffer == null || audioFrameBuffer.mTimestampUs > audioFrameBuffer2.mTimestampUs)) {
                audioFrameBuffer = audioFrameBuffer2;
            }
        }
        return audioFrameBuffer;
    }

    public AACHWAudioEncoder() {
        SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LSAacHwEncodeThread");
        this.mEncodeThread = safeHandlerThreadLockThread;
        ThreadMethodProxy.start(safeHandlerThreadLockThread);
        this.mHandler = this.mEncodeThread.getHandler();
    }

    public boolean setupCodecName() {
        for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
            try {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                if (codecInfoAt != null && codecInfoAt.isEncoder()) {
                    for (String str : codecInfoAt.getSupportedTypes()) {
                        if ("audio/mp4a-latm".equals(str)) {
                            return true;
                        }
                    }
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.AACHWAudioEncoder", "setupCodecName", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                AVLog.ioe(TAG, "Cannot retrieve encoder codec info " + e);
            }
        }
        return false;
    }

    private AudioFrameBuffer getAvailableFrameBuffer() {
        AudioFrameBuffer next;
        Iterator<AudioFrameBuffer> it = this.mBufferQueue.iterator();
        do {
            if (it.hasNext()) {
                next = it.next();
            } else {
                AudioFrameBuffer audioFrameBuffer = null;
                if (this.mBufferQueue.size() < 50) {
                    AudioFrameBuffer audioFrameBuffer2 = new AudioFrameBuffer();
                    this.mBufferQueue.add(audioFrameBuffer2);
                    return audioFrameBuffer2;
                }
                int i = 0;
                int i2 = 0;
                for (AudioFrameBuffer audioFrameBuffer3 : this.mBufferQueue) {
                    if (audioFrameBuffer3.mUsed == 1) {
                        i2++;
                        audioFrameBuffer3.mUsed = 0;
                        if (audioFrameBuffer == null) {
                            audioFrameBuffer = audioFrameBuffer3;
                        }
                    } else {
                        i++;
                    }
                }
                if (audioFrameBuffer != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Buffer queue size ");
                    sb.append(this.mBufferQueue.size());
                    sb.append(", dropped ");
                    sb.append(i2);
                    sb.append(" audio frames.");
                    AVLog.logToIODevice2(5, TAG, StringBuilderCache.release(sb), (Throwable) null, 58, 10000);
                    return audioFrameBuffer;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Buffer queue size ");
                sb2.append(this.mBufferQueue.size());
                sb2.append(", ");
                sb2.append(i);
                sb2.append(" frames are in use.");
                AVLog.logToIODevice2(6, TAG, StringBuilderCache.release(sb2), (Throwable) null, 59, 10000);
                return audioFrameBuffer;
            }
        } while (next.mUsed != 0);
        return next;
    }

    @Override // com.ss.avframework.engine.AudioEncoder, com.bytedance.velivepusher.engine.NativeObject
    public void release() {
        Thread looperThread;
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        QmiHandler.removeCallbacks2(handler, this.mEncodeRunnable);
        final Object obj = new Object();
        final boolean[] zArr = {true};
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.codec.AACHWAudioEncoder.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws MediaCodec.CryptoException {
                AACHWAudioEncoder.this.releaseInternal();
                synchronized (obj) {
                    zArr[0] = false;
                    obj.notifyAll();
                }
            }
        });
        synchronized (obj) {
            try {
                obj.wait(1000L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.AACHWAudioEncoder", "rel", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
            if (zArr[0] && (looperThread = ThreadMethodProxy.getLooperThread(this.mHandler.getLooper())) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Thread \"");
                sb.append(looperThread.getName());
                sb.append("\" id: ");
                sb.append(looperThread.getId());
                sb.append(", status: ");
                sb.append(looperThread.getState());
                sb.append(", stack: ");
                sb.append(Arrays.toString(looperThread.getStackTrace()));
                AVLog.logKibana(6, TAG, StringBuilderCache.release(sb), null);
            }
        }
        SafeHandlerThreadPoolExecutor.unlockThread(this.mEncodeThread);
        this.mEncodeThread = null;
        this.mHandler = null;
    }

    public void releaseInternal() throws MediaCodec.CryptoException {
        MediaCodec mediaCodec = this.mCodec;
        if (mediaCodec == null) {
            return;
        }
        try {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(1000000L);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer byteBuffer = this.mCodec.getInputBuffers()[iDequeueInputBuffer];
                if (byteBuffer != null) {
                    byteBuffer.position(0);
                    byteBuffer.limit(0);
                }
                this.mCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
            } else {
                AVLog.ioe(TAG, "Failed to get an available input buffer in 1 second.");
            }
            tryFetchEncodedFrame(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.cod1.AACHWAudioEncoder", "relint1", "java/lang/Exception", ProfileManager.VERSION);
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("signalEndOfInputStream failed\n");
            sb.append(e.getMessage());
            AVLog.ioe(str, StringBuilderCache.release(sb));
        }
        try {
            MediaCodec mediaCodec2 = this.mCodec;
            if (mediaCodec2 != null) {
                mediaCodec2.stop();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.av.cod1.AACHWAudioEncoder", "relint1", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Encoder stop failed. message: ");
            sb2.append(e2.getMessage());
            sb2.append(", cause: ");
            sb2.append(e2.getCause());
            sb2.append(", stack: ");
            sb2.append(Log.getStackTraceString(e2));
            AVLog.logKibana(6, str2, StringBuilderCache.release(sb2), null);
        }
        try {
            MediaCodec mediaCodec3 = this.mCodec;
            this.mCodec = null;
            if (mediaCodec3 != null) {
                mediaCodec3.release();
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.av.cod1.AACHWAudioEncoder", "relint1", "java/lang/Exception", ProfileManager.VERSION);
            String str3 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Encoder release failed. message: ");
            sb3.append(e3.getMessage());
            sb3.append(", cause: ");
            sb3.append(e3.getCause());
            sb3.append(", stack: ");
            sb3.append(Log.getStackTraceString(e3));
            AVLog.logKibana(6, str3, StringBuilderCache.release(sb3), null);
        }
    }

    public class AudioFrameBuffer {
        public ByteBuffer mFrame;
        public int mSamplesPerChannel;
        public long mTimestampUs;
        public volatile int mUsed;

        public AudioFrameBuffer() {
        }
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void setNativeObj(long j) {
        if (j == 0) {
            release();
        }
        super.setNativeObj(j);
    }

    @Override // com.ss.avframework.engine.AudioEncoder
    public boolean InitEncoder(TEBundle tEBundle) {
        this.mSampleRateHz = tEBundle.getInt("audio_sample");
        this.mChannelCount = tEBundle.getInt("audio_channels");
        this.mBitWidth = tEBundle.getInt("audio_bit_width");
        this.mBitrateBps = tEBundle.getInt("audio_bit_rate");
        int i = tEBundle.getInt("audio_profileLevel");
        this.mProfile = i;
        return initEncoderInternal(this.mSampleRateHz, this.mChannelCount, this.mBitWidth, this.mBitrateBps, i);
    }

    public String getAacProfileName(int i) {
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown profile ");
                    sb.append(i);
                    return StringBuilderCache.release(sb);
                }
                return "AAC-HEv2";
            }
            return "AAC-HE";
        }
        return "AAC-LC";
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void parseRealAACProfile(java.nio.ByteBuffer r8) throws org.json.JSONException {
        /*
            r7 = this;
            int r0 = r8.position()
            byte r2 = r8.get()
            r5 = 3
            int r2 = r2 >> r5
            r8.position(r0)
            int r1 = r7.mProfile
            r0 = 2
            r6 = 1
            r4 = 5
            if (r2 != r0) goto L19
            r5 = 1
        L15:
            r6 = 0
        L16:
            if (r5 == r1) goto L5a
            goto L24
        L19:
            if (r2 == r4) goto L15
            r0 = 29
            if (r2 != r0) goto L21
            r5 = 4
            goto L15
        L21:
            int r5 = r2 + 100
            goto L16
        L24:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L40
            r3.<init>()     // Catch: java.lang.Exception -> L40
            java.lang.String r1 = "preset_audio_profile"
            int r0 = r7.mProfile     // Catch: java.lang.Exception -> L40
            r3.put(r1, r0)     // Catch: java.lang.Exception -> L40
            java.lang.String r0 = "real_audio_profile"
            r3.put(r0, r5)     // Catch: java.lang.Exception -> L40
            java.lang.String r2 = com.ss.avframework.codec.AACHWAudioEncoder.TAG     // Catch: java.lang.Exception -> L40
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)     // Catch: java.lang.Exception -> L40
            r0 = 0
            com.ss.avframework.utils.AVLog.logKibana(r4, r2, r1, r0)     // Catch: java.lang.Exception -> L40
            goto L4f
        L40:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.av.cod1.AACHWAudioEncoder"
            java.lang.String r0 = "parseRealAACProfile"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L4f:
            if (r6 != 0) goto L5a
            r1 = 20
            int r0 = r7.mProfile
            r7.nativeEncodeWarning(r1, r0, r5)
            r7.mProfile = r5
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.codec.AACHWAudioEncoder.parseRealAACProfile(java.nio.ByteBuffer):void");
    }

    @Override // com.ss.avframework.engine.AudioEncoder
    public int SetBitrate(int i) {
        if (i >= 0 && this.mBitrateBps != i && this.mCodec != null) {
            boolean zInitEncoderInternal = initEncoderInternal(this.mSampleRateHz, this.mChannelCount, this.mBitWidth, i, this.mProfile);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try setAudioBitrate from ");
            sb.append(this.mBitrateBps);
            sb.append(" to ");
            sb.append(i);
            sb.append("，returns ");
            sb.append(zInitEncoderInternal);
            AVLog.iod("AACHWAudioEncoder", StringBuilderCache.release(sb));
            if (zInitEncoderInternal) {
                this.mBitrateBps = i;
                return 0;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045 A[LOOP:0: B:6:0x0010->B:16:0x0045, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051 A[EDGE_INSN: B:28:0x0051->B:19:0x0051 BREAK  A[LOOP:0: B:6:0x0010->B:16:0x0045], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tryFetchEncodedFrame(boolean r14) throws org.json.JSONException {
        /*
            r13 = this;
            r7 = r13
            android.media.MediaCodec r3 = r7.mCodec
            if (r3 != 0) goto L6
            return
        L6:
            android.media.MediaCodec$BufferInfo r2 = r7.mBufferInfo
            r0 = 0
            int r2 = r3.dequeueOutputBuffer(r2, r0)
            r6 = 0
            r5 = 0
        L10:
            if (r14 == 0) goto L4e
            r3 = 20
            if (r5 >= r3) goto L51
            if (r2 < 0) goto L3d
        L18:
            android.media.MediaCodec r3 = r7.mCodec
            java.nio.ByteBuffer r3 = r3.getOutputBuffer(r2)
            java.nio.ByteBuffer r8 = r3.slice()
            android.media.MediaCodec$BufferInfo r3 = r7.mBufferInfo
            int r3 = r3.flags
            r3 = r3 & 2
            if (r3 == 0) goto L2d
            r7.parseRealAACProfile(r8)
        L2d:
            android.media.MediaCodec$BufferInfo r3 = r7.mBufferInfo
            int r9 = r3.size
            int r10 = r3.flags
            long r11 = r3.presentationTimeUs
            r7.nativeEncoded(r8, r9, r10, r11)
            android.media.MediaCodec r3 = r7.mCodec
            r3.releaseOutputBuffer(r2, r6)
        L3d:
            android.media.MediaCodec$BufferInfo r4 = r7.mBufferInfo
            int r3 = r4.flags
            r3 = r3 & 4
            if (r3 != 0) goto L51
            android.media.MediaCodec r2 = r7.mCodec
            int r2 = r2.dequeueOutputBuffer(r4, r0)
            int r5 = r5 + 1
            goto L10
        L4e:
            if (r2 < 0) goto L53
            goto L18
        L51:
            if (r2 >= 0) goto L74
        L53:
            r0 = -1
            if (r2 == r0) goto L74
            r0 = -2
            if (r2 == r0) goto L74
            r3 = 6
            java.lang.String r4 = com.ss.avframework.codec.AACHWAudioEncoder.TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "dequeueOutputBuffer failed: outputIndex "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6 = 0
            r7 = 57
            r8 = 10000(0x2710, float:1.4013E-41)
            com.ss.avframework.utils.AVLog.logToIODevice2(r3, r4, r5, r6, r7, r8)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.codec.AACHWAudioEncoder.tryFetchEncodedFrame(boolean):void");
    }

    private boolean initEncoderInternal(final int i, final int i2, int i3, final int i4, final int i5) {
        final boolean[] zArr = new boolean[1];
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.codec.AACHWAudioEncoder.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws MediaCodec.CryptoException {
                MediaCodec mediaCodec = AACHWAudioEncoder.this.mCodec;
                if (mediaCodec != null) {
                    mediaCodec.stop();
                    AACHWAudioEncoder.this.mCodec.release();
                    AACHWAudioEncoder.this.mCodec = null;
                }
                if (i5 != 1 && AACHWAudioEncoder.this.mProfile != 3) {
                    String str = AACHWAudioEncoder.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MediaCodec doesn't support profile ");
                    sb.append(AACHWAudioEncoder.this.mProfile);
                    AVLog.ioe(str, StringBuilderCache.release(sb));
                    zArr[0] = false;
                    return;
                }
                try {
                    MediaCodecInfo mediaCodecInfoFindCodecForType = MediaCodecUtils.findCodecForType("audio/mp4a-latm", false);
                    AACHWAudioEncoder.this.mCodec = MediaCodec.createByCodecName(mediaCodecInfoFindCodecForType.getName());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.cod1.AACHWAudioEncoder$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    AACHWAudioEncoder.this.mHardware = false;
                    AVLog.logKibana(6, AACHWAudioEncoder.TAG, "MediaCodec.createByCodecName(audio/mp4a-latm) failed", e);
                    try {
                        AACHWAudioEncoder.this.mCodec = MediaCodec.createByCodecName("OMX.google.aac.encoder");
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.av.cod1.AACHWAudioEncoder$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        String str2 = AACHWAudioEncoder.TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MediaCodec.createEncoderByType(\"OMX.google.aac.encoder\") failed: ");
                        sb2.append(e2);
                        AVLog.ioe(str2, StringBuilderCache.release(sb2));
                        zArr[0] = false;
                        return;
                    }
                }
                try {
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = AACHWAudioEncoder.this.mCodec.getCodecInfo().getCapabilitiesForType("audio/mp4a-latm");
                    int iConvertAacProfile = AACHWAudioEncoder.this.convertAacProfile(i5);
                    MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
                    int length = codecProfileLevelArr.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length) {
                            MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArr[i6];
                            String str3 = AACHWAudioEncoder.TAG;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Find profile = ");
                            sb3.append(codecProfileLevel.profile);
                            AVLog.iod(str3, StringBuilderCache.release(sb3));
                            if (codecProfileLevel.profile == iConvertAacProfile) {
                                break;
                            } else {
                                i6++;
                            }
                        } else {
                            String str4 = AACHWAudioEncoder.TAG;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("AAC Profile ");
                            sb4.append(AACHWAudioEncoder.this.getAacProfileName(i5));
                            sb4.append(" not found. Use default LC profile.");
                            AVLog.ioe(str4, StringBuilderCache.release(sb4));
                            if (i5 != 1) {
                                AACHWAudioEncoder.this.mCodec.release();
                                AACHWAudioEncoder.this.mCodec = null;
                                zArr[0] = false;
                                return;
                            }
                        }
                    }
                    MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i, i2);
                    mediaFormatCreateAudioFormat.setInteger("bitrate", i4);
                    mediaFormatCreateAudioFormat.setInteger("profile", iConvertAacProfile);
                    mediaFormatCreateAudioFormat.setInteger("aac-profile", iConvertAacProfile);
                    if (iConvertAacProfile == 29) {
                        mediaFormatCreateAudioFormat.setInteger("aac-sbr-mode", 2);
                    }
                    mediaFormatCreateAudioFormat.setInteger("max-input-size", ((i * i2) * 2) / 20);
                    AACHWAudioEncoder.this.mCodec.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
                    AACHWAudioEncoder.this.mCodec.start();
                    zArr[0] = true;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.av.cod1.AACHWAudioEncoder$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    String str5 = AACHWAudioEncoder.TAG;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("init AAC Encoder failed. message: ");
                    sb5.append(e3.getMessage());
                    sb5.append(", cause: ");
                    sb5.append(e3.getCause());
                    sb5.append(", stack: ");
                    sb5.append(Log.getStackTraceString(e3));
                    AVLog.logKibana(6, str5, StringBuilderCache.release(sb5), null);
                    zArr[0] = false;
                    AACHWAudioEncoder.this.releaseInternal();
                }
            }
        });
        return zArr[0];
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:?, code lost:
    
        return -104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
    
        if (r16.mEncodeRunnable != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        r16.mEncodeRunnable = new com.ss.avframework.codec.AACHWAudioEncoder.AnonymousClass2(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        r1 = r16.mHandler;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        if (r1 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009b, code lost:
    
        if (r1.post(r16.mEncodeRunnable) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009d, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009f, code lost:
    
        return -104;
     */
    @Override // com.ss.avframework.engine.AudioEncoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int Encode(java.nio.ByteBuffer r17, int r18, int r19, int r20, long r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.codec.AACHWAudioEncoder.Encode(java.nio.ByteBuffer, int, int, int, long):int");
    }
}
