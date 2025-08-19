package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ThemeVideoExitTask {
    public final List<String> LIZ;

    public ThemeVideoExitTask(List<String> exitID) {
        Intrinsics.checkNotNullParameter(exitID, "exitID");
        this.LIZ = exitID;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Result<com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.PastMemoryThemeVideoExitResponse>> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ThemeVideoExitTask$run$1
            if (r0 == 0) goto L20
            r6 = r10
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ThemeVideoExitTask$run$1 r6 = (com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ThemeVideoExitTask$run$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 1
            if (r0 == 0) goto L2e
            if (r0 != r5) goto L26
            goto L82
        L20:
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ThemeVideoExitTask$run$1 r6 = new com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ThemeVideoExitTask$run$1
            r6.<init>(r9, r10)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r2)
            java.util.List<java.lang.String> r0 = r9.LIZ
            boolean r0 = r0.isEmpty()
            r8 = 0
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.PastMemoryThemeVideoExitResponse r0 = new com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.PastMemoryThemeVideoExitResponse
            r0.<init>()
            r0.status_code = r8
            kotlin.Result.m1866constructorimpl(r0)
            return r0
        L45:
            com.ss.android.ugc.aweme.tools.AVApi r0 = com.ss.android.ugc.aweme.shortvideo.AVApiImpl.LIZ()     // Catch: java.lang.Throwable -> L8b
            java.lang.String r3 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L8b
            java.lang.String r0 = "getAPI_URL_PREFIX_SI(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.Class<com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.PastMemoryThemeVideoExitApi> r2 = com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.PastMemoryThemeVideoExitApi.class
            r1 = 0
            r0 = 1408(0x580, float:1.973E-42)
            java.lang.Object r4 = com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory.LIZ(r3, r2, r0, r1)     // Catch: java.lang.Throwable -> L8b
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.PastMemoryThemeVideoExitApi r4 = (com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.PastMemoryThemeVideoExitApi) r4     // Catch: java.lang.Throwable -> L8b
            kotlin.Pair[] r3 = new kotlin.Pair[r5]     // Catch: java.lang.Throwable -> L8b
            java.lang.String r2 = "id"
            com.google.gson.Gson r1 = com.ss.android.ugc.tools.CukaieManifest.LJ()     // Catch: java.lang.Throwable -> L8b
            java.util.List<java.lang.String> r0 = r9.LIZ     // Catch: java.lang.Throwable -> L8b
            java.lang.String r0 = r1.toJson(r0)     // Catch: java.lang.Throwable -> L8b
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)     // Catch: java.lang.Throwable -> L8b
            r3[r8] = r0     // Catch: java.lang.Throwable -> L8b
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r3)     // Catch: java.lang.Throwable -> L8b
            kotlinx.coroutines.Deferred r0 = r4.exit(r0)     // Catch: java.lang.Throwable -> L8b
            r6.label = r5     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r2 = r0.await(r6)     // Catch: java.lang.Throwable -> L8b
            if (r2 != r7) goto L85
            return r7
        L82:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Throwable -> L8b
        L85:
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.PastMemoryThemeVideoExitResponse r2 = (com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.PastMemoryThemeVideoExitResponse) r2     // Catch: java.lang.Throwable -> L8b
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L8b
            goto L9e
        L8b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.mem1.dat.pas.agg.tas.the5"
            java.lang.String r2 = "run5ioaf1a"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L9e:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r2)
            if (r0 == 0) goto Lb7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[PastMemoryThemeVideoExit] "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1387700m6f.LIZ(r0)
        Lb7:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r0 == 0) goto Lc0
            X.C1387700m6f.LJFF(r0)
        Lc0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ThemeVideoExitTask.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
