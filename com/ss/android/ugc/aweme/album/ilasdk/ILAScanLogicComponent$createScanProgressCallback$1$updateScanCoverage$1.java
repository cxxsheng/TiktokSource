package com.ss.android.ugc.aweme.album.ilasdk;

import X.C1776050wD2;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$createScanProgressCallback$1$updateScanCoverage$1", f = "ILAScanLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ILAScanLogicComponent$createScanProgressCallback$1$updateScanCoverage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public ILAScanLogicComponent$createScanProgressCallback$1$updateScanCoverage$1(Continuation<? super ILAScanLogicComponent$createScanProgressCallback$1$updateScanCoverage$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAScanLogicComponent$createScanProgressCallback$1$updateScanCoverage$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = ILAScanRepo.LIZ;
            ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
            iLASDKImpl.getClass();
            ILAScanRepo.LJII(iLASDKImpl.LJIIJ());
            ILAScanRepo.LJI();
            ILAScanRepo.LJIIIIZZ();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
