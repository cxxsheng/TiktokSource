package com.ss.android.ugc.aweme.detail.ultra.wrapper;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.wrapper.UltraOperatorWrapper$onPageInitCompleted$1$onLoadMoreResult$1", f = "UltraOperatorWrapper.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UltraOperatorWrapper$onPageInitCompleted$1$onLoadMoreResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $list;
    public int label;
    public final /* synthetic */ UltraOperatorWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UltraOperatorWrapper$onPageInitCompleted$1$onLoadMoreResult$1(UltraOperatorWrapper ultraOperatorWrapper, List<? extends Aweme> list, Continuation<? super UltraOperatorWrapper$onPageInitCompleted$1$onLoadMoreResult$1> continuation) {
        super(2, continuation);
        this.this$0 = ultraOperatorWrapper;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UltraOperatorWrapper$onPageInitCompleted$1$onLoadMoreResult$1(this.this$0, this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? EmptyList;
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
            UltraOperatorWrapper ultraOperatorWrapper = this.this$0;
            FlowCollector flowCollector = ultraOperatorWrapper.d;
            List<Aweme> list = this.$list;
            if (list != null) {
                EmptyList = new ArrayList();
                for (Object obj2 : list) {
                    if (!ultraOperatorWrapper.LJIILL().Fu0().LJIJJLI().contains(obj2)) {
                        EmptyList.add(obj2);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.label = 1;
            if (flowCollector.emit(EmptyList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
