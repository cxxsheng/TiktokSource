package com.bytedance.sdk.bridge;

import X.C1517700pUL;
import X.C1517730pUO;
import X.C1517740pUP;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.sdk.bridge.AbsBridgeLifeCycleModule;
import com.bytedance.sdk.bridge.BridgeConfig;
import com.bytedance.sdk.bridge.BridgeMethodInfo;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.SubscriberInfo;
import com.bytedance.sdk.bridge.api.BridgeService;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BridgeManager {
    public static BridgeConfig bridgeConfig;
    public static BridgeService bridgeService;
    public static final BridgeManager INSTANCE = new BridgeManager();
    public static final String DEFAULT_SCHEMA = "nativeapp";
    public static final boolean DEFAULT_IGNORE_NAMESPACE = true;

    public final BridgeConfig getBridgeConfig() {
        return bridgeConfig;
    }

    static {
        BridgeConfig bridgeConfigBuild;
        BridgeService bridgeService2 = (BridgeService) ServiceManager.getService(BridgeService.class);
        bridgeService = bridgeService2;
        if (bridgeService2 == null || (bridgeConfigBuild = bridgeService2.initBridgeConfig()) == null) {
            BridgeConfig.Builder builder = new BridgeConfig.Builder();
            Boolean bool = Boolean.FALSE;
            builder.isDebug(bool);
            builder.setSchema("nativeapp");
            builder.setIgnoreNameSpace(true);
            builder.jsCallSuccessCostEnable(bool);
            builder.isCompatiblePreLoadWebview(bool);
            bridgeConfigBuild = builder.build();
            Intrinsics.checkExpressionValueIsNotNull(bridgeConfigBuild, "BridgeConfig.Builder()\n …                 .build()");
        }
        bridgeConfig = bridgeConfigBuild;
    }

    public final void setBridgeConfig(BridgeConfig bridgeConfig2) {
        bridgeConfig = bridgeConfig2;
    }

    @Deprecated(message = "Please init by 'implements BridgeService'.")
    public final void config(BridgeConfig bridgeConfig2) {
        BridgeService bridgeService2 = bridgeService;
        if (bridgeService2 == null || bridgeService2.initBridgeConfig() == null) {
            bridgeConfig = bridgeConfig2;
        }
    }

    public final void registerGlobalBridge(Object obj) {
        C1517700pUL.LIZJ.add(new C1517740pUP(obj, null, 2));
    }

    public final void registerBridgeWithLifeCycle(final Object obj, final Lifecycle lifecycle) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<C1517730pUO>> concurrentHashMap = C1517700pUL.LIZ;
        lifecycle.addObserver(new ByteXGenericLifecycleObserver(obj, lifecycle) { // from class: X.0pUN
            public final Object a;
            public final Lifecycle b;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                onAny();
                if (event == Lifecycle.Event.ON_START) {
                    onStart();
                    return;
                }
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                    return;
                }
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestory$bridge_release();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
            public final void onAny() {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onAny();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onStart();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onStop();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestory$bridge_release() {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onDestroy();
                }
                ConcurrentHashMap<String, CopyOnWriteArrayList<C1517730pUO>> concurrentHashMap2 = C1517700pUL.LIZ;
                Object obj3 = this.a;
                Lifecycle lifecycle2 = this.b;
                SubscriberInfo subscriberInfoLIZIZ = C1512260pLZ.LIZIZ(obj3.getClass());
                if (subscriberInfoLIZIZ != null) {
                    for (BridgeMethodInfo methodInfo : subscriberInfoLIZIZ.getMethodInfos()) {
                        Intrinsics.checkExpressionValueIsNotNull(methodInfo, "methodInfo");
                        String bridgeMethodName = methodInfo.getBridgeMethodName();
                        CopyOnWriteArrayList<C1517730pUO> copyOnWriteArrayList = C1517700pUL.LIZ.get(bridgeMethodName);
                        if (copyOnWriteArrayList != null) {
                            synchronized (copyOnWriteArrayList) {
                                Iterator<C1517730pUO> it = copyOnWriteArrayList.iterator();
                                while (it.hasNext()) {
                                    C1517730pUO next = it.next();
                                    if (Intrinsics.areEqual(next.LIZLLL, lifecycle2)) {
                                        copyOnWriteArrayList.remove(next);
                                        Logger logger = Logger.INSTANCE;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("unregister  ");
                                        sb.append(lifecycle2);
                                        sb.append(" -- ");
                                        sb.append(bridgeMethodName);
                                        logger.d("BridgeRegistry", StringBuilderCache.release(sb));
                                    }
                                }
                            }
                        }
                    }
                }
                CopyOnWriteArrayList<C1517740pUP> copyOnWriteArrayList2 = C1517700pUL.LIZJ;
                synchronized (copyOnWriteArrayList2) {
                    Iterator<C1517740pUP> it2 = copyOnWriteArrayList2.iterator();
                    Intrinsics.checkExpressionValueIsNotNull(it2, "commonBridgeModuleContainer.iterator()");
                    while (it2.hasNext()) {
                        C1517740pUP next2 = it2.next();
                        if (Intrinsics.areEqual(obj3, next2.LIZ)) {
                            C1517700pUL.LIZJ.remove(next2);
                        }
                    }
                }
                if (obj3 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj3).onUnRegistered();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onPause();
                }
                ConcurrentHashMap<String, CopyOnWriteArrayList<C1517730pUO>> concurrentHashMap2 = C1517700pUL.LIZ;
                Object obj3 = this.a;
                Lifecycle lifecycle2 = this.b;
                Logger logger = Logger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" disableBridgeMethods ");
                sb.append(obj3.getClass().getSimpleName());
                logger.d("BridgeRegistry", StringBuilderCache.release(sb));
                SubscriberInfo subscriberInfoLIZIZ = C1512260pLZ.LIZIZ(obj3.getClass());
                if (subscriberInfoLIZIZ != null) {
                    for (BridgeMethodInfo methodInfo : subscriberInfoLIZIZ.getMethodInfos()) {
                        Intrinsics.checkExpressionValueIsNotNull(methodInfo, "methodInfo");
                        String bridgeMethodName = methodInfo.getBridgeMethodName();
                        C1517730pUO c1517730pUOLIZIZ = C1517700pUL.LIZIZ(C1517700pUL.LIZ.get(bridgeMethodName), lifecycle2);
                        if (c1517730pUOLIZIZ != null) {
                            c1517730pUOLIZIZ.LIZJ = false;
                        }
                        Logger logger2 = Logger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" disable  ");
                        sb2.append(bridgeMethodName);
                        sb2.append('\n');
                        logger2.d("BridgeRegistry", StringBuilderCache.release(sb2));
                    }
                }
                if (obj3 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj3).onUnActive();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onResume();
                }
                ConcurrentHashMap<String, CopyOnWriteArrayList<C1517730pUO>> concurrentHashMap2 = C1517700pUL.LIZ;
                Object obj3 = this.a;
                Lifecycle lifecycle2 = this.b;
                Logger logger = Logger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" enableBridgeMethods ");
                sb.append(obj3.getClass().getSimpleName());
                logger.d("BridgeRegistry", StringBuilderCache.release(sb));
                SubscriberInfo subscriberInfoLIZIZ = C1512260pLZ.LIZIZ(obj3.getClass());
                if (subscriberInfoLIZIZ != null) {
                    for (BridgeMethodInfo methodInfo : subscriberInfoLIZIZ.getMethodInfos()) {
                        Intrinsics.checkExpressionValueIsNotNull(methodInfo, "methodInfo");
                        String bridgeMethodName = methodInfo.getBridgeMethodName();
                        C1517730pUO c1517730pUOLIZIZ = C1517700pUL.LIZIZ(C1517700pUL.LIZ.get(bridgeMethodName), lifecycle2);
                        if (c1517730pUOLIZIZ != null) {
                            c1517730pUOLIZIZ.LIZJ = true;
                        }
                        Logger logger2 = Logger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" enable  ");
                        sb2.append(bridgeMethodName);
                        sb2.append('\n');
                        logger2.d("BridgeRegistry", StringBuilderCache.release(sb2));
                    }
                }
                if (obj3 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj3).onActive();
                }
            }

            {
                this.a = obj;
                this.b = lifecycle;
            }
        });
        C1517700pUL.LIZJ.add(new C1517740pUP(obj, lifecycle, 2));
        if (obj instanceof AbsBridgeLifeCycleModule) {
            ((AbsBridgeLifeCycleModule) obj).onRegistered();
        }
    }

    @Deprecated(message = "取消event鉴权")
    public final void registerEvent(String str, String str2) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<C1517730pUO>> concurrentHashMap = C1517700pUL.LIZ;
        C1517700pUL.LIZIZ.put(str, new BridgeMethodInfo(null, str, str2, "ASYNC", null));
    }
}
