package com.ss.android.ugc.aweme.services.camera;

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public interface IMomentCamera {
    void addRecordProgressView(ViewGroup viewGroup);

    IMomentCameraBeautyController beautyController();

    IMomentCameraCaptureController captureController();

    void changeSurfaceSize(int i, int i2);

    void closeCamera(boolean z);

    void destroy();

    IMomentFilterController filterController();

    MomentCameraSetting getCameraSetting();

    int getCameraState();

    View getCameraView();

    TextureView getTextureView();

    void init(MomentCameraInitConfig momentCameraInitConfig, RecordCallback recordCallback);

    boolean isCameraClosed();

    boolean isCameraRunning();

    Observable<MomentCameraEvent> observeCameraEvent();

    Observable<Unit> observeEffectFirstFrame();

    Observable<Unit> observeFirstFrameRender();

    Observable<Unit> observePreviewDisplayChanged();

    void openCamera(boolean z, Function1<? super Boolean, Unit> function1);

    void setCameraSize(int i, int i2, boolean z);

    void setLatestZoom(MomentCameraFacing momentCameraFacing, float f);

    void shotScreen(MotionShootConfig motionShootConfig);

    void startZoom(float f);

    void switchCamera(MomentCameraFacing momentCameraFacing, Function1<? super Boolean, Unit> function1);

    void switchFlashLightMode(int i);

    void takePhoto(MotionShootConfig motionShootConfig);

    public static final class DefaultImpls {
        public static /* synthetic */ void closeCamera$default(IMomentCamera iMomentCamera, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = true;
                }
                iMomentCamera.closeCamera(z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeCamera");
        }
    }
}
