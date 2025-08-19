package com.ss.android.ugc.aweme.tools.infini.flow;

import X.AbstractC2274651Dts;
import X.C0GW1;
import X.C2269431DlS;
import X.C677600QbD;
import X.InterfaceC1385680m3P;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.Visibility;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.config.ICustomEditSolidComponent;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfiniBottomCustomLoadingComponentFactory implements ICustomEditSolidComponent {
    @Override // com.ss.android.ugc.aweme.config.ICustomEditSolidComponent
    public final String getTag() {
        return "InfiniBottomCustomLoadingComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.config.ICustomEditSolidComponent
    public final void LIZ(AlsComponentBuilder diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Visibility visibility = Visibility.HIDE;
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register slotUIComponent ");
        sb.append(InfiniBottomCustomLoadingComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC1385680m3P.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        diContainer.LIZ.LIZIZ(null, attachOption, null, InterfaceC1385680m3P.class, InfiniBottomCustomLoadingComponent.class, C677600QbD.class, R.id.lrv, visibility, new ALambdaS252S0300000_29(new C0GW1(), diContainer, parentScene, 60));
    }
}
