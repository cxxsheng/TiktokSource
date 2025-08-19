package com.bytedance.ies.bullet.core.model.context;

import X.InterfaceC895170YxM;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(level = DeprecationLevel.WARNING, message = "only for transmit data,not recommend for control bullet load")
/* loaded from: classes26.dex */
public final class ContextProviderFactory implements InterfaceC895170YxM {
    public final Map<Class<?>, IContextProvider<?>> providers = new ConcurrentHashMap();

    public final Iterable<Class<?>> keys() {
        return this.providers.keySet();
    }

    public final void removeAll() {
        this.providers.clear();
    }

    public final ContextProviderFactory copy() {
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.merge(this);
        return contextProviderFactory;
    }

    public final <T> boolean has(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.providers.containsKey(clazz);
    }

    public final void merge(ContextProviderFactory other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.providers.putAll(other.providers);
    }

    public final <T> IContextProvider<T> getProvider(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IContextProvider<T> iContextProvider = (IContextProvider) this.providers.get(clazz);
        if (iContextProvider == null) {
            return null;
        }
        return iContextProvider;
    }

    public final <T> void removeProvider(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IContextProvider<?> iContextProvider = this.providers.get(clazz);
        if (iContextProvider != null) {
            iContextProvider.release();
        }
        this.providers.remove(clazz);
    }

    public final <T> T provideInstance(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IContextProvider<?> iContextProvider = this.providers.get(clazz);
        if (iContextProvider == null || (t2 = (T) iContextProvider.provideInstance()) == null || !clazz.isAssignableFrom(t2.getClass())) {
            return null;
        }
        return t2;
    }

    public final <T> void registerHolder(Class<T> clazz, final T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        registerProvider(clazz, new IContextProvider<T>(t2) { // from class: X.0fGI
            public T a;

            @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                this.a = null;
            }

            @Override // com.bytedance.ies.bullet.core.model.context.IContextProvider
            public final T provideInstance() {
                return this.a;
            }

            {
                this.a = t2;
            }
        });
    }

    public final <T> void registerWeakHolder(Class<T> clazz, final T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        registerProvider(clazz, new IContextProvider<T>(t2) { // from class: X.0fGE
            public WeakReference<T> a;

            @Override // com.bytedance.ies.bullet.core.model.context.IContextProvider
            public final T provideInstance() {
                WeakReference<T> weakReference = this.a;
                if (weakReference != null) {
                    return weakReference.get();
                }
                return null;
            }

            @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                WeakReference<T> weakReference = this.a;
                if (weakReference != null) {
                    weakReference.clear();
                }
                this.a = null;
            }

            {
                WeakReference<T> weakReference;
                if (t2 == null) {
                    weakReference = null;
                } else {
                    weakReference = new WeakReference<>(t2);
                }
                this.a = weakReference;
            }
        });
    }

    public final <T> void registerProvider(Class<T> clazz, IContextProvider<? extends T> provider) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        IContextProvider<?> iContextProvider = this.providers.get(clazz);
        if (iContextProvider != null && iContextProvider != provider) {
            iContextProvider.release();
        }
        this.providers.put(clazz, provider);
    }

    public final <T> void registerProvider(Class<T> clazz, final Function0<? extends T> provider) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        IContextProvider<?> iContextProvider = this.providers.get(clazz);
        if (iContextProvider != null) {
            iContextProvider.release();
        }
        this.providers.put(clazz, new IContextProvider<T>() { // from class: X.0fGn
            @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ies.bullet.core.model.context.IContextProvider
            public final T provideInstance() {
                return provider.invoke();
            }
        });
    }
}
