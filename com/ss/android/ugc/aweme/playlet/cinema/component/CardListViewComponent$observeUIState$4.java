package com.ss.android.ugc.aweme.playlet.cinema.component;

import X.C1B11;
import X.C1B1A;
import X.C1B1C;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.component.CardListViewComponent$observeUIState$4", f = "CardListViewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CardListViewComponent$observeUIState$4 extends SuspendLambda implements Function2<C1B11, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $pageName;
    public final /* synthetic */ C2Feed $this_observeUIState;
    public final /* synthetic */ C1B1A $viewModel;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1B1C this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardListViewComponent$observeUIState$4(C1B1C c1b1c, String str, C1B1A c1b1a, C2Feed c2Feed, Continuation<? super CardListViewComponent$observeUIState$4> continuation) {
        super(2, continuation);
        this.this$0 = c1b1c;
        this.$pageName = str;
        this.$viewModel = c1b1a;
        this.$this_observeUIState = c2Feed;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CardListViewComponent$observeUIState$4 cardListViewComponent$observeUIState$4 = new CardListViewComponent$observeUIState$4(this.this$0, this.$pageName, this.$viewModel, this.$this_observeUIState, continuation);
        cardListViewComponent$observeUIState$4.L$0 = obj;
        return cardListViewComponent$observeUIState$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1B11 c1b11, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1b11, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.LJIIJ(this.$pageName, this.$viewModel, this.$this_observeUIState, (C1B11) this.L$0, "request");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
