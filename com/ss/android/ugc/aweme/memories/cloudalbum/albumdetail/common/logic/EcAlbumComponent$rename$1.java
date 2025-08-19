package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS188S1100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAlbumComponent$rename$1", f = "EcAlbumComponent.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcAlbumComponent$rename$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $name;
    public int label;
    public final /* synthetic */ EcAlbumComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcAlbumComponent$rename$1(EcAlbumComponent ecAlbumComponent, String str, Continuation<? super EcAlbumComponent$rename$1> continuation) {
        super(2, continuation);
        this.this$0 = ecAlbumComponent;
        this.$name = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcAlbumComponent$rename$1(this.this$0, this.$name, continuation);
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
            CloudAlbumInnerService cloudAlbumInnerService = (CloudAlbumInnerService) this.this$0.f.getValue();
            Long lBoxLong = Boxing.boxLong(this.this$0.s0().LIZIZ);
            String str = this.$name;
            ALambdaS188S1100000_12 aLambdaS188S1100000_12 = new ALambdaS188S1100000_12(this.this$0, str, 5);
            ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(this.this$0, 523);
            this.label = 1;
            if (cloudAlbumInnerService.LJJIJIIJI(lBoxLong, str, aLambdaS188S1100000_12, aLambdaS896S0100000_12, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
