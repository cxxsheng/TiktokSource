package com.ss.android.ugc.aweme.shortvideo.scan.qrcode;

import X.C684050Qlc;
import X.InterfaceC687550QrG;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeAutoZoomItem;
import com.ss.android.vesdk.VECameraCapture;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class QRCodeAutoZoomHelper {
    public final InterfaceC687550QrG LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;

    public QRCodeAutoZoomHelper(InterfaceC687550QrG cameraApiComponent) {
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        this.LIZ = cameraApiComponent;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 591));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 592));
    }

    public final void LIZ(QRCodeAutoZoomItem qrCodeAutoZoomItem) {
        Intrinsics.checkNotNullParameter(qrCodeAutoZoomItem, "qrCodeAutoZoomItem");
        float zoomRefactor = qrCodeAutoZoomItem.getZoomRefactor();
        if (!this.LIZLLL && ((ICameraController) this.LIZJ.getValue()).LLL() < zoomRefactor) {
            C684050Qlc.LIZ.getClass();
            if (Intrinsics.areEqual(C684050Qlc.LIZLLL, "qr_code") && zoomRefactor <= ((ICameraController) this.LIZJ.getValue()).LJ()) {
                ((VECameraCapture) this.LIZIZ.getValue()).startZoom(zoomRefactor);
            }
        }
    }
}
