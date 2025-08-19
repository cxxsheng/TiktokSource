package com.ss.android.ttve.mediacodec;

import O.O;
import X.C1765120vvP;
import X.C1783900wPh;
import X.C1783910wPi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes30.dex */
public class TEAudioHwEncoder {
    public static long INPUT_DEQUEUE_TIMEOUT_US = 10000;
    public static int TRY_AGAIN_LATER_COUNT_LIMIT = 5;
    public MediaCodec audioEncoder;
    public String curMimeType;
    public volatile boolean encoderStarted;
    public volatile long inputCountDequeued;
    public volatile boolean inputEof;
    public MediaFormat inputFormat;
    public byte[] outputAsc;
    public volatile long outputCountDequeued;
    public volatile boolean outputEof;
    public MediaFormat outputFormat;
    public int curSampleRate = -1;
    public int curChannelCount = -1;
    public int curCodecInfoAACProfile = -1;
    public int curBitrate = -1;
    public int curSampleNumPerChannel = -1;
    public int recordInputBufferSize = -1;
    public LinkedBlockingQueue<C1783910wPi> remainingPcmQueue = new LinkedBlockingQueue<>();
    public C1783900wPh theOldestAudioData = null;
    public LinkedBlockingQueue<C1783900wPh> audioQueue = new LinkedBlockingQueue<>();
    public MediaCodec.BufferInfo outputBufferInfo = new MediaCodec.BufferInfo();

    private byte[] getOutputAsc() {
        return this.outputAsc;
    }

    private int restartEncoder() {
        releaseEncoder();
        return startEncoder();
    }

    private byte[] getAudioData() {
        C1783900wPh c1783900wPh = this.theOldestAudioData;
        if (c1783900wPh != null) {
            return c1783900wPh.LIZ;
        }
        return null;
    }

    private long getAudioPts() {
        C1783900wPh c1783900wPh = this.theOldestAudioData;
        if (c1783900wPh != null) {
            return c1783900wPh.LIZIZ;
        }
        return -1L;
    }

    private void resetCodecInfo() {
        this.inputCountDequeued = 0L;
        this.outputCountDequeued = 0L;
        this.inputEof = false;
        this.outputEof = false;
        this.remainingPcmQueue.clear();
        this.audioQueue.clear();
    }

