package com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex;

import X.C370820EYz;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView$mayRefreshIndexView$2", f = "SlideIndexView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SlideIndexView$mayRefreshIndexView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C370820EYz> $sourceEntities;
    public int label;
    public final /* synthetic */ SlideIndexView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideIndexView$mayRefreshIndexView$2(List<C370820EYz> list, SlideIndexView slideIndexView, Continuation<? super SlideIndexView$mayRefreshIndexView$2> continuation) {
        super(2, continuation);
        this.$sourceEntities = list;
        this.this$0 = slideIndexView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SlideIndexView$mayRefreshIndexView$2(this.$sourceEntities, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$sourceEntities.size() != this.this$0.c.size()) {
                this.this$0.LIZ(this.$sourceEntities);
                return Unit.INSTANCE;
            }
            int size = this.$sourceEntities.size();
            for (int i = 0; i < size; i++) {
                SlideIndexView slideIndexView = this.this$0;
                C370820EYz c370820EYz = this.$sourceEntities.get(i);
                if (slideIndexView.c.size() <= i || c370820EYz.LIZ != slideIndexView.c.get(i).LIZ) {
                    this.this$0.LIZ(this.$sourceEntities);
                    break;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
