package com.ss.android.ttve.mediacodec;

import O.O;
import X.C1765120vvP;
import X.C1783890wPg;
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
public class TEAudioHwDecoder {
    public static long INPUT_DEQUEUE_TIMEOUT_US = 10000;
    public MediaCodec audioDecoder;
    public byte[] curAsc;
    public String curMimeType;
    public volatile boolean decoderStarted;
    public volatile long inputCountQueued;
    public volatile boolean inputEof;
    public MediaFormat inputFormat;
    public volatile long outputCountDequeued;
    public volatile boolean outputEof;
    public MediaFormat outputFormat;
    public C1783890wPg theOldestPcmData;
    public int curSampleRate = -1;
    public int curChannelCount = -1;
    public LinkedBlockingQueue<C1783890wPg> pcmQueue = new LinkedBlockingQueue<>();
    public MediaCodec.BufferInfo outputBufferInfo = new MediaCodec.BufferInfo();

    private int restartDecoder() {
        releaseDecoder();
        return startDecoder();
    }

    private byte[] getPcmData() {
        C1783890wPg c1783890wPg = this.theOldestPcmData;
        if (c1783890wPg != null) {
            return c1783890wPg.LIZ;
        }
        return null;
    }

    private long getPcmPts() {
        C1783890wPg c1783890wPg = this.theOldestPcmData;
        if (c1783890wPg != null) {
            return c1783890wPg.LIZIZ;
        }
        return -1L;
    }

    private void resetCodecInfo() {
        this.inputCountQueued = 0L;
        this.outputCountDequeued = 0L;
        this.inputEof = false;
        this.outputEof = false;
    }

