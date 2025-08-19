package com.ss.android.ugc.aweme.poi.ocr.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.media.ImageReader;
import android.view.Surface;
import android.view.TextureView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OCRCameraHelper {
    public final Context LIZ;
    public final Lazy LIZIZ;
    public final PthreadHandlerThreadV2 LIZJ;
    public final TransmitHandler LIZLLL;
    public TextureView LJ;
    public Surface LJFF;
    public CameraCharacteristics LJI;
    public CameraDevice LJII;
    public ImageReader LJIIIIZZ;
    public ImageReader LJIIIZ;
    public CameraCaptureSession LJIIJ;
    public Function1<? super Bitmap, Unit> LJIIJJI;

    public OCRCameraHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 287));
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("CameraThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        this.LIZJ = pthreadHandlerThreadV2;
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "OCRCameraHelper_<init>_cameraHandler");
        this.LIZLLL = transmitHandler;
    }
}
