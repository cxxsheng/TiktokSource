package com.bytedance.kmp.live.ug.livetab.skylight.appointment.vm;

import X.C384840EwB;
import X.InterfaceC384440EvX;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.appointment.vm.SkyLightAppointmentViewModel$onAppointClick$1", f = "SkyLightAppointmentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SkyLightAppointmentViewModel$onAppointClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $schema;
    public int label;
    public final /* synthetic */ SkyLightAppointmentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyLightAppointmentViewModel$onAppointClick$1(String str, SkyLightAppointmentViewModel skyLightAppointmentViewModel, Continuation<? super SkyLightAppointmentViewModel$onAppointClick$1> continuation) {
        super(2, continuation);
        this.$schema = str;
        this.this$0 = skyLightAppointmentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkyLightAppointmentViewModel$onAppointClick$1(this.$schema, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC384440EvX interfaceC384440EvX;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$schema;
            if (str != null) {
                C384840EwB.LIZIZ.LJIJJ(str, false);
            }
            LiveTabSkylightEnvironment liveTabSkylightEnvironment = this.this$0.LJ.LIZIZ;
            if (liveTabSkylightEnvironment != null && (interfaceC384440EvX = liveTabSkylightEnvironment.LIZJ) != null) {
                interfaceC384440EvX.LIZJ(0);
            }
            KMPLiveTabMobHelper.LJI("my_program_live_cover");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
