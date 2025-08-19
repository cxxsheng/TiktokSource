package com.example.ug.explore.api.widget.utils;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.example.ug.explore.api.widget.utils.AppWidgetUpdateManager$startPolling$1", f = "AppwidgetUpdateManager.kt", i = {0}, l = {92}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class AppWidgetUpdateManager$startPolling$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public AppWidgetUpdateManager$startPolling$1(Continuation<? super AppWidgetUpdateManager$startPolling$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppWidgetUpdateManager$startPolling$1 appWidgetUpdateManager$startPolling$1 = new AppWidgetUpdateManager$startPolling$1(continuation);
        appWidgetUpdateManager$startPolling$1.L$0 = obj;
        return appWidgetUpdateManager$startPolling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[LOOP:1: B:13:0x0041->B:15:0x0047, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x009a -> B:6:0x0014). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            java.lang.String r6 = "AppwidgetUpdateManager"
            r5 = 1
            if (r0 == 0) goto L70
            if (r0 != r5) goto L9d
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            kotlin.ResultKt.throwOnFailure(r9)
        L14:
            java.util.ArrayList<java.lang.String> r0 = com.example.ug.explore.api.experiment.UgOptimizeWidgetRefreshSetting.LIZ
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            kotlin.Lazy r0 = com.example.ug.explore.api.experiment.UgOptimizeWidgetRefreshSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L27:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            com.example.ug.explore.api.widget.AppWidgetKey r0 = X.C1117860f5R.LIZIZ(r0)
            if (r0 == 0) goto L27
            r2.add(r0)
            goto L27
        L3d:
            java.util.Iterator r3 = r2.iterator()
        L41:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r2 = r3.next()
            com.example.ug.explore.api.widget.AppWidgetKey r2 = (com.example.ug.explore.api.widget.AppWidgetKey) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "run task done, requestUpdateWidget: "
            r1.append(r0)
            java.lang.String r0 = r2.getValue()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r6, r0)
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            r0 = 0
            X.C464620I3t.LIZJ(r1, r0, r2)
            goto L41
        L70:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
        L77:
            boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r4)
            if (r0 == 0) goto La5
            java.lang.String r0 = "执行轮询任务..."
            com.ss.android.agilelogger.ALog.d(r6, r0)
            kotlin.Lazy r0 = com.example.ug.explore.api.experiment.UgRefreshOptExpV2.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0I3z r0 = (X.C464680I3z) r0
            long r2 = r0.LIZIZ()
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            r8.L$0 = r4
            r8.label = r5
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r8)
            if (r0 != r7) goto L14
            return r7
        L9d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ug.explore.api.widget.utils.AppWidgetUpdateManager$startPolling$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
