package com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex;

import X.C370820EYz;
import X.C379530Enc;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import java.util.List;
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
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexViewModule$observeSource$1", f = "SlideIndexView.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SlideIndexViewModule$observeSource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C379530Enc this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideIndexViewModule$observeSource$1(C379530Enc c379530Enc, Continuation<? super SlideIndexViewModule$observeSource$1> continuation) {
        super(2, continuation);
        this.this$0 = c379530Enc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SlideIndexViewModule$observeSource$1(this.this$0, continuation);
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
            MutableStateFlow<List<C370820EYz>> slideIndexEntryFlow = this.this$0.LIZ.getSlideIndexEntryFlow();
            final C379530Enc c379530Enc = this.this$0;
            FlowCollector<? super List<C370820EYz>> flowCollector = new FlowCollector() { // from class: X.0EZ2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    float f;
                    List list = (List) obj2;
                    TextView textView = c379530Enc.LIZIZ;
                    if (textView != null) {
                        if (list.isEmpty()) {
                            f = 0.0f;
                        } else {
                            f = 1.0f;
                        }
                        textView.setAlpha(f);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (slideIndexEntryFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
