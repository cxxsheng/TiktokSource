package com.bytedance.ies.bullet.service.base;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface ICommonConfigService extends IBulletService {

    public static final class DefaultImpls {
        public static Map<String, Object> getConstants(ICommonConfigService iCommonConfigService, ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            return null;
        }
    }

    Map<String, Object> getConstants(ContextProviderFactory contextProviderFactory);

    List<Class<? extends ISchemaModel>> getExtraModelType();

    Class<? extends ISchemaModel> getModelType();
}
