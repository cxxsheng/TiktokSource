package com.ss.android.ugc.aweme.search.common.kiwifruit;

import X.C1212300hXl;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler$attachObserver$1", f = "KiwiFruitHandler.kt", i = {}, l = {750}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BasicFruitHandler$attachObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BasicFruitHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicFruitHandler$attachObserver$1(BasicFruitHandler basicFruitHandler, Continuation<? super BasicFruitHandler$attachObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = basicFruitHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasicFruitHandler$attachObserver$1(this.this$0, continuation);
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
            StateFlow<Pair<C1212300hXl, Boolean>> stateFlow = basicFruitHandler.k.b;
            FlowCollector<? super Pair<C1212300hXl, Boolean>> flowCollector = new FlowCollector() { // from class: X.0hXS
                /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x00e6  */
                /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
                /* JADX WARN: Removed duplicated region for block: B:71:0x0135  */
                /* JADX WARN: Removed duplicated region for block: B:81:0x016e  */
                /* JADX WARN: Type inference failed for: r3v4, types: [X.0hXZ, java.lang.Runnable] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        Method dump skipped, instructions count: 434
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1212110hXS.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
