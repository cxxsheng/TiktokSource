package com.bytedance.bpea.entry.api.camera;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS100S1300000_35;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes30.dex */
public final class Camera2Entry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final void close(CameraDevice cameraDevice, Cert cert) {
        Companion.close(cameraDevice, cert);
    }

    @JvmStatic
    public static final void openCamera(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler, Cert cert) {
        Companion.openCamera(cameraManager, str, stateCallback, handler, cert);
    }

    @JvmStatic
    public static final void openCamera(CameraManager cameraManager, String str, Executor executor, CameraDevice.StateCallback stateCallback, Cert cert) {
        Companion.openCamera(cameraManager, str, executor, stateCallback, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final void close(CameraDevice cameraDevice, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(Camera1EntryKt.buildVideoContext(cert, "camera_close2", 100201), new ALambdaS858S0100000_27(cameraDevice, 12));
        }

        @JvmStatic
        public final void openCamera(final CameraManager cameraManager, final String str, final Executor executor, final CameraDevice.StateCallback stateCallback, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(Camera1EntryKt.buildVideoContext(cert, "camera_open2", 100206), new Function0<Unit>() { // from class: com.bytedance.bpea.entry.api.camera.Camera2Entry$Companion$openCamera$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static void com_bytedance_bpea_entry_api_camera_Camera2Entry$Companion$openCamera$2_595344156_android_hardware_camera2_CameraManager_openCamera(CameraManager cameraManager2, String str2, Executor executor2, CameraDevice.StateCallback stateCallback2) throws CameraAccessException {
                    if (HeliosOptimize.shouldSkip(100206, cameraManager2)) {
                        cameraManager2.openCamera(str2, executor2, stateCallback2);
                        return;
                    }
                    Object[] objArr = {str2, executor2, stateCallback2};
                    if (HeliosOptimize.shouldSkip(100206, cameraManager2, objArr)) {
                        cameraManager2.openCamera(str2, executor2, stateCallback2);
                        return;
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroid/hardware/camera2/CameraDevice$StateCallback;)V");
                    extraInfo.setHashTokenValue(595344156);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager2, objArr, "void", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager2, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    } else {
                        cameraManager2.openCamera(str2, executor2, stateCallback2);
                        heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager2, objArr, null, extraInfo, true);
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws CameraAccessException {
                    com_bytedance_bpea_entry_api_camera_Camera2Entry$Companion$openCamera$2_595344156_android_hardware_camera2_CameraManager_openCamera(cameraManager, str, executor, stateCallback);
                    return Unit.INSTANCE;
                }
            });
        }

        @JvmStatic
        public final void openCamera(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(Camera1EntryKt.buildVideoContext(cert, "camera_open2", 100206), new ALambdaS100S1300000_35(cameraManager, str, stateCallback, handler, 0));
        }
    }
}
