package com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin;

import X.C696210RCm;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class BuiltInCameraFunctionImpl$touchHelper$2$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public BuiltInCameraFunctionImpl$touchHelper$2$1(Object obj) {
        super(0, obj, BuiltInCameraFunctionImpl.class, "onDoubleTap", "onDoubleTap()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        BuiltInCameraFunctionImpl builtInCameraFunctionImpl = (BuiltInCameraFunctionImpl) this.receiver;
        if (!builtInCameraFunctionImpl.e) {
            z = false;
        } else {
            builtInCameraFunctionImpl.b.LLJL(C696210RCm.LJII);
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
