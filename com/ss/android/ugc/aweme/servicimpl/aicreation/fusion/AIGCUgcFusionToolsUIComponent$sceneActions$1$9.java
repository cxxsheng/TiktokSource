package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.InterfaceC419600GQp;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AIGCUgcFusionToolsUIComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function0<Boolean> {
    public AIGCUgcFusionToolsUIComponent$sceneActions$1$9(Object obj) {
        super(0, obj, AIGCUgcFusionToolsUIComponent.class, "onClickRefImage", "onClickRefImage()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = (AIGCUgcFusionToolsUIComponent) this.receiver;
        aIGCUgcFusionToolsUIComponent.getClass();
        AIGCMobUtils.LJJIIZI(aIGCUgcFusionToolsUIComponent.z0().LIZIZ, aIGCUgcFusionToolsUIComponent.z0().LIZJ);
        AigcRefImageResource aigcRefImageResource = aIGCUgcFusionToolsUIComponent.getState().LIZJ;
        if (aigcRefImageResource != null) {
            ((InterfaceC419600GQp) aIGCUgcFusionToolsUIComponent.g.getValue(aIGCUgcFusionToolsUIComponent, AIGCUgcFusionToolsUIComponent.w[3])).gv0(aigcRefImageResource);
            z = true;
        } else {
            aIGCUgcFusionToolsUIComponent.T0(204);
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
