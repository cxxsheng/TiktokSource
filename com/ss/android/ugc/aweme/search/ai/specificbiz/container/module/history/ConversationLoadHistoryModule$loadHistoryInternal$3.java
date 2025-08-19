package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import X.C898510Z6o;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationLoadHistoryModule$loadHistoryInternal$3", f = "ConversationLoadHistoryModule.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class ConversationLoadHistoryModule$loadHistoryInternal$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C898510Z6o>, Object> {
    public final /* synthetic */ Ref.LongRef $tsNow;
    public final /* synthetic */ Ref.LongRef $tsOld;
    public int label;
    public final /* synthetic */ ConversationLoadHistoryModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationLoadHistoryModule$loadHistoryInternal$3(Ref.LongRef longRef, Ref.LongRef longRef2, ConversationLoadHistoryModule conversationLoadHistoryModule, Continuation<? super ConversationLoadHistoryModule$loadHistoryInternal$3> continuation) {
        super(2, continuation);
        this.$tsOld = longRef;
        this.$tsNow = longRef2;
        this.this$0 = conversationLoadHistoryModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConversationLoadHistoryModule$loadHistoryInternal$3(this.$tsOld, this.$tsNow, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C898510Z6o> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            r5 = r16
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r15.label
            r4 = 0
            r2 = 1
            if (r0 == 0) goto L17
            if (r0 != r2) goto Lf
            goto L69
        Lf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L17:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi$RealApi r6 = com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi.LIZ()     // Catch: java.lang.Exception -> L9c
            kotlin.jvm.internal.Ref$LongRef r0 = r15.$tsOld     // Catch: java.lang.Exception -> L9c
            long r7 = r0.element     // Catch: java.lang.Exception -> L9c
            kotlin.jvm.internal.Ref$LongRef r0 = r15.$tsNow     // Catch: java.lang.Exception -> L9c
            long r9 = r0.element     // Catch: java.lang.Exception -> L9c
            boolean r0 = X.C1189260gwb.LIZ     // Catch: java.lang.Exception -> L9c
            r5 = 0
            if (r0 == 0) goto L2d
            r11 = 1
            goto L2e
        L2d:
            r11 = 0
        L2e:
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationLoadHistoryModule r0 = r15.this$0     // Catch: java.lang.Exception -> L9c
            X.0hJy r0 = r0.L0()     // Catch: java.lang.Exception -> L9c
            if (r0 == 0) goto L40
            com.bytedance.ies.sdk.widgets.NextLiveData<java.lang.String> r0 = r0.g     // Catch: java.lang.Exception -> L9c
            java.lang.Object r14 = r0.getValue()     // Catch: java.lang.Exception -> L9c
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L9c
            if (r14 != 0) goto L42
        L40:
            java.lang.String r14 = ""
        L42:
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationLoadHistoryModule r0 = r15.this$0     // Catch: java.lang.Exception -> L9c
            X.0hJy r1 = r0.L0()     // Catch: java.lang.Exception -> L9c
            if (r1 == 0) goto L58
            java.lang.String r12 = r1.h     // Catch: java.lang.Exception -> L9c
            if (r12 == 0) goto L54
            int r0 = r12.length()     // Catch: java.lang.Exception -> L9c
            if (r0 != 0) goto L55
        L54:
            r5 = 1
        L55:
            if (r5 != 0) goto L58
            goto L5a
        L58:
            r12 = r4
            goto L5c
        L5a:
            r1.h = r4     // Catch: java.lang.Exception -> L9c
        L5c:
            java.lang.String r13 = "conversation"
            r16 = 792(0x318, float:1.11E-42)
            r15.label = r2     // Catch: java.lang.Exception -> L9c
            java.lang.Object r5 = X.C1200180hED.LIZ(r6, r7, r9, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> L9c
            if (r5 != r3) goto L6c
            return r3
        L69:
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L9c
        L6c:
            X.0Z6o r5 = (X.C898510Z6o) r5     // Catch: java.lang.Exception -> L9c
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationLoadHistoryModule r0 = r15.this$0     // Catch: java.lang.Exception -> L9c
            r0.getClass()     // Catch: java.lang.Exception -> L9c
            java.util.concurrent.CopyOnWriteArrayList r0 = r5.getBusinessData()     // Catch: java.lang.Exception -> L9c
            if (r0 == 0) goto L9b
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Exception -> L9c
        L7d:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L9c
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Exception -> L9c
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = (com.ss.ugc.android.cachalot.core.model.BusinessDataItem) r0     // Catch: java.lang.Exception -> L9c
            java.lang.Object r1 = r0.getData()     // Catch: java.lang.Exception -> L9c
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData     // Catch: java.lang.Exception -> L9c
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r1 = (com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData) r1     // Catch: java.lang.Exception -> L9c
            goto L95
        L94:
            r1 = r4
        L95:
            if (r1 == 0) goto L7d
            r1.setFromAI(r2)     // Catch: java.lang.Exception -> L9c
            goto L7d
        L9b:
            return r5
        L9c:
            r5 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.ai.specificbiz.con.mod.hi.ConversationLoadHistoryModule$loadHistoryInternal$3"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            com.bytedance.crash.Ensure.ensureNotReachHere(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationLoadHistoryModule$loadHistoryInternal$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
