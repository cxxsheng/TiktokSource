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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.component.nativeview.camera.CameraToMpeg;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CameraToMpeg {
    public static final Companion Companion = new Companion();
    public MediaCodec.BufferInfo audioBufferInfo;
    public MediaCodec audioEncoder;
    public final AudioParameter audioParameter;
    public boolean audioReady;
    public int audioTrackIndex;
    public volatile boolean enabled;
    public final ConcurrentLinkedQueue<EncodeData> encodeDataQueue;
    public final Runnable encoderRunnable;
    public final String filePath;
    public OnStopListener listener;
    public MediaMuxer muxer;
    public boolean muxerStarted;
    public final Runnable queueRunnable;
    public MediaCodec.BufferInfo videoBufferInfo;
    public MediaCodec videoEncoder;
    public final VideoParameter videoParameter;
    public boolean videoReady;
    public int videoTrackIndex;

    public static final class Companion {
    }

    public enum EncodeDataType {
        VIDEO,
        AUDIO
    }

    public interface OnStopListener {
        void onStop();
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EncodeDataType.values().length];
            try {
                iArr[EncodeDataType.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.CameraToMpeg$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[EncodeDataType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.cam1.CameraToMpeg$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class AudioParameter {
        public final int bitrate;
        public final int channel;
        public final int profile;
        public final int sampleRate;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.channel), Integer.valueOf(this.sampleRate), Integer.valueOf(this.bitrate), Integer.valueOf(this.profile)};
        }

        public final AudioParameter copy(int i, int i2, int i3, int i4) {
            return new AudioParameter(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AudioParameter) {
                return CheckNpe.checkEqual(((AudioParameter) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("CameraToMpeg$AudioParameter:%s,%s,%s,%s", getObjects());
        }

        public final int getBitrate() {
            return this.bitrate;
        }

        public final int getChannel() {
            return this.channel;
        }

        public final int getProfile() {
            return this.profile;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }

        public AudioParameter(int i, int i2, int i3, int i4) {
            this.channel = i;
            this.sampleRate = i2;
            this.bitrate = i3;
            this.profile = i4;
        }
    }

    public static final class EncodeData {
        public final byte[] data;
        public final long presentationTime;
        public final EncodeDataType type;

        public final EncodeData copy(byte[] data, long j, EncodeDataType type) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(type, "type");
            return new EncodeData(data, j, type);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EncodeData(data=");
            sb.append(Arrays.toString(this.data));
            sb.append(", presentationTime=");
            sb.append(this.presentationTime);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final byte[] getData() {
            return this.data;
        }

        public final long getPresentationTime() {
            return this.presentationTime;
        }

        public final EncodeDataType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = Arrays.hashCode(this.data) * 31;
            long j = this.presentationTime;
            return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.type.hashCode();
        }

        public boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(EncodeData.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.tt.miniapp.component.nativeview.camera.CameraToMpeg.EncodeData");
            EncodeData encodeData = (EncodeData) obj;
            if (Arrays.equals(this.data, encodeData.data) && this.presentationTime == encodeData.presentationTime && this.type == encodeData.type) {
                return true;
            }
            return false;
        }

        public EncodeData(byte[] data, long j, EncodeDataType type) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(type, "type");
            this.data = data;
            this.presentationTime = j;
            this.type = type;
        }
    }

    public static final class VideoParameter {
        public final int degree;
        public final int srcHeight;
        public final Rect srcRect;
        public final int srcWidth;
        public final int videoHeight;
        public final int videoWidth;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.videoWidth), Integer.valueOf(this.videoHeight), Integer.valueOf(this.degree), Integer.valueOf(this.srcWidth), Integer.valueOf(this.srcHeight), this.srcRect};
        }

        public final VideoParameter copy(int i, int i2, int i3, int i4, int i5, Rect srcRect) {
            Intrinsics.checkNotNullParameter(srcRect, "srcRect");
            return new VideoParameter(i, i2, i3, i4, i5, srcRect);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VideoParameter) {
                return CheckNpe.checkEqual(((VideoParameter) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("CameraToMpeg$VideoParameter:%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final int getDegree() {
            return this.degree;
        }

        public final int getSrcHeight() {
            return this.srcHeight;
        }

        public final Rect getSrcRect() {
            return this.srcRect;
        }

        public final int getSrcWidth() {
            return this.srcWidth;
        }

        public final int getVideoHeight() {
            return this.videoHeight;
        }

        public final int getVideoWidth() {
            return this.videoWidth;
        }

        public VideoParameter(int i, int i2, int i3, int i4, int i5, Rect srcRect) {
            Intrinsics.checkNotNullParameter(srcRect, "srcRect");
            this.videoWidth = i;
            this.videoHeight = i2;
            this.degree = i3;
            this.srcWidth = i4;
            this.srcHeight = i5;
            this.srcRect = srcRect;
        }
    }

    public final AudioParameter getAudioParameter() {
        return this.audioParameter;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final VideoParameter getVideoParameter() {
        return this.videoParameter;
    }

    public final MediaCodec.BufferInfo getAudioBufferInfo() {
        MediaCodec.BufferInfo bufferInfo = this.audioBufferInfo;
        if (bufferInfo != null) {
            return bufferInfo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("audioBufferInfo");
        return null;
    }

    public final MediaCodec.BufferInfo getVideoBufferInfo() {
        MediaCodec.BufferInfo bufferInfo = this.videoBufferInfo;
        if (bufferInfo != null) {
            return bufferInfo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoBufferInfo");
        return null;
    }

    public final void start() throws IOException {
        prepareEncoder();
        this.enabled = true;
        BdpTask.TaskType taskType = BdpTask.TaskType.IO;
        BdpPool.execute(taskType, this.encoderRunnable);
        BdpPool.execute(taskType, this.queueRunnable);
    }

    public final void releaseEncoder() {
        BdpPool.cancelRunnable(this.encoderRunnable);
        MediaMuxer mediaMuxer = this.muxer;
        if (mediaMuxer != null) {
            mediaMuxer.stop();
            MediaMuxer mediaMuxer2 = this.muxer;
            if (mediaMuxer2 != null) {
                mediaMuxer2.release();
            }
            this.muxer = null;
            BdpLogger.d("CameraToMpeg", "muxer released");
        }
    }

    private final void prepareEncoder() throws IOException {
        MediaCodec mediaCodecCreateEncoderByType;
        setVideoBufferInfo(new MediaCodec.BufferInfo());
        setAudioBufferInfo(new MediaCodec.BufferInfo());
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.videoParameter.getVideoWidth(), this.videoParameter.getVideoHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", 2135033992);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.videoParameter.getVideoWidth() * this.videoParameter.getVideoHeight() * 4);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", this.audioParameter.getSampleRate(), this.audioParameter.getChannel());
        mediaFormatCreateAudioFormat.setInteger("bitrate", this.audioParameter.getBitrate());
        mediaFormatCreateAudioFormat.setInteger("bitrate-mode", 2);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", this.audioParameter.getProfile());
        mediaFormatCreateAudioFormat.setInteger("max-input-size", UserPublishActiveness.INVALID_VALUE);
        mediaFormatCreateAudioFormat.setInteger("max-input-size", 10240);
        mediaFormatCreateAudioFormat.setInteger("channel-count", this.audioParameter.getChannel());
        try {
            String string = mediaFormatCreateVideoFormat.getString("mime");
            if (string != null) {
                mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(string);
                mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            } else {
                mediaCodecCreateEncoderByType = null;
            }
            this.videoEncoder = mediaCodecCreateEncoderByType;
            MediaCodec mediaCodecCreateEncoderByType2 = MediaCodec.createEncoderByType("audio/mp4a-latm");
            mediaCodecCreateEncoderByType2.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            this.audioEncoder = mediaCodecCreateEncoderByType2;
            MediaCodec mediaCodec = this.videoEncoder;
            if (mediaCodec != null) {
                mediaCodec.start();
            }
            MediaCodec mediaCodec2 = this.audioEncoder;
            if (mediaCodec2 != null) {
                mediaCodec2.start();
            }
            MediaMuxer mediaMuxer = new MediaMuxer(this.filePath, 0);
            mediaMuxer.setOrientationHint(this.videoParameter.getDegree());
            this.muxer = mediaMuxer;
            this.videoTrackIndex = -1;
            this.audioTrackIndex = -1;
            this.muxerStarted = false;
            this.audioReady = false;
            this.videoReady = false;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam17", "pre2enc2", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void setAudioBufferInfo(MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.checkNotNullParameter(bufferInfo, "<set-?>");
        this.audioBufferInfo = bufferInfo;
    }

    public final void setVideoBufferInfo(MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.checkNotNullParameter(bufferInfo, "<set-?>");
        this.videoBufferInfo = bufferInfo;
    }

    public final void pushEncodeData(EncodeData encodeData) {
        Intrinsics.checkNotNullParameter(encodeData, "encodeData");
        if (this.enabled) {
            this.encodeDataQueue.add(encodeData);
        }
    }

    public final void stop(OnStopListener onStopListener) {
        Intrinsics.checkNotNullParameter(onStopListener, "onStopListener");
        this.listener = onStopListener;
        this.enabled = false;
        BdpPool.cancelRunnable(this.queueRunnable);
    }

    public final void queueData(EncodeData encodeData) throws MediaCodec.CryptoException {
        MediaCodec mediaCodec;
        if (this.enabled) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("encode data,type=");
            sb.append(encodeData.getType());
            BdpLogger.d("CameraToMpeg", StringBuilderCache.release(sb));
            try {
                int i = WhenMappings.$EnumSwitchMapping$0[encodeData.getType().ordinal()];
                if (i != 1) {
                    if (i == 2 && (mediaCodec = this.videoEncoder) != null) {
                        Intrinsics.checkNotNull(mediaCodec);
                        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                        if (iDequeueInputBuffer >= 0) {
                            MediaCodec mediaCodec2 = this.videoEncoder;
                            Intrinsics.checkNotNull(mediaCodec2);
                            Image inputImage = mediaCodec2.getInputImage(iDequeueInputBuffer);
                            if (inputImage != null) {
                                CameraUtil.copyOneTileYUV(ByteBuffer.wrap(encodeData.getData()), inputImage, this.videoParameter.getSrcWidth(), this.videoParameter.getSrcHeight(), this.videoParameter.getSrcRect(), new Rect(0, 0, inputImage.getWidth(), inputImage.getHeight()));
                                MediaCodec mediaCodec3 = this.videoEncoder;
                                Intrinsics.checkNotNull(mediaCodec3);
                                MediaCodec mediaCodec4 = this.videoEncoder;
                                Intrinsics.checkNotNull(mediaCodec4);
                                ByteBuffer inputBuffer = mediaCodec4.getInputBuffer(iDequeueInputBuffer);
                                Intrinsics.checkNotNull(inputBuffer);
                                mediaCodec3.queueInputBuffer(iDequeueInputBuffer, 0, inputBuffer.capacity(), encodeData.getPresentationTime() / 1000, 0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                MediaCodec mediaCodec5 = this.audioEncoder;
                if (mediaCodec5 != null) {
                    Intrinsics.checkNotNull(mediaCodec5);
                    int iDequeueInputBuffer2 = mediaCodec5.dequeueInputBuffer(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    if (iDequeueInputBuffer2 >= 0) {
                        MediaCodec mediaCodec6 = this.audioEncoder;
                        Intrinsics.checkNotNull(mediaCodec6);
                        ByteBuffer inputBuffer2 = mediaCodec6.getInputBuffer(iDequeueInputBuffer2);
                        if (inputBuffer2 != null) {
                            inputBuffer2.clear();
                            inputBuffer2.put(encodeData.getData());
                        }
                        MediaCodec mediaCodec7 = this.audioEncoder;
                        Intrinsics.checkNotNull(mediaCodec7);
                        mediaCodec7.queueInputBuffer(iDequeueInputBuffer2, 0, encodeData.getData().length, encodeData.getPresentationTime() / 1000, 0);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam17", "qud", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("CameraToMpeg", e);
            }
        }
    }

    public final void drainAudioEncoder(boolean z) throws MediaCodec.CryptoException {
        MediaCodec mediaCodec;
        if (z && (mediaCodec = this.audioEncoder) != null) {
            int iIntValue = Integer.valueOf(mediaCodec.dequeueInputBuffer(ImSdkSlowDbOpCostLimitSettings.DEFAULT)).intValue();
            MediaCodec mediaCodec2 = this.audioEncoder;
            Intrinsics.checkNotNull(mediaCodec2);
            mediaCodec2.queueInputBuffer(iIntValue, 0, 0, 0L, 4);
        }
        MediaCodec mediaCodec3 = this.audioEncoder;
        if (mediaCodec3 != null && this.videoEncoder != null && this.muxer != null) {
            Intrinsics.checkNotNull(mediaCodec3);
            ByteBuffer[] outputBuffers = mediaCodec3.getOutputBuffers();
            Intrinsics.checkNotNullExpressionValue(outputBuffers, "audioEncoder!!.getOutputBuffers()");
            while (true) {
                MediaCodec mediaCodec4 = this.audioEncoder;
                Intrinsics.checkNotNull(mediaCodec4);
                int iDequeueOutputBuffer = mediaCodec4.dequeueOutputBuffer(getAudioBufferInfo(), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                if (iDequeueOutputBuffer == -1) {
                    if (!z) {
                        return;
                    }
                } else if (iDequeueOutputBuffer == -3) {
                    MediaCodec mediaCodec5 = this.audioEncoder;
                    Intrinsics.checkNotNull(mediaCodec5);
                    outputBuffers = mediaCodec5.getOutputBuffers();
                    Intrinsics.checkNotNullExpressionValue(outputBuffers, "audioEncoder!!.getOutputBuffers()");
                } else if (iDequeueOutputBuffer == -2) {
                    if (!this.muxerStarted) {
                        MediaCodec mediaCodec6 = this.audioEncoder;
                        Intrinsics.checkNotNull(mediaCodec6);
                        MediaFormat outputFormat = mediaCodec6.getOutputFormat();
                        Intrinsics.checkNotNullExpressionValue(outputFormat, "audioEncoder!!.getOutputFormat()");
                        MediaMuxer mediaMuxer = this.muxer;
                        Intrinsics.checkNotNull(mediaMuxer);
                        this.audioTrackIndex = mediaMuxer.addTrack(outputFormat);
                        this.audioReady = true;
                        if (this.videoReady) {
                            MediaMuxer mediaMuxer2 = this.muxer;
                            Intrinsics.checkNotNull(mediaMuxer2);
                            mediaMuxer2.start();
                            this.muxerStarted = true;
                        }
                    } else {
                        throw new RuntimeException("format changed twice");
                    }
                } else if (iDequeueOutputBuffer < 0) {
                    continue;
                } else {
                    ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                    if (byteBuffer != null) {
                        if ((getAudioBufferInfo().flags & 2) != 0) {
                            getAudioBufferInfo().size = 0;
                        }
                        if (getAudioBufferInfo().size != 0) {
                            if (!this.muxerStarted) {
                                BdpLogger.d("CameraToMpeg", "muxer hasn't started");
                                return;
                            }
                            byteBuffer.position(getAudioBufferInfo().offset);
                            byteBuffer.limit(getAudioBufferInfo().offset + getAudioBufferInfo().size);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("sent ");
                            sb.append(getAudioBufferInfo().size);
                            sb.append(" audio bytes to muxer at time ");
                            sb.append(getAudioBufferInfo().presentationTimeUs);
                            BdpLogger.d("CameraToMpeg", StringBuilderCache.release(sb));
                            MediaMuxer mediaMuxer3 = this.muxer;
                            Intrinsics.checkNotNull(mediaMuxer3);
                            mediaMuxer3.writeSampleData(this.audioTrackIndex, byteBuffer, getAudioBufferInfo());
                        }
                        MediaCodec mediaCodec7 = this.audioEncoder;
                        Intrinsics.checkNotNull(mediaCodec7);
                        mediaCodec7.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        if ((getAudioBufferInfo().flags & 4) != 0) {
                            return;
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("encoderOutputBuffer ");
                        sb2.append(iDequeueOutputBuffer);
                        sb2.append(" was null");
                        throw new RuntimeException(StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    public final void drainVideoEncoder(boolean z) throws MediaCodec.CryptoException {
        MediaCodec mediaCodec;
        if (z && (mediaCodec = this.videoEncoder) != null) {
            int iIntValue = Integer.valueOf(mediaCodec.dequeueInputBuffer(ImSdkSlowDbOpCostLimitSettings.DEFAULT)).intValue();
            MediaCodec mediaCodec2 = this.videoEncoder;
            Intrinsics.checkNotNull(mediaCodec2);
            mediaCodec2.queueInputBuffer(iIntValue, 0, 0, 0L, 4);
        }
        MediaCodec mediaCodec3 = this.videoEncoder;
        if (mediaCodec3 != null && this.audioEncoder != null && this.muxer != null) {
            Intrinsics.checkNotNull(mediaCodec3);
            ByteBuffer[] outputBuffers = mediaCodec3.getOutputBuffers();
            Intrinsics.checkNotNullExpressionValue(outputBuffers, "videoEncoder!!.getOutputBuffers()");
            while (true) {
                MediaCodec mediaCodec4 = this.videoEncoder;
                Intrinsics.checkNotNull(mediaCodec4);
                int iDequeueOutputBuffer = mediaCodec4.dequeueOutputBuffer(getVideoBufferInfo(), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                if (iDequeueOutputBuffer == -1) {
                    if (!z) {
                        return;
                    }
                } else if (iDequeueOutputBuffer == -3) {
                    MediaCodec mediaCodec5 = this.videoEncoder;
                    Intrinsics.checkNotNull(mediaCodec5);
                    outputBuffers = mediaCodec5.getOutputBuffers();
                    Intrinsics.checkNotNullExpressionValue(outputBuffers, "videoEncoder!!.getOutputBuffers()");
                } else if (iDequeueOutputBuffer == -2) {
                    if (!this.muxerStarted) {
                        MediaCodec mediaCodec6 = this.videoEncoder;
                        Intrinsics.checkNotNull(mediaCodec6);
                        MediaFormat outputFormat = mediaCodec6.getOutputFormat();
                        Intrinsics.checkNotNullExpressionValue(outputFormat, "videoEncoder!!.getOutputFormat()");
                        MediaMuxer mediaMuxer = this.muxer;
                        Intrinsics.checkNotNull(mediaMuxer);
                        this.videoTrackIndex = mediaMuxer.addTrack(outputFormat);
                        this.videoReady = true;
                        if (this.audioReady) {
                            MediaMuxer mediaMuxer2 = this.muxer;
                            Intrinsics.checkNotNull(mediaMuxer2);
                            mediaMuxer2.start();
                            this.muxerStarted = true;
                        }
                    } else {
                        throw new RuntimeException("format changed twice");
                    }
                } else if (iDequeueOutputBuffer < 0) {
                    continue;
                } else {
                    ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                    if (byteBuffer != null) {
                        if ((getVideoBufferInfo().flags & 2) != 0) {
                            getVideoBufferInfo().size = 0;
                        }
                        if (getVideoBufferInfo().size != 0) {
                            if (!this.muxerStarted) {
                                BdpLogger.d("CameraToMpeg", "muxer hasn't started");
                                return;
                            }
                            byteBuffer.position(getVideoBufferInfo().offset);
                            byteBuffer.limit(getVideoBufferInfo().offset + getVideoBufferInfo().size);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("sent ");
                            sb.append(getVideoBufferInfo().size);
                            sb.append(" video bytes to muxer at time ");
                            sb.append(getVideoBufferInfo().presentationTimeUs);
                            BdpLogger.d("CameraToMpeg", StringBuilderCache.release(sb));
                            MediaMuxer mediaMuxer3 = this.muxer;
                            Intrinsics.checkNotNull(mediaMuxer3);
                            mediaMuxer3.writeSampleData(this.videoTrackIndex, byteBuffer, getVideoBufferInfo());
                        }
                        MediaCodec mediaCodec7 = this.videoEncoder;
                        Intrinsics.checkNotNull(mediaCodec7);
                        mediaCodec7.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        if ((getVideoBufferInfo().flags & 4) != 0) {
                            return;
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("encoderOutputBuffer ");
                        sb2.append(iDequeueOutputBuffer);
                        sb2.append(" was null");
                        throw new RuntimeException(StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    public CameraToMpeg(String filePath, AudioParameter audioParameter, VideoParameter videoParameter) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(audioParameter, "audioParameter");
        Intrinsics.checkNotNullParameter(videoParameter, "videoParameter");
        this.filePath = filePath;
        this.audioParameter = audioParameter;
        this.videoParameter = videoParameter;
        this.encodeDataQueue = new ConcurrentLinkedQueue<>();
        this.queueRunnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.CameraToMpeg$queueRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                while (this.this$0.enabled) {
                    try {
                        if (!this.this$0.encodeDataQueue.isEmpty()) {
                            CameraToMpeg.EncodeData encodeDataPoll = this.this$0.encodeDataQueue.poll();
                            CameraToMpeg cameraToMpeg = this.this$0;
                            Intrinsics.checkNotNull(encodeDataPoll);
                            cameraToMpeg.queueData(encodeDataPoll);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.CameraToMpeg$queueRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("CameraToMpeg", e);
                        return;
                    }
                }
            }
        };
        this.encoderRunnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.CameraToMpeg$encoderRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CameraToMpeg.OnStopListener onStopListener;
                while (this.this$0.enabled) {
                    try {
                        try {
                            this.this$0.drainVideoEncoder(false);
                            this.this$0.drainAudioEncoder(false);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.CameraToMpeg$encoderRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("CameraToMpeg", e);
                            this.this$0.encodeDataQueue.clear();
                            CameraToMpeg cameraToMpeg = this.this$0;
                            onStopListener = cameraToMpeg.listener;
                            if (onStopListener == null) {
                                try {
                                    cameraToMpeg.releaseEncoder();
                                    return;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.cam1.CameraToMpeg$encoderRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    BdpLogger.e("CameraToMpeg", e2);
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        this.this$0.encodeDataQueue.clear();
                        CameraToMpeg cameraToMpeg2 = this.this$0;
                        CameraToMpeg.OnStopListener onStopListener2 = cameraToMpeg2.listener;
                        if (onStopListener2 != null) {
                            Intrinsics.checkNotNull(onStopListener2);
                            onStopListener2.onStop();
                            this.this$0.listener = null;
                            throw th;
                        }
                        try {
                            cameraToMpeg2.releaseEncoder();
                            throw th;
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.tt.m.com3.na.cam1.CameraToMpeg$encoderRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("CameraToMpeg", e3);
                            throw th;
                        }
                    }
                }
                this.this$0.drainVideoEncoder(true);
                this.this$0.drainAudioEncoder(true);
                this.this$0.encodeDataQueue.clear();
                CameraToMpeg cameraToMpeg3 = this.this$0;
                onStopListener = cameraToMpeg3.listener;
                if (onStopListener == null) {
                    try {
                        cameraToMpeg3.releaseEncoder();
                        return;
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.tt.m.com3.na.cam1.CameraToMpeg$encoderRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("CameraToMpeg", e4);
                        return;
                    }
                }
                Intrinsics.checkNotNull(onStopListener);
                onStopListener.onStop();
                this.this$0.listener = null;
            }
        };
    }
}
