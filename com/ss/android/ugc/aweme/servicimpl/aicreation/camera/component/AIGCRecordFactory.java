package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component;

import X.AbstractC2274651Dts;
import X.C2269451DlU;
import X.C2274301DtJ;
import X.InterfaceC683440Qkd;
import bytekn.foundation.logger.Log;
import com.bytedance.als.UIRootComponent;
import com.bytedance.als.dsl.AlsVMContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AIGCRecordFactory implements InterfaceC683440Qkd {
    @Override // X.InterfaceC683440Qkd
    public final void LIZ(UIRootComponent<?> uIRootComponent) {
        Intrinsics.checkNotNullParameter(uIRootComponent, "<this>");
        AbstractC2274651Dts containerGroupScene = uIRootComponent.getContainerGroupScene();
        uIRootComponent.getDiContainer().LJII(null, ShortVideoContext.class);
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269451DlU.LIZ.LIZ(uIRootComponent.getScene(), AlsVMContainer.class);
        C2274301DtJ c2274301DtJ = new C2274301DtJ(0);
        c2274301DtJ.LIZIZ = true;
        alsVMContainer.getClass();
        alsVMContainer.a = c2274301DtJ;
        UIRootComponent.data$default(uIRootComponent, uIRootComponent, null, AFLambdaS371S0000000_16.get$arr$(163), 1, null);
        UIRootComponent.attach$default(uIRootComponent, uIRootComponent, null, new ALambdaS489S0200000_16((UIRootComponent) uIRootComponent, (UIRootComponent<?>) containerGroupScene, (AbstractC2274651Dts) 178), 1, null);
        Log.INSTANCE.d("aigc_record", "AIGCRecordFactory create");
    }
}
