package com.bytedance.ies.xbridge.platform.bullet.utils;

import X.C1504690p9M;
import X.C1504860p9d;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IPlatformDataProcessor;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XBridgeBulletStarter {
    public static final XBridgeBulletStarter INSTANCE = new XBridgeBulletStarter();

    @JvmStatic
    public static final List<IGenericBridgeMethod> registerXBridgeIDLModuleDynamicBridge(XContextProviderFactory providerFactory, ContextProviderFactory bulletProviderFactory, String namespace) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bulletProviderFactory, "bulletProviderFactory");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Map<String, Class<? extends IDLXBridgeMethod>> iDLMethodList = XBridge.getIDLMethodList(XBridgePlatformType.ALL, namespace);
        if (iDLMethodList != null) {
            ArrayList arrayList = new ArrayList(iDLMethodList.size());
            Iterator<Map.Entry<String, Class<? extends IDLXBridgeMethod>>> it = iDLMethodList.entrySet().iterator();
            while (it.hasNext()) {
                IDLXBridgeMethod bridgeMethod = it.next().getValue().newInstance();
                Intrinsics.checkNotNullExpressionValue(bridgeMethod, "bridgeMethod");
                List processors = CollectionsKt__CollectionsKt.emptyList();
                Intrinsics.checkNotNullParameter(processors, "processors");
                arrayList.add(new C1504690p9M(bridgeMethod, bulletProviderFactory, providerFactory));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @JvmStatic
    public static final List<IBridgeMethod> registerXBridgeModuleDynamicBridge(XContextProviderFactory providerFactory, ContextProviderFactory bulletProviderFactory, String namespace) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bulletProviderFactory, "bulletProviderFactory");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Map<String, Class<? extends XBridgeMethod>> methodList = XBridge.INSTANCE.getMethodList(XBridgePlatformType.ALL, namespace);
        if (methodList != null) {
            ArrayList arrayList = new ArrayList(methodList.size());
            Iterator<Map.Entry<String, Class<? extends XBridgeMethod>>> it = methodList.entrySet().iterator();
            while (it.hasNext()) {
                XBridgeMethod bridgeMethod = it.next().getValue().newInstance();
                Intrinsics.checkNotNullExpressionValue(bridgeMethod, "bridgeMethod");
                arrayList.add(C1504860p9d.LIZ(bridgeMethod, providerFactory, bulletProviderFactory, null, true, 8));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @JvmStatic
    public static final List<IGenericBridgeMethod> registerXBridgeIDLModuleBridge(XContextProviderFactory providerFactory, ContextProviderFactory bulletProviderFactory, List<? extends IPlatformDataProcessor> processors, String namespace) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bulletProviderFactory, "bulletProviderFactory");
        Intrinsics.checkNotNullParameter(processors, "processors");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Map<String, Class<? extends IDLXBridgeMethod>> iDLMethodList = XBridge.getIDLMethodList(XBridgePlatformType.ALL, namespace);
        if (iDLMethodList != null) {
            ArrayList arrayList = new ArrayList(iDLMethodList.size());
            Iterator<Map.Entry<String, Class<? extends IDLXBridgeMethod>>> it = iDLMethodList.entrySet().iterator();
            while (it.hasNext()) {
                IDLXBridgeMethod bridgeMethod = it.next().getValue().newInstance();
                Intrinsics.checkNotNullExpressionValue(bridgeMethod, "bridgeMethod");
                arrayList.add(new C1504690p9M(bridgeMethod, bulletProviderFactory, providerFactory));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @JvmStatic
    public static final List<IBridgeMethod> registerXBridgeModuleBridge(XContextProviderFactory providerFactory, ContextProviderFactory bulletProviderFactory, List<? extends IPlatformDataProcessor> processors, String namespace) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bulletProviderFactory, "bulletProviderFactory");
        Intrinsics.checkNotNullParameter(processors, "processors");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Map<String, Class<? extends XBridgeMethod>> methodList = XBridge.INSTANCE.getMethodList(XBridgePlatformType.ALL, namespace);
        if (methodList != null) {
            ArrayList arrayList = new ArrayList(methodList.size());
            Iterator<Map.Entry<String, Class<? extends XBridgeMethod>>> it = methodList.entrySet().iterator();
            while (it.hasNext()) {
                XBridgeMethod bridgeMethod = it.next().getValue().newInstance();
                Intrinsics.checkNotNullExpressionValue(bridgeMethod, "bridgeMethod");
                arrayList.add(C1504860p9d.LIZ(bridgeMethod, providerFactory, bulletProviderFactory, processors, false, 16));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
