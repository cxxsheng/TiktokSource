package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert;

import X.C14IB;
import X.C14IC;
import X.C1B63;
import X.C1B9F;
import X.C21331418Td;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent$handleInsert$1$1$1$2", f = "DynamicInsertComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class DynamicInsertComponent$handleInsert$1$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $expectIndex;
    public final /* synthetic */ int $insertIndex;
    public final /* synthetic */ C14IC $task;
    public final /* synthetic */ C14IC $this_apply;
    public final /* synthetic */ DynamicInsertComponent $this_loop;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicInsertComponent$handleInsert$1$1$1$2(DynamicInsertComponent dynamicInsertComponent, int i, C14IC c14ic, int i2, C14IC c14ic2, Continuation<? super DynamicInsertComponent$handleInsert$1$1$1$2> continuation) {
        super(2, continuation);
        this.$this_loop = dynamicInsertComponent;
        this.$insertIndex = i;
        this.$this_apply = c14ic;
        this.$expectIndex = i2;
        this.$task = c14ic2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicInsertComponent$handleInsert$1$1$1$2(this.$this_loop, this.$insertIndex, this.$this_apply, this.$expectIndex, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final RecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DynamicInsertComponent dynamicInsertComponent = this.$this_loop;
            int i = this.$insertIndex;
            C1B63 c1b63 = dynamicInsertComponent.LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                boolean z = false;
                if (i == 0) {
                    recyclerView.scrollToPosition(0);
                    TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.14IE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            recyclerView.smoothScrollToPosition(0);
                        }
                    });
                } else if (i > 0 && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i - 1)) != null) {
                    int top = (viewHolderFindViewHolderForAdapterPosition.itemView.getTop() + (viewHolderFindViewHolderForAdapterPosition.itemView.getHeight() / 2)) - (recyclerView.getHeight() / 2);
                    if (top > 0) {
                        recyclerView.smoothScrollBy(0, top);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dynamic insert success，need scroll:");
                    if (top > 0) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(",offset:");
                    sb.append(top);
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                }
                recyclerView.setItemAnimator(new C1B9F(recyclerView));
            }
            this.$this_loop.LJIILIIL().getDataContext().addAll(this.$insertIndex, this.$this_apply.LIZJ);
            C1B63 c1b632 = this.$this_loop.LJIILIIL().getViewContext().LIZ;
            if (c1b632 != null) {
                c1b632.LJ();
            }
            this.$this_apply.getClass();
            DynamicInsertComponent dynamicInsertComponent2 = this.$this_loop;
            C14IC c14ic = this.$this_apply;
            Integer numBoxInt = Boxing.boxInt(this.$expectIndex);
            Integer numBoxInt2 = Boxing.boxInt(this.$insertIndex);
            dynamicInsertComponent2.getClass();
            DynamicInsertComponent.LJJIJIIJIL(c14ic, "success", numBoxInt, numBoxInt2, null);
            C14IB.LIZIZ(this.$task, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
