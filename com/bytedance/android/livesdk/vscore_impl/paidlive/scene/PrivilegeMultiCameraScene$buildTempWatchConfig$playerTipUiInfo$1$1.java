package com.bytedance.android.livesdk.vscore_impl.paidlive.scene;

import X.InterfaceC1910607Tp;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public /* synthetic */ class PrivilegeMultiCameraScene$buildTempWatchConfig$playerTipUiInfo$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public PrivilegeMultiCameraScene$buildTempWatchConfig$playerTipUiInfo$1$1(Object obj) {
        super(0, obj, PrivilegeMultiCameraScene.class, "onPlayerTipBtnClick", "onPlayerTipBtnClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BasePaidScene basePaidScene = (BasePaidScene) this.receiver;
        basePaidScene.getClass();
        InterfaceC1910607Tp interfaceC1910607Tp = (InterfaceC1910607Tp) basePaidScene.getAbility(InterfaceC1910607Tp.class);
        if (interfaceC1910607Tp != null) {
            interfaceC1910607Tp.rk0(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ticket_entrance", "live_machine_try_buyticket_bar")), "live_machine_try_buyticket_bar", true, null);
        }
    }
}
