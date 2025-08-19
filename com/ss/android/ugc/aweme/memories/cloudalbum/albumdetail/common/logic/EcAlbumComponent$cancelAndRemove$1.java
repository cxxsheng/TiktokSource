package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAlbumComponent$cancelAndRemove$1", f = "EcAlbumComponent.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcAlbumComponent$cancelAndRemove$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Boolean, Unit> $callback;
    public int label;
    public final /* synthetic */ EcAlbumComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcAlbumComponent$cancelAndRemove$1(EcAlbumComponent ecAlbumComponent, Function1<? super Boolean, Unit> function1, Continuation<? super EcAlbumComponent$cancelAndRemove$1> continuation) {
        super(2, continuation);
        this.this$0 = ecAlbumComponent;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcAlbumComponent$cancelAndRemove$1(this.this$0, this.$callback, continuation);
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
            long j = this.this$0.s0().LIZIZ;
            ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12(this.this$0, (EcAlbumComponent) this.$callback, (Function1<? super Boolean, Unit>) 52);
            ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(this.this$0, (EcAlbumComponent) this.$callback, (Function1<? super Boolean, Unit>) 162);
            this.label = 1;
            if (cloudAlbumInnerService.LJIIJ(j, aLambdaS537S0200000_12, aLambdaS485S0200000_12, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
