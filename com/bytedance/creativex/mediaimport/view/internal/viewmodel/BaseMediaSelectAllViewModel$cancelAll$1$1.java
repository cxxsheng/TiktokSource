package com.bytedance.creativex.mediaimport.view.internal.viewmodel;

import X.AbstractC568110M9u;
import X.InterfaceC546960LQl;
import io.reactivex.subjects.PublishSubject;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.viewmodel.BaseMediaSelectAllViewModel$cancelAll$1$1", f = "MediaSelectAllViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseMediaSelectAllViewModel$cancelAll$1$1 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC546960LQl $category;
    public int label;
    public final /* synthetic */ BaseMediaSelectAllViewModel<DATA, FOLDER> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMediaSelectAllViewModel$cancelAll$1$1(BaseMediaSelectAllViewModel<DATA, FOLDER> baseMediaSelectAllViewModel, InterfaceC546960LQl interfaceC546960LQl, Continuation<? super BaseMediaSelectAllViewModel$cancelAll$1$1> continuation) {
        super(3, continuation);
        this.this$0 = baseMediaSelectAllViewModel;
        this.$category = interfaceC546960LQl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new BaseMediaSelectAllViewModel$cancelAll$1$1(this.this$0, this.$category, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PublishSubject<AbstractC568110M9u> publishSubject = this.this$0.LJI;
            final InterfaceC546960LQl interfaceC546960LQl = this.$category;
            publishSubject.onNext(new AbstractC568110M9u(interfaceC546960LQl) { // from class: X.0M9v
                public final InterfaceC546960LQl LIZ;

                {
                    Intrinsics.checkNotNullParameter(interfaceC546960LQl, "categoryType");
                    this.LIZ = interfaceC546960LQl;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
