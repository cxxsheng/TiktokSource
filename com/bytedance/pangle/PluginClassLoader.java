package com.bytedance.pangle;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class PluginClassLoader extends BaseDexClassLoader {
    public HashSet<String> allPluginClasses;
    public final ClassLoader hostClassLoader;
    public final List<ClassLoader> otherPluginClassLoader;

    public ClassLoader getInnerClassLoader() {
        return this;
    }

    public void setAllPluginClasses(HashSet<String> hashSet) {
        this.allPluginClasses = hashSet;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) throws ClassNotFoundException {
        List<ClassLoader> list;
        HashSet<String> hashSet = this.allPluginClasses;
        Class<?> clsFindClass = null;
        if (hashSet != null && !hashSet.contains(str)) {
            e = null;
        } else {
            try {
                e = null;
                clsFindClass = super.findClass(str);
            } catch (ClassNotFoundException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.pan24.PluginClassLoader", "fincla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            }
        }
        StringBuilder sb = new StringBuilder("loadClass from :\n");
        if (clsFindClass == null && (list = this.otherPluginClassLoader) != null) {
            Iterator<ClassLoader> it = list.iterator();
            while (it.hasNext()) {
                try {
                    clsFindClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(it.next(), str);
                } catch (ClassNotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.pan24.PluginClassLoader", "fincla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                    e = handleException(sb, e, e2);
                }
            }
        }
        if (clsFindClass == null) {
            try {
                clsFindClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(this.hostClassLoader, str);
            } catch (ClassNotFoundException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.pan24.PluginClassLoader", "fincla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                e = handleException(sb, e, e3);
            }
        }
        if (clsFindClass == null) {
            if (e == null) {
                new StringBuilder();
                throw new ClassNotFoundException(O.C(str, " class not found in PluginClassLoader"));
            }
            throw e;
        }
        return clsFindClass;
    }

    private ClassNotFoundException handleException(StringBuilder sb, ClassNotFoundException classNotFoundException, ClassNotFoundException classNotFoundException2) {
        if (classNotFoundException == null) {
            return classNotFoundException2;
        }
        classNotFoundException.addSuppressed(classNotFoundException2);
        return classNotFoundException;
    }

    public PluginClassLoader(String str, File file, String str2, List<ClassLoader> list) {
        super(str, file, str2, BaseDexClassLoader.getSystemClassLoader().getParent());
        this.hostClassLoader = PluginClassLoader.class.getClassLoader();
        this.otherPluginClassLoader = list;
    }
}
