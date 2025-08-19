package com.ss.android.ugc.aweme.mate.apply;

import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.MateApplyFragment$observerStateFlow$1", f = "MateApplyFragment.kt", i = {}, l = {482}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateApplyFragment$observerStateFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateApplyFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateApplyFragment$observerStateFlow$1(MateApplyFragment mateApplyFragment, Continuation<? super MateApplyFragment$observerStateFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = mateApplyFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateApplyFragment$observerStateFlow$1(this.this$0, continuation);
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
            Flow flow = this.this$0.xV().a.LIZJ;
            final MateApplyFragment mateApplyFragment = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0FFY
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    C374370EfI c374370EfI = (C374370EfI) obj2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stateFlow collected, event: ");
                    sb.append(c374370EfI.b);
                    RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
                    EzPagingEvent<T> ezPagingEvent = c374370EfI.b;
                    if (ezPagingEvent instanceof C0XK6) {
                        RelationLog.i("Social_Friends_MateApplyFragment", "EzPagingEvent.Manual.Remove");
                        mateApplyFragment.AV();
                    } else if (ezPagingEvent instanceof C851000XJv) {
                        RelationLog.i("Social_Friends_MateApplyFragment", "EzPagingEvent.Manual.RemoveAll");
                        mateApplyFragment.AV();
                    } else if (ezPagingEvent instanceof C851010XJw) {
                        RelationLog.i("Social_Friends_MateApplyFragment", "EzPagingEvent.Manual.RemoveRange");
                        mateApplyFragment.AV();
                    } else if ((ezPagingEvent instanceof C0XKF) || (ezPagingEvent instanceof C0XK9)) {
                        RelationLog.i("Social_Friends_MateApplyFragment", "EzPagingEvent.Manual.Insert or InsertRange");
                        mateApplyFragment.vV();
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
