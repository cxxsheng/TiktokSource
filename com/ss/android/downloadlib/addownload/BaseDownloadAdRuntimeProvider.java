package com.ss.android.downloadlib.addownload;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public class BaseDownloadAdRuntimeProvider {
    public static final Companion Companion = new Companion();
    public static final String TAG = Reflection.getOrCreateKotlinClass(BaseDownloadAdRuntimeProvider.class).getSimpleName();
    public final ConcurrentHashMap<Class<?>, DownloadInnerServiceFactory<?>> downloadInnerServices = new ConcurrentHashMap<>();

    public static final class Companion {
    }

    public final void clear() {
        this.downloadInnerServices.clear();
    }

    public final <T> void unRegisterInnerServiceFactory(Class<T> cls) {
        if (this.downloadInnerServices.containsKey(cls)) {
            this.downloadInnerServices.remove(cls);
        }
    }

    public final <T> void registerInnerService(Class<T> cls, final T t2) {
        if (t2 == null) {
            unRegisterInnerServiceFactory(cls);
        } else {
            registerInnerServiceFactory(cls, new DownloadInnerServiceFactory<T>() { // from class: com.ss.android.downloadlib.addownload.BaseDownloadAdRuntimeProvider.registerInnerService.1
                @Override // com.ss.android.downloadlib.addownload.DownloadInnerServiceFactory
                public T create(Object obj) {
                    return (T) t2;
                }
            });
        }
    }

    public final <T> void registerInnerServiceFactory(Class<T> cls, DownloadInnerServiceFactory<T> downloadInnerServiceFactory) {
        if (!this.downloadInnerServices.containsKey(cls)) {
            this.downloadInnerServices.put(cls, downloadInnerServiceFactory);
        }
    }

    public <T> T getService(Class<T> cls, Object obj) {
        Object objCreate;
        DownloadInnerServiceFactory<?> downloadInnerServiceFactory = this.downloadInnerServices.get(cls);
        if (downloadInnerServiceFactory != null) {
            objCreate = downloadInnerServiceFactory.create(obj);
        } else {
            objCreate = null;
        }
        if (!cls.isInstance(objCreate)) {
            return null;
        }
        return cls.cast(objCreate);
    }
}
