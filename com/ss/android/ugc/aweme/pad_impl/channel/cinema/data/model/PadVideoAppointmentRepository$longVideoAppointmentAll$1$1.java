package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model;

import X.C01OK;
import X.C109X;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository$longVideoAppointmentAll$1$1", f = "PadVideoAppointmentRepository.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadVideoAppointmentRepository$longVideoAppointmentAll$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $notAppointmentList;
    public int label;
    public final /* synthetic */ PadVideoAppointmentRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadVideoAppointmentRepository$longVideoAppointmentAll$1$1(List<String> list, PadVideoAppointmentRepository padVideoAppointmentRepository, Continuation<? super PadVideoAppointmentRepository$longVideoAppointmentAll$1$1> continuation) {
        super(2, continuation);
        this.$notAppointmentList = list;
        this.this$0 = padVideoAppointmentRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadVideoAppointmentRepository$longVideoAppointmentAll$1$1(this.$notAppointmentList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appointmentAllLongVideo, notAppointmentList: ");
                sb.append(this.$notAppointmentList);
                C109X.LIZLLL("PadVideoAppointmentRepository", StringBuilderCache.release(sb));
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                PadVideoAppointmentRepository$longVideoAppointmentAll$1$1$response$1 padVideoAppointmentRepository$longVideoAppointmentAll$1$1$response$1 = new PadVideoAppointmentRepository$longVideoAppointmentAll$1$1$response$1(this.$notAppointmentList, this.this$0, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, padVideoAppointmentRepository$longVideoAppointmentAll$1$1$response$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C01OK c01ok = (C01OK) obj;
            if (c01ok == null) {
                z = false;
            }
            if (z && (numLIZ = c01ok.LIZ()) != null && numLIZ.intValue() == 0) {
                Function2<? super Integer, ? super ArrayList<String>, Unit> function2 = this.this$0.LJFF;
                if (function2 != null) {
                    function2.invoke(c01ok.LIZ(), c01ok.LIZIZ());
                }
            } else {
                ALog.e("PadVideoAppointmentRepository", "longVideoAppointmentAll# data is null or error.");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.dat.mo.PadVideoAppointmentRepository$longVideoAppointmentAll$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("longVideoAppointmentAll# request failed: ");
            sb2.append(e.getMessage());
            ALog.e("PadVideoAppointmentRepository", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }
}
