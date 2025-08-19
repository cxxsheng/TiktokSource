package com.bytedance.mira.plugin.core.func.soloader;

import X.AbstractC21715319rw;
import X.C21715519ry;
import X.InterfaceC21715419rx;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.plugin.core.func.soloader.SoLoader;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes41.dex */
public class SoLoader {
    public static volatile Config sConfig;
    public static volatile boolean sInit;
    public static InterfaceC21715419rx soLoaderImpl;

    public interface ILog {
        void d(String str, String str2);

        void e(String str, String str2);
    }

    public interface IPluginAction {
        boolean checkPluginReady(String... strArr);
    }

    public interface IPluginExtraAction {
        boolean extraWithProcessAndThreadLock(String str, String str2);
    }

    /* loaded from: classes14.dex */
    public interface IPluginGetClassloader {
        ClassLoader getClassLoader(String str);
    }

    public interface IStateListener {
        void onStateChanged(String str, String str2, int i, Throwable th);
    }

    public static native boolean native_android_link_namespace(int i, Object obj, Object obj2, String str);

    public static native boolean native_create_allocator_for_classloader(Object obj);

    public static native boolean native_create_classloader_namespace(int i, int i2, Object obj, boolean z, String str);

    public static native boolean native_dlopen(String str);

    public static native boolean native_hook();

    public static native boolean native_init(boolean z, Object obj, String str, String str2, boolean z2);

    public static native boolean native_register_classloader(Object obj, String str, String str2, String str3);

    public static class Config {
        public IPluginGetClassloader classloaderGet;
        public boolean debug;
        public PluginActionDispatcher dispatcher;
        public boolean enableOptDeepCheck;
        public boolean enableOptNativeToJavaPluginCheck;
        public PluginExtraActionWrapper extraAction;
        public String hostPackageName;
        public ILog log;
        public Set<String> pkgAllList;
        public Map<String, List<String>> pkgToSoListMap;
        public Set<String> soAllList;
        public Map<String, List<Pair<String, List<String>>>> soLinkedMap;
        public Map<String, String> soToPkgMap;
        public StateManagerWrapper stateWrapper;

        public PluginActionDispatcher getAction() {
            return this.dispatcher;
        }

        public PluginExtraActionWrapper getExtraAction() {
            return this.extraAction;
        }

        public String getHostPackageName() {
            return this.hostPackageName;
        }

        public ILog getLog() {
            return this.log;
        }

        public Set<String> getPkgAllList() {
            return this.pkgAllList;
        }

        public Map<String, List<String>> getPkgToSoListMap() {
            return this.pkgToSoListMap;
        }

        public Set<String> getSoAllList() {
            return this.soAllList;
        }

        public Map<String, List<Pair<String, List<String>>>> getSoLinkedMap() {
            return this.soLinkedMap;
        }

        public Map<String, String> getSoToPkgMap() {
            return this.soToPkgMap;
        }

        public StateManagerWrapper getStateWrapper() {
            return this.stateWrapper;
        }

        public boolean isDebug() {
            return this.debug;
        }

        public boolean isEnableOptDeepCheck() {
            return this.enableOptDeepCheck;
        }

        public boolean isEnableOptNativeToJavaPluginCheck() {
            return this.enableOptNativeToJavaPluginCheck;
        }

        public Config() {
            this.pkgAllList = new HashSet();
            this.soLinkedMap = null;
            this.enableOptNativeToJavaPluginCheck = false;
            this.enableOptDeepCheck = false;
        }

        public void setAction(PluginActionDispatcher pluginActionDispatcher) {
            this.dispatcher = pluginActionDispatcher;
        }

        public void setClassloaderGet(IPluginGetClassloader iPluginGetClassloader) {
            this.classloaderGet = iPluginGetClassloader;
        }

        public void setDebug(boolean z) {
            this.debug = z;
        }

        public void setEnableOptDeepCheck(boolean z) {
            this.enableOptDeepCheck = z;
        }

        public void setEnableOptNativeToJavaPluginCheck(boolean z) {
            this.enableOptNativeToJavaPluginCheck = z;
        }

        public void setExtraAction(PluginExtraActionWrapper pluginExtraActionWrapper) {
            this.extraAction = pluginExtraActionWrapper;
        }

