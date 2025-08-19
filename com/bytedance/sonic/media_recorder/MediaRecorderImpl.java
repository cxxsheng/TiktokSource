package com.bytedance.sonic.media_recorder;

import X.C1784240wQF;
import X.C1792090wcu;
import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sonic.base.SonicApp;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MediaRecorderImpl {
    public final String LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public Surface LJII;
    public MediaCodec.BufferInfo LJIIIIZZ;
    public MediaCodec.BufferInfo LJIIIZ;
    public MediaCodec LJIIJ;
    public MediaCodec LJIIJJI;
    public MediaMuxer LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public final int LJIIZILJ;
    public int LJIJ;
    public long LJIJI;
    public long LJIJJ;
    public ByteBuffer[] LJIJJLI;
    public long LJIL;
    public boolean LJJ;
    public final ReentrantLock LJJI;
    public final Condition LJJIFFI;
    public Thread LJJII;
    public static final Companion LJJIIJ = new Companion();
    public static final List<String> LJJIII = CollectionsKt__CollectionsJVMKt.listOf("c2.android.avc.encoder");

    @JvmStatic
    public static final MediaRecorderImpl createMediaRecorder(SonicApp sonicApp, int i, int i2, int i3, int i4, int i5, long j) {
        return LJJIIJ.createMediaRecorder(sonicApp, i, i2, i3, i4, i5, j);
    }

    private final native void nativeDestroyFlushHandle(long j);

    private final native void nativeDestroyListener(long j);

    private final native void nativeExecuteCallback(long j, int i, String str, float f, int i2, String str2);

    private final native void nativeFlush(long j);

    public final void destroy() throws InterruptedException {
        stop();
    }

    public final Surface getInputSurface() {
        Surface surface = this.LJII;
        if (surface == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoInputSurface");
        }
        return surface;
    }

    public static long LIZ() {
        long jNanoTime = System.nanoTime();
        long j = 1000;
        long j2 = 1000000;
        return (System.currentTimeMillis() * j) + ((jNanoTime - ((jNanoTime / j2) * j2)) / j);
    }

    public final double duration() {
        this.LJJI.lock();
        long j = this.LJIILJJIL;
        this.LJJI.unlock();
        return j / 1000000.0d;
    }

    public final void pause() {
        this.LJJ = true;
        this.LJ = LIZ();
        C1792090wcu.LIZIZ("MediaRecorder", "recorder paused");
    }

    public final void resume() {
        this.LJJI.lock();
        try {
            this.LJJ = false;
            this.LJJIFFI.signal();
            this.LJFF += LIZ() - this.LJ;
            this.LJJI.unlock();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mPausedTime = ");
            sb.append(this.LJFF);
            C1792090wcu.LIZIZ("MediaRecorder", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            this.LJJI.unlock();
            throw th;
        }
    }

    public final void stop() throws InterruptedException {
        this.LJJI.lock();
        try {
            if (this.LIZLLL) {
                this.LIZLLL = false;
            }
            this.LJJIFFI.signal();
            this.LJJI.unlock();
            Thread thread = this.LJJII;
            if (thread != null) {
                ThreadMethodProxy.join(thread);
            }
        } catch (Throwable th) {
            this.LJJI.unlock();
            throw th;
        }
    }

    public final void LJFF() {
        try {
            MediaCodec mediaCodec = this.LJIIJ;
            if (mediaCodec == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoMediaCodecEncoder");
            }
            mediaCodec.stop();
            MediaCodec mediaCodec2 = this.LJIIJ;
            if (mediaCodec2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoMediaCodecEncoder");
            }
            mediaCodec2.release();
            MediaCodec mediaCodec3 = this.LJIIJJI;
            if (mediaCodec3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
            }
            mediaCodec3.stop();
            MediaCodec mediaCodec4 = this.LJIIJJI;
            if (mediaCodec4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
            }
            mediaCodec4.release();
            if (this.LJIILIIL) {
                MediaMuxer mediaMuxer = this.LJIIL;
                if (mediaMuxer == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMediaMuxer");
                }
                mediaMuxer.stop();
            }
            MediaMuxer mediaMuxer2 = this.LJIIL;
            if (mediaMuxer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMediaMuxer");
            }
            mediaMuxer2.release();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.son4.media_recorder.MediaRecorderImpl", "releaseEncoder", "java/lang/Throwable", ProfileManager.VERSION);
            C1792090wcu.LIZ("MediaRecorder", "release Encoder error: " + th + ", maybe don't add any frame.");
        }
    }

    public final void LIZIZ() {
        MediaCodec mediaCodec = this.LJIIJJI;
        if (mediaCodec == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
        }
        ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
        Intrinsics.checkNotNullExpressionValue(outputBuffers, "mAudioMediaCodecEncoder.outputBuffers");
        while (true) {
            MediaCodec mediaCodec2 = this.LJIIJJI;
            if (mediaCodec2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
            }
            MediaCodec.BufferInfo bufferInfo = this.LJIIIZ;
            if (bufferInfo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAudioBufferInfo");
            }
            int iDequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer != -3) {
                    if (iDequeueOutputBuffer != -2) {
                        if (iDequeueOutputBuffer == -1) {
                            return;
                        }
                    } else {
                        MediaCodec mediaCodec3 = this.LJIIJJI;
                        if (mediaCodec3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
                        }
                        MediaFormat outputFormat = mediaCodec3.getOutputFormat();
                        Intrinsics.checkNotNullExpressionValue(outputFormat, "mAudioMediaCodecEncoder.outputFormat");
                        MediaMuxer mediaMuxer = this.LJIIL;
                        if (mediaMuxer == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMediaMuxer");
                        }
                        this.LJIILLIIL = mediaMuxer.addTrack(outputFormat);
                        int i = this.LJIJ + 1;
                        this.LJIJ = i;
                        if (i == this.LJIIZILJ) {
                            C1792090wcu.LIZIZ("MediaRecorder", "muxer start!! in audio");
                            MediaMuxer mediaMuxer2 = this.LJIIL;
                            if (mediaMuxer2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMediaMuxer");
                            }
                            mediaMuxer2.start();
                            this.LJIILIIL = true;
                        }
                    }
                } else {
                    MediaCodec mediaCodec4 = this.LJIIJJI;
                    if (mediaCodec4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
                    }
                    outputBuffers = mediaCodec4.getOutputBuffers();
                    Intrinsics.checkNotNullExpressionValue(outputBuffers, "mAudioMediaCodecEncoder.outputBuffers");
                }
            } else {
                ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                MediaCodec.BufferInfo bufferInfo2 = this.LJIIIZ;
                if (bufferInfo2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAudioBufferInfo");
                }
                if ((bufferInfo2.flags & 2) != 0) {
                    MediaCodec.BufferInfo bufferInfo3 = this.LJIIIZ;
                    if (bufferInfo3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAudioBufferInfo");
                    }
                    bufferInfo3.size = 0;
                }
                if (this.LJIILIIL) {
                    MediaCodec.BufferInfo bufferInfo4 = this.LJIIIZ;
                    if (bufferInfo4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAudioBufferInfo");
                    }
                    if (bufferInfo4.size != 0) {
                        MediaCodec.BufferInfo bufferInfo5 = this.LJIIIZ;
                        if (bufferInfo5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAudioBufferInfo");
                        }
                        byteBuffer.position(bufferInfo5.offset);
                        MediaCodec.BufferInfo bufferInfo6 = this.LJIIIZ;
                        if (bufferInfo6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAudioBufferInfo");
                        }
                        int i2 = bufferInfo6.offset;
                        MediaCodec.BufferInfo bufferInfo7 = this.LJIIIZ;
                        if (bufferInfo7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAudioBufferInfo");
                        }
                        byteBuffer.limit(i2 + bufferInfo7.size);
                        try {
                            MediaMuxer mediaMuxer3 = this.LJIIL;
                            if (mediaMuxer3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMediaMuxer");
                            }
                            int i3 = this.LJIILLIIL;
                            MediaCodec.BufferInfo bufferInfo8 = this.LJIIIZ;
                            if (bufferInfo8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAudioBufferInfo");
                            }
                            mediaMuxer3.writeSampleData(i3, byteBuffer, bufferInfo8);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.son4.media_recorder.MediaRecorderImpl", "dra4auenc2", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" AudioMediaMuxer writeSampleData error msg: ");
                            sb.append(th.getMessage());
                            C1792090wcu.LIZ("MediaRecorder", StringBuilderCache.release(sb));
                        }
                    }
                }
                MediaCodec mediaCodec5 = this.LJIIJJI;
                if (mediaCodec5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
                }
                mediaCodec5.releaseOutputBuffer(iDequeueOutputBuffer, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sonic.media_recorder.MediaRecorderImpl.LJI():void");
    }

    public static MediaCodec LIZLLL(MediaFormat mediaFormat) throws IOException {
        String encoderName = new MediaCodecList(0).findEncoderForFormat(mediaFormat);
        if (!TextUtils.isEmpty(encoderName)) {
            Intrinsics.checkNotNullExpressionValue(encoderName, "encoderName");
            Iterator<String> it = LJJIII.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next(), encoderName)) {
                }
            }
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(encoderName);
            Intrinsics.checkNotNullExpressionValue(mediaCodecCreateByCodecName, "MediaCodec.createByCodecName(encoderName)");
            return mediaCodecCreateByCodecName;
        }
        String string = mediaFormat.getString("mime");
        Intrinsics.checkNotNull(string);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(string);
        Intrinsics.checkNotNullExpressionValue(mediaCodecCreateEncoderByType, "MediaCodec.createEncoderByType(mineType!!)");
        return mediaCodecCreateEncoderByType;
    }

    public final void start(long j) {
        this.LJIL = LIZ();
        this.LIZJ = j;
        MediaCodec mediaCodec = this.LJIIJ;
        if (mediaCodec == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoMediaCodecEncoder");
        }
        mediaCodec.start();
        MediaCodec mediaCodec2 = this.LJIIJJI;
        if (mediaCodec2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
        }
        mediaCodec2.start();
        MediaCodec mediaCodec3 = this.LJIIJJI;
        if (mediaCodec3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
        }
        ByteBuffer[] inputBuffers = mediaCodec3.getInputBuffers();
        Intrinsics.checkNotNullExpressionValue(inputBuffers, "mAudioMediaCodecEncoder.inputBuffers");
        this.LJIJJLI = inputBuffers;
        this.LIZLLL = true;
        this.LJJ = false;
        this.LJJII = ThreadsKt.thread$default(false, false, null, "SonicRecorder", 0, new ALambdaS866S0100000_35(this, CameraPositionSearchWaitTime.DEFAULT), 23, null);
    }

    public final void LIZJ(boolean z) {
        MediaCodec mediaCodec = this.LJIIJ;
        if (mediaCodec == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoMediaCodecEncoder");
        }
        ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
        Intrinsics.checkNotNullExpressionValue(outputBuffers, "mVideoMediaCodecEncoder.outputBuffers");
        while (true) {
            MediaCodec mediaCodec2 = this.LJIIJ;
            if (mediaCodec2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoMediaCodecEncoder");
            }
            MediaCodec.BufferInfo bufferInfo = this.LJIIIIZZ;
            if (bufferInfo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoBufferInfo");
            }
            int iDequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer != -3) {
                    if (iDequeueOutputBuffer != -2) {
                        if (iDequeueOutputBuffer == -1 && !z) {
                            return;
                        }
                    } else {
                        MediaCodec mediaCodec3 = this.LJIIJ;
                        if (mediaCodec3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoMediaCodecEncoder");
                        }
                        MediaFormat outputFormat = mediaCodec3.getOutputFormat();
                        Intrinsics.checkNotNullExpressionValue(outputFormat, "mVideoMediaCodecEncoder.outputFormat");
                        MediaMuxer mediaMuxer = this.LJIIL;
                        if (mediaMuxer == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMediaMuxer");
                        }
                        this.LJIILL = mediaMuxer.addTrack(outputFormat);
                        int i = this.LJIJ + 1;
                        this.LJIJ = i;
                        if (i == this.LJIIZILJ) {
                            C1792090wcu.LIZIZ("MediaRecorder", "muxer start!! in video");
                            MediaMuxer mediaMuxer2 = this.LJIIL;
                            if (mediaMuxer2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMediaMuxer");
                            }
                            mediaMuxer2.start();
                            this.LJIILIIL = true;
                        }
                    }
                } else {
                    MediaCodec mediaCodec4 = this.LJIIJ;
                    if (mediaCodec4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoMediaCodecEncoder");
                    }
                    outputBuffers = mediaCodec4.getOutputBuffers();
                    Intrinsics.checkNotNullExpressionValue(outputBuffers, "mVideoMediaCodecEncoder.outputBuffers");
                }
            } else {
                ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                MediaCodec.BufferInfo bufferInfo2 = this.LJIIIIZZ;
                if (bufferInfo2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoBufferInfo");
                }
                if ((bufferInfo2.flags & 2) != 0) {
                    MediaCodec.BufferInfo bufferInfo3 = this.LJIIIIZZ;
                    if (bufferInfo3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoBufferInfo");
                    }
                    bufferInfo3.size = 0;
                }
                if (this.LJIILIIL) {
                    MediaCodec.BufferInfo bufferInfo4 = this.LJIIIIZZ;
                    if (bufferInfo4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoBufferInfo");
                    }
                    if (bufferInfo4.size != 0) {
                        MediaCodec.BufferInfo bufferInfo5 = this.LJIIIIZZ;
                        if (bufferInfo5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoBufferInfo");
                        }
                        byteBuffer.position(bufferInfo5.offset);
                        MediaCodec.BufferInfo bufferInfo6 = this.LJIIIIZZ;
                        if (bufferInfo6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoBufferInfo");
                        }
                        int i2 = bufferInfo6.offset;
                        MediaCodec.BufferInfo bufferInfo7 = this.LJIIIIZZ;
                        if (bufferInfo7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoBufferInfo");
                        }
                        byteBuffer.limit(i2 + bufferInfo7.size);
                        this.LJJI.lock();
                        try {
                            MediaCodec.BufferInfo bufferInfo8 = this.LJIIIIZZ;
                            if (bufferInfo8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mVideoBufferInfo");
                            }
                            bufferInfo8.presentationTimeUs = (LIZ() - this.LJFF) - this.LJIL;
                            MediaCodec.BufferInfo bufferInfo9 = this.LJIIIIZZ;
                            if (bufferInfo9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mVideoBufferInfo");
                            }
                            this.LJIILJJIL = bufferInfo9.presentationTimeUs;
                            try {
                                MediaMuxer mediaMuxer3 = this.LJIIL;
                                if (mediaMuxer3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mMediaMuxer");
                                }
                                int i3 = this.LJIILL;
                                MediaCodec.BufferInfo bufferInfo10 = this.LJIIIIZZ;
                                if (bufferInfo10 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mVideoBufferInfo");
                                }
                                mediaMuxer3.writeSampleData(i3, byteBuffer, bufferInfo10);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.son4.media_recorder.MediaRecorderImpl", "dra4vienc2", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(" AudioMediaMuxer writeSampleData error msg: ");
                                sb.append(th.getMessage());
                                C1792090wcu.LIZ("MediaRecorder", StringBuilderCache.release(sb));
                            }
                        } finally {
                            this.LJJI.unlock();
                        }
                    }
                }
                MediaCodec mediaCodec5 = this.LJIIJ;
                if (mediaCodec5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoMediaCodecEncoder");
                }
                mediaCodec5.releaseOutputBuffer(iDequeueOutputBuffer, false);
                MediaCodec.BufferInfo bufferInfo11 = this.LJIIIIZZ;
                if (bufferInfo11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoBufferInfo");
                }
                if ((bufferInfo11.flags & 4) != 0) {
                    if (!z) {
                        C1792090wcu.LIZIZ("MediaRecorder", "reached end of stream unexpectedly");
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void onAudioSample(ByteBuffer nativeBuffer, int i) {
        Intrinsics.checkNotNullParameter(nativeBuffer, "nativeBuffer");
        MediaCodec mediaCodec = this.LJIIJJI;
        if (mediaCodec == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
        }
        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
        if (iDequeueInputBuffer < 0) {
            C1792090wcu.LIZ("MediaRecorder", "no input buffer, audio data dropped");
            return;
        }
        ByteBuffer[] byteBufferArr = this.LJIJJLI;
        if (byteBufferArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioInputBuffers");
        }
        ByteBuffer byteBuffer = byteBufferArr[iDequeueInputBuffer];
        byteBuffer.clear();
        nativeBuffer.position(0).limit(i);
        byteBuffer.put(nativeBuffer);
        long j = this.LJIJI;
        this.LJI = (ImSdkSlowDbOpCostLimitSettings.DEFAULT * j) / 441;
        this.LJIJI = j + (i >> 2);
        try {
            MediaCodec mediaCodec2 = this.LJIIJJI;
            if (mediaCodec2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
            }
            mediaCodec2.queueInputBuffer(iDequeueInputBuffer, 0, i, this.LJI, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.son4.media_recorder.MediaRecorderImpl", "onAudioSample", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" AudioMediaCodecEncoder queueInputBuffer error msg: ");
            sb.append(th.getMessage());
            C1792090wcu.LIZ("MediaRecorder", StringBuilderCache.release(sb));
        }
    }

    public MediaRecorderImpl(SonicApp app2, C1784240wQF config, long j) throws IOException {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(config, "config");
        int i = ((config.LIZ + 2) >> 2) << 2;
        int i2 = ((config.LIZIZ + 2) >> 2) << 2;
        int i3 = config.LIZJ;
        int i4 = config.LIZLLL;
        int i5 = config.LJ;
        SonicMediaRecorderService sonicMediaRecorderService = (SonicMediaRecorderService) app2.getService(SonicMediaRecorderService.class);
        this.LJIILJJIL = -1L;
        this.LJIILL = -1;
        this.LJIILLIIL = -1;
        this.LJIIZILJ = 2;
        this.LJIJJ = j;
        this.LJJ = true;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LJJI = reentrantLock;
        this.LJJIFFI = reentrantLock.newCondition();
        RecordingVideoPath videoPath = sonicMediaRecorderService.getVideoPath();
        this.LIZIZ = videoPath.LIZIZ;
        String str = videoPath.LIZ;
        this.LIZ = str;
        this.LJIIIIZZ = new MediaCodec.BufferInfo();
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
        Intrinsics.checkNotNullExpressionValue(mediaFormatCreateVideoFormat, "MediaFormat.createVideoF…ME_TYPE, mWidth, mHeight)");
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        int i6 = (i3 * 1000) << 2;
        mediaFormatCreateVideoFormat.setInteger("bitrate", i6);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", i5);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", i4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create media recorder with mWidth = ");
        sb.append(i);
        sb.append(", mHeight = ");
        sb.append(i2);
        sb.append(", bitRate = ");
        sb.append(i6);
        sb.append(", mFPS = ");
        sb.append(i5);
        sb.append(", mGop = ");
        sb.append(i4);
        C1792090wcu.LIZIZ("MediaRecorder", StringBuilderCache.release(sb));
        MediaCodec mediaCodecLIZLLL = LIZLLL(mediaFormatCreateVideoFormat);
        this.LJIIJ = mediaCodecLIZLLL;
        if (mediaCodecLIZLLL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoMediaCodecEncoder");
        }
        mediaCodecLIZLLL.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        MediaCodec mediaCodec = this.LJIIJ;
        if (mediaCodec == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoMediaCodecEncoder");
        }
        Surface surfaceCreateInputSurface = mediaCodec.createInputSurface();
        Intrinsics.checkNotNullExpressionValue(surfaceCreateInputSurface, "mVideoMediaCodecEncoder.createInputSurface()");
        this.LJII = surfaceCreateInputSurface;
        this.LJIIIZ = new MediaCodec.BufferInfo();
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", "audio/mp4a-latm");
        mediaFormat.setInteger("aac-profile", 2);
        mediaFormat.setInteger("sample-rate", 44100);
        mediaFormat.setInteger("channel-count", 2);
        mediaFormat.setInteger("bitrate", 131072);
        mediaFormat.setInteger("max-input-size", 32768);
        MediaCodec mediaCodecLIZLLL2 = LIZLLL(mediaFormat);
        this.LJIIJJI = mediaCodecLIZLLL2;
        if (mediaCodecLIZLLL2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioMediaCodecEncoder");
        }
        mediaCodecLIZLLL2.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
        File file = new File(str);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        this.LJIIL = new MediaMuxer(str, 0);
    }

    public static final class Companion {
        @JvmStatic
        public final MediaRecorderImpl createMediaRecorder(SonicApp app2, int i, int i2, int i3, int i4, int i5, long j) {
            Intrinsics.checkNotNullParameter(app2, "app");
            return new MediaRecorderImpl(app2, new C1784240wQF(i, i2, i3, i4, i5), j);
        }
    }

    public static /* synthetic */ void LJ(MediaRecorderImpl mediaRecorderImpl, long j, int i, String str, float f, int i2, String str2, int i3) {
        int i4 = i2;
        float f2 = f;
        String str3 = str;
        String str4 = "";
        if ((i3 & 4) != 0) {
            str3 = "";
        }
        if ((i3 & 8) != 0) {
            f2 = 0.0f;
        }
        if ((i3 & 16) != 0) {
            i4 = 0;
        }
        if ((i3 & 32) == 0) {
            str4 = str2;
        }
        mediaRecorderImpl.nativeExecuteCallback(j, i, str3, f2, i4, str4);
    }
}
