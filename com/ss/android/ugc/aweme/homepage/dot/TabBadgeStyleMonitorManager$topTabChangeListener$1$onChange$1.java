package com.ss.android.ugc.aweme.homepage.dot;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager$topTabChangeListener$1$onChange$1", f = "TabBadgeStyleMonitorManager.kt", i = {0}, l = {61, BaseNotice.CREATOR}, m = "invokeSuspend", n = {"index"}, s = {"I$2"})
/* loaded from: classes54.dex */
public final class TabBadgeStyleMonitorManager$topTabChangeListener$1$onChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $countLimit;
    public final /* synthetic */ long $intervalTime;
    public final /* synthetic */ String $tabId;
    public int I$0;
    public int I$1;
    public int I$2;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ TabBadgeStyleMonitorManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabBadgeStyleMonitorManager$topTabChangeListener$1$onChange$1(int i, long j, TabBadgeStyleMonitorManager tabBadgeStyleMonitorManager, String str, Continuation<? super TabBadgeStyleMonitorManager$topTabChangeListener$1$onChange$1> continuation) {
        super(2, continuation);
        this.$countLimit = i;
        this.$intervalTime = j;
        this.this$0 = tabBadgeStyleMonitorManager;
        this.$tabId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabBadgeStyleMonitorManager$topTabChangeListener$1$onChange$1(this.$countLimit, this.$intervalTime, this.this$0, this.$tabId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0077 -> B:7:0x001f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r9 = 2
            r8 = 1
            if (r0 == 0) goto L7a
            if (r0 == r8) goto L38
            if (r0 != r9) goto L8a
            int r5 = r12.I$1
            long r0 = r12.J$0
            int r7 = r12.I$0
            java.lang.Object r4 = r12.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r6 = r12.L$0
            com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager r6 = (com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager) r6
            kotlin.ResultKt.throwOnFailure(r13)
        L1f:
            int r11 = r5 + 1
        L21:
            if (r11 >= r7) goto L87
            r12.L$0 = r6
            r12.L$1 = r4
            r12.I$0 = r7
            r12.J$0 = r0
            r12.I$1 = r11
            r12.I$2 = r11
            r12.label = r8
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r0, r12)
            if (r2 != r10) goto L4c
            return r10
        L38:
            int r11 = r12.I$2
            int r5 = r12.I$1
            long r0 = r12.J$0
            int r7 = r12.I$0
            java.lang.Object r4 = r12.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r6 = r12.L$0
            com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager r6 = (com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager) r6
            kotlin.ResultKt.throwOnFailure(r13)
            goto L4d
        L4c:
            r5 = r11
        L4d:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "onTopTabChange_"
            r3.append(r2)
            r3.append(r4)
            java.lang.String r2 = "_repeat_"
            r3.append(r2)
            int r2 = r11 + 1
            r3.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r12.L$0 = r6
            r12.L$1 = r4
            r12.I$0 = r7
            r12.J$0 = r0
            r12.I$1 = r5
            r12.label = r9
            java.lang.Object r2 = r6.LIZJ(r4, r2, r12)
            if (r2 != r10) goto L1f
            return r10
        L7a:
            kotlin.ResultKt.throwOnFailure(r13)
            int r7 = r12.$countLimit
            long r0 = r12.$intervalTime
            com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager r6 = r12.this$0
            java.lang.String r4 = r12.$tabId
            r11 = 0
            goto L21
        L87:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager$topTabChangeListener$1$onChange$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
