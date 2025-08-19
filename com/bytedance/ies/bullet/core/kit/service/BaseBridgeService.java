package com.bytedance.ies.bullet.core.kit.service;

import X.InterfaceC1506070pBa;
import X.InterfaceC969420bE1;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class BaseBridgeService extends BaseBulletService implements IBridgeService {
    public void beforePageRender(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.IBridgeService
    public InterfaceC969420bE1<Object> createBridgeRegistryTransformerProvider(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return null;
    }

    public MethodFinder createEndMethodFinder(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return null;
    }

    public MethodFinder createFirstFinder(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return null;
    }

    public void initialize() {
    }

    public boolean useJsb3() {
        return false;
    }

    public boolean usePiperData() {
        return false;
    }

    public boolean useWebXBridge3() {
        return false;
    }

    public boolean useXBridge3() {
        return false;
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.IBridgeService
    public List<InterfaceC1506070pBa> createBridgeScopeProviders(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new ArrayList();
    }

    public List<IGenericBridgeMethod> createIDLBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new ArrayList();
    }

    public List<MethodFinder> createMethodFinder(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public List<IDLXBridgeMethod> createStatefulBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new ArrayList();
    }

    public List<IDLXBridgeMethod> defaultBridges2IDLXBridgeMethod(List<? extends IBridgeMethod> defaultBridges) {
        Intrinsics.checkNotNullParameter(defaultBridges, "defaultBridges");
        return new ArrayList();
    }

    public List<IDLXBridgeMethod> defaultIDLBridges2IDLXBridgeMethod(List<? extends IGenericBridgeMethod> defaultBridges) {
        Intrinsics.checkNotNullParameter(defaultBridges, "defaultBridges");
        return new ArrayList();
    }
}
