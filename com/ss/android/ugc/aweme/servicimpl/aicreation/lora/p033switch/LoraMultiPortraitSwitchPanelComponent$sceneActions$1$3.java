package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class LoraMultiPortraitSwitchPanelComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public LoraMultiPortraitSwitchPanelComponent$sceneActions$1$3(Object obj) {
        super(1, obj, LoraMultiPortraitSwitchPanelComponent.class, "onClickModel", "onClickModel(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        String enterFrom;
        LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent = (LoraMultiPortraitSwitchPanelComponent) this.receiver;
        loraMultiPortraitSwitchPanelComponent.getClass();
        IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParamT0 = loraMultiPortraitSwitchPanelComponent.t0();
        String aiEntrance = null;
        if (multiPortraitMobParamT0 != null) {
            enterFrom = multiPortraitMobParamT0.getEnterFrom();
        } else {
            enterFrom = null;
        }
        IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParamT02 = loraMultiPortraitSwitchPanelComponent.t0();
        if (multiPortraitMobParamT02 != null) {
            aiEntrance = multiPortraitMobParamT02.getAiEntrance();
        }
        AIGCMobUtils.LJJLIIIJILLIZJL(str, enterFrom, aiEntrance);
    }
}
