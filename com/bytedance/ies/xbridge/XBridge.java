package com.bytedance.ies.xbridge;

import O.O;
import X.C1499270p0c;
import X.C1505320pAN;
import X.C1505330pAO;
import X.C1506580pCP;
import X.C1507890pEW;
import X.C795802wz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XBridge {
    public static final XBridge INSTANCE = new XBridge();
    public static final Map<Class<XBridgePlatform>, XBridgePlatform> platformMap = new LinkedHashMap();
    public static final ConcurrentHashMap<String, C1505330pAO> registryMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1505320pAN> idlRegistryMap = new ConcurrentHashMap<>();

    public final void registerIDLMethod(Class<? extends IDLXBridgeMethod> cls) {
        registerIDLMethod(cls, XBridgePlatformType.ALL, "DEFAULT");
    }

    public final void registerMethod(Class<? extends XBridgeMethod> cls) {
        registerMethod(cls, XBridgePlatformType.ALL, "DEFAULT");
    }

    @JvmStatic
    public static final Map<String, Class<? extends IDLXBridgeMethod>> getIDLMethodList(XBridgePlatformType platformType) {
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        return getIDLMethodList(platformType, "DEFAULT");
    }

    public final void registerRegistry(C1505320pAN registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ConcurrentHashMap<String, C1505320pAN> concurrentHashMap = idlRegistryMap;
        if (concurrentHashMap.get(registry.LIZ) == null) {
            concurrentHashMap.put(registry.LIZ, registry);
        }
    }

    public final <T extends XBridgePlatform> T getPlatform(Class<T> clazz) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Map<Class<XBridgePlatform>, XBridgePlatform> map = platformMap;
        T t2 = (T) map.get(clazz);
        if (t2 == null) {
            try {
                T tmp = clazz.newInstance();
                Intrinsics.checkNotNullExpressionValue(tmp, "tmp");
                map.put(clazz, tmp);
                return tmp;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xb.xbr8", "getPlatform", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return t2;
    }

    public final void registerRegistry(C1505330pAO registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ConcurrentHashMap<String, C1505330pAO> concurrentHashMap = registryMap;
        if (concurrentHashMap.get(registry.LIZ) == null) {
            concurrentHashMap.put(registry.LIZ, registry);
        }
    }

    public final void registerIDLMethod(Class<? extends IDLXBridgeMethod> cls, XBridgePlatformType scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        registerIDLMethod(cls, scope, "DEFAULT");
    }

    public final void registerMethod(Class<? extends XBridgeMethod> cls, XBridgePlatformType scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        registerMethod(cls, scope, "DEFAULT");
    }

    @JvmStatic
    public static final Class<? extends IDLXBridgeMethod> findIDLMethodClass(XBridgePlatformType platformType, String name) {
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        Intrinsics.checkNotNullParameter(name, "name");
        return findIDLMethodClass(platformType, name, "DEFAULT");
    }

    @JvmStatic
    public static final Class<? extends XBridgeMethod> findMethodClass(XBridgePlatformType platformType, String name) {
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        Intrinsics.checkNotNullParameter(name, "name");
        return findMethodClass(platformType, name, "DEFAULT");
    }

    @JvmStatic
    public static final Map<String, Class<? extends IDLXBridgeMethod>> getIDLMethodList(XBridgePlatformType platformType, String namespace) {
        C1505320pAN c1505320pAN;
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        ConcurrentHashMap<String, C1505320pAN> concurrentHashMap = idlRegistryMap;
        if (concurrentHashMap.get(namespace) == null || (c1505320pAN = concurrentHashMap.get(namespace)) == null || platformType == XBridgePlatformType.NONE) {
            return null;
        }
        return (Map) ((LinkedHashMap) c1505320pAN.LIZIZ).get(platformType);
    }

    public final Map<String, Class<? extends XBridgeMethod>> getMethodList(XBridgePlatformType platformType, String namespace) {
        C1505330pAO c1505330pAO;
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        ConcurrentHashMap<String, C1505330pAO> concurrentHashMap = registryMap;
        if (concurrentHashMap.get(namespace) == null || (c1505330pAO = concurrentHashMap.get(namespace)) == null || platformType == XBridgePlatformType.NONE) {
            return null;
        }
        return (Map) ((LinkedHashMap) c1505330pAO.LIZIZ).get(platformType);
    }

    public final Map<String, Class<? extends XBridgeMethod>> getStandardMethodList(XBridgePlatformType platformType, String namespace) {
        Map map;
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        ConcurrentHashMap<String, C1505330pAO> concurrentHashMap = registryMap;
        LinkedHashMap linkedHashMap = null;
        if (concurrentHashMap.get(namespace) == null) {
            return null;
        }
        C1505330pAO c1505330pAO = concurrentHashMap.get(namespace);
        if (c1505330pAO != null && platformType != XBridgePlatformType.NONE && (map = (Map) ((LinkedHashMap) c1505330pAO.LIZIZ).get(platformType)) != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (C1506580pCP.LIZ.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final Class<? extends IDLXBridgeMethod> findIDLMethodClass(XBridgePlatformType platformType, String name, String namespace) {
        C1505320pAN c1505320pAN;
        ConcurrentHashMap concurrentHashMap;
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        ConcurrentHashMap<String, C1505320pAN> concurrentHashMap2 = idlRegistryMap;
        if (concurrentHashMap2.get(namespace) == null || (c1505320pAN = concurrentHashMap2.get(namespace)) == null || platformType == XBridgePlatformType.NONE || (concurrentHashMap = (ConcurrentHashMap) ((LinkedHashMap) c1505320pAN.LIZIZ).get(platformType)) == null) {
            return null;
        }
        return (Class) concurrentHashMap.get(name);
    }

    @JvmStatic
    public static final Class<? extends XBridgeMethod> findMethodClass(XBridgePlatformType platformType, String name, String namespace) {
        C1505330pAO c1505330pAO;
        ConcurrentHashMap concurrentHashMap;
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        ConcurrentHashMap<String, C1505330pAO> concurrentHashMap2 = registryMap;
        if (concurrentHashMap2.get(namespace) == null || (c1505330pAO = concurrentHashMap2.get(namespace)) == null || platformType == XBridgePlatformType.NONE || (concurrentHashMap = (ConcurrentHashMap) ((LinkedHashMap) c1505330pAO.LIZIZ).get(platformType)) == null) {
            return null;
        }
        return (Class) concurrentHashMap.get(name);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void registerIDLMethod(Class<? extends IDLXBridgeMethod> cls, XBridgePlatformType scope, String namespace) {
        List listListOf;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        if (cls != null) {
            ConcurrentHashMap<String, C1505320pAN> concurrentHashMap = idlRegistryMap;
            if (concurrentHashMap.get(namespace) == null) {
                concurrentHashMap.put(namespace, new C1505320pAN());
            }
            C1505320pAN c1505320pAN = concurrentHashMap.get(namespace);
            if (c1505320pAN != null) {
                XBridgePlatformType xBridgePlatformType = XBridgePlatformType.ALL;
                if (scope == xBridgePlatformType) {
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new XBridgePlatformType[]{xBridgePlatformType, XBridgePlatformType.WEB, XBridgePlatformType.LYNX, XBridgePlatformType.RN});
                } else {
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(scope);
                }
                for (Object obj : listListOf) {
                    ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) ((LinkedHashMap) c1505320pAN.LIZIZ).get(obj);
                    if (concurrentHashMap2 == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }
                    String strLIZ = C1507890pEW.LIZ(cls);
                    if (strLIZ.length() > 0) {
                        concurrentHashMap2.put(strLIZ, cls);
                        c1505320pAN.LIZIZ.put(obj, concurrentHashMap2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void registerMethod(Class<? extends XBridgeMethod> cls, XBridgePlatformType scope, String namespace) {
        List listListOf;
        String str;
        Map<Class<? extends XBridgeMethod>, String> map;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        if (cls != null) {
            ConcurrentHashMap<String, C1505330pAO> concurrentHashMap = registryMap;
            if (concurrentHashMap.get(namespace) == null) {
                concurrentHashMap.put(namespace, new C1505330pAO());
            }
            C1505330pAO c1505330pAO = concurrentHashMap.get(namespace);
            if (c1505330pAO != null) {
                XBridgePlatformType xBridgePlatformType = XBridgePlatformType.ALL;
                if (scope == xBridgePlatformType) {
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new XBridgePlatformType[]{xBridgePlatformType, XBridgePlatformType.WEB, XBridgePlatformType.LYNX, XBridgePlatformType.RN});
                } else {
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(scope);
                }
                for (Object obj : listListOf) {
                    ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) ((LinkedHashMap) c1505330pAO.LIZIZ).get(obj);
                    if (concurrentHashMap2 == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }
                    try {
                        map = C795802wz.LIZ;
                        str = (String) ((LinkedHashMap) map).get(cls);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xb.XBridgeRegistryCache", "fin", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (str == null) {
                        map.put(cls, cls.newInstance().getName());
                        str = (String) ((LinkedHashMap) map).get(cls);
                        C1499270p0c.LIZIZ(O.C("Register local bridge named :", str));
                        if (str == null) {
                            str = "";
                        }
                    }
                    if (str.length() > 0) {
                        concurrentHashMap2.put(str, cls);
                        c1505330pAO.LIZIZ.put(obj, concurrentHashMap2);
                    }
                }
            }
        }
    }
}
