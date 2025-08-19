package com.ss.android.downloadlib.addownload;

import kotlin.jvm.JvmStatic;

/* loaded from: classes35.dex */
public final class DownloadAdRuntimeProvider {

    /* renamed from: INSTANCE, reason: collision with other field name */
    public static final DownloadAdRuntimeProvider f24INSTANCE = new DownloadAdRuntimeProvider();
    public static final BaseDownloadAdRuntimeProvider INSTANCE = new BaseDownloadAdRuntimeProvider();

    @JvmStatic
    public static /* synthetic */ void INSTANCE$annotations() {
    }

    @JvmStatic
    public static final void clear() {
        INSTANCE.clear();
    }

    @JvmStatic
    public static final <T> void unRegisterInnerServiceFactory(Class<T> cls) {
        INSTANCE.unRegisterInnerServiceFactory(cls);
    }

    @JvmStatic
    public static final <T> T getInnerService(Class<T> cls) {
        return (T) getInnerService(cls, null);
    }

    @JvmStatic
    public static final <T> T getInnerService(Class<T> cls, Object obj) {
        return (T) INSTANCE.getService(cls, obj);
    }

    @JvmStatic
    public static final <T> void registerInnerService(Class<T> cls, T t2) {
        INSTANCE.registerInnerService(cls, t2);
    }

    @JvmStatic
    public static final <T> void registerInnerServiceFactory(Class<T> cls, DownloadInnerServiceFactory<T> downloadInnerServiceFactory) {
        INSTANCE.registerInnerServiceFactory(cls, downloadInnerServiceFactory);
    }
}
