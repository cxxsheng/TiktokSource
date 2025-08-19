package com.bytedance.ies.ugc.aweme.hangout.cache;

import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager$feedLocalRequest$response$1", f = "HangoutFeedHistoryManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class HangoutFeedHistoryManager$feedLocalRequest$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HangoutFeedListResponse>, Object> {
    public final /* synthetic */ HangoutFeedRequestParam $requestParam;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HangoutFeedHistoryManager$feedLocalRequest$response$1(HangoutFeedRequestParam hangoutFeedRequestParam, Continuation<? super HangoutFeedHistoryManager$feedLocalRequest$response$1> continuation) {
        super(2, continuation);
        this.$requestParam = hangoutFeedRequestParam;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HangoutFeedHistoryManager$feedLocalRequest$response$1(this.$requestParam, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HangoutFeedListResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            if (r0 != 0) goto Lbc
            kotlin.ResultKt.throwOnFailure(r11)
            com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam r0 = r10.$requestParam
            r0.updateRequestStartTime()
            com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager r0 = com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager.LIZ
            com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam r1 = r10.$requestParam
            r0 = 6
            r1.sourceType(r0)
            r9 = 0
            r1.updateNetFlag(r9)
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0
            r8 = 1
            r0.compareAndSet(r8, r9)
            r5 = 0
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager.LJ     // Catch: java.lang.Throwable -> La8
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> La8
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0     // Catch: java.lang.Throwable -> La8
            java.lang.Object r0 = r0.getAndSet(r5)     // Catch: java.lang.Throwable -> La8
            X.0sTn r0 = (X.C1632680sTn) r0     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L44
            java.lang.Object r7 = r0.LIZ()     // Catch: java.lang.Throwable -> La8
            com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse r7 = (com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse) r7     // Catch: java.lang.Throwable -> La8
            if (r7 == 0) goto Lbb
            r7.setReqParam(r1)     // Catch: java.lang.Throwable -> La8
            goto L4f
        L44:
            java.lang.String r0 = "homepage_hangout_placeholder_getter"
            com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse r7 = com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager.LIZJ(r0, r9)     // Catch: java.lang.Throwable -> La8
            if (r7 == 0) goto Lbb
            r7.setReqParam(r1)     // Catch: java.lang.Throwable -> La8
        L4f:
            com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam r6 = r10.$requestParam
            com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager r0 = com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager.LIZ
            java.util.List r1 = r7.getFeedList()
            if (r1 == 0) goto La1
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto La1
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r5 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r1.iterator()
            r2 = -1
        L6d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r0 = r3.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.LLIIIZ(r0)
            if (r1 == 0) goto L6d
            java.lang.String r0 = r1.getAid()
            if (r0 == 0) goto L6d
            int r0 = r0.length()
            if (r0 == 0) goto L6d
            r4.add(r1)
            int r2 = r2 + 1
            com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra r0 = r1.getHangoutClientExtra()
            if (r0 == 0) goto L9c
            r0.LJIIIIZZ(r9)
            r0.LJIIIZ(r2)
        L9c:
            X.C1BCM.LJJIIJ(r1, r8)
            goto L6d
        La0:
            r1 = r4
        La1:
            r7.setFeedList(r1)
            r6.updateRequestEndTime()
            return r7
        La8:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.han.ca.han5"
            java.lang.String r0 = "ghisd"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lbb:
            return r5
        Lbc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager$feedLocalRequest$response$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
