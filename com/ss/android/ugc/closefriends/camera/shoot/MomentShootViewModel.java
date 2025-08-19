package com.ss.android.ugc.closefriends.camera.shoot;

import X.AbstractC1765940vwj;
import X.C1770710w4Q;
import X.C1770720w4R;
import X.C1770730w4S;
import X.C1770760w4V;
import X.C1771140w57;
import X.C1771210w5E;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1773740w9J;
import X.C940680aTf;
import X.C942780aX3;
import X.InterfaceC940690aTg;
import Y.AConsumerS122S0100000_35;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.camera.MomentCameraFacing;
import com.ss.android.ugc.aweme.services.camera.MomentCameraInitConfig;
import com.ss.android.ugc.aweme.services.camera.MomentCameraRatio;
import com.ss.android.ugc.aweme.services.camera.MomentCameraSetting;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.camera.MotionShootConfig;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentFlashLightInfo;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView$recordCallback$1;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS258S0300000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentShootViewModel extends ViewModel {
    public static boolean q;
    public final List<MomentFlashLightInfo> a = C1770720w4R.LIZ();
    public final List<Float> b = new ArrayList();
    public final MutableLiveData<Float> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<Pair<MomentCameraRatio, Boolean>> e = new MutableLiveData<>(new Pair(C1770730w4S.LIZ, Boolean.FALSE));
    public final Lazy f;
    public final MutableLiveData<MomentFlashLightInfo> g;
    public final MutableLiveData<MomentCameraFacing> h;
    public final MutableLiveData<Result<MomentShootInfo>> i;
    public final C1770710w4Q j;
    public final MutableLiveData<Integer> k;
    public CloseFriendsCameraController l;

    /* renamed from: m, reason: collision with root package name */
    public C1771210w5E f13780m;
    public final CompositeDisposable n;
    public final Lazy o;
    public boolean p;

    public static C1770760w4V al1() {
        return new C1770760w4V();
    }

    public final MomentCameraRatio bl1() {
        MomentCameraRatio first;
        Pair<MomentCameraRatio, Boolean> value = this.e.getValue();
        if (value == null || (first = value.getFirst()) == null) {
            return C1770730w4S.LIZ;
        }
        return first;
    }

    public final float cl1() {
        Float value = this.c.getValue();
        if (value != null) {
            return value.floatValue();
        }
        return 1.0f;
    }

    public final boolean el1() {
        CloseFriendsCameraController closeFriendsCameraController = this.l;
        if (closeFriendsCameraController == null || !closeFriendsCameraController.LIZJ() || this.j.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        C1771850w6G.LJII("MomentShootViewModel onCleared");
        super.onCleared();
        this.n.clear();
        this.f13780m = null;
        this.l = null;
    }

    public final void Zk1() {
        CloseFriendsCameraController closeFriendsCameraController = this.l;
        if (closeFriendsCameraController == null) {
            return;
        }
        if (closeFriendsCameraController.LIZLLL()) {
            Yk1(MomentCameraFacing.FRONT);
        } else if (cl1() < 1.0f) {
            Yk1(MomentCameraFacing.BACK_WIDE);
        } else {
            Yk1(MomentCameraFacing.BACK);
        }
    }

    public MomentShootViewModel() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(253));
        this.f = lazy;
        this.g = new MutableLiveData<>(lazy.getValue());
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new C1770710w4Q();
        this.k = new MutableLiveData<>();
        this.n = new CompositeDisposable();
        this.o = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS866S0100000_35(this, 318));
    }

    public final void fl1() {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click action, switchCamera, current isBack:");
        CloseFriendsCameraController closeFriendsCameraController = this.l;
        if (closeFriendsCameraController != null) {
            boolValueOf = Boolean.valueOf(closeFriendsCameraController.LIZLLL());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1773740w9J.LIZ(StringBuilderCache.release(sb));
        if (el1()) {
            C1771850w6G.LJII("blocking, skip switchCamera");
            return;
        }
        this.j.LIZ(true);
        if (al1().LJIJJ()) {
            C1771850w6G.LJII("shotScreenAndBlur start");
            Observable observableTimeout = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel$shotScreenAndBlur$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Result<Bitmap>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    CloseFriendsCameraController closeFriendsCameraController2 = this.LIZ.l;
                    if (closeFriendsCameraController2 != null) {
                        closeFriendsCameraController2.LJII(new ALambdaS919S0100000_35(emitter, (ObservableEmitter<Result<AbstractC1765940vwj>>) 176));
                    }
                }
            }).timeout(al1().LJIJI(), TimeUnit.MILLISECONDS);
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("shot screen failed"));
            Result.m1866constructorimpl(objCreateFailure);
            Observable observableOnErrorReturnItem = observableTimeout.onErrorReturnItem(Result.m1865boximpl(objCreateFailure));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturnItem, "onErrorReturnItem(...)");
            Disposable disposableSubscribe = observableOnErrorReturnItem.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 177), 27), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(636), 27));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.n.add(disposableSubscribe);
            return;
        }
        Zk1();
    }

    public final boolean gl1() {
        final boolean z;
        final String str;
        if (el1()) {
            C1771850w6G.LJIIIZ("shoot action, block");
            return true;
        }
        C1771850w6G.LJIIIZ("click action, take photo");
        this.j.LIZ(true);
        CloseFriendsCameraController closeFriendsCameraController = this.l;
        if (closeFriendsCameraController != null) {
            C1771850w6G.LJII("recycleHolderFrameBitmap");
            closeFriendsCameraController.LJI(null);
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        CloseFriendsCameraController closeFriendsCameraController2 = this.l;
        if (closeFriendsCameraController2 != null && closeFriendsCameraController2.LIZLLL() && closeFriendsCameraController2.f == 1) {
            z = true;
        } else {
            z = false;
        }
        CloseFriendsCameraController closeFriendsCameraController3 = this.l;
        if (closeFriendsCameraController3 != null && !closeFriendsCameraController3.LIZLLL()) {
            str = "front";
        } else {
            str = "back";
        }
        final MomentCameraRatio momentCameraRatioBl1 = bl1();
        final MotionShootConfig motionShootConfig = new MotionShootConfig(0, 0, null);
        C1770730w4S.LIZJ(momentCameraRatioBl1);
        motionShootConfig.setWidth(1080);
        motionShootConfig.setHeight(C1770730w4S.LIZIZ(momentCameraRatioBl1));
        motionShootConfig.setShootCallback(new Function2<Bitmap, String, Unit>() { // from class: com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel$takePhoto$shootConfig$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0165  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0168  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0175  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.graphics.Bitmap r11, java.lang.String r12) {
                /*
                    Method dump skipped, instructions count: 399
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel$takePhoto$shootConfig$1$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
        C942780aX3 c942780aX3 = new C942780aX3();
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("shoot_way", "close_friends_moment", c940680aTf);
        c942780aX3.LJ("camera_direction", str, c940680aTf);
        c942780aX3.LJ("content_type", UGCMonitor.TYPE_PHOTO, c940680aTf);
        c942780aX3.LJ("pic_frame", momentCameraRatioBl1.getMobDesc(), c940680aTf);
        C1771900w6L.LIZ("record_video", c942780aX3.LIZ);
        CloseFriendsCameraController closeFriendsCameraController4 = this.l;
        if (closeFriendsCameraController4 != null) {
            C1771850w6G.LJII("takePhoto");
            MomentCamera momentCamera = closeFriendsCameraController4.a;
            if (momentCamera != null) {
                momentCamera.takePhoto(motionShootConfig);
            }
        }
        return false;
    }

    public final void Yk1(MomentCameraFacing momentCameraFacing) {
        MomentCamera momentCamera;
        CloseFriendsCameraController closeFriendsCameraController = this.l;
        if (closeFriendsCameraController != null && (momentCamera = closeFriendsCameraController.a) != null) {
            momentCamera.switchCamera(momentCameraFacing, new ALambdaS258S0300000_35(momentCameraFacing, momentCamera, this, 7));
            this.h.setValue(momentCameraFacing);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0w4P] */
    public final void dl1(Context context, LifecycleOwner lifecycleOwner, ImShootView$recordCallback$1 recordCallback) {
        float fLIZIZ;
        MomentCamera momentCamera;
        Observable<Unit> observableObserveEffectFirstFrame;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recordCallback, "recordCallback");
        C1771850w6G.LJII("MomentShootViewModel initCamera");
        this.l = new CloseFriendsCameraController();
        if (this.o.getValue() == MomentCameraFacing.BACK) {
            fLIZIZ = C1771140w57.LIZIZ();
        } else {
            fLIZIZ = 1.0f;
        }
        ?? r1 = new Object() { // from class: X.0w4P

            @SerializedName("preview_width")
            public int LIZ;

            @SerializedName("preview_height")
            public int LIZIZ;

            public final int LIZ() {
                return this.LIZIZ;
            }

            public final int LIZIZ() {
                return this.LIZ;
            }

            public final void LIZJ() {
                this.LIZIZ = 1920;
            }

            public final void LIZLLL() {
                this.LIZ = 1080;
            }
        };
        r1.LIZLLL();
        r1.LIZJ();
        MomentCameraSetting momentCameraSetting = new MomentCameraSetting();
        momentCameraSetting.setPreviewWidth(r1.LIZIZ());
        momentCameraSetting.setPreviewHeight(r1.LIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("moment_camera preview size: (");
        sb.append(momentCameraSetting.getPreviewWidth());
        sb.append(", ");
        sb.append(momentCameraSetting.getPreviewHeight());
        sb.append(')');
        C1771850w6G.LJI("MomentShootViewModel", StringBuilderCache.release(sb));
        C1770730w4S.LIZJ(bl1());
        momentCameraSetting.setRenderWidth(1080);
        momentCameraSetting.setRenderHeight(C1770730w4S.LIZIZ(bl1()));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("moment_camera render size: (");
        sb2.append(momentCameraSetting.getRenderWidth());
        sb2.append(", ");
        sb2.append(momentCameraSetting.getRenderHeight());
        sb2.append(')');
        C1771850w6G.LJI("MomentShootViewModel", StringBuilderCache.release(sb2));
        momentCameraSetting.setCameraFacing((MomentCameraFacing) this.o.getValue());
        momentCameraSetting.getBackSetting().setZoomFactor(C1771140w57.LIZIZ());
        momentCameraSetting.currentSetting().setZoomFactor(fLIZIZ);
        MomentCameraInitConfig momentCameraInitConfig = new MomentCameraInitConfig(context, lifecycleOwner);
        momentCameraInitConfig.setEnableTitian(al1().LIZJ());
        momentCameraInitConfig.setShootFlashOnDelay(al1().LJIIZILJ());
        momentCameraInitConfig.setShootFlashDuration(al1().LJIILLIIL());
        momentCameraInitConfig.setDisableRefactorRecorder(al1().LIZIZ());
        momentCameraInitConfig.setUseVideoCameraMode(al1().LJIJJLI());
        momentCameraInitConfig.setCameraSetting(momentCameraSetting);
        boolean z = false;
        momentCameraInitConfig.setUseTextureView(false);
        if (bl1() == MomentCameraRatio.Full) {
            z = true;
        }
        momentCameraInitConfig.setDisplayFill(z);
        momentCameraInitConfig.setCertOpenCamera("bpea-familiar_moment_camera_open");
        momentCameraInitConfig.setCertCloseCamera("bpea-familiar_moment_camera_close");
        momentCameraInitConfig.setCertSwitchCamera("bpea-familiar_moment_camera_switch");
        momentCameraInitConfig.setOnCameraInfoGet(new ALambdaS972S0100000_35(this, 42));
        CloseFriendsCameraController closeFriendsCameraController = this.l;
        if (closeFriendsCameraController != null) {
            C1771850w6G.LJII("camera init");
            MomentCamera momentCamera2 = new MomentCamera();
            closeFriendsCameraController.a = momentCamera2;
            momentCamera2.init(momentCameraInitConfig, recordCallback);
        }
        this.c.postValue(Float.valueOf(fLIZIZ));
        this.h.setValue(this.o.getValue());
        CloseFriendsCameraController closeFriendsCameraController2 = this.l;
        if (closeFriendsCameraController2 != null && (momentCamera = closeFriendsCameraController2.a) != null && (observableObserveEffectFirstFrame = momentCamera.observeEffectFirstFrame()) != null && (disposableSubscribe = observableObserveEffectFirstFrame.subscribe(new AConsumerS122S0100000_35(AFLambdaS393S0000000_35.get$arr$(72), 27), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(634), 27))) != null) {
            this.n.add(disposableSubscribe);
        }
    }
}
