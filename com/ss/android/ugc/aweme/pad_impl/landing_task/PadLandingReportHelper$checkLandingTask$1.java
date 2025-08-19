package com.ss.android.ugc.aweme.pad_impl.landing_task;

import X.C0IIG;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper;
import com.ss.android.ugc.aweme.pad_impl.landing_task.PadTaskInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper$checkLandingTask$1", f = "PadLandingReportHelper.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class PadLandingReportHelper$checkLandingTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $scene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadLandingReportHelper$checkLandingTask$1(String str, Continuation<? super PadLandingReportHelper$checkLandingTask$1> continuation) {
        super(2, continuation);
        this.$scene = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadLandingReportHelper$checkLandingTask$1(this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper$checkLandingTask$1$1", f = "PadLandingReportHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper$checkLandingTask$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $scene;
        public final /* synthetic */ PadTaskReportResponse $task;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, PadTaskReportResponse padTaskReportResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$scene = str;
            this.$task = padTaskReportResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$scene, this.$task, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String schema;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ALog.i("PadLandingReportHelper", "open directly");
                final PadTaskReportResponse padTaskReportResponse = this.$task;
                OpenResultCallback openResultCallback = new OpenResultCallback() { // from class: X.0Wbt
                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onSuccess() {
                        String id;
                        ALog.i("PadLandingReportHelper", "onSuccess");
                        PadLandingReportHelper.PadLandingApi padLandingApi = PadLandingReportHelper.LIZ;
                        Integer numValueOf = Integer.valueOf(padTaskReportResponse.getStatus_code());
                        PadTaskInfo taskInfo = padTaskReportResponse.getTaskInfo();
                        if (taskInfo != null) {
                            id = taskInfo.getId();
                        } else {
                            id = null;
                        }
                        PadLandingReportHelper.LIZIZ(numValueOf, null, id, "success", 2);
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onActionResult(Object obj2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onActionResult result=");
                        sb.append(obj2);
                        ALog.i("PadLandingReportHelper", StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onIntercept(String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onIntercept url=");
                        sb.append(str);
                        ALog.i("PadLandingReportHelper", StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onMatched(String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onMatched url=");
                        sb.append(str);
                        ALog.i("PadLandingReportHelper", StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onMissed(String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onMissed url=");
                        sb.append(str);
                        ALog.i("PadLandingReportHelper", StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onFail(String str, String str2) {
                        String id;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFail url=");
                        sb.append(str);
                        sb.append(", error=");
                        sb.append(str2);
                        ALog.i("PadLandingReportHelper", StringBuilderCache.release(sb));
                        PadLandingReportHelper.PadLandingApi padLandingApi = PadLandingReportHelper.LIZ;
                        Integer numValueOf = Integer.valueOf(padTaskReportResponse.getStatus_code());
                        PadTaskInfo taskInfo = padTaskReportResponse.getTaskInfo();
                        if (taskInfo != null) {
                            id = taskInfo.getId();
                        } else {
                            id = null;
                        }
                        PadLandingReportHelper.LIZIZ(numValueOf, null, id, str2, 2);
                    }
                };
                String str = this.$scene;
                PadTaskInfo taskInfo = padTaskReportResponse.getTaskInfo();
                String schema2 = null;
                if (taskInfo != null) {
                    schema = taskInfo.getSchema();
                } else {
                    schema = null;
                }
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                PadTaskInfo taskInfo2 = this.$task.getTaskInfo();
                if (taskInfo2 != null) {
                    schema2 = taskInfo2.getSchema();
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(applicationContext, schema2);
                Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
                C0IIG.LIZIZ("pad_task_report", str, schema, smartRouteBuildRoute, openResultCallback);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052 A[Catch: Exception -> 0x0079, TryCatch #0 {Exception -> 0x0079, blocks: (B:12:0x0026, B:13:0x0029, B:15:0x0031, B:17:0x0037, B:20:0x003f, B:25:0x006b, B:21:0x0052, B:23:0x0062, B:24:0x0066, B:9:0x0019), top: B:31:0x0009 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r8 = 0
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L16
            if (r0 != r2) goto Le
            goto L26
        Le:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L16:
            kotlin.ResultKt.throwOnFailure(r13)
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper$PadLandingApi r1 = com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper.LIZ     // Catch: java.lang.Exception -> L79
            java.lang.String r0 = r12.$scene     // Catch: java.lang.Exception -> L79
            r12.label = r2     // Catch: java.lang.Exception -> L79
            java.lang.Object r13 = r1.getPadLandingTask(r0, r12)     // Catch: java.lang.Exception -> L79
            if (r13 != r3) goto L29
            return r3
        L26:
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> L79
        L29:
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadTaskReportResponse r13 = (com.ss.android.ugc.aweme.pad_impl.landing_task.PadTaskReportResponse) r13     // Catch: java.lang.Exception -> L79
            int r0 = r13.getStatus_code()     // Catch: java.lang.Exception -> L79
            if (r0 != 0) goto L52
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadTaskInfo r0 = r13.getTaskInfo()     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L3c
            java.lang.String r0 = r0.getSchema()     // Catch: java.lang.Exception -> L79
            goto L3d
        L3c:
            r0 = r8
        L3d:
            if (r0 == 0) goto L52
            kotlinx.coroutines.GlobalScope r6 = kotlinx.coroutines.GlobalScope.INSTANCE     // Catch: java.lang.Exception -> L79
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L79
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper$checkLandingTask$1$1 r9 = new com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper$checkLandingTask$1$1     // Catch: java.lang.Exception -> L79
            java.lang.String r0 = r12.$scene     // Catch: java.lang.Exception -> L79
            r9.<init>(r0, r13, r8)     // Catch: java.lang.Exception -> L79
            r10 = 2
            r11 = r8
            kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L79
            goto L6b
        L52:
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper$PadLandingApi r0 = com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper.LIZ     // Catch: java.lang.Exception -> L79
            int r0 = r13.getStatus_code()     // Catch: java.lang.Exception -> L79
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> L79
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadTaskInfo r0 = r13.getTaskInfo()     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L77
            java.lang.String r1 = r0.getId()     // Catch: java.lang.Exception -> L79
        L66:
            r0 = 10
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper.LIZIZ(r2, r8, r1, r8, r0)     // Catch: java.lang.Exception -> L79
        L6b:
            java.util.Map<java.lang.String, java.lang.Boolean> r2 = com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper.LIZIZ     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = r12.$scene     // Catch: java.lang.Exception -> L79
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)     // Catch: java.lang.Exception -> L79
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L79
            goto L9e
        L77:
            r1 = r8
            goto L66
        L79:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pad.lan19.PadLandingReportHelper$checkLandingTask$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.util.Map<java.lang.String, java.lang.Boolean> r2 = com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper.LIZIZ
            java.lang.String r1 = r12.$scene
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            r2.put(r1, r0)
            r0 = -1
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.String r1 = r4.getMessage()
            r0 = 12
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper.LIZIZ(r2, r1, r8, r8, r0)
        L9e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper$checkLandingTask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
