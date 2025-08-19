package com.ss.android.ugc.aweme.search.common.kiwifruit;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler$attachObserver$4", f = "KiwiFruitHandler.kt", i = {}, l = {783}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BasicFruitHandler$attachObserver$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BasicFruitHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicFruitHandler$attachObserver$4(BasicFruitHandler basicFruitHandler, Continuation<? super BasicFruitHandler$attachObserver$4> continuation) {
        super(2, continuation);
        this.this$0 = basicFruitHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasicFruitHandler$attachObserver$4(this.this$0, continuation);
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
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final BasicFruitHandler basicFruitHandler = this.this$0;
            StateFlow<Integer> stateFlow = basicFruitHandler.k.f;
            FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: X.0hXQ
                /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        java.lang.Integer r7 = (java.lang.Integer) r7
                        com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler r3 = r1
                        if (r7 != 0) goto Lc
                        r3.getClass()
                    L9:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    Lc:
                        android.view.View r5 = r3.LJFF()
                        X.0YMq r0 = com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService.LIZ
                        r0.getClass()
                        com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService r4 = X.C877210YMq.LIZIZ()
                        if (r4 == 0) goto L56
                        int r2 = r7.intValue()
                        android.view.View r0 = r3.LIZLLL()
                        android.content.Context r1 = r0.getContext()
                        java.lang.String r0 = "getContext(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        r0 = 2131099720(0x7f060048, float:1.7811801E38)
                        java.lang.Integer r0 = r4.LJIILJJIL(r2, r0, r1)
                        if (r0 == 0) goto L56
                        int r0 = r0.intValue()
                    L39:
                        r5.setBackgroundColor(r0)
                        com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout r1 = r3.LIZIZ()
                        r0 = 0
                        r1.setBackgroundColor(r0)
                        int r2 = r7.intValue()
                        r0 = 1
                        r1 = 2131252451(0x7f0854e3, float:1.8121576E38)
                        if (r2 != r0) goto L58
                        android.widget.ImageView r0 = r3.LIZJ()
                        r0.setImageResource(r1)
                        goto L9
                    L56:
                        r0 = -1
                        goto L39
                    L58:
                        android.content.Context r0 = r3.getContext()
                        boolean r0 = X.C0Z8X.LIZ(r0)
                        if (r0 == 0) goto L6d
                        android.widget.ImageView r1 = r3.LIZJ()
                        r0 = 2131252450(0x7f0854e2, float:1.8121574E38)
                        r1.setImageResource(r0)
                        goto L9
                    L6d:
                        android.widget.ImageView r0 = r3.LIZJ()
                        r0.setImageResource(r1)
                        goto L9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1212090hXQ.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            };
            this.label = 1;
            if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
