package com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex;

import com.ss.android.ugc.aweme.mate.list.MateListState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.MateListSlideIndexView$observePageState$2$1", f = "MateListSlideIndexView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListSlideIndexView$observePageState$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MateListState $state;
    public int label;
    public final /* synthetic */ MateListSlideIndexView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListSlideIndexView$observePageState$2$1(MateListState mateListState, MateListSlideIndexView mateListSlideIndexView, Continuation<? super MateListSlideIndexView$observePageState$2$1> continuation) {
        super(2, continuation);
        this.$state = mateListState;
        this.this$0 = mateListSlideIndexView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListSlideIndexView$observePageState$2$1(this.$state, this.this$0, continuation);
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
            MateListState mateListState = this.$state;
            if (mateListState != MateListState.Content && mateListState != MateListState.Loading) {
                MateListSlideIndexView mateListSlideIndexView = this.this$0;
                if (mateListSlideIndexView != null) {
                    mateListSlideIndexView.setVisibility(8);
                }
            } else {
                MateListSlideIndexView mateListSlideIndexView2 = this.this$0;
                if (mateListSlideIndexView2 != null) {
                    mateListSlideIndexView2.setVisibility(0);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
