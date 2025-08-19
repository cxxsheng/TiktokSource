package com.ss.android.ugc.aweme.detail.ultra.component.arch.context;

import com.ss.android.ugc.aweme.detail.ultra.context.DataChangeReason;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$observeDataChange$1", f = "RepositoryComponent.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RepositoryComponent$observeDataChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<List<? extends Aweme>, DataChangeReason, Unit> $action;
    public int label;
    public final /* synthetic */ RepositoryComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RepositoryComponent$observeDataChange$1(RepositoryComponent repositoryComponent, Function2<? super List<? extends Aweme>, ? super DataChangeReason, Unit> function2, Continuation<? super RepositoryComponent$observeDataChange$1> continuation) {
        super(2, continuation);
        this.this$0 = repositoryComponent;
        this.$action = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RepositoryComponent$observeDataChange$1(this.this$0, this.$action, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<Pair<List<Aweme>, DataChangeReason>> mutableSharedFlow = this.this$0.c;
            final Function2<List<? extends Aweme>, DataChangeReason, Unit> function2 = this.$action;
            FlowCollector<? super Pair<List<Aweme>, DataChangeReason>> flowCollector = new FlowCollector() { // from class: X.0EfN
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Pair pair = (Pair) obj2;
                    function2.invoke(pair.getFirst(), pair.getSecond());
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
