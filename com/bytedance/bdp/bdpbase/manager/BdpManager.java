package com.bytedance.bdp.bdpbase.manager;

import X.C492340JCj;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.BdpApp;
import com.bytedance.bdp.bdpbase.core.BdpPluginAdapterService;
import com.bytedance.bdp.bdpbase.core.BdpSDKInfo;
import com.bytedance.bdp.bdpbase.core.IBdpApp;
import com.bytedance.bdp.bdpbase.helper.BdpClassLoadHelper;
import com.bytedance.bdp.bdpbase.hotfix.IBdpServicePluginHotfix;
import com.bytedance.bdp.bdpbase.service.BdpServiceImplInfo;
import com.bytedance.bdp.bdpbase.service.BdpServiceInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class BdpManager {
    public boolean LIZ;
    public BdpSDKInfo LIZIZ;
    public final BdpServiceManager LIZJ = new BdpServiceManager();

    public static class Holder {
        public static final BdpManager LIZ = new BdpManager();
    }

    public static BdpManager getInst() {
        return Holder.LIZ;
    }

    public boolean isDebugMode() {
        return this.LIZ;
    }

    public void mergePluginRuntimeProvider() {
        this.LIZJ.LJFF();
    }

    public BdpSDKInfo getSDKInfo() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new BdpSDKInfo();
        }
        return this.LIZIZ;
    }

    public List<BdpServiceInfo> getAllBdpService() {
        BdpServiceManager bdpServiceManager = this.LIZJ;
        if (bdpServiceManager.LJI.compareAndSet(false, true)) {
            bdpServiceManager.LIZLLL(bdpServiceManager.LJFF);
        }
        return new ArrayList(((ConcurrentHashMap) bdpServiceManager.LIZJ).values());
    }

    public List<BdpApp> getAllBdpApps() {
        ArrayList arrayList = new ArrayList();
        BdpServiceManager bdpServiceManager = this.LIZJ;
        bdpServiceManager.getClass();
        Iterator it = new ArrayList(((ConcurrentHashMap) bdpServiceManager.LIZ).values()).iterator();
        while (it.hasNext()) {
            IBdpApp iBdpApp = (IBdpApp) it.next();
            if (iBdpApp instanceof BdpApp) {
                arrayList.add(iBdpApp);
            }
        }
        return arrayList;
    }

    public void checkHotfix() {
        Object objNewInstance;
        Map<String, String> map = C492340JCj.LIZ;
        if (!C492340JCj.LIZIZ) {
            C492340JCj.LIZIZ = true;
            for (Map.Entry<String, String> entry : C492340JCj.LIZ.entrySet()) {
                try {
                    Class<?> clsLoadClass = BdpClassLoadHelper.INSTANCE.loadClass(entry.getKey(), entry.getValue());
                    if (clsLoadClass != null && (objNewInstance = clsLoadClass.newInstance()) != null && (objNewInstance instanceof IBdpServicePluginHotfix)) {
                        ((IBdpServicePluginHotfix) objNewInstance).hotfix();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.bdp.hot3.bdp113", "hot5plubdpser", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    public void setDebugMode(boolean z) {
        this.LIZ = z;
    }

    public void addPluginBdpRuntimeProvider(IBdpRuntimeProvider iBdpRuntimeProvider) {
        BdpServiceManager bdpServiceManager = this.LIZJ;
        if (iBdpRuntimeProvider == null) {
            bdpServiceManager.getClass();
            return;
        }
        bdpServiceManager.LIZJ(iBdpRuntimeProvider);
        bdpServiceManager.LJ(iBdpRuntimeProvider);
        bdpServiceManager.LIZLLL(iBdpRuntimeProvider);
    }

    public BdpApp findSupportBdpApp(int i) {
        List<BdpApp> allBdpApps = getAllBdpApps();
        if (allBdpApps != null) {
            for (BdpApp bdpApp : allBdpApps) {
                int[] bdpAppTechTypes = bdpApp.getBdpAppTechTypes();
                if (bdpAppTechTypes != null && Arrays.binarySearch(bdpAppTechTypes, i) >= 0) {
                    return bdpApp;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        if (r0 == null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T extends com.bytedance.bdp.bdpbase.service.IBdpService> T getService(java.lang.Class<T> r5) {
        /*
            r4 = this;
            com.bytedance.bdp.bdpbase.manager.BdpServiceManager r3 = r4.LIZJ
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r3.LIZIZ(r5)
            if (r0 != 0) goto L36
            java.util.Map<java.lang.String, java.lang.String> r0 = r3.LJ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1b
            r3.LJFF()
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r3.LIZIZ(r5)
            if (r0 != 0) goto L36
        L1b:
            monitor-enter(r3)
            java.lang.ClassLoader r2 = r5.getClassLoader()     // Catch: java.lang.Throwable -> L33
            r0 = 1
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L33
            r0 = 0
            r1[r0] = r5     // Catch: java.lang.Throwable -> L33
            com.bytedance.bdp.bdpbase.manager.BdpServiceManager$1 r0 = new com.bytedance.bdp.bdpbase.manager.BdpServiceManager$1     // Catch: java.lang.Throwable -> L33
            r0.<init>()     // Catch: java.lang.Throwable -> L33
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(r2, r1, r0)     // Catch: java.lang.Throwable -> L33
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = (com.bytedance.bdp.bdpbase.service.IBdpService) r0     // Catch: java.lang.Throwable -> L33
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L33
            return r0
        L33:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L33
            throw r0
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.manager.BdpManager.getService(java.lang.Class):com.bytedance.bdp.bdpbase.service.IBdpService");
    }

    public void addPluginBdpRuntimeProvider(String str) {
        BdpServiceManager bdpServiceManager = this.LIZJ;
        bdpServiceManager.getClass();
        if (!TextUtils.isEmpty(str)) {
            String str2 = (String) ((ConcurrentHashMap) bdpServiceManager.LJ).get(str);
            if (!TextUtils.isEmpty(str2)) {
                synchronized (bdpServiceManager) {
                    BdpPluginAdapterService bdpPluginAdapterService = (BdpPluginAdapterService) bdpServiceManager.LIZIZ(BdpPluginAdapterService.class);
                    if (bdpPluginAdapterService != null && bdpPluginAdapterService.isPluginInstalled(str)) {
                        try {
                            Class clsLoadPluginClass = bdpPluginAdapterService.loadPluginClass(str, str2);
                            if (clsLoadPluginClass != null) {
                                try {
                                    IBdpRuntimeProvider iBdpRuntimeProvider = (IBdpRuntimeProvider) BdpServiceManager.LIZ(clsLoadPluginClass);
                                    bdpServiceManager.LIZJ(iBdpRuntimeProvider);
                                    bdpServiceManager.LJ(iBdpRuntimeProvider);
                                    bdpServiceManager.LIZLLL(iBdpRuntimeProvider);
                                    ((ConcurrentHashMap) bdpServiceManager.LJ).remove(str);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.man.bdp4", "aplubdprunpro8", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.bd.bdp.man.bdp4", "loplucla", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
        }
    }

    public <T extends IBdpService> void registerService(Class<T> cls, T t2) {
        BdpServiceManager bdpServiceManager = this.LIZJ;
        bdpServiceManager.getClass();
        if (cls != null && t2 != null) {
            BdpServiceImplInfo bdpServiceImplInfo = new BdpServiceImplInfo(t2.getClass(), 99999, t2);
            ((ConcurrentHashMap) bdpServiceManager.LIZLLL).put(t2.getClass().getName(), t2);
            ((ConcurrentHashMap) bdpServiceManager.LIZIZ).put(cls.getName(), bdpServiceImplInfo);
        }
    }
}
