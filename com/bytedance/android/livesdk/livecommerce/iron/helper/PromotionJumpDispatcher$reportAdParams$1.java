package com.bytedance.android.livesdk.livecommerce.iron.helper;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher$reportAdParams$1", f = "PromotionJumpDispatcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class PromotionJumpDispatcher$reportAdParams$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $schema;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionJumpDispatcher$reportAdParams$1(String str, Continuation<? super PromotionJumpDispatcher$reportAdParams$1> continuation) {
        super(2, continuation);
        this.$schema = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PromotionJumpDispatcher$reportAdParams$1(this.$schema, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:5:0x000c, B:7:0x0020, B:9:0x0026, B:11:0x002e, B:12:0x0032, B:14:0x003c, B:15:0x0040, B:17:0x004c, B:19:0x0062, B:25:0x006f, B:27:0x0077, B:30:0x007f, B:33:0x0089, B:34:0x008f, B:35:0x009c), top: B:45:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:5:0x000c, B:7:0x0020, B:9:0x0026, B:11:0x002e, B:12:0x0032, B:14:0x003c, B:15:0x0040, B:17:0x004c, B:19:0x0062, B:25:0x006f, B:27:0x0077, B:30:0x007f, B:33:0x0089, B:34:0x008f, B:35:0x009c), top: B:45:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            if (r0 != 0) goto Lbf
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.String r1 = r14.$schema
            com.bytedance.android.ec.core.utils.UrlBuilderV2 r0 = new com.bytedance.android.ec.core.utils.UrlBuilderV2     // Catch: java.lang.Throwable -> La0
            r0.<init>(r1)     // Catch: java.lang.Throwable -> La0
            java.util.Map r6 = r0.getMMap()     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = "v3_events_additions"
            java.lang.Object r0 = r6.get(r0)     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> La0
            r12 = 0
            if (r0 == 0) goto L69
            org.json.JSONObject r4 = com.bytedance.android.ec.core.utils.StringExtensionsKt.toJSONObjectOrNull(r0)     // Catch: java.lang.Throwable -> La0
            if (r4 == 0) goto L6a
            java.lang.String r0 = "transmissible_json"
            java.lang.String r0 = r4.optString(r0)     // Catch: java.lang.Throwable -> La0
            if (r0 == 0) goto L6a
            org.json.JSONObject r3 = com.bytedance.android.ec.core.utils.StringExtensionsKt.toJSONObjectOrNull(r0)     // Catch: java.lang.Throwable -> La0
        L32:
            java.lang.String r0 = "meta_params"
            java.lang.Object r0 = r6.get(r0)     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> La0
            if (r0 == 0) goto L67
            org.json.JSONObject r5 = com.bytedance.android.ec.core.utils.StringExtensionsKt.toJSONObjectOrNull(r0)     // Catch: java.lang.Throwable -> La0
        L40:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE     // Catch: java.lang.Throwable -> La0
            java.lang.Class<com.bytedance.android.ec.core.apt.IECAPTService> r0 = com.bytedance.android.ec.core.apt.IECAPTService.class
            java.lang.Object r2 = r1.getService(r0)     // Catch: java.lang.Throwable -> La0
            com.bytedance.android.ec.core.apt.IECAPTService r2 = (com.bytedance.android.ec.core.apt.IECAPTService) r2     // Catch: java.lang.Throwable -> La0
            if (r2 == 0) goto L9c
            X.0CSH r1 = new X.0CSH     // Catch: java.lang.Throwable -> La0
            X.0D2L r7 = new X.0D2L     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = "log_extra"
            java.lang.Object r8 = r6.get(r0)     // Catch: java.lang.Throwable -> La0
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = "ad_extra_data"
            java.lang.Object r0 = r6.get(r0)     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> La0
            if (r0 == 0) goto L6c
            org.json.JSONObject r9 = com.bytedance.android.ec.core.utils.StringExtensionsKt.toJSONObjectOrNull(r0)     // Catch: java.lang.Throwable -> La0
            goto L6d
        L67:
            r5 = r12
            goto L40
        L69:
            r4 = r12
        L6a:
            r3 = r12
            goto L32
        L6c:
            r9 = r12
        L6d:
            if (r5 == 0) goto L7c
            java.lang.String r0 = "entrance_info"
            java.lang.String r0 = r5.optString(r0)     // Catch: java.lang.Throwable -> La0
            if (r0 == 0) goto L7c
            org.json.JSONObject r10 = com.bytedance.android.ec.core.utils.StringExtensionsKt.toJSONObjectOrNull(r0)     // Catch: java.lang.Throwable -> La0
            goto L7d
        L7c:
            r10 = r12
        L7d:
            if (r4 == 0) goto L86
            java.lang.String r0 = "creative_id"
            java.lang.String r11 = r4.optString(r0)     // Catch: java.lang.Throwable -> La0
            goto L87
        L86:
            r11 = r12
        L87:
            if (r3 == 0) goto L8f
            java.lang.String r0 = "room_id"
            java.lang.String r12 = r3.optString(r0)     // Catch: java.lang.Throwable -> La0
        L8f:
            r13 = 480(0x1e0, float:6.73E-43)
            r7.<init>(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> La0
            r1.<init>(r7)     // Catch: java.lang.Throwable -> La0
            r2.record(r1)     // Catch: java.lang.Throwable -> La0
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La0
        L9c:
            kotlin.Result.m1866constructorimpl(r12)     // Catch: java.lang.Throwable -> La0
            goto Lb3
        La0:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.liv.ir.h.PromotionJumpDispatcher$reportAdParams$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r12)
        Lb3:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r12)
            if (r0 == 0) goto Lbc
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
        Lbc:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher$reportAdParams$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
