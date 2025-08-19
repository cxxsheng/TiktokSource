package com.bytedance.ies.xbridge.model.context;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class XContextProviderFactory {
    public final Map<Class<?>, IXContextProvider<?>> providers = new LinkedHashMap();

    public final Iterable<Class<?>> keys() {
        return this.providers.keySet();
    }

    public final void removeAll() {
        this.providers.clear();
    }

    public final XContextProviderFactory copy() {
        XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        xContextProviderFactory.merge(this);
        return xContextProviderFactory;
    }

    public final <T> boolean has(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.providers.containsKey(clazz);
    }

    public final void merge(XContextProviderFactory other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.providers.putAll(other.providers);
    }

    public final <T> IXContextProvider<T> getProvider(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IXContextProvider<T> iXContextProvider = (IXContextProvider) this.providers.get(clazz);
        if (iXContextProvider == null) {
            return null;
        }
        return iXContextProvider;
    }

    public final <T> void removeProvider(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IXContextProvider<?> iXContextProvider = this.providers.get(clazz);
        if (iXContextProvider != null) {
            iXContextProvider.release();
        }
        this.providers.remove(clazz);
    }

    public final <T> T provideInstance(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IXContextProvider<?> iXContextProvider = this.providers.get(clazz);
        if (iXContextProvider == null || (t2 = (T) iXContextProvider.provideInstance()) == null || !clazz.isAssignableFrom(t2.getClass())) {
            return null;
        }
        return t2;
    }

    public final <T> void registerHolder(Class<T> clazz, final T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        registerProvider(clazz, new IXContextProvider<T>(t2) { // from class: X.0fGQ
            public T LIZ;

            @Override // X.InterfaceC1124680fGR
            public final void release() {
                this.LIZ = null;
            }

            @Override // com.bytedance.ies.xbridge.model.context.IXContextProvider
            public final T provideInstance() {
                return this.LIZ;
            }

            {
                this.LIZ = t2;
            }
        });
    }

    public final <T> void registerWeakHolder(Class<T> clazz, final T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        registerProvider(clazz, new IXContextProvider<T>(t2) { // from class: X.0fGP
            public WeakReference<T> LIZ;

            @Override // com.bytedance.ies.xbridge.model.context.IXContextProvider
            public final T provideInstance() {
                WeakReference<T> weakReference = this.LIZ;
                if (weakReference != null) {
                    return weakReference.get();
                }
                return null;
            }

            @Override // X.InterfaceC1124680fGR
            public final void release() {
                WeakReference<T> weakReference = this.LIZ;
                if (weakReference != null) {
                    weakReference.clear();
                }
                this.LIZ = null;
            }

            {
                WeakReference<T> weakReference;
                if (t2 == null) {
                    weakReference = null;
                } else {
                    weakReference = new WeakReference<>(t2);
                }
                this.LIZ = weakReference;
            }
        });
    }

    public final <T> void registerProvider(Class<T> clazz, IXContextProvider<? extends T> provider) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        IXContextProvider<?> iXContextProvider = this.providers.get(clazz);
        if (iXContextProvider != null && iXContextProvider != provider) {
            iXContextProvider.release();
        }
        this.providers.put(clazz, provider);
    }

    public final <T> void registerProvider(Class<T> clazz, final Function0<? extends T> provider) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        IXContextProvider<?> iXContextProvider = this.providers.get(clazz);
        if (iXContextProvider != null) {
            iXContextProvider.release();
        }
        this.providers.put(clazz, new IXContextProvider<T>() { // from class: X.0fGS
            @Override // X.InterfaceC1124680fGR
            public final void release() {
            }

            @Override // com.bytedance.ies.xbridge.model.context.IXContextProvider
            public final T provideInstance() {
                return provider.invoke();
            }
        });
    }
}
