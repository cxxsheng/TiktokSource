package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.C0LWF;
import X.InterfaceC1868380ybx;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.ThreadPoolDispatcherKt;
import kotlinx.coroutines.channels.ActorKt;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes6.dex */
public final class SerialTaskDispatcherOld implements InterfaceC1868380ybx {
    public Thread LIZIZ;
    public final SendChannel<C0LWF> LIZJ;

    @Override // X.InterfaceC1868380ybx
    public final void destroy() {
        SendChannel.DefaultImpls.close$default(this.LIZJ, null, 1, null);
    }

    public SerialTaskDispatcherOld() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tempo_");
        sb.append(SystemClock.elapsedRealtime());
        this.LIZJ = ActorKt.actor$default(GlobalScope.INSTANCE, ThreadPoolDispatcherKt.newSingleThreadContext(StringBuilderCache.release(sb)), 0, null, null, new SerialTaskDispatcherOld$actor$1(this, null), 14, null);
    }

    @Override // X.InterfaceC1868380ybx
    public final void LIZ(Function1 block, boolean z) {
        Intrinsics.checkNotNullParameter(block, "block");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083 A[RETURN] */
    /* JADX WARN: Type inference failed for: r7v4, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    @Override // X.InterfaceC1868380ybx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation r9, kotlin.jvm.functions.Function1 r10) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherOld$execute$1
            if (r0 == 0) goto L27
            r3 = r9
            com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherOld$execute$1 r3 = (com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherOld$execute$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L27
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r1 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r2 = 3
            r6 = 2
            r7 = 1
            r5 = 0
            if (r0 == 0) goto L3a
            if (r0 == r7) goto L52
            if (r0 == r6) goto L35
            if (r0 != r2) goto L2d
            goto L84
        L27:
            com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherOld$execute$1 r3 = new com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherOld$execute$1
            r3.<init>(r8, r9)
            goto L12
        L2d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L35:
            java.lang.Object r7 = r3.L$0
            kotlinx.coroutines.channels.ReceiveChannel r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7
            goto L76
        L3a:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Thread r1 = r8.LIZIZ
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L56
            r3.label = r7
            java.lang.Object r1 = r10.invoke(r3)
            if (r1 != r4) goto L55
            return r4
        L52:
            kotlin.ResultKt.throwOnFailure(r1)
        L55:
            return r1
        L56:
            kotlinx.coroutines.channels.SendChannel<X.0LWF> r0 = r8.LIZJ     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            boolean r0 = r0.isClosedForSend()     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            if (r0 != 0) goto L98
            r1 = 0
            r0 = 7
            kotlinx.coroutines.channels.Channel r7 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r1, r5, r5, r0, r5)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            kotlinx.coroutines.channels.SendChannel<X.0LWF> r1 = r8.LIZJ     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            X.0LWF r0 = new X.0LWF     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            r0.<init>(r7, r10)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            r3.L$0 = r7     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            r3.label = r6     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            java.lang.Object r0 = r1.send(r0, r3)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            if (r0 != r4) goto L79
            return r4
        L76:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
        L79:
            r3.L$0 = r5     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            r3.label = r2     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            java.lang.Object r1 = r7.receive(r3)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            if (r1 != r4) goto L87
            return r4
        L84:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
        L87:
            X.0LWG r1 = (X.C0LWG) r1     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            java.lang.Object r5 = r1.LIZ     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8c
            return r5
        L8c:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.evi.pip1.ta.ser18"
            java.lang.String r2 = "exe"
            java.lang.String r1 = "kotlinx/coroutines/channels/ClosedSendChannelException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L98:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherOld.LIZIZ(kotlin.coroutines.Continuation, kotlin.jvm.functions.Function1):java.lang.Object");
    }
}
