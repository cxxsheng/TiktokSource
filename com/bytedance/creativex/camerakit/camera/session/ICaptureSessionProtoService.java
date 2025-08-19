package com.bytedance.creativex.camerakit.camera.session;

import X.C0RAC;
import X.C0RSH;
import X.C703910RcY;
import X.InterfaceC1767010vyS;
import X.InterfaceC704250Rd6;
import X.InterfaceC704500RdV;
import android.graphics.Bitmap;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.duet.IDuetController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.asve.scanner.IScanController;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;

/* loaded from: classes9.dex */
public interface ICaptureSessionProtoService extends InterfaceC704250Rd6 {
    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void attachFirstOpenCameraListeners(boolean z);

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void cameraScaleEnd();

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void clearZoom();

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void closeCamera(Cert cert, boolean z);

    /* synthetic */ Observable<Unit> closeCameraEvent();

    C703910RcY f8();

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ InterfaceC704500RdV generateFirstOpenCameraListener();

    IAudioController getAudioController();

    ICameraController getCameraController();

    /* synthetic */ int getCameraFacing();

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ int getCameraType();

    CompositeDisposable getCompositeDisposable();

    IDuetController getDuetController();

    IEffectController getEffectController();

    C0RSH getGlobalContext();

    IRecorder getIRecorder();

    IMediaController getMediaController();

    IRecorderCallbackRegistry getRecordCallbackRegistry();

    IScanController getScanController();

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ boolean isCameraFacingFront();

    /* synthetic */ Observable<Unit> mayEnableReverseCameraEvent();

    /* synthetic */ Observable<C0RAC> observeSessionContextRatioChangeEvent();

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void openCamera(Cert cert, boolean z);

    void release();

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void releaseCamera(Cert cert, boolean z, boolean z2);

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ boolean scaleCamera(float f, float f2);

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void scaleCameraByRatio(float f);

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS);

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void setDragEnable(boolean z);

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ Observable<Bitmap> shotScreenAndBlur(int i, int i2);

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ int switchCamera(Cert cert, String str, boolean z);

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void switchCameraFacing();

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void switchCameraOnlyStoreFacing();

    @Override // X.InterfaceC704250Rd6
    /* synthetic */ void switchWideMode(Cert cert, boolean z);
}
