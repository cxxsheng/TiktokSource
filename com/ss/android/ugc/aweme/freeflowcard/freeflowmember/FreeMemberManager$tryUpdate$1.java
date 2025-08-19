package com.ss.android.ugc.aweme.freeflowcard.freeflowmember;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager$tryUpdate$1", f = "FreeMemberManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes47.dex */
public final class FreeMemberManager$tryUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public FreeMemberManager$tryUpdate$1(Continuation<? super FreeMemberManager$tryUpdate$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FreeMemberManager$tryUpdate$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            if (r0 != 0) goto Ld0
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.a
            r7 = 1
            com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.g = r7
            com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager r6 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.a
            monitor-enter(r6)
            X.1G1l r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.j     // Catch: java.lang.Throwable -> Lcd
            r5 = 0
            if (r0 == 0) goto L29
            X.1G1m r1 = r0.LJFF     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = r1.LIZJ     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L27
            long r3 = r1.LJFF     // Catch: java.lang.Throwable -> Lcd
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L27
            r0 = 1
            goto L2b
        L27:
            r0 = 0
            goto L2b
        L29:
            r0 = 0
            goto L35
        L2b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L29
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Lcd
        L35:
            com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.b = r0     // Catch: java.lang.Throwable -> Lcd
            X.1G1l r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.j     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L41
            X.1G1m r0 = r0.LJFF     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r0.LJJ     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto L43
        L41:
            java.lang.String r0 = "[]"
        L43:
            com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.c = r0     // Catch: java.lang.Throwable -> Lcd
            X.1G1l r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.j     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L4f
            X.1G1m r0 = r0.LJFF     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r0.LJII     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto L51
        L4f:
            java.lang.String r0 = ""
        L51:
            com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.d = r0     // Catch: java.lang.Throwable -> Lcd
            X.1G1l r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.j     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L5d
            X.1G1m r0 = r0.LJFF     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r0.LJJI     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto L5f
        L5d:
            java.lang.String r0 = ""
        L5f:
            com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.e = r0     // Catch: java.lang.Throwable -> Lcd
            com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.h = r7     // Catch: java.lang.Throwable -> Lcd
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lcd
            com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.f = r0     // Catch: java.lang.Throwable -> Lcd
            monitor-exit(r6)
            java.lang.String r3 = "FreeMemberManager"
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "save data with isFlowCard("
            r2.append(r0)
            boolean r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.b
            r2.append(r0)
            java.lang.String r0 = ") lastUpdateTime("
            r2.append(r0)
            long r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.f
            r2.append(r0)
            r0 = 41
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r3, r1)
            com.bytedance.keva.Keva r2 = r6.LIZLLL()
            java.lang.String r1 = "is_flow_card"
            boolean r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.b
            r2.storeBoolean(r1, r0)
            com.bytedance.keva.Keva r2 = r6.LIZLLL()
            java.lang.String r1 = "order_flow_button_tips"
            java.lang.String r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.d
            r2.storeString(r1, r0)
            com.bytedance.keva.Keva r2 = r6.LIZLLL()
            java.lang.String r1 = "order_page_url_from_server"
            java.lang.String r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.e
            r2.storeString(r1, r0)
            com.bytedance.keva.Keva r2 = r6.LIZLLL()
            java.lang.String r1 = "experiment_data"
            java.lang.String r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.c
            r2.storeString(r1, r0)
            com.bytedance.keva.Keva r3 = r6.LIZLLL()
            java.lang.String r2 = "last_update_time"
            long r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.f
            r3.storeLong(r2, r0)
            com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager.g = r5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lcd:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        Ld0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager$tryUpdate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
