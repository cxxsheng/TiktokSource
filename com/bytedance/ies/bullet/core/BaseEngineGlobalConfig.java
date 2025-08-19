package com.bytedance.ies.bullet.core;

import X.C1170090gRg;
import X.C1224980hsD;
import X.C1509930pHo;
import X.InterfaceC1506070pBa;
import X.InterfaceC1506120pBf;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BaseEngineGlobalConfig implements IEngineGlobalConfig {
    public InterfaceC1506120pBf bridgeRegistry;
    public BulletContext bulletContext;
    public Map<String, Object> globalProps = new LinkedHashMap();
    public List<IBulletLoadLifeCycle> bulletLifeCycleListenerList = new ArrayList();

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public InterfaceC1506120pBf getBridgeRegistry() {
        return this.bridgeRegistry;
    }

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public BulletContext getBulletContext() {
        return this.bulletContext;
    }

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public List<IBulletLoadLifeCycle> getBulletLifeCycleListenerList() {
        return this.bulletLifeCycleListenerList;
    }

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public Map<String, Object> getGlobalProps() {
        return this.globalProps;
    }

    public final String getDefaultBid() {
        String bid;
        BulletContext bulletContext = getBulletContext();
        if (bulletContext == null || (bid = bulletContext.getBid()) == null) {
            return "default_bid";
        }
        return bid;
    }

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public void reset() {
        getGlobalProps().clear();
        getBulletLifeCycleListenerList().clear();
        InterfaceC1506120pBf bridgeRegistry = getBridgeRegistry();
        if (bridgeRegistry != null) {
            bridgeRegistry.release();
        }
        setBridgeRegistry(null);
    }

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public void updateGlobalProps() {
        String sessionId;
        Map<? extends String, ? extends Object> linkedHashMap;
        C1224980hsD uriIdentifier;
        String strLIZIZ;
        AbsBulletMonitorCallback monitorCallback;
        if (!getGlobalProps().isEmpty()) {
            getGlobalProps().clear();
        }
        Map<String, Object> globalProps = getGlobalProps();
        globalProps.put("bullet_version", "9.2.0");
        globalProps.put("bulletVersion", "9.2.0");
        BulletContext bulletContext = getBulletContext();
        String str = "";
        if (bulletContext == null || (sessionId = bulletContext.getSessionId()) == null) {
            sessionId = "";
        }
        globalProps.put("containerID", sessionId);
        BulletContext bulletContext2 = getBulletContext();
        if (bulletContext2 == null || (monitorCallback = bulletContext2.getMonitorCallback()) == null || (linkedHashMap = monitorCallback.LIZ()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        globalProps.putAll(linkedHashMap);
        BulletContext bulletContext3 = getBulletContext();
        if (bulletContext3 != null && (uriIdentifier = bulletContext3.getUriIdentifier()) != null && (strLIZIZ = uriIdentifier.LIZIZ()) != null) {
            str = strLIZIZ;
        }
        globalProps.put("resolvedUrl", str);
        globalProps.put("isPreInstallApp", Integer.valueOf(AnnieXRuntime.LIZ().LJIIIIZZ() ? 1 : 0));
    }

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public void setBridgeRegistry(InterfaceC1506120pBf interfaceC1506120pBf) {
        this.bridgeRegistry = interfaceC1506120pBf;
    }

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public void setBulletContext(BulletContext bulletContext) {
        this.bulletContext = bulletContext;
    }

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public void setBulletLifeCycleListenerList(List<IBulletLoadLifeCycle> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bulletLifeCycleListenerList = list;
    }

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public void setGlobalProps(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.globalProps = map;
    }

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public void config(BulletContext bulletContext, List<String> packageNames) {
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        setBulletContext(bulletContext);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.bytedance.ies.bullet.core.BaseEngineGlobalConfig$createOrMergeBridgeRegistry$1] */
    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public void createOrMergeBridgeRegistry(final IBridgeService bridgeService, boolean z) {
        String sessionId;
        Intrinsics.checkNotNullParameter(bridgeService, "bridgeService");
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(sessionId);
        BulletContext bulletContext2 = getBulletContext();
        List<InterfaceC1506070pBa> listCreateBridgeScopeProviders = bridgeService.createBridgeScopeProviders(contextProviderFactoryLIZ);
        ?? r5 = new Function1<ContextProviderFactory, List<? extends IGenericBridgeMethod>>() { // from class: com.bytedance.ies.bullet.core.BaseEngineGlobalConfig.createOrMergeBridgeRegistry.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<? extends IGenericBridgeMethod> invoke(ContextProviderFactory contextProviderFactory) {
                ContextProviderFactory _contextProviderFactory = contextProviderFactory;
                Intrinsics.checkNotNullParameter(_contextProviderFactory, "_contextProviderFactory");
                ArrayList arrayList = new ArrayList();
                IBridgeService iBridgeService = bridgeService;
                arrayList.addAll(iBridgeService.createBridges(_contextProviderFactory));
                try {
                    arrayList.addAll(iBridgeService.createIDLBridges(_contextProviderFactory));
                    return arrayList;
                } catch (AbstractMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.BaseEngineGlobalConfig$createOrMergeBridgeRegistry$1", "inv1", "java/lang/AbstractMethodError", ProfileManager.VERSION);
                    return arrayList;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.BaseEngineGlobalConfig$createOrMergeBridgeRegistry$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    return arrayList;
                }
            }
        };
        try {
            bridgeService.createBridgeRegistryTransformerProvider(contextProviderFactoryLIZ);
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.bas150", "cormerbrreg4", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
        BridgeRegistry bridgeRegistry = new BridgeRegistry(bulletContext2, listCreateBridgeScopeProviders, r5, contextProviderFactoryLIZ);
        if (getBridgeRegistry() == null) {
            setBridgeRegistry(bridgeRegistry);
            return;
        }
        InterfaceC1506120pBf bridgeRegistry2 = getBridgeRegistry();
        if (bridgeRegistry2 == null) {
            return;
        }
        bridgeRegistry2.ML(bridgeRegistry, z);
    }

    @Override // com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public void updateBridgeRegister(boolean z, KitType kitType) {
        BulletContext bulletContext;
        BulletSchemeContext schemeContext;
        List<String> list;
        String bid;
        IBulletService iBulletService;
        BulletContext bulletContext2;
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        int i = C1170090gRg.LIZ[kitType.ordinal()];
        boolean z2 = false;
        if (i == 1 ? !((bulletContext = getBulletContext()) == null || !BulletContextKt.LIZJ(bulletContext)) : !(i != 2 || (bulletContext2 = getBulletContext()) == null || !BulletContextKt.useWebXBridge3(bulletContext2))) {
            z2 = true;
        }
        if (z2) {
            IBridgeService iBridgeService = (IBridgeService) ServiceCenter.Companion.instance().get("default_bid", IBridgeService.class);
            if (iBridgeService != null) {
                iBridgeService.initialize();
                return;
            }
            return;
        }
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        IBridgeService iBridgeService2 = (IBridgeService) companion.instance().get("default_bid", IBridgeService.class);
        ArrayList arrayList = new ArrayList();
        BulletContext bulletContext3 = getBulletContext();
        if (bulletContext3 != null && (bid = bulletContext3.getBid()) != null && (true ^ Intrinsics.areEqual(bid, "default_bid")) && (iBulletService = companion.instance().get(bid, IBridgeService.class)) != null) {
            arrayList.add(iBulletService);
        }
        BulletContext bulletContext4 = getBulletContext();
        if (bulletContext4 != null && (schemeContext = bulletContext4.getSchemeContext()) != null && (list = schemeContext.LIZIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                IBulletService iBulletService2 = ServiceCenter.Companion.instance().get((String) it.next(), IBridgeService.class);
                if (iBulletService2 != null && !Intrinsics.areEqual(iBulletService2.getBid(), "default_bid")) {
                    arrayList.add(iBulletService2);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            createOrMergeBridgeRegistry((IBridgeService) it2.next(), z);
        }
        if (iBridgeService2 != null) {
            createOrMergeBridgeRegistry(iBridgeService2, z);
        }
        BulletContext bulletContext5 = getBulletContext();
        if (bulletContext5 == null) {
            return;
        }
        bulletContext5.setBridgeRegistry(getBridgeRegistry());
    }
}
