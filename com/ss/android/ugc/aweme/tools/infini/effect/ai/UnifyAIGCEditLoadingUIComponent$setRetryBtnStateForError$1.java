package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C416920GGh;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1", f = "UnifyAIGCEditLoadingUIComponent.kt", i = {}, l = {1387}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $msg;
    public final /* synthetic */ UnifyAIGCEditLoadingRetryState $retryBtnState;
    public final /* synthetic */ C416920GGh $retryData;
    public int label;
    public final /* synthetic */ UnifyAIGCEditLoadingUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1(C416920GGh c416920GGh, UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, String str, Continuation<? super UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1> continuation) {
        super(2, continuation);
        this.$retryData = c416920GGh;
        this.this$0 = unifyAIGCEditLoadingUIComponent;
        this.$retryBtnState = unifyAIGCEditLoadingRetryState;
        this.$msg = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1(this.$retryData, this.this$0, this.$retryBtnState, this.$msg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L1f
            if (r0 != r4) goto L3a
            kotlin.ResultKt.throwOnFailure(r7)
        Lf:
            X.0GGh r7 = (X.C416920GGh) r7
            if (r7 != 0) goto L42
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r2 = r6.this$0
            com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState r1 = r6.$retryBtnState
            java.lang.String r0 = r6.$msg
            r2.X0(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            X.0GGh r7 = r6.$retryData
            if (r7 != 0) goto L42
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1$retryDataToUse$1 r1 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1$retryDataToUse$1
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r0 = r6.this$0
            r1.<init>(r0, r3)
            r6.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r7 != r5) goto Lf
            return r5
        L3a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L42:
            X.0GID r0 = r7.LIZJ
            if (r0 == 0) goto L90
            int r0 = r0.LIZJ
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
        L4c:
            X.0GID r0 = r7.LIZJ
            if (r0 == 0) goto L52
            java.lang.String r3 = r0.LIZ
        L52:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r1 = r6.this$0
            com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState r0 = com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState.ERROR
            r1.V0(r0)
            if (r2 == 0) goto L88
            int r0 = r2.intValue()
            if (r0 == r4) goto L88
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r1 = r6.this$0
            com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState r0 = com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState.RETRY
            r1.U0(r0, r7)
        L68:
            if (r3 == 0) goto L70
            int r0 = r3.length()
            if (r0 != 0) goto L7d
        L70:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r0 = r6.this$0
            android.app.Activity r1 = X.C2274291DtI.LJ(r0)
            r0 = 2131866862(0x7f11b4ee, float:1.936775E38)
            java.lang.String r3 = r1.getString(r0)
        L7d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r0 = r6.this$0
            r0.T0(r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L88:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r1 = r6.this$0
            com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState r0 = com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState.NULL
            r1.U0(r0, r7)
            goto L68
        L90:
            r2 = r3
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
