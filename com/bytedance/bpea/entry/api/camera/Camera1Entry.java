package com.bytedance.bpea.entry.api.camera;

import android.hardware.Camera;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS846S0100000_15;

/* loaded from: classes14.dex */
public final class Camera1Entry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final Camera open(int i, Cert cert) {
        return Companion.open(i, cert);
    }

    @JvmStatic
    public static final Camera open(Cert cert) {
        return Companion.open(cert);
    }

    @JvmStatic
    public static final void release(Camera camera, Cert cert) {
        Companion.release(camera, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final Camera open(Cert cert) {
            return (Camera) BaseAuthEntry.Companion.checkAndCall(Camera1EntryKt.buildVideoContext(cert, "camera_open1", 100100), AFLambdaS318S0000000_20.get$arr$(37));
        }

        @JvmStatic
        public final void release(Camera camera, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(Camera1EntryKt.buildVideoContext(cert, "camera_close1", 100101), new ALambdaS846S0100000_15(camera, 499));
        }

        @JvmStatic
        public final Camera open(final int i, Cert cert) {
            return (Camera) BaseAuthEntry.Companion.checkAndCall(Camera1EntryKt.buildVideoContext(cert, "camera_open1", 100100), new Function0<Camera>() { // from class: com.bytedance.bpea.entry.api.camera.Camera1Entry$Companion$open$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* renamed from: com_bytedance_bpea_entry_api_camera_Camera1Entry$Companion$open$2_-1495674917_android_hardware_Camera_open, reason: not valid java name */
                public static Camera m377xbc9c0f9a(int i2) {
                    if (HeliosOptimize.shouldSkip(100100, Camera.class)) {
                        return Camera.open(i2);
                    }
                    Object[] objArr = {Integer.valueOf(i2)};
                    if (HeliosOptimize.shouldSkip(100100, Camera.class, objArr)) {
                        return Camera.open(i2);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(I)Landroid/hardware/Camera;");
                    extraInfo.setHashTokenValue(-1495674917);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, "android.hardware.Camera", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (Camera) resultPreInvoke.getReturnValue();
                    }
                    Camera cameraOpen = Camera.open(i2);
                    heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, cameraOpen, extraInfo, true);
                    return cameraOpen;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Camera invoke() {
                    return m377xbc9c0f9a(i);
                }
            });
        }
    }
}
