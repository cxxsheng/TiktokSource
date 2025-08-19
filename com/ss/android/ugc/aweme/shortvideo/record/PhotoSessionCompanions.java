package com.ss.android.ugc.aweme.shortvideo.record;

import X.C0RAA;
import X.C0RAB;
import X.C0RAN;
import X.C0RSH;
import X.C695500R9t;
import X.C695510R9u;
import X.C703930Rca;
import X.InterfaceC695430R9m;
import X.InterfaceC699930RQu;
import X.InterfaceC703850RcS;
import Y.AConsumerS103S0100000_16;
import android.graphics.Bitmap;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PhotoSessionCompanions {
    public final ICaptureSessionProtoService LIZ;
    public final C0RAN LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public int LJFF;
    public final PublishSubject<C695500R9t> LJI;
    public final PublishSubject<C695500R9t> LJII;
    public final PublishSubject<C695500R9t> LJIIIIZZ;
    public final PublishSubject<C695500R9t> LJIIIZ;
    public Disposable LJIIJ;
    public Disposable LJIIJJI;
    public final PhotoSessionCompanions$shrinkFrameListener$1 LJIIL;
    public final PhotoSessionCompanions$expandFrameListener$1 LJIILIIL;

    public final C0RSH LIZIZ() {
        return (C0RSH) this.LIZLLL.getValue();
    }

    public final InterfaceC695430R9m LIZJ() {
        return (InterfaceC695430R9m) this.LIZJ.getValue();
    }

    public final void LIZLLL() {
        if (LIZIZ().LIZ() != 2) {
            return;
        }
        Disposable disposable = this.LJIIJJI;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJIIJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJIIJ = Observable.zip(this.LJI, this.LJIIIIZZ, new C0RAA(new ALambdaS953S0100000_16(this, 36))).filter(new C0RAB(AFLambdaS371S0000000_16.get$arr$(226))).timeout(1000L, TimeUnit.MILLISECONDS).take(1L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new Action() { // from class: X.0RA9
            @Override // io.reactivex.functions.Action
            public final void run() {
                CukaieManifest.LJFF().i("VEBlur, expand zip onComplete ");
            }
        }).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 537), 27), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 538), 27));
    }

    public final void LJ() {
        if (LIZIZ().LIZ() != 2) {
            return;
        }
        Disposable disposable = this.LJIIJJI;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJIIJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJIIJJI = Observable.zip(this.LJII, this.LJIIIZ, new C0RAA(new ALambdaS953S0100000_16(this, 37))).filter(new C0RAB(AFLambdaS371S0000000_16.get$arr$(227))).timeout(1000L, TimeUnit.MILLISECONDS).take(1L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new Action() { // from class: X.0RA1
            @Override // io.reactivex.functions.Action
            public final void run() {
                CukaieManifest.LJFF().i("VEBlur, shrink zip onComplete ");
            }
        }).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 539), 27), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 540), 27));
    }

    public final void LJFF(String str) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoSessionCompanions => VEBlur, remove blur if Need, index: ");
        sb.append(this.LJFF);
        sb.append(", enterFrom: ");
        sb.append(str);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (this.LJFF != -1) {
            this.LIZ.getEffectController().removeVeBlurTrackWithIndex(this.LJFF);
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PhotoSessionCompanions => VEBlur, actual remove blur if Need, index: ");
            sb2.append(this.LJFF);
            sb2.append(", enterFrom: ");
            sb2.append(str);
            sb2.append('}');
            interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
            this.LJFF = -1;
        }
    }

    public final void LJI(int i, String str) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoSessionCompanions => VEBlur, remove blur with index, index: ");
        sb.append(i);
        sb.append(", enterFrom: ");
        sb.append(str);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (i != -1) {
            this.LIZ.getEffectController().removeVeBlurTrackWithIndex(i);
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PhotoSessionCompanions => VEBlur, actual remove blur with index, index: ");
            sb2.append(i);
            sb2.append(", enterFrom: ");
            sb2.append(str);
            sb2.append('}');
            interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
            C695510R9u.LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$expandFrameListener$1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$shrinkFrameListener$1] */
    public PhotoSessionCompanions(ICaptureSessionProtoService captureSessionService, C703930Rca iCameraView) {
        Intrinsics.checkNotNullParameter(captureSessionService, "captureSessionService");
        Intrinsics.checkNotNullParameter(iCameraView, "iCameraView");
        this.LIZ = captureSessionService;
        this.LIZIZ = iCameraView;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS847S0100000_16(this, 537));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 536));
        this.LJFF = -1;
        PublishSubject<C695500R9t> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJI = publishSubjectCreate;
        PublishSubject<C695500R9t> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJII = publishSubjectCreate2;
        PublishSubject<C695500R9t> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJIIIIZZ = publishSubjectCreate3;
        PublishSubject<C695500R9t> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.LJIIIZ = publishSubjectCreate4;
        this.LJIIL = new InterfaceC703850RcS() { // from class: com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$shrinkFrameListener$1
            @Override // X.InterfaceC703850RcS
            public final void LIZJ() {
                if (this.LIZ.LIZIZ().LIZLLL()) {
                    PhotoSessionCompanions photoSessionCompanions = this.LIZ;
                    photoSessionCompanions.LJIIIZ.onNext(new C695500R9t(photoSessionCompanions.LJFF, true));
                } else {
                    this.LIZ.LIZJ().LJIIIZ(AnimType.SHRINK, 200L, false, AFLambdaS314S0000000_16.get$arr$(554));
                }
                this.LIZ.LIZJ().LJIJ(AnimType.SHRINK);
                this.LIZ.LIZ.getCameraController().LLJJJJJIL(this);
            }
        };
        this.LJIILIIL = new InterfaceC703850RcS() { // from class: com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$expandFrameListener$1
            @Override // X.InterfaceC703850RcS
            public final void LIZJ() {
                if (this.LIZ.LIZIZ().LIZLLL()) {
                    PhotoSessionCompanions photoSessionCompanions = this.LIZ;
                    photoSessionCompanions.LJIIIIZZ.onNext(new C695500R9t(photoSessionCompanions.LJFF, true));
                } else {
                    this.LIZ.LIZJ().LJIIIZ(AnimType.EXPAND, 200L, false, AFLambdaS314S0000000_16.get$arr$(553));
                }
                this.LIZ.LIZJ().LJIJ(AnimType.EXPAND);
                this.LIZ.LIZ.getCameraController().LLJJJJJIL(this);
            }
        };
        if (LIZIZ().LIZ() != 0) {
            Disposable disposableSubscribe = captureSessionService.observeSessionContextRatioChangeEvent().filter(new C0RAB(AFLambdaS371S0000000_16.get$arr$(225))).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 534), 27));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            captureSessionService.getCompositeDisposable().add(disposableSubscribe);
        }
        if (LIZIZ().LIZLLL() && LIZIZ().LIZ() == 1) {
            Disposable disposableSubscribe2 = publishSubjectCreate2.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 535), 27));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            captureSessionService.getCompositeDisposable().add(disposableSubscribe2);
            Disposable disposableSubscribe3 = publishSubjectCreate.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 536), 27));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
            captureSessionService.getCompositeDisposable().add(disposableSubscribe3);
        }
    }

    public final void LJII(int i, int i2, Function1<? super Bitmap, Unit> function1) {
        ICaptureSessionProtoService iCaptureSessionProtoService = this.LIZ;
        Disposable disposableSubscribe = iCaptureSessionProtoService.shotScreenAndBlur(i, i2).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS890S0100000_6(function1, (Function1<? super RoomCreateInfo, Unit>) 713), 27), new AConsumerS103S0100000_16((Function1) new ALambdaS890S0100000_6(function1, (Function1<? super RoomCreateInfo, Unit>) 714), 27));
        if (disposableSubscribe != null) {
            iCaptureSessionProtoService.getCompositeDisposable().add(disposableSubscribe);
        }
    }

    public final void LIZ(final int i, final int i2, Function0<Unit> function0) {
        LJFF("addVeBlurV2");
        Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$addVeBlurTrack$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PhotoSessionCompanions photoSessionCompanions = this.LIZ;
                photoSessionCompanions.LJFF = photoSessionCompanions.LIZ.getEffectController().addVeBlurTrackWithCameraIndex(null, i, i2, new ALambdaS837S0100000_6(it, (ObservableEmitter<Unit>) 329));
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PhotoSessionCompanions => VEBlur # onRatioChanged, add blur, ratioIndex is ");
                sb.append(this.LIZ.LJFF);
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                if (this.LIZ.LIZIZ().LJI() && this.LIZ.LIZIZ().LIZ() == 2) {
                    this.LIZ.LIZ.getCameraController().LLJJLIIIJLLLLLLLZ();
                }
            }
        }).timeout(100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS489S0200000_16(this, (PhotoSessionCompanions) function0, (Function0<Unit>) 210), 27), new AConsumerS103S0100000_16((Function1) new ALambdaS489S0200000_16(this, (PhotoSessionCompanions) function0, (Function0<Unit>) 211), 27));
        if (disposableSubscribe != null) {
            this.LIZ.getCompositeDisposable().add(disposableSubscribe);
        }
    }
}
