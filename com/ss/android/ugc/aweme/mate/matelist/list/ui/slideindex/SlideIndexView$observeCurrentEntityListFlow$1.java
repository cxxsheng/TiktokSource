package com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex;

import X.C370730EYq;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView$updateUISelectEntity$2;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView$observeCurrentEntityListFlow$1", f = "SlideIndexView.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SlideIndexView$observeCurrentEntityListFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SlideIndexView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideIndexView$observeCurrentEntityListFlow$1(SlideIndexView slideIndexView, Continuation<? super SlideIndexView$observeCurrentEntityListFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = slideIndexView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SlideIndexView$observeCurrentEntityListFlow$1(this.this$0, continuation);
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
            final SlideIndexView slideIndexView = this.this$0;
            MutableStateFlow<C370730EYq> mutableStateFlow = slideIndexView.d;
            FlowCollector<? super C370730EYq> flowCollector = new FlowCollector() { // from class: X.0EYu
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    C370730EYq c370730EYq = (C370730EYq) obj2;
                    if (c370730EYq != null && !Intrinsics.areEqual(c370730EYq.LIZ, slideIndexView.f)) {
                        SlideIndexView slideIndexView2 = slideIndexView;
                        slideIndexView2.getClass();
                        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new SlideIndexView$updateUISelectEntity$2(slideIndexView2, null), continuation);
                        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objWithContext = Unit.INSTANCE;
                        }
                        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return Unit.INSTANCE;
                        }
                        return objWithContext;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
