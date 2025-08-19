package com.bytedance.creativex.mediaimport.view.internal.base;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$selectMultiple$2", f = "BaseMaterialSelectorViewModel.kt", i = {0}, l = {172, 175}, m = "invokeSuspend", n = {"$this$onCompletion"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class BaseMaterialSelectorViewModel$selectMultiple$2 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<DATA> $newSelection;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;
    public final /* synthetic */ BaseMaterialSelectorViewModel<DATA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMaterialSelectorViewModel$selectMultiple$2(BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel, List<DATA> list, Continuation<? super BaseMaterialSelectorViewModel$selectMultiple$2> continuation) {
        super(3, continuation);
        this.this$0 = baseMaterialSelectorViewModel;
        this.$newSelection = list;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        BaseMaterialSelectorViewModel$selectMultiple$2 baseMaterialSelectorViewModel$selectMultiple$2 = new BaseMaterialSelectorViewModel$selectMultiple$2(this.this$0, this.$newSelection, continuation);
        baseMaterialSelectorViewModel$selectMultiple$2.L$0 = flowCollector;
        baseMaterialSelectorViewModel$selectMultiple$2.L$1 = th;
        return baseMaterialSelectorViewModel$selectMultiple$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0096 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r5 = 2
            r6 = 1
            if (r0 == 0) goto L14
            if (r0 == r6) goto L6b
            if (r0 != r5) goto L97
            kotlin.ResultKt.throwOnFailure(r11)
        L11:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L14:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r3 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            java.lang.Object r0 = r10.L$1
            r9 = 0
            if (r0 == 0) goto L52
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel<DATA> r8 = r10.this$0
            java.util.List<DATA> r7 = r10.$newSelection
            X.0LQ3 r0 = r8.p
            X.0LQ2 r0 = r0.LIZIZ
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L52
            int r2 = r7.size()
        L30:
            if (r9 >= r2) goto L4f
            java.lang.Object r1 = r7.get(r9)
            com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState r0 = com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState.NON_SELECTED
            r8.ql1(r1, r0)
            java.util.List r0 = r8.dl1()
            int r0 = r0.size()
            int r1 = r0 + (-1)
            X.0LQe r0 = r8.fl1()
            r0.LIZJ(r1)
            int r9 = r9 + 1
            goto L30
        L4f:
            r7.clear()
        L52:
            java.util.List<DATA> r0 = r10.$newSelection
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L81
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel<DATA> r1 = r10.this$0
            java.util.List<DATA> r0 = r10.$newSelection
            r10.L$0 = r3
            r10.label = r6
            java.lang.Object r0 = r1.Yk1(r0, r10)
            if (r0 != r4) goto L72
            return r4
        L6b:
            java.lang.Object r3 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.ResultKt.throwOnFailure(r11)
        L72:
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel<DATA> r0 = r10.this$0
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.util.List<DATA>, com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState>> r2 = r0.g
            java.util.List<DATA> r1 = r10.$newSelection
            com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState r0 = com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState.SELECTED
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2.setValue(r0)
        L81:
            java.util.List<DATA> r0 = r10.$newSelection
            int r0 = r0.size()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r0 = 0
            r10.L$0 = r0
            r10.label = r5
            java.lang.Object r0 = r3.emit(r1, r10)
            if (r0 != r4) goto L11
            return r4
        L97:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$selectMultiple$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
