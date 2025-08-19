package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic;

import X.C1294670jgc;
import X.C1294680jgd;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoFetchComponent$fetchVideoInfo$1$1$2", f = "EcVideoInfoFetchComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class EcVideoInfoFetchComponent$fetchVideoInfo$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C1294670jgc> $assetFailureInfos;
    public final /* synthetic */ List<C1294680jgd> $assetVideoInfos;
    public final /* synthetic */ Function2<List<C1294670jgc>, List<C1294680jgd>, Unit> $callback;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcVideoInfoFetchComponent$fetchVideoInfo$1$1$2(Function2<? super List<C1294670jgc>, ? super List<C1294680jgd>, Unit> function2, List<C1294670jgc> list, List<C1294680jgd> list2, Continuation<? super EcVideoInfoFetchComponent$fetchVideoInfo$1$1$2> continuation) {
        super(2, continuation);
        this.$callback = function2;
        this.$assetFailureInfos = list;
        this.$assetVideoInfos = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcVideoInfoFetchComponent$fetchVideoInfo$1$1$2(this.$callback, this.$assetFailureInfos, this.$assetVideoInfos, continuation);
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
            this.$callback.invoke(this.$assetFailureInfos, this.$assetVideoInfos);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
