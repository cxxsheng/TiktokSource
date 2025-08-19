package com.ttnet.org.chromium.base;

import com.GlobalProxyLancet;

/* loaded from: classes.dex */
public class WrappedClassLoader extends ClassLoader {
    public ClassLoader mPrimaryClassLoader;
    public ClassLoader mSecondaryClassLoader;

    @Override // java.lang.ClassLoader
    public String findLibrary(String str) {
        return null;
    }

    @Override // java.lang.ClassLoader
    public Class<?> findClass(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(this.mPrimaryClassLoader, str);
        } catch (ClassNotFoundException unused) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(this.mSecondaryClassLoader, str);
        }
    }

    public WrappedClassLoader(ClassLoader classLoader, ClassLoader classLoader2) {
        this.mPrimaryClassLoader = classLoader;
        this.mSecondaryClassLoader = classLoader2;
    }
}
