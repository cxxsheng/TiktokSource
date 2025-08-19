package com.bytedance.creativex.camerakit.camera.session.recorder;

import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ContextExtensionKt {
    public static final boolean LIZ(ICaptureSessionContext iCaptureSessionContext) {
        Intrinsics.checkNotNullParameter(iCaptureSessionContext, "<this>");
        if (iCaptureSessionContext.LJ == PreviewRatio.RATIO_3_TO_4) {
            return true;
        }
        return false;
    }

    public static final boolean isRatio1_1(ICaptureSessionContext iCaptureSessionContext) {
        Intrinsics.checkNotNullParameter(iCaptureSessionContext, "<this>");
        if (iCaptureSessionContext.LJ == PreviewRatio.RATIO_1_TO_1) {
            return true;
        }
        return false;
    }

    public static final boolean isRatio9_16(ICaptureSessionContext iCaptureSessionContext) {
        Intrinsics.checkNotNullParameter(iCaptureSessionContext, "<this>");
        if (iCaptureSessionContext.LJ == PreviewRatio.RATIO_9_TO_16) {
            return true;
        }
        return false;
    }
}
