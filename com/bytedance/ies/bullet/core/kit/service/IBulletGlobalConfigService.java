package com.bytedance.ies.bullet.core.kit.service;

import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public interface IBulletGlobalConfigService {

    public static final class DefaultImpls {
        public static IBulletLoadLifeCycle createKitViewLifecycleDelegate(IBulletGlobalConfigService iBulletGlobalConfigService, ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            return null;
        }
    }

    IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory contextProviderFactory);
}
