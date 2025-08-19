package com.ss.android.ugc.aweme.framework.services;

import X.C212584181b;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.framework.services.plugin.PluginInstaller;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public final class ServiceManager {
    public volatile boolean enableDynamicProxyDefault;
    public final Set<String> legacyServiceSet;
    public final Set<Class<?>> resolvedClasses;

    public static final class Holder {
        public static final ServiceManager INSTANCE = new ServiceManager();
    }

    public static ServiceManager get() {
        return Holder.INSTANCE;
    }

    public ConcurrentHashMap getServiceProviderMap() {
        return DynamicBindServiceManager.classServiceProviderConcurrentHashMap;
    }

    public ServiceManager() {
        this.legacyServiceSet = Collections.synchronizedSet(new HashSet());
        this.enableDynamicProxyDefault = true;
        this.resolvedClasses = Collections.synchronizedSet(new HashSet());
        addLegacyService("okhttp3.OkHttpClient");
        addLegacyService("com.ss.android.ugc.customactivityoncrash_base.ICustomActivityOnCrashService");
        addLegacyService("com.ss.android.ugc.aweme.hotfix.service.IHotfixService");
        addLegacyService("com.bytedance.ies.im.core.api.proxy.IIMCoreProxyService");
        addLegacyService("com.bytedance.ies.bullet.kit.web.IWebKitApi");
        addLegacyService("com.bytedance.ies.bullet.kit.rn.IRnKitApi");
        addLegacyService("com.bytedance.ies.bullet.kit.lynx.ILynxKitApi");
        addLegacyService("com.ss.android.ugc.aweme.web.GeckoXClientManager");
        addLegacyService("com.ss.android.ugc.aweme.sdk.IWalletService");
        addLegacyService("com.ss.android.ugc.aweme.sdk.IIapWalletProxy");
        addLegacyService("com.ss.android.ugc.aweme.live.IAdSupportService");
    }

    public void setDynamicProxyEnableDefault(boolean z) {
        this.enableDynamicProxyDefault = z;
    }

    public void addLegacyService(Set<String> set) {
        this.legacyServiceSet.addAll(set);
    }

    public boolean downgradeComponent(String str) {
        return downgradeComponent(str, false);
    }

    public <T> T getService(Class<T> cls) {
        return (T) getService((Class) cls, false);
    }

    public <T> Set<T> getServices(Class<T> cls) {
        return getServices((Class) cls, false);
    }

    public void markResolved(Class cls) {
        this.resolvedClasses.add(cls);
    }

    public void onPluginInstall(String str) {
        PluginInstaller.INSTANCE.onPluginInstall(str);
    }

    public void addLegacyService(String str) {
        this.legacyServiceSet.add(str);
    }

    public <T> T getServiceForReal(Class<T> cls) {
        return (T) getService((Class) cls, false, this.enableDynamicProxyDefault, true);
    }

    private <T> T getLegacyService(Class<T> cls) {
        if (!this.legacyServiceSet.contains(cls.getName())) {
            return null;
        }
        Iterator it = ConfigLoader.iterator(cls);
        if (!it.hasNext()) {
            return null;
        }
        return (T) it.next();
    }

    public <T> Set<T> getLegacyServices(Class<T> cls) {
        C212584181b c212584181b = (Set<T>) Collections.synchronizedSet(new LinkedHashSet());
        if (!this.legacyServiceSet.contains(cls.getName())) {
            return c212584181b;
        }
        Iterator it = ConfigLoader.iterator(cls);
        while (it.hasNext()) {
            c212584181b.add(it.next());
        }
        return c212584181b;
    }

    public <T> void bindDowngradeImpl(Class<T> cls, ServiceProvider<T> serviceProvider) {
        bindDowngradeImpl(cls, serviceProvider, true);
    }

    public <T> T getService(Class<T> cls, boolean z) {
        return (T) getService(cls, z, this.enableDynamicProxyDefault);
    }

    public <T> Set<T> getServices(Class<T> cls, ServiceTypeFilter serviceTypeFilter) {
        return getServices((Class) cls, false, serviceTypeFilter);
    }

    public <T> Binding bind(Class<T> cls, ServiceProvider<T> serviceProvider) {
        return new Binding(cls, serviceProvider);
    }

    public <T> T getService(Class<T> cls, String str) {
        return (T) getService((Class) cls, str, false);
    }

    public <T> Set<T> getServices(Class<T> cls, String str) {
        return getServices((Class) cls, str, false);
    }

    public boolean downgradeComponent(String str, boolean z) {
        if (!z) {
            Map<String, String> map = DowngradeImplManager.getInstance().componentsMap;
            for (String str2 : map.keySet()) {
                if (this.resolvedClasses.contains(str2) && TextUtils.equals(map.get(str2), str)) {
                    return false;
                }
            }
        }
        DowngradeImplManager.getInstance().downgradeComponent(str);
        return true;
    }

    public <T> Set<T> getServices(Class<T> cls, boolean z) {
        Set<T> staticServiceImplSet;
        Set<T> dynamicServices = DynamicBindServiceManager.getDynamicServices(cls);
        if (dynamicServices != null && !dynamicServices.isEmpty()) {
            if (z && (staticServiceImplSet = StaticServiceImplManager.getInstance().getStaticServiceImplSet(cls)) != null && !staticServiceImplSet.isEmpty()) {
                dynamicServices.addAll(staticServiceImplSet);
            }
            return dynamicServices;
        }
        Set<T> staticServiceImplSet2 = StaticServiceImplManager.getInstance().getStaticServiceImplSet(cls);
        if (staticServiceImplSet2 != null && !staticServiceImplSet2.isEmpty()) {
            return staticServiceImplSet2;
        }
        return getLegacyServices(cls);
    }

    public <T> TypeServiceBinding bind(Class<T> cls, String[] strArr, ServiceProvider<T> serviceProvider) {
        return new TypeServiceBinding(cls, strArr, serviceProvider);
    }

    public <T> TypeServiceBinding bind(Class<T> cls, String str, ServiceProvider<T> serviceProvider) {
        return new TypeServiceBinding(cls, new String[]{str}, serviceProvider);
    }

    public <T> void bindDowngradeImpl(Class<T> cls, ServiceProvider<T> serviceProvider, boolean z) {
        if (z) {
            serviceProvider = new SingletonProvider(serviceProvider);
        }
        DowngradeImplManager.getInstance().bindDowngradeImpl(cls, serviceProvider);
    }

    public <T> T getService(Class<T> cls, String str, boolean z) {
        return (T) getService((Class) cls, str, z, true);
    }

    public <T> Set<T> getServices(Class<T> cls, String str, boolean z) {
        Set<T> staticServiceImplSet;
        Set<T> dynamicServices = DynamicBindServiceManager.getDynamicServices(cls, str);
        if (dynamicServices != null) {
            if (z && (staticServiceImplSet = StaticServiceImplManager.getInstance().getStaticServiceImplSet(cls, str)) != null && !staticServiceImplSet.isEmpty()) {
                dynamicServices.addAll(staticServiceImplSet);
            }
            return dynamicServices;
        }
        return StaticServiceImplManager.getInstance().getStaticServiceImplSet(cls, str);
    }

    public <T> T getService(Class<T> cls, boolean z, boolean z2) {
        return (T) getService((Class) cls, z, z2, false);
    }

    public <T> Set<T> getServices(Class<T> cls, boolean z, ServiceTypeFilter serviceTypeFilter) {
        Set<T> staticServiceImplSet;
        Set<T> dynamicServices = DynamicBindServiceManager.getDynamicServices(cls, serviceTypeFilter);
        if (dynamicServices != null) {
            if (z && (staticServiceImplSet = StaticServiceImplManager.getInstance().getStaticServiceImplSet(cls, serviceTypeFilter)) != null && !staticServiceImplSet.isEmpty()) {
                dynamicServices.addAll(staticServiceImplSet);
            }
            if (dynamicServices.isEmpty()) {
                return null;
            }
            return dynamicServices;
        }
        return StaticServiceImplManager.getInstance().getStaticServiceImplSet(cls, serviceTypeFilter);
    }

    public <T> T getService(Class<T> cls, boolean z, boolean z2, boolean z3) {
        boolean z4;
        T t2;
        if (!z3 && DowngradeImplManager.getInstance().isServiceForceDowngrade(cls)) {
            T t3 = (T) DowngradeImplManager.getInstance().getDowngradeImpl(cls);
            if (t3 != null) {
                return t3;
            }
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z && (t2 = (T) DynamicBindServiceManager.getDynamicService(cls)) != null) {
            markResolved(cls);
            return t2;
        }
        T t4 = (T) StaticServiceImplManager.getInstance().getStaticServiceImpl(cls);
        if (t4 != null) {
            markResolved(cls);
            return t4;
        }
        if (z3) {
            return null;
        }
        T t5 = (T) getLegacyService(cls);
        if (t5 != null) {
            markResolved(cls);
            return t5;
        }
        if (z4 || (t5 = (T) DowngradeImplManager.getInstance().getDowngradeImpl(cls)) == null) {
            if (!z2) {
                return t5;
            }
            new DynamicProxy();
            return (T) DynamicProxy.get(cls);
        }
        return t5;
    }

    public <T> T getService(Class<T> cls, String str, boolean z, boolean z2) {
        boolean z3;
        T t2;
        if (!z2 && DowngradeImplManager.getInstance().isServiceForceDowngrade(cls)) {
            T t3 = (T) DowngradeImplManager.getInstance().getDowngradeImpl(cls);
            if (t3 != null) {
                return t3;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z && (t2 = (T) DynamicBindServiceManager.getDynamicService(cls, str)) != null) {
            return t2;
        }
        Set<T> staticServiceImplSet = StaticServiceImplManager.getInstance().getStaticServiceImplSet(cls, str);
        if (staticServiceImplSet != null && !staticServiceImplSet.isEmpty()) {
            return (T) staticServiceImplSet.toArray()[0];
        }
        if (!z2 && !z3) {
            return (T) DowngradeImplManager.getInstance().getDowngradeImpl(cls);
        }
        return null;
    }
}
