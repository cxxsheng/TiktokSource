package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.base;

import android.webkit.WebView;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IBizExtension;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension.IWebViewLoadUrlInterceptor;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BizWebViewLoadUrlInterceptorDelegate implements IWebViewLoadUrlInterceptorDelegate, ITTPayAnnieService, ICJTag {
    public final ContextProviderFactory a;
    public final IBizExtension b;
    public final Lazy c;

    @Override // com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate
    public final Function4<WebView, String, Map<String, String>, Function2<? super String, ? super Map<String, String>, Unit>, Unit> provideWebViewLoadUrlInterceptor() {
        return new Function4<WebView, String, Map<String, String>, Function2<? super String, ? super Map<String, String>, ? extends Unit>, Unit>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.base.BizWebViewLoadUrlInterceptorDelegate.provideWebViewLoadUrlInterceptor.1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(WebView webView, String str, Map<String, String> map, Function2<? super String, ? super Map<String, String>, ? extends Unit> function2) {
                String strOverrideLoadUrl;
                Map<String, String> linkedHashMap;
                Map<String, String> mapOverrideHeaders;
                IWebViewLoadUrlInterceptor iWebViewLoadUrlInterceptor;
                String str2 = str;
                Map<String, String> map2 = map;
                Function2<? super String, ? super Map<String, String>, ? extends Unit> resolve = function2;
                Intrinsics.checkNotNullParameter(webView, "<this>");
                Intrinsics.checkNotNullParameter(resolve, "resolve");
                if (str2 == null || (iWebViewLoadUrlInterceptor = (IWebViewLoadUrlInterceptor) BizWebViewLoadUrlInterceptorDelegate.this.c.getValue()) == null || (strOverrideLoadUrl = iWebViewLoadUrlInterceptor.overrideLoadUrl(str2)) == null) {
                    strOverrideLoadUrl = str2;
                }
                BizWebViewLoadUrlInterceptorDelegate bizWebViewLoadUrlInterceptorDelegate = BizWebViewLoadUrlInterceptorDelegate.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[provideWebViewLoadUrlInterceptor] url: ");
                sb.append(str2);
                sb.append(", finalUrl: ");
                sb.append(strOverrideLoadUrl);
                ICJTagKt.i(bizWebViewLoadUrlInterceptorDelegate, StringBuilderCache.release(sb));
                if (map2 == null) {
                    linkedHashMap = new LinkedHashMap<>();
                } else {
                    linkedHashMap = map2;
                }
                IWebViewLoadUrlInterceptor iWebViewLoadUrlInterceptor2 = (IWebViewLoadUrlInterceptor) BizWebViewLoadUrlInterceptorDelegate.this.c.getValue();
                if (iWebViewLoadUrlInterceptor2 == null || (mapOverrideHeaders = iWebViewLoadUrlInterceptor2.overrideHeaders(linkedHashMap)) == null) {
                    mapOverrideHeaders = map2;
                }
                BizWebViewLoadUrlInterceptorDelegate bizWebViewLoadUrlInterceptorDelegate2 = BizWebViewLoadUrlInterceptorDelegate.this;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[provideWebViewLoadUrlInterceptor] headers: ");
                sb2.append(map2);
                sb2.append(", finalHeaders: ");
                sb2.append(mapOverrideHeaders);
                ICJTagKt.i(bizWebViewLoadUrlInterceptorDelegate2, StringBuilderCache.release(sb2));
                resolve.invoke(strOverrideLoadUrl, mapOverrideHeaders);
                return Unit.INSTANCE;
            }
        };
    }

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebViewLoadUrlInterceptor_");
        sb.append(this.b.getBizName());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    public BizWebViewLoadUrlInterceptorDelegate(ContextProviderFactory providerFactory, IBizExtension bizExtension) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bizExtension, "bizExtension");
        this.a = providerFactory;
        this.b = bizExtension;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 87));
    }
}
