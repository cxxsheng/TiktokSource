package com.ss.android.ugc.aweme.mate.matesimplelist;

import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$1;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matesimplelist.MateSimpleListModule$initObserver$2", f = "MateSimpleListModule.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateSimpleListModule$initObserver$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateSimpleListModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSimpleListModule$initObserver$2(MateSimpleListModule mateSimpleListModule, Continuation<? super MateSimpleListModule$initObserver$2> continuation) {
        super(2, continuation);
        this.this$0 = mateSimpleListModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateSimpleListModule$initObserver$2(this.this$0, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MateSimpleListDataVM$special$$inlined$mapNotNull$1 mateSimpleListDataVM$special$$inlined$mapNotNull$1 = this.this$0.LIZ().h;
            final MateSimpleListModule mateSimpleListModule = this.this$0;
            FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: X.0EgX
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    int iIntValue = ((Number) obj2).intValue();
                    TextView textView = (TextView) mateSimpleListModule.g.getValue();
                    if (textView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("我的朋友 · ");
                        sb.append(iIntValue);
                        sb.append((char) 20154);
                        textView.setText(StringBuilderCache.release(sb));
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mateSimpleListDataVM$special$$inlined$mapNotNull$1.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
