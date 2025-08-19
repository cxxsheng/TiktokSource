package com.ss.android.ugc.aweme.qrcode.view;

import X.C03GZ;
import X.C0XNL;
import X.C1354110lEU;
import X.C14L8;
import X.C1HKV;
import X.C2360181HKj;
import X.C2360201HKl;
import X.C2360451HLk;
import X.C3121012u;
import X.C790370Usi;
import X.InterfaceC1224240hr1;
import X.InterfaceC2360231HKo;
import X.InterfaceC2360241HKp;
import X.InterfaceC2360261HKr;
import X.SurfaceHolderCallbackC2360191HKk;
import Y.ACallableS437S0100000_51;
import Y.ACallableS74S0300000_51;
import Y.AContinuationS695S0100000_51;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.qrcode.experiment.ScanCodeSettings;
import com.ss.android.ugc.aweme.qrcode.utils.ScanLoggerImpl;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.camera.AVCameraParams;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVScanSettings;
import com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import defpackage.v2;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ScanSurfaceView extends SurfaceView implements InterfaceC1224240hr1, ByteXGenericLifecycleObserver {
    public long a;
    public IQRCodeScanner b;
    public final AtomicBoolean c;
    public boolean d;
    public Function0<Unit> e;
    public LifecycleOwner f;
    public String g;
    public boolean h;
    public InterfaceC2360231HKo i;
    public int j;
    public boolean k;
    public C790370Usi l;

    /* renamed from: m, reason: collision with root package name */
    public final ScanLoggerImpl f11939m;

    public ScanSurfaceView() {
        throw null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public void setPresenter(InterfaceC2360261HKr presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
    }

    public final int getMCameraPosition() {
        return this.j;
    }

    public final InterfaceC2360231HKo getMISurfaceLifeCycle() {
        return this.i;
    }

    public final boolean getMIsActivityPaused() {
        return this.k;
    }

    public final boolean getMIsSurfaceCreated() {
        return this.h;
    }

    @Override // X.InterfaceC1224240hr1
    public final void closeCamera() {
        this.f11939m.LIZ("ScanSurfaceView,closeCamera");
        IQRCodeScanner iQRCodeScanner = this.b;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.closeCamera();
        }
    }

    public final int getRealCameraPosition() {
        IQRCodeScanner iQRCodeScanner = this.b;
        if (iQRCodeScanner != null) {
            return iQRCodeScanner.getCameraPosition();
        }
        return 0;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        SurfaceHolder holder = getHolder();
        SurfaceHolderCallbackC2360191HKk surfaceHolderCallbackC2360191HKk = new SurfaceHolderCallbackC2360191HKk(this);
        CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC2360191HKk);
        holder.addCallback(surfaceHolderCallbackC2360191HKk);
        C2360451HLk.LIZIZ.LIZ("ScanSurfaceView, scanSurfaceView onCreate");
        LJ(null, "onCreate");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.k = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = jCurrentTimeMillis;
        IQRCodeScanner iQRCodeScanner = this.b;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.setCloseCameraInfoCallbackTime(jCurrentTimeMillis, System.currentTimeMillis());
            iQRCodeScanner.closeCamera();
        }
    }

    public final void LJFF() {
        long jCurrentTimeMillis;
        if (System.currentTimeMillis() - C1HKV.LIZIZ() > Long.MAX_VALUE) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - C1HKV.LIZIZ();
        }
        String str = this.g;
        boolean z = this.d;
        C14L8.LIZ(z ? 1 : 0, jCurrentTimeMillis, str, C1HKV.LIZ.getBoolean(C1HKV.LJFF, false));
    }

    public final void LJI() {
        ScanLoggerImpl scanLoggerImpl = this.f11939m;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanSurfaceView, openCamera -> openCameraWithPosition, ");
        sb.append(this.j);
        scanLoggerImpl.LIZ(StringBuilderCache.release(sb));
        IQRCodeScanner iQRCodeScanner = this.b;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.openCameraWithPosition(this.j);
        }
    }

    public final void LJIIJ() {
        C2360451HLk.LIZIZ.getClass();
        C2360451HLk.LIZJ.LIZ("ScanSurfaceView, call start scan");
        if (this.b == null) {
            LJ(null, "startScan");
        }
        ACallableS74S0300000_51 aCallableS74S0300000_51 = new ACallableS74S0300000_51(this, new AVCameraParams(AppContextManager.INSTANCE.getApplicationContext(), 1), LIZJ(false), 3);
        ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
        Task.call(aCallableS74S0300000_51, executorService).continueWith(new AContinuationS695S0100000_51(this, 14), executorService);
    }

    public final C1354110lEU getQrScannerVM() {
        Fragment fragment;
        LifecycleOwner lifecycleOwner = this.f;
        if (!(lifecycleOwner instanceof Fragment) || (fragment = (Fragment) lifecycleOwner) == null || fragment.getActivity() == null || fragment.isDetached()) {
            return null;
        }
        return (C1354110lEU) ViewModelProviders.of(fragment).get(C1354110lEU.class);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C14L8.LIZ = 0;
        if ((!TextUtils.equals(this.g, "qr_code_detail") && !C3121012u.LIZ) || C3121012u.LIZ) {
            LJFF();
        }
        Task.callInBackground(new ACallableS437S0100000_51(this, 10));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        Fragment fragment;
        MutableLiveData<Boolean> mutableLiveData;
        LifecycleOwner lifecycleOwner = this.f;
        if (lifecycleOwner instanceof Fragment) {
            fragment = (Fragment) lifecycleOwner;
        } else {
            fragment = null;
        }
        if (fragment != null && fragment.isHidden()) {
            return;
        }
        this.k = false;
        C790370Usi c790370Usi = this.l;
        if (c790370Usi == null || (mutableLiveData = c790370Usi.c) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            LJI();
        }
        this.f11939m.LIZ("ScanSurfaceView, removeCloseCameraVerification");
        IQRCodeScanner iQRCodeScanner = this.b;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.removeCloseCameraVerification(this);
        }
    }

    @Override // X.InterfaceC1224240hr1
    public final int switchFrontRearCamera() {
        int i;
        if (this.j != 0) {
            i = 0;
        } else {
            i = 1;
        }
        ScanLoggerImpl scanLoggerImpl = this.f11939m;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanSurfaceView,switchFrontRearCamera -> openCameraWithPosition, ");
        sb.append(i);
        scanLoggerImpl.LIZ(StringBuilderCache.release(sb));
        LJII(i);
        return this.j;
    }

    public final void setMCameraPosition(int i) {
        this.j = i;
    }

    public final void setMISurfaceLifeCycle(InterfaceC2360231HKo interfaceC2360231HKo) {
        this.i = interfaceC2360231HKo;
    }

    public final void setMIsActivityPaused(boolean z) {
        this.k = z;
    }

    public final void setMIsSurfaceCreated(boolean z) {
        this.h = z;
    }

    public final void LJIIJJI(float f) {
        IQRCodeScanner iQRCodeScanner = this.b;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.zoomByRatio(f);
        }
    }

    public final void LIZIZ(Long l) {
        long jLongValue;
        IQRCodeScanner iQRCodeScanner = this.b;
        if (iQRCodeScanner != null) {
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 65536;
            }
            iQRCodeScanner.enableCameraScan(true, jLongValue);
        }
    }

    public final AVScanSettings LIZJ(boolean z) {
        AVScanSettings aVScanSettings = new AVScanSettings();
        if (z) {
            aVScanSettings.width = OpenOptimizeTakePhotoMaxH.OPTION_H;
            aVScanSettings.height = OpenOptimizeTakePhotoMaxW.OPTION_W;
            aVScanSettings.buildChainFlag = 1;
            aVScanSettings.detectModelDir = "";
            return aVScanSettings;
        }
        aVScanSettings.width = UIUtils.getScreenWidth(getContext());
        aVScanSettings.height = OpenOptimizeTakePhotoMaxW.OPTION_W;
        aVScanSettings.detectRectLeft = 0.0f;
        aVScanSettings.detectRectTop = 0.0f;
        aVScanSettings.detectRectWidth = 1.0f;
        aVScanSettings.detectRectHeight = 1.0f;
        aVScanSettings.detectRequirement = 65536L;
        aVScanSettings.buildChainFlag = 1;
        aVScanSettings.enableDetectRect = true;
        return aVScanSettings;
    }

    public final void LJII(int i) {
        int cameraPosition;
        if (i != -1 && !this.k) {
            ScanLoggerImpl scanLoggerImpl = this.f11939m;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ScanSurfaceView,openCameraWithPosition, ");
            sb.append(i);
            scanLoggerImpl.LIZ(StringBuilderCache.release(sb));
            IQRCodeScanner iQRCodeScanner = this.b;
            if (iQRCodeScanner != null) {
                iQRCodeScanner.openCameraWithPosition(i);
            }
            IQRCodeScanner iQRCodeScanner2 = this.b;
            if (iQRCodeScanner2 != null) {
                cameraPosition = iQRCodeScanner2.getCameraPosition();
            } else {
                cameraPosition = 0;
            }
            this.j = cameraPosition;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.v.ScanSurfaceView", "com_ss_android_ugc_aweme_qrcode_view_ScanSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final synchronized void LIZ(final InterfaceC2360241HKp interfaceC2360241HKp) {
        C2360451HLk c2360451HLk = C2360451HLk.LIZIZ;
        c2360451HLk.LIZ("ScanSurfaceView, prepare createQRCodeScanner");
        if (this.c.get()) {
            c2360451HLk.LIZ("ScanSurfaceView, prepare createQRCodeScanner, already create");
            IQRCodeScanner iQRCodeScanner = this.b;
            if (iQRCodeScanner != null && interfaceC2360241HKp != null) {
                interfaceC2360241HKp.LIZ(iQRCodeScanner);
            }
            return;
        }
        Fragment fragment = null;
        if (C3121012u.LIZ) {
            this.f11939m.LIZ("ScanSurfaceView, IExternalService -> getScanner");
            Context context = getContext();
            if (context != null) {
                IAVCameraService iAVCameraServiceCameraService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
                SurfaceHolder holder = getHolder();
                TokenCert.Companion companion = TokenCert.Companion;
                iAVCameraServiceCameraService.getScanner(true, context, holder, companion.with("bpea-scan_qr_code_open_camera_new"), companion.with("bpea-scan_qr_code_close_camera_new"), new IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner>() { // from class: X.1HKm
                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService.IAVCameraReadyCallback
                    public final void finish(IQRCodeScanner iQRCodeScanner2) {
                        C1354110lEU qrScannerVM;
                        IQRCodeScanner iQRCodeScanner3 = iQRCodeScanner2;
                        if (iQRCodeScanner3 != null) {
                            ScanSurfaceView scanSurfaceView = this;
                            LifecycleOwner lifecycleOwner = scanSurfaceView.f;
                            if ((lifecycleOwner instanceof Fragment) && lifecycleOwner != null && (qrScannerVM = scanSurfaceView.getQrScannerVM()) != null) {
                                qrScannerVM.a.setValue(iQRCodeScanner3);
                            }
                            ScanSurfaceView scanSurfaceView2 = this;
                            scanSurfaceView2.b = iQRCodeScanner3;
                            scanSurfaceView2.c.set(true);
                            InterfaceC2360241HKp interfaceC2360241HKp2 = interfaceC2360241HKp;
                            if (interfaceC2360241HKp2 != null) {
                                interfaceC2360241HKp2.LIZ(iQRCodeScanner3);
                            }
                        }
                    }
                });
            }
        } else {
            Context context2 = getContext();
            if (context2 != null) {
                this.f11939m.LIZ("ScanSurfaceView, IExternalService -> getScannerForQR");
                IAVCameraService iAVCameraServiceCameraService2 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
                SurfaceHolder holder2 = getHolder();
                TokenCert.Companion companion2 = TokenCert.Companion;
                TokenCert tokenCertWith = companion2.with("bpea-scan_qr_code_open_camera_optimize");
                TokenCert tokenCertWith2 = companion2.with("bpea-scan_qr_code_close_camera_optimize");
                IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner> iAVCameraReadyCallback = new IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner>() { // from class: X.1HKn
                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService.IAVCameraReadyCallback
                    public final void finish(IQRCodeScanner iQRCodeScanner2) {
                        C1354110lEU qrScannerVM;
                        IQRCodeScanner iQRCodeScanner3 = iQRCodeScanner2;
                        if (iQRCodeScanner3 != null) {
                            ScanSurfaceView scanSurfaceView = this;
                            LifecycleOwner lifecycleOwner = scanSurfaceView.f;
                            if ((lifecycleOwner instanceof Fragment) && lifecycleOwner != null && (qrScannerVM = scanSurfaceView.getQrScannerVM()) != null) {
                                qrScannerVM.a.setValue(iQRCodeScanner3);
                            }
                            ScanSurfaceView scanSurfaceView2 = this;
                            scanSurfaceView2.b = iQRCodeScanner3;
                            scanSurfaceView2.c.set(true);
                            InterfaceC2360241HKp interfaceC2360241HKp2 = interfaceC2360241HKp;
                            if (interfaceC2360241HKp2 != null) {
                                interfaceC2360241HKp2.LIZ(iQRCodeScanner3);
                            }
                        }
                    }
                };
                LifecycleOwner lifecycleOwner = this.f;
                if (lifecycleOwner instanceof Fragment) {
                    fragment = (Fragment) lifecycleOwner;
                }
                iAVCameraServiceCameraService2.getScannerForQR(context2, holder2, tokenCertWith, tokenCertWith2, iAVCameraReadyCallback, fragment);
            }
        }
    }

    public ScanSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.c = new AtomicBoolean(false);
        C2360451HLk.LIZIZ.getClass();
        this.f11939m = C2360451HLk.LJFF;
    }

    public final void LJIIIZ(String picturePath, AVScanSettings settings) {
        Intrinsics.checkNotNullParameter(picturePath, "picturePath");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.f11939m.LIZ("ScanSurfaceView, startPicScan");
        IQRCodeScanner iQRCodeScanner = this.b;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.startPicScan(picturePath, settings, 1000L);
        }
    }

    public final void LJ(C2360201HKl c2360201HKl, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C2360451HLk c2360451HLk = C2360451HLk.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanSurfaceView, initQRCodeScanner from=");
        sb.append(from);
        c2360451HLk.LIZ(StringBuilderCache.release(sb));
        this.c.set(false);
        C2360181HKj.LIZJ(false);
        C2360181HKj.LIZ.storeBoolean(C2360181HKj.LIZJ, false);
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        asyncServiceAsyncSpi.withDialog(context);
        asyncServiceAsyncSpi.execute(new ALambdaS523S0200000_51(c2360201HKl, this, 46));
    }

    public final void LJIIIIZZ(IQRCodeScanner.OnEnigmaScanListener onEnigmaScanListener, IMessageCenter.Listener listener) {
        if (onEnigmaScanListener != null) {
            IQRCodeScanner iQRCodeScanner = this.b;
            if (iQRCodeScanner != null) {
                iQRCodeScanner.setScanListener(onEnigmaScanListener);
            }
            if (listener == null) {
                return;
            }
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).legacyService().legacyEffectSDKService().messageCenter().removeListener(listener);
            return;
        }
        IQRCodeScanner iQRCodeScanner2 = this.b;
        if (iQRCodeScanner2 != null) {
            iQRCodeScanner2.setScanListener(null);
        }
        if (listener == null) {
            return;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).legacyService().legacyEffectSDKService().messageCenter().addListener(listener);
    }

    @Override // X.InterfaceC1224240hr1
    public final void shotScreenForTakePhoto(int i, int i2, IQRCodeScanner.OnShotScreenCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f11939m.LIZ("ScanSurfaceView, shotScreenForTakePhoto");
        IQRCodeScanner iQRCodeScanner = this.b;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.shotScreenForTakePhoto(i, i2, callback);
        }
    }

    public final void LIZLLL(Function0<Unit> finishEvent, LifecycleOwner lifecycleOwner, String str) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(finishEvent, "finishEvent");
        if (lifecycleOwner != null) {
            this.f = lifecycleOwner;
        }
        this.e = finishEvent;
        this.g = str;
        if (lifecycleOwner != null) {
            Lifecycle lifecycle = lifecycleOwner.getLifecycle();
            if (lifecycle != null) {
                lifecycle.addObserver(this);
            }
            if (!ScanCodeSettings.LIZ().LIZ()) {
                Context context = getContext();
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                C790370Usi c790370Usi = new C790370Usi(fragmentActivity, lifecycleOwner);
                c790370Usi.c.observe(lifecycleOwner, new C03GZ(new ALambdaS523S0200000_51(this, lifecycleOwner, 45)));
                this.l = c790370Usi;
                Lifecycle lifecycle2 = lifecycleOwner.getLifecycle();
                if (lifecycle2 != null) {
                    lifecycle2.addObserver(c790370Usi);
                }
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    supportFragmentManager.registerFragmentLifecycleCallbacks(c790370Usi.d, false);
                }
            }
        }
    }
}
