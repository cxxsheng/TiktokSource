package com.ss.android.ugc.aweme.homepage.touch;

import X.C0LXD;
import X.C1021510ca2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$checkStickEventTimeoutV2$updateData$1", f = "MsgReachFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MsgReachFetcher$checkStickEventTimeoutV2$updateData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C1021510ca2>>, Object> {
    public int label;

    public MsgReachFetcher$checkStickEventTimeoutV2$updateData$1(Continuation<? super MsgReachFetcher$checkStickEventTimeoutV2$updateData$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgReachFetcher$checkStickEventTimeoutV2$updateData$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C1021510ca2>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C1021510ca2>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C1021510ca2>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MsgReachFetcher.b.getClass();
            return CollectionsKt___CollectionsKt.toList(((LinkedHashMap) ((C0LXD) MsgReachFetcher.e.getValue()).LIZIZ).values());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
