package com.ss.android.ugc.aweme.storytab.data;

import X.C972660bJF;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.storytab.data.Story24NetRepo$getFeedsWhenRefresh$2", f = "Story24Api.kt", i = {1, 2}, l = {58, 92, 97}, m = "invokeSuspend", n = {"userItemAsync", "feedResult"}, s = {"L$0", "L$0"})
/* loaded from: classes17.dex */
public final class Story24NetRepo$getFeedsWhenRefresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Story24FeedListResp>>, Object> {
    public final /* synthetic */ boolean $isFromDetail;
    public final /* synthetic */ C972660bJF $param;
    public final /* synthetic */ User $user;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story24NetRepo$getFeedsWhenRefresh$2(C972660bJF c972660bJF, User user, boolean z, Continuation<? super Story24NetRepo$getFeedsWhenRefresh$2> continuation) {
        super(2, continuation);
        this.$param = c972660bJF;
        this.$user = user;
        this.$isFromDetail = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Story24NetRepo$getFeedsWhenRefresh$2 story24NetRepo$getFeedsWhenRefresh$2 = new Story24NetRepo$getFeedsWhenRefresh$2(this.$param, this.$user, this.$isFromDetail, continuation);
        story24NetRepo$getFeedsWhenRefresh$2.L$0 = obj;
        return story24NetRepo$getFeedsWhenRefresh$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Story24FeedListResp>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Story24FeedListResp>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Story24FeedListResp>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0150  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.storytab.data.Story24NetRepo$getFeedsWhenRefresh$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
