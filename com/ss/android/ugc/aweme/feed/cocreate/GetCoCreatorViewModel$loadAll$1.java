package com.ss.android.ugc.aweme.feed.cocreate;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel$loadAll$1", f = "GetCoCreatorViewModel.kt", i = {}, l = {95, 104}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GetCoCreatorViewModel$loadAll$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ GetCoCreatorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCoCreatorViewModel$loadAll$1(GetCoCreatorViewModel getCoCreatorViewModel, Continuation<? super GetCoCreatorViewModel$loadAll$1> continuation) {
        super(2, continuation);
        this.this$0 = getCoCreatorViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetCoCreatorViewModel$loadAll$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        if (r7.this$0.a != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002f -> B:29:0x0032). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r6 = 2
            r4 = 1
            if (r0 == 0) goto L1a
            if (r0 == r4) goto L14
            if (r0 != r6) goto L68
            kotlin.ResultKt.throwOnFailure(r8)
        L11:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L14:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L18
            goto L32
        L18:
            r4 = move-exception
            goto L40
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
        L1d:
            kotlinx.coroutines.CoroutineDispatcher r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L3d
            com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel$loadAll$1$result$1 r2 = new com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel$loadAll$1$result$1     // Catch: java.lang.Exception -> L3d
            com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel r1 = r7.this$0     // Catch: java.lang.Exception -> L3d
            r0 = 0
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L3d
            r7.label = r4     // Catch: java.lang.Exception -> L3d
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r7)     // Catch: java.lang.Exception -> L3d
            if (r8 != r5) goto L32
            goto L70
        L32:
            com.ss.android.ugc.aweme.feed.cocreate.panel.data.GetCoCreatorListResponse r8 = (com.ss.android.ugc.aweme.feed.cocreate.panel.data.GetCoCreatorListResponse) r8     // Catch: java.lang.Exception -> L3f
            com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel r0 = r7.this$0     // Catch: java.lang.Exception -> L3f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Exception -> L3f
            r0.Yk1(r8)     // Catch: java.lang.Exception -> L3f
            goto L51
        L3d:
            r4 = move-exception
            goto L40
        L3f:
            r4 = move-exception
        L40:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.coc.GetCoCreatorViewModel$loadAll$1"
            java.lang.String r0 = "invokeSuspend"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel r1 = r7.this$0
            r0 = 0
            r1.a = r0
            goto L57
        L51:
            com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel r0 = r7.this$0
            boolean r0 = r0.a
            if (r0 != 0) goto L1d
        L57:
            com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel r0 = r7.this$0
            kotlinx.coroutines.flow.MutableSharedFlow<java.util.List<com.ss.ugc.aweme.CoCreatorStruct>> r1 = r0.i
            java.util.List r0 = r0.Zk1()
            r7.label = r6
            java.lang.Object r0 = r1.emit(r0, r7)
            if (r0 != r5) goto L11
            return r5
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L70:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel$loadAll$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
