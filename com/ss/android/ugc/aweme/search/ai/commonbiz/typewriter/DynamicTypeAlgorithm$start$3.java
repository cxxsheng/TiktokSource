package com.ss.android.ugc.aweme.search.ai.commonbiz.typewriter;

import X.C0LPV;
import X.C0LRB;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.typewriter.DynamicTypeAlgorithm$start$3", f = "DynamicTypeAlgorithm.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DynamicTypeAlgorithm$start$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $completed;
    public final /* synthetic */ String $text;
    public int label;
    public final /* synthetic */ DynamicTypeAlgorithm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicTypeAlgorithm$start$3(DynamicTypeAlgorithm dynamicTypeAlgorithm, String str, boolean z, Continuation<? super DynamicTypeAlgorithm$start$3> continuation) {
        super(2, continuation);
        this.this$0 = dynamicTypeAlgorithm;
        this.$text = str;
        this.$completed = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicTypeAlgorithm$start$3(this.this$0, this.$text, this.$completed, continuation);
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
            MutableSharedFlow<C0LPV> mutableSharedFlowLIZLLL = this.this$0.LIZLLL();
            C0LRB c0lrb = new C0LRB(0.0d, this.$text, this.$completed);
            this.label = 1;
            if (mutableSharedFlowLIZLLL.emit(c0lrb, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
