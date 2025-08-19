package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model;

import X.C415240G9v;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.api.PadVideoAppointmentApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository$appointment$1$1$response$1", f = "PadVideoAppointmentRepository.kt", i = {}, l = {91, 93}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadVideoAppointmentRepository$appointment$1$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C415240G9v>, Object> {
    public final /* synthetic */ long $appointmentID;
    public final /* synthetic */ int $requestType;
    public int label;
    public final /* synthetic */ PadVideoAppointmentRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadVideoAppointmentRepository$appointment$1$1$response$1(int i, PadVideoAppointmentRepository padVideoAppointmentRepository, long j, Continuation<? super PadVideoAppointmentRepository$appointment$1$1$response$1> continuation) {
        super(2, continuation);
        this.$requestType = i;
        this.this$0 = padVideoAppointmentRepository;
        this.$appointmentID = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadVideoAppointmentRepository$appointment$1$1$response$1(this.$requestType, this.this$0, this.$appointmentID, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C415240G9v> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.$requestType == 0) {
                Object value = this.this$0.LJII.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                Long lBoxLong = Boxing.boxLong(this.$appointmentID);
                this.label = 1;
                obj = ((PadVideoAppointmentApi) value).makeAppointment(lBoxLong, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                Object value2 = this.this$0.LJII.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                Long lBoxLong2 = Boxing.boxLong(this.$appointmentID);
                this.label = 2;
                obj = ((PadVideoAppointmentApi) value2).cancelAppointment(lBoxLong2, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return obj;
    }
}
