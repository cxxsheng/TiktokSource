package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.base;

import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.ContainerContext;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IBizExtension;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension.IWebGlobalConfigService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BizWebGlobalConfigService extends BaseWebGlobalConfigService implements ICJTag, ITTPayAnnieService {
    public final IBizExtension a;

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizWebGlobalConfigService_");
        sb.append(this.a.getBizName());
        return StringBuilderCache.release(sb);
    }

    public BizWebGlobalConfigService(IBizExtension bizExtension) {
        Intrinsics.checkNotNullParameter(bizExtension, "bizExtension");
        this.a = bizExtension;
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebChromeClient createWebChromeClientDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ContainerContext containerContextLIZ = ITTPayAnnieService.DefaultImpls.LIZ(this, providerFactory, null);
        IWebGlobalConfigService webGlobalConfigService = this.a.getWebGlobalConfigService(containerContextLIZ);
        if (webGlobalConfigService == null || webGlobalConfigService.getWebChromeClient(containerContextLIZ) == null) {
            return null;
        }
        ICJTagKt.i(this, "[createWebChromeClientDelegate]");
        return new BizWebChromeClient(providerFactory, this.a);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebViewClient createWebViewClientDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ContainerContext containerContextLIZ = ITTPayAnnieService.DefaultImpls.LIZ(this, providerFactory, null);
        IWebGlobalConfigService webGlobalConfigService = this.a.getWebGlobalConfigService(containerContextLIZ);
        if (webGlobalConfigService == null || webGlobalConfigService.getWebViewClient(containerContextLIZ) == null) {
            return null;
        }
        ICJTagKt.i(this, "[createWebViewClientDelegate]");
        return new BizWebViewClient(providerFactory, this.a);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebViewLoadUrlInterceptorDelegate createWebViewLoadUrlInterceptorDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ContainerContext containerContextLIZ = ITTPayAnnieService.DefaultImpls.LIZ(this, providerFactory, null);
        IWebGlobalConfigService webGlobalConfigService = this.a.getWebGlobalConfigService(containerContextLIZ);
        if (webGlobalConfigService == null || webGlobalConfigService.getWebViewLoadUrlInterceptor(containerContextLIZ) == null) {
            return null;
        }
        ICJTagKt.i(this, "[createWebViewLoadUrlInterceptorDelegate]");
        return new BizWebViewLoadUrlInterceptorDelegate(providerFactory, this.a);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }
}
