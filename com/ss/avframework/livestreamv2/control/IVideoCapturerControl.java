package com.ss.avframework.livestreamv2.control;

import com.ss.avframework.livestreamv2.filter.ve.LiveAlgorithmParam;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface IVideoCapturerControl {

    public static class Range {
        public float max;
        public float min;
    }

    void cancelAudioFocus();

    void cancelAutoFocus();

    boolean currentSupportISPControl();

    long getAverageExposureTime();

    long getAvgFps();

    long getCameraAlgorithmState();

    int getCameraState();

    Range getExposureCompensationRange();

    long getFirstFrameTime();

    long getISOInfo();

    float getInCaptureRealFps();

    JSONObject getRealCameraStatus();

    int queryZoomAbility(boolean z, boolean z2);

    int setExposureCompensation(float f);

    int setFocusAreas(int i, int i2, int i3, int i4);

    void startCameraRhythmAlgorithm(LiveAlgorithmParam.RhythmicMotion rhythmicMotion);

    void startLiveOneKeyProcess();

    int startZoom(boolean z, float f);

    void stopCameraRhythmAlgorithm();

    void stopLiveOneKeyProcess();

    int toggleFlashLight(boolean z);
}
