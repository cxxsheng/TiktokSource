package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import X.C1426970n80;
import android.webkit.WebView;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class webcast_Creator_webviewNavigation_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return JSB2ConvertUtilsKt.getStatelessMethodV2(new C1426970n80((WebView) contextProviderFactory.provideInstance(WebView.class)), "webviewNavigation", contextProviderFactory);
    }
}
