package com.ss.texturerender.producer;

import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.IFrameAvailableListener;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.EffectTextureManager;

/* loaded from: classes30.dex */
public class ImageReaderProducer implements IFrameProducer, ImageReader.OnImageAvailableListener {
    public static final float[] MatrixFlipV = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};
    public final String TAG = TextureRenderLog.getLogTag(this);
    public volatile Image mCurImage;
    public EffectTexture mEffectTexture;
    public IFrameAvailableListener mFrameAvailableListener;
    public ImageReader mImageReader;
    public volatile boolean mIsRelease;
    public volatile int mStatus;
    public int mTexType;

    @Override // com.ss.texturerender.producer.IFrameProducer
    public int getProducerType() {
        return 2;
    }

    @Override // com.ss.texturerender.producer.IFrameProducer
    public void updateImage() {
    }

    @Override // com.ss.texturerender.producer.IFrameProducer
    public void updateTexDimension(int i, int i2) {
    }

    @Override // com.ss.texturerender.producer.IFrameProducer
    public void releaseOffScreenSurface() {
        release();
    }

    @Override // com.ss.texturerender.producer.IFrameProducer
    public long getTimestamp() {
        if (this.mCurImage != null) {
            try {
                return this.mCurImage.getTimestamp();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.pro16.ImageReaderProducer", "gtim3", "java/lang/Exception", ProfileManager.VERSION);
                return 0L;
            }
        }
        return 0L;
    }

    @Override // com.ss.texturerender.producer.IFrameProducer
    public void release() {
        this.mIsRelease = true;
        this.mImageReader = null;
        this.mFrameAvailableListener = null;
        this.mEffectTexture = null;
        if (this.mCurImage != null) {
            try {
                this.mCurImage.close();
                this.mCurImage = null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.pro16.ImageReaderProducer", "rel", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    private void _updateImage() {
        Image imageAcquireNextImage;
        ImageReader imageReader = this.mImageReader;
        if (imageReader == null) {
            return;
        }
        try {
            imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage != null) {
                try {
                    if (this.mCurImage != null) {
                        this.mCurImage.close();
                        this.mCurImage = null;
                    }
                    if (!this.mIsRelease && this.mStatus != 1) {
                        this.mCurImage = imageAcquireNextImage;
                    } else {
                        imageAcquireNextImage.close();
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.texturerender.pro16.ImageReaderProducer", "_updateImage", "java/lang/Exception", ProfileManager.VERSION);
                    TextureRenderLog.e(this.mTexType, this.TAG, e.toString());
                    if (imageAcquireNextImage != null) {
                        imageAcquireNextImage.close();
                    }
                }
            }
        } catch (Exception e2) {
            e = e2;
            imageAcquireNextImage = null;
        }
    }

    @Override // com.ss.texturerender.producer.IFrameProducer
    public EffectTexture getEffectTexture() {
        if (this.mImageReader != null && !this.mIsRelease) {
            if (this.mCurImage == null) {
                _updateImage();
            }
            if (this.mCurImage != null) {
                try {
                    HardwareBuffer hardwareBuffer = this.mCurImage.getHardwareBuffer();
                    if (hardwareBuffer != null) {
                        this.mEffectTexture = new EffectTexture((EffectTextureManager) null, hardwareBuffer, this.mCurImage.getWidth(), this.mCurImage.getHeight(), hardwareBuffer.getFormat(), 2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.texturerender.pro16.ImageReaderProducer", "getEffectTexture", "java/lang/Exception", ProfileManager.VERSION);
                    int i = this.mTexType;
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getEffectTexture,e:");
                    sb.append(e.toString());
                    TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
                }
            }
            return this.mEffectTexture;
        }
        return null;
    }

    public ImageReaderProducer(int i) {
        this.mTexType = i;
    }

    @Override // com.ss.texturerender.producer.IFrameProducer
    public void getTransformMatrix(float[] fArr) {
        int i = 0;
        do {
            fArr[i] = MatrixFlipV[i];
            i++;
        } while (i < 16);
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) {
        if (this.mStatus == 1) {
            return;
        }
        this.mImageReader = imageReader;
        _updateImage();
        IFrameAvailableListener iFrameAvailableListener = this.mFrameAvailableListener;
        if (iFrameAvailableListener != null) {
            iFrameAvailableListener.onFrameAvailable();
        }
    }

    @Override // com.ss.texturerender.producer.IFrameProducer
    public void setOnFrameAvailableListener(IFrameAvailableListener iFrameAvailableListener, Handler handler) {
        this.mFrameAvailableListener = iFrameAvailableListener;
    }

    public void setIntOption(int i, int i2) {
        if (i == 1) {
            this.mStatus = i2;
            int i3 = this.mTexType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set status:");
            sb.append(this.mStatus);
            sb.append("image:");
            sb.append(this.mCurImage);
            TextureRenderLog.d(i3, str, StringBuilderCache.release(sb));
            if (i2 == 1 && this.mCurImage != null) {
                this.mCurImage.close();
                this.mCurImage = null;
            }
        }
    }
}
