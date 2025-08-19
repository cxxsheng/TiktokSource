package com.facebook.soloader.nativeloader;

/* loaded from: classes41.dex */
public class NativeLoader {
    public static NativeLoaderDelegate sDelegate;

    public static synchronized boolean isInitialized() {
        boolean z;
        if (sDelegate == null) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public static int getSoSourcesVersion() {
        NativeLoaderDelegate nativeLoaderDelegate;
        synchronized (NativeLoader.class) {
            nativeLoaderDelegate = sDelegate;
            if (nativeLoaderDelegate == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return nativeLoaderDelegate.getSoSourcesVersion();
    }

    public static boolean loadLibrary(String str) {
        return loadLibrary(str, 0);
    }

    public static String getLibraryPath(String str) {
        NativeLoaderDelegate nativeLoaderDelegate;
        synchronized (NativeLoader.class) {
            nativeLoaderDelegate = sDelegate;
            if (nativeLoaderDelegate == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return nativeLoaderDelegate.getLibraryPath(str);
    }

    public static synchronized void init(NativeLoaderDelegate nativeLoaderDelegate) {
        if (sDelegate == null) {
            sDelegate = nativeLoaderDelegate;
        } else {
            throw new IllegalStateException("Cannot re-initialize NativeLoader.");
        }
    }

    public static synchronized void initIfUninitialized(NativeLoaderDelegate nativeLoaderDelegate) {
        if (!isInitialized()) {
            init(nativeLoaderDelegate);
        }
    }

    public static boolean loadLibrary(String str, int i) {
        NativeLoaderDelegate nativeLoaderDelegate;
        synchronized (NativeLoader.class) {
            nativeLoaderDelegate = sDelegate;
            if (nativeLoaderDelegate == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return nativeLoaderDelegate.loadLibrary(str, i);
    }
}
