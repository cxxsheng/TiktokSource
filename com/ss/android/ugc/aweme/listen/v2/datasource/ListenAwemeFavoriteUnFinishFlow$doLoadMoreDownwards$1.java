package com.ss.android.ugc.aweme.listen.v2.datasource;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteUnFinishFlow$doLoadMoreDownwards$1", f = "ListenAwemeFavoriteUnFinishFlow.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class ListenAwemeFavoriteUnFinishFlow$doLoadMoreDownwards$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HashMap<String, Object> $extras;
    public int label;
    public final /* synthetic */ ListenAwemeFavoriteUnFinishFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeFavoriteUnFinishFlow$doLoadMoreDownwards$1(ListenAwemeFavoriteUnFinishFlow listenAwemeFavoriteUnFinishFlow, HashMap<String, Object> map, Continuation<? super ListenAwemeFavoriteUnFinishFlow$doLoadMoreDownwards$1> continuation) {
        super(2, continuation);
        this.this$0 = listenAwemeFavoriteUnFinishFlow;
        this.$extras = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListenAwemeFavoriteUnFinishFlow$doLoadMoreDownwards$1(this.this$0, this.$extras, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r3 = 1
            if (r0 == 0) goto L6e
            if (r0 != r3) goto La2
            kotlin.ResultKt.throwOnFailure(r11)
        Le:
            com.ss.android.ugc.aweme.feed.model.FeedItemList r11 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r11
            r2 = 0
            if (r11 == 0) goto L96
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteUnFinishFlow r5 = r10.this$0
            X.C0G27.LIZ(r11)
            java.util.List r0 = r11.getItems()
            r7 = 0
            if (r0 != 0) goto L2f
            int r0 = r11.getHasMore()
            if (r0 != 0) goto L2f
            int r0 = r11.getHasMore()
            if (r0 != r3) goto L6c
            r0 = 1
        L2c:
            r5.yl1(r2, r0)
        L2f:
            java.util.List r0 = r11.getItems()
            if (r0 == 0) goto L96
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r9 = r0.iterator()
        L3e:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r8 = r9.next()
            r0 = r8
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r4 = r0.getAid()
            if (r4 == 0) goto L3e
            java.util.Set<java.lang.String> r0 = r5.y
            boolean r0 = r0.contains(r4)
            r1 = r0 ^ 1
            java.util.Set<java.lang.String> r0 = r5.y
            boolean r0 = r0.contains(r4)
            if (r0 != 0) goto L66
            java.util.Set<java.lang.String> r0 = r5.y
            r0.add(r4)
        L66:
            if (r1 == 0) goto L3e
            r6.add(r8)
            goto L3e
        L6c:
            r0 = 0
            goto L2c
        L6e:
            kotlin.ResultKt.throwOnFailure(r11)
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteUnFinishFlow r2 = r10.this$0
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r10.$extras
            r10.label = r3
            java.lang.String r0 = "load_more"
            java.lang.Object r11 = r2.Il1(r0, r1, r10)
            if (r11 != r4) goto Le
            return r4
        L80:
            boolean r0 = com.ss.android.ugc.aweme.listen.v2.experiment.LACompilationExperimentKt.LIZ()
            java.util.List r1 = X.C20193913t8.LIZIZ(r7, r6, r0)
            int r0 = r11.getHasMore()
            if (r0 == r3) goto L8f
            r3 = 0
        L8f:
            r5.yl1(r1, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L9b
        L96:
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteUnFinishFlow r0 = r10.this$0
            r0.xl1()
        L9b:
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteUnFinishFlow r0 = r10.this$0
            r0.A = r2
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteUnFinishFlow$doLoadMoreDownwards$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
