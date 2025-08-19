package com.ss.android.ugc.aweme.services.external.ability;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.SensorEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.ss.android.ugc.aweme.services.external.ability.camera.AVCameraParams;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigmaResult;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVScanSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public interface IQRCodeScanner {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* loaded from: classes30.dex */
    public interface OnAutoScanListener {
        public static final Companion Companion = Companion.$$INSTANCE;

        public static final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }

        void onObjectDetect(Bitmap bitmap);

        void onShakingDetect(int i, float f, int i2);
    }

    /* loaded from: classes40.dex */
    public interface OnEnigmaScanListener {
        void onFail(int i);

        void onSuccess(AVEnigmaResult aVEnigmaResult);
    }

    /* loaded from: classes30.dex */
    public interface OnShotScreenCallback {
        void onFail(Exception exc);

        void onSuccess(String str);
    }

    void closeCamera();

    void closeLight();

    void enableCameraScan(boolean z, long j);

    int getCameraPosition();

    boolean isCameraRunning();

    void openCamera();

    void openCameraWithPosition(int i);

    void openLight();

    void pauseEffectAudio(boolean z);

    void processTouchEvent(float f, float f2);

    void release();

    void removeCloseCameraVerification(SurfaceView surfaceView);

    void sensorChanged(SensorEvent sensorEvent);

    void setAutoOpenCameraBySurfaceDisable(boolean z);

    void setCloseCameraInfoCallbackTime(long j, long j2);

    void setCloseCameraVerification(SurfaceView surfaceView);

    void setScanListener(OnEnigmaScanListener onEnigmaScanListener);

    void shotScreenForTakePhoto(int i, int i2, OnShotScreenCallback onShotScreenCallback);

    void startAutoScan(float f, float f2, OnAutoScanListener onAutoScanListener);

    void startPicScan(String str, AVScanSettings aVScanSettings, long j);

    void startScan(Context context, AVCameraParams aVCameraParams, SurfaceHolder surfaceHolder, AVScanSettings aVScanSettings);

    void stop();

    void stopAutoScan();

    void stopPicScan();

    void switchEffectWithTag(String str, int i, int i2, String str2);

    int switchFrontRearCamera();

    void takePicture(int i, int i2, Function1<? super Bitmap, Unit> function1, Function1<? super Exception, Unit> function12);

    void zoomByRatio(float f);

    /* loaded from: classes30.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int ERR_CAMERA = -1000;
        public static final int ERR_INIT = -2000;
        public static final int ERR_RENDER = -2001;
        public static final int ERR_TIMEOUT = -2002;
        public static boolean enableRefactorRecorder;

        public final int getERR_CAMERA() {
            return ERR_CAMERA;
        }

        public final int getERR_INIT() {
            return ERR_INIT;
        }

        public final int getERR_RENDER() {
            return ERR_RENDER;
        }

        public final int getERR_TIMEOUT() {
            return ERR_TIMEOUT;
        }

        public final boolean getEnableRefactorRecorder() {
            return enableRefactorRecorder;
        }

        public final void enableRefactorRecorder(boolean z) {
            enableRefactorRecorder = z;
        }

        public final void setEnableRefactorRecorder(boolean z) {
            enableRefactorRecorder = z;
        }
    }
}
