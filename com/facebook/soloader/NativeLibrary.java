package com.facebook.soloader;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class NativeLibrary {
    public static final String TAG = NativeLibrary.class.getName();
    public List<String> mLibraryNames;
    public final Object mLock = new Object();
    public Boolean mLoadLibraries = Boolean.TRUE;
    public boolean mLibrariesLoaded = false;
    public volatile UnsatisfiedLinkError mLinkError = null;

    public void initialNativeCheck() {
    }

    public UnsatisfiedLinkError getError() {
        return this.mLinkError;
    }

    public void ensureLoaded() {
        if (loadLibraries()) {
        } else {
            throw this.mLinkError;
        }
    }

    public boolean loadLibraries() {
        synchronized (this.mLock) {
            if (!this.mLoadLibraries.booleanValue()) {
                return this.mLibrariesLoaded;
            }
            try {
                try {
                    List<String> list = this.mLibraryNames;
                    if (list != null) {
                        Iterator<String> it = list.iterator();
                        while (it.hasNext()) {
                            SoLoader.loadLibrary(it.next());
                        }
                    }
                    initialNativeCheck();
                    this.mLibrariesLoaded = true;
                    this.mLibraryNames = null;
                } catch (Throwable th) {
                    this.mLinkError = new UnsatisfiedLinkError("Failed loading libraries");
                    this.mLinkError.initCause(th);
                    this.mLibrariesLoaded = false;
                }
            } catch (UnsatisfiedLinkError e) {
                this.mLinkError = e;
                this.mLibrariesLoaded = false;
            }
            this.mLoadLibraries = Boolean.FALSE;
            return this.mLibrariesLoaded;
        }
    }

    public NativeLibrary(List<String> list) {
        this.mLibraryNames = list;
    }
}
