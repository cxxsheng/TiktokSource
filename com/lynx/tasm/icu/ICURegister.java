package com.lynx.tasm.icu;

import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.service.ILynxI18nService;
import com.lynx.tasm.service.LynxServiceCenter;

/* loaded from: classes26.dex */
public class ICURegister {
    public static volatile boolean mLibraryLoaded;

    public static synchronized void loadLibrary(INativeLibraryLoader iNativeLibraryLoader) {
        if (mLibraryLoaded) {
            return;
        }
        ILynxI18nService iLynxI18nService = (ILynxI18nService) LynxServiceCenter.inst().getService(ILynxI18nService.class);
        if (iLynxI18nService != null) {
            mLibraryLoaded = iLynxI18nService.loadLibrary(iNativeLibraryLoader);
        }
    }

    public static synchronized boolean register(long j) {
        ILynxI18nService iLynxI18nService;
        if (mLibraryLoaded && (iLynxI18nService = (ILynxI18nService) LynxServiceCenter.inst().getService(ILynxI18nService.class)) != null) {
            return iLynxI18nService.registerNapiEnv(j);
        }
        return false;
    }
}
