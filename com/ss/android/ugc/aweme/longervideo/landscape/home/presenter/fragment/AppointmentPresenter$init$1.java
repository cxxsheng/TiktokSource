package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment;

import X.InterfaceC2384509Fw;
import com.ss.android.ugc.aweme.api.AppointmentEventType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.LVideoMetaAppointmentInfo;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.AppointmentPresenter$init$1", f = "AppointmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AppointmentPresenter$init$1 extends SuspendLambda implements Function2<FlowCollector<? super LVideoMetaAppointmentInfo>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ StateFlow<LVideoMetaAppointmentInfo> $appointmentState;
    public int label;
    public final /* synthetic */ AppointmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentPresenter$init$1(AppointmentPresenter appointmentPresenter, StateFlow<LVideoMetaAppointmentInfo> stateFlow, Continuation<? super AppointmentPresenter$init$1> continuation) {
        super(2, continuation);
        this.this$0 = appointmentPresenter;
        this.$appointmentState = stateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppointmentPresenter$init$1(this.this$0, this.$appointmentState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super LVideoMetaAppointmentInfo> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LandscapeFeedItem landscapeFeedItem = this.this$0.x;
            if (landscapeFeedItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem = null;
            }
            Aweme aweme = landscapeFeedItem.getAweme();
            if (aweme != null) {
                AppointmentPresenter appointmentPresenter = this.this$0;
                StateFlow<LVideoMetaAppointmentInfo> stateFlow = this.$appointmentState;
                InterfaceC2384509Fw interfaceC2384509Fw = appointmentPresenter.v;
                AppointmentEventType appointmentEventType = AppointmentEventType.SHOW;
                Boolean boolLJFF = stateFlow.getValue().LJFF();
                if (boolLJFF != null) {
                    zBooleanValue = boolLJFF.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                interfaceC2384509Fw.LIZJ(appointmentEventType, aweme, zBooleanValue, new ALambdaS888S0100000_4(appointmentPresenter, 497));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