    private int closeEncoder() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeEncoder, remainingPcmQueue size: ");
        sb.append(this.remainingPcmQueue.size());
        sb.append(", audioQueue size: ");
        sb.append(this.audioQueue.size());
        sb.append(", inputCountDequeued: ");
        sb.append(this.inputCountDequeued);
        sb.append(", outputCountDequeued: ");
        sb.append(this.outputCountDequeued);
        C1765120vvP.LJI("TEAudioHwEncoder", StringBuilderCache.release(sb));
        releaseEncoder();
        this.curMimeType = null;
        this.curChannelCount = -1;
        this.curSampleRate = -1;
        this.curCodecInfoAACProfile = -1;
        this.curSampleNumPerChannel = -1;
        this.outputAsc = null;
        return 0;
    }

    private void releaseEncoder() {
        if (this.audioEncoder == null) {
            return;
        }
        try {
            try {
                if (this.encoderStarted) {
                    try {
                        this.audioEncoder.stop();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAudioHwEncoder", "releaseEncoder", "java/lang/Exception", ProfileManager.VERSION);
                        C1765120vvP.LIZJ("TEAudioHwEncoder", O.C("MediaCodec stop exception: ", e.getMessage()));
                    }
                    this.encoderStarted = false;
                }
                this.audioEncoder.release();
                this.audioEncoder = null;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ttve.mediacodec.TEAudioHwEncoder", "releaseEncoder", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("TEAudioHwEncoder", O.C("releaseEncoder: ", e2.getMessage()));
            }
        } finally {
            resetCodecInfo();
        }
    }

    private int startEncoder() {
        try {
            MediaCodec mediaCodecSelectMediaCodec = selectMediaCodec();
            this.audioEncoder = mediaCodecSelectMediaCodec;
            if (mediaCodecSelectMediaCodec == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create encoder failure, mime: ");
                sb.append(this.curMimeType);
                C1765120vvP.LIZJ("TEAudioHwEncoder", StringBuilderCache.release(sb));
                return -201;
            }
            mediaCodecSelectMediaCodec.configure(this.inputFormat, (Surface) null, (MediaCrypto) null, 1);
            this.audioEncoder.start();
            this.encoderStarted = true;
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAudioHwEncoder", "startEncoder", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startEncoder: ");
            sb2.append(e.getMessage());
            C1765120vvP.LIZJ("TEAudioHwEncoder", StringBuilderCache.release(sb2));
            return -203;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0066, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.media.MediaCodecInfo getGoogleEncoderCodecInfo() {
        /*
            r10 = this;
            java.lang.String r0 = r10.curMimeType
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r9 = 0
            if (r0 == 0) goto La
            return r9
        La:
            android.media.MediaCodecList r1 = new android.media.MediaCodecList     // Catch: java.lang.Throwable -> Lc7
            r0 = 1
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lc7
            android.media.MediaCodecInfo[] r5 = r1.getCodecInfos()
            int r4 = r5.length
            r3 = 0
        L16:
            if (r3 >= r4) goto Lc6
            r7 = r5[r3]
            boolean r0 = r7.isEncoder()
            if (r0 == 0) goto L66
            java.lang.String r1 = r7.getName()
            java.lang.String r0 = "OMX.google"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L66
            java.lang.String[] r8 = r7.getSupportedTypes()
            if (r8 == 0) goto L66
            int r6 = r8.length
            r2 = 0
        L34:
            if (r2 >= r6) goto L66
            r1 = r8[r2]
            java.lang.String r0 = r10.curMimeType
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto Lc1
            java.lang.String r0 = r10.curMimeType
            android.media.MediaCodecInfo$CodecCapabilities r0 = r7.getCapabilitiesForType(r0)
            android.media.MediaCodecInfo$AudioCapabilities r6 = r0.getAudioCapabilities()
            java.lang.String r2 = "TEAudioHwEncoder"
            if (r6 != 0) goto L69
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r0 = r7.getName()
            r1.append(r0)
            java.lang.String r0 = " null audio capabilities"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            X.C1765120vvP.LIZJ(r2, r0)
        L66:
            int r3 = r3 + 1
            goto L16
        L69:
            int r0 = r10.curSampleRate
            boolean r0 = r6.isSampleRateSupported(r0)
            if (r0 != 0) goto L8f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r0 = r7.getName()
            r1.append(r0)
            java.lang.String r0 = " not support SampleRate: "
            r1.append(r0)
            int r0 = r10.curSampleRate
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            X.C1765120vvP.LIZJ(r2, r0)
            goto L66
        L8f:
            int r1 = r10.curChannelCount
            int r0 = r6.getMaxInputChannelCount()
            if (r1 <= r0) goto Lc5
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r0 = r7.getName()
            r1.append(r0)
            java.lang.String r0 = " not support ChannelCount: "
            r1.append(r0)
            int r0 = r10.curChannelCount
            r1.append(r0)
            java.lang.String r0 = ", max channel count is "
            r1.append(r0)
            int r0 = r6.getMaxInputChannelCount()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            X.C1765120vvP.LIZJ(r2, r0)
            goto L66
        Lc1:
            int r2 = r2 + 1
            goto L34
        Lc5:
            return r7
        Lc6:
            return r9
        Lc7:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.ttve.mediacodec.TEAudioHwEncoder"
            java.lang.String r0 = "getGoogleEncoderCodecInfo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEAudioHwEncoder.getGoogleEncoderCodecInfo():android.media.MediaCodecInfo");
    }

    private MediaCodec selectMediaCodec() throws IOException {
        MediaCodec mediaCodecCreateByCodecName;
        MediaCodec mediaCodecCreateEncoderByType = null;
        if (TextUtils.isEmpty(this.curMimeType)) {
            return null;
        }
        MediaCodecInfo googleEncoderCodecInfo = getGoogleEncoderCodecInfo();
        if (googleEncoderCodecInfo != null) {
            try {
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(googleEncoderCodecInfo.getName());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAudioHwEncoder", "selectMediaCodec", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("TEAudioHwEncoder", "createByCodecName error: " + e.getMessage());
            }
        } else {
            mediaCodecCreateByCodecName = null;
        }
        if (mediaCodecCreateByCodecName == null) {
            try {
                mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.curMimeType);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ttve.mediacodec.TEAudioHwEncoder", "selectMediaCodec", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("TEAudioHwEncoder", "createEncoderByType error: " + e2.getMessage());
            }
        } else {
            mediaCodecCreateEncoderByType = mediaCodecCreateByCodecName;
        }
        if (mediaCodecCreateEncoderByType != null) {
            C1765120vvP.LJI("TEAudioHwEncoder", "selectMediaCodec, encoder name: " + mediaCodecCreateEncoderByType.getName());
            if (this.inputFormat != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = mediaCodecCreateEncoderByType.getCodecInfo().getCapabilitiesForType(this.curMimeType).profileLevels;
                boolean z = false;
                if (codecProfileLevelArr != null) {
                    int length = codecProfileLevelArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if (codecProfileLevelArr[i].profile == this.curCodecInfoAACProfile) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
                if (z) {
                    this.inputFormat.setInteger("aac-profile", this.curCodecInfoAACProfile);
                    C1765120vvP.LJI("TEAudioHwEncoder", "final profile: " + this.curCodecInfoAACProfile);
                }
            }
        }
        return mediaCodecCreateEncoderByType;
    }

    private ByteBuffer geOutputBufferByIndex(int i) {
        return this.audioEncoder.getOutputBuffer(i);
    }

    private ByteBuffer getInputBufferByIndex(int i) {
        return this.audioEncoder.getInputBuffer(i);
    }

    private void addAudioData(byte[] bArr) {
        C1783900wPh c1783900wPh = new C1783900wPh();
        c1783900wPh.LIZ = bArr;
        c1783900wPh.LIZIZ = this.outputBufferInfo.presentationTimeUs;
        this.audioQueue.add(c1783900wPh);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0179, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int drainOutputBuffer(boolean r11) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEAudioHwEncoder.drainOutputBuffer(boolean):int");
    }

    private void addPcmData(byte[] bArr, long j) {
        C1783910wPi c1783910wPi = new C1783910wPi();
        c1783910wPi.LIZ = bArr;
        c1783910wPi.LIZIZ = j;
        this.remainingPcmQueue.add(c1783910wPi);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
    
        r17.audioEncoder.queueInputBuffer(r11, r12 ? 1 : 0, r12 ? 1 : 0, r6.LIZIZ, 4);
        r17.inputEof = true;
        r2 = com.bytedance.memoryx.StringBuilderCache.get();
        r2.append("input buffer eof, remainingPcmQueue size: ");
        r2.append(r17.remainingPcmQueue.size());
        X.C1765120vvP.LJI("TEAudioHwEncoder", com.bytedance.memoryx.StringBuilderCache.release(r2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int encodeFrame(byte[] r18, long r19) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEAudioHwEncoder.encodeFrame(byte[], long):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int initEncoder(java.lang.String r18, int r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEAudioHwEncoder.initEncoder(java.lang.String, int, int, int, int, int):int");
    }
}
