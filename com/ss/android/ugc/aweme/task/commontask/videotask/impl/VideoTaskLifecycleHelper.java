package com.ss.android.ugc.aweme.task.commontask.videotask.impl;

/* loaded from: classes19.dex */
public final class VideoTaskLifecycleHelper {
    public static final VideoTaskLifecycleHelper LIZ = new VideoTaskLifecycleHelper();

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.InterfaceC1102410egW r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "task"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.task.core.api.ITaskService r0 = com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl.LJJII()
            if (r0 == 0) goto L1a
            r0.LJIL(r4)
            r0.LJIIIIZZ(r4)
            r0.LJIJJLI(r4)
            r0.LIZJ(r4)
            r0.LJIILL(r4)
        L1a:
            boolean r0 = r4 instanceof X.C1103580eiP
            if (r0 == 0) goto L83
            X.0eiP r4 = (X.C1103580eiP) r4
            if (r4 == 0) goto L83
            com.google.gson.Gson r0 = X.C1103610eiS.LIZ
            if (r5 != 0) goto L28
            java.lang.String r5 = "Expired"
        L28:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "clearCacheInLuckyDogSdk:"
            r1.append(r0)
            java.lang.String r0 = r4.getTaskKey()
            r1.append(r0)
            java.lang.String r0 = ",reason:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "VideoTaskLuckyDogHelper"
            com.ss.android.agilelogger.ALog.i(r3, r0)
            com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback r2 = com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskExecutor.LJII
            if (r2 == 0) goto L84
            java.lang.String r0 = "callback not null"
            com.ss.android.agilelogger.ALog.i(r3, r0)
            com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskCacheImpl r1 = com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskCacheImpl.LIZ
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.getCurUserId()
            if (r0 != 0) goto L62
        L60:
            java.lang.String r0 = ""
        L62:
            r1.getClass()
            X.0eiW r0 = com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskCacheImpl.LIZLLL(r4, r0)
            com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel r1 = X.C1103610eiS.LIZ(r0)
            if (r1 == 0) goto L84
            java.lang.String r0 = "bean not null"
            com.ss.android.agilelogger.ALog.i(r3, r0)
            r2.onFailure(r1, r5)
            r1 = 1
        L78:
            r0 = 553(0x229, float:7.75E-43)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r0 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r0 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r0
            com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt.onFalse(r1, r0)
        L83:
            return
        L84:
            r1 = 0
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskLifecycleHelper.LIZ(X.0egW, java.lang.String):void");
    }
}
