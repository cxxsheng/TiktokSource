package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B4Y;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MediaPreloadComponent$preCreateHolder$1$1", f = "MediaPreloadComponent.kt", i = {}, l = {399}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class MediaPreloadComponent$preCreateHolder$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2Adapter $adapter;
    public final /* synthetic */ C1B4Y $config;
    public final /* synthetic */ RecyclerView $this_apply;
    public final /* synthetic */ int $type;
    public int I$0;
    public int I$1;
    public int I$2;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaPreloadComponent$preCreateHolder$1$1(C1B4Y c1b4y, C2Adapter c2Adapter, RecyclerView recyclerView, int i, Continuation<? super MediaPreloadComponent$preCreateHolder$1$1> continuation) {
        super(2, continuation);
        this.$config = c1b4y;
        this.$adapter = c2Adapter;
        this.$this_apply = recyclerView;
        this.$type = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaPreloadComponent$preCreateHolder$1$1(this.$config, this.$adapter, this.$this_apply, this.$type, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0049 -> B:6:0x001c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r8 = 1
            if (r0 == 0) goto L4c
            if (r0 != r8) goto L60
            int r7 = r10.I$2
            int r0 = r10.I$1
            int r1 = r10.I$0
            java.lang.Object r6 = r10.L$1
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            java.lang.Object r5 = r10.L$0
            androidx.recyclerview.widget.RecyclerView$Adapter r5 = (androidx.recyclerview.widget.RecyclerView.Adapter) r5
            kotlin.ResultKt.throwOnFailure(r11)
        L1c:
            int r7 = r7 + 1
        L1e:
            if (r7 >= r1) goto L5d
            androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r5.createViewHolder(r6, r0)
            java.lang.String r2 = "createViewHolder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            android.view.View r3 = r4.itemView
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            r3.setTag(r2)
            androidx.recyclerview.widget.RecyclerView$RecycledViewPool r2 = r6.getRecycledViewPool()
            r2.putRecycledView(r4)
            r10.L$0 = r5
            r10.L$1 = r6
            r10.I$0 = r1
            r10.I$1 = r0
            r10.I$2 = r7
            r10.label = r8
            java.lang.Object r2 = kotlinx.coroutines.YieldKt.yield(r10)
            if (r2 != r9) goto L1c
            return r9
        L4c:
            kotlin.ResultKt.throwOnFailure(r11)
            X.1B4Y r0 = r10.$config
            int r1 = r0.LJIIJ()
            com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter r5 = r10.$adapter
            androidx.recyclerview.widget.RecyclerView r6 = r10.$this_apply
            int r0 = r10.$type
            r7 = 0
            goto L1e
        L5d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MediaPreloadComponent$preCreateHolder$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
