package com.ss.avframework.mixer;

import android.graphics.Matrix;
import android.util.AndroidRuntimeException;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.velivepusher.app.LiveCoreApp;
import com.ss.avframework.buffer.JavaI420Buffer;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.opengl.YuvConverter;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.MatrixUtil;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class VideoMixer extends NativeMixer implements TextureBufferImpl.ToI420Interface {
    public static int TEXTURE_TYPE_2D = 1;
    public static int TEXTURE_TYPE_OES = 2;
    public static int TEXTURE_TYPE_UNKNOWN = 0;
    public static int TEXTURE_TYPE_YUV = 3;
    public static final AtomicInteger gGlEnvRef = new AtomicInteger(0);
    public static boolean mNewMixer;
    public boolean mHaveNativeObj;
    public final long mWeakNativeThis;
    public YuvConverter mYuvConverter;

    private native void nativeAddVideoSink(VideoSink videoSink);

    private native void nativeCreate(boolean z, long j, String str);

    public static native void nativeFixVideoMixerCrash(int i);

    private native void nativeRemoveAllVideoSink();

    private native void nativeRemoveVideoSink(VideoSink videoSink);

    private native void nativeReportLayersInfo();

    private native void nativeSetLayerName(int i, String str);

    private native VideoMixerTexture nativeUploadI420ImageToTexture(long j, int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, int i6);

    private native void nativeVideoMixerRelease(long j);

    @Override // com.ss.avframework.mixer.Mixer
    public boolean isAudioMixer() {
        return false;
    }

    public native int nativeMixFrame(boolean z, int i, VideoFrame videoFrame);

    public native int nativeMixFrameTex(boolean z, int i, int i2, int i3, int i4, int i5, int[] iArr, float[] fArr);

    public static class VideoMixerDescription {
        public float alpha;
        public float bottom;
        public long flags;
        public float left;
        public float right;
        public float top;
        public int zOrder;

        public float getAlpha() {
            return this.alpha;
        }

        public float getBottom() {
            return this.bottom;
        }

        public long getFlags() {
            return this.flags;
        }

        public float getLeft() {
            return this.left;
        }

        public float getRight() {
            return this.right;
        }

        public float getTop() {
            return this.top;
        }

        public int getzOrder() {
            return this.zOrder;
        }

        public static VideoMixerDescription builder() {
            return new VideoMixerDescription();
        }

        public static VideoMixerDescription CENTER() {
            return new VideoMixerDescription(0.25f, 0.25f, 0.75f, 0.75f, 0, 1L);
        }

        public static VideoMixerDescription FILL() {
            return new VideoMixerDescription(0.0f, 0.0f, 1.0f, 1.0f, 0, 1L);
        }

        public static VideoMixerDescription INVISIABLE() {
            return new VideoMixerDescription(1.0f, 1.0f, 1.1f, 1.1f, 0, 1L);
        }

        public static VideoMixerDescription LEFT_DOWN() {
            return new VideoMixerDescription(0.0f, 0.5f, 0.5f, 1.0f, 0, 1L);
        }

        public static VideoMixerDescription LEFT_HALF() {
            return new VideoMixerDescription(0.0f, 0.0f, 0.5f, 1.0f, 0, 1L);
        }

        public static VideoMixerDescription LEFT_UP() {
            return new VideoMixerDescription(0.0f, 0.0f, 0.5f, 0.5f, 0, 1L);
        }

        public static VideoMixerDescription RIGHT_DOWN() {
            return new VideoMixerDescription(0.5f, 0.5f, 1.0f, 1.0f, 0, 1L);
        }

        public static VideoMixerDescription RIGHT_HALF() {
            return new VideoMixerDescription(0.5f, 0.0f, 1.0f, 1.0f, 0, 1L);
        }

        public static VideoMixerDescription RIGHT_UP() {
            return new VideoMixerDescription(0.5f, 0.0f, 1.0f, 0.5f, 0, 1L);
        }

        public int getMode() {
            if ((this.flags & 1) != 0) {
                return 1;
            }
            return 2;
        }

        public boolean isEnableAlphaMode() {
            if ((this.flags & 16) > 0) {
                return true;
            }
            return false;
        }

        public boolean isVisible() {
            if ((this.flags & 8) == 0) {
                return true;
            }
            return false;
        }

        public VideoMixerDescription() {
            this.alpha = -1.0f;
            this.flags = 1L;
            this.right = 1.0f;
            this.bottom = 1.0f;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoDescription(this:");
            sb.append(super.toString());
            sb.append(",l:");
            sb.append(this.left);
            sb.append(",r:");
            sb.append(this.right);
            sb.append(",t:");
            sb.append(this.top);
            sb.append(",b:");
            sb.append(this.bottom);
            sb.append(",z:");
            sb.append(this.zOrder);
            sb.append(",α:");
            sb.append(this.alpha);
            sb.append(",f:");
            sb.append(this.flags);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        public VideoMixerDescription setAlpha(float f) {
            this.alpha = f;
            return this;
        }

        public VideoMixerDescription setBottom(float f) {
            this.bottom = f;
            return this;
        }

        public VideoMixerDescription setLeft(float f) {
            this.left = f;
            return this;
        }

        public VideoMixerDescription setRight(float f) {
            this.right = f;
            return this;
        }

        public VideoMixerDescription setTop(float f) {
            this.top = f;
            return this;
        }

        public VideoMixerDescription setzOrder(int i) {
            this.zOrder = i;
            return this;
        }

        public void copy(VideoMixerDescription videoMixerDescription) {
            this.left = videoMixerDescription.left;
            this.right = videoMixerDescription.right;
            this.top = videoMixerDescription.top;
            this.bottom = videoMixerDescription.bottom;
            this.zOrder = videoMixerDescription.zOrder;
            this.alpha = videoMixerDescription.alpha;
            this.flags = videoMixerDescription.flags;
        }

        public boolean isMirror(boolean z) {
            long j = this.flags;
            if (z) {
                if ((j & 2) != 0) {
                    return true;
                }
                return false;
            }
            if ((j & 4) != 0) {
                return true;
            }
            return false;
        }

        public void setAutoFillOnFit(boolean z) {
            if (z) {
                this.flags |= 32;
            } else {
                this.flags &= -33;
            }
        }

        public VideoMixerDescription setEnableAlphaMode(boolean z) {
            if (!z) {
                this.flags &= -17;
                return this;
            }
            this.flags |= 16;
            return this;
        }

        public VideoMixerDescription setMode(int i) {
            if (i != 1) {
                if (i == 2) {
                    this.flags &= -2;
                }
                return this;
            }
            this.flags |= 1;
            return this;
        }

        public VideoMixerDescription setVisibility(boolean z) {
            if (z) {
                this.flags &= -9;
                return this;
            }
            this.flags |= 8;
            return this;
        }

        public VideoMixerDescription setMirror(boolean z, boolean z2) {
            if (z) {
                if (z2) {
                    this.flags |= 2;
                    return this;
                }
                this.flags &= -3;
                return this;
            }
            if (z2) {
                this.flags |= 4;
                return this;
            }
            this.flags &= -5;
            return this;
        }

        public VideoMixerDescription(float f, float f2, float f3, float f4, int i, long j) {
            this.alpha = -1.0f;
            this.left = f;
            this.top = f2;
            this.right = f3;
            this.bottom = f4;
            this.zOrder = i;
            this.flags = j;
        }
    }

    public static class VideoMixerTexture {
        public int colorRange;
        public int height;
        public int rotation;
        public float[] texMatrix;
        public int[] textures;
        public int type;
        public int width;

        public VideoMixerTexture() {
        }

        public int getColorRange() {
            return this.colorRange;
        }

        public int getHeight() {
            return this.height;
        }

        public int getRotation() {
            return this.rotation;
        }

        public float[] getTexMatrix() {
            return this.texMatrix;
        }

        public int[] getTextures() {
            return this.textures;
        }

        public int getType() {
            return this.type;
        }

        public int getWidth() {
            return this.width;
        }

        public VideoMixerTexture(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
            this.textures = iArr;
            this.width = i;
            this.height = i2;
            this.rotation = i3;
            this.type = i4;
            this.colorRange = i5;
            if (i3 != 0) {
                Matrix matrixObtainMatrix = MatrixUtil.obtainMatrix(false);
                matrixObtainMatrix.reset();
                if (i3 % 180 != 0) {
                    this.width = i2;
                    this.height = i;
                }
                matrixObtainMatrix.preTranslate(0.5f, 0.5f);
                matrixObtainMatrix.preRotate(-i3);
                matrixObtainMatrix.preTranslate(-0.5f, -0.5f);
                if (fArr != null) {
                    matrixObtainMatrix.preConcat(RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr));
                }
                this.texMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrixObtainMatrix);
                return;
            }
            this.texMatrix = fArr == null ? RendererCommon.identityMatrix() : fArr;
        }
    }

    private boolean isHaveNativeObj() {
        return this.mHaveNativeObj;
    }

    public void removeAllVideoSink() {
        nativeRemoveAllVideoSink();
    }

    public void reportLayersInfo() {
        nativeReportLayersInfo();
    }

    public VideoMixer() {
        this(mNewMixer);
    }

    public static class CropRegion {
        public float bottom;
        public float left;
        public float right;
        public float top;

        public CropRegion() {
            this.top = 0.0f;
            this.left = 0.0f;
            this.bottom = 1.0f;
            this.right = 1.0f;
        }

        public String toString() {
            return String.format("CropRegion:[l:%f, t:%f, r:%f, b:%f]", Float.valueOf(this.left), Float.valueOf(this.top), Float.valueOf(this.right), Float.valueOf(this.bottom));
        }

        public CropRegion(float f, float f2, float f3, float f4) {
            this.left = f;
            this.top = f2;
            this.right = f3;
            this.bottom = f4;
        }
    }

    public int createTrack() {
        return super.nativeCreateTrack(VideoMixerDescription.builder());
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        if (this.mHaveNativeObj) {
            super.release();
        } else {
            long j = this.mNativeObj;
            if (j != 0) {
                nativeVideoMixerRelease(j);
            }
        }
        this.mNativeObj = 0L;
    }

    public static void addGLEnvRef() {
        AtomicInteger atomicInteger = gGlEnvRef;
        synchronized (atomicInteger) {
            int andIncrement = atomicInteger.getAndIncrement();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addGLEnvRef ");
            sb.append(andIncrement);
            AVLog.ioe("VideoMixer", StringBuilderCache.release(sb));
        }
    }

    public static void decGLEnvRef() {
        AtomicInteger atomicInteger = gGlEnvRef;
        synchronized (atomicInteger) {
            int iDecrementAndGet = atomicInteger.decrementAndGet();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decGLEnvRef ");
            sb.append(iDecrementAndGet);
            AVLog.ioe("VideoMixer", StringBuilderCache.release(sb));
            if (iDecrementAndGet != 0) {
                if (iDecrementAndGet < 0) {
                    atomicInteger.set(0);
                }
            } else {
                AVLog.ioe("VideoMixer", "nativeRefreshGLEnv finished");
            }
        }
    }

    public static void setUsingNewMixer(boolean z) {
        mNewMixer = z;
    }

    public void addVideoSink(VideoSink videoSink) {
        if (videoSink != null) {
            nativeAddVideoSink(videoSink);
        }
    }

    public int createTrack(VideoMixerDescription videoMixerDescription) {
        return super.nativeCreateTrack(videoMixerDescription);
    }

    public VideoMixerDescription getDescription(int i) {
        return (VideoMixerDescription) super.nativeGetDescription(i);
    }

    public void removeVideoSink(VideoSink videoSink) {
        if (videoSink != null) {
            nativeRemoveVideoSink(videoSink);
        }
    }

    public VideoMixer(long j) {
        LiveCoreApp.init();
        this.mHaveNativeObj = false;
        setNativeObj(j);
        this.mWeakNativeThis = j;
    }

    public VideoMixer(boolean z) {
        LiveCoreApp.init();
        this.mHaveNativeObj = true;
        nativeCreate(z, GLThreadManager.getNativeEGLContext(), Log.getStackTraceString(new Throwable()));
        this.mWeakNativeThis = this.mNativeObj;
    }

    @Override // com.ss.avframework.mixer.Mixer
    public boolean isEnable(int i) {
        VideoMixerDescription description = getDescription(i);
        if (description == null || (description.flags & 8) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
    public VideoFrame.I420Buffer toI420(VideoFrame.TextureBuffer textureBuffer) {
        if (this.mYuvConverter == null) {
            this.mYuvConverter = new YuvConverter();
        }
        return this.mYuvConverter.convert(textureBuffer);
    }

    public VideoMixerTexture getVideoMixerTexture(VideoFrame videoFrame) {
        int i;
        VideoFrame.Buffer buffer = videoFrame.getBuffer();
        VideoMixerTexture videoMixerTexture = new VideoMixerTexture();
        if (buffer instanceof VideoFrame.TextureBuffer) {
            VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
            if (textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
                i = TEXTURE_TYPE_OES;
            } else {
                i = TEXTURE_TYPE_2D;
            }
            videoMixerTexture.type = i;
            videoMixerTexture.width = buffer.getWidth();
            videoMixerTexture.height = buffer.getHeight();
            videoMixerTexture.rotation = videoFrame.getRotation();
            videoMixerTexture.texMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(textureBuffer.getTransformMatrix());
            videoMixerTexture.textures = new int[]{textureBuffer.getTextureId()};
            return videoMixerTexture;
        }
        if (buffer instanceof JavaI420Buffer) {
            JavaI420Buffer javaI420Buffer = (JavaI420Buffer) buffer;
            VideoMixerTexture videoMixerTextureNativeUploadI420ImageToTexture = nativeUploadI420ImageToTexture(this.mWeakNativeThis, javaI420Buffer.getWidth(), javaI420Buffer.getHeight(), javaI420Buffer.getDataY(), javaI420Buffer.getStrideY(), javaI420Buffer.getDataU(), javaI420Buffer.getStrideU(), javaI420Buffer.getDataV(), javaI420Buffer.getStrideV(), javaI420Buffer.getColorRange());
            if (videoMixerTextureNativeUploadI420ImageToTexture != null) {
                videoMixerTextureNativeUploadI420ImageToTexture.texMatrix = RendererCommon.multiplyMatrices(videoMixerTextureNativeUploadI420ImageToTexture.texMatrix, RendererCommon.verticalFlipMatrix());
            }
            return videoMixerTextureNativeUploadI420ImageToTexture;
        }
        throw new AndroidRuntimeException("No implement.");
    }

    public void setLayerName(int i, String str) {
        nativeSetLayerName(i, str);
    }

    public void updateDescription(int i, VideoMixerDescription videoMixerDescription) {
        super.nativeUpdateDescription(i, videoMixerDescription);
    }

    public int mixFrame(int i, VideoFrame videoFrame) {
        return nativeMixFrame(this.mHaveNativeObj, i, videoFrame);
    }

    @Override // com.ss.avframework.mixer.Mixer
    public void setEnable(int i, boolean z) {
        VideoMixerDescription description = getDescription(i);
        if (description != null) {
            if (z) {
                description.flags &= -9;
            } else {
                description.flags |= 8;
            }
            updateDescription(i, description);
        }
    }

    public int mixFrame(int i, VideoMixerTexture videoMixerTexture) {
        int i2 = videoMixerTexture.rotation;
        if (i2 != 0) {
            videoMixerTexture = new VideoMixerTexture(videoMixerTexture.width, videoMixerTexture.height, i2, videoMixerTexture.type, videoMixerTexture.textures, videoMixerTexture.texMatrix, 0);
        }
        return nativeMixFrameTex(this.mHaveNativeObj, i, videoMixerTexture.width, videoMixerTexture.height, videoMixerTexture.rotation, videoMixerTexture.type, videoMixerTexture.textures, videoMixerTexture.texMatrix);
    }
}
