package com.ss.android.ugc.aweme.mate.matelist.list;

import X.C372450EcC;
import com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$special$$inlined$mapNotNull$1;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$init$2", f = "MateListDataVM.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListDataVM$init$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateListDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListDataVM$init$2(MateListDataVM mateListDataVM, Continuation<? super MateListDataVM$init$2> continuation) {
        super(2, continuation);
        this.this$0 = mateListDataVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListDataVM$init$2(this.this$0, continuation);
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
            final MateListDataVM mateListDataVM = this.this$0;
            MateListDataRepo$special$$inlined$mapNotNull$1 mateListDataRepo$special$$inlined$mapNotNull$1 = new MateListDataRepo$special$$inlined$mapNotNull$1(mateListDataVM.g.LJII);
            FlowCollector<? super C372450EcC> flowCollector = new FlowCollector() { // from class: X.0EZH
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Object objCl1 = mateListDataVM.cl1((C372450EcC) obj2, continuation);
                    if (objCl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return Unit.INSTANCE;
                    }
                    return objCl1;
                }
            };
            this.label = 1;
            if (mateListDataRepo$special$$inlined$mapNotNull$1.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