    private int closeDecoder() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeDecoder, ");
        sb.append(hashCode());
        C1765120vvP.LJI("TEAudioHwDecoder", StringBuilderCache.release(sb));
        releaseDecoder();
        this.curMimeType = null;
        this.curSampleRate = -1;
        this.curChannelCount = -1;
        this.curAsc = null;
        return 0;
    }

    private void releaseDecoder() {
        if (this.audioDecoder == null) {
            return;
        }
        if (this.decoderStarted) {
            try {
                this.audioDecoder.stop();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAudioHwDecoder", "releaseDecoder", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("TEAudioHwDecoder", O.C("MediaCodec stop exception: ", e.getMessage()));
            }
            this.decoderStarted = false;
        }
        this.audioDecoder.release();
        this.audioDecoder = null;
        resetCodecInfo();
    }

    private MediaCodec selectMediaCodec() throws IOException {
        MediaCodec mediaCodecCreateByCodecName;
        MediaCodec mediaCodecCreateDecoderByType = null;
        if (TextUtils.isEmpty(this.curMimeType)) {
            return null;
        }
        MediaCodecInfo googleMediaCodecInfo = getGoogleMediaCodecInfo();
        if (googleMediaCodecInfo != null) {
            try {
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(googleMediaCodecInfo.getName());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAudioHwDecoder", "selectMediaCodec", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("TEAudioHwDecoder", O.C("createByCodecName error: ", e.getMessage()));
            }
        } else {
            mediaCodecCreateByCodecName = null;
        }
        if (mediaCodecCreateByCodecName == null) {
            try {
                mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(this.curMimeType);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ttve.mediacodec.TEAudioHwDecoder", "selectMediaCodec", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("TEAudioHwDecoder", O.C("createDecoderByType error: ", e2.getMessage()));
            }
        } else {
            mediaCodecCreateDecoderByType = mediaCodecCreateByCodecName;
        }
        if (mediaCodecCreateDecoderByType != null) {
            C1765120vvP.LJI("TEAudioHwDecoder", O.C("selectMediaCodec, decoder name: ", mediaCodecCreateDecoderByType.getName()));
        }
        return mediaCodecCreateDecoderByType;
    }

    private int startDecoder() {
        try {
            MediaCodec mediaCodecSelectMediaCodec = selectMediaCodec();
            this.audioDecoder = mediaCodecSelectMediaCodec;
            if (mediaCodecSelectMediaCodec == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create decoder failure, mime: ");
                sb.append(this.curMimeType);
                C1765120vvP.LIZJ("TEAudioHwDecoder", StringBuilderCache.release(sb));
                return -201;
            }
            mediaCodecSelectMediaCodec.configure(this.inputFormat, (Surface) null, (MediaCrypto) null, 0);
            this.audioDecoder.start();
            this.decoderStarted = true;
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAudioHwDecoder", "startDecoder", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startDecoder: ");
            sb2.append(e.getMessage());
            C1765120vvP.LIZJ("TEAudioHwDecoder", StringBuilderCache.release(sb2));
            return -203;
        }
    }

    private int drainOutputBuffer() {
        while (true) {
            try {
                if (this.outputEof) {
                    break;
                }
                int iDequeueOutputBuffer = this.audioDecoder.dequeueOutputBuffer(this.outputBufferInfo, 0L);
                if (iDequeueOutputBuffer >= 0) {
                    if (this.outputBufferInfo.size > 0) {
                        ByteBuffer byteBufferGeOutputBufferByIndex = geOutputBufferByIndex(iDequeueOutputBuffer);
                        byteBufferGeOutputBufferByIndex.position(this.outputBufferInfo.offset);
                        MediaCodec.BufferInfo bufferInfo = this.outputBufferInfo;
                        byteBufferGeOutputBufferByIndex.limit(bufferInfo.offset + bufferInfo.size);
                        byte[] bArr = new byte[this.outputBufferInfo.size];
                        byteBufferGeOutputBufferByIndex.get(bArr);
                        addPcmData(bArr);
                        this.outputCountDequeued++;
                    }
                    this.audioDecoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    if ((this.outputBufferInfo.flags & 4) != 0) {
                        C1765120vvP.LJI("TEAudioHwDecoder", "output buffer eof");
                        this.outputEof = true;
                        return 0;
                    }
                } else if (iDequeueOutputBuffer == -3) {
                    C1765120vvP.LJI("TEAudioHwDecoder", "output buffer changed, need to getOutputBuffers again");
                } else if (iDequeueOutputBuffer == -2) {
                    this.outputFormat = this.audioDecoder.getOutputFormat();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("output buffer format changed: ");
                    sb.append(this.outputFormat);
                    C1765120vvP.LJI("TEAudioHwDecoder", StringBuilderCache.release(sb));
                    int integer = this.outputFormat.getInteger("sample-rate");
                    int integer2 = this.outputFormat.getInteger("channel-count");
                    if (this.curSampleRate != integer || this.curChannelCount != integer2) {
                        C1765120vvP.LIZJ("TEAudioHwDecoder", "audio meta info changed, error error error !!!");
                    }
                } else if (iDequeueOutputBuffer != -1) {
                    C1765120vvP.LIZ("TEAudioHwDecoder", "not available output buffer");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ttve.mediacodec.TEAudioHwDecoder", "drainOutputBuffer", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("drainOutputBuffer error: ");
                sb2.append(th.getMessage());
                C1765120vvP.LIZJ("TEAudioHwDecoder", StringBuilderCache.release(sb2));
                return -6000;
            }
        }
        return 0;
    }

    private int flushDecoder() {
        C1765120vvP.LJI("TEAudioHwDecoder", "flushDecoder, inputEof: " + this.inputEof + ", outputEof: " + this.outputEof + ", inputCountQueued: " + this.inputCountQueued + ", " + hashCode());
        if (this.audioDecoder == null) {
            return -204;
        }
        try {
            if (!this.inputEof && !this.outputEof) {
                if (this.inputCountQueued > 0) {
                    this.audioDecoder.flush();
                    this.inputCountQueued = 0L;
                    this.outputCountDequeued = 0L;
                }
                this.pcmQueue.clear();
                this.theOldestPcmData = null;
                return 0;
            }
            return restartDecoder();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.ttve.mediacodec.TEAudioHwDecoder", "flushDecoder", "java/lang/Throwable", ProfileManager.VERSION);
                C1765120vvP.LIZJ("TEAudioHwDecoder", "flushDecoder error: " + th.getMessage());
                this.pcmQueue.clear();
                this.theOldestPcmData = null;
                return -211;
            } finally {
                this.pcmQueue.clear();
                this.theOldestPcmData = null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.media.MediaCodecInfo getGoogleMediaCodecInfo() {
        /*
            r10 = this;
            java.lang.String r0 = r10.curMimeType
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r9 = 0
            if (r0 == 0) goto La
            return r9
        La:
            android.media.MediaCodecList r1 = new android.media.MediaCodecList     // Catch: java.lang.Throwable -> La9
            r0 = 1
            r1.<init>(r0)     // Catch: java.lang.Throwable -> La9
            android.media.MediaCodecInfo[] r5 = r1.getCodecInfos()
            int r4 = r5.length
            r3 = 0
        L16:
            if (r3 >= r4) goto La8
            r7 = r5[r3]
            boolean r0 = r7.isEncoder()
            if (r0 != 0) goto L6f
            java.lang.String r1 = r7.getName()
            java.lang.String r0 = "OMX.google"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L6f
            java.lang.String[] r8 = r7.getSupportedTypes()
            int r6 = r8.length
            r2 = 0
        L32:
            if (r2 >= r6) goto L6f
            r1 = r8[r2]
            java.lang.String r0 = r10.curMimeType
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto La4
            java.lang.String r0 = r10.curMimeType
            android.media.MediaCodecInfo$CodecCapabilities r0 = r7.getCapabilitiesForType(r0)
            android.media.MediaCodecInfo$AudioCapabilities r6 = r0.getAudioCapabilities()
            int r0 = r10.curSampleRate
            boolean r0 = r6.isSampleRateSupported(r0)
            java.lang.String r2 = "TEAudioHwDecoder"
            if (r0 != 0) goto L72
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
        L6f:
            int r3 = r3 + 1
            goto L16
        L72:
            int r1 = r10.curChannelCount
            int r0 = r6.getMaxInputChannelCount()
            if (r1 <= r0) goto La7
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
            goto L6f
        La4:
            int r2 = r2 + 1
            goto L32
        La7:
            return r7
        La8:
            return r9
        La9:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.ttve.mediacodec.TEAudioHwDecoder"
            java.lang.String r0 = "getGoogleMediaCodecInfo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEAudioHwDecoder.getGoogleMediaCodecInfo():android.media.MediaCodecInfo");
    }

    private ByteBuffer geOutputBufferByIndex(int i) {
        return this.audioDecoder.getOutputBuffer(i);
    }

    private ByteBuffer getInputBufferByIndex(int i) {
        return this.audioDecoder.getInputBuffer(i);
    }

    private void addPcmData(byte[] bArr) {
        C1783890wPg c1783890wPg = new C1783890wPg();
        c1783890wPg.LIZ = bArr;
        c1783890wPg.LIZIZ = this.outputBufferInfo.presentationTimeUs;
        this.pcmQueue.add(c1783890wPg);
    }

    private boolean sameAsc(byte[] bArr) {
        byte[] bArr2 = this.curAsc;
        if (bArr2 == null && bArr == null) {
            return true;
        }
        if (bArr2 == null || bArr == null || bArr2.length != bArr.length) {
            return false;
        }
        int i = 0;
        while (true) {
            byte[] bArr3 = this.curAsc;
            if (i >= bArr3.length) {
                return true;
            }
            if (bArr3[i] != bArr[i]) {
                return false;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    private int[] decodeFrame(byte[] bArr, long j) {
        boolean z;
        int length;
        int i;
        int i2;
        int length2;
        String strDrainOutputBuffer = "TEAudioHwDecoder";
        if (bArr != null && bArr.length > 0) {
            length = bArr.length;
            i = 0;
            z = false;
        } else {
            z = true;
            length = 0;
            i = 0;
        }
        while (true) {
            try {
                if (this.inputEof || (i >= length && !z)) {
                    break;
                }
                int iDequeueInputBuffer = this.audioDecoder.dequeueInputBuffer(INPUT_DEQUEUE_TIMEOUT_US);
                if (iDequeueInputBuffer >= 0) {
                    if (!z) {
                        ByteBuffer inputBufferByIndex = getInputBufferByIndex(iDequeueInputBuffer);
                        inputBufferByIndex.clear();
                        int iMin = Math.min(length - i, inputBufferByIndex.remaining());
                        inputBufferByIndex.put(bArr, i, iMin);
                        i += iMin;
                        this.audioDecoder.queueInputBuffer(iDequeueInputBuffer, 0, iMin, j, 0);
                        this.inputCountQueued++;
                    } else {
                        this.audioDecoder.queueInputBuffer(iDequeueInputBuffer, 0, 0, j, 4);
                        this.inputEof = true;
                        C1765120vvP.LJI("TEAudioHwDecoder", "input buffer eof");
                        break;
                    }
                } else if (iDequeueInputBuffer != -1) {
                    C1765120vvP.LIZ("TEAudioHwDecoder", "not available input buffer");
                } else {
                    C1765120vvP.LIZ("TEAudioHwDecoder", "dequeue input buffer timeout, try again later");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ttve.mediacodec.TEAudioHwDecoder", "decodeFrame", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("drainOutputBuffer error: ");
                sb.append(th.getMessage());
                C1765120vvP.LIZJ(strDrainOutputBuffer, StringBuilderCache.release(sb));
                i2 = -5000;
            }
        }
        strDrainOutputBuffer = drainOutputBuffer();
        i2 = strDrainOutputBuffer;
        C1783890wPg c1783890wPgPoll = this.pcmQueue.poll();
        this.theOldestPcmData = c1783890wPgPoll;
        if (c1783890wPgPoll != null) {
            length2 = c1783890wPgPoll.LIZ.length;
        } else {
            length2 = 0;
        }
        return new int[]{i2, i, length2};
    }

    private int initDecoder(String str, int i, int i2, byte[] bArr) {
        boolean z;
        int length;
        if (!TextUtils.isEmpty(str) && i > 0 && i2 > 0) {
            if (str.equals(this.curMimeType) && this.curSampleRate == i && this.curChannelCount == i2 && sameAsc(bArr)) {
                z = false;
            } else {
                z = true;
            }
            this.curMimeType = str;
            this.curSampleRate = i;
            this.curChannelCount = i2;
            this.curAsc = bArr;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initDecoder, mimeType: ");
            sb.append(str);
            sb.append(", sampleRate: ");
            sb.append(i);
            sb.append(", channelCount: ");
            sb.append(i2);
            sb.append(", asc size: ");
            if (bArr != null) {
                length = bArr.length;
            } else {
                length = -1;
            }
            sb.append(length);
            sb.append(", this: ");
            sb.append(hashCode());
            C1765120vvP.LJI("TEAudioHwDecoder", StringBuilderCache.release(sb));
            if (!z && this.decoderStarted) {
                return 0;
            }
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, i, i2);
            this.inputFormat = mediaFormatCreateAudioFormat;
            if (bArr != null && bArr.length > 0) {
                mediaFormatCreateAudioFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
            } else {
                mediaFormatCreateAudioFormat.setInteger("is-adts", 1);
            }
            return restartDecoder();
        }
        return -101;
    }
}
