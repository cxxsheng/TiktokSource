package com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension;

import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.ContainerContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IWebGlobalConfigService {

    public static final class DefaultImpls {
        public static WebChromeClient getWebChromeClient(IWebGlobalConfigService iWebGlobalConfigService, ContainerContext containerContext) {
            Intrinsics.checkNotNullParameter(containerContext, "containerContext");
            return null;
        }

        public static WebViewClient getWebViewClient(IWebGlobalConfigService iWebGlobalConfigService, ContainerContext containerContext) {
            Intrinsics.checkNotNullParameter(containerContext, "containerContext");
            return null;
        }

        public static IWebViewLoadUrlInterceptor getWebViewLoadUrlInterceptor(IWebGlobalConfigService iWebGlobalConfigService, ContainerContext containerContext) {
            Intrinsics.checkNotNullParameter(containerContext, "containerContext");
            return null;
        }
    }

    WebChromeClient getWebChromeClient(ContainerContext containerContext);

    WebViewClient getWebViewClient(ContainerContext containerContext);

    IWebViewLoadUrlInterceptor getWebViewLoadUrlInterceptor(ContainerContext containerContext);
}
