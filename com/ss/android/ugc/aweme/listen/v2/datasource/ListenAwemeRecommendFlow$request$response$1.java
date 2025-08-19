package com.ss.android.ugc.aweme.listen.v2.datasource;

import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow$request$response$1", f = "ListenAwemeRecommendFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class ListenAwemeRecommendFlow$request$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FeedItemList>, Object> {
    public final /* synthetic */ HashMap<String, Object> $extras;
    public final /* synthetic */ String $type;
    public int label;
    public final /* synthetic */ ListenAwemeRecommendFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeRecommendFlow$request$response$1(ListenAwemeRecommendFlow listenAwemeRecommendFlow, String str, HashMap<String, Object> map, Continuation<? super ListenAwemeRecommendFlow$request$response$1> continuation) {
        super(2, continuation);
        this.this$0 = listenAwemeRecommendFlow;
        this.$type = str;
        this.$extras = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListenAwemeRecommendFlow$request$response$1(this.this$0, this.$type, this.$extras, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FeedItemList> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow$request$response$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
