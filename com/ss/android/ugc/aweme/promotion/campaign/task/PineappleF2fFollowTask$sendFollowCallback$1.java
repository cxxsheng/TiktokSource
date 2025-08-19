package com.ss.android.ugc.aweme.promotion.campaign.task;

import X.C1105780elx;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.promotion.campaign.task.PineappleF2fFollowTask$sendFollowCallback$1", f = "PineappleF2fFollowTask.kt", i = {}, l = {86, 92}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class PineappleF2fFollowTask$sendFollowCallback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, String> $paramMap;
    public int label;
    public final /* synthetic */ C1105780elx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PineappleF2fFollowTask$sendFollowCallback$1(Map<String, String> map, C1105780elx c1105780elx, Continuation<? super PineappleF2fFollowTask$sendFollowCallback$1> continuation) {
        super(2, continuation);
        this.$paramMap = map;
        this.this$0 = c1105780elx;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PineappleF2fFollowTask$sendFollowCallback$1(this.$paramMap, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(1:41)|(1:(1:(3:6|7|8)(2:36|37))(1:13))(3:9|10|(2:12|38))|14|39|15|(1:20)(1:19)|(1:22)|23|(2:33|(1:35))|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        r7 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, "c.s.a.u.aw.pro17.cam.ta.PineappleF2fFollowTask$sendFollowCallback$1", "invokeSuspend", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("followCallbackRewards request failed, ");
        r1.append(r7.getMessage());
        X.C531701vU.LIZ("pineapple_f2f_follow", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            java.lang.String r8 = "pineapple_f2f_follow"
            r6 = 2
            r2 = 1
            r4 = 0
            if (r0 == 0) goto L17
            if (r0 == r2) goto L2d
            if (r0 != r6) goto L9f
            kotlin.ResultKt.throwOnFailure(r10)
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L17:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.promotion.campaign.api.PineappleF2fFollowRepo.LIZ     // Catch: java.lang.Exception -> L57
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L57
            com.ss.android.ugc.aweme.promotion.campaign.api.PineappleF2fFollowCallbackApi r1 = (com.ss.android.ugc.aweme.promotion.campaign.api.PineappleF2fFollowCallbackApi) r1     // Catch: java.lang.Exception -> L57
            java.util.Map<java.lang.String, java.lang.String> r0 = r9.$paramMap     // Catch: java.lang.Exception -> L57
            r9.label = r2     // Catch: java.lang.Exception -> L57
            java.lang.Object r10 = r1.followCallbackRewards(r0, r9)     // Catch: java.lang.Exception -> L57
            if (r10 != r5) goto L30
            goto La7
        L2d:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L57
        L30:
            com.ss.android.ugc.aweme.promotion.campaign.api.F2fFollowCallbackResp r10 = (com.ss.android.ugc.aweme.promotion.campaign.api.F2fFollowCallbackResp) r10     // Catch: java.lang.Exception -> L57
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = "followCallbackRewards success, popupBase empty="
            r1.append(r0)     // Catch: java.lang.Exception -> L5a
            if (r10 == 0) goto L48
            X.0eep r0 = r10.LJJLIIIJLJLI()     // Catch: java.lang.Exception -> L5a
            if (r0 == 0) goto L48
            X.0em9 r0 = r0.LIZ()     // Catch: java.lang.Exception -> L5a
            goto L49
        L48:
            r0 = r4
        L49:
            if (r0 == 0) goto L4c
            r2 = 0
        L4c:
            r1.append(r2)     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L5a
            X.C531701vU.LIZ(r8, r0)     // Catch: java.lang.Exception -> L5a
            goto L7d
        L57:
            r7 = move-exception
            r10 = r4
            goto L5b
        L5a:
            r7 = move-exception
        L5b:
            java.lang.String r3 = "c.s.a.u.aw.pro17.cam.ta.PineappleF2fFollowTask$sendFollowCallback$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "followCallbackRewards request failed, "
            r1.append(r0)
            java.lang.String r0 = r7.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C531701vU.LIZ(r8, r0)
        L7d:
            if (r10 == 0) goto L14
            X.0eep r0 = r10.LJJLIIIJLJLI()
            if (r0 == 0) goto L14
            X.0em9 r3 = r0.LIZ()
            if (r3 == 0) goto L14
            X.0elx r2 = r9.this$0
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.promotion.campaign.task.PineappleF2fFollowTask$sendFollowCallback$1$1$1 r0 = new com.ss.android.ugc.aweme.promotion.campaign.task.PineappleF2fFollowTask$sendFollowCallback$1$1$1
            r0.<init>(r2, r3, r4)
            r9.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r9)
            if (r0 != r5) goto L14
            return r5
        L9f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La7:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.promotion.campaign.task.PineappleF2fFollowTask$sendFollowCallback$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
