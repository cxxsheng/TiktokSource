package com.bytedance.android.shopping.abscontainer.arch.platform.yata;

import X.C356580Drh;
import X.C358600Dux;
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

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.arch.platform.yata.PlatformYataPageCallbackImpl$onFetchBegin$1", f = "PlatformYataPageCallbackImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class PlatformYataPageCallbackImpl$onFetchBegin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C358600Dux $model;
    public int label;
    public final /* synthetic */ PlatformYataPageCallbackImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformYataPageCallbackImpl$onFetchBegin$1(PlatformYataPageCallbackImpl platformYataPageCallbackImpl, C358600Dux c358600Dux, Continuation<? super PlatformYataPageCallbackImpl$onFetchBegin$1> continuation) {
        super(2, continuation);
        this.this$0 = platformYataPageCallbackImpl;
        this.$model = c358600Dux;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlatformYataPageCallbackImpl$onFetchBegin$1(this.this$0, this.$model, continuation);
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
            C356580Drh<?, ?> c356580Drh = this.this$0.LIZ;
            C358600Dux model = this.$model;
            c356580Drh.getClass();
            Intrinsics.checkNotNullParameter(model, "model");
            c356580Drh.LJFF.LJI(model);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
