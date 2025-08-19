package com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay;

import X.InterfaceC1913507Us;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public /* synthetic */ class PaidReplayPrivilegeClarityScene$returnToOriginClarity$2$onResolutionChangeSuccess$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public PaidReplayPrivilegeClarityScene$returnToOriginClarity$2$onResolutionChangeSuccess$2(Object obj) {
        super(0, obj, PaidReplayPrivilegeClarityScene.class, "hideTipTask", "hideTipTask()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BasePaidScene basePaidScene = (BasePaidScene) this.receiver;
        basePaidScene.LJJ("hide tip");
        InterfaceC1913507Us interfaceC1913507Us = (InterfaceC1913507Us) basePaidScene.getAbility(InterfaceC1913507Us.class);
        if (interfaceC1913507Us != null) {
            interfaceC1913507Us.Z61();
        }
    }
}
