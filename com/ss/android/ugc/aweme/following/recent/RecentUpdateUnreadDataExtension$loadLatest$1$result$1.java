package com.ss.android.ugc.aweme.following.recent;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$loadLatest$1$result$1", f = "RecentUpdateUnreadDataExtension.kt", i = {}, l = {452}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RecentUpdateUnreadDataExtension$loadLatest$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Aweme>>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ RecentUpdateUnreadDataExtension this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentUpdateUnreadDataExtension$loadLatest$1$result$1(RecentUpdateUnreadDataExtension recentUpdateUnreadDataExtension, Continuation<? super RecentUpdateUnreadDataExtension$loadLatest$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = recentUpdateUnreadDataExtension;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecentUpdateUnreadDataExtension$loadLatest$1$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Aweme>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecentUpdateUnreadDataExtension recentUpdateUnreadDataExtension;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                recentUpdateUnreadDataExtension = (RecentUpdateUnreadDataExtension) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            recentUpdateUnreadDataExtension = this.this$0;
            this.L$0 = recentUpdateUnreadDataExtension;
            this.label = 1;
            obj = recentUpdateUnreadDataExtension.doLoadLatest(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return recentUpdateUnreadDataExtension.buildFullLoadLatestData((List) obj);
    }
}
