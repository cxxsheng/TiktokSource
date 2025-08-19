package com.ss.android.ugc.aweme.external.ability.camera;

import X.C696210RCm;
import X.InterfaceC1761530vpc;
import X.InterfaceC1768430w0k;
import X.InterfaceC704210Rd2;
import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.view.CKCameraView;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderConfig;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderImpl;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraSettings$PictureCallback$CC;
import com.ss.android.ugc.asve.constant.AS_CAMERA_LENS_FACING;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView;
import com.ss.android.ugc.aweme.services.external.ability.camera.IAVRecorderContext;
import com.ss.android.vesdk.utils.TEFrameUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS5S0002000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AVCameraViewImpl implements IAVCameraView, ByteXGenericLifecycleObserver {
    public final AppCompatActivity a;
    public final CKCameraView b;
    public RecorderImpl c;
    public LifecycleOwner d;
    public IBuiltInCameraFunctionApi e;
    public boolean f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_START) {
            onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView
    public final ViewGroup asCameraView() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView
    public final void startPreview() {
        ICameraController cameraController;
        RecorderImpl recorderImpl = this.c;
        if (recorderImpl != null && (cameraController = recorderImpl.getCameraController()) != null) {
            cameraController.startPreview();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        ICameraController cameraController;
        if (!this.f) {
            TokenCert tokenCert = C696210RCm.LIZLLL;
            this.f = true;
            AS_CAMERA_LENS_FACING as_camera_lens_facing = AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_BACK;
            RecorderImpl recorderImpl = this.c;
            if (recorderImpl != null && (cameraController = recorderImpl.getCameraController()) != null) {
                cameraController.LLLFZ(as_camera_lens_facing.ordinal(), null, tokenCert);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onResume() {
        ICameraController cameraController;
        if (!this.f) {
            TokenCert tokenCert = C696210RCm.LIZIZ;
            this.f = true;
            AS_CAMERA_LENS_FACING as_camera_lens_facing = AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_BACK;
            RecorderImpl recorderImpl = this.c;
            if (recorderImpl != null && (cameraController = recorderImpl.getCameraController()) != null) {
                cameraController.LLLFZ(as_camera_lens_facing.ordinal(), null, tokenCert);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        ICameraController cameraController;
        if (this.f) {
            this.f = false;
            RecorderImpl recorderImpl = this.c;
            if (recorderImpl != null && (cameraController = recorderImpl.getCameraController()) != null) {
                cameraController.LIZJ(C696210RCm.LIZJ, false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView
    public final void attachLifecycleOwner(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.d = owner;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView
    public final void enableDoubleClickChangeCamera(boolean z) {
        IBuiltInCameraFunctionApi iBuiltInCameraFunctionApi = this.e;
        if (iBuiltInCameraFunctionApi != null) {
            iBuiltInCameraFunctionApi.enableDoubleClick(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView
    public final void preventTextureRender(boolean z) {
        ICameraController cameraController;
        RecorderImpl recorderImpl = this.c;
        if (recorderImpl != null && (cameraController = recorderImpl.getCameraController()) != null) {
            cameraController.LLLI(z);
        }
    }

    public AVCameraViewImpl(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = new CKCameraView(activity, null, 0, 6, null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView
    public final void start(IAVRecorderContext context) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        AVCameraViewImpl$start$recorderContext$1 aVCameraViewImpl$start$recorderContext$1 = new AVCameraViewImpl$start$recorderContext$1(context);
        LifecycleOwner lifecycleOwner = this.d;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        LifecycleOwner lifecycleOwner2 = this.d;
        Context applicationContext = this.a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        RecorderImpl recorderImpl = new RecorderImpl(new RecorderConfig(lifecycleOwner2, aVCameraViewImpl$start$recorderContext$1, applicationContext, (BasicWideCameraOperation) null, (InterfaceC1761530vpc) null, 56));
        recorderImpl.init();
        this.c = recorderImpl;
        CKCameraView cKCameraView = this.b;
        cKCameraView.init(this.a);
        cKCameraView.getFunctionApiMgr().LIZIZ(false, InterfaceC704210Rd2.class, AFLambdaS371S0000000_16.get$arr$(96));
        cKCameraView.getFunctionApiMgr().LIZIZ(false, IBuiltInCameraFunctionApi.class, new ALambdaS239S0300000_16(recorderImpl, aVCameraViewImpl$start$recorderContext$1, this, 55));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView
    public final void setPreviewSize(int i, int i2) {
        ICameraController cameraController;
        RecorderImpl recorderImpl = this.c;
        if (recorderImpl != null && (cameraController = recorderImpl.getCameraController()) != null) {
            cameraController.LLLFFI(new ALambdaS5S0002000_16(i, i2, 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0vtp] */
    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView
    public final void takePicture(int i, int i2, final Function1<? super byte[], Unit> onSuccess, final Function1<? super Exception, Unit> onFailed) {
        ICameraController cameraController;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        RecorderImpl recorderImpl = this.c;
        if (recorderImpl != null && (cameraController = recorderImpl.getCameraController()) != 0) {
            cameraController.LLJILJILJ(i, i2, new InterfaceC1768430w0k() { // from class: X.0vtp
                @Override // X.InterfaceC1768430w0k
                public final /* synthetic */ void LIZJ(int i3, Exception exc) {
                    TECameraSettings$PictureCallback$CC.$default$onTakenFail(this, exc, i3);
                }

                @Override // X.InterfaceC1768430w0k
                public final /* synthetic */ void onShutter() {
                    TECameraSettings$PictureCallback$CC.$default$onShutter(this);
                }

                @Override // X.InterfaceC1768430w0k
                public final void LIZ(Exception exc) {
                    Exception exc2;
                    Function1<Exception, Unit> function1 = onFailed;
                    if (exc != null) {
                        exc2 = new Exception(exc);
                    } else {
                        exc2 = null;
                    }
                    function1.invoke(exc2);
                }

                @Override // X.InterfaceC1768430w0k
                public final void LIZIZ(TECameraFrame tECameraFrame, AbstractC1768600w11 abstractC1768600w11) {
                    VEFrame.FrameBase frame;
                    VEFrame.ByteArrayFrame byteArrayFrame;
                    VEFrame vEFrameTEImageFrame2VEFrame = TEFrameUtils.TEImageFrame2VEFrame(tECameraFrame);
                    byte[] byteArray = null;
                    if (vEFrameTEImageFrame2VEFrame != null) {
                        frame = vEFrameTEImageFrame2VEFrame.getFrame();
                    } else {
                        frame = null;
                    }
                    if ((frame instanceof VEFrame.ByteArrayFrame) && (byteArrayFrame = (VEFrame.ByteArrayFrame) frame) != null) {
                        byteArray = byteArrayFrame.getByteArray();
                    }
                    onSuccess.invoke(byteArray);
                }
            });
        }
    }
}
