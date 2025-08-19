package com.tt.miniapp.audio.codec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.media.entity.AudioRecorderConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.AudioUtils;
import com.tt.miniapp.audio.RecordError;
import com.tt.miniapp.audio.RecordErrorType;
import com.tt.miniapp.audio.RecordState;
import com.tt.miniapp.audio.base.AudioData;
import com.tt.miniapp.audio.base.AudioDataContainer;
import com.tt.miniapp.audio.base.IEncoder;
import com.tt.miniapp.audio.base.IEncoderListener;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AACEncoder implements IEncoder {
    public final String TAG;
    public final AudioRecorderConfig config;
    public final AudioDataContainer dataContainer;
    public MediaCodec.BufferInfo encodeBufferInfo;
    public ByteBuffer[] encodeInputBuffers;
    public ByteBuffer[] encodeOutputBuffers;
    public volatile boolean isPaused;
    public final IEncoderListener listener;
    public final int mBufferLength;
    public int mCurPosition;
    public final byte[] mFrameBuffer;
    public MediaCodec mediaEncode;
    public RandomAccessFile outPutFile;
    public long recordSize;
    public volatile RecordState state;
    public final String targetPath;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecordState.values().length];
            try {
                iArr[RecordState.STOP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.AACEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[RecordState.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.au.cod1.AACEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[RecordState.START.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.au.cod1.AACEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[RecordState.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.au.cod1.AACEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final AudioRecorderConfig getConfig() {
        return this.config;
    }

    @Override // com.tt.miniapp.audio.base.IEncoder
    public void pause() {
        if (this.state != RecordState.START) {
            IEncoderListener iEncoderListener = this.listener;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't pause when state is ");
            sb.append(this.state.name());
            iEncoderListener.onFail(new RecordError(-1, StringBuilderCache.release(sb), RecordErrorType.LOG));
            return;
        }
        this.isPaused = true;
        this.state = RecordState.PAUSE;
    }

    @Override // com.tt.miniapp.audio.base.IEncoder
    public void stop() throws InterruptedException, IOException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        onCompleted();
                    }
                } else {
                    this.state = RecordState.STOP;
                    this.dataContainer.setEndData();
                }
            } else {
                onCompleted();
            }
        } else {
            BdpLogger.i(this.TAG, "stoped");
        }
        this.state = RecordState.IDLE;
    }

    private final void onCompleted() throws IOException {
        long jCalculatePCMDuration = AudioUtils.calculatePCMDuration(this.recordSize, this.config.getSampleRate(), this.config.getNumberOfChannels(), 16);
        File file = new File(this.targetPath);
        if (!file.exists()) {
            onFail(new RecordError(-1, "file not exist", RecordErrorType.THROWOUT));
            return;
        }
        this.listener.onSuccess(this.targetPath, file.length(), jCalculatePCMDuration);
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" fileSize:");
        sb.append(file.length());
        sb.append(" byte, duration:");
        sb.append(jCalculatePCMDuration);
        sb.append(" ms, ");
        sb.append(this.targetPath);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        release();
    }

    @Override // com.tt.miniapp.audio.base.IEncoder
    public void release() throws IOException {
        try {
            this.isPaused = false;
            this.recordSize = 0L;
            this.mCurPosition = 0;
            this.state = RecordState.IDLE;
            MediaCodec mediaCodec = this.mediaEncode;
            if (mediaCodec != null) {
                mediaCodec.stop();
            }
            MediaCodec mediaCodec2 = this.mediaEncode;
            if (mediaCodec2 != null) {
                mediaCodec2.release();
            }
            this.encodeBufferInfo = null;
            this.encodeInputBuffers = null;
            this.encodeOutputBuffers = null;
            this.mediaEncode = null;
            RandomAccessFile randomAccessFile = this.outPutFile;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.outPutFile = null;
            Arrays.fill(this.mFrameBuffer, (byte) 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.aa", "rel", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.i(this.TAG, e);
        }
    }

    @Override // com.tt.miniapp.audio.base.IEncoder
    public void resume() {
        if (this.state != RecordState.PAUSE) {
            IEncoderListener iEncoderListener = this.listener;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't resume when state is ");
            sb.append(this.state.name());
            iEncoderListener.onFail(new RecordError(-1, StringBuilderCache.release(sb), RecordErrorType.LOG));
            return;
        }
        this.isPaused = false;
        this.state = RecordState.START;
        BdpTask.TaskType taskType = BdpTask.TaskType.IO;
        BdpPool.execute(taskType, new Runnable() { // from class: com.tt.miniapp.audio.codec.AACEncoder.resume.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws MediaCodec.CryptoException {
                AACEncoder.this.dequeueData();
            }
        });
        BdpPool.execute(taskType, new Runnable() { // from class: com.tt.miniapp.audio.codec.AACEncoder.resume.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException, IOException {
                AACEncoder.this.drainData();
            }
        });
    }

    private final void initAACMediaCoder() throws IOException {
        try {
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", this.config.getSampleRate(), this.config.getNumberOfChannels());
            Intrinsics.checkNotNullExpressionValue(mediaFormatCreateAudioFormat, "createAudioFormat(\n     …els.toInt()\n            )");
            mediaFormatCreateAudioFormat.setInteger("bitrate", this.config.getEncodeBitRate());
            mediaFormatCreateAudioFormat.setInteger("bitrate-mode", 2);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", 10240);
            mediaFormatCreateAudioFormat.setInteger("channel-count", this.config.getNumberOfChannels());
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("audio/mp4a-latm");
            this.mediaEncode = mediaCodecCreateEncoderByType;
            if (mediaCodecCreateEncoderByType != null) {
                mediaCodecCreateEncoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.aa", "inaacmedcod5", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e);
        }
        MediaCodec mediaCodec = this.mediaEncode;
        if (mediaCodec == null) {
            BdpLogger.e(this.TAG, "create mediaEncode failed");
            return;
        }
        Intrinsics.checkNotNull(mediaCodec);
        mediaCodec.start();
        MediaCodec mediaCodec2 = this.mediaEncode;
        Intrinsics.checkNotNull(mediaCodec2);
        this.encodeInputBuffers = mediaCodec2.getInputBuffers();
        MediaCodec mediaCodec3 = this.mediaEncode;
        Intrinsics.checkNotNull(mediaCodec3);
        this.encodeOutputBuffers = mediaCodec3.getOutputBuffers();
        this.encodeBufferInfo = new MediaCodec.BufferInfo();
    }

    public final void dequeueData() throws MediaCodec.CryptoException {
        int i;
        while (!this.isPaused) {
            AudioData audioData = this.dataContainer.getAudioData();
            MediaCodec mediaCodec = this.mediaEncode;
            if (mediaCodec != null && this.encodeBufferInfo != null && this.encodeInputBuffers != null && this.encodeOutputBuffers != null) {
                if (audioData != null) {
                    try {
                        Intrinsics.checkNotNull(mediaCodec);
                        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(-1L);
                        if (iDequeueInputBuffer > -1) {
                            ByteBuffer[] byteBufferArr = this.encodeInputBuffers;
                            Intrinsics.checkNotNull(byteBufferArr);
                            ByteBuffer byteBuffer = byteBufferArr[iDequeueInputBuffer];
                            byteBuffer.clear();
                            byteBuffer.put(audioData.getBuffer());
                            byteBuffer.limit(audioData.getReadSize());
                            MediaCodec mediaCodec2 = this.mediaEncode;
                            Intrinsics.checkNotNull(mediaCodec2);
                            int readSize = audioData.getReadSize();
                            if (audioData.isEnd()) {
                                i = 4;
                            } else {
                                i = 0;
                            }
                            mediaCodec2.queueInputBuffer(iDequeueInputBuffer, 0, readSize, 0L, i);
                            this.recordSize += audioData.getReadSize();
                        }
                        if (audioData.isEnd()) {
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.aa", "deqd", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e(this.TAG, e);
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void drainData() throws InterruptedException, IOException {
        MediaCodec mediaCodec;
        boolean z = false;
        while (!z) {
            try {
                if (!this.isPaused && (mediaCodec = this.mediaEncode) != null && this.encodeBufferInfo != null && this.encodeInputBuffers != null && this.encodeOutputBuffers != null) {
                    Intrinsics.checkNotNull(mediaCodec);
                    MediaCodec.BufferInfo bufferInfo = this.encodeBufferInfo;
                    Intrinsics.checkNotNull(bufferInfo);
                    int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                    if (iDequeueOutputBuffer == -1) {
                        Thread.sleep(10L);
                    } else if (iDequeueOutputBuffer > -1) {
                        MediaCodec.BufferInfo bufferInfo2 = this.encodeBufferInfo;
                        Intrinsics.checkNotNull(bufferInfo2);
                        if (bufferInfo2.flags == 4) {
                            BdpLogger.i(this.TAG, "BUFFER_FLAG_END_OF_STREAM");
                            z = true;
                        }
                        MediaCodec.BufferInfo bufferInfo3 = this.encodeBufferInfo;
                        Intrinsics.checkNotNull(bufferInfo3);
                        int i = bufferInfo3.size;
                        int i2 = i + 7;
                        MediaCodec mediaCodec2 = this.mediaEncode;
                        Intrinsics.checkNotNull(mediaCodec2);
                        ByteBuffer outputBuffer = mediaCodec2.getOutputBuffer(iDequeueOutputBuffer);
                        if (outputBuffer != null) {
                            MediaCodec.BufferInfo bufferInfo4 = this.encodeBufferInfo;
                            Intrinsics.checkNotNull(bufferInfo4);
                            outputBuffer.position(bufferInfo4.offset);
                            MediaCodec.BufferInfo bufferInfo5 = this.encodeBufferInfo;
                            Intrinsics.checkNotNull(bufferInfo5);
                            int i3 = bufferInfo5.offset;
                            MediaCodec.BufferInfo bufferInfo6 = this.encodeBufferInfo;
                            Intrinsics.checkNotNull(bufferInfo6);
                            outputBuffer.limit(i3 + bufferInfo6.size);
                        }
                        byte[] bArr = new byte[i2];
                        addADTStoPacket(bArr, i2);
                        if (outputBuffer != null) {
                            outputBuffer.get(bArr, 7, i);
                            MediaCodec.BufferInfo bufferInfo7 = this.encodeBufferInfo;
                            Intrinsics.checkNotNull(bufferInfo7);
                            outputBuffer.position(bufferInfo7.offset);
                        }
                        try {
                            RandomAccessFile randomAccessFile = this.outPutFile;
                            if (randomAccessFile != null) {
                                randomAccessFile.seek(randomAccessFile.length());
                                randomAccessFile.write(bArr, 0, i2);
                            }
                            processFrameCallback(z, bArr);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.aa", "dra4d", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e(this.TAG, e);
                        }
                        MediaCodec mediaCodec3 = this.mediaEncode;
                        Intrinsics.checkNotNull(mediaCodec3);
                        mediaCodec3.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    }
                } else {
                    return;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.au.cod1.aa", "dra4d", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.TAG, e2);
                String message = e2.getMessage();
                if (message == null) {
                    message = "";
                }
                onFail(new RecordError(-1, message, RecordErrorType.LOG));
                return;
            }
        }
        onCompleted();
    }

    @Override // com.tt.miniapp.audio.base.IEncoder
    public void start() throws IOException {
        RecordState recordState = this.state;
        RecordState recordState2 = RecordState.START;
        if (recordState == recordState2) {
            this.listener.onFail(new RecordError(-1, "already start", RecordErrorType.LOG));
            return;
        }
        if (AudioUtils.getSampleRateType(this.config.getSampleRate()) == -1) {
            BdpLogger.i(this.TAG, "sampleRate not match rule");
            this.listener.onFail(new RecordError(-1, "sampleRate not match rule", RecordErrorType.THROWOUT));
            return;
        }
        try {
            File file = new File(this.targetPath);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            file.createNewFile();
            this.outPutFile = new RandomAccessFile(file, "rw");
            initAACMediaCoder();
            if (this.mediaEncode != null && this.encodeBufferInfo != null && this.encodeInputBuffers != null && this.encodeOutputBuffers != null) {
                this.state = recordState2;
                BdpTask.TaskType taskType = BdpTask.TaskType.IO;
                BdpPool.execute(taskType, new Runnable() { // from class: com.tt.miniapp.audio.codec.AACEncoder.start.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws MediaCodec.CryptoException {
                        AACEncoder.this.dequeueData();
                    }
                });
                BdpPool.execute(taskType, new Runnable() { // from class: com.tt.miniapp.audio.codec.AACEncoder.start.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws InterruptedException, IOException {
                        AACEncoder.this.drainData();
                    }
                });
                return;
            }
            onFail(new RecordError(-1, "init fail", RecordErrorType.THROWOUT));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.aa", "st", "java/lang/Exception", ProfileManager.VERSION);
            onFail(new RecordError(-1, "src file not exist", RecordErrorType.LOG));
        }
    }

    private final void onFail(RecordError recordError) throws IOException {
        this.listener.onFail(recordError);
        release();
    }

    private final void addADTStoPacket(byte[] bArr, int i) {
        int sampleRateType = AudioUtils.getSampleRateType(this.config.getSampleRate());
        short numberOfChannels = this.config.getNumberOfChannels();
        bArr[0] = -1;
        bArr[1] = -7;
        bArr[2] = (byte) (64 + (sampleRateType << 2) + (numberOfChannels >> 2));
        bArr[3] = (byte) (((numberOfChannels & 3) << 6) + (i >> 11));
        bArr[4] = (byte) ((i & 2047) >> 3);
        bArr[5] = (byte) (((i & 7) << 5) + 31);
        bArr[6] = -4;
    }

    private final void processFrameCallback(boolean z, byte[] bArr) {
        int length = bArr.length;
        while (length > 0) {
            int i = this.mCurPosition;
            int i2 = i + length;
            int i3 = this.mBufferLength;
            if (i2 <= i3) {
                System.arraycopy(bArr, bArr.length - length, this.mFrameBuffer, i, length);
                int i4 = this.mCurPosition + length;
                this.mCurPosition = i4;
                if (i4 == this.mBufferLength) {
                    this.mCurPosition = 0;
                    this.listener.onFrameRecorded(this.mFrameBuffer, false);
                    Arrays.fill(this.mFrameBuffer, (byte) 0);
                }
                length = 0;
            } else {
                System.arraycopy(bArr, bArr.length - length, this.mFrameBuffer, i, i3 - i);
                this.listener.onFrameRecorded(this.mFrameBuffer, false);
                Arrays.fill(this.mFrameBuffer, (byte) 0);
                length -= this.mBufferLength - this.mCurPosition;
                this.mCurPosition = 0;
            }
        }
        if (z) {
            this.listener.onFrameRecorded(ArraysKt___ArraysJvmKt.copyOfRange(this.mFrameBuffer, 0, this.mCurPosition), true);
        }
    }

    public AACEncoder(AudioRecorderConfig config, AudioDataContainer dataContainer, String targetPath, IEncoderListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dataContainer, "dataContainer");
        Intrinsics.checkNotNullParameter(targetPath, "targetPath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.config = config;
        this.dataContainer = dataContainer;
        this.targetPath = targetPath;
        this.listener = listener;
        this.TAG = "Recorder_AACEncoder";
        this.state = RecordState.IDLE;
        int frameSize = config.getFrameSize() * 1024;
        this.mBufferLength = frameSize;
        this.mFrameBuffer = new byte[frameSize];
    }
}
