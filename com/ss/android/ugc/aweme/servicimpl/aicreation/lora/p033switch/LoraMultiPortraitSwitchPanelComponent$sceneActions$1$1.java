package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import X.C2274291DtI;
import X.C418990GOg;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class LoraMultiPortraitSwitchPanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public LoraMultiPortraitSwitchPanelComponent$sceneActions$1$1(Object obj) {
        super(0, obj, LoraMultiPortraitSwitchPanelComponent.class, "clickBack", "clickBack()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String strLIZ;
        LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent = (LoraMultiPortraitSwitchPanelComponent) this.receiver;
        loraMultiPortraitSwitchPanelComponent.getClass();
        C2274291DtI.LJ(loraMultiPortraitSwitchPanelComponent).finish();
        String str = loraMultiPortraitSwitchPanelComponent.getState().LIZLLL;
        String str2 = loraMultiPortraitSwitchPanelComponent.getState().LIZJ;
        AICreationLoraBusinessParams aICreationLoraBusinessParamsS0 = loraMultiPortraitSwitchPanelComponent.s0();
        if (aICreationLoraBusinessParamsS0 != null) {
            strLIZ = C418990GOg.LIZ(aICreationLoraBusinessParamsS0);
        } else {
            strLIZ = null;
        }
        AICreationMobHelper.LJ("back", null, null, str, strLIZ, str2);
    }
}
