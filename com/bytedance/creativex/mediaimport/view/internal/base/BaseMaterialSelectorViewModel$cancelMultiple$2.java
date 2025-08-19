package com.bytedance.creativex.mediaimport.view.internal.base;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$cancelMultiple$2", f = "BaseMaterialSelectorViewModel.kt", i = {0}, l = {201, 204}, m = "invokeSuspend", n = {"$this$onCompletion"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class BaseMaterialSelectorViewModel$cancelMultiple$2 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<DATA> $canceledList;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BaseMaterialSelectorViewModel<DATA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMaterialSelectorViewModel$cancelMultiple$2(List<DATA> list, BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel, Continuation<? super BaseMaterialSelectorViewModel$cancelMultiple$2> continuation) {
        super(3, continuation);
        this.$canceledList = list;
        this.this$0 = baseMaterialSelectorViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        BaseMaterialSelectorViewModel$cancelMultiple$2 baseMaterialSelectorViewModel$cancelMultiple$2 = new BaseMaterialSelectorViewModel$cancelMultiple$2(this.$canceledList, this.this$0, continuation);
        baseMaterialSelectorViewModel$cancelMultiple$2.L$0 = flowCollector;
        return baseMaterialSelectorViewModel$cancelMultiple$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 2
            r2 = 1
            if (r0 == 0) goto L14
            if (r0 == r2) goto L34
            if (r0 != r5) goto L60
            kotlin.ResultKt.throwOnFailure(r7)
        L11:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L14:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r3 = r6.L$0
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            java.util.List<DATA> r0 = r6.$canceledList
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L4a
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel<DATA> r1 = r6.this$0
            java.util.List<DATA> r0 = r6.$canceledList
            r6.L$0 = r3
            r6.label = r2
            java.lang.Object r0 = r1.Yk1(r0, r6)
            if (r0 != r4) goto L3b
            return r4
        L34:
            java.lang.Object r3 = r6.L$0
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.ResultKt.throwOnFailure(r7)
        L3b:
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel<DATA> r0 = r6.this$0
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.util.List<DATA>, com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState>> r2 = r0.g
            java.util.List<DATA> r1 = r6.$canceledList
            com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState r0 = com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState.NON_SELECTED
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2.setValue(r0)
        L4a:
            java.util.List<DATA> r0 = r6.$canceledList
            int r0 = r0.size()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r0 = 0
            r6.L$0 = r0
            r6.label = r5
            java.lang.Object r0 = r3.emit(r1, r6)
            if (r0 != r4) goto L11
            return r4
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$cancelMultiple$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
