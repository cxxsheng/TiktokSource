package com.ss.avframework.capture.video;

import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.JavaI420Buffer;
import com.ss.avframework.buffer.RoiInfo;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.opengl.YuvConverter;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.LoadYUVHelper;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.TimeUtils;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes8.dex */
public class ExternalVideoCapturer extends VideoCapturer implements TextureBufferImpl.ToI420Interface {
    public volatile boolean mBufferAlreadyReturn = true;
    public int mFps;
    public Handler mHandler;
    public boolean mHorizontalMirror;
    public LoadYUVHelper mLoadYUVHelper;
    public int mOutHeight;
    public int mOutWidth;
    public boolean mSigBufferMode;
    public int mStatus;
    public boolean mVerticalMirror;
    public VideoCapturer.VideoCapturerObserver mVideoCapturerObserver;
    public YuvConverter mYuvConverter;

    public void blockingWaitBufferReturn(String str) {
    }

    public int pushVideoFrame(int i, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle, long j2) {
        return -1;
    }

    public boolean isSigBufferMode() {
        return this.mSigBufferMode;
    }

    @Override // com.ss.avframework.engine.MediaSource
    public int status() {
        return this.mStatus;
    }

    public void returnTexture() {
        this.mBufferAlreadyReturn = true;
        if (this.mStatus != 1) {
            stop();
        }
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public void stop() {
        this.mStatus = 2;
        VideoCapturer.VideoCapturerObserver videoCapturerObserver = this.mVideoCapturerObserver;
        if (videoCapturerObserver != null) {
            videoCapturerObserver.onVideoCaptureStopped();
        }
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.capture.video.ExternalVideoCapturer.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ExternalVideoCapturer externalVideoCapturer = ExternalVideoCapturer.this;
                externalVideoCapturer.mStatus = 2;
                YuvConverter yuvConverter = externalVideoCapturer.mYuvConverter;
                if (yuvConverter != null) {
                    yuvConverter.release();
                    ExternalVideoCapturer.this.mYuvConverter = null;
                }
                LoadYUVHelper loadYUVHelper = ExternalVideoCapturer.this.mLoadYUVHelper;
                if (loadYUVHelper != null) {
                    loadYUVHelper.release();
                    ExternalVideoCapturer.this.mLoadYUVHelper = null;
                }
            }
        });
        super.release();
    }

    /* renamed from: com.ss.avframework.capture.video.ExternalVideoCapturer$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ ByteBuffer val$buffer;
        public final /* synthetic */ JavaI420Buffer[] val$buffer1;
        public final /* synthetic */ long val$captureMs;
        public final /* synthetic */ int val$colorFormat;
        public final /* synthetic */ ByteBuffer val$dataU;
        public final /* synthetic */ ByteBuffer val$dataV;
        public final /* synthetic */ ByteBuffer val$dataY;
        public final /* synthetic */ int val$height;
        public final /* synthetic */ int[] val$ret;
        public final /* synthetic */ int val$strideUV;
        public final /* synthetic */ long val$timestamp_us;
        public final /* synthetic */ int val$width;

        @Override // java.lang.Runnable
        public void run() {
            ExternalVideoCapturer externalVideoCapturer = ExternalVideoCapturer.this;
            if (externalVideoCapturer.mStatus != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mStatus ");
                sb.append(ExternalVideoCapturer.this.mStatus);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ExternalVideoCapturer drop frame: ");
                sb2.append(strRelease);
                AVLog.logToIODevice2(5, "ExternalVideoCapturer", StringBuilderCache.release(sb2), (Throwable) null, 4, 10000);
                this.val$ret[0] = -1;
                return;
            }
            if (!externalVideoCapturer.mBufferAlreadyReturn && ExternalVideoCapturer.this.mSigBufferMode) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("!mBufferAlreadyReturn ");
                sb3.append(!ExternalVideoCapturer.this.mBufferAlreadyReturn);
                sb3.append(", mSigBufferMode ");
                sb3.append(ExternalVideoCapturer.this.mSigBufferMode);
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ExternalVideoCapturer drop frame: ");
                sb4.append(strRelease2);
                AVLog.logToIODevice2(5, "ExternalVideoCapturer", StringBuilderCache.release(sb4), (Throwable) null, 5, 10000);
                this.val$ret[0] = -2;
                return;
            }
            if (this.val$buffer.isDirect()) {
                JavaI420Buffer[] javaI420BufferArr = this.val$buffer1;
                int i = this.val$width;
                int i2 = this.val$height;
                ByteBuffer byteBuffer = this.val$dataY;
                ByteBuffer byteBuffer2 = this.val$dataU;
                int i3 = this.val$strideUV;
                javaI420BufferArr[0] = JavaI420Buffer.wrap(i, i2, byteBuffer, i, byteBuffer2, i3, this.val$dataV, i3, this.val$captureMs, new Runnable() { // from class: com.ss.avframework.capture.video.ExternalVideoCapturer.3.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        ExternalVideoCapturer.this.mHandler.post(new Runnable() { // from class: com.ss.avframework.capture.video.ExternalVideoCapturer.3.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                ExternalVideoCapturer.this.mBufferAlreadyReturn = true;
                            }
                        });
                    }
                });
            } else {
                this.val$buffer1[0] = JavaI420Buffer.allocate(this.val$width, this.val$height, new Runnable() { // from class: com.ss.avframework.capture.video.ExternalVideoCapturer.3.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        ExternalVideoCapturer.this.mBufferAlreadyReturn = true;
                    }
                });
                this.val$buffer1[0].getDataY().put(this.val$dataY);
                this.val$buffer1[0].getDataU().put(this.val$dataU);
                this.val$buffer1[0].getDataV().put(this.val$dataV);
                this.val$buffer1[0].updateCaptureMs(this.val$captureMs);
            }
            JavaI420Buffer javaI420Buffer = this.val$buffer1[0];
            if (javaI420Buffer == null) {
                AVLog.logToIODevice2(5, "ExternalVideoCapturer", "ExternalVideoCapturer drop frame: buffer is null", (Throwable) null, 6, 10000);
                this.val$ret[0] = -3;
            } else {
                javaI420Buffer.setColorRange(this.val$colorFormat);
                ExternalVideoCapturer.this.mBufferAlreadyReturn = false;
                this.val$ret[0] = ExternalVideoCapturer.this.onFrame(this.val$buffer1[0], this.val$width, this.val$height, 0, this.val$timestamp_us);
                this.val$buffer1[0].release();
            }
        }

        public AnonymousClass3(int[] iArr, ByteBuffer byteBuffer, JavaI420Buffer[] javaI420BufferArr, int i, int i2, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i3, ByteBuffer byteBuffer4, long j, int i4, long j2) {
            this.val$ret = iArr;
            this.val$buffer = byteBuffer;
            this.val$buffer1 = javaI420BufferArr;
            this.val$width = i;
            this.val$height = i2;
            this.val$dataY = byteBuffer2;
            this.val$dataU = byteBuffer3;
            this.val$strideUV = i3;
            this.val$dataV = byteBuffer4;
            this.val$captureMs = j;
            this.val$colorFormat = i4;
            this.val$timestamp_us = j2;
        }
    }

    /* renamed from: com.ss.avframework.capture.video.ExternalVideoCapturer$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ long val$captureMs;
        public final /* synthetic */ Bundle val$extraInfo;
        public final /* synthetic */ int val$height;
        public final /* synthetic */ boolean val$isOes;
        public final /* synthetic */ Matrix val$matrix;
        public final /* synthetic */ int[] val$ret;
        public final /* synthetic */ TextureBufferImpl.ToI420Interface val$self;
        public final /* synthetic */ int val$tex;
        public final /* synthetic */ long val$timestamp_us;
        public final /* synthetic */ int val$width;

        @Override // java.lang.Runnable
        public void run() {
            RoiInfo roiInfo;
            VideoFrame.TextureBuffer.Type type;
            ExternalVideoCapturer externalVideoCapturer = ExternalVideoCapturer.this;
            if (externalVideoCapturer.mStatus != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mStatus ");
                sb.append(ExternalVideoCapturer.this.mStatus);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ExternalVideoCapturer drop frame: ");
                sb2.append(strRelease);
                AVLog.logToIODevice2(5, "ExternalVideoCapturer", StringBuilderCache.release(sb2), (Throwable) null, 7, 10000);
                this.val$ret[0] = -1;
                return;
            }
            if (!externalVideoCapturer.mBufferAlreadyReturn && ExternalVideoCapturer.this.mSigBufferMode) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("!mBufferAlreadyReturn ");
                sb3.append(!ExternalVideoCapturer.this.mBufferAlreadyReturn);
                sb3.append(", mSigBufferMode ");
                sb3.append(ExternalVideoCapturer.this.mSigBufferMode);
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ExternalVideoCapturer drop frame: ");
                sb4.append(strRelease2);
                AVLog.logToIODevice2(5, "ExternalVideoCapturer", StringBuilderCache.release(sb4), (Throwable) null, 8, 10000);
                this.val$ret[0] = -2;
                return;
            }
            Bundle bundle = this.val$extraInfo;
            if (bundle != null) {
                roiInfo = new RoiInfo(((Integer) bundle.get("roi_center_pos_x")).intValue(), ((Integer) this.val$extraInfo.get("roi_center_pos_y")).intValue(), ((Integer) this.val$extraInfo.get("roi_width")).intValue(), ((Integer) this.val$extraInfo.get("roi_height")).intValue(), ((Float) this.val$extraInfo.get("roi_yaw")).floatValue(), ((Float) this.val$extraInfo.get("roi_pitch")).floatValue(), ((Float) this.val$extraInfo.get("roi_roll")).floatValue());
            } else {
                roiInfo = null;
            }
            if (this.val$isOes) {
                type = VideoFrame.TextureBuffer.Type.OES;
            } else {
                type = VideoFrame.TextureBuffer.Type.RGB;
            }
            TextureBufferImpl textureBufferImpl = new TextureBufferImpl(this.val$width, this.val$height, type, this.val$tex, this.val$matrix, this.val$self, new Runnable() { // from class: com.ss.avframework.capture.video.ExternalVideoCapturer.4.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ExternalVideoCapturer.this.mHandler.post(new Runnable() { // from class: com.ss.avframework.capture.video.ExternalVideoCapturer.4.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            ExternalVideoCapturer.this.returnTexture();
                        }
                    });
                }
            });
            textureBufferImpl.updateCaptureMs(this.val$captureMs);
            textureBufferImpl.setROIInfo(roiInfo);
            ExternalVideoCapturer.this.mBufferAlreadyReturn = false;
            this.val$ret[0] = ExternalVideoCapturer.this.onFrame(textureBufferImpl, this.val$width, this.val$height, 0, this.val$timestamp_us);
            textureBufferImpl.release();
        }

        public AnonymousClass4(int[] iArr, Bundle bundle, boolean z, int i, int i2, int i3, Matrix matrix, TextureBufferImpl.ToI420Interface toI420Interface, long j, long j2) {
            this.val$ret = iArr;
            this.val$extraInfo = bundle;
            this.val$isOes = z;
            this.val$width = i;
            this.val$height = i2;
            this.val$tex = i3;
            this.val$matrix = matrix;
            this.val$self = toI420Interface;
            this.val$captureMs = j;
            this.val$timestamp_us = j2;
        }
    }

    /* renamed from: com.ss.avframework.capture.video.ExternalVideoCapturer$5, reason: invalid class name */
    public class AnonymousClass5 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Map val$cameraInfo;
        public final /* synthetic */ long val$captureMs;
        public final /* synthetic */ Bundle val$extraInfo;
        public final /* synthetic */ int val$height;
        public final /* synthetic */ boolean val$isOes;
        public final /* synthetic */ int[] val$ret;
        public final /* synthetic */ int val$rotation;
        public final /* synthetic */ TextureBufferImpl.ToI420Interface val$self;
        public final /* synthetic */ int val$tex;
        public final /* synthetic */ float[] val$texMatrix;
        public final /* synthetic */ long val$timestamp_us;
        public final /* synthetic */ int val$width;

        @Override // java.lang.Runnable
        public void run() {
            Matrix matrixConvertMatrixToAndroidGraphicsMatrix;
            int i;
            float f;
            VideoFrame.TextureBuffer.Type type;
            ExternalVideoCapturer externalVideoCapturer = ExternalVideoCapturer.this;
            if (externalVideoCapturer.mStatus != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mStatus ");
                sb.append(ExternalVideoCapturer.this.mStatus);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ExternalVideoCapturer drop frame: ");
                sb2.append(strRelease);
                AVLog.logToIODevice2(5, "ExternalVideoCapturer", StringBuilderCache.release(sb2), (Throwable) null, 9, 10000);
                this.val$ret[0] = -1;
                return;
            }
            if (!externalVideoCapturer.mBufferAlreadyReturn && ExternalVideoCapturer.this.mSigBufferMode) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("!mBufferAlreadyReturn ");
                sb3.append(!ExternalVideoCapturer.this.mBufferAlreadyReturn);
                sb3.append(", mSigBufferMode ");
                sb3.append(ExternalVideoCapturer.this.mSigBufferMode);
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ExternalVideoCapturer drop frame: ");
                sb4.append(strRelease2);
                AVLog.logToIODevice2(5, "ExternalVideoCapturer", StringBuilderCache.release(sb4), (Throwable) null, 0, 10000);
                this.val$ret[0] = -2;
                return;
            }
            float[] fArr = this.val$texMatrix;
            RoiInfo roiInfo = null;
            if (fArr != null) {
                matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
            } else {
                matrixConvertMatrixToAndroidGraphicsMatrix = null;
            }
            int i2 = this.val$rotation;
            Matrix matrix = new Matrix();
            matrix.reset();
            int i3 = this.val$width;
            int i4 = this.val$height;
            if (i2 % 180 != 0) {
                i = i4;
            } else {
                i = i3;
                i3 = i4;
            }
            matrix.preTranslate(0.5f, 0.5f);
            matrix.preRotate(-i2);
            ExternalVideoCapturer externalVideoCapturer2 = ExternalVideoCapturer.this;
            float f2 = -1.0f;
            if (externalVideoCapturer2.mHorizontalMirror) {
                f = -1.0f;
            } else {
                f = 1.0f;
            }
            if (!externalVideoCapturer2.mVerticalMirror) {
                f2 = 1.0f;
            }
            matrix.preScale(f, f2);
            matrix.preTranslate(-0.5f, -0.5f);
            if (matrixConvertMatrixToAndroidGraphicsMatrix != null) {
                matrix.preConcat(matrixConvertMatrixToAndroidGraphicsMatrix);
            }
            Bundle bundle = this.val$extraInfo;
            if (bundle != null) {
                roiInfo = new RoiInfo(bundle.getInt("roi_center_pos_x"), this.val$extraInfo.getInt("roi_center_pos_y"), this.val$extraInfo.getInt("roi_width"), this.val$extraInfo.getInt("roi_height"), this.val$extraInfo.getFloat("roi_yaw"), this.val$extraInfo.getFloat("roi_pitch"), this.val$extraInfo.getFloat("roi_roll"));
            }
            if (this.val$isOes) {
                type = VideoFrame.TextureBuffer.Type.OES;
            } else {
                type = VideoFrame.TextureBuffer.Type.RGB;
            }
            TextureBufferImpl textureBufferImpl = new TextureBufferImpl(i, i3, type, this.val$tex, matrix, this.val$self, new Runnable() { // from class: com.ss.avframework.capture.video.ExternalVideoCapturer.5.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ExternalVideoCapturer.this.mHandler.post(new Runnable() { // from class: com.ss.avframework.capture.video.ExternalVideoCapturer.5.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            ExternalVideoCapturer.this.returnTexture();
                        }
                    });
                }
            });
            textureBufferImpl.setROIInfo(roiInfo);
            textureBufferImpl.updateCaptureMs(this.val$captureMs);
            textureBufferImpl.setCameraInfo(this.val$cameraInfo);
            ExternalVideoCapturer.this.mBufferAlreadyReturn = false;
            this.val$ret[0] = ExternalVideoCapturer.this.onFrame(textureBufferImpl, i, i3, 0, this.val$timestamp_us);
            textureBufferImpl.release();
        }

        public AnonymousClass5(int[] iArr, float[] fArr, int i, int i2, int i3, Bundle bundle, boolean z, int i4, TextureBufferImpl.ToI420Interface toI420Interface, long j, Map map, long j2) {
            this.val$ret = iArr;
            this.val$texMatrix = fArr;
            this.val$rotation = i;
            this.val$width = i2;
            this.val$height = i3;
            this.val$extraInfo = bundle;
            this.val$isOes = z;
            this.val$tex = i4;
            this.val$self = toI420Interface;
            this.val$captureMs = j;
            this.val$cameraInfo = map;
            this.val$timestamp_us = j2;
        }
    }

    public void enableSigalMode(boolean z) {
        this.mSigBufferMode = z;
    }

    public boolean isMirror(boolean z) {
        if (z) {
            return this.mHorizontalMirror;
        }
        return this.mVerticalMirror;
    }

    @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
    public VideoFrame.I420Buffer toI420(final VideoFrame.TextureBuffer textureBuffer) {
        if (this.mStatus != 1) {
            return GetBlackFrameBuffer(textureBuffer.getWidth(), textureBuffer.getHeight());
        }
        final VideoFrame.I420Buffer[] i420BufferArr = {null};
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.capture.video.ExternalVideoCapturer.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ExternalVideoCapturer externalVideoCapturer = ExternalVideoCapturer.this;
                if (externalVideoCapturer.mStatus != 1) {
                    i420BufferArr[0] = externalVideoCapturer.GetBlackFrameBuffer(textureBuffer.getWidth(), textureBuffer.getHeight());
                    return;
                }
                if (externalVideoCapturer.mYuvConverter == null) {
                    externalVideoCapturer.mYuvConverter = new YuvConverter();
                }
                i420BufferArr[0] = ExternalVideoCapturer.this.mYuvConverter.convert(textureBuffer);
            }
        });
        return i420BufferArr[0];
    }

    public void enableMirror(boolean z, boolean z2) {
        if (z2) {
            this.mHorizontalMirror = z;
        } else {
            this.mVerticalMirror = z;
        }
    }

    public ExternalVideoCapturer(VideoCapturer.VideoCapturerObserver videoCapturerObserver, Handler handler) {
        this.mVideoCapturerObserver = videoCapturerObserver;
        this.mHandler = handler;
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public void start(int i, int i2, int i3) {
        this.mOutHeight = i2;
        this.mOutWidth = i;
        this.mFps = i3;
        this.mStatus = 1;
        VideoCapturer.VideoCapturerObserver videoCapturerObserver = this.mVideoCapturerObserver;
        if (videoCapturerObserver != null) {
            videoCapturerObserver.onVideoCaptureStarted();
        }
    }

    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2) {
        int i4 = (i + 1) / 2;
        int i5 = i * i2;
        int i6 = ((i2 + 1) / 2) * i4;
        int i7 = i5 + i6;
        byteBuffer.position(0);
        byteBuffer.limit(i5);
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBuffer.position(i5);
        byteBuffer.limit(i7);
        ByteBuffer byteBufferSlice2 = byteBuffer.slice();
        byteBuffer.position(i7);
        byteBuffer.limit(i7 + i6);
        ByteBuffer byteBufferSlice3 = byteBuffer.slice();
        blockingWaitBufferReturn("Push ByteBuffer");
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new AnonymousClass3(new int[]{0}, byteBuffer, new JavaI420Buffer[]{null}, i, i2, byteBufferSlice, byteBufferSlice2, i4, byteBufferSlice3, j2, i3, j));
        return 0;
    }

    public int pushVideoFrame(int i, boolean z, int i2, int i3, Matrix matrix, long j, Bundle bundle, long j2) {
        int[] iArr = {0};
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new AnonymousClass4(iArr, bundle, z, i2, i3, i, matrix, this, j2, j));
        return iArr[0];
    }

    public int pushVideoFrame(final ByteBuffer byteBuffer, final ByteBuffer byteBuffer2, final ByteBuffer byteBuffer3, final int i, final int i2, final int i3, final long j, long j2) {
        final int[] iArr = {0};
        blockingWaitBufferReturn("Push ByteBuffer");
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.capture.video.ExternalVideoCapturer.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ExternalVideoCapturer externalVideoCapturer = ExternalVideoCapturer.this;
                if (externalVideoCapturer.mStatus != 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mStatus ");
                    sb.append(ExternalVideoCapturer.this.mStatus);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ExternalVideoCapturer drop frame: ");
                    sb2.append(strRelease);
                    AVLog.logToIODevice2(5, "ExternalVideoCapturer", StringBuilderCache.release(sb2), (Throwable) null, 1, 10000);
                    iArr[0] = -1;
                    return;
                }
                if (!externalVideoCapturer.mBufferAlreadyReturn && ExternalVideoCapturer.this.mSigBufferMode) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("!mBufferAlreadyReturn ");
                    sb3.append(!ExternalVideoCapturer.this.mBufferAlreadyReturn);
                    sb3.append(", mSigBufferMode ");
                    sb3.append(ExternalVideoCapturer.this.mSigBufferMode);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ExternalVideoCapturer drop frame: ");
                    sb4.append(strRelease2);
                    AVLog.logToIODevice2(5, "ExternalVideoCapturer", StringBuilderCache.release(sb4), (Throwable) null, 2, 10000);
                    iArr[0] = -2;
                    return;
                }
                ExternalVideoCapturer externalVideoCapturer2 = ExternalVideoCapturer.this;
                if (externalVideoCapturer2.mLoadYUVHelper == null) {
                    externalVideoCapturer2.mLoadYUVHelper = new LoadYUVHelper(i, i2);
                }
                if (ExternalVideoCapturer.this.mLoadYUVHelper.loadYuvAndDraw(byteBuffer, byteBuffer2, byteBuffer3, i, i2)) {
                    int textureId = ExternalVideoCapturer.this.mLoadYUVHelper.getTextureId();
                    if (textureId > 0) {
                        ExternalVideoCapturer.this.pushVideoFrame(textureId, false, i, i2, i3, RendererCommon.identityMatrix(), j, null, TimeUtils.currentTimeMs(), null);
                        return;
                    }
                    return;
                }
                AVLog.logToIODevice2(5, "ExternalVideoCapturer", "loadYuvAndDraw fail ", (Throwable) null, 3, 10000);
            }
        });
        return -1;
    }

    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle, long j2, Map<String, Object> map) {
        int[] iArr = {0};
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new AnonymousClass5(iArr, fArr, i4, i2, i3, bundle, z, i, this, j2, map, j));
        return iArr[0];
    }
}
