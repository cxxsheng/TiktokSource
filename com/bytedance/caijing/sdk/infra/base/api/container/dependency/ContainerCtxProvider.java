package com.bytedance.caijing.sdk.infra.base.api.container.dependency;

import com.bytedance.caijing.sdk.infra.base.api.container.IRelease;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.depend.IBaseCtxDepend;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ContainerCtxProvider implements ICJContextProvider, IRelease {
    public final ConcurrentHashMap<Class<?>, IInstanceProvider<?>> providers = new ConcurrentHashMap<>();

    public final ContainerCtxProvider cloneDependency() {
        ContainerCtxProvider containerCtxProvider = new ContainerCtxProvider();
        for (Map.Entry<Class<?>, IInstanceProvider<?>> entry : this.providers.entrySet()) {
            containerCtxProvider.providers.put(entry.getKey(), new DefaultInstanceProvider(entry.getValue().provideInstance()));
        }
        return containerCtxProvider;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IRelease
    public void release() {
        Iterator<Map.Entry<Class<?>, IInstanceProvider<?>>> it = this.providers.entrySet().iterator();
        while (it.hasNext()) {
            IBaseCtxDepend iBaseCtxDependProvideInstance = it.next().getValue().provideInstance();
            if (iBaseCtxDependProvideInstance instanceof IRelease) {
                iBaseCtxDependProvideInstance.release();
            } else {
                it.remove();
            }
        }
        this.providers.clear();
    }

    private final <T extends IBaseCtxDepend> T getLastInstance(Class<T> cls) {
        return (T) getCtx(cls);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
    public <T extends IBaseCtxDepend> void removeCtx(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.providers.remove(clazz);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
    public <T extends IBaseCtxDepend> T getCtx(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IInstanceProvider<?> iInstanceProvider = this.providers.get(clazz);
        if (iInstanceProvider == null || (t2 = (T) iInstanceProvider.provideInstance()) == null || !clazz.isAssignableFrom(t2.getClass())) {
            return null;
        }
        return t2;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
    public <T extends IBaseCtxDepend> void putCtx(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (t2 != null) {
            this.providers.put(clazz, new DefaultInstanceProvider(t2));
        } else {
            this.providers.put(clazz, new DefaultInstanceProvider(null));
        }
    }

    public final void copyDependencyFrom(ContainerCtxProvider provider, boolean z) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        for (Map.Entry<Class<?>, IInstanceProvider<?>> entry : provider.cloneDependency().providers.entrySet()) {
            Class<?> key = entry.getKey();
            IBaseCtxDepend iBaseCtxDependProvideInstance = entry.getValue().provideInstance();
            if (!this.providers.contains(key) || z) {
                this.providers.put(key, new DefaultInstanceProvider(iBaseCtxDependProvideInstance));
            }
        }
    }
}
