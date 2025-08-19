package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment;

import X.C09I5;
import X.C09I9;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.api.AppointmentEventType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.AppointmentPresenter$performAppointmentAction$2$2", f = "AppointmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AppointmentPresenter$performAppointmentAction$2$2 extends SuspendLambda implements Function2<C09I5<?>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $add;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AppointmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentPresenter$performAppointmentAction$2$2(AppointmentPresenter appointmentPresenter, boolean z, Continuation<? super AppointmentPresenter$performAppointmentAction$2$2> continuation) {
        super(2, continuation);
        this.this$0 = appointmentPresenter;
        this.$add = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppointmentPresenter$performAppointmentAction$2$2 appointmentPresenter$performAppointmentAction$2$2 = new AppointmentPresenter$performAppointmentAction$2$2(this.this$0, this.$add, continuation);
        appointmentPresenter$performAppointmentAction$2$2.L$0 = obj;
        return appointmentPresenter$performAppointmentAction$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C09I5<?> c09i5, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c09i5, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final C09I5 c09i5 = (C09I5) this.L$0;
            ((DuxButton) this.this$0.w.getValue()).endLoading();
            LandscapeFeedItem landscapeFeedItem = this.this$0.x;
            if (landscapeFeedItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem = null;
            }
            Aweme aweme = landscapeFeedItem.getAweme();
            if (aweme != null) {
                final AppointmentPresenter appointmentPresenter = this.this$0;
                final boolean z = this.$add;
                appointmentPresenter.v.LIZJ(AppointmentEventType.RESULT, aweme, !z, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.AppointmentPresenter$performAppointmentAction$2$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        int i;
                        EventMapBuilder emitAppointmentShowEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(emitAppointmentShowEvent, "$this$emitAppointmentShowEvent");
                        emitAppointmentShowEvent.appendParam("previous_page", ((LandscapeActivityVM) appointmentPresenter.u.getValue()).k4);
                        if (!(c09i5 instanceof C09I9)) {
                            i = -1;
                        } else if (z) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        emitAppointmentShowEvent.appendParam("click_result", i);
                        return Unit.INSTANCE;
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
