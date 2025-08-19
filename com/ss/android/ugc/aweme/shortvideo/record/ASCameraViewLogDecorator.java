package com.ss.android.ugc.aweme.shortvideo.record;

import X.C0R5W;
import X.InterfaceC694270R5a;
import X.InterfaceC694310R5e;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ASCameraViewLogDecorator implements InterfaceC694270R5a {
    public final InterfaceC694310R5e LIZIZ;

    public ASCameraViewLogDecorator(C0R5W logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.LIZIZ = logger;
    }

    @Override // X.InterfaceC694270R5a
    public final void LIZ(ICaptureSessionProtoService iCaptureSessionProtoService, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(iCaptureSessionProtoService, "<this>");
        this.LIZIZ.LIZIZ();
        iCaptureSessionProtoService.getMediaController().LJFF(new ALambdaS489S0200000_16(this, (ASCameraViewLogDecorator) function1, (Function1<? super Integer, Unit>) 207));
    }
}
