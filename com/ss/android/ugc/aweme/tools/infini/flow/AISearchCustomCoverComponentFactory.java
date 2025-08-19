package com.ss.android.ugc.aweme.tools.infini.flow;

import X.AbstractC2274651Dts;
import X.C0GW1;
import X.C2269431DlS;
import X.InterfaceC748860TIz;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.config.ICustomEditSolidComponent;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AISearchCustomCoverComponentFactory implements ICustomEditSolidComponent {
    @Override // com.ss.android.ugc.aweme.config.ICustomEditSolidComponent
    public final String getTag() {
        return "AISearchCustomCoverComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.config.ICustomEditSolidComponent
    public final void LIZ(AlsComponentBuilder diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(AISearchCustomCoverComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC748860TIz.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        diContainer.LIZ.LIZ(null, attachOption, null, InterfaceC748860TIz.class, AISearchCustomCoverComponent.class, new ALambdaS491S0200000_18(new C0GW1(), diContainer, 215));
    }
}
