package com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IWebViewLoadUrlInterceptor {

    public static final class DefaultImpls {
        public static Map<String, String> overrideHeaders(IWebViewLoadUrlInterceptor iWebViewLoadUrlInterceptor, Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return headers;
        }

        public static String overrideLoadUrl(IWebViewLoadUrlInterceptor iWebViewLoadUrlInterceptor, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return url;
        }
    }

    Map<String, String> overrideHeaders(Map<String, String> map);

    String overrideLoadUrl(String str);
}
