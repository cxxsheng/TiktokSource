package com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout$computePadding$2", f = "LongPressPanelNavMiniLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LongPressPanelNavMiniLayout$computePadding$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $padding;
    public int label;
    public final /* synthetic */ LongPressPanelNavMiniLayout this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelNavMiniLayout$computePadding$2(LongPressPanelNavMiniLayout longPressPanelNavMiniLayout, int i, Continuation<? super LongPressPanelNavMiniLayout$computePadding$2> continuation) {
        super(2, continuation);
        this.this$0 = longPressPanelNavMiniLayout;
        this.$padding = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongPressPanelNavMiniLayout$computePadding$2(this.this$0, this.$padding, continuation);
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
            LongPressPanelNavMiniLayout longPressPanelNavMiniLayout = this.this$0;
            int i = this.$padding;
            int i2 = LongPressPanelNavMiniLayout.j;
            longPressPanelNavMiniLayout.setPadding(i, i2, i, i2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
