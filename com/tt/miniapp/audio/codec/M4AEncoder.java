package com.tt.miniapp.audio.codec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class M4AEncoder implements IEncoder {
    public final String TAG;
    public final AudioRecorderConfig config;
    public final AudioDataContainer dataContainer;
    public MediaCodec.BufferInfo encodeBufferInfo;
    public ByteBuffer[] encodeInputBuffers;
    public ByteBuffer[] encodeOutputBuffers;
    public boolean isMuxerStart;
    public volatile boolean isPaused;
    public final IEncoderListener listener;
    public int mAudioTrack;
    public final int mBufferLength;
    public int mCurPosition;
    public final byte[] mFrameBuffer;
    public long mPauseTime;
    public long mPauseTimeStamp;
    public long mStartTimeStamp;
    public MediaCodec mediaEncode;
    public MediaMuxer mediaMuxer;
    public RandomAccessFile outPutFile;
    public long prevPresentationTimes;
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
                CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.M4AEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[RecordState.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.au.cod1.M4AEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[RecordState.START.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.au.cod1.M4AEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[RecordState.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.au.cod1.M4AEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final AudioRecorderConfig getConfig() {
        return this.config;
    }

    private final long getPTSUs() {
        long jNanoTime = System.nanoTime() / 1000;
        long j = this.prevPresentationTimes;
        if (jNanoTime < j) {
            jNanoTime += j - jNanoTime;
        }
        return jNanoTime - this.mPauseTime;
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
            this.isMuxerStart = false;
            this.mPauseTime = 0L;
            this.mStartTimeStamp = 0L;
            this.mPauseTimeStamp = 0L;
            this.prevPresentationTimes = 0L;
            MediaMuxer mediaMuxer = this.mediaMuxer;
            if (mediaMuxer != null) {
                mediaMuxer.release();
            }
            Arrays.fill(this.mFrameBuffer, (byte) 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.m4", "rel", "java/lang/Exception", ProfileManager.VERSION);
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
        BdpPool.execute(taskType, new Runnable() { // from class: com.tt.miniapp.audio.codec.M4AEncoder.resume.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws MediaCodec.CryptoException {
                M4AEncoder.this.dequeueData();
            }
        });
        BdpPool.execute(taskType, new Runnable() { // from class: com.tt.miniapp.audio.codec.M4AEncoder.resume.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException, IOException {
                M4AEncoder.this.drainData();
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
            this.mediaMuxer = new MediaMuxer(this.targetPath, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.m4", "inaacmedcod5", "java/lang/Exception", ProfileManager.VERSION);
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
                            long pTSUs = getPTSUs();
                            if (audioData.isEnd()) {
                                i = 4;
                            } else {
                                i = 0;
                            }
                            mediaCodec2.queueInputBuffer(iDequeueInputBuffer, 0, readSize, pTSUs, i);
                            this.recordSize += audioData.getReadSize();
                        }
                        if (audioData.isEnd()) {
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.m4", "deqd", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e(this.TAG, e);
                    }
                }
            } else {
                return;
            }
        }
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
            if (this.mediaEncode != null && this.encodeBufferInfo != null && this.encodeInputBuffers != null && this.encodeOutputBuffers != null && this.mediaMuxer != null) {
                this.state = recordState2;
                BdpTask.TaskType taskType = BdpTask.TaskType.IO;
                BdpPool.execute(taskType, new Runnable() { // from class: com.tt.miniapp.audio.codec.M4AEncoder.start.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws MediaCodec.CryptoException {
                        M4AEncoder.this.dequeueData();
                    }
                });
                BdpPool.execute(taskType, new Runnable() { // from class: com.tt.miniapp.audio.codec.M4AEncoder.start.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws InterruptedException, IOException {
                        M4AEncoder.this.drainData();
                    }
                });
                return;
            }
            onFail(new RecordError(-1, "init error", RecordErrorType.THROWOUT));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.m4", "st", "java/lang/Exception", ProfileManager.VERSION);
            onFail(new RecordError(-1, "src file not exist", RecordErrorType.LOG));
        }
    }

    public final void drainData() throws InterruptedException, IOException {
        try {
            long j = 1000;
            long jNanoTime = System.nanoTime() / j;
            this.mStartTimeStamp = jNanoTime;
            long j2 = this.mPauseTimeStamp;
            if (j2 > 0) {
                this.mPauseTime += jNanoTime - j2;
            }
            boolean z = false;
            while (!this.isPaused) {
                MediaCodec mediaCodec = this.mediaEncode;
                if (mediaCodec != null && this.encodeBufferInfo != null && this.encodeInputBuffers != null && this.encodeOutputBuffers != null && this.mediaMuxer != null) {
                    Intrinsics.checkNotNull(mediaCodec);
                    MediaCodec.BufferInfo bufferInfo = this.encodeBufferInfo;
                    Intrinsics.checkNotNull(bufferInfo);
                    int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                    if (iDequeueOutputBuffer != -2) {
                        if (iDequeueOutputBuffer != -1) {
                            if (iDequeueOutputBuffer > -1) {
                                MediaCodec.BufferInfo bufferInfo2 = this.encodeBufferInfo;
                                Intrinsics.checkNotNull(bufferInfo2);
                                if (bufferInfo2.flags == 4) {
                                    BdpLogger.i(this.TAG, "BUFFER_FLAG_END_OF_STREAM");
                                    z = true;
                                }
                                MediaCodec mediaCodec2 = this.mediaEncode;
                                Intrinsics.checkNotNull(mediaCodec2);
                                ByteBuffer outputBuffer = mediaCodec2.getOutputBuffer(iDequeueOutputBuffer);
                                if (outputBuffer != null) {
                                    MediaCodec.BufferInfo bufferInfo3 = this.encodeBufferInfo;
                                    Intrinsics.checkNotNull(bufferInfo3);
                                    outputBuffer.position(bufferInfo3.offset);
                                    MediaCodec.BufferInfo bufferInfo4 = this.encodeBufferInfo;
                                    Intrinsics.checkNotNull(bufferInfo4);
                                    int i = bufferInfo4.offset;
                                    MediaCodec.BufferInfo bufferInfo5 = this.encodeBufferInfo;
                                    Intrinsics.checkNotNull(bufferInfo5);
                                    outputBuffer.limit(i + bufferInfo5.size);
                                }
                                try {
                                    MediaCodec.BufferInfo bufferInfo6 = this.encodeBufferInfo;
                                    Intrinsics.checkNotNull(bufferInfo6);
                                    bufferInfo6.presentationTimeUs = getPTSUs();
                                    MediaMuxer mediaMuxer = this.mediaMuxer;
                                    if (mediaMuxer != null) {
                                        int i2 = this.mAudioTrack;
                                        Intrinsics.checkNotNull(outputBuffer);
                                        MediaCodec.BufferInfo bufferInfo7 = this.encodeBufferInfo;
                                        Intrinsics.checkNotNull(bufferInfo7);
                                        mediaMuxer.writeSampleData(i2, outputBuffer, bufferInfo7);
                                    }
                                    MediaCodec.BufferInfo bufferInfo8 = this.encodeBufferInfo;
                                    Intrinsics.checkNotNull(bufferInfo8);
                                    this.prevPresentationTimes = bufferInfo8.presentationTimeUs;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.m4", "dra4d", "java/lang/Exception", ProfileManager.VERSION);
                                    BdpLogger.e(this.TAG, e);
                                }
                                MediaCodec mediaCodec3 = this.mediaEncode;
                                Intrinsics.checkNotNull(mediaCodec3);
                                mediaCodec3.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                if (z) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            Thread.sleep(10L);
                        }
                    } else if (!this.isMuxerStart && this.mediaMuxer != null) {
                        synchronized (this) {
                            this.isMuxerStart = true;
                            MediaMuxer mediaMuxer2 = this.mediaMuxer;
                            Intrinsics.checkNotNull(mediaMuxer2);
                            MediaCodec mediaCodec4 = this.mediaEncode;
                            Intrinsics.checkNotNull(mediaCodec4);
                            this.mAudioTrack = mediaMuxer2.addTrack(mediaCodec4.getOutputFormat());
                            MediaMuxer mediaMuxer3 = this.mediaMuxer;
                            if (mediaMuxer3 != null) {
                                mediaMuxer3.start();
                            }
                        }
                        String str = this.TAG;
                        MediaCodec mediaCodec5 = this.mediaEncode;
                        Intrinsics.checkNotNull(mediaCodec5);
                        BdpLogger.i(str, "INFO_OUTPUT_FORMAT_CHANGED:", mediaCodec5.getOutputFormat());
                    }
                } else {
                    return;
                }
            }
            this.mPauseTimeStamp = System.nanoTime() / j;
            if (z) {
                MediaMuxer mediaMuxer4 = this.mediaMuxer;
                if (mediaMuxer4 != null) {
                    mediaMuxer4.stop();
                }
                onCompleted();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.au.cod1.m4", "dra4d", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e2);
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            onFail(new RecordError(-1, message, RecordErrorType.LOG));
        }
    }

    private final void onFail(RecordError recordError) throws IOException {
        this.listener.onFail(recordError);
        release();
    }

    public M4AEncoder(AudioRecorderConfig config, AudioDataContainer dataContainer, String targetPath, IEncoderListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dataContainer, "dataContainer");
        Intrinsics.checkNotNullParameter(targetPath, "targetPath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.config = config;
        this.dataContainer = dataContainer;
        this.targetPath = targetPath;
        this.listener = listener;
        this.TAG = "Recorder_M4AEncoder";
        this.state = RecordState.IDLE;
        int frameSize = config.getFrameSize() * 1024;
        this.mBufferLength = frameSize;
        this.mFrameBuffer = new byte[frameSize];
        this.mAudioTrack = -1;
    }
}
