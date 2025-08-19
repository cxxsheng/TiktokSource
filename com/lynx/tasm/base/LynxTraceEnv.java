package com.lynx.tasm.base;

import com.GlobalProxyLancet;

/* loaded from: classes35.dex */
public class LynxTraceEnv {
    public static LynxTraceEnv sInstance;
    public volatile boolean mIsNativeLibraryLoaded;

    public boolean isNativeLibraryLoaded() {
        return this.mIsNativeLibraryLoaded;
    }

    public boolean loadNativeTraceLibrary() {
        if (this.mIsNativeLibraryLoaded) {
            return this.mIsNativeLibraryLoaded;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("lynxtrace");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static LynxTraceEnv inst() {
        if (sInstance == null) {
            synchronized (LynxTraceEnv.class) {
                if (sInstance == null) {
                    sInstance = new LynxTraceEnv();
                }
            }
        }
        return sInstance;
    }

    public boolean init() {
        if (this.mIsNativeLibraryLoaded) {
            return this.mIsNativeLibraryLoaded;
        }
        this.mIsNativeLibraryLoaded = loadNativeTraceLibrary();
        TraceEvent.markTraceEnvInited(this.mIsNativeLibraryLoaded);
        return this.mIsNativeLibraryLoaded;
    }

    public void markNativeLibraryLoaded(boolean z) {
        this.mIsNativeLibraryLoaded = z;
        TraceEvent.markTraceEnvInited(z);
    }
}
