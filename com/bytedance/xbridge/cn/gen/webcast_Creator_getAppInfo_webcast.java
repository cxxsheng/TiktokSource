package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import X.C1483550obG;
import android.webkit.WebView;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class webcast_Creator_getAppInfo_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        contextProviderFactory.provideInstance(WebView.class);
        return JSB2ConvertUtilsKt.getStatefulMethodV2(new C1483550obG(), "getAppInfo", contextProviderFactory);
    }
}
