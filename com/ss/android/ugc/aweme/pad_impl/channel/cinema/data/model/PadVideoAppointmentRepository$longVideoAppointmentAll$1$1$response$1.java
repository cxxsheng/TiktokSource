package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model;

import X.C01OK;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.api.PadVideoAppointmentApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository$longVideoAppointmentAll$1$1$response$1", f = "PadVideoAppointmentRepository.kt", i = {}, l = {212}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadVideoAppointmentRepository$longVideoAppointmentAll$1$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C01OK>, Object> {
    public final /* synthetic */ List<String> $notAppointmentList;
    public int label;
    public final /* synthetic */ PadVideoAppointmentRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadVideoAppointmentRepository$longVideoAppointmentAll$1$1$response$1(List<String> list, PadVideoAppointmentRepository padVideoAppointmentRepository, Continuation<? super PadVideoAppointmentRepository$longVideoAppointmentAll$1$1$response$1> continuation) {
        super(2, continuation);
        this.$notAppointmentList = list;
        this.this$0 = padVideoAppointmentRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadVideoAppointmentRepository$longVideoAppointmentAll$1$1$response$1(this.$notAppointmentList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C01OK> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (!this.$notAppointmentList.isEmpty()) {
                PadVideoAppointmentApi padVideoAppointmentApiLIZJ = this.this$0.LIZJ();
                String json = GsonUtil.toJson(this.$notAppointmentList);
                this.label = 1;
                obj = padVideoAppointmentApiLIZJ.makeLongVideoAppointmentAll(json, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return null;
            }
        }
        return obj;
    }
}
