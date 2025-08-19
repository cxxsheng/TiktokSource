package com.bytedance.creativex.mediaimport.view.internal.base;

import X.InterfaceC546900LQf;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$preCheckValid$1", f = "BaseMaterialSelectorViewModel.kt", i = {}, l = {449}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseMaterialSelectorViewModel$preCheckValid$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $incoming;
    public final /* synthetic */ Function1<Boolean, Unit> $onChecked;
    public final /* synthetic */ boolean $visible;
    public Object L$0;
    public int label;
    public final /* synthetic */ BaseMaterialSelectorViewModel<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseMaterialSelectorViewModel$preCheckValid$1(Function1<? super Boolean, Unit> function1, BaseMaterialSelectorViewModel<Object> baseMaterialSelectorViewModel, Object obj, boolean z, Continuation<? super BaseMaterialSelectorViewModel$preCheckValid$1> continuation) {
        super(2, continuation);
        this.$onChecked = function1;
        this.this$0 = baseMaterialSelectorViewModel;
        this.$incoming = obj;
        this.$visible = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseMaterialSelectorViewModel$preCheckValid$1(this.$onChecked, this.this$0, this.$incoming, this.$visible, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                function1 = (Function1) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            function1 = this.$onChecked;
            BaseMaterialSelectorViewModel<Object> baseMaterialSelectorViewModel = this.this$0;
            List<InterfaceC546900LQf<Object>> list = baseMaterialSelectorViewModel.l;
            Object obj2 = this.$incoming;
            boolean z = this.$visible;
            this.L$0 = function1;
            this.label = 1;
            obj = baseMaterialSelectorViewModel.gl1(list, obj2, z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        function1.invoke(obj);
        return Unit.INSTANCE;
    }
}
