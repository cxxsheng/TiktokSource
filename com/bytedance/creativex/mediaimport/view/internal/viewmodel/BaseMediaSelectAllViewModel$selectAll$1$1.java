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

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.viewmodel.BaseMediaSelectAllViewModel$selectAll$1$1", f = "MediaSelectAllViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseMediaSelectAllViewModel$selectAll$1$1 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC546960LQl $category;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BaseMediaSelectAllViewModel<DATA, FOLDER> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMediaSelectAllViewModel$selectAll$1$1(BaseMediaSelectAllViewModel<DATA, FOLDER> baseMediaSelectAllViewModel, InterfaceC546960LQl interfaceC546960LQl, Continuation<? super BaseMediaSelectAllViewModel$selectAll$1$1> continuation) {
        super(3, continuation);
        this.this$0 = baseMediaSelectAllViewModel;
        this.$category = interfaceC546960LQl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        BaseMediaSelectAllViewModel$selectAll$1$1 baseMediaSelectAllViewModel$selectAll$1$1 = new BaseMediaSelectAllViewModel$selectAll$1$1(this.this$0, this.$category, continuation);
        baseMediaSelectAllViewModel$selectAll$1$1.L$0 = th;
        return baseMediaSelectAllViewModel$selectAll$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AbstractC568110M9u abstractC568110M9u;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            BaseMediaSelectAllViewModel<DATA, FOLDER> baseMediaSelectAllViewModel = this.this$0;
            PublishSubject<AbstractC568110M9u> publishSubject = baseMediaSelectAllViewModel.LJI;
            final InterfaceC546960LQl interfaceC546960LQl = this.$category;
            baseMediaSelectAllViewModel.getClass();
            if (obj2 == null) {
                abstractC568110M9u = new AbstractC568110M9u(interfaceC546960LQl) { // from class: X.0M9y
                    public final InterfaceC546960LQl LIZ;

                    {
                        Intrinsics.checkNotNullParameter(interfaceC546960LQl, "categoryType");
                        this.LIZ = interfaceC546960LQl;
                    }
                };
            } else {
                abstractC568110M9u = new AbstractC568110M9u(interfaceC546960LQl) { // from class: X.0M9x
                    public final InterfaceC546960LQl LIZ;

                    {
                        Intrinsics.checkNotNullParameter(interfaceC546960LQl, "categoryType");
                        this.LIZ = interfaceC546960LQl;
                    }
                };
            }
            publishSubject.onNext(abstractC568110M9u);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
