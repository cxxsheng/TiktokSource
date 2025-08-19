package com.tt.miniapp.component.nativeview.camera;

import android.graphics.Rect;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes30.dex */
public class MiniAppMediaEncoder {
    public boolean audioCodecReachEnd;
    public String filePath;
    public volatile boolean isRecording;
    public volatile boolean isStopping;
    public MediaCodec mAudioMediaCodec;
    public MediaFormat mAudioMediaFormat;
    public AudioParameter mAudioParameter;
    public MediaCodec mVideoCodec;
    public MediaFormat mVideoMediaFormat;
    public VideoParameter mVideoParameter;
    public MediaMuxer mediaMuxer;
    public OnStopListener onStopListener;
    public Runnable onStopRunnable;
    public boolean videoCodecReachEnd;
    public volatile int mAudioTrackIndex = -1;
    public volatile int mVideoTrackIndex = -1;
    public final AtomicBoolean isMuxerStarted = new AtomicBoolean(false);
    public ConcurrentLinkedQueue<EncodeData> audioEncodeDataQueue = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<EncodeData> videoEncodeDataQueue = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<EncodeData> encodeDataQueue = new ConcurrentLinkedQueue<>();
    public final Runnable encodeVideoRunnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.MiniAppMediaEncoder.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            while (MiniAppMediaEncoder.this.isRecording) {
                MiniAppMediaEncoder miniAppMediaEncoder = MiniAppMediaEncoder.this;
                if (miniAppMediaEncoder.mVideoCodec != null && miniAppMediaEncoder.mediaMuxer != null) {
                    try {
                        miniAppMediaEncoder.queueVideoData(false);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.MiniAppMediaEncoder$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    };
    public final Runnable encodeAudioRunnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.MiniAppMediaEncoder.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            while (MiniAppMediaEncoder.this.isRecording) {
                MiniAppMediaEncoder miniAppMediaEncoder = MiniAppMediaEncoder.this;
                if (miniAppMediaEncoder.mAudioMediaCodec != null && miniAppMediaEncoder.mediaMuxer != null) {
                    try {
                        miniAppMediaEncoder.queueAudioData(false);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.MiniAppMediaEncoder$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    };
    public final Runnable encodeVideoAndAudioRunnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.MiniAppMediaEncoder.3
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            while (MiniAppMediaEncoder.this.isRecording) {
                MiniAppMediaEncoder miniAppMediaEncoder = MiniAppMediaEncoder.this;
                if (miniAppMediaEncoder.mVideoCodec != null && miniAppMediaEncoder.mAudioMediaCodec != null && miniAppMediaEncoder.mediaMuxer != null) {
                    try {
                        miniAppMediaEncoder.queueData();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.MiniAppMediaEncoder$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    };

    public interface OnStopListener {
        void onStop();
    }

    private void init() throws IOException {
        initAudioCodec(this.mAudioParameter);
        initVideoCodec(this.mVideoParameter);
        initMediaEncoder(this.filePath);
    }

    public static class AudioParameter {
        public int bitrate;
        public int channel;
        public int profile;
        public int sampleRate;

        public static class Builder {
            public int bitrate;
            public int channel;
            public int profile = -1;
            public int sampleRate;

            public AudioParameter build() {
                int i = this.profile;
                if (i == -1) {
                    return new AudioParameter(this.channel, this.sampleRate, this.bitrate);
                }
                return new AudioParameter(this.channel, this.sampleRate, this.bitrate, i);
            }

            public Builder setBitrate(int i) {
                this.bitrate = i;
                return this;
            }

            public Builder setChannel(int i) {
                this.channel = i;
                return this;
            }

            public Builder setProfile(int i) {
                this.profile = i;
                return this;
            }

            public Builder setSampleRate(int i) {
                this.sampleRate = i;
                return this;
            }
        }

        public AudioParameter(int i, int i2, int i3) {
            this.profile = 2;
            this.channel = i;
            this.sampleRate = i2;
            this.bitrate = i3;
        }

        public AudioParameter(int i, int i2, int i3, int i4) {
            this.channel = i;
            this.sampleRate = i2;
            this.bitrate = i3;
            this.profile = i4;
        }
    }

    private void stopNormally() {
        Runnable runnable = this.onStopRunnable;
        if (runnable != null) {
            BdpPool.cancelRunnable(runnable);
            this.onStopRunnable = null;
        }
        OnStopListener onStopListener = this.onStopListener;
        if (onStopListener != null) {
            onStopListener.onStop();
            this.onStopListener = null;
        }
    }

    private void appendEnd() throws MediaCodec.CryptoException {
        this.mVideoCodec.queueInputBuffer(this.mVideoCodec.dequeueInputBuffer(0L), 0, 0, 0L, 4);
        encodeVideoH264();
        this.mAudioMediaCodec.queueInputBuffer(this.mAudioMediaCodec.dequeueInputBuffer(0L), 0, 0, 0L, 4);
        encodeAudioAAC();
    }

    public void forceStop() {
        BdpPool.cancelRunnable(this.encodeVideoAndAudioRunnable);
        this.encodeDataQueue.clear();
        this.isRecording = false;
        this.mVideoCodec.stop();
        this.mVideoCodec.release();
        this.mAudioMediaCodec.stop();
        this.mAudioMediaCodec.release();
        this.mediaMuxer.stop();
        this.mediaMuxer.release();
        this.isMuxerStarted.set(false);
        this.videoCodecReachEnd = false;
        this.audioCodecReachEnd = false;
        this.isStopping = false;
    }

    public void start() throws IOException {
        this.encodeDataQueue.clear();
        init();
        this.mAudioTrackIndex = -1;
        this.mVideoTrackIndex = -1;
        this.mVideoCodec.start();
        this.mAudioMediaCodec.start();
        this.isRecording = true;
        BdpPool.execute(BdpTask.TaskType.IO, this.encodeVideoAndAudioRunnable);
    }

    private void encodeAudioAAC() {
        if (this.mAudioTrackIndex != -1 && !this.isMuxerStarted.get()) {
            return;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueOutputBuffer = this.mAudioMediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
        if (iDequeueOutputBuffer == -2) {
            this.mAudioTrackIndex = this.mediaMuxer.addTrack(this.mAudioMediaCodec.getOutputFormat());
            if (!this.isMuxerStarted.getAndSet(true)) {
                this.mediaMuxer.start();
                return;
            }
            return;
        }
        while (iDequeueOutputBuffer >= 0) {
            ByteBuffer outputBuffer = this.mAudioMediaCodec.getOutputBuffer(iDequeueOutputBuffer);
            if (outputBuffer != null && this.mAudioTrackIndex != -1 && this.isMuxerStarted.get()) {
                this.mediaMuxer.writeSampleData(this.mAudioTrackIndex, outputBuffer, bufferInfo);
            } else if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MiniAppMediaRecorder", "abandonAudio");
            }
            this.mAudioMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
            iDequeueOutputBuffer = this.mAudioMediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if ((bufferInfo.flags & 4) != 0) {
                this.audioCodecReachEnd = true;
                if (!this.isStopping || !this.videoCodecReachEnd) {
                    return;
                }
                stopNormally();
                return;
            }
        }
    }

    private void encodeVideoH264() {
        if (this.mVideoTrackIndex != -1 && !this.isMuxerStarted.get()) {
            return;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueOutputBuffer = this.mVideoCodec.dequeueOutputBuffer(bufferInfo, 0L);
        if (iDequeueOutputBuffer == -2) {
            this.mVideoTrackIndex = this.mediaMuxer.addTrack(this.mVideoCodec.getOutputFormat());
            if (this.mAudioTrackIndex != -1 && !this.isMuxerStarted.getAndSet(true)) {
                this.mediaMuxer.start();
                return;
            }
            return;
        }
        while (iDequeueOutputBuffer >= 0) {
            ByteBuffer outputBuffer = this.mVideoCodec.getOutputBuffer(iDequeueOutputBuffer);
            if (outputBuffer != null && this.mVideoTrackIndex != -1 && this.isMuxerStarted.get()) {
                this.mediaMuxer.writeSampleData(this.mVideoTrackIndex, outputBuffer, bufferInfo);
            } else if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MiniAppMediaRecorder", "abandonVideo");
            }
            this.mVideoCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
            iDequeueOutputBuffer = this.mVideoCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if ((bufferInfo.flags & 4) != 0) {
                this.videoCodecReachEnd = true;
                if (!this.isStopping || !this.audioCodecReachEnd) {
                    return;
                }
                stopNormally();
                return;
            }
        }
    }

    public void queueData() throws MediaCodec.CryptoException {
        if (this.mAudioMediaCodec != null && this.mVideoCodec != null && this.isRecording && !this.encodeDataQueue.isEmpty()) {
            EncodeData encodeDataPoll = this.encodeDataQueue.poll();
            try {
                int i = encodeDataPoll.type;
                if (i == 0) {
                    int iDequeueInputBuffer = this.mVideoCodec.dequeueInputBuffer(0L);
                    if (iDequeueInputBuffer >= 0) {
                        Image inputImage = this.mVideoCodec.getInputImage(iDequeueInputBuffer);
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(encodeDataPoll.data);
                        VideoParameter videoParameter = this.mVideoParameter;
                        CameraUtil.copyOneTileYUV(byteBufferWrap, inputImage, videoParameter.srcWidth, videoParameter.srcHeight, videoParameter.srcRect, new Rect(0, 0, inputImage.getWidth(), inputImage.getHeight()));
                        MediaCodec mediaCodec = this.mVideoCodec;
                        mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, mediaCodec.getInputBuffer(iDequeueInputBuffer).capacity(), encodeDataPoll.presentationTime / 1000, 0);
                    }
                    encodeVideoH264();
                    return;
                }
                if (i == 1) {
                    int iDequeueInputBuffer2 = this.mAudioMediaCodec.dequeueInputBuffer(0L);
                    if (iDequeueInputBuffer2 >= 0) {
                        ByteBuffer inputBuffer = this.mAudioMediaCodec.getInputBuffer(iDequeueInputBuffer2);
                        inputBuffer.clear();
                        inputBuffer.put(encodeDataPoll.data);
                        this.mAudioMediaCodec.queueInputBuffer(iDequeueInputBuffer2, 0, encodeDataPoll.data.length, encodeDataPoll.presentationTime / 1000, 0);
                    }
                    encodeAudioAAC();
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.min21", "qud", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (this.isStopping && this.encodeDataQueue.isEmpty()) {
            appendEnd();
        }
    }

    public void stop(final OnStopListener onStopListener) {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.MiniAppMediaEncoder.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                onStopListener.onStop();
            }
        };
        this.onStopRunnable = runnable;
        BdpPool.postLogic(4000L, runnable);
        this.onStopListener = onStopListener;
        this.isStopping = true;
    }

    private void initMediaEncoder(String str) {
        this.filePath = str;
        try {
            MediaMuxer mediaMuxer = new MediaMuxer(str, 0);
            this.mediaMuxer = mediaMuxer;
            mediaMuxer.setOrientationHint(this.mVideoParameter.degree);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.min21", "inmedenc2", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void initAudioCodec(AudioParameter audioParameter) throws IOException {
        this.mAudioParameter = audioParameter;
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", audioParameter.sampleRate, audioParameter.channel);
        this.mAudioMediaFormat = mediaFormatCreateAudioFormat;
        mediaFormatCreateAudioFormat.setInteger("bitrate", this.mAudioParameter.bitrate);
        this.mAudioMediaFormat.setInteger("bitrate-mode", 2);
        this.mAudioMediaFormat.setInteger("aac-profile", this.mAudioParameter.profile);
        this.mAudioMediaFormat.setInteger("max-input-size", UserPublishActiveness.INVALID_VALUE);
        this.mAudioMediaFormat.setInteger("max-input-size", 10240);
        this.mAudioMediaFormat.setInteger("channel-count", this.mAudioParameter.channel);
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("audio/mp4a-latm");
            this.mAudioMediaCodec = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(this.mAudioMediaFormat, (Surface) null, (MediaCrypto) null, 1);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.min21", "inaucod1", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void initVideoCodec(VideoParameter videoParameter) throws IOException {
        this.mVideoParameter = videoParameter;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", videoParameter.videoWidth, videoParameter.videoHeight);
        this.mVideoMediaFormat = mediaFormatCreateVideoFormat;
        mediaFormatCreateVideoFormat.setInteger("color-format", 2135033992);
        this.mVideoMediaFormat.setInteger("frame-rate", 30);
        MediaFormat mediaFormat = this.mVideoMediaFormat;
        VideoParameter videoParameter2 = this.mVideoParameter;
        mediaFormat.setInteger("bitrate", videoParameter2.videoWidth * videoParameter2.videoHeight * 4);
        this.mVideoMediaFormat.setInteger("i-frame-interval", 1);
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.mVideoMediaFormat.getString("mime"));
            this.mVideoCodec = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(this.mVideoMediaFormat, (Surface) null, (MediaCrypto) null, 1);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.min21", "invicod1", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void queueAudioData(boolean z) throws MediaCodec.CryptoException {
        if (this.mAudioMediaCodec != null && this.isRecording) {
            if (this.audioEncodeDataQueue.isEmpty() && !z) {
                return;
            }
            EncodeData encodeDataPoll = this.audioEncodeDataQueue.poll();
            try {
                int iDequeueInputBuffer = this.mAudioMediaCodec.dequeueInputBuffer(0L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer = this.mAudioMediaCodec.getInputBuffer(iDequeueInputBuffer);
                    inputBuffer.clear();
                    if (z) {
                        this.mAudioMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                    } else {
                        inputBuffer.put(encodeDataPoll.data);
                        this.mAudioMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, encodeDataPoll.data.length, encodeDataPoll.presentationTime / 1000, 0);
                    }
                }
                encodeAudioAAC();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.min21", "quaud", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void queueVideoData(boolean z) throws MediaCodec.CryptoException {
        if (this.mVideoCodec != null && this.isRecording) {
            if (this.videoEncodeDataQueue.isEmpty() && !z) {
                return;
            }
            EncodeData encodeDataPoll = this.videoEncodeDataQueue.poll();
            try {
                int iDequeueInputBuffer = this.mVideoCodec.dequeueInputBuffer(0L);
                if (iDequeueInputBuffer >= 0) {
                    Image inputImage = this.mVideoCodec.getInputImage(iDequeueInputBuffer);
                    if (!z) {
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(encodeDataPoll.data);
                        VideoParameter videoParameter = this.mVideoParameter;
                        CameraUtil.copyOneTileYUV(byteBufferWrap, inputImage, videoParameter.srcWidth, videoParameter.srcHeight, videoParameter.srcRect, new Rect(0, 0, inputImage.getWidth(), inputImage.getHeight()));
                        MediaCodec mediaCodec = this.mVideoCodec;
                        mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, mediaCodec.getInputBuffer(iDequeueInputBuffer).capacity(), encodeDataPoll.presentationTime / 1000, 0);
                    } else {
                        this.mVideoCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                    }
                }
                encodeVideoH264();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.min21", "quvid", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static class EncodeData {
        public byte[] data;
        public long presentationTime;
        public int type;

        public EncodeData(byte[] bArr, long j, int i) {
            this.data = bArr;
            this.presentationTime = j;
            this.type = i;
        }
    }

    public static class VideoParameter {
        public int degree;
        public int srcHeight;
        public Rect srcRect;
        public int srcWidth;
        public int videoHeight;
        public int videoWidth;

        public VideoParameter(int i, int i2, int i3) {
            this(i, i2, i3, i, i2, new Rect(0, 0, i, i2));
        }

        public VideoParameter(int i, int i2, int i3, int i4, int i5, Rect rect) {
            this.videoWidth = i;
            this.videoHeight = i2;
            this.degree = i3;
            this.srcWidth = i4;
            this.srcHeight = i5;
            this.srcRect = rect;
            if (rect.width() == i && rect.height() == i2) {
            } else {
                throw new IllegalArgumentException("srcRect size not equal to videoSize");
            }
        }
    }

    public MiniAppMediaEncoder(String str, AudioParameter audioParameter, VideoParameter videoParameter) {
        this.filePath = str;
        this.mAudioParameter = audioParameter;
        this.mVideoParameter = videoParameter;
    }
}
