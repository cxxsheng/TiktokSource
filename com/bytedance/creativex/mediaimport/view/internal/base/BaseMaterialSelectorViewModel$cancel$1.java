package com.bytedance.creativex.mediaimport.view.internal.base;

import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$cancel$1", f = "BaseMaterialSelectorViewModel.kt", i = {}, l = {231, 233}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseMaterialSelectorViewModel$cancel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DATA $data;
    public int label;
    public final /* synthetic */ BaseMaterialSelectorViewModel<DATA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMaterialSelectorViewModel$cancel$1(BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel, DATA data, Continuation<? super BaseMaterialSelectorViewModel$cancel$1> continuation) {
        super(2, continuation);
        this.this$0 = baseMaterialSelectorViewModel;
        this.$data = data;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseMaterialSelectorViewModel$cancel$1(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objYk1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.nl1(this.$data)) {
                BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel = this.this$0;
                DATA data = this.$data;
                this.label = 1;
                if (!baseMaterialSelectorViewModel.p.LIZJ.LIZIZ) {
                    objYk1 = Unit.INSTANCE;
                } else {
                    baseMaterialSelectorViewModel.fl1().LIZJ(0);
                    baseMaterialSelectorViewModel.ql1(data, MaterialSelectedState.NON_SELECTED);
                    objYk1 = baseMaterialSelectorViewModel.Yk1(CollectionsKt__CollectionsJVMKt.listOf(data), this);
                    if (objYk1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objYk1 = Unit.INSTANCE;
                    }
                }
                if (objYk1 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel2 = this.this$0;
                DATA data2 = this.$data;
                MaterialSelectedState materialSelectedState = MaterialSelectedState.NON_SELECTED;
                this.label = 2;
                if (baseMaterialSelectorViewModel2.ol1(data2, materialSelectedState, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
