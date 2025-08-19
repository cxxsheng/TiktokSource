package com.ss.android.ugc.aweme.shortvideo;

import X.C0R5U;
import X.HandlerC285110Azi;
import X.InterfaceC687550QrG;
import X.InterfaceC694270R5a;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StopRecordCommandEventHandlerFactory {
    public final RecordControlCoreComponent<?> LIZ;
    public final HandlerC285110Azi LIZIZ;
    public final InterfaceC694270R5a LIZJ;
    public final ICaptureSessionProtoService LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(final X.C0R50 r14) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.StopRecordCommandEventHandlerFactory.onEvent(X.0R50):void");
    }

    public StopRecordCommandEventHandlerFactory(InterfaceC687550QrG cameraApiComponent, RecordControlCoreComponent<?> recordControlCoreComponent, C0R5U recordControlConfig, HandlerC285110Azi safeHandler, InterfaceC694270R5a asCameraViewDecorator) {
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(recordControlCoreComponent, "recordControlCoreComponent");
        Intrinsics.checkNotNullParameter(recordControlConfig, "recordControlConfig");
        Intrinsics.checkNotNullParameter(safeHandler, "safeHandler");
        Intrinsics.checkNotNullParameter(asCameraViewDecorator, "asCameraViewDecorator");
        this.LIZ = recordControlCoreComponent;
        this.LIZIZ = safeHandler;
        this.LIZJ = asCameraViewDecorator;
        this.LIZLLL = cameraApiComponent.l0();
    }
}
