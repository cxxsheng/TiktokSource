package com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class BuiltInCameraFunctionImpl$touchHelper$2$2 extends FunctionReferenceImpl implements Function2<Float, Float, Boolean> {
    public BuiltInCameraFunctionImpl$touchHelper$2$2(Object obj) {
        super(2, obj, BuiltInCameraFunctionImpl.class, "onSingleTapConfirmed", "onSingleTapConfirmed(FF)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Float f, Float f2) {
        return invoke(f.floatValue(), f2.floatValue());
    }

    public final Boolean invoke(float f, float f2) {
        BuiltInCameraFunctionImpl builtInCameraFunctionImpl = (BuiltInCameraFunctionImpl) this.receiver;
        boolean z = false;
        if (builtInCameraFunctionImpl.f) {
            z = true;
            if (builtInCameraFunctionImpl.b.LJII(builtInCameraFunctionImpl.d.getCkCameraViewLikeFunction().LIZJ(), builtInCameraFunctionImpl.a.getActivity().getResources().getDisplayMetrics().density, new float[]{f, f2}, builtInCameraFunctionImpl.d.getCkCameraViewLikeFunction().LIZLLL())) {
                builtInCameraFunctionImpl.showFocusIcon((int) f, (int) f2);
                if (builtInCameraFunctionImpl.j) {
                    builtInCameraFunctionImpl.showExposureSeekBar(f, f2);
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
