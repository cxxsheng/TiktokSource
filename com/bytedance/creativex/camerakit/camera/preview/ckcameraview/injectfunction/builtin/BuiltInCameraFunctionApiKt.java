package com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin;

import X.C0RAP;
import X.InterfaceC705130ReW;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BuiltInCameraFunctionApiKt {
    public static final InterfaceC705130ReW<IBuiltInCameraFunctionApi> builtInCameraFunctionApi(C0RAP cameraContext, ICameraController cameraController, int i) {
        Intrinsics.checkNotNullParameter(cameraContext, "cameraContext");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        return new BuiltInCameraFunctionImpl(cameraContext, cameraController, i);
    }
}