        public void setHostPackageName(String str) {
            this.hostPackageName = str;
        }

        public void setLog(ILog iLog) {
            this.log = iLog;
        }

        public void setPkgAllList(Set<String> set) {
            this.pkgAllList = set;
        }

        public void setPkgToSoListMap(Map<String, List<String>> map) {
            this.pkgToSoListMap = map;
        }

        public void setSoAllList(Set<String> set) {
            this.soAllList = set;
        }

        public void setSoLinkedMap(Map<String, List<Pair<String, List<String>>>> map) {
            this.soLinkedMap = map;
        }

        public void setSoToPkgMap(Map<String, String> map) {
            this.soToPkgMap = map;
        }

        public void setStateManagerWrapper(StateManagerWrapper stateManagerWrapper) {
            this.stateWrapper = stateManagerWrapper;
        }

        public String getPkgFromSoName(String str) {
            Map<String, String> map = this.soToPkgMap;
            if (map != null) {
                return map.get(str);
            }
            return null;
        }

        public List<String> getSoListByPkg(String str) {
            Map<String, List<String>> map = this.pkgToSoListMap;
            if (map != null) {
                return map.get(str);
            }
            return null;
        }

        public ClassLoader getClassLoader(String str) {
            IPluginGetClassloader iPluginGetClassloader;
            if (!TextUtils.isEmpty(str) && (iPluginGetClassloader = this.classloaderGet) != null) {
                return iPluginGetClassloader.getClassLoader(str);
            }
            return null;
        }
    }

    public static void nativeHook() {
        native_hook();
    }

    public static boolean ensureInit() {
        return init(sConfig);
    }

    public static int getAndroidVersion() {
        int i = Build.VERSION.SDK_INT;
        if (Build.VERSION.PREVIEW_SDK_INT > 0) {
            return i + 1;
        }
        return i;
    }

    public static class ConfigBuilder {
        public IPluginAction action;
        public IPluginGetClassloader classloaderGet;
        public boolean debug;
        public IPluginExtraAction extraAction;
        public String hostPackageName;
        public IStateListener listener;
        public ILog log;
        public Map<String, List<String>> soToNeedLoadPkgMap;
        public final Map<String, String> soToPkgMap = new HashMap();
        public Map<String, List<String>> pkgToSoListMap = new HashMap();
        public Set<String> soAllList = new HashSet();
        public Set<String> pkgAllList = new HashSet();
        public Map<String, List<Pair<String, List<String>>>> soLinkedMap = new HashMap();
        public boolean enableOptNativeToJavaPluginCheck = false;
        public boolean enableOptDeepCheck = false;

        public Config build() {
            Config config = new Config();
            config.setDebug(this.debug);
            config.setHostPackageName(this.hostPackageName);
            config.setClassloaderGet(this.classloaderGet);
            config.setPkgToSoListMap(this.pkgToSoListMap);
            config.setSoToPkgMap(this.soToPkgMap);
            config.setSoLinkedMap(this.soLinkedMap);
            config.setAction(new PluginActionDispatcher(new PluginActionWrapper(this.action, this.soToNeedLoadPkgMap), new PluginLinkWrapper(this.classloaderGet, this.soToPkgMap, this.soLinkedMap, this.soToNeedLoadPkgMap)));
            config.setExtraAction(new PluginExtraActionWrapper(this.extraAction));
            config.setSoAllList(this.soAllList);
            config.setPkgAllList(this.pkgAllList);
            config.setLog(this.log);
            config.setEnableOptNativeToJavaPluginCheck(this.enableOptNativeToJavaPluginCheck);
            config.setEnableOptDeepCheck(this.enableOptDeepCheck);
            config.setStateManagerWrapper(new StateManagerWrapper(this.listener));
            return config;
        }

        public ConfigBuilder setAction(IPluginAction iPluginAction) {
            this.action = iPluginAction;
            return this;
        }

        public ConfigBuilder setClassloaderGet(IPluginGetClassloader iPluginGetClassloader) {
            this.classloaderGet = iPluginGetClassloader;
            return this;
        }

        public ConfigBuilder setDebug(boolean z) {
            this.debug = z;
            return this;
        }

        public ConfigBuilder setEnableOptDeepCheck(boolean z) {
            this.enableOptDeepCheck = z;
            return this;
        }

