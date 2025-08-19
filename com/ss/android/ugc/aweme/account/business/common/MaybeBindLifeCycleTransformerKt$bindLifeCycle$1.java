package com.ss.android.ugc.aweme.account.business.common;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.common.MaybeBindLifeCycleTransformerKt$bindLifeCycle$1", f = "MaybeBindLifeCycleTransformer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MaybeBindLifeCycleTransformerKt$bindLifeCycle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AppCompatActivity $activity;
    public final /* synthetic */ MaybeBindLifeCycleTransformer<T> $transformer;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaybeBindLifeCycleTransformerKt$bindLifeCycle$1(AppCompatActivity appCompatActivity, MaybeBindLifeCycleTransformer<T> maybeBindLifeCycleTransformer, Continuation<? super MaybeBindLifeCycleTransformerKt$bindLifeCycle$1> continuation) {
        super(2, continuation);
        this.$activity = appCompatActivity;
        this.$transformer = maybeBindLifeCycleTransformer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MaybeBindLifeCycleTransformerKt$bindLifeCycle$1(this.$activity, this.$transformer, continuation);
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
            this.$activity.getLifecycle().addObserver(this.$transformer);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
