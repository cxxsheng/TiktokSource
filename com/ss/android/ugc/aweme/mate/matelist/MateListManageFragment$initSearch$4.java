package com.ss.android.ugc.aweme.mate.matelist;

import com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$special$$inlined$mapNotNull$1;
import com.ss.android.ugc.aweme.mate.matelist.list.MateListModule;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.MateListManageFragment$initSearch$4", f = "MateListManageFragment.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListManageFragment$initSearch$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateListManageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListManageFragment$initSearch$4(MateListManageFragment mateListManageFragment, Continuation<? super MateListManageFragment$initSearch$4> continuation) {
        super(2, continuation);
        this.this$0 = mateListManageFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListManageFragment$initSearch$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MateListDataVM$special$$inlined$mapNotNull$1 mateListDataVM$special$$inlined$mapNotNull$1;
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
            MateListModule mateListModule = this.this$0.d;
            if (mateListModule != null && (mateListDataVM$special$$inlined$mapNotNull$1 = mateListModule.LIZIZ().i) != null) {
                final MateListManageFragment mateListManageFragment = this.this$0;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: X.0EZ4
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        ((Number) obj2).intValue();
                        mateListManageFragment.uV(true);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mateListDataVM$special$$inlined$mapNotNull$1.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