        public ConfigBuilder setEnableOptNativeToJavaPluginCheck(boolean z) {
            this.enableOptNativeToJavaPluginCheck = z;
            return this;
        }

        public ConfigBuilder setExtraAction(IPluginExtraAction iPluginExtraAction) {
            this.extraAction = iPluginExtraAction;
            return this;
        }

        public ConfigBuilder setHostPackageName(String str) {
            this.hostPackageName = str;
            return this;
        }

        public ConfigBuilder setLogImpl(ILog iLog) {
            this.log = iLog;
            return this;
        }

        public ConfigBuilder setSoLinkedMap(Map<String, List<Pair<String, List<String>>>> map) {
            this.soLinkedMap = map;
            return this;
        }

        public ConfigBuilder setSoToNeedLoadPkgMap(Map<String, List<String>> map) {
            this.soToNeedLoadPkgMap = map;
            return this;
        }

        public ConfigBuilder setStateListener(IStateListener iStateListener) {
            this.listener = iStateListener;
            return this;
        }

        public ConfigBuilder setPkgToSoListMap(Map<String, List<String>> map) {
            this.pkgToSoListMap = map;
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    String key = entry.getKey();
                    List<String> value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && value != null && !value.isEmpty()) {
                        for (String str : value) {
                            this.soToPkgMap.put(str, key);
                            this.soAllList.add(str);
                        }
                    }
                }
                this.pkgAllList.addAll(map.keySet());
            }
            return this;
        }
    }

    public static class PluginExtraActionWrapper {
        public final IPluginExtraAction action;

        public PluginExtraActionWrapper(IPluginExtraAction iPluginExtraAction) {
            this.action = iPluginExtraAction;
        }

        public boolean extraWithProcessAndThreadLock(String str, String str2) {
            IPluginExtraAction iPluginExtraAction = this.action;
            if (iPluginExtraAction != null) {
                return iPluginExtraAction.extraWithProcessAndThreadLock(str, str2);
            }
            return false;
        }
    }

    public static class StateManagerWrapper {
        public final IStateListener listener;

        public StateManagerWrapper(IStateListener iStateListener) {
            this.listener = iStateListener;
        }

        public void dispatchStateChange(String str, String str2, int i, Throwable th) {
            IStateListener iStateListener = this.listener;
            if (iStateListener != null) {
                try {
                    iStateListener.onStateChanged(str, str2, i, th);
                } catch (Throwable th2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invoke dispatchStateChange fail, so name=");
                    sb.append(str);
                    sb.append(", pkg=");
                    sb.append(str2);
                    sb.append(", code=");
                    sb.append(i);
                    sb.append(", origin err=");
                    sb.append(Log.getStackTraceString(th));
                    sb.append(", invoke err=");
                    sb.append(Log.getStackTraceString(th2));
                    C21715519ry.LIZ(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public static boolean createAllocatorForClassLoader(ClassLoader classLoader) {
        return native_create_allocator_for_classloader(classLoader);
    }

    public static boolean dlOpen(String str) {
        return native_dlopen(str);
    }

    /* loaded from: classes14.dex */
    public static class PluginLinkWrapper {
        public static final List<String> DEFAULT_LIST = new ArrayList();
        public final IPluginGetClassloader pluginClassLoaderGet;
        public final Map<String, List<Pair<String, List<String>>>> soLinkedMap;
        public final Map<String, List<String>> soLinkedResMap = new HashMap();
        public final Map<String, List<String>> soToNeedLoadPkgMap;
        public final Map<String, String> soToPkgMap;

        public boolean checkPluginLinkedByPkg(String str) {
            return checkPluginLinkedByPkg(str, new ArrayList(), DEFAULT_LIST);
        }

        public boolean checkPluginLinked(String str) {
            Map<String, List<String>> map;
            List<String> list;
            Map<String, String> map2 = this.soToPkgMap;
            String str2 = null;
            if (map2 != null) {
                str2 = map2.get(str);
            }
            if (TextUtils.isEmpty(str2) || (map = this.soToNeedLoadPkgMap) == null || (list = map.get(str)) == null || list.isEmpty()) {
                return true;
            }
            return checkPluginLinkedByPkg(str2, new ArrayList(), list);
        }

        private boolean checkPluginLinkedByPkg(String str, List<String> list, List<String> list2) {
            ClassLoader classLoader;
            if (list.contains(str)) {
                return true;
            }
            list.add(str);
            List<Pair<String, List<String>>> list3 = this.soLinkedMap.get(str);
            if (list3 != null && !list3.isEmpty()) {
                for (Pair<String, List<String>> pair : list3) {
                    String str2 = (String) pair.first;
                    if (DEFAULT_LIST == list2 || list2.contains(str2)) {
                        List list4 = (List) pair.second;
                        if (list4 != null && !list4.isEmpty()) {
                            IPluginGetClassloader iPluginGetClassloader = this.pluginClassLoaderGet;
                            ClassLoader classLoader2 = null;
                            if (iPluginGetClassloader == null) {
                                classLoader = null;
                            } else {
                                classLoader = iPluginGetClassloader.getClassLoader(str);
                            }
                            IPluginGetClassloader iPluginGetClassloader2 = this.pluginClassLoaderGet;
                            if (iPluginGetClassloader2 != null) {
                                classLoader2 = iPluginGetClassloader2.getClassLoader(str2);
                            }
                            if (classLoader != null && classLoader2 != null) {
                                synchronized (PluginLinkWrapper.class) {
                                    List<String> arrayList = this.soLinkedResMap.get(str);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList<>();
                                    }
                                    if (!arrayList.contains(str2)) {
                                        SoLoader.linkNameSpace(classLoader, classLoader2, list4);
                                        arrayList.add(str2);
                                        this.soLinkedResMap.put(str, arrayList);
                                        checkPluginLinkedByPkg(str2, list, list2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }

        public PluginLinkWrapper(IPluginGetClassloader iPluginGetClassloader, Map<String, String> map, Map<String, List<Pair<String, List<String>>>> map2, Map<String, List<String>> map3) {
            this.soToPkgMap = map;
            this.soLinkedMap = map2;
            this.pluginClassLoaderGet = iPluginGetClassloader;
            this.soToNeedLoadPkgMap = map3;
        }
    }

    public static String getLdLibraryPath(Object obj) {
        InterfaceC21715419rx interfaceC21715419rx = soLoaderImpl;
        if (interfaceC21715419rx == null) {
            return null;
        }
        return ((AbstractC21715319rw) interfaceC21715419rx).LJ(obj);
    }

    public static class PluginActionDispatcher {
        public final PluginActionWrapper actionWrapper;
        public final PluginLinkWrapper linkWrapper;

        public boolean checkPluginLinked(String str) {
            PluginLinkWrapper pluginLinkWrapper;
            if (SoLoader.getAndroidVersion() < 26 || ((pluginLinkWrapper = this.linkWrapper) != null && pluginLinkWrapper.checkPluginLinkedByPkg(str))) {
                return true;
            }
            return false;
        }

        public boolean checkPluginReady(String str) {
            PluginActionWrapper pluginActionWrapper = this.actionWrapper;
            if (pluginActionWrapper == null || !pluginActionWrapper.checkPluginReady(str)) {
                return false;
            }
            if (SoLoader.getAndroidVersion() < 26) {
                return true;
            }
            PluginLinkWrapper pluginLinkWrapper = this.linkWrapper;
            if (pluginLinkWrapper == null || !pluginLinkWrapper.checkPluginLinked(str)) {
                return false;
            }
            return true;
        }

        public PluginActionDispatcher(PluginActionWrapper pluginActionWrapper, PluginLinkWrapper pluginLinkWrapper) {
            this.actionWrapper = pluginActionWrapper;
            this.linkWrapper = pluginLinkWrapper;
        }
    }

    public static boolean callOnSystemLoadOrLoadLibrary(String str) {
        ensureInit();
        InterfaceC21715419rx interfaceC21715419rx = soLoaderImpl;
        if (interfaceC21715419rx != null && ((AbstractC21715319rw) interfaceC21715419rx).LIZLLL(str)) {
            return true;
        }
        return false;
    }

    public static boolean checkPluginLinkedByPkg(String str) {
        Config config;
        ensureInit();
        InterfaceC21715419rx interfaceC21715419rx = soLoaderImpl;
        if (interfaceC21715419rx == null || (config = ((AbstractC21715319rw) interfaceC21715419rx).LIZ) == null || !config.getAction().checkPluginLinked(str)) {
            return false;
        }
        return true;
    }

    public static int getTargetSdkVersion(Context context) {
        Context applicationContext;
        ApplicationInfo applicationInfo;
        if (context != null && (applicationContext = context.getApplicationContext()) != null && (applicationInfo = applicationContext.getApplicationInfo()) != null) {
            return applicationInfo.targetSdkVersion;
        }
        return 0;
    }

    public static boolean init(Config config) {
        if (!sInit) {
            synchronized (SoLoader.class) {
                if (!sInit) {
                    sInit = safeInit(config);
                }
            }
        }
        return sInit;
    }

    public static class PluginActionWrapper {
        public final IPluginAction action;
        public final Map<String, List<String>> soToNeedLoadPkgMap;

        public boolean checkPluginReady(String str) {
            List<String> list;
            Map<String, List<String>> map = this.soToNeedLoadPkgMap;
            if (map != null && !map.isEmpty()) {
                list = this.soToNeedLoadPkgMap.get(str);
            } else {
                list = null;
            }
            if (this.action != null && list != null && !list.isEmpty()) {
                return this.action.checkPluginReady((String[]) list.toArray(new String[0]));
            }
            return true;
        }

        public PluginActionWrapper(IPluginAction iPluginAction, Map<String, List<String>> map) {
            this.action = iPluginAction;
            this.soToNeedLoadPkgMap = map;
        }
    }

    public static String build(Set<String> set) {
        if (set != null && !set.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(Constants.COLON_SEPARATOR);
            }
            int length = sb.length();
            if (length > 0) {
                sb.delete(length - 1, length);
                return sb.toString();
            }
            return null;
        }
        return null;
    }

    public static boolean safeInit(Config config) {
        AbstractC21715319rw abstractC21715319rw;
        Set<String> soAllList;
        if (config == null) {
            return false;
        }
        sConfig = config;
        C21715519ry.LIZ = config.getLog();
        int androidVersion = getAndroidVersion();
        if (androidVersion < 24) {
            abstractC21715319rw = new AbstractC21715319rw() { // from class: X.19rt
                public Method LIZJ;
                public final Lock LIZLLL;
                public final Lock LJ;
                public final List<String> LJFF;

                {
                    ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
                    this.LIZLLL = reentrantReadWriteLock.readLock();
                    this.LJ = reentrantReadWriteLock.writeLock();
                    this.LJFF = new ArrayList();
                }

                public final String LJFF() {
                    try {
                        this.LIZLLL.lock();
                        StringBuilder sb = new StringBuilder();
                        Iterator it = ((ArrayList) this.LJFF).iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (sb.length() > 0) {
                                sb.append(Constants.COLON_SEPARATOR);
                            }
                            sb.append(str);
                        }
                        String string = sb.toString();
                        this.LIZLLL.unlock();
                        return string;
                    } catch (Throwable unused) {
                        this.LIZLLL.unlock();
                        return null;
                    }
                }

                @Override // X.AbstractC21715319rw, X.InterfaceC21715419rx
                public final void LIZ(SoLoader.Config config2) {
                    super.LIZ(config2);
                    try {
                        Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
                        this.LIZJ = declaredMethod;
                        declaredMethod.setAccessible(true);
                    } catch (Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init nativeLoad method error:");
                        sb.append(Log.getStackTraceString(th));
                        C21715519ry.LIZ(StringBuilderCache.release(sb));
                    }
                }

                @Override // X.InterfaceC21715419rx
                public final boolean LIZJ(ClassLoader classLoader) {
                    try {
                        this.LJ.lock();
                        String[] strArrSplit = LJ(classLoader).split(Constants.COLON_SEPARATOR);
                        ((ArrayList) this.LJFF).addAll(Arrays.asList(strArrSplit));
                    } catch (Throwable unused) {
                    }
                    this.LJ.unlock();
                    return true;
                }

                @Override // X.InterfaceC21715419rx
                public final boolean LIZIZ(String str, ClassLoader classLoader, String str2) {
                    Method method = this.LIZJ;
                    boolean z = false;
                    if (method == null) {
                        return false;
                    }
                    try {
                        String str3 = (String) method.invoke(null, str, classLoader, LJFF());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("params ld path =");
                        sb.append(str2);
                        C21715519ry.LIZ(StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("all ld path =");
                        sb2.append(LJFF());
                        C21715519ry.LIZ(StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append(" >>> invoke nativeLoad method result:");
                        if (str3 == null) {
                            z = true;
                        }
                        sb3.append(z);
                        sb3.append(" >>> info:");
                        sb3.append(str3);
                        C21715519ry.LIZ(StringBuilderCache.release(sb3));
                        if (str3 == null) {
                            return true;
                        }
                        throw new UnsatisfiedLinkError(str3);
                    } catch (Throwable th) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(str);
                        sb4.append(" >>> invoke nativeLoad method error:");
                        sb4.append(Log.getStackTraceString(th));
                        C21715519ry.LIZ(StringBuilderCache.release(sb4));
                        throw th;
                    }
                }
            };
        } else if (androidVersion < 26) {
            abstractC21715319rw = new AbstractC21715319rw() { // from class: X.19ru
                public Method LIZJ;

                @Override // X.InterfaceC21715419rx
                public final boolean LIZJ(ClassLoader classLoader) {
                    return true;
                }

                @Override // X.AbstractC21715319rw, X.InterfaceC21715419rx
                public final void LIZ(SoLoader.Config config2) {
                    super.LIZ(config2);
                    try {
                        Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
                        this.LIZJ = declaredMethod;
                        declaredMethod.setAccessible(true);
                    } catch (Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init nativeLoad method error:");
                        sb.append(Log.getStackTraceString(th));
                        C21715519ry.LIZ(StringBuilderCache.release(sb));
                    }
                }

                @Override // X.InterfaceC21715419rx
                public final boolean LIZIZ(String str, ClassLoader classLoader, String str2) {
                    Method method = this.LIZJ;
                    boolean z = false;
                    if (method == null) {
                        return false;
                    }
                    try {
                        String str3 = (String) method.invoke(null, str, classLoader, str2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(" >>> invoke nativeLoad method result:");
                        if (str3 == null) {
                            z = true;
                        }
                        sb.append(z);
                        sb.append(" >>> info:");
                        sb.append(str3);
                        C21715519ry.LIZ(StringBuilderCache.release(sb));
                        if (str3 == null) {
                            return true;
                        }
                        throw new UnsatisfiedLinkError(str3);
                    } catch (Throwable th) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(" >>> invoke nativeLoad method error:");
                        sb2.append(Log.getStackTraceString(th));
                        C21715519ry.LIZ(StringBuilderCache.release(sb2));
                        throw th;
                    }
                }
            };
        } else {
            abstractC21715319rw = new AbstractC21715319rw() { // from class: X.19rv
                public Method LIZJ;
                public Method LIZLLL;

                @Override // X.InterfaceC21715419rx
                public final boolean LIZJ(ClassLoader classLoader) {
                    return false;
                }

                @Override // X.AbstractC21715319rw, X.InterfaceC21715419rx
                public final void LIZ(SoLoader.Config config2) {
                    super.LIZ(config2);
                    try {
                        if (SoLoader.getAndroidVersion() < 28) {
                            Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
                            this.LIZJ = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } else {
                            Method declaredMethod2 = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class);
                            this.LIZLLL = declaredMethod2;
                            declaredMethod2.setAccessible(true);
                        }
                    } catch (Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init nativeLoad method error:");
                        sb.append(Log.getStackTraceString(th));
                        C21715519ry.LIZ(StringBuilderCache.release(sb));
                    }
                }

                @Override // X.InterfaceC21715419rx
                public final boolean LIZIZ(String str, ClassLoader classLoader, String str2) {
                    boolean z = false;
                    if (SoLoader.getAndroidVersion() < 28) {
                        Method method = this.LIZJ;
                        if (method == null) {
                            return false;
                        }
                        try {
                            String str3 = (String) method.invoke(null, str, classLoader, str2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append(" >>> invoke nativeLoad method result:");
                            if (str3 == null) {
                                z = true;
                            }
                            sb.append(z);
                            sb.append(" >>> info:");
                            sb.append(str3);
                            C21715519ry.LIZ(StringBuilderCache.release(sb));
                            if (str3 == null) {
                                return true;
                            }
                            throw new UnsatisfiedLinkError(str3);
                        } finally {
                        }
                    }
                    Method method2 = this.LIZLLL;
                    if (method2 == null) {
                        return false;
                    }
                    try {
                        String str4 = (String) method2.invoke(null, str, classLoader);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(" >>> invoke nativeLoad method result:");
                        if (str4 == null) {
                            z = true;
                        }
                        sb2.append(z);
                        sb2.append(" >>> info:");
                        sb2.append(str4);
                        C21715519ry.LIZ(StringBuilderCache.release(sb2));
                        if (str4 == null) {
                            return true;
                        }
                        throw new UnsatisfiedLinkError(str4);
                    } finally {
                    }
                }
            };
        }
        Set<String> pkgAllList = null;
        try {
            abstractC21715319rw.LIZ(config);
            soLoaderImpl = abstractC21715319rw;
        } catch (Throwable unused) {
            soLoaderImpl = null;
        }
        if (soLoaderImpl == null) {
            return false;
        }
        boolean zIsEnableOptNativeToJavaPluginCheck = config.isEnableOptNativeToJavaPluginCheck();
        boolean zIsDebug = config.isDebug();
        PluginActionDispatcher action = config.getAction();
        if (zIsEnableOptNativeToJavaPluginCheck) {
            soAllList = config.getSoAllList();
            pkgAllList = config.getPkgAllList();
        } else {
            soAllList = null;
        }
        nativeInit(zIsDebug, action, soAllList, pkgAllList, config.isEnableOptDeepCheck());
        realRegisterClassLoader(SoLoader.class.getClassLoader(), config.getHostPackageName(), false);
        nativeHook();
        return true;
    }

    public static boolean registerClassLoader(ClassLoader classLoader, String str) {
        return realRegisterClassLoader(classLoader, str, true);
    }

    public static boolean createClassLoaderNamespace(Context context, Object obj) {
        if (!ensureInit()) {
            return false;
        }
        return native_create_classloader_namespace(getAndroidVersion(), getTargetSdkVersion(context), obj, false, getLdLibraryPath(obj));
    }

    public static boolean nativeLoad(String str, ClassLoader classLoader, String str2) {
        InterfaceC21715419rx interfaceC21715419rx = soLoaderImpl;
        if (interfaceC21715419rx != null && interfaceC21715419rx.LIZIZ(str, classLoader, str2)) {
            return true;
        }
        return false;
    }

    public static boolean linkNameSpace(Object obj, Object obj2, List<String> list) {
        String string;
        if (list != null && !list.isEmpty() && obj != null && obj2 != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(Constants.COLON_SEPARATOR);
            }
            int length = sb.length();
            if (length > 0) {
                sb.delete(length - 1, length);
                string = sb.toString();
            } else {
                string = "";
            }
            return native_android_link_namespace(getAndroidVersion(), obj, obj2, string);
        }
        C21715519ry.LIZ("Fail:The LinkNameSpace method parameter verification failed!!!");
        return false;
    }

    public static boolean realRegisterClassLoader(ClassLoader classLoader, String str, boolean z) {
        List<String> soListByPkg;
        if (z && !ensureInit()) {
            return false;
        }
        createAllocatorForClassLoader(classLoader);
        InterfaceC21715419rx interfaceC21715419rx = soLoaderImpl;
        if (interfaceC21715419rx == null || !interfaceC21715419rx.LIZJ(classLoader)) {
            return false;
        }
        Config config = ((AbstractC21715319rw) soLoaderImpl).LIZ;
        String string = null;
        if (config != null && (soListByPkg = config.getSoListByPkg(str)) != null) {
            StringBuilder sb = new StringBuilder();
            for (String str2 : soListByPkg) {
                if (sb.length() > 0) {
                    sb.append(Constants.COLON_SEPARATOR);
                }
                sb.append(str2);
            }
            string = sb.toString();
        }
        if (!native_register_classloader(classLoader, str, string, getLdLibraryPath(classLoader))) {
            return false;
        }
        return true;
    }

    public static void nativeInit(boolean z, Object obj, Set<String> set, Set<String> set2, boolean z2) {
        native_init(z, obj, build(set), build(set2), z2);
    }
}
