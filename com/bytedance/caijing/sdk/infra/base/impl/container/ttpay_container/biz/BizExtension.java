package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz;

import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IBizExtension;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.base.BizWebGlobalConfigService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BizExtension implements ITTPayAnnieService, ICJTag {
    public final IBizExtension a;

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizExtension_");
        sb.append(this.a.getBizName());
        return StringBuilderCache.release(sb);
    }

    public BizExtension(IBizExtension bizExtension) {
        Intrinsics.checkNotNullParameter(bizExtension, "bizExtension");
        this.a = bizExtension;
    }

    public final BizWebGlobalConfigService LIZ(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        if (this.a.getWebGlobalConfigService(ITTPayAnnieService.DefaultImpls.LIZ(this, providerFactory, null)) == null) {
            return null;
        }
        return new BizWebGlobalConfigService(this.a);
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
