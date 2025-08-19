package com.ss.android.ugc.aweme.storytab.data;

import X.C972660bJF;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.storytab.data.Story24NetRepo$getFeedsWhenRefresh$2$feedAsync$1", f = "Story24Api.kt", i = {0, 0, 0}, l = {69}, m = "invokeSuspend", n = {"result", "requestParams", "count"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes17.dex */
public final class Story24NetRepo$getFeedsWhenRefresh$2$feedAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Story24FeedListResp>>, Object> {
    public final /* synthetic */ C972660bJF $param;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story24NetRepo$getFeedsWhenRefresh$2$feedAsync$1(C972660bJF c972660bJF, Continuation<? super Story24NetRepo$getFeedsWhenRefresh$2$feedAsync$1> continuation) {
        super(2, continuation);
        this.$param = c972660bJF;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Story24NetRepo$getFeedsWhenRefresh$2$feedAsync$1(this.$param, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Story24FeedListResp>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Story24FeedListResp>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Story24FeedListResp>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cb, code lost:
    
        if (r2 >= 0) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0068  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Result] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, X.0bJF] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, X.0bJF] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0124 -> B:6:0x0022). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.storytab.data.Story24NetRepo$getFeedsWhenRefresh$2$feedAsync$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
