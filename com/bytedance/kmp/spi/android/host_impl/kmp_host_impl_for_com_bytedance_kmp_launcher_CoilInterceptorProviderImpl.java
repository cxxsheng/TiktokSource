package com.bytedance.kmp.spi.android.host_impl;

import X.C767902sU;
import coil3.network.bytedance.internal.ICoilInterceptorProvider;
import java.util.List;

/* loaded from: classes12.dex */
public final class kmp_host_impl_for_com_bytedance_kmp_launcher_CoilInterceptorProviderImpl implements ICoilInterceptorProvider {
    public static volatile kmp_host_impl_for_com_bytedance_kmp_launcher_CoilInterceptorProviderImpl LIZIZ;
    public final /* synthetic */ C767902sU LIZ = new C767902sU();

    public static kmp_host_impl_for_com_bytedance_kmp_launcher_CoilInterceptorProviderImpl LJJLIIJ() {
        if (LIZIZ == null) {
            synchronized (kmp_host_impl_for_com_bytedance_kmp_launcher_CoilInterceptorProviderImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new kmp_host_impl_for_com_bytedance_kmp_launcher_CoilInterceptorProviderImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // coil3.network.bytedance.internal.ICoilInterceptorProvider
    public final List<Object> providerInterceptors() {
        return this.LIZ.providerInterceptors();
    }
}
