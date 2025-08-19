package com.ss.android.ugc.aweme.mate.matelist.list;

import X.C0FFH;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.MateListModule$bizTopPositionFlow$1$1$onScrolled$1", f = "MateListModule.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListModule$bizTopPositionFlow$1$1$onScrolled$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ RecyclerView $it;
    public int label;
    public final /* synthetic */ MateListModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListModule$bizTopPositionFlow$1$1$onScrolled$1(MateListModule mateListModule, RecyclerView recyclerView, Continuation<? super MateListModule$bizTopPositionFlow$1$1$onScrolled$1> continuation) {
        super(2, continuation);
        this.this$0 = mateListModule;
        this.$it = recyclerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListModule$bizTopPositionFlow$1$1$onScrolled$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<Integer> mutableStateFlow = this.this$0.p;
            RecyclerView.LayoutManager layoutManager = this.$it.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.WrapGridLayoutManager");
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            C0FFH c0ffh = (C0FFH) this.this$0.l.getValue();
            if (c0ffh.LIZ.LLLLL(c0ffh.LIZIZ) == 0) {
                i = 1;
            } else {
                i = 0;
            }
            Integer numBoxInt = Boxing.boxInt(iFindFirstVisibleItemPosition - i);
            this.label = 1;
            if (mutableStateFlow.emit(numBoxInt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
