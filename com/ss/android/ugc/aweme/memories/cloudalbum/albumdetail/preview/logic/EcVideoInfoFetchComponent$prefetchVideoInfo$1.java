package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic;

import X.C1294670jgc;
import X.C1294680jgd;
import X.C528780Khl;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoFetchComponent$prefetchVideoInfo$1", f = "EcVideoInfoFetchComponent.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class EcVideoInfoFetchComponent$prefetchVideoInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<List<C1294670jgc>, List<C1294680jgd>, Unit> $callback;
    public final /* synthetic */ List<C528780Khl> $models;
    public int label;
    public final /* synthetic */ EcVideoInfoFetchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcVideoInfoFetchComponent$prefetchVideoInfo$1(EcVideoInfoFetchComponent ecVideoInfoFetchComponent, Function2<? super List<C1294670jgc>, ? super List<C1294680jgd>, Unit> function2, List<C528780Khl> list, Continuation<? super EcVideoInfoFetchComponent$prefetchVideoInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = ecVideoInfoFetchComponent;
        this.$callback = function2;
        this.$models = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcVideoInfoFetchComponent$prefetchVideoInfo$1(this.this$0, this.$callback, this.$models, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            EcVideoInfoFetchComponent$prefetchVideoInfo$1$result$1 ecVideoInfoFetchComponent$prefetchVideoInfo$1$result$1 = new EcVideoInfoFetchComponent$prefetchVideoInfo$1$result$1(this.$models, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, ecVideoInfoFetchComponent$prefetchVideoInfo$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List assetIds = (List) obj;
        EcVideoInfoFetchComponent ecVideoInfoFetchComponent = this.this$0;
        Function2<List<C1294670jgc>, List<C1294680jgd>, Unit> callback = this.$callback;
        ecVideoInfoFetchComponent.getClass();
        Intrinsics.checkNotNullParameter(assetIds, "assetIds");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(ecVideoInfoFetchComponent, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EcVideoInfoFetchComponent$fetchVideoInfo$1(assetIds, ecVideoInfoFetchComponent, callback, null), 2, null);
        return Unit.INSTANCE;
    }
}
