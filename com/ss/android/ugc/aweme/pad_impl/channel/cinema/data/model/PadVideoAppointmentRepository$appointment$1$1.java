package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository$appointment$1$1", f = "PadVideoAppointmentRepository.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadVideoAppointmentRepository$appointment$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $appointmentID;
    public final /* synthetic */ int $requestType;
    public int label;
    public final /* synthetic */ PadVideoAppointmentRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadVideoAppointmentRepository$appointment$1$1(PadVideoAppointmentRepository padVideoAppointmentRepository, int i, long j, Continuation<? super PadVideoAppointmentRepository$appointment$1$1> continuation) {
        super(2, continuation);
        this.this$0 = padVideoAppointmentRepository;
        this.$requestType = i;
        this.$appointmentID = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadVideoAppointmentRepository$appointment$1$1(this.this$0, this.$requestType, this.$appointmentID, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069 A[Catch: Exception -> 0x0071, TRY_LEAVE, TryCatch #0 {Exception -> 0x0071, blocks: (B:12:0x0031, B:13:0x0034, B:18:0x003d, B:20:0x0043, B:22:0x0049, B:27:0x0053, B:29:0x0059, B:30:0x0069, B:9:0x0018), top: B:35:0x0008 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L15
            if (r0 != r1) goto Ld
            goto L31
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L15:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L71
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository$appointment$1$1$response$1 r4 = new com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository$appointment$1$1$response$1     // Catch: java.lang.Exception -> L71
            int r5 = r10.$requestType     // Catch: java.lang.Exception -> L71
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r6 = r10.this$0     // Catch: java.lang.Exception -> L71
            long r7 = r10.$appointmentID     // Catch: java.lang.Exception -> L71
            r9 = 0
            r4.<init>(r5, r6, r7, r9)     // Catch: java.lang.Exception -> L71
            r10.label = r1     // Catch: java.lang.Exception -> L71
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r0, r4, r10)     // Catch: java.lang.Exception -> L71
            if (r11 != r3) goto L34
            return r3
        L31:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L71
        L34:
            X.0G9v r11 = (X.C415240G9v) r11     // Catch: java.lang.Exception -> L71
            if (r11 == 0) goto L3a
            r0 = 1
            goto L3b
        L3a:
            r0 = 0
        L3b:
            if (r0 == 0) goto L69
            int r0 = r11.LIZIZ()     // Catch: java.lang.Exception -> L71
            if (r0 != 0) goto L69
            X.0G9w r0 = r11.LIZ()     // Catch: java.lang.Exception -> L71
            if (r0 == 0) goto L50
            int r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L71
            if (r0 != r1) goto L50
            goto L51
        L50:
            r1 = 0
        L51:
            if (r1 == 0) goto L69
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r0 = r10.this$0     // Catch: java.lang.Exception -> L71
            kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r1 = r0.LIZJ     // Catch: java.lang.Exception -> L71
            if (r1 == 0) goto L96
            X.0G9w r0 = r11.LIZ()     // Catch: java.lang.Exception -> L71
            int r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L71
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> L71
            r1.invoke(r0)     // Catch: java.lang.Exception -> L71
            goto L96
        L69:
            java.lang.String r1 = "PadVideoAppointmentRepository"
            java.lang.String r0 = "appointment# data is null or error."
            com.ss.android.agilelogger.ALog.e(r1, r0)     // Catch: java.lang.Exception -> L71
            goto L96
        L71:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pad.cha1.cin.dat.mo.PadVideoAppointmentRepository$appointment$1$1"
            java.lang.String r0 = "invokeSuspend"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "appointment# request failed: "
            r1.append(r0)
            java.lang.String r0 = r5.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PadVideoCollectRepository"
            com.ss.android.agilelogger.ALog.e(r0, r1)
        L96:
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r0 = r10.this$0
            r0.LIZIZ = r2
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository$appointment$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
