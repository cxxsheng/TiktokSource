package com.bytedance.android.livesdkapi.lifecycle;

/* loaded from: classes34.dex */
public interface ILiveLifecycleForSaas {

    /* renamed from: com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleForSaas$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$addInterceptor(ILiveLifecycleForSaas iLiveLifecycleForSaas, ILiveLifecycleInterceptor iLiveLifecycleInterceptor) {
        }

        public static void $default$removeInterceptor(ILiveLifecycleForSaas iLiveLifecycleForSaas, ILiveLifecycleInterceptor iLiveLifecycleInterceptor) {
        }
    }

    void addInterceptor(ILiveLifecycleInterceptor iLiveLifecycleInterceptor);

    void removeInterceptor(ILiveLifecycleInterceptor iLiveLifecycleInterceptor);
}
