package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic;

import X.C1294670jgc;
import X.C1294680jgd;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS250S0300000_27;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoFetchComponent$fetchVideoInfo$1", f = "EcVideoInfoFetchComponent.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class EcVideoInfoFetchComponent$fetchVideoInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $assetIds;
    public final /* synthetic */ Function2<List<C1294670jgc>, List<C1294680jgd>, Unit> $callback;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EcVideoInfoFetchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcVideoInfoFetchComponent$fetchVideoInfo$1(List<String> list, EcVideoInfoFetchComponent ecVideoInfoFetchComponent, Function2<? super List<C1294670jgc>, ? super List<C1294680jgd>, Unit> function2, Continuation<? super EcVideoInfoFetchComponent$fetchVideoInfo$1> continuation) {
        super(2, continuation);
        this.$assetIds = list;
        this.this$0 = ecVideoInfoFetchComponent;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EcVideoInfoFetchComponent$fetchVideoInfo$1 ecVideoInfoFetchComponent$fetchVideoInfo$1 = new EcVideoInfoFetchComponent$fetchVideoInfo$1(this.$assetIds, this.this$0, this.$callback, continuation);
        ecVideoInfoFetchComponent$fetchVideoInfo$1.L$0 = obj;
        return ecVideoInfoFetchComponent$fetchVideoInfo$1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
            CloudAlbumInnerService cloudAlbumInnerService2 = CloudAlbumInnerService.LJII;
            List<String> list = this.$assetIds;
            ALambdaS250S0300000_27 aLambdaS250S0300000_27 = new ALambdaS250S0300000_27(coroutineScope, (CoroutineScope) this.this$0, (EcVideoInfoFetchComponent) this.$callback, (Function2<? super List<C1294670jgc>, ? super List<C1294680jgd>, Unit>) 6);
            ALambdaS231S0300000_8 aLambdaS231S0300000_8 = new ALambdaS231S0300000_8((List) this.$assetIds, (List<String>) coroutineScope, (CoroutineScope) this.$callback, (Function2<? super List<C1294670jgc>, ? super List<C1294680jgd>, Unit>) 35);
            this.label = 1;
            if (cloudAlbumInnerService2.LJJ(list, aLambdaS250S0300000_27, aLambdaS231S0300000_8, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
