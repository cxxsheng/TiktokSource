package com.ttnet.org.chromium.base;

import com.ttnet.org.chromium.build.BuildConfig;

/* loaded from: classes48.dex */
public class NativeLibraryLoadedStatus {
    public static NativeLibraryLoadedStatusProvider sProvider;

    public interface NativeLibraryLoadedStatusProvider {
        boolean areMainDexNativeMethodsReady();

        boolean areNativeMethodsReady();
    }

    public static NativeLibraryLoadedStatusProvider getProviderForTesting() {
        return sProvider;
    }

    public static void setProvider(NativeLibraryLoadedStatusProvider nativeLibraryLoadedStatusProvider) {
        sProvider = nativeLibraryLoadedStatusProvider;
    }

    public static void checkLoaded(boolean z) {
        NativeLibraryLoadedStatusProvider nativeLibraryLoadedStatusProvider;
        boolean zAreNativeMethodsReady;
        if (!BuildConfig.ENABLE_ASSERTS || (nativeLibraryLoadedStatusProvider = sProvider) == null) {
            return;
        }
        if (z) {
            zAreNativeMethodsReady = nativeLibraryLoadedStatusProvider.areMainDexNativeMethodsReady();
        } else {
            zAreNativeMethodsReady = nativeLibraryLoadedStatusProvider.areNativeMethodsReady();
        }
        if (zAreNativeMethodsReady) {
        } else {
            throw new JniException("Native method called before the native library was ready.");
        }
    }
}
