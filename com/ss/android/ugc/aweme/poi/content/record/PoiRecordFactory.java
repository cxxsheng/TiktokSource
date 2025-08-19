package com.ss.android.ugc.aweme.poi.content.record;

import X.AbstractC2274651Dts;
import X.C2269451DlU;
import X.C2274301DtJ;
import X.InterfaceC680200QfP;
import X.InterfaceC683350QkU;
import com.bytedance.als.UIRootComponent;
import com.bytedance.als.dsl.AlsVMContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS28S0500000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PoiRecordFactory implements InterfaceC680200QfP {
    @Override // X.InterfaceC680200QfP
    public final void LIZ(UIRootComponent<?> uIRootComponent) {
        Intrinsics.checkNotNullParameter(uIRootComponent, "<this>");
        AbstractC2274651Dts containerGroupScene = uIRootComponent.getContainerGroupScene();
        PoiCreation poiCreation = (PoiCreation) uIRootComponent.getDiContainer().LJII(null, PoiCreation.class);
        ShortVideoContext shortVideoContext = (ShortVideoContext) uIRootComponent.getDiContainer().LJII(null, ShortVideoContext.class);
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269451DlU.LIZ.LIZ(uIRootComponent.getScene(), AlsVMContainer.class);
        C2274301DtJ c2274301DtJ = new C2274301DtJ(0);
        c2274301DtJ.LIZIZ = true;
        alsVMContainer.getClass();
        alsVMContainer.a = c2274301DtJ;
        UIRootComponent.data$default(uIRootComponent, uIRootComponent, null, AFLambdaS371S0000000_16.get$arr$(138), 1, null);
        UIRootComponent.attach$default(uIRootComponent, uIRootComponent, null, new ALambdaS28S0500000_16(poiCreation, (PoiCreation) uIRootComponent, (UIRootComponent<?>) containerGroupScene, (AbstractC2274651Dts) this, (PoiRecordFactory) shortVideoContext, (ShortVideoContext) 1), 1, null);
    }

    @Override // X.InterfaceC680200QfP
    public final void LIZIZ(ObjectContainer diContainer, boolean z) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        InterfaceC683350QkU interfaceC683350QkU = (InterfaceC683350QkU) diContainer.LJIILIIL(null, InterfaceC683350QkU.class);
        if (interfaceC683350QkU != null) {
            interfaceC683350QkU.U20(System.currentTimeMillis(), null, z, true);
        }
    }
}
