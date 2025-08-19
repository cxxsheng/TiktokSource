package com.ss.android.ugc.aweme.poi.ocr;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1780950wKw;
import X.C1780960wKx;
import X.C778730UZw;
import X.C778740UZx;
import X.InterfaceC807570VfM;
import X.InterfaceC807590VfO;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.YuvImage;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.ImageReader;
import android.net.Uri;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.util.Base64;
import android.util.Size;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.camera.Camera2Entry;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.poi.ocr.api.LifeServiceOCRApi;
import com.ss.android.ugc.aweme.poi.ocr.api.OCRResponse;
import com.ss.android.ugc.aweme.poi.ocr.model.Status;
import com.ss.android.ugc.aweme.poi.ocr.utils.OCRCameraHelper;
import com.ss.android.ugc.aweme.poi.ocr.utils.OCRMaskFrameLayout;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class LifeServiceOCRScanActivity extends AppCompatActivity implements Handler.Callback {
    public static CompletionBlock<InterfaceC807570VfM> y;
    public static InterfaceC807590VfO z;
    public int a;
    public int b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final PthreadHandlerThreadV2 f;
    public final TransmitHandler g;
    public OCRMaskFrameLayout h;
    public FrameLayout i;
    public LinearLayout j;
    public TextureView k;
    public DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f11724m;
    public DuxImageView n;
    public LinearLayout o;
    public SmartImageView p;
    public DuxImageView q;
    public final OCRCameraHelper r;
    public DuxAlertDialog s;

    /* renamed from: t, reason: collision with root package name */
    public DuxAlertDialog f11725t;
    public boolean u;
    public LifeServiceOCRScanActivity$startCountDownTime$1 v;
    public C1780960wKx w;
    public PopupToast x;

    public static int X3(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("_data");
        }
        Object[] objArr = {"_data"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("_data");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(2146144889);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("_data");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            Y3(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        W3();
    }

    public final void l4() {
        if (this.c) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(this.g, null);
        LifeServiceOCRScanActivity$startCountDownTime$1 lifeServiceOCRScanActivity$startCountDownTime$1 = this.v;
        if (lifeServiceOCRScanActivity$startCountDownTime$1 != null) {
            lifeServiceOCRScanActivity$startCountDownTime$1.cancel();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        this.r.LIZJ.quitSafely();
        QmiHandler.removeCallbacksAndMessages2(this.g, null);
        this.f.quitSafely();
        y = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public LifeServiceOCRScanActivity() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("OCRResultThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        this.f = pthreadHandlerThreadV2;
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
        QmiHandler.setName2(transmitHandler, "LifeServiceOCRScanActivity_<init>_ocrResultHandler");
        this.g = transmitHandler;
        this.r = new OCRCameraHelper(this);
    }

    public final void h4() {
        OCRMaskFrameLayout oCRMaskFrameLayout = this.h;
        if (oCRMaskFrameLayout != null) {
            LinearLayout linearLayout = oCRMaskFrameLayout.j;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                return;
            }
            OCRMaskFrameLayout oCRMaskFrameLayout2 = this.h;
            if (oCRMaskFrameLayout2 != null) {
                oCRMaskFrameLayout2.LIZ();
            }
            l4();
            DuxImageView duxImageView = this.q;
            if (duxImageView != null) {
                duxImageView.setEnabled(false);
            }
            DuxImageView duxImageView2 = this.l;
            if (duxImageView2 != null) {
                duxImageView2.setEnabled(false);
            }
            LinearLayout linearLayout2 = this.f11724m;
            if (linearLayout2 != null) {
                linearLayout2.setEnabled(false);
            }
            LinearLayout linearLayout3 = this.o;
            if (linearLayout3 == null) {
                return;
            }
            linearLayout3.setEnabled(false);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CompletionBlock<InterfaceC807570VfM> completionBlock = y;
        if (completionBlock != null) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC807570VfM.class);
            InterfaceC807570VfM interfaceC807570VfM = (InterfaceC807570VfM) xBaseModelCreateXModel;
            interfaceC807570VfM.setStatus(Integer.valueOf(Status.BACK_CLOSE.getValue()));
            interfaceC807570VfM.setResult("");
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        }
        InterfaceC807590VfO interfaceC807590VfO = z;
        if (interfaceC807590VfO != null) {
            interfaceC807590VfO.LIZ("", Integer.valueOf(Status.BACK_CLOSE.getValue()), null);
        }
        finish();
    }

    public final void W3() {
        if (!EzPermission.isGranted(this, "android.permission.CAMERA")) {
            FrameLayout frameLayout = this.i;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            DuxImageView duxImageView = this.l;
            if (duxImageView != null) {
                duxImageView.setEnabled(false);
            }
            DuxImageView duxImageView2 = this.l;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.__res_0x7f084d61);
            }
            LinearLayout linearLayout = this.j;
            if (linearLayout != null) {
                linearLayout.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS393S0000000_35.get$arr$(51)));
            }
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(this, TokenCert.Companion.with("bpea-life_id_card_ocr_request_camera_permission"));
        ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity$checkCameraPermission$2
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z2, List<String> list, List<String> list2) {
                DuxAlertDialog duxAlertDialog;
                Integer num;
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                if (z2) {
                    FrameLayout frameLayout2 = this.a.i;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(8);
                    }
                    DuxImageView duxImageView3 = this.a.l;
                    if (duxImageView3 != null) {
                        duxImageView3.setEnabled(true);
                    }
                    DuxImageView duxImageView4 = this.a.l;
                    if (duxImageView4 != null) {
                        duxImageView4.setImageResource(R.drawable.__res_0x7f084d62);
                    }
                    final OCRCameraHelper oCRCameraHelper = this.a.r;
                    oCRCameraHelper.getClass();
                    try {
                        String[] cameraIdList = ((CameraManager) oCRCameraHelper.LIZIZ.getValue()).getCameraIdList();
                        int length = cameraIdList.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            String str = cameraIdList[i];
                            CameraCharacteristics cameraCharacteristics = ((CameraManager) oCRCameraHelper.LIZIZ.getValue()).getCameraCharacteristics(str);
                            oCRCameraHelper.LJI = cameraCharacteristics;
                            if (cameraCharacteristics == null || (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)) == null || num.intValue() != 1) {
                                i++;
                            } else if (str != null) {
                                Camera2Entry.Companion.openCamera((CameraManager) oCRCameraHelper.LIZIZ.getValue(), str, new CameraDevice.StateCallback() { // from class: X.0w2Q
                                    public AsyncContext _async_context;

                                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                                    public final void onOpened(CameraDevice cameraDevice) {
                                        Object[] objArr = {cameraDevice};
                                        if (!(HeliosOptimize.shouldSkip(100200, this, objArr) | HeliosOptimize.shouldSkip(100200, this))) {
                                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                                            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/camera2/CameraDevice;)V");
                                            extraInfo.setHashTokenValue(2053724711);
                                            extraInfo.psm = 0;
                                            if (heliosApiHook.preInvoke(100200, "com/ss/android/ugc/aweme/poi/ocr/utils/OCRCameraHelper$openCamera$1$1", "onOpened", this, objArr, "void", extraInfo).isIntercept()) {
                                                return;
                                            }
                                        }
                                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                        try {
                                            LIZ(cameraDevice);
                                        } finally {
                                            CallbackContextCarrier.restore(zReplay);
                                        }
                                    }

                                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                                    public final void onDisconnected(CameraDevice camera) {
                                        Intrinsics.checkNotNullParameter(camera, "camera");
                                        Camera2Entry.Companion.close(camera, TokenCert.Companion.with("bpea-life_id_card_ocr_use_camera"));
                                        oCRCameraHelper.LJII = null;
                                    }

                                    public final void LIZ(CameraDevice camera) {
                                        Unit unit;
                                        Intrinsics.checkNotNullParameter(camera, "camera");
                                        final OCRCameraHelper oCRCameraHelper2 = oCRCameraHelper;
                                        oCRCameraHelper2.LJII = camera;
                                        if (oCRCameraHelper2.LJ != null && oCRCameraHelper2.LJI != null) {
                                            try {
                                                ArrayList arrayList = new ArrayList();
                                                TextureView textureView = oCRCameraHelper2.LJ;
                                                Intrinsics.checkNotNull(textureView);
                                                Display display = textureView.getDisplay();
                                                Intrinsics.checkNotNullExpressionValue(display, "getDisplay(...)");
                                                CameraCharacteristics cameraCharacteristics2 = oCRCameraHelper2.LJI;
                                                Intrinsics.checkNotNull(cameraCharacteristics2);
                                                Size sizeLIZ = C1769480w2R.LIZ(display, cameraCharacteristics2, 35);
                                                ImageReader imageReaderNewInstance = ImageReader.newInstance(sizeLIZ.getWidth(), sizeLIZ.getHeight(), 35, 3);
                                                Surface surface = imageReaderNewInstance.getSurface();
                                                Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                                                arrayList.add(surface);
                                                oCRCameraHelper2.LJIIIIZZ = imageReaderNewInstance;
                                                TextureView textureView2 = oCRCameraHelper2.LJ;
                                                Intrinsics.checkNotNull(textureView2);
                                                Display display2 = textureView2.getDisplay();
                                                Intrinsics.checkNotNullExpressionValue(display2, "getDisplay(...)");
                                                CameraCharacteristics cameraCharacteristics3 = oCRCameraHelper2.LJI;
                                                Intrinsics.checkNotNull(cameraCharacteristics3);
                                                Size sizeLIZ2 = C1769480w2R.LIZ(display2, cameraCharacteristics3, 256);
                                                ImageReader imageReaderNewInstance2 = ImageReader.newInstance(sizeLIZ2.getWidth(), sizeLIZ2.getHeight(), 256, 1);
                                                Surface surface2 = imageReaderNewInstance2.getSurface();
                                                Intrinsics.checkNotNullExpressionValue(surface2, "getSurface(...)");
                                                arrayList.add(surface2);
                                                oCRCameraHelper2.LJIIIZ = imageReaderNewInstance2;
                                                TextureView textureView3 = oCRCameraHelper2.LJ;
                                                Intrinsics.checkNotNull(textureView3);
                                                Display display3 = textureView3.getDisplay();
                                                Intrinsics.checkNotNullExpressionValue(display3, "getDisplay(...)");
                                                CameraCharacteristics cameraCharacteristics4 = oCRCameraHelper2.LJI;
                                                Intrinsics.checkNotNull(cameraCharacteristics4);
                                                Size sizeLIZIZ = C1769480w2R.LIZIZ(display3, cameraCharacteristics4, SurfaceHolder.class);
                                                TextureView textureView4 = oCRCameraHelper2.LJ;
                                                Intrinsics.checkNotNull(textureView4);
                                                SurfaceTexture surfaceTexture = textureView4.getSurfaceTexture();
                                                if (surfaceTexture != null) {
                                                    surfaceTexture.setDefaultBufferSize(sizeLIZIZ.getWidth(), sizeLIZIZ.getHeight());
                                                }
                                                Surface surface3 = new Surface(surfaceTexture);
                                                arrayList.add(surface3);
                                                oCRCameraHelper2.LJFF = surface3;
                                                CameraDevice cameraDevice = oCRCameraHelper2.LJII;
                                                if (cameraDevice != null) {
                                                    cameraDevice.createCaptureSession(arrayList, new CameraCaptureSession.StateCallback() { // from class: X.0w2P
                                                        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                                                        public final void onConfigureFailed(CameraCaptureSession session) {
                                                            Intrinsics.checkNotNullParameter(session, "session");
                                                        }

                                                        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                                                        public final void onConfigured(CameraCaptureSession session) {
                                                            CaptureRequest.Builder builderCreateCaptureRequest;
                                                            Intrinsics.checkNotNullParameter(session, "session");
                                                            final OCRCameraHelper oCRCameraHelper3 = oCRCameraHelper2;
                                                            oCRCameraHelper3.LJIIJ = session;
                                                            try {
                                                                ImageReader imageReader = oCRCameraHelper3.LJIIIIZZ;
                                                                if (imageReader != null) {
                                                                    imageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: X.0vxT
                                                                        @Override // android.media.ImageReader.OnImageAvailableListener
                                                                        public final void onImageAvailable(ImageReader imageReader2) {
                                                                            OCRCameraHelper oCRCameraHelper4 = oCRCameraHelper3;
                                                                            try {
                                                                                Image imageAcquireLatestImage = imageReader2.acquireLatestImage();
                                                                                if (imageAcquireLatestImage == null) {
                                                                                    return;
                                                                                }
                                                                                if (oCRCameraHelper4.LJIIJJI != null) {
                                                                                    YuvImage yuvImage = new YuvImage(C1766380vxR.LIZ(imageAcquireLatestImage), 17, imageAcquireLatestImage.getWidth(), imageAcquireLatestImage.getHeight(), null);
                                                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                                                    yuvImage.compressToJpeg(new Rect(0, 0, imageAcquireLatestImage.getWidth(), imageAcquireLatestImage.getHeight()), 100, byteArrayOutputStream);
                                                                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                                                    byteArrayOutputStream.close();
                                                                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(byteArray, 0, byteArray.length);
                                                                                    Function1<? super Bitmap, Unit> function1 = oCRCameraHelper4.LJIIJJI;
                                                                                    if (function1 != null) {
                                                                                        Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                                                                                        function1.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                                                                                    }
                                                                                    oCRCameraHelper4.LJIIJJI = null;
                                                                                }
                                                                                imageAcquireLatestImage.close();
                                                                                kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
                                                                            } catch (Throwable th) {
                                                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.oc.ut.OCRCameraHelper$sendPreviewRequest$1$1$1", "oimava", "java/lang/Throwable", ProfileManager.VERSION);
                                                                                kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                                            }
                                                                        }
                                                                    }, oCRCameraHelper3.LIZLLL);
                                                                }
                                                                CameraDevice cameraDevice2 = oCRCameraHelper3.LJII;
                                                                CaptureRequest.Builder builder = null;
                                                                if (cameraDevice2 != null && (builderCreateCaptureRequest = cameraDevice2.createCaptureRequest(1)) != null) {
                                                                    Surface surface4 = oCRCameraHelper3.LJFF;
                                                                    if (surface4 != null) {
                                                                        builderCreateCaptureRequest.addTarget(surface4);
                                                                    }
                                                                    ImageReader imageReader2 = oCRCameraHelper3.LJIIIIZZ;
                                                                    if (imageReader2 != null) {
                                                                        builderCreateCaptureRequest.addTarget(imageReader2.getSurface());
                                                                    }
                                                                    CameraCaptureSession cameraCaptureSession = oCRCameraHelper3.LJIIJ;
                                                                    if (cameraCaptureSession != null) {
                                                                        cameraCaptureSession.setRepeatingRequest(builderCreateCaptureRequest.build(), null, oCRCameraHelper3.LIZLLL);
                                                                    }
                                                                    builder = builderCreateCaptureRequest;
                                                                }
                                                                kotlin.Result.m1866constructorimpl(builder);
                                                            } catch (Throwable th) {
                                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.oc.ut.ocr1", "senpre4re", "java/lang/Throwable", ProfileManager.VERSION);
                                                                kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                            }
                                                        }
                                                    }, oCRCameraHelper2.LIZLLL);
                                                    unit = Unit.INSTANCE;
                                                } else {
                                                    unit = null;
                                                }
                                                kotlin.Result.m1866constructorimpl(unit);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.oc.ut.ocr1", "ccapses", "java/lang/Throwable", ProfileManager.VERSION);
                                                kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }
                                    }

                                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                                    public final void onError(CameraDevice camera, int i2) {
                                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                        try {
                                            Intrinsics.checkNotNullParameter(camera, "camera");
                                            Camera2Entry.Companion.close(camera, TokenCert.Companion.with("bpea-life_id_card_ocr_use_camera"));
                                            oCRCameraHelper.LJII = null;
                                        } finally {
                                            CallbackContextCarrier.restore(zReplay);
                                        }
                                    }
                                }, oCRCameraHelper.LIZLLL, TokenCert.Companion.with("bpea-life_id_card_ocr_use_camera"));
                            }
                        }
                        kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.oc.ut.ocr1", "opcam", "java/lang/Throwable", ProfileManager.VERSION);
                        kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 0);
                    if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo != null && kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("has_show_ocr_guide_info", false)) {
                        this.a.k4();
                        return;
                    }
                    this.a.h4();
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 0);
                    if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 == null) {
                        return;
                    }
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.storeBoolean("has_show_ocr_guide_info", true);
                    return;
                }
                LifeServiceOCRScanActivity lifeServiceOCRScanActivity = this.a;
                if (lifeServiceOCRScanActivity.f11725t == null) {
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(lifeServiceOCRScanActivity);
                    duxAlertDialogBuilder.title(this.a.getString(R.string.__res_0x7f116a42));
                    duxAlertDialogBuilder.message(this.a.getString(R.string.__res_0x7f116a41));
                    String string = this.a.getString(R.string.__res_0x7f116a49);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    duxAlertDialogBuilder.negativeButton(string, AFLambdaS417S0000000_4.get$arr$(102));
                    String string2 = this.a.getString(R.string.__res_0x7f116a4a);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    duxAlertDialogBuilder.positiveButton(string2, new ALambdaS939S0100000_2(this.a, 61));
                    lifeServiceOCRScanActivity.f11725t = duxAlertDialogBuilder.build();
                }
                DuxAlertDialog duxAlertDialog2 = this.a.f11725t;
                if (duxAlertDialog2 != null && !duxAlertDialog2.isShowing() && (duxAlertDialog = this.a.f11725t) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialog);
                }
            }
        });
    }

    public final void c4() {
        LinearLayout linearLayout;
        OCRMaskFrameLayout oCRMaskFrameLayout = this.h;
        if (oCRMaskFrameLayout != null && (linearLayout = oCRMaskFrameLayout.j) != null && linearLayout.getVisibility() == 0) {
            OCRMaskFrameLayout oCRMaskFrameLayout2 = this.h;
            if (oCRMaskFrameLayout2 != null) {
                LinearLayout linearLayout2 = oCRMaskFrameLayout2.j;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                LinearLayout linearLayout3 = oCRMaskFrameLayout2.i;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(null);
                }
            }
            k4();
            DuxImageView duxImageView = this.q;
            if (duxImageView != null) {
                duxImageView.setEnabled(true);
            }
            DuxImageView duxImageView2 = this.l;
            if (duxImageView2 != null) {
                duxImageView2.setEnabled(true);
            }
            LinearLayout linearLayout4 = this.f11724m;
            if (linearLayout4 != null) {
                linearLayout4.setEnabled(true);
            }
            LinearLayout linearLayout5 = this.o;
            if (linearLayout5 != null) {
                linearLayout5.setEnabled(true);
            }
        }
    }

    public final void j4() {
        DuxImageView questionIcon;
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        String string = getString(R.string.__res_0x7f116a50);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.__res_0x7f0d0c5d, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text)).setText(string);
        PopupToast popupToast = new PopupToast(this, viewInflate);
        popupToast.LIZ();
        popupToast.showToast();
        try {
            if (!popupToast.LJIIIZ && (doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fnp)) != null && doubleColorBallAnimationView.LIZJ()) {
                doubleColorBallAnimationView.setVisibility(0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.oc.ut.uiu2", "sloatoa", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.x = popupToast;
        OCRMaskFrameLayout oCRMaskFrameLayout = this.h;
        if (oCRMaskFrameLayout != null && (questionIcon = oCRMaskFrameLayout.getQuestionIcon()) != null) {
            questionIcon.setEnabled(false);
        }
        DuxImageView duxImageView = this.l;
        if (duxImageView != null) {
            duxImageView.setEnabled(false);
        }
        LinearLayout linearLayout = this.o;
        if (linearLayout != null) {
            linearLayout.setEnabled(false);
        }
        LinearLayout linearLayout2 = this.f11724m;
        if (linearLayout2 != null) {
            linearLayout2.setEnabled(false);
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity$startCountDownTime$1] */
    public final void k4() {
        int iIntValue;
        float fFloatValue;
        if (this.c) {
            return;
        }
        if (this.v == null) {
            C778740UZx.LIZ.getClass();
            C778730UZw c778730UZw = C778740UZx.LIZIZ;
            Integer numLIZLLL = c778730UZw.LIZLLL();
            if (numLIZLLL != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 30;
            }
            Float fLIZJ = c778730UZw.LIZJ();
            if (fLIZJ != null) {
                fFloatValue = fLIZJ.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            final long j = iIntValue * 1000;
            final long j2 = (long) (fFloatValue * 1000);
            this.v = new CountDownTimer(j, j2) { // from class: com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity$startCountDownTime$1
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ();
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ() {
                    DuxAlertDialog duxAlertDialog;
                    if (!this.LIZ.isFinishing()) {
                        LifeServiceOCRScanActivity lifeServiceOCRScanActivity = this.LIZ;
                        if (lifeServiceOCRScanActivity.s == null) {
                            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(lifeServiceOCRScanActivity);
                            duxAlertDialogBuilder.title(this.LIZ.getString(R.string.__res_0x7f116a4e));
                            duxAlertDialogBuilder.message(this.LIZ.getString(R.string.__res_0x7f116a4b));
                            String string = this.LIZ.getString(R.string.__res_0x7f116a4d);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            duxAlertDialogBuilder.positiveButton(string, new ALambdaS956S0100000_19(this.LIZ, 33));
                            String string2 = this.LIZ.getString(R.string.__res_0x7f116a4c);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            duxAlertDialogBuilder.negativeButton(string2, new ALambdaS956S0100000_19(this.LIZ, 34));
                            lifeServiceOCRScanActivity.s = duxAlertDialogBuilder.build();
                        }
                        DuxAlertDialog duxAlertDialog2 = this.LIZ.s;
                        if (duxAlertDialog2 != null && !duxAlertDialog2.isShowing() && (duxAlertDialog = this.LIZ.s) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialog);
                        }
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j3) {
                    LifeServiceOCRScanActivity lifeServiceOCRScanActivity = this.LIZ;
                    OCRCameraHelper oCRCameraHelper = lifeServiceOCRScanActivity.r;
                    ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(lifeServiceOCRScanActivity, 554);
                    oCRCameraHelper.getClass();
                    oCRCameraHelper.LJIIJJI = aLambdaS903S0100000_19;
                }
            };
        }
        LifeServiceOCRScanActivity$startCountDownTime$1 lifeServiceOCRScanActivity$startCountDownTime$1 = this.v;
        if (lifeServiceOCRScanActivity$startCountDownTime$1 != null) {
            CallbackContextCarrier.captureAndSet(lifeServiceOCRScanActivity$startCountDownTime$1);
            lifeServiceOCRScanActivity$startCountDownTime$1.start();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        OCRCameraHelper oCRCameraHelper = this.r;
        oCRCameraHelper.getClass();
        try {
            CameraCaptureSession cameraCaptureSession = oCRCameraHelper.LJIIJ;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.close();
            }
            oCRCameraHelper.LJIIJ = null;
            ImageReader imageReader = oCRCameraHelper.LJIIIZ;
            if (imageReader != null) {
                imageReader.close();
            }
            oCRCameraHelper.LJIIIZ = null;
            ImageReader imageReader2 = oCRCameraHelper.LJIIIIZZ;
            if (imageReader2 != null) {
                imageReader2.close();
            }
            oCRCameraHelper.LJIIIIZZ = null;
            CameraDevice cameraDevice = oCRCameraHelper.LJII;
            if (cameraDevice != null) {
                Camera2Entry.Companion.close(cameraDevice, TokenCert.Companion.with("bpea-life_id_card_ocr_use_camera"));
            }
            oCRCameraHelper.LJII = null;
            Surface surface = oCRCameraHelper.LJFF;
            if (surface != null) {
                surface.release();
            }
            oCRCameraHelper.LJFF = null;
            kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.oc.ut.ocr1", "clocam", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        l4();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.oc.lif9", "com_ss_android_ugc_aweme_poi_ocr_LifeServiceOCRScanActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.p.oc.lif9", "com_ss_android_ugc_aweme_poi_ocr_LifeServiceOCRScanActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3(Message msg) throws IOException {
        Bitmap bitmap;
        Uri uri;
        InputStream inputStreamOpenInputStream;
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        Object obj = null;
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
        Bitmap bitmap2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Object obj2 = msg.obj;
                    if (obj2 instanceof Uri) {
                        uri = (Uri) obj2;
                    } else {
                        uri = null;
                    }
                    Intrinsics.checkNotNullParameter(this, "context");
                    if (uri != null) {
                        try {
                            inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
                            try {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.oc.ut.ocr2", "reauritbit", "java/lang/Throwable", ProfileManager.VERSION);
                                    final Object objD4 = d4(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                                    TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: X.0wL0
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.a.Z3(3, objD4);
                                        }
                                    });
                                    return;
                                } finally {
                                    if (inputStreamOpenInputStream != null) {
                                        inputStreamOpenInputStream.close();
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            inputStreamOpenInputStream = null;
                        }
                        if (inputStreamOpenInputStream != null) {
                        }
                    }
                    final Object objD42 = d4(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                    TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: X.0wL0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.Z3(3, objD42);
                        }
                    });
                    return;
                }
                return;
            }
            Object obj3 = msg.obj;
            if (obj3 instanceof Bitmap) {
                bitmap2 = (Bitmap) obj3;
            }
            final Object objD43 = d4(C1780950wKw.LIZIZ(this.a, this.w, bitmap2));
            TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: X.0wKz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Z3(2, objD43);
                }
            });
            return;
        }
        Object obj4 = msg.obj;
        if (obj4 instanceof Bitmap) {
            bitmap = (Bitmap) obj4;
        } else {
            bitmap = null;
        }
        Object objD44 = d4(C1780950wKw.LIZIZ(this.a, this.w, bitmap));
        if (kotlin.Result.m1873isSuccessimpl(objD44)) {
            if (!kotlin.Result.m1872isFailureimpl(objD44)) {
                obj = objD44;
            }
            a4(1, (OCRResponse) obj);
        }
    }

    public final Object d4(Bitmap bitmap) {
        int iIntValue;
        int length;
        int iIntValue2;
        String strEncodeToString;
        try {
            C778740UZx.LIZ.getClass();
            C778730UZw c778730UZw = C778740UZx.LIZIZ;
            Integer numLIZIZ = c778730UZw.LIZIZ();
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 50;
            }
            byte[] bArrLIZ = C1780950wKw.LIZ(iIntValue * 1024, bitmap);
            if (bArrLIZ != null) {
                length = bArrLIZ.length;
            } else {
                length = 0;
            }
            Integer numLJ = c778730UZw.LJ();
            if (numLJ != null) {
                iIntValue2 = numLJ.intValue();
            } else {
                iIntValue2 = 90;
            }
            if (length > iIntValue2 * 1024) {
                strEncodeToString = "";
            } else {
                strEncodeToString = Base64.encodeToString(bArrLIZ, 2);
            }
            LifeServiceOCRApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(LifeServiceOCRApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            int i = this.b;
            Intrinsics.checkNotNull(strEncodeToString);
            OCRResponse oCRResponseBody = ((LifeServiceOCRApi) objCreate).fetchOCRResult(i, strEncodeToString).execute().body();
            kotlin.Result.m1866constructorimpl(oCRResponseBody);
            return oCRResponseBody;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.oc.lif9", "reocrres20ioaf1a", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01cf  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LifeServiceOCRScanActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void Z3(int i, Object obj) {
        String string;
        DuxImageView questionIcon;
        OCRMaskFrameLayout oCRMaskFrameLayout = this.h;
        if (oCRMaskFrameLayout != null && (questionIcon = oCRMaskFrameLayout.getQuestionIcon()) != null) {
            questionIcon.setEnabled(true);
        }
        DuxImageView duxImageView = this.l;
        if (duxImageView != null) {
            duxImageView.setEnabled(true);
        }
        LinearLayout linearLayout = this.o;
        if (linearLayout != null) {
            linearLayout.setEnabled(true);
        }
        LinearLayout linearLayout2 = this.f11724m;
        if (linearLayout2 != null) {
            linearLayout2.setEnabled(true);
        }
        PopupToast popupToast = this.x;
        if (popupToast != null) {
            popupToast.dismiss();
        }
        ApiServerException apiServerException = null;
        if (kotlin.Result.m1873isSuccessimpl(obj)) {
            if (kotlin.Result.m1872isFailureimpl(obj)) {
                obj = null;
            }
            a4(i, (OCRResponse) obj);
            return;
        }
        Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl instanceof ApiServerException) {
            apiServerException = (ApiServerException) thM1869exceptionOrNullimpl;
        }
        Drawable drawable = ContextCompat.getDrawable(this, R.drawable.__res_0x7f08300d);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, -1);
            if (apiServerException == null || (string = apiServerException.getErrorMsg()) == null) {
                string = getString(R.string.__res_0x7f116a4f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            DuxToast.showToast(this, string, drawableMutate);
        }
        k4();
    }

    public final void a4(int i, OCRResponse oCRResponse) {
        if (oCRResponse == null) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(this.g, null);
        this.f.quitSafely();
        CompletionBlock<InterfaceC807570VfM> completionBlock = y;
        if (completionBlock != null) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC807570VfM.class);
            InterfaceC807570VfM interfaceC807570VfM = (InterfaceC807570VfM) xBaseModelCreateXModel;
            interfaceC807570VfM.setFrom(Integer.valueOf(i));
            interfaceC807570VfM.setStatus(Integer.valueOf(Status.SUCCESS.getValue()));
            interfaceC807570VfM.setResult(oCRResponse.getData());
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        }
        InterfaceC807590VfO interfaceC807590VfO = z;
        if (interfaceC807590VfO != null) {
            interfaceC807590VfO.LIZ(oCRResponse.getData(), Integer.valueOf(Status.SUCCESS.getValue()), Integer.valueOf(i));
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("LifeServiceOCRScanActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            if (i2 == 0) {
                k4();
            }
        } else if (i == 1001 && intent != null) {
            j4();
            this.g.obtainMessage(3, intent.getData()).sendToTarget();
        }
        SceneContextTracker.pop(zPush);
    }
}
