package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import X.C1507120pDH;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class webcast_Creator_requestOrientationPermission_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        C1507120pDH c1507120pDH = new C1507120pDH(null);
        c1507120pDH.b = (IHybridComponent) contextProviderFactory.provideInstance(IHybridComponent.class);
        return JSB2ConvertUtilsKt.getStatefulMethodV2(c1507120pDH, "requestOrientationPermission", contextProviderFactory);
    }
}
