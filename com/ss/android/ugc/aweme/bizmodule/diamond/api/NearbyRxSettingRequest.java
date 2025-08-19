package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import X.C03WC;
import X.C979700bUb;
import X.C989680bkh;
import X.C989900bl3;
import X.C990460blx;
import X.C993750brG;
import X.C993920brX;
import Y.AConsumerS110S0100000_23;
import com.bytedance.android.ug.Log;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes17.dex */
public final class NearbyRxSettingRequest {
    public final C993750brG LIZ;
    public final NearbyPageType LIZIZ;

    public final Observable<NearbySettingResponse> LIZ() throws InterruptedException {
        Boolean boolValueOf;
        Log.d("NearbyRequest", "fetch Settings data");
        C979700bUb c979700bUbLJIIJJI = C989900bl3.LJIIJJI(this.LIZIZ);
        C989680bkh c989680bkh = this.LIZ.LJIIL;
        if (c989680bkh != null) {
            boolValueOf = Boolean.valueOf(c989680bkh.LIZLLL);
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.FALSE;
        if (boolValueOf == null) {
            boolValueOf = bool;
        }
        Observable<NearbySettingResponse> observableLIZ = NearbySettingApi.LIZ(C993920brX.LIZ(new ALambdaS246S0300000_23(this, c979700bUbLJIIJJI, c989680bkh, 19)), this.LIZIZ, boolValueOf.booleanValue());
        Intrinsics.checkNotNullExpressionValue(observableLIZ, "fetchNearbySetting(...)");
        return observableLIZ;
    }

    public NearbyRxSettingRequest(C993750brG model, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = model;
        this.LIZIZ = pageType;
    }

    public final Object LIZIZ(C990460blx c990460blx, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Disposable disposableSubscribe = LIZ().subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS893S0100000_9((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super NearbySettingResponse>) 107), 32), new AConsumerS110S0100000_23((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyRxSettingRequest$requestSettingsData$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                CancellableContinuation<NearbySettingResponse> cancellableContinuation = cancellableContinuationImpl;
                Intrinsics.checkNotNull(th2);
                Object objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation.resumeWith(objCreateFailure);
                return Unit.INSTANCE;
            }
        }, 32));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C03WC.LIZIZ(disposableSubscribe, c990460blx);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
