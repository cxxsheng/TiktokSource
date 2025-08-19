package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import X.C1617790s5m;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class webcast_Creator_shareViewToPanel_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return JSB2ConvertUtilsKt.getStatefulMethodV2(new C1617790s5m((IJSBridgeManager) contextProviderFactory.provideInstance(IJSBridgeManager.class)), "shareViewToPanel", contextProviderFactory);
    }
}
