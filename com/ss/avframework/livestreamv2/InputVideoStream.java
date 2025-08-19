package com.ss.avframework.livestreamv2;

import X.C0OZY;
import X.C625990OaA;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.capture.video.ExternalVideoCapturer;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.VideoTrack;
import com.ss.avframework.livestreamv2.utils.MathUtils;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.VideoFrameStatics;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class InputVideoStream implements IInputVideoStream, VideoCapturer.VideoCapturerObserver {
    public C625990OaA mCaptureMonitor;
    public TEBundle mConfig;
    public VideoMixer.CropRegion mCropRegion;
    public final ExternalVideoCapturer mExternalVideoCapturer;
    public int mFps;
    public Handler mHandler;
    public int mHeight;
    public Observer mObserver;
    public final boolean mUnReleaseInInputStream;
    public final VideoFrameStatics mVideoFrameStatics;
    public VideoMixer.VideoMixerDescription mVideoMixerDescription;
    public VideoTrack mVideoTrack;
    public int mWidth;
    public final Object mCropRegionFence = new Object();
    public boolean mCropRegionChange = false;
    public int mCurrentFrameHeight = 0;
    public int mCurrentFrameWidth = 0;
    public int mCurrentFrameRotation = 0;
    public final int Format_Unknown = 0;
    public final int Format_Texture = 1;
    public final int Format_Yuv = 2;
    public int mLastInputFormat = 0;
    public boolean mDisableDropFrame = false;
    public boolean mNeedAdaptOutputFormat = false;
    public final Object mConfigFence = new Object();

    public interface Observer {
        void onMixerDescriptionChange(InputVideoStream inputVideoStream, VideoMixer.VideoMixerDescription videoMixerDescription);

        void releaseInputStream(InputVideoStream inputVideoStream);
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public VideoMixer.CropRegion getMixerCropRegion() {
        return null;
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureError(int i, Exception exc) {
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureInfo(int i, int i2, int i3, String str) {
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int fps() {
        return this.mFps;
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int getHeight() {
        return this.mHeight;
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public VideoMixer.VideoMixerDescription getMixerDescription() {
        return this.mVideoMixerDescription;
    }

    public VideoTrack getVideoTrack() {
        return this.mVideoTrack;
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int getWidth() {
        return this.mWidth;
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int getRealFps() {
        return (int) this.mVideoFrameStatics.getRealRatePerSecond();
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public String name() {
        return this.mVideoTrack.id();
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int stop() {
        AVLog.iow("InputVideoStream", "InputVideoStream: stop.");
        this.mExternalVideoCapturer.stop();
        return 0;
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureStarted() {
        C625990OaA c625990OaA = this.mCaptureMonitor;
        if (c625990OaA != null) {
            String strName = name();
            Handler handler = c625990OaA.LIZIZ;
            if (handler != null) {
                handler.post(new C0OZY(c625990OaA, true, strName));
            }
        }
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureStopped() {
        C625990OaA c625990OaA = this.mCaptureMonitor;
        if (c625990OaA != null) {
            String strName = name();
            Handler handler = c625990OaA.LIZIZ;
            if (handler != null) {
                handler.post(new C0OZY(c625990OaA, false, strName));
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public synchronized void release() {
        Observer observer = this.mObserver;
        if (observer != null) {
            observer.releaseInputStream(this);
        }
        TEBundle tEBundle = this.mConfig;
        if (tEBundle != null) {
            tEBundle.release();
            this.mConfig = null;
        }
        this.mExternalVideoCapturer.release();
        VideoTrack videoTrack = this.mVideoTrack;
        if (videoTrack != null && !this.mUnReleaseInInputStream) {
            videoTrack.release();
            this.mVideoTrack = null;
        }
        this.mCaptureMonitor = null;
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int start() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputVideoStream: start.width:");
        sb.append(this.mWidth);
        sb.append(",height:");
        sb.append(this.mHeight);
        sb.append(",fps:");
        sb.append(this.mFps);
        AVLog.iow("InputVideoStream", StringBuilderCache.release(sb));
        this.mExternalVideoCapturer.start(this.mWidth, this.mHeight, this.mFps);
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public void disableDropFrame(boolean z) {
        synchronized (this.mConfigFence) {
            if (z != this.mDisableDropFrame) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("disableDropFrame:");
                sb.append(z);
                AVLog.iow("InputVideoStream", StringBuilderCache.release(sb));
                this.mDisableDropFrame = z;
                this.mNeedAdaptOutputFormat = true;
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public void setMixerDescription(VideoMixer.VideoMixerDescription videoMixerDescription) {
        if (videoMixerDescription == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append(" update mix description: ");
        sb.append(videoMixerDescription);
        AVLog.iow("InputVideoStream", StringBuilderCache.release(sb));
        this.mVideoMixerDescription.copy(videoMixerDescription);
        this.mObserver.onMixerDescriptionChange(this, videoMixerDescription);
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public void setInputCropRegion(VideoMixer.CropRegion cropRegion) {
        synchronized (this.mCropRegionFence) {
            VideoMixer.CropRegion cropRegion2 = this.mCropRegion;
            if (cropRegion2 != null && cropRegion != null && MathUtils.equals(cropRegion2.left, cropRegion.left) && MathUtils.equals(this.mCropRegion.top, cropRegion.top) && MathUtils.equals(this.mCropRegion.right, cropRegion.right) && MathUtils.equals(this.mCropRegion.bottom, cropRegion.bottom)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name());
                sb.append("no need to update CropRegion. mCropRegion: ");
                sb.append(this.mCropRegion);
                sb.append(", cropRegion:");
                sb.append(cropRegion);
                AVLog.iow("InputVideoStream", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(name());
            sb2.append(" update input cropRegion: ");
            sb2.append(cropRegion);
            AVLog.iow("InputVideoStream", StringBuilderCache.release(sb2));
            this.mCropRegion = cropRegion;
            this.mCropRegionChange = true;
        }
    }

    private void adaptVideoConfigIfNeeded(int i, int i2, int i3) {
        int i4;
        if (this.mNeedAdaptOutputFormat) {
            synchronized (this.mConfigFence) {
                if (this.mConfig == null) {
                    this.mConfig = new TEBundle();
                }
                this.mConfig.setBool("video_adapter_disable_drop_frame", this.mDisableDropFrame);
                ExternalVideoCapturer externalVideoCapturer = this.mExternalVideoCapturer;
                if (i3 % 180 == 0) {
                    i4 = i;
                } else {
                    i4 = i2;
                }
                if (i3 % 180 == 0) {
                    i = i2;
                }
                externalVideoCapturer.adaptOutputFormat(i4, i, this.mFps, this.mConfig);
                this.mNeedAdaptOutputFormat = false;
            }
        }
    }

    private void cropVideoFrameIfNeeded(int i, int i2, int i3, int i4) {
        float f;
        int i5;
        synchronized (this.mCropRegionFence) {
            if (this.mCropRegionChange || (this.mCropRegion != null && (i5 = this.mLastInputFormat) != 0 && i4 != i5)) {
                if (this.mConfig == null) {
                    this.mConfig = new TEBundle();
                }
                if (i3 % 180 != 0) {
                    i2 = i;
                    i = i2;
                }
                if (this.mCropRegion == null) {
                    this.mConfig.setInt("video_adapter_crop_mode", 0);
                    this.mExternalVideoCapturer.adaptOutputFormat(i, i2, this.mFps, this.mConfig);
                } else {
                    this.mConfig.setInt("video_adapter_crop_mode", 1);
                    VideoMixer.CropRegion cropRegion = this.mCropRegion;
                    float f2 = cropRegion.left;
                    if (i4 == 1) {
                        f = 1.0f - cropRegion.bottom;
                    } else {
                        f = cropRegion.top;
                    }
                    float f3 = cropRegion.right - f2;
                    float f4 = cropRegion.bottom - cropRegion.top;
                    float f5 = i;
                    float f6 = i2;
                    int i6 = (int) (f5 * f3);
                    int i7 = (int) (f6 * f4);
                    this.mConfig.setBool("video_adapter_using_adapted_xy", true);
                    this.mConfig.setInt("video_adapter_crop_x", (int) (f2 * f5));
                    this.mConfig.setInt("video_adapter_crop_y", (int) (f * f6));
                    this.mConfig.setInt("video_adapter_crop_w", i6);
                    this.mConfig.setInt("video_adapter_crop_h", i7);
                    this.mExternalVideoCapturer.adaptOutputFormat(i6, i7, this.mFps, this.mConfig);
                }
                this.mCropRegionChange = false;
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        if (i != this.mCurrentFrameWidth || i2 != this.mCurrentFrameHeight) {
            this.mCurrentFrameWidth = i;
            this.mCurrentFrameHeight = i2;
            this.mExternalVideoCapturer.adaptOutputFormat(i, i2, this.mFps, this.mConfig);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Report first video frame at ");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            sb.append(" timestamp ");
            sb.append(j);
            AVLog.iod("InputVideoStream", StringBuilderCache.release(sb));
        }
        adaptVideoConfigIfNeeded(i, i2, 0);
        cropVideoFrameIfNeeded(i, i2, 0, 2);
        this.mLastInputFormat = 2;
        this.mVideoFrameStatics.add();
        return this.mExternalVideoCapturer.pushVideoFrame(byteBuffer, i, i2, i3, j, TimeUtils.currentTimeMs());
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
        if (i2 != this.mCurrentFrameWidth || i3 != this.mCurrentFrameHeight || i4 != this.mCurrentFrameRotation) {
            this.mCurrentFrameWidth = i2;
            this.mCurrentFrameHeight = i3;
            this.mCurrentFrameRotation = i4;
            if (i4 % 180 == 0) {
                this.mExternalVideoCapturer.adaptOutputFormat(i2, i3, this.mFps, this.mConfig);
            } else {
                this.mExternalVideoCapturer.adaptOutputFormat(i3, i2, this.mFps, this.mConfig);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Report first video frame at ");
            sb.append(i2);
            sb.append("x");
            sb.append(i3);
            sb.append(" timestamp ");
            sb.append(j);
            AVLog.iod("InputVideoStream", StringBuilderCache.release(sb));
        }
        adaptVideoConfigIfNeeded(i2, i3, i4);
        cropVideoFrameIfNeeded(i2, i3, i4, 1);
        this.mLastInputFormat = 1;
        this.mVideoFrameStatics.add();
        return this.mExternalVideoCapturer.pushVideoFrame(i, z, i2, i3, i4, fArr, j, null, TimeUtils.currentTimeMs(), null);
    }

    public InputVideoStream(MediaEngineFactory mediaEngineFactory, Handler handler, C625990OaA c625990OaA, Observer observer, int i, int i2, int i3, String str, boolean z) {
        this.mUnReleaseInInputStream = z;
        ExternalVideoCapturer externalVideoCapturer = new ExternalVideoCapturer(this, handler);
        this.mExternalVideoCapturer = externalVideoCapturer;
        this.mVideoTrack = mediaEngineFactory.createVideoTrack(externalVideoCapturer, str);
        this.mCaptureMonitor = c625990OaA;
        this.mObserver = observer;
        this.mFps = i3;
        this.mWidth = i;
        this.mHeight = i2;
        this.mVideoMixerDescription = VideoMixer.VideoMixerDescription.INVISIABLE();
        this.mVideoFrameStatics = new VideoFrameStatics(1000);
    }
}
