package com.bytedance.ies.ugc.aweme.classroom.datasource;

import com.ss.android.ugc.aweme.kiwi.model.QDataSource;

/* loaded from: classes14.dex */
public final class ClassroomCourseDataSource implements QDataSource {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.0WyG] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.0WyG] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(long r7, boolean r9, final com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType r10, java.lang.String r11, kotlin.coroutines.Continuation<? super X.AbstractC844610Wy0> r12) throws org.json.JSONException {
        /*
            r6 = this;
            boolean r0 = r12 instanceof com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseDataSource$queryCourseInfo$1
            if (r0 == 0) goto L24
            r3 = r12
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseDataSource$queryCourseInfo$1 r3 = (com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseDataSource$queryCourseInfo$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r0 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            java.lang.Object r5 = r3.L$0
            X.0WyG r5 = (X.AbstractC844770WyG) r5
            goto L5b
        L24:
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseDataSource$queryCourseInfo$1 r3 = new com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseDataSource$queryCourseInfo$1
            r3.<init>(r6, r12)
            goto L12
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r0)
            X.0Wy5 r5 = new X.0Wy5
            r5.<init>(r10)
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r5.LJIIIZ = r1
            r5.LJIIJ = r9
            r5.LIZLLL()     // Catch: java.lang.Exception -> L71
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi.LIZ     // Catch: java.lang.Exception -> L71
            r3.L$0 = r5     // Catch: java.lang.Exception -> L71
            r3.label = r2     // Catch: java.lang.Exception -> L71
            com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi$RealApi r0 = com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi.LIZIZ()     // Catch: java.lang.Exception -> L71
            java.lang.Object r0 = r0.getCourseInfo(r7, r11, r3)     // Catch: java.lang.Exception -> L71
            if (r0 != r4) goto L5e
            return r4
        L5b:
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L6f
        L5e:
            com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse r0 = (com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse) r0     // Catch: java.lang.Exception -> L6f
            java.lang.Object r1 = r0.getData()     // Catch: java.lang.Exception -> L6f
            com.bytedance.ies.ugc.aweme.classroom.bean.CourseResponse r1 = (com.bytedance.ies.ugc.aweme.classroom.bean.CourseResponse) r1     // Catch: java.lang.Exception -> L6f
            r5.LIZIZ()     // Catch: java.lang.Exception -> L6f
            X.0Wy1 r0 = new X.0Wy1     // Catch: java.lang.Exception -> L6f
            r0.<init>(r1)     // Catch: java.lang.Exception -> L6f
            return r0
        L6f:
            r4 = move-exception
            goto L72
        L71:
            r4 = move-exception
        L72:
            java.lang.String r3 = "c.b.ie.u.aw.cla.dat3.cla8"
            java.lang.String r2 = "qcou4i"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r5.LIZJ(r4)
            java.lang.String r1 = "ClassroomCourseDataSource"
            java.lang.String r0 = kotlin.ExceptionsKt__ExceptionsKt.stackTraceToString(r4)
            X.C844080Wx9.LIZIZ(r1, r0)
            X.0Wxz r0 = new X.0Wxz
            r0.<init>(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseDataSource.LIZIZ(long, boolean, com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
