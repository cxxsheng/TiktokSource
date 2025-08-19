package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository$longVideoAppointment$1$1", f = "PadVideoAppointmentRepository.kt", i = {}, l = {118, 120}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadVideoAppointmentRepository$longVideoAppointment$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $appointmentID;
    public final /* synthetic */ int $requestType;
    public int label;
    public final /* synthetic */ PadVideoAppointmentRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadVideoAppointmentRepository$longVideoAppointment$1$1(int i, PadVideoAppointmentRepository padVideoAppointmentRepository, String str, Continuation<? super PadVideoAppointmentRepository$longVideoAppointment$1$1> continuation) {
        super(2, continuation);
        this.$requestType = i;
        this.this$0 = padVideoAppointmentRepository;
        this.$appointmentID = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadVideoAppointmentRepository$longVideoAppointment$1$1(this.$requestType, this.this$0, this.$appointmentID, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0081 A[Catch: Exception -> 0x0089, TRY_LEAVE, TryCatch #0 {Exception -> 0x0089, blocks: (B:20:0x0048, B:21:0x004b, B:27:0x0055, B:29:0x005b, B:31:0x0061, B:36:0x006b, B:38:0x0071, B:39:0x0081, B:15:0x0031, B:16:0x0034, B:10:0x001b, B:12:0x0020, B:17:0x0037), top: B:44:0x0009 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 2
            r5 = 0
            r3 = 1
            if (r0 == 0) goto L18
            if (r0 == r3) goto L31
            if (r0 != r4) goto L10
            goto L48
        L10:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L18:
            kotlin.ResultKt.throwOnFailure(r8)
            int r0 = r7.$requestType     // Catch: java.lang.Exception -> L89
            r2 = 0
            if (r0 != 0) goto L37
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r0 = r7.this$0     // Catch: java.lang.Exception -> L89
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.api.PadVideoAppointmentApi r1 = r0.LIZJ()     // Catch: java.lang.Exception -> L89
            java.lang.String r0 = r7.$appointmentID     // Catch: java.lang.Exception -> L89
            r7.label = r3     // Catch: java.lang.Exception -> L89
            java.lang.Object r8 = r1.makeAppointmentLongVideo(r0, r2, r7)     // Catch: java.lang.Exception -> L89
            if (r8 != r6) goto L34
            return r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L89
        L34:
            X.0G9v r8 = (X.C415240G9v) r8     // Catch: java.lang.Exception -> L89
            goto L4d
        L37:
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r0 = r7.this$0     // Catch: java.lang.Exception -> L89
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.api.PadVideoAppointmentApi r1 = r0.LIZJ()     // Catch: java.lang.Exception -> L89
            java.lang.String r0 = r7.$appointmentID     // Catch: java.lang.Exception -> L89
            r7.label = r4     // Catch: java.lang.Exception -> L89
            java.lang.Object r8 = r1.cancelAppointmentLongVideo(r0, r2, r7)     // Catch: java.lang.Exception -> L89
            if (r8 != r6) goto L4b
            return r6
        L48:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L89
        L4b:
            X.0G9v r8 = (X.C415240G9v) r8     // Catch: java.lang.Exception -> L89
        L4d:
            if (r8 == 0) goto L53
            r0 = 1
        L50:
            if (r0 == 0) goto L81
            goto L55
        L53:
            r0 = 0
            goto L50
        L55:
            int r0 = r8.LIZIZ()     // Catch: java.lang.Exception -> L89
            if (r0 != 0) goto L81
            X.0G9w r0 = r8.LIZ()     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L68
            int r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L89
            if (r0 != r3) goto L68
            goto L69
        L68:
            r3 = 0
        L69:
            if (r3 == 0) goto L81
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r0 = r7.this$0     // Catch: java.lang.Exception -> L89
            kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r1 = r0.LIZLLL     // Catch: java.lang.Exception -> L89
            if (r1 == 0) goto Lae
            X.0G9w r0 = r8.LIZ()     // Catch: java.lang.Exception -> L89
            int r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L89
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> L89
            r1.invoke(r0)     // Catch: java.lang.Exception -> L89
            goto Lae
        L81:
            java.lang.String r1 = "PadVideoAppointmentRepository"
            java.lang.String r0 = "longVideoAppointment# data is null or error."
            com.ss.android.agilelogger.ALog.e(r1, r0)     // Catch: java.lang.Exception -> L89
            goto Lae
        L89:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pad.cha1.cin.dat.mo.PadVideoAppointmentRepository$longVideoAppointment$1$1"
            java.lang.String r0 = "invokeSuspend"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "longVideoAppointment# request failed: "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PadVideoCollectRepository"
            com.ss.android.agilelogger.ALog.e(r0, r1)
        Lae:
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r0 = r7.this$0
            r0.LIZIZ = r5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository$longVideoAppointment$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
