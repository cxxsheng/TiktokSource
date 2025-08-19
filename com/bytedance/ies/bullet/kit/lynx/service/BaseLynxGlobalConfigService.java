package com.bytedance.ies.bullet.kit.lynx.service;

import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.ICommonConfigService;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BaseLynxGlobalConfigService extends BaseBulletService implements ILynxGlobalConfigService {
    public List<?> createBehaviors(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return null;
    }

    public ILynxClientDelegate createGlobalClientDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return null;
    }

    public IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return null;
    }

    public List<?> createLynxModule(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return null;
    }

    public List<Class<? extends ISchemaModel>> getExtraModelType() {
        return null;
    }

    @Deprecated(message = "仅用于轻量级全页和flow全页，其他场景请勿使用")
    public Map<String, Object> getGlobalPropsByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return null;
    }

    @Deprecated(message = "仅用于轻量级全页和flow全页，其他场景请勿使用")
    public TemplateBundle getTemplateBundleByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return null;
    }

    @Deprecated(message = "仅用于轻量级全页和flow全页，其他场景请勿使用")
    public TemplateData getTemplateDataByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return null;
    }

    public Class<? extends ISchemaModel> getModelType() {
        return BDXLynxKitModel.class;
    }

    public Map<String, Object> getConstants(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return ICommonConfigService.DefaultImpls.getConstants(this, providerFactory);
    }
}
