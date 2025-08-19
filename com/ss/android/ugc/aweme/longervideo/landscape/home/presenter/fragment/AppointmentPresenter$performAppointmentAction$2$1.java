package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment;

import X.C09I5;
import com.bytedance.dux.button.DuxButton;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.AppointmentPresenter$performAppointmentAction$2$1", f = "AppointmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AppointmentPresenter$performAppointmentAction$2$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<?>>, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AppointmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentPresenter$performAppointmentAction$2$1(AppointmentPresenter appointmentPresenter, Continuation<? super AppointmentPresenter$performAppointmentAction$2$1> continuation) {
        super(2, continuation);
        this.this$0 = appointmentPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppointmentPresenter$performAppointmentAction$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C09I5<?>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ((DuxButton) this.this$0.w.getValue()).startLoading();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
