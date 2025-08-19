package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.web;

import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.BizExtension;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.base.BizWebGlobalConfigService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TTPayAnnieWebGlobalConfigService extends BaseWebGlobalConfigService implements ICJTag, ITTPayAnnieService {
    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "TTPayAnnieWebGlobalConfigService";
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebChromeClient createWebChromeClientDelegate(ContextProviderFactory providerFactory) {
        BizWebGlobalConfigService bizWebGlobalConfigServiceLIZ;
        BulletWebChromeClient bulletWebChromeClientCreateWebChromeClientDelegate;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        BizExtension bizExtensionLIZJ = ITTPayAnnieService.DefaultImpls.LIZJ(this, providerFactory, null);
        if (bizExtensionLIZJ != null && (bizWebGlobalConfigServiceLIZ = bizExtensionLIZJ.LIZ(providerFactory)) != null && (bulletWebChromeClientCreateWebChromeClientDelegate = bizWebGlobalConfigServiceLIZ.createWebChromeClientDelegate(providerFactory)) != null) {
            return bulletWebChromeClientCreateWebChromeClientDelegate;
        }
        return super.createWebChromeClientDelegate(providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebViewClient createWebViewClientDelegate(ContextProviderFactory providerFactory) {
        BizWebGlobalConfigService bizWebGlobalConfigServiceLIZ;
        BulletWebViewClient bulletWebViewClientCreateWebViewClientDelegate;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        BizExtension bizExtensionLIZJ = ITTPayAnnieService.DefaultImpls.LIZJ(this, providerFactory, null);
        if (bizExtensionLIZJ != null && (bizWebGlobalConfigServiceLIZ = bizExtensionLIZJ.LIZ(providerFactory)) != null && (bulletWebViewClientCreateWebViewClientDelegate = bizWebGlobalConfigServiceLIZ.createWebViewClientDelegate(providerFactory)) != null) {
            return bulletWebViewClientCreateWebViewClientDelegate;
        }
        return super.createWebViewClientDelegate(providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebViewLoadUrlInterceptorDelegate createWebViewLoadUrlInterceptorDelegate(ContextProviderFactory providerFactory) {
        BizWebGlobalConfigService bizWebGlobalConfigServiceLIZ;
        IWebViewLoadUrlInterceptorDelegate iWebViewLoadUrlInterceptorDelegateCreateWebViewLoadUrlInterceptorDelegate;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        BizExtension bizExtensionLIZJ = ITTPayAnnieService.DefaultImpls.LIZJ(this, providerFactory, null);
        if (bizExtensionLIZJ != null && (bizWebGlobalConfigServiceLIZ = bizExtensionLIZJ.LIZ(providerFactory)) != null && (iWebViewLoadUrlInterceptorDelegateCreateWebViewLoadUrlInterceptorDelegate = bizWebGlobalConfigServiceLIZ.createWebViewLoadUrlInterceptorDelegate(providerFactory)) != null) {
            return iWebViewLoadUrlInterceptorDelegateCreateWebViewLoadUrlInterceptorDelegate;
        }
        return super.createWebViewLoadUrlInterceptorDelegate(providerFactory);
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
