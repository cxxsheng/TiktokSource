package com.bytedance.creativex.mediaimport.view.internal.base;

import X.C546930LQi;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$cancelMultiple$1", f = "BaseMaterialSelectorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseMaterialSelectorViewModel$cancelMultiple$1 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<DATA> $canceledList;
    public final /* synthetic */ List<DATA> $list;
    public int label;
    public final /* synthetic */ BaseMaterialSelectorViewModel<DATA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseMaterialSelectorViewModel$cancelMultiple$1(List<? extends DATA> list, BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel, List<DATA> list2, Continuation<? super BaseMaterialSelectorViewModel$cancelMultiple$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.this$0 = baseMaterialSelectorViewModel;
        this.$canceledList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseMaterialSelectorViewModel$cancelMultiple$1(this.$list, this.this$0, this.$canceledList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            for (Object obj2 : this.$list) {
                if (!JobKt.isActive(this.this$0.getCoroutineContext())) {
                    break;
                }
                if (C546930LQi.LIZ(this.this$0.el1(), obj2).isSelected()) {
                    this.this$0.ql1(obj2, MaterialSelectedState.NON_SELECTED);
                    this.this$0.fl1().remove(obj2);
                    this.$canceledList.add(obj2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
