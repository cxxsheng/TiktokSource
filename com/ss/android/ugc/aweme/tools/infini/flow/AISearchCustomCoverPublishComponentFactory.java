package com.ss.android.ugc.aweme.tools.infini.flow;

import X.AbstractC2274651Dts;
import X.C0GW1;
import X.C2269431DlS;
import X.C422340GaT;
import X.InterfaceC422360GaV;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.config.ICustomEditSolidComponent;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AISearchCustomCoverPublishComponentFactory implements ICustomEditSolidComponent {
    @Override // com.ss.android.ugc.aweme.config.ICustomEditSolidComponent
    public final String getTag() {
        return "AISearchCustomCoverPublishComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.config.ICustomEditSolidComponent
    public final void LIZ(AlsComponentBuilder diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(C422340GaT.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC422360GaV.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        diContainer.LIZ.LIZ(null, attachOption, null, InterfaceC422360GaV.class, C422340GaT.class, new ALambdaS482S0200000_9(new C0GW1(), diContainer, 244));
    }
}
