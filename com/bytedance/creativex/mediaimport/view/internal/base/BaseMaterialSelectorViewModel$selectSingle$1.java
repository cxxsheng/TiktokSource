package com.bytedance.creativex.mediaimport.view.internal.base;

import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$selectSingle$1", f = "BaseMaterialSelectorViewModel.kt", i = {}, l = {211, 214}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseMaterialSelectorViewModel$selectSingle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DATA $data;
    public int label;
    public final /* synthetic */ BaseMaterialSelectorViewModel<DATA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMaterialSelectorViewModel$selectSingle$1(BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel, DATA data, Continuation<? super BaseMaterialSelectorViewModel$selectSingle$1> continuation) {
        super(2, continuation);
        this.this$0 = baseMaterialSelectorViewModel;
        this.$data = data;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseMaterialSelectorViewModel$selectSingle$1(this.this$0, this.$data, continuation);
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
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel = this.this$0;
            Collection collection = baseMaterialSelectorViewModel.l;
            DATA data = this.$data;
            this.label = 1;
            obj = baseMaterialSelectorViewModel.gl1(collection, data, true, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel2 = this.this$0;
        DATA data2 = this.$data;
        this.label = 2;
        if (baseMaterialSelectorViewModel2.ml1(data2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
