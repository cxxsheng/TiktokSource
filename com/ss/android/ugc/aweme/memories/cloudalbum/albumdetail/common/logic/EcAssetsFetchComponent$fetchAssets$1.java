package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetsFetchComponent$fetchAssets$1", f = "EcAssetsFetchComponent.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcAssetsFetchComponent$fetchAssets$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $startTime;
    public int label;
    public final /* synthetic */ EcAssetsFetchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcAssetsFetchComponent$fetchAssets$1(EcAssetsFetchComponent ecAssetsFetchComponent, long j, Continuation<? super EcAssetsFetchComponent$fetchAssets$1> continuation) {
        super(2, continuation);
        this.this$0 = ecAssetsFetchComponent;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcAssetsFetchComponent$fetchAssets$1(this.this$0, this.$startTime, continuation);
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
            CloudAlbumInnerService cloudAlbumInnerService = (CloudAlbumInnerService) this.this$0.e.getValue();
            long j = this.this$0.s0().LIZIZ;
            ALambdaS40S0100100_12 aLambdaS40S0100100_12 = new ALambdaS40S0100100_12(this.this$0, this.$startTime, 16);
            ALambdaS40S0100100_12 aLambdaS40S0100100_122 = new ALambdaS40S0100100_12(this.this$0, this.$startTime, 17);
            this.label = 1;
            if (cloudAlbumInnerService.LJIJJLI(j, null, 50, aLambdaS40S0100100_12, aLambdaS40S0100100_122, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
