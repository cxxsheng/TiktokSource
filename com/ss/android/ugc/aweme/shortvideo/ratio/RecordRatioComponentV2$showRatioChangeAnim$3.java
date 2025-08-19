package com.ss.android.ugc.aweme.shortvideo.ratio;

import X.C0RSH;
import X.InterfaceC699930RQu;
import Y.AConsumerS103S0100000_16;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final /* synthetic */ class RecordRatioComponentV2$showRatioChangeAnim$3 extends FunctionReferenceImpl implements Function3<Integer, Integer, Function0<? extends Unit>, Unit> {
    public RecordRatioComponentV2$showRatioChangeAnim$3(Object obj) {
        super(3, obj, RecordRatioComponentV2.class, "addVEBlurV2", "addVEBlurV2(IILkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Function0<? extends Unit> function0) {
        invoke(num.intValue(), num2.intValue(), (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(final int i, final int i2, Function0<Unit> p2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        final RecordRatioComponentV2 recordRatioComponentV2 = (RecordRatioComponentV2) this.receiver;
        recordRatioComponentV2.g1("addVeBlurV2");
        Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2$addVeBlurTrack$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> it) {
                int iAddVeBlurTrackWithCameraIndex;
                C0RSH c0rshP0;
                ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0;
                ICameraController cameraController;
                IEffectController effectController;
                Intrinsics.checkNotNullParameter(it, "it");
                RecordRatioComponentV2 recordRatioComponentV22 = recordRatioComponentV2;
                ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL02 = recordRatioComponentV22.l0();
                if (iCaptureSessionServiceL02 != null && (effectController = iCaptureSessionServiceL02.getEffectController()) != null) {
                    iAddVeBlurTrackWithCameraIndex = effectController.addVeBlurTrackWithCameraIndex(null, i, i2, new ALambdaS837S0100000_6(it, (ObservableEmitter<Unit>) 328));
                } else {
                    iAddVeBlurTrackWithCameraIndex = recordRatioComponentV2.f12504J;
                }
                recordRatioComponentV22.f12504J = iAddVeBlurTrackWithCameraIndex;
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RecordRatioComponentV2 => VEBlur # onRatioChanged, add blur, ratioIndex is ");
                sb.append(recordRatioComponentV2.f12504J);
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                C0RSH c0rshP02 = recordRatioComponentV2.P0();
                if (c0rshP02 != null && c0rshP02.LJI() && (c0rshP0 = recordRatioComponentV2.P0()) != null && c0rshP0.LIZ() == 2 && (iCaptureSessionServiceL0 = recordRatioComponentV2.l0()) != null && (cameraController = iCaptureSessionServiceL0.getCameraController()) != null) {
                    cameraController.LLJJLIIIJLLLLLLLZ();
                }
            }
        }).timeout(100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS489S0200000_16(recordRatioComponentV2, (RecordRatioComponentV2) p2, (Function0<Unit>) 199), 26), new AConsumerS103S0100000_16((Function1) new ALambdaS489S0200000_16(recordRatioComponentV2, (RecordRatioComponentV2) p2, (Function0<Unit>) CameraPositionSearchWaitTime.DEFAULT), 26));
        if (disposableSubscribe != null) {
            recordRatioComponentV2.d.add(disposableSubscribe);
        }
    }
}
