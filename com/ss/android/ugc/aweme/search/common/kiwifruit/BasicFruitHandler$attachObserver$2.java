package com.ss.android.ugc.aweme.search.common.kiwifruit;

import X.C370610EYe;
import android.view.View;
import android.widget.TextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler$attachObserver$2", f = "KiwiFruitHandler.kt", i = {}, l = {763}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BasicFruitHandler$attachObserver$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BasicFruitHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicFruitHandler$attachObserver$2(BasicFruitHandler basicFruitHandler, Continuation<? super BasicFruitHandler$attachObserver$2> continuation) {
        super(2, continuation);
        this.this$0 = basicFruitHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasicFruitHandler$attachObserver$2(this.this$0, continuation);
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
            StateFlow<C370610EYe> stateFlow = basicFruitHandler.k.d;
            FlowCollector<? super C370610EYe> flowCollector = new FlowCollector() { // from class: X.0EuV
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    C370610EYe c370610EYe = (C370610EYe) obj2;
                    if (c370610EYe.LIZ) {
                        ViewExtensionsKt.LJIIIIZZ((View) basicFruitHandler.h.getValue());
                    } else {
                        ViewExtensionsKt.LJII((View) basicFruitHandler.h.getValue());
                    }
                    ((TextView) basicFruitHandler.i.getValue()).setText(c370610EYe.LIZIZ);
                    return Unit.INSTANCE;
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
