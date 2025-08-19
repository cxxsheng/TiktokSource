package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C0M82;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.SupportFoldComponent$checkColumn$1$1", f = "SupportFoldComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SupportFoldComponent$checkColumn$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $firstPosition;
    public final /* synthetic */ RecyclerView $recyclerView;
    public int label;
    public final /* synthetic */ SupportFoldComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportFoldComponent$checkColumn$1$1(RecyclerView recyclerView, int i, SupportFoldComponent supportFoldComponent, Continuation<? super SupportFoldComponent$checkColumn$1$1> continuation) {
        super(2, continuation);
        this.$recyclerView = recyclerView;
        this.$firstPosition = i;
        this.this$0 = supportFoldComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SupportFoldComponent$checkColumn$1$1(this.$recyclerView, this.$firstPosition, this.this$0, continuation);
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
            Lazy lazy = DCPadHelper.LIZ;
            RecyclerView recyclerView = this.$recyclerView;
            int i = this.$firstPosition;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            recyclerView.getRecycledViewPool().clear();
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPosition(i);
            }
            this.this$0.LJIILIIL().M70(new C0M82(this.$firstPosition), IDispatcher.EventType.NONE);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
