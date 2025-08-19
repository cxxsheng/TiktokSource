package com.facebook.soloader;

import android.os.StrictMode;
import java.io.File;
import java.util.Collection;

/* loaded from: classes41.dex */
public abstract class SoSource {
    public static final int LOAD_FLAG_ALLOW_SOURCE_CHANGE = 2;

    public void addToLdLibraryPath(Collection<String> collection) {
    }

    public String[] getLibraryDependencies(String str) {
        return null;
    }

    public String getLibraryPath(String str) {
        return null;
    }

    public File getSoFileByName(String str) {
        return null;
    }

    public abstract int loadLibrary(String str, int i, StrictMode.ThreadPolicy threadPolicy);

    public void prepare(int i) {
    }

    public abstract File unpackLibrary(String str);

    public String[] getSoSourceAbis() {
        return SysUtil.getSupportedAbis();
    }

    public String toString() {
        return getClass().getName();
    }
}
