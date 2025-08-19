package com.bytedance.bdp.appbase.context;

import X.AbstractC2295951En8;
import X.C488060IyH;
import android.app.Activity;
import android.app.Application;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class BdpAppContext implements LifecycleOwner {
    public final Application applicationContext;
    public boolean finishing;
    public final BdpAppContextLogger log;
    public final Map<Class<?>, ContextService<?>> mContextServiceImplMap;
    public final HashMap<Class<?>, Object> mContextServiceLockMap;
    public final Object mGenerateContextServiceImplLock;
    public boolean mHasInitServiceMap;
    public final Lazy mLifecycle$delegate;
    public final C488060IyH mLifecycleObserver;
    public final String mUniqueId;
    public final Lazy registeredAppBaseModules$delegate;
    public Long startUpTimeMs;
    public final long createTime = System.currentTimeMillis();
    public final String TAG = "BdpAppContext";

    public abstract IAppInfo getAppInfo();

    public abstract Activity getCurrentActivity();

    public void initServiceMap() {
    }

    public void preloadContext(String preloadId, String enterType, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
    }

    public void setSchemaInfo(SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
    }

    public Application getApplicationContext() {
        return this.applicationContext;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public BdpAppContextLogger getLog() {
        return this.log;
    }

    public Long getStartUpTimeMs() {
        return this.startUpTimeMs;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final String getUniqueId() {
        return this.mUniqueId;
    }

    public void onDestroy() {
        AbstractC2295951En8.onDestroy();
    }

    public List<AppBaseModule> getDependAppBaseModules() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getMLifecycle();
    }

    /* renamed from: getRegisteredAppBaseModules, reason: collision with other method in class */
    public List<AppBaseModule> m371getRegisteredAppBaseModules() {
        return getRegisteredAppBaseModules();
    }

    private final LifecycleRegistry getMLifecycle() {
        return (LifecycleRegistry) this.mLifecycle$delegate.getValue();
    }

    private final CopyOnWriteArrayList<AppBaseModule> getRegisteredAppBaseModules() {
        return (CopyOnWriteArrayList) this.registeredAppBaseModules$delegate.getValue();
    }

    private final String getAllRegisterModuleName() {
        return CollectionsKt___CollectionsKt.joinToString$default(getRegisteredAppBaseModules(), ", ", null, null, 0, null, AFLambdaS364S0000000_11.get$arr$(15), 30, null);
    }

    public void init() {
        Iterator<AppBaseModule> it = getRegisteredAppBaseModules().iterator();
        while (it.hasNext()) {
            it.next().onAttachedToContext(this);
        }
    }

    public final boolean isDestroyed() {
        if (getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED && !this.finishing) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0IyH, androidx.lifecycle.LifecycleObserver] */
    public BdpAppContext() {
        ?? r2 = new ILifecycleObserver() { // from class: X.0IyH
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    this.a.onDestroy();
                }
            }
        };
        this.mLifecycleObserver = r2;
        this.mLifecycle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 243));
        addLifeObserver(r2);
        dispatchLifecycleEvent(Lifecycle.Event.ON_CREATE);
        StringBuilder sb = StringBuilderCache.get();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        String strSubstring = string.substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        this.mUniqueId = strRelease;
        this.log = new BdpAppContextLogger(strRelease);
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        this.applicationContext = hostApplication;
        this.registeredAppBaseModules$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS842S0100000_11(this, 244));
        this.mContextServiceImplMap = new ConcurrentHashMap();
        this.mContextServiceLockMap = new HashMap<>();
        this.mGenerateContextServiceImplLock = new Object();
    }

    public final void preloadService() {
        Class<?> cls;
        ContextService<?> contextServiceCreateContextServiceImpl;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("important_key_log", "preloadService start");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<Class<?>, ContextService<?>> map = this.mContextServiceImplMap;
        Iterator<AppBaseModule> it = getRegisteredAppBaseModules().iterator();
        int i = 0;
        while (it.hasNext()) {
            AbsContextServiceFetcher contextServiceFetcher = it.next().getContextServiceFetcher();
            Iterator<Map.Entry<Class<?>, Class<ContextService<?>>>> it2 = contextServiceFetcher.getAllContextServiceClass().entrySet().iterator();
            while (it2.hasNext()) {
                Class<?> key = it2.next().getKey();
                if ((key instanceof Class) && (cls = key) != null && map.get(cls) == null) {
                    synchronized (getServiceLock(cls)) {
                        if (map.get(cls) == null && (contextServiceCreateContextServiceImpl = contextServiceFetcher.createContextServiceImpl(this, cls)) != null) {
                            map.put(cls, contextServiceCreateContextServiceImpl);
                        }
                    }
                    i++;
                }
            }
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadService finish duration:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append(" count:");
            sb.append(i);
            BdpLogger.d("important_key_log", StringBuilderCache.release(sb));
        }
    }

    public void setStartUpTimeMs(Long l) {
        this.startUpTimeMs = l;
    }

    public final void addLifeObserver(LifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        BdpPool.runOnMainQuickly(new ALambdaS536S0200000_11(this, observer, 31));
    }

    public void finishApp(int i) {
        dispatchLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.finishing = true;
    }

    public final void removeLifeObserver(LifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        BdpPool.runOnMainQuickly(new ALambdaS536S0200000_11(this, observer, 33));
    }

    public final void dispatchLifecycleEvent(Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isDestroyed()) {
            return;
        }
        BdpPool.runOnMainQuickly(new ALambdaS536S0200000_11(this, event, 32));
    }

    public <T extends ContextService<?>> T getService(Class<T> contextServiceClass) {
        Intrinsics.checkNotNullParameter(contextServiceClass, "contextServiceClass");
        if (!this.mHasInitServiceMap) {
            synchronized (this.mGenerateContextServiceImplLock) {
                if (!this.mHasInitServiceMap) {
                    initServiceMap();
                    this.mHasInitServiceMap = true;
                }
            }
        }
        return (T) getServiceFromModuleOpt(contextServiceClass);
    }

    public Object getServiceLock(Class<?> serviceClass) {
        Object obj;
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        synchronized (this.mContextServiceLockMap) {
            obj = this.mContextServiceLockMap.get(serviceClass);
            if (obj == null) {
                obj = new Object();
                this.mContextServiceLockMap.put(serviceClass, obj);
            }
        }
        return obj;
    }

    public void registerAppBaseModule(AppBaseModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        if (!getRegisteredAppBaseModules().contains(module)) {
            getRegisteredAppBaseModules().add(0, module);
            module.onAttachedToContext(this);
        }
    }

    public <T extends AppBaseModule> void unregisterAppBaseModule(Class<T> clazz) {
        AppBaseModule next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator<AppBaseModule> it = getRegisteredAppBaseModules().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getClass(), clazz)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AppBaseModule appBaseModule = next;
        if (appBaseModule != null) {
            getRegisteredAppBaseModules().remove(appBaseModule);
            appBaseModule.onDetachedFromContext(this);
        }
    }

    private final <T extends ContextService<?>> T getServiceFromModuleOpt(Class<T> cls) {
        Map<Class<?>, ContextService<?>> map = this.mContextServiceImplMap;
        T t2 = (T) map.get(cls);
        if (t2 != null) {
            return t2;
        }
        synchronized (getServiceLock(cls)) {
            T t3 = (T) map.get(cls);
            if (t3 != null) {
                Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type T of com.bytedance.bdp.appbase.context.BdpAppContext.getServiceFromModuleOpt");
                return t3;
            }
            Iterator<AppBaseModule> it = getRegisteredAppBaseModules().iterator();
            while (it.hasNext()) {
                T t4 = (T) it.next().getContextServiceFetcher().createContextServiceImpl(this, cls);
                if (t4 != null) {
                    map.put(cls, t4);
                    return t4;
                }
            }
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can not found contextServiceClass:");
            sb.append(cls);
            sb.append(" registeredAppBaseModules: ");
            sb.append(getAllRegisterModuleName());
            BdpLogger.e(str, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can not found contextServiceClass:");
            sb2.append(cls);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
    }

    public final <T1 extends BdpAppContext, T2 extends ContextService<T1>> void registerService(Class<T2> serviceClass, T2 serviceClassImpl) {
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        Intrinsics.checkNotNullParameter(serviceClassImpl, "serviceClassImpl");
        serviceClassImpl.init$bdp_infrastructure_release();
        this.mContextServiceImplMap.put(serviceClass, serviceClassImpl);
    }
}
