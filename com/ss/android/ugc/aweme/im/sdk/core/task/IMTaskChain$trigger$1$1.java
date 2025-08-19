package com.ss.android.ugc.aweme.im.sdk.core.task;

import X.C535540Ksf;
import X.InterfaceC535550Ksg;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.task.IMTaskChain$trigger$1$1", f = "IMTaskChain.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IMTaskChain$trigger$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC535550Ksg $it;
    public int label;
    public final /* synthetic */ C535540Ksf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMTaskChain$trigger$1$1(C535540Ksf c535540Ksf, InterfaceC535550Ksg interfaceC535550Ksg, Continuation<? super IMTaskChain$trigger$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c535540Ksf;
        this.$it = interfaceC535550Ksg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMTaskChain$trigger$1$1(this.this$0, this.$it, continuation);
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
            C535540Ksf c535540Ksf = this.this$0;
            InterfaceC535550Ksg interfaceC535550Ksg = this.$it;
            Intrinsics.checkNotNull(interfaceC535550Ksg);
            c535540Ksf.LIZ(interfaceC535550Ksg);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
