package com.bytedance.creativex.mediaimport.view.internal.base;

import X.InterfaceC546900LQf;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$select$1", f = "BaseMaterialSelectorViewModel.kt", i = {}, l = {241, 245, 247}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseMaterialSelectorViewModel$select$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $data;
    public int label;
    public final /* synthetic */ BaseMaterialSelectorViewModel<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMaterialSelectorViewModel$select$1(BaseMaterialSelectorViewModel<Object> baseMaterialSelectorViewModel, Object obj, Continuation<? super BaseMaterialSelectorViewModel$select$1> continuation) {
        super(2, continuation);
        this.this$0 = baseMaterialSelectorViewModel;
        this.$data = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseMaterialSelectorViewModel$select$1(this.this$0, this.$data, continuation);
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
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            BaseMaterialSelectorViewModel<Object> baseMaterialSelectorViewModel = this.this$0;
            List<InterfaceC546900LQf<Object>> list = baseMaterialSelectorViewModel.l;
            Object obj2 = this.$data;
            this.label = 1;
            obj = baseMaterialSelectorViewModel.gl1(list, obj2, true, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        if (!this.this$0.nl1(this.$data)) {
            BaseMaterialSelectorViewModel<Object> baseMaterialSelectorViewModel2 = this.this$0;
            Object obj3 = this.$data;
            this.label = 2;
            if (baseMaterialSelectorViewModel2.ml1(obj3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            BaseMaterialSelectorViewModel<Object> baseMaterialSelectorViewModel3 = this.this$0;
            Object obj4 = this.$data;
            MaterialSelectedState materialSelectedState = MaterialSelectedState.SELECTED;
            this.label = 3;
            if (baseMaterialSelectorViewModel3.ol1(obj4, materialSelectedState, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
