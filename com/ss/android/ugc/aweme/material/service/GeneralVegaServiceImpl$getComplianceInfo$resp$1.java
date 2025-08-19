package com.ss.android.ugc.aweme.material.service;

import X.C1325030kTa;
import X.C1325050kTc;
import com.ss.android.ugc.aweme.material.VideoCutDetailApi;
import java.util.concurrent.ExecutionException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.material.service.GeneralVegaServiceImpl$getComplianceInfo$resp$1", f = "GeneralVegaServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class GeneralVegaServiceImpl$getComplianceInfo$resp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1325030kTa>, Object> {
    public final /* synthetic */ String $channelName;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralVegaServiceImpl$getComplianceInfo$resp$1(String str, Continuation<? super GeneralVegaServiceImpl$getComplianceInfo$resp$1> continuation) {
        super(2, continuation);
        this.$channelName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeneralVegaServiceImpl$getComplianceInfo$resp$1(this.$channelName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1325030kTa> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ExecutionException, InterruptedException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1325050kTc c1325050kTc = VideoCutDetailApi.LIZ;
            String str = this.$channelName;
            c1325050kTc.getClass();
            C1325030kTa c1325030kTa = C1325050kTc.LIZIZ.getVideoCutComplianceInfo(str).get();
            Intrinsics.checkNotNullExpressionValue(c1325030kTa, "get(...)");
            return c1325030kTa;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
