package com.bytedance.bdp.bdpbase.manager;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.BdpPluginAdapterService;
import com.bytedance.bdp.bdpbase.core.IBdpApp;
import com.bytedance.bdp.bdpbase.service.BdpServiceImplInfo;
import com.bytedance.bdp.bdpbase.service.BdpServiceInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class BdpServiceManager {
    public final Map<String, IBdpApp> LIZ;
    public final Map<String, BdpServiceImplInfo> LIZIZ;
    public final Map<String, BdpServiceInfo> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Map<String, String> LJ;
    public final BdpRuntimeProvider LJFF;
    public final AtomicBoolean LJI;

    public BdpServiceManager() {
        BdpRuntimeProvider bdpRuntimeProvider = new BdpRuntimeProvider();
        this.LJFF = bdpRuntimeProvider;
        this.LIZ = new ConcurrentHashMap();
        this.LIZIZ = new ConcurrentHashMap();
        this.LIZJ = new ConcurrentHashMap();
        this.LIZLLL = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.LJ = concurrentHashMap;
        this.LJI = new AtomicBoolean(false);
        LIZJ(bdpRuntimeProvider);
        Map<String, String> pluginRuntimeProvider = bdpRuntimeProvider.getPluginRuntimeProvider();
        if (pluginRuntimeProvider != null) {
            concurrentHashMap.putAll(pluginRuntimeProvider);
        }
    }

    public final void LJFF() {
        BdpPluginAdapterService bdpPluginAdapterService;
        if (((ConcurrentHashMap) this.LJ).isEmpty() || (bdpPluginAdapterService = (BdpPluginAdapterService) LIZIZ(BdpPluginAdapterService.class)) == null) {
            return;
        }
        synchronized (this) {
            Iterator it = ((ConcurrentHashMap) this.LJ).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (TextUtils.isEmpty(str2)) {
                    it.remove();
                } else if (bdpPluginAdapterService.isPluginInstalled(str)) {
                    try {
                        Class clsLoadPluginClass = bdpPluginAdapterService.loadPluginClass(str, str2);
                        if (clsLoadPluginClass != null) {
                            IBdpRuntimeProvider iBdpRuntimeProvider = (IBdpRuntimeProvider) clsLoadPluginClass.newInstance();
                            LIZJ(iBdpRuntimeProvider);
                            LJ(iBdpRuntimeProvider);
                            LIZLLL(iBdpRuntimeProvider);
                            it.remove();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.bdp.man.bdp4", "merplurunpro8", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
    }

    public static Object LIZ(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.man.bdp4", "cneins1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LIZJ(IBdpRuntimeProvider iBdpRuntimeProvider) {
        List<Class<? extends IBdpApp>> bdpApps;
        Object objLIZ;
        if (iBdpRuntimeProvider == null || (bdpApps = iBdpRuntimeProvider.getBdpApps()) == null) {
            return;
        }
        for (Class<? extends IBdpApp> cls : bdpApps) {
            String name = cls.getName();
            if (!((ConcurrentHashMap) this.LIZ).containsKey(name) && (objLIZ = LIZ(cls)) != null) {
                ((ConcurrentHashMap) this.LIZ).put(name, objLIZ);
            }
        }
    }

    public final void LIZLLL(IBdpRuntimeProvider iBdpRuntimeProvider) {
        List<BdpServiceInfo> serviceList;
        if (iBdpRuntimeProvider == null || (serviceList = iBdpRuntimeProvider.getServiceList()) == null) {
            return;
        }
        for (BdpServiceInfo bdpServiceInfo : serviceList) {
            if (bdpServiceInfo != null) {
                String serviceName = bdpServiceInfo.getServiceName();
                if (!((ConcurrentHashMap) this.LIZJ).containsKey(serviceName)) {
                    ((ConcurrentHashMap) this.LIZJ).put(serviceName, bdpServiceInfo);
                }
            }
        }
    }

    public final <T extends IBdpService> T LIZIZ(Class<T> cls) {
        BdpServiceImplInfo bdpServiceImplInfoWithCache = (BdpServiceImplInfo) ((ConcurrentHashMap) this.LIZIZ).get(cls.getName());
        if (bdpServiceImplInfoWithCache == null) {
            bdpServiceImplInfoWithCache = this.LJFF.getBdpServiceImplInfoWithCache(cls.getName());
            if (bdpServiceImplInfoWithCache == null) {
                return null;
            }
            LJI(cls.getName(), bdpServiceImplInfoWithCache);
        }
        try {
            String serviceName = bdpServiceImplInfoWithCache.getServiceName();
            Object obj = ((ConcurrentHashMap) this.LIZLLL).get(serviceName);
            if (obj != null) {
                return (T) obj;
            }
            synchronized (bdpServiceImplInfoWithCache) {
                Object obj2 = ((ConcurrentHashMap) this.LIZLLL).get(serviceName);
                if (obj2 != null) {
                    return (T) obj2;
                }
                Object serviceImpl = bdpServiceImplInfoWithCache.getServiceImpl();
                if (serviceImpl == null && (serviceImpl = LIZ(bdpServiceImplInfoWithCache.getService())) == null) {
                    return null;
                }
                ((ConcurrentHashMap) this.LIZLLL).put(serviceName, serviceImpl);
                return (T) serviceImpl;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.man.bdp4", "gserint1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJ(IBdpRuntimeProvider iBdpRuntimeProvider) {
        Map<String, BdpServiceImplInfo> serviceClassMap;
        if (iBdpRuntimeProvider != null && (serviceClassMap = iBdpRuntimeProvider.getServiceClassMap()) != null) {
            for (Map.Entry<String, BdpServiceImplInfo> entry : serviceClassMap.entrySet()) {
                BdpServiceImplInfo bdpServiceImplInfoWithCache = this.LJFF.getBdpServiceImplInfoWithCache(entry.getKey());
                if (bdpServiceImplInfoWithCache == null || bdpServiceImplInfoWithCache.getPriority() <= entry.getValue().getPriority()) {
                    LJI(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    public final void LJI(String str, BdpServiceImplInfo bdpServiceImplInfo) {
        BdpServiceImplInfo bdpServiceImplInfo2 = (BdpServiceImplInfo) ((ConcurrentHashMap) this.LIZIZ).get(str);
        if (bdpServiceImplInfo2 == null || bdpServiceImplInfo2.getPriority() < bdpServiceImplInfo.getPriority()) {
            ((ConcurrentHashMap) this.LIZIZ).put(str, bdpServiceImplInfo);
        }
    }
}
