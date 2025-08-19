package com.ss.android.ugc.aweme.feed.danmaku.ui;

import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel$observeListViewModel$2", f = "DanmakuListDelegatePanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuListDelegatePanel$observeListViewModel$2 extends SuspendLambda implements Function2<EzPagingEvent.Success<DanmakuStruct>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DanmakuListDelegatePanel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuListDelegatePanel$observeListViewModel$2(DanmakuListDelegatePanel danmakuListDelegatePanel, Continuation<? super DanmakuListDelegatePanel$observeListViewModel$2> continuation) {
        super(2, continuation);
        this.this$0 = danmakuListDelegatePanel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuListDelegatePanel$observeListViewModel$2 danmakuListDelegatePanel$observeListViewModel$2 = new DanmakuListDelegatePanel$observeListViewModel$2(this.this$0, continuation);
        danmakuListDelegatePanel$observeListViewModel$2.L$0 = obj;
        return danmakuListDelegatePanel$observeListViewModel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EzPagingEvent.Success<DanmakuStruct> success, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            if (r0 != 0) goto L92
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r3 = r6.L$0
            com.bytedance.ies.ezlist.paging.EzPagingEvent$Success r3 = (com.bytedance.ies.ezlist.paging.EzPagingEvent.Success) r3
            boolean r1 = r3 instanceof com.bytedance.ies.ezlist.paging.EzPagingEvent.Success.Refresh
            r5 = 0
            if (r1 == 0) goto L1c
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel r0 = r6.this$0
            androidx.recyclerview.widget.RecyclerView r0 = r0.d
            if (r0 == 0) goto L1c
            r0.scrollToPosition(r5)
        L1c:
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel r4 = r6.this$0
            boolean r0 = r3 instanceof X.C0XEX
            r2 = 1
            if (r0 == 0) goto L5e
            r1 = r3
            X.0XEX r1 = (X.C0XEX) r1
            java.util.List r0 = r1.getData()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L35
            boolean r0 = r1.LIZLLL
            if (r0 != 0) goto L35
        L34:
            r5 = 1
        L35:
            r4.i = r5
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel r0 = r6.this$0
            boolean r0 = r0.i
            if (r0 == 0) goto L56
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "empty list "
            r1.append(r0)
            java.util.List r0 = r3.getData()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DanmakuListDelegatePanel"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1)
        L56:
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel r0 = r6.this$0
            r0.LJIIIIZZ(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5e:
            boolean r0 = r3 instanceof X.C0XEW
            if (r0 == 0) goto L74
            r1 = r3
            X.0XEW r1 = (X.C0XEW) r1
            java.util.List r0 = r1.getData()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L35
            boolean r0 = r1.LIZLLL
            if (r0 != 0) goto L35
            goto L34
        L74:
            if (r1 == 0) goto L8c
            r1 = r3
            com.bytedance.ies.ezlist.paging.EzPagingEvent$Success$Refresh r1 = (com.bytedance.ies.ezlist.paging.EzPagingEvent.Success.Refresh) r1
            java.util.List r0 = r1.getData()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L35
            boolean r0 = r1.LIZLLL
            if (r0 != 0) goto L35
            boolean r0 = r1.LJ
            if (r0 != 0) goto L35
            goto L34
        L8c:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L92:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel$observeListViewModel$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
