package com.lynx.tasm.service;

import com.lynx.tasm.INativeLibraryLoader;

/* loaded from: classes26.dex */
public interface ILynxI18nService extends IServiceProvider {
    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    boolean loadLibrary(INativeLibraryLoader iNativeLibraryLoader);

    boolean registerNapiEnv(long j);

    /* renamed from: com.lynx.tasm.service.ILynxI18nService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxI18nService iLynxI18nService) {
            return ILynxI18nService.class;
        }
    }
}
