package com.bytedance.ieslivestreamsdk.legacy;

import X.C627110Oby;
import X.InterfaceC627320OcJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.ve.LiveAlgorithmParam;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class VideoCapturerControlImpl implements IVideoCapturerControl {
    public final LiveCore liveCore;
    public final LiveStreamKit liveStreamKit;
    public final boolean useLiveCore;

    private final IVideoCapturerControl getVideoCapture() {
        LiveCore liveCore = this.liveCore;
        if (liveCore != null) {
            return liveCore.getVideoCapturerControl();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void cancelAudioFocus() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.cancelAudioFocus: no parameters");
        if (this.useLiveCore && (videoCapture = getVideoCapture()) != null) {
            videoCapture.cancelAudioFocus();
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void cancelAutoFocus() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.cancelAutoFocus: no parameters");
        if (this.useLiveCore && (videoCapture = getVideoCapture()) != null) {
            videoCapture.cancelAutoFocus();
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public boolean currentSupportISPControl() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.currentSupportISPControl: no parameters");
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return false;
        }
        return videoCapture.currentSupportISPControl();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public long getAverageExposureTime() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.getAverageExposureTime: no parameters");
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return -1L;
        }
        return videoCapture.getAverageExposureTime();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public long getAvgFps() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.getAvgFps: no parameters");
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return -1L;
        }
        return videoCapture.getAvgFps();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public long getCameraAlgorithmState() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.getCameraAlgorithmState: no parameters");
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return -1L;
        }
        return videoCapture.getCameraAlgorithmState();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int getCameraState() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.getCameraState: no parameters");
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return -1;
        }
        return videoCapture.getCameraState();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public long getFirstFrameTime() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.getFirstFrameTime: no parameters");
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return -1L;
        }
        return videoCapture.getFirstFrameTime();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public long getISOInfo() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.getISOInfo: no parameters");
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return -1L;
        }
        return videoCapture.getISOInfo();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public JSONObject getRealCameraStatus() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.getRealCameraStatus: no parameters");
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return null;
        }
        return videoCapture.getRealCameraStatus();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void startLiveOneKeyProcess() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.startLiveOneKeyProcess: no parameters");
        if (this.useLiveCore && (videoCapture = getVideoCapture()) != null) {
            videoCapture.startLiveOneKeyProcess();
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void stopCameraRhythmAlgorithm() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.stopCameraRhythmAlgorithm: no parameters");
        if (this.useLiveCore && (videoCapture = getVideoCapture()) != null) {
            videoCapture.stopCameraRhythmAlgorithm();
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void stopLiveOneKeyProcess() {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.stopLiveOneKeyProcess: no parameters");
        if (this.useLiveCore && (videoCapture = getVideoCapture()) != null) {
            videoCapture.stopLiveOneKeyProcess();
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public IVideoCapturerControl.Range getExposureCompensationRange() {
        IVideoCapturerControl.Range exposureCompensationRange;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.getExposureCompensationRange: no parameters");
        if (this.useLiveCore) {
            IVideoCapturerControl videoCapture = getVideoCapture();
            if (videoCapture != null && (exposureCompensationRange = videoCapture.getExposureCompensationRange()) != null) {
                return exposureCompensationRange;
            }
            return new IVideoCapturerControl.Range();
        }
        return new IVideoCapturerControl.Range();
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public float getInCaptureRealFps() {
        C627110Oby pipelineManager;
        InterfaceC627320OcJ interfaceC627320OcJ;
        LiveStreamPrinter.INSTANCE.println("VideoCapturerControlImpl.getInCaptureRealFps: no parameters");
        if (this.useLiveCore) {
            IVideoCapturerControl videoCapture = getVideoCapture();
            if (videoCapture != null) {
                return videoCapture.getInCaptureRealFps();
            }
            return 0.0f;
        }
        LiveStreamKit liveStreamKit = this.liveStreamKit;
        if (liveStreamKit != null && (pipelineManager = liveStreamKit.getPipelineManager()) != null && (interfaceC627320OcJ = (InterfaceC627320OcJ) pipelineManager.LIZIZ(InterfaceC627320OcJ.class)) != null) {
            return interfaceC627320OcJ.LIZ();
        }
        return 0.0f;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int setExposureCompensation(float f) {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCapturerControlImpl.setExposureCompensation: value = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return -1;
        }
        return videoCapture.setExposureCompensation(f);
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void startCameraRhythmAlgorithm(LiveAlgorithmParam.RhythmicMotion rhythmicMotion) {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCapturerControlImpl.startCameraRhythmAlgorithm: param = ");
        sb.append(rhythmicMotion);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (videoCapture = getVideoCapture()) != null) {
            videoCapture.startCameraRhythmAlgorithm(rhythmicMotion);
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int toggleFlashLight(boolean z) {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCapturerControlImpl.toggleFlashLight: on = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return -1;
        }
        return videoCapture.toggleFlashLight(z);
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int queryZoomAbility(boolean z, boolean z2) {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCapturerControlImpl.queryZoomAbility: enableSmooth = ");
        sb.append(z);
        sb.append(", isZoomV2 = ");
        sb.append(z2);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return -1;
        }
        return videoCapture.queryZoomAbility(z, z2);
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int startZoom(boolean z, float f) {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCapturerControlImpl.startZoom: enableSmooth = ");
        sb.append(z);
        sb.append(", zoom = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return -1;
        }
        return videoCapture.startZoom(z, f);
    }

    public VideoCapturerControlImpl(LiveCore liveCore, boolean z, LiveStreamKit liveStreamKit) {
        this.liveCore = liveCore;
        this.useLiveCore = z;
        this.liveStreamKit = liveStreamKit;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int setFocusAreas(int i, int i2, int i3, int i4) {
        IVideoCapturerControl videoCapture;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCapturerControlImpl.setFocusAreas: viewW = ");
        sb.append(i);
        sb.append(", viewH = ");
        sb.append(i2);
        sb.append(", x = ");
        sb.append(i3);
        sb.append(", y = ");
        sb.append(i4);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (videoCapture = getVideoCapture()) == null) {
            return -1;
        }
        return videoCapture.setFocusAreas(i, i2, i3, i4);
    }
}
