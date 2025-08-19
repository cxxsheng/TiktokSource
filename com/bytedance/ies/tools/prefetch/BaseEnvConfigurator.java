package com.bytedance.ies.tools.prefetch;

import X.C02L5;
import X.C02LB;
import X.C02N7;
import X.C02NB;
import X.C617602Mh;
import X.InterfaceC1161400gDf;
import com.bytedance.ies.tools.prefetch.BasePrefetchProcessor;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public abstract class BaseEnvConfigurator<T extends BasePrefetchProcessor> {
    public final String business;
    public int cacheCapacity = 32;
    public Map<String, Function0<Boolean>> conditionMap;
    public IConfigProvider configProvider;
    public boolean debug;
    public WeakReference<Function0<Unit>> initListenerRef;
    public ILocalStorage localStorage;
    public IPrefetchLogger logger;
    public IMonitor monitor;
    public INetworkExecutor networkExecutor;
    public List<? extends C02NB> urlAdapterList;
    public Executor workerExecutor;

    public abstract T create(String str, InterfaceC1161400gDf interfaceC1161400gDf, C02LB c02lb);

    public final int getCacheCapacity() {
        return this.cacheCapacity;
    }

    public final Map<String, Function0<Boolean>> getConditionMap() {
        return this.conditionMap;
    }

    public final IConfigProvider getConfigProvider() {
        return this.configProvider;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final WeakReference<Function0<Unit>> getInitListenerRef() {
        return this.initListenerRef;
    }

    public final ILocalStorage getLocalStorage() {
        return this.localStorage;
    }

    public final IPrefetchLogger getLogger() {
        return this.logger;
    }

    public final IMonitor getMonitor() {
        return this.monitor;
    }

    public final INetworkExecutor getNetworkExecutor() {
        return this.networkExecutor;
    }

    public final List<C02NB> getUrlAdapterList() {
        return this.urlAdapterList;
    }

    public final Executor getWorkerExecutor() {
        return this.workerExecutor;
    }

    public final T apply() {
        IConfigProvider iConfigProvider = this.configProvider;
        if (iConfigProvider != null) {
            INetworkExecutor iNetworkExecutor = this.networkExecutor;
            if (iNetworkExecutor != null) {
                Executor executor = this.workerExecutor;
                if (executor != null) {
                    IPrefetchLogger iPrefetchLogger = this.logger;
                    if (iPrefetchLogger != null) {
                        C617602Mh.LIZ = iPrefetchLogger;
                    }
                    C02L5 c02l5 = new C02L5(executor, iConfigProvider, this.monitor);
                    ProcessManager processManager = new ProcessManager(this.localStorage, iNetworkExecutor, executor, this.cacheCapacity);
                    T t2 = (T) create(this.business, new PrefetchHandler(processManager, c02l5, this.monitor, this.conditionMap, this.urlAdapterList, this.initListenerRef), c02l5);
                    if (this.debug) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.business);
                        sb.append("@");
                        sb.append(t2.hashCode());
                        String strRelease = StringBuilderCache.release(sb);
                        c02l5.LIZLLL = strRelease;
                        c02l5.LIZJ = true;
                        PrefetchDebugTool prefetchDebugTool = PrefetchDebugTool.LIZLLL;
                        C02N7<String, PrefetchProcess> c02n7 = processManager.LIZ;
                        prefetchDebugTool.getClass();
                        Lazy lazy = PrefetchDebugTool.LIZJ;
                        KProperty[] kPropertyArr = PrefetchDebugTool.LIZ;
                        ((ConcurrentHashMap) lazy.getValue()).put(strRelease, c02n7);
                    }
                    return t2;
                }
                "workerExecutor must be provided.".toString();
                throw new IllegalStateException("workerExecutor must be provided.");
            }
            "networkExecutor must be provided.".toString();
            throw new IllegalStateException("networkExecutor must be provided.");
        }
        "configProvider must be provided.".toString();
        throw new IllegalStateException("configProvider must be provided.");
    }

    public final BaseEnvConfigurator<T> setCacheCapacity(int i) {
        this.cacheCapacity = i;
        return this;
    }

    public final void setConditionMap(Map<String, Function0<Boolean>> map) {
        this.conditionMap = map;
    }

    /* renamed from: setConfigProvider, reason: collision with other method in class */
    public final void m420setConfigProvider(IConfigProvider iConfigProvider) {
        this.configProvider = iConfigProvider;
    }

    public final BaseEnvConfigurator<T> setDebug(boolean z) {
        this.debug = z;
        return this;
    }

    public final void setInitListenerRef(WeakReference<Function0<Unit>> weakReference) {
        this.initListenerRef = weakReference;
    }

    /* renamed from: setLocalStorage, reason: collision with other method in class */
    public final void m422setLocalStorage(ILocalStorage iLocalStorage) {
        this.localStorage = iLocalStorage;
    }

    /* renamed from: setLogger, reason: collision with other method in class */
    public final void m423setLogger(IPrefetchLogger iPrefetchLogger) {
        this.logger = iPrefetchLogger;
    }

    /* renamed from: setMonitor, reason: collision with other method in class */
    public final void m424setMonitor(IMonitor iMonitor) {
        this.monitor = iMonitor;
    }

    /* renamed from: setNetworkExecutor, reason: collision with other method in class */
    public final void m425setNetworkExecutor(INetworkExecutor iNetworkExecutor) {
        this.networkExecutor = iNetworkExecutor;
    }

    /* renamed from: setUrlAdapterList, reason: collision with other method in class */
    public final void m426setUrlAdapterList(List<? extends C02NB> list) {
        this.urlAdapterList = list;
    }

    /* renamed from: setWorkerExecutor, reason: collision with other method in class */
    public final void m427setWorkerExecutor(Executor executor) {
        this.workerExecutor = executor;
    }

    /* renamed from: setCacheCapacity, reason: collision with other method in class */
    public final void m419setCacheCapacity(int i) {
        this.cacheCapacity = i;
    }

    public final BaseEnvConfigurator<T> setConfigProvider(IConfigProvider iConfigProvider) {
        this.configProvider = iConfigProvider;
        return this;
    }

    /* renamed from: setDebug, reason: collision with other method in class */
    public final void m421setDebug(boolean z) {
        this.debug = z;
    }

    public final BaseEnvConfigurator<T> setLocalStorage(ILocalStorage iLocalStorage) {
        this.localStorage = iLocalStorage;
        return this;
    }

    public final BaseEnvConfigurator<T> setLogger(IPrefetchLogger iPrefetchLogger) {
        this.logger = iPrefetchLogger;
        return this;
    }

    public final BaseEnvConfigurator<T> setMonitor(IMonitor iMonitor) {
        this.monitor = iMonitor;
        return this;
    }

    public final BaseEnvConfigurator<T> setNetworkExecutor(INetworkExecutor iNetworkExecutor) {
        this.networkExecutor = iNetworkExecutor;
        return this;
    }

    public final BaseEnvConfigurator<T> setUrlAdapterList(List<? extends C02NB> list) {
        this.urlAdapterList = list;
        return this;
    }

    public final BaseEnvConfigurator<T> setWeakInitListener(Function0<Unit> function0) {
        this.initListenerRef = new WeakReference<>(function0);
        return this;
    }

    public final BaseEnvConfigurator<T> setWorkerExecutor(Executor executor) {
        this.workerExecutor = executor;
        return this;
    }

    public BaseEnvConfigurator(String str) {
        this.business = str;
    }

    public final BaseEnvConfigurator<T> registerCondition(String str, Function0<Boolean> function0) {
        Map<String, Function0<Boolean>> map = this.conditionMap;
        if (map == null) {
            this.conditionMap = new LinkedHashMap();
            return this;
        }
        map.put(str, function0);
        return this;
    }
}
