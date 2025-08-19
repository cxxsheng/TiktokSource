package com.ss.android.ugc.aweme.network;

import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.network.RecommendRelatedDataSource$doLoad$2", f = "RecommendRelatedDataSource.kt", i = {1, 1, 1, 2}, l = {134, 143, 168}, m = "invokeSuspend", n = {"aid", "cache", "value", "aid"}, s = {"L$0", "L$1", "L$2", "L$0"})
/* loaded from: classes36.dex */
public final class RecommendRelatedDataSource$doLoad$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FeedItemList>, Object> {
    public final /* synthetic */ boolean $fromRefresh;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ RecommendRelatedDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendRelatedDataSource$doLoad$2(RecommendRelatedDataSource recommendRelatedDataSource, boolean z, Continuation<? super RecommendRelatedDataSource$doLoad$2> continuation) {
        super(2, continuation);
        this.this$0 = recommendRelatedDataSource;
        this.$fromRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendRelatedDataSource$doLoad$2(this.this$0, this.$fromRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FeedItemList> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x059b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.network.RecommendRelatedDataSource$doLoad$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
