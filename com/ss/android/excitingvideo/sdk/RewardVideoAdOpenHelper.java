package com.ss.android.excitingvideo.sdk;

import X.C18O6;
import X.C18O9;
import X.C18OA;
import X.C21435918ny;
import X.InterfaceC19874012id;
import X.InterfaceC21436018nz;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.exception.RequestException;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes40.dex */
public final class RewardVideoAdOpenHelper {
    public static final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));

    public static Object LIZ(C18O6 c18o6, C18O9 c18o9, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        c18o9.LIZ(c18o6, new C18OA(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static Object LIZIZ(VideoCacheModel videoCacheModel, String str, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        C21435918ny.LIZ(videoCacheModel, str, new InterfaceC21436018nz() { // from class: X.18OB
            @Override // X.InterfaceC21436018nz
            public final void onSuccess() {
                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                cancellableContinuation.resumeWith(unit);
            }

            @Override // X.InterfaceC21436018nz
            public final void onError(int i, String str2) {
                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                if (str2 == null) {
                    str2 = "";
                }
                Object objCreateFailure = ResultKt.createFailure(new RequestException.PostSendException(i, str2));
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation.resumeWith(objCreateFailure);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
        }
        return Unit.INSTANCE;
    }

    public static void LIZJ(Context context, VideoCacheModel videoCacheModel, VideoAd ad, ExcitingAdParamsModel paramsModel, InterfaceC19874012id listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(paramsModel, "paramsModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BuildersKt__Builders_commonKt.launch$default(LIZ, null, null, new RewardVideoAdOpenHelper$tryStartDrawRewardAd$1(ad, paramsModel, context, videoCacheModel, listener, null), 3, null);
    }

    public static void LIZLLL(Context context, VideoCacheModel videoCacheModel, VideoAd ad, ExcitingAdParamsModel paramsModel, ExcitingVideoConfig videoConfig, IRewardCompleteListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(paramsModel, "paramsModel");
        Intrinsics.checkNotNullParameter(videoConfig, "videoConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BuildersKt__Builders_commonKt.launch$default(LIZ, null, null, new RewardVideoAdOpenHelper$tryStartFirstRewardAd$1(ad, paramsModel, context, videoCacheModel, videoConfig, listener, null), 3, null);
    }
}
