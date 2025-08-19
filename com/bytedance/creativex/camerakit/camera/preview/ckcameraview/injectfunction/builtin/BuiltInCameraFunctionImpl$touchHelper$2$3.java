package com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin;

import android.view.ScaleGestureDetector;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class BuiltInCameraFunctionImpl$touchHelper$2$3 extends FunctionReferenceImpl implements Function1<ScaleGestureDetector, Boolean> {
    public BuiltInCameraFunctionImpl$touchHelper$2$3(Object obj) {
        super(1, obj, BuiltInCameraFunctionImpl.class, "onScale", "onScale(Landroid/view/ScaleGestureDetector;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(ScaleGestureDetector p0) {
        boolean zScaleCamera;
        Intrinsics.checkNotNullParameter(p0, "p0");
        BuiltInCameraFunctionImpl builtInCameraFunctionImpl = (BuiltInCameraFunctionImpl) this.receiver;
        if (!builtInCameraFunctionImpl.g) {
            zScaleCamera = false;
        } else {
            zScaleCamera = builtInCameraFunctionImpl.b.scaleCamera(p0.getCurrentSpan() - p0.getPreviousSpan(), p0.getScaleFactor());
        }
        return Boolean.valueOf(zScaleCamera);
    }
}
