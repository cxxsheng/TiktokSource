package com.bytedance.creativex.mediaimport.view.internal.base;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$selectMultiple$1", f = "BaseMaterialSelectorViewModel.kt", i = {0}, l = {154}, m = "invokeSuspend", n = {"incoming"}, s = {"L$1"})
/* loaded from: classes6.dex */
public final class BaseMaterialSelectorViewModel$selectMultiple$1 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<DATA> $list;
    public final /* synthetic */ List<DATA> $newSelection;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ BaseMaterialSelectorViewModel<DATA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseMaterialSelectorViewModel$selectMultiple$1(List<? extends DATA> list, BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel, List<DATA> list2, Continuation<? super BaseMaterialSelectorViewModel$selectMultiple$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.this$0 = baseMaterialSelectorViewModel;
        this.$newSelection = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseMaterialSelectorViewModel$selectMultiple$1(this.$list, this.this$0, this.$newSelection, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006a -> B:6:0x0014). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 1
            if (r0 == 0) goto L6d
            if (r0 != r7) goto L7a
            java.lang.Object r5 = r8.L$1
            java.lang.Object r1 = r8.L$0
            java.util.Iterator r1 = (java.util.Iterator) r1
            kotlin.ResultKt.throwOnFailure(r9)
        L14:
            boolean[] r9 = (boolean[]) r9
            r0 = 0
            boolean r3 = r9[r0]
            boolean r0 = r9[r7]
            if (r0 == 0) goto L77
            if (r3 == 0) goto L35
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel<DATA> r3 = r8.this$0
            com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState r0 = com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState.SELECTED
            r3.ql1(r5, r0)
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel<DATA> r0 = r8.this$0
            X.0LQe r3 = r0.fl1()
            r0 = -1
            r3.add(r0, r5)
            java.util.List<DATA> r0 = r8.$newSelection
            r0.add(r5)
        L35:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r5 = r1.next()
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel<DATA> r0 = r8.this$0
            kotlin.coroutines.CoroutineContext r0 = r0.getCoroutineContext()
            boolean r0 = kotlinx.coroutines.JobKt.isActive(r0)
            if (r0 == 0) goto L77
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel<DATA> r0 = r8.this$0
            X.0LQh r0 = r0.el1()
            com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState r0 = X.C546930LQi.LIZ(r0, r5)
            boolean r0 = r0.isSelected()
            if (r0 != 0) goto L35
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel<DATA> r3 = r8.this$0
            java.util.List<X.0LQf<DATA>> r4 = r3.l
            r6 = 0
            r8.L$0 = r1
            r8.L$1 = r5
            r8.label = r7
            java.lang.Object r9 = r3.hl1(r4, r5, r6, r7, r8)
            if (r9 != r2) goto L14
            return r2
        L6d:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.List<DATA> r0 = r8.$list
            java.util.Iterator r1 = r0.iterator()
            goto L35
        L77:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$selectMultiple$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
