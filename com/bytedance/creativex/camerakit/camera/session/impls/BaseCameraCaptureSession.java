package com.bytedance.creativex.camerakit.camera.session.impls;

import X.C0RA8;
import X.C1773190w8Q;
import X.C703910RcY;
import X.C704430RdO;
import X.C704530RdY;
import X.C704580Rdd;
import X.C705490Rf6;
import X.InterfaceC1767010vyS;
import X.InterfaceC1767150vyg;
import X.InterfaceC1767270vys;
import X.InterfaceC699930RQu;
import X.InterfaceC700340RSj;
import X.InterfaceC703850RcS;
import X.InterfaceC704500RdV;
import X.InterfaceC704850Re4;
import Y.AFunctionS449S0100000_16;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.impls.BaseCameraCaptureSession;
import com.bytedance.creativex.camerakit.camera.session.impls.SessionEventDispatcherWrapper;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.Enum;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS0S0202100_16;
import kotlin.jvm.internal.ALambdaS7S0202000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BaseCameraCaptureSession<KEY extends Enum<KEY>> implements InterfaceC700340RSj<KEY>, InterfaceC1767150vyg {
    public final C0RA8<KEY> LIZ;
    public final C704580Rdd LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final String LJIILLIIL;
    public int LJIIZILJ;
    public long LJIJ;
    public volatile int LJIJI;
    public final BehaviorSubject<Boolean> LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;

    @Override // X.InterfaceC704250Rd6
    public final int getCameraType() {
        return this.LJIJI;
    }

    @Override // X.InterfaceC700340RSj
    public final C0RA8<KEY> getKey() {
        return this.LIZ;
    }

    @Override // X.InterfaceC700340RSj
    public final void release() {
        LJI().getClass();
    }

    public final InterfaceC704850Re4 LJFF() {
        return (InterfaceC704850Re4) this.LJII.getValue();
    }

    public final SessionEventDispatcherWrapper LJI() {
        return (SessionEventDispatcherWrapper) this.LJIIJ.getValue();
    }

    @Override // X.InterfaceC704250Rd6
    public final void cameraScaleEnd() {
        this.LJIIL = false;
        this.LJIIJJI = false;
        getCameraController().LLILIL();
    }

    @Override // X.InterfaceC704250Rd6
    public final void clearZoom() {
        getCameraController().startZoom(0.0f);
        cameraScaleEnd();
    }

    @Override // X.InterfaceC704250Rd6
    public final InterfaceC704500RdV generateFirstOpenCameraListener() {
        if (this.LJIL) {
            return null;
        }
        return LJ();
    }

    public final ICameraController getCameraController() {
        return (ICameraController) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC700340RSj
    public final ICaptureSessionContext getSessionContext() {
        return this.LIZIZ.LJ.invoke();
    }

    @Override // X.InterfaceC704250Rd6
    public final boolean isCameraFacingFront() {
        if (LIZJ(false) != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC704250Rd6
    public final void switchCameraFacing() {
        int i = 0;
        if (LIZJ(false) != 1) {
            i = 1;
        }
        LJFF().LIZ(i);
    }

    @Override // X.InterfaceC700340RSj
    public final void LIZ() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIILLIIL);
        sb.append(" => active");
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.LJIJJ.onNext(Boolean.TRUE);
    }

    @Override // X.InterfaceC700340RSj
    public final void LIZIZ() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIILLIIL);
        sb.append(" => inactive");
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.LJIJJ.onNext(Boolean.FALSE);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0RdY] */
    public final C704530RdY LJ() {
        ?? r3 = new InterfaceC704500RdV(this) { // from class: X.0RdY
            public final /* synthetic */ BaseCameraCaptureSession<Enum<Object>> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LJIILLIIL);
                sb.append(" CameraOpenListener => onOpenSuccess");
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                this.LIZ.LJIJI = i;
                int iLIZJ = this.LIZ.LIZJ(true);
                C705720RfT.LIZ(iLIZJ, "camera_facing");
                this.LIZ.LJFF().LIZ(iLIZJ);
                this.LIZ.LJI().LIZIZ(iLIZJ);
                SessionEventDispatcherWrapper sessionEventDispatcherWrapperLJI = this.LIZ.LJI();
                sessionEventDispatcherWrapperLJI.getClass();
                new ALambdaS847S0100000_16(sessionEventDispatcherWrapperLJI, 39).invoke();
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String info) {
                Intrinsics.checkNotNullParameter(info, "info");
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LJIILLIIL);
                sb.append(" CameraOpenListener => onOpenFail [cameraType, errorCode, info] | [");
                sb.append(i);
                sb.append(", ");
                sb.append(i2);
                sb.append(", ");
                sb.append(info);
                sb.append(']');
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                this.LIZ.LJI().LJ(i, i2, info);
                SessionEventDispatcherWrapper sessionEventDispatcherWrapperLJI = this.LIZ.LJI();
                sessionEventDispatcherWrapperLJI.getClass();
                new ALambdaS847S0100000_16(sessionEventDispatcherWrapperLJI, 39).invoke();
            }
        };
        this.LJIL = true;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIILLIIL);
        sb.append(" generateOpenCameraListener => curIsOpenCameraListenersFirstGenerated:");
        sb.append(this.LJIL);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        return r3;
    }

    public final boolean LJIIIZ() {
        if (!getCameraController().LLJI()) {
            if (!this.LJIIL) {
                C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                Context applicationContext = CukaieManifest.LIZ().getApplicationContext();
                c1773190w8Q.getClass();
                C1773190w8Q.LIZ(R.string.__res_0x7f11b8ba, 1, applicationContext).LIZ();
                this.LJIIL = true;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC704250Rd6
    public final void switchCameraOnlyStoreFacing() {
        int i = 0;
        int iLIZJ = LJFF().LIZJ(false);
        if (iLIZJ != 1) {
            i = 1;
        }
        LJFF().LIZ(i);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIILLIIL);
        sb.append(" => camera_switch CameraModule switchFrontRearCameraOnlyStore originFacing: ");
        sb.append(iLIZJ);
        sb.append(", newFacing: ");
        sb.append(i);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
    }

    public final void LJIIIIZZ() {
        int i = this.LJIJI;
        if (i != 0) {
            if (i == 1 && !getCameraController().LLILZLL() && !this.LJIILIIL) {
                this.LJIILIIL = true;
                C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                Context applicationContext = CukaieManifest.LIZ().getApplicationContext();
                c1773190w8Q.getClass();
                C1773190w8Q.LIZ(R.string.__res_0x7f110f80, 1, applicationContext).LIZ();
                return;
            }
            return;
        }
        if (getCameraController().LLILZLL() || this.LJIILJJIL) {
            return;
        }
        this.LJIILJJIL = true;
        C1773190w8Q c1773190w8Q2 = CukaieToast.LJ;
        Context applicationContext2 = CukaieManifest.LIZ().getApplicationContext();
        c1773190w8Q2.getClass();
        C1773190w8Q.LIZ(R.string.__res_0x7f110f80, 1, applicationContext2).LIZ();
    }

    @Override // X.InterfaceC704250Rd6
    public final void setDragEnable(boolean z) {
        this.LJIIJJI = z;
    }

    @Override // X.InterfaceC704250Rd6
    public final void attachFirstOpenCameraListeners(boolean z) {
        if (this.LJIJJLI) {
            return;
        }
        LIZLLL(z);
    }

    @Override // X.InterfaceC704250Rd6
    public final void scaleCameraByRatio(float f) {
        this.LJIIJJI = true;
        LJIIIIZZ();
        if (LJIIIZ()) {
            return;
        }
        getCameraController().scaleCameraByRatio(f);
    }

    public final void LJII(String str) {
        if (this.LJIIZILJ != -1) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIILLIIL);
            sb.append(" => VEBlur # onCameraSwitched, enterFrom: ");
            sb.append(str);
            sb.append(" , actual remove blur, ratioIndex is ");
            sb.append(this.LJIIZILJ);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            ((IEffectController) this.LJFF.getValue()).removeVeBlurTrackWithIndex(this.LJIIZILJ);
            this.LJIIZILJ = -1;
        }
    }

    @Override // X.InterfaceC704250Rd6
    public final void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS) {
        getCameraController().setControllerCallback(interfaceC1767010vyS);
        ((IMediaController) this.LJI.getValue()).setControllerCallback(interfaceC1767010vyS);
        ((IAudioController) this.LJ.getValue()).setControllerCallback(interfaceC1767010vyS);
        ((IRecorderCallbackRegistry) this.LJIIIIZZ.getValue()).setControllerCallback(interfaceC1767010vyS);
    }

    @Override // X.InterfaceC704250Rd6
    public final int LIZJ(boolean z) {
        Integer num = getSessionContext().LIZ;
        if (num != null && this.LJIILL) {
            this.LJIILL = false;
            int iLIZIZ = LJFF().LIZIZ(num.intValue());
            LJFF().LIZ(iLIZIZ);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIILLIIL);
            sb.append(" => camera_switch CameraModule getCameraFacing incomeFacing: ");
            sb.append(num);
            sb.append(", fromInit:");
            sb.append(z);
            sb.append(", facing:");
            sb.append(iLIZIZ);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            return iLIZIZ;
        }
        return LJFF().LIZJ(z);
    }

    public final void LIZLLL(boolean z) {
        getCameraController().LLILZIL((InterfaceC1767270vys) this.LJIIIZ.getValue());
        getCameraController().LLILLJJLI(this);
        C703910RcY shakeFreeManager = this.LIZIZ.LIZJ;
        Intrinsics.checkNotNullParameter(shakeFreeManager, "shakeFreeManager");
        boolean z2 = false;
        if (shakeFreeManager.LIZLLL.LIZ(shakeFreeManager.LIZIZ, shakeFreeManager.LIZJ)) {
            boolean zLIZJ = C703910RcY.LIZJ(shakeFreeManager.LIZIZ);
            C703910RcY.LJFF = zLIZJ;
            C703910RcY.LJI = zLIZJ;
            ICameraController iCameraController = shakeFreeManager.LIZJ;
            if (zLIZJ && z) {
                z2 = true;
            }
            iCameraController.LLIZLLLIL(z2);
            shakeFreeManager.LIZIZ(!z);
        } else {
            C704430RdO.LIZ(shakeFreeManager.LIZIZ).LIZIZ(2);
            C703910RcY.LJFF = false;
            C703910RcY.LJI = false;
        }
        this.LJIJJLI = true;
    }

    @Override // X.InterfaceC704250Rd6
    public final void closeCamera(Cert cert, boolean z) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIILLIIL);
        sb.append(" => closeCamera");
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        SessionEventDispatcherWrapper sessionEventDispatcherWrapperLJI = LJI();
        sessionEventDispatcherWrapperLJI.getClass();
        new ALambdaS847S0100000_16(sessionEventDispatcherWrapperLJI, 38).invoke();
        getCameraController().LIZJ(cert, z);
    }

    @Override // X.InterfaceC704250Rd6
    public final boolean scaleCamera(float f, float f2) {
        SessionEventDispatcherWrapper sessionEventDispatcherWrapperLJI = LJI();
        boolean z = this.LJIIJJI;
        sessionEventDispatcherWrapperLJI.LJIIIIZZ(getCameraController().LLLIIIIL(), getCameraController().LJ(), z);
        if (this.LJIIJJI) {
            return true;
        }
        LJIIIIZZ();
        if (LJIIIZ()) {
            return true;
        }
        getCameraController().scaleCamera(f, f2);
        return true;
    }

    @Override // X.InterfaceC704250Rd6
    public final Observable<Bitmap> shotScreenAndBlur(final int i, final int i2) {
        Observable<Bitmap> observableObserveOn = Observable.create(new ObservableOnSubscribe(this) { // from class: com.bytedance.creativex.camerakit.camera.session.impls.BaseCameraCaptureSession.shotScreenAndBlur.1
            public final /* synthetic */ BaseCameraCaptureSession<KEY> LIZ;

            {
                this.LIZ = this;
            }

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Bitmap> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.LIZ.LIZIZ.LIZ.LIZJ()) {
                    ((IMediaController) this.LIZ.LJI.getValue()).LJJII(new ALambdaS7S0202000_16(i, i2, (int) this.LIZ, (ObservableEmitter) it, (ObservableEmitter<Bitmap>) 0));
                } else {
                    ((IMediaController) this.LIZ.LJI.getValue()).LJJLIIIJ(new ALambdaS0S0202100_16(i, i2, (int) this.LIZ, jCurrentTimeMillis, (long) it, (ObservableEmitter<Bitmap>) 0));
                }
            }
        }).timeout(500L, TimeUnit.MILLISECONDS).observeOn(Schedulers.io()).map(new AFunctionS449S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(7), 0)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // X.InterfaceC704250Rd6
    public final void switchWideMode(Cert cert, boolean z) {
        if (z) {
            int iLJ = getCameraController().LLILLL().LJ();
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIILLIIL);
            sb.append(" => VEBlur # SwitchWideMode, start add blur, ratioIndex is ");
            sb.append(this.LJIIZILJ);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            this.LJIIZILJ = ((IEffectController) this.LJFF.getValue()).addVeBlurTrackWithCameraIndex(Integer.valueOf(iLJ), 360, 640, new ALambdaS847S0100000_16(this, (BaseCameraCaptureSession<Enum<Object>>) 35));
        }
        getCameraController().LLILLL().LJII(cert);
    }

    public BaseCameraCaptureSession(C0RA8<KEY> key, C704580Rdd captureSessionConfig) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(captureSessionConfig, "captureSessionConfig");
        this.LIZ = key;
        this.LIZIZ = captureSessionConfig;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS847S0100000_16(this, (BaseCameraCaptureSession<Enum<Object>>) 27));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS847S0100000_16(this, (BaseCameraCaptureSession<Enum<Object>>) 28));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS847S0100000_16(this, (BaseCameraCaptureSession<Enum<Object>>) 26));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS847S0100000_16(this, (BaseCameraCaptureSession<Enum<Object>>) 31));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS847S0100000_16(this, (BaseCameraCaptureSession<Enum<Object>>) 32));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS847S0100000_16(this, (BaseCameraCaptureSession<Enum<Object>>) 29));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS847S0100000_16(this, (BaseCameraCaptureSession<Enum<Object>>) 33));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS847S0100000_16(this, (BaseCameraCaptureSession<Enum<Object>>) 30));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (BaseCameraCaptureSession<Enum<Object>>) 34));
        this.LJIILL = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseCaptureSession ");
        sb.append(key);
        this.LJIILLIIL = StringBuilderCache.release(sb);
        this.LJIIZILJ = -1;
        BehaviorSubject<Boolean> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJIJJ = behaviorSubjectCreate;
    }

    @Override // X.InterfaceC704250Rd6
    public final void openCamera(Cert cert, boolean z) {
        boolean z2;
        int iLJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("policyPlaceholder: ");
        sb.append(cert);
        C705490Rf6.LIZ("ACTION_NAME_INIT_CAMERA", StringBuilderCache.release(sb));
        boolean z3 = false;
        if (getCameraController().getCameraState() == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJIILLIIL);
        sb2.append(" => initCamera cameraAlreadyOpened:");
        sb2.append(z2);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb2));
        if (LIZJ(!z2) == 0) {
            z3 = true;
            iLJI = getCameraController().LLILLL().LJ();
        } else {
            iLJI = getCameraController().LLILLL().LJI();
        }
        LIZLLL(z3);
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LJIILLIIL);
        sb3.append(" => open camera");
        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb3));
        C704530RdY c704530RdYLJ = LJ();
        LJI().LIZLLL();
        if (this.LIZIZ.LIZ.LJII().invoke().booleanValue()) {
            InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.LJIILLIIL);
            sb4.append(" => forbid open camera in background");
            interfaceC699930RQuLJFF3.i(StringBuilderCache.release(sb4));
            return;
        }
        if (z) {
            getCameraController().LLJILJIL(c704530RdYLJ, cert);
        } else {
            getCameraController().LLLFZ(iLJI, c704530RdYLJ, cert);
        }
    }

    @Override // X.InterfaceC1767150vyg
    public final void onChange(int i, float f, boolean z) {
        LJI().LIZJ(f, i, z);
    }

    @Override // X.InterfaceC704250Rd6
    public final void releaseCamera(Cert cert, boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async: ");
        sb.append(z);
        sb.append(", policyPlaceholder: ");
        sb.append(cert);
        C705490Rf6.LIZ("ACTION_NAME_RELEASE_CAMERA", StringBuilderCache.release(sb));
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJIILLIIL);
        sb2.append(" => camera release");
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb2));
        getCameraController().LJI(0);
        closeCamera(cert, z);
        getCameraController().LLILZIL(null);
        getCameraController().LLJLLL(this);
        this.LIZIZ.LIZ.LJFF();
    }

    @Override // X.InterfaceC704250Rd6
    public final int switchCamera(Cert cert, final String str, boolean z) {
        int i;
        boolean z2;
        int iLJI;
        int iLJ;
        this.LJIJ = System.currentTimeMillis();
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIILLIIL);
        sb.append(" => VEBlurDuration # startCameraSwitch, withBlur: ");
        sb.append(z);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        int iLIZJ = LJFF().LIZJ(false);
        if (iLIZJ == 1) {
            i = 0;
        } else {
            i = 1;
        }
        LJFF().LIZ(i);
        if (LIZJ(false) == 0) {
            z2 = true;
            iLJI = getCameraController().LLILLL().LJ();
        } else {
            z2 = false;
            iLJI = getCameraController().LLILLL().LJI();
        }
        C703910RcY c703910RcY = this.LIZIZ.LIZJ;
        boolean z3 = !z2;
        if (c703910RcY.LIZLLL.LIZ(c703910RcY.LIZIZ, c703910RcY.LIZJ)) {
            if (z3) {
                c703910RcY.LIZJ.LLIZLLLIL(false);
            } else {
                c703910RcY.LIZJ.LLIZLLLIL(C703910RcY.LIZJ(c703910RcY.LIZIZ));
            }
            c703910RcY.LIZIZ(z3);
        }
        if (z) {
            if (iLIZJ == 1) {
                iLJ = 1;
            } else {
                iLJ = getCameraController().LLILLL().LJ();
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJIILLIIL);
            sb2.append(" => VEBlur # onCameraSwitched, start add blur, ratioIndex is ");
            sb2.append(this.LJIIZILJ);
            interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
            this.LJIIZILJ = ((IEffectController) this.LJFF.getValue()).addVeBlurTrackWithCameraIndex(Integer.valueOf(iLJ), 360, 640, new ALambdaS847S0100000_16(this, (BaseCameraCaptureSession<Enum<Object>>) 25));
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LJIILLIIL);
        sb3.append(" => camera_switch CameraModule switchFrontRearCamera originFacing: ");
        sb3.append(iLIZJ);
        sb3.append(", newFacing:");
        sb3.append(i);
        sb3.append(", isBackCamera:");
        sb3.append(z2);
        sb3.append(", cameraIndex:");
        sb3.append(iLJI);
        sb3.append(", enterMethod:");
        sb3.append(str);
        interfaceC699930RQuLJFF3.i(StringBuilderCache.release(sb3));
        final Stopwatch stopwatchCreateStarted = Stopwatch.createStarted();
        try {
            getCameraController().LLJJJJ(iLJI, new InterfaceC704500RdV(stopwatchCreateStarted, str) { // from class: X.0RdZ
                public final /* synthetic */ Stopwatch LIZIZ;

                @Override // X.InterfaceC704500RdV
                public final void LIZIZ(int i2) {
                    InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(this.LIZ.LJIILLIIL);
                    sb4.append(" => onOpenSuccess, cameraType: ");
                    sb4.append(i2);
                    interfaceC699930RQuLJFF4.i(StringBuilderCache.release(sb4));
                    int iLIZJ2 = this.LIZ.LIZJ(false);
                    this.LIZ.LJIJI = i2;
                    this.LIZ.LJFF().LIZ(iLIZJ2);
                    this.LIZ.LJI().LJII(iLIZJ2);
                    SessionEventDispatcherWrapper sessionEventDispatcherWrapperLJI = this.LIZ.LJI();
                    sessionEventDispatcherWrapperLJI.getClass();
                    new ALambdaS847S0100000_16(sessionEventDispatcherWrapperLJI, 39).invoke();
                }

                @Override // X.InterfaceC704500RdV
                public final void LIZ(int i2, int i3, String info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(this.LIZ.LJIILLIIL);
                    sb4.append(" => onOpenFail [cameraType, errorCode, info] | [");
                    sb4.append(i2);
                    sb4.append(", ");
                    sb4.append(i3);
                    sb4.append(", ");
                    sb4.append(info);
                    sb4.append(']');
                    interfaceC699930RQuLJFF4.i(StringBuilderCache.release(sb4));
                    this.LIZIZ.reset();
                    this.LIZ.LJII("openCameraFailed");
                    SessionEventDispatcherWrapper sessionEventDispatcherWrapperLJI = this.LIZ.LJI();
                    sessionEventDispatcherWrapperLJI.getClass();
                    new ALambdaS847S0100000_16(sessionEventDispatcherWrapperLJI, 39).invoke();
                    this.LIZ.LJI().LJI(i2, i3, info);
                }
            }, cert);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.cam5.cam1.ses.imp3.bas238", "chacam", "java/lang/Exception", ProfileManager.VERSION);
            CukaieManifest.LJFF().LIZ(e);
        }
        getCameraController().LLLILZ(new InterfaceC703850RcS(this) { // from class: X.0RdX
            public final /* synthetic */ BaseCameraCaptureSession<Enum<Object>> LIZIZ;

            @Override // X.InterfaceC703850RcS
            public final void LIZJ() {
                String str2;
                if (stopwatchCreateStarted.isRunning()) {
                    stopwatchCreateStarted.stop();
                }
                this.LIZIZ.LJII("changeCameraFirstFrame");
                InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.LIZIZ.LJIILLIIL);
                sb4.append(" => VEBlurDuration # onCameraSwitchedSuccessFirstFrame, duration: ");
                sb4.append(System.currentTimeMillis() - this.LIZIZ.LJIJ);
                interfaceC699930RQuLJFF4.i(StringBuilderCache.release(sb4));
                int iLIZJ2 = this.LIZIZ.LIZJ(false);
                SessionEventDispatcherWrapper sessionEventDispatcherWrapperLJI = this.LIZIZ.LJI();
                long jElapsed = stopwatchCreateStarted.elapsed(TimeUnit.MILLISECONDS);
                String strLLLII = this.LIZIZ.getCameraController().LLLII();
                if (iLIZJ2 == 0) {
                    str2 = "front";
                } else {
                    str2 = "back";
                }
                sessionEventDispatcherWrapperLJI.onCameraChangedLogEvent(jElapsed, strLLLII, str2, str);
                this.LIZIZ.LJI().LJFF();
                this.LIZIZ.getCameraController().LLJJJJJIL(this);
            }

            {
                this.LIZIZ = this;
            }
        });
        return iLJI;
    }

    @Override // X.InterfaceC1767150vyg
    public final void onZoomSupport(int i, boolean z, boolean z2, float f, List<Integer> list) {
        LJI().LIZ(i, z, z2, f, list);
    }
}
