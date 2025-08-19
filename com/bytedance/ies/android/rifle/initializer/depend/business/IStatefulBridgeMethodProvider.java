package com.bytedance.ies.android.rifle.initializer.depend.business;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import java.util.List;

/* loaded from: classes26.dex */
public interface IStatefulBridgeMethodProvider extends IBridgeMethodProvider {
    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
    List<IBridgeMethod> createBridges(ContextProviderFactory contextProviderFactory);
}
