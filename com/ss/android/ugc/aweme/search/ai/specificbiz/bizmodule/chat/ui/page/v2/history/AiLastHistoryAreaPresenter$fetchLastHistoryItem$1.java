package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history;

import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiLastHistoryAreaPresenter$fetchLastHistoryItem$1", f = "AiLastHistoryAreaPresenter.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AiLastHistoryAreaPresenter$fetchLastHistoryItem$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AiLastHistoryAreaPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiLastHistoryAreaPresenter$fetchLastHistoryItem$1(AiLastHistoryAreaPresenter aiLastHistoryAreaPresenter, Continuation<? super AiLastHistoryAreaPresenter$fetchLastHistoryItem$1> continuation) {
        super(2, continuation);
        this.this$0 = aiLastHistoryAreaPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiLastHistoryAreaPresenter$fetchLastHistoryItem$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiLastHistoryAreaPresenter$fetchLastHistoryItem$1$1", f = "AiLastHistoryAreaPresenter.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiLastHistoryAreaPresenter$fetchLastHistoryItem$1$1, reason: invalid class name */
    /* loaded from: classes20.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ AiLastHistoryAreaPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AiLastHistoryAreaPresenter aiLastHistoryAreaPresenter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aiLastHistoryAreaPresenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00aa A[Catch: Exception -> 0x00bd, TryCatch #0 {Exception -> 0x00bd, blocks: (B:21:0x005f, B:22:0x0062, B:24:0x006e, B:25:0x0074, B:27:0x0084, B:29:0x008a, B:31:0x0090, B:33:0x0098, B:34:0x009c, B:36:0x00a2, B:38:0x00aa, B:40:0x00b0, B:9:0x0017, B:11:0x0023, B:13:0x0027, B:15:0x002f, B:16:0x0033, B:19:0x0059), top: B:45:0x0007 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r10.label
                r2 = 1
                if (r0 == 0) goto L14
                if (r0 != r2) goto Lc
                goto L5f
            Lc:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L14:
                kotlin.ResultKt.throwOnFailure(r11)
                com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiLastHistoryAreaPresenter r0 = r10.this$0     // Catch: java.lang.Exception -> Lbd
                kotlin.Lazy r0 = r0.o     // Catch: java.lang.Exception -> Lbd
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> Lbd
                X.0hJx r0 = (X.C1203740hJx) r0     // Catch: java.lang.Exception -> Lbd
                if (r0 == 0) goto L59
                com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.Long> r0 = r0.f     // Catch: java.lang.Exception -> Lbd
                if (r0 == 0) goto L59
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> Lbd
                java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Exception -> Lbd
                if (r0 == 0) goto L59
                long r7 = r0.longValue()     // Catch: java.lang.Exception -> Lbd
            L33:
                com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi$RealApi r3 = com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi.LIZ()     // Catch: java.lang.Exception -> Lbd
                com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()     // Catch: java.lang.Exception -> Lbd
                java.lang.String r4 = r0.getCurUserId()     // Catch: java.lang.Exception -> Lbd
                java.lang.String r0 = "getCurUserId(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Exception -> Lbd
                com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> Lbd
                int r5 = r0.getAppId()     // Catch: java.lang.Exception -> Lbd
                java.lang.String r6 = com.ss.android.common.applog.TeaAgent.getServerDeviceId()     // Catch: java.lang.Exception -> Lbd
                r10.label = r2     // Catch: java.lang.Exception -> Lbd
                java.lang.String r9 = "latest_history"
                java.lang.Object r11 = r3.getLastHistoryItemInfo(r4, r5, r6, r7, r9, r10)     // Catch: java.lang.Exception -> Lbd
                if (r11 != r1) goto L62
                goto L5e
            L59:
                long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lbd
                goto L33
            L5e:
                return r1
            L5f:
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> Lbd
            L62:
                X.01gV r11 = (X.C438801gV) r11     // Catch: java.lang.Exception -> Lbd
                com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiLastHistoryAreaPresenter r1 = r10.this$0     // Catch: java.lang.Exception -> Lbd
                java.util.List r0 = r11.LIZ()     // Catch: java.lang.Exception -> Lbd
                r4 = 0
                r3 = 0
                if (r0 == 0) goto La8
                java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Exception -> Lbd
                X.0hLT r0 = (X.C1204680hLT) r0     // Catch: java.lang.Exception -> Lbd
            L74:
                r1.f12010t = r0     // Catch: java.lang.Exception -> Lbd
                com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiLastHistoryAreaPresenter r1 = r10.this$0     // Catch: java.lang.Exception -> Lbd
                com.ss.android.ugc.aweme.common.LogPbBean r0 = r11.LIZIZ()     // Catch: java.lang.Exception -> Lbd
                r1.u = r0     // Catch: java.lang.Exception -> Lbd
                com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiLastHistoryAreaPresenter r2 = r10.this$0     // Catch: java.lang.Exception -> Lbd
                X.0hJT r0 = r2.p     // Catch: java.lang.Exception -> Lbd
                if (r0 == 0) goto Laa
                java.lang.String r1 = r0.LIZIZ     // Catch: java.lang.Exception -> Lbd
                X.0hLT r0 = r2.f12010t     // Catch: java.lang.Exception -> Lbd
                if (r0 == 0) goto L9c
                java.util.List r0 = r0.LIZ()     // Catch: java.lang.Exception -> Lbd
                if (r0 == 0) goto L9c
                java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Exception -> Lbd
                X.0hLN r0 = (X.C1204620hLN) r0     // Catch: java.lang.Exception -> Lbd
                if (r0 == 0) goto L9c
                java.lang.String r3 = r0.LIZJ()     // Catch: java.lang.Exception -> Lbd
            L9c:
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)     // Catch: java.lang.Exception -> Lbd
                if (r0 == 0) goto Laa
                com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiLastHistoryAreaPresenter r0 = r10.this$0     // Catch: java.lang.Exception -> Lbd
                r0.c0()     // Catch: java.lang.Exception -> Lbd
                goto Lcc
            La8:
                r0 = r3
                goto L74
            Laa:
                com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiLastHistoryAreaPresenter r2 = r10.this$0     // Catch: java.lang.Exception -> Lbd
                android.widget.TextView r1 = r2.j     // Catch: java.lang.Exception -> Lbd
                if (r1 == 0) goto Lcc
                X.0hLO r0 = new X.0hLO     // Catch: java.lang.Exception -> Lbd
                r0.<init>()     // Catch: java.lang.Exception -> Lbd
                boolean r0 = t.TimonTransmit.android_view_View_post(r1, r0)     // Catch: java.lang.Exception -> Lbd
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)     // Catch: java.lang.Exception -> Lbd
                goto Lcc
            Lbd:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.hi.AiLastHistoryAreaPresenter$fetchLastHistoryItem$1$1"
                java.lang.String r2 = "invokeSuspend"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                com.bytedance.crash.Ensure.ensureNotReachHere(r4)
            Lcc:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiLastHistoryAreaPresenter$fetchLastHistoryItem$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
