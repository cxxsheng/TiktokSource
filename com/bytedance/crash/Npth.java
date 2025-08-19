package com.bytedance.crash;

import O.O;
import X.AbstractC1258650ikW;
import X.AbstractC1266770ixc;
import X.C0HKC;
import X.C1264080itH;
import X.C1264140itN;
import X.C1264170itQ;
import X.C1264180itR;
import X.C1264460itt;
import X.C1264520itz;
import X.C1264580iu5;
import X.C1264590iu6;
import X.C1264610iu8;
import X.C1264620iu9;
import X.C1264650iuC;
import X.C1264740iuL;
import X.C1264760iuN;
import X.C1264940iuf;
import X.C1264970iui;
import X.C1264990iuk;
import X.C1265010ium;
import X.C1265070ius;
import X.C1265100iuv;
import X.C1265220iv7;
import X.C1265380ivN;
import X.C1265440ivT;
import X.C1265600ivj;
import X.C1265720ivv;
import X.C1265900iwD;
import X.C1266190iwg;
import X.C1266430ix4;
import X.C1267020iy1;
import X.C1268740j0n;
import X.C1285860jSP;
import X.C2048007tT;
import X.C442860HIb;
import X.HandlerThreadC1252510iac;
import X.InterfaceC1258970il2;
import X.InterfaceC1259880imV;
import X.InterfaceC1260470inS;
import X.InterfaceC1264780iuP;
import X.InterfaceC1264790iuQ;
import X.InterfaceC1264800iuR;
import X.InterfaceC1264810iuS;
import X.InterfaceC1264820iuT;
import X.InterfaceC1264830iuU;
import X.InterfaceC1264840iuV;
import X.InterfaceC1264850iuW;
import X.InterfaceC1264860iuX;
import X.InterfaceC1264870iuY;
import X.InterfaceC1264880iuZ;
import X.InterfaceC1264890iua;
import X.InterfaceC1264900iub;
import X.InterfaceC1264910iuc;
import X.InterfaceC1264920iud;
import X.InterfaceC1264960iuh;
import X.InterfaceC1266760ixb;
import X.RunnableC1264020itB;
import X.RunnableC1264070itG;
import X.RunnableC1264640iuB;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.FileObserver;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.entity.CrashBody;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.npth_repair.NpthRepair;
import com.bytedance.crash.npth_repair.nativeCrash.MTKBufferOpt;
import com.bytedance.crash.npth_repair.nativeCrash.ScudoVmaLeakFixer;
import com.bytedance.crash.resource.NativeResourceMonitor;
import com.bytedance.crash.runtime.ConfigManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IApmAgent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class Npth {
    public static final C1264590iu6 sCachedDataCenter = MonitorManager.getAppMonitorUserDataCenter();

    public static long getFileSize(String str) {
        return 0L;
    }

    public static long getFolderSize(String str) {
        return 0L;
    }

    public static boolean hasCrash() {
        return false;
    }

    public static boolean hasCrashWhenNativeCrash() {
        return false;
    }

    public static void openANRMonitor() {
    }

    public static void openJavaCrashMonitor() {
    }

    public static boolean openNativeCrashMonitor() {
        return false;
    }

    public static void optProcessTrackDisk() {
    }

    public static void registerCrashCallbackOnDrop(AbstractC1258650ikW abstractC1258650ikW, CrashType crashType) {
    }

    public static void reportError(String str) {
    }

    public static void scanNativeCrash(Context context, AbstractC1258650ikW abstractC1258650ikW, String[] strArr) {
    }

    public static void setANRCheckEnable(boolean z) {
    }

    public static void setAlogFlushAddr(long j) {
    }

    public static void setAlogLogDirAddr(long j) {
    }

    public static void setAlogWriteAddr(long j) {
    }

    public static void setCloseBgAnr(boolean z) {
    }

    public static void setCrashMonitorService(InterfaceC1264800iuR interfaceC1264800iuR) {
    }

    public static void setInitAnrAhead(boolean z) {
    }

    public static void setLogcatImpl(InterfaceC1264890iua interfaceC1264890iua) {
    }

    public static void setNetworkCallback(InterfaceC1264910iuc interfaceC1264910iuc) {
    }

    public static void setNpthInitOptEnable(boolean z) {
    }

    public static void setOpenDumpTraceOpt(boolean z) {
    }

    public static void setRequestHeaderProvider(InterfaceC1264920iud interfaceC1264920iud) {
    }

    public static void setScriptStackCallback(InterfaceC1264840iuV interfaceC1264840iuV) {
    }

    public static void setTerminateMonitorDelayTime(long j) {
    }

    public static void setTerminateOpt(boolean z) {
    }

    public static void stopEnsure() {
    }

    public static void stopUpload() {
    }

    public static ConfigManager getConfigManager() {
        return C1265720ivv.LIZ;
    }

    public static boolean isStopUpload() {
        return false;
    }

    public static boolean isANREnable() {
        return C1264620iu9.LIZLLL();
    }

    public static boolean isJavaCrashEnable() {
        return C1264620iu9.LIZLLL();
    }

    public static boolean isNativeCrashEnable() {
        return C1264620iu9.LIZLLL();
    }

    public static void pause() {
        C1264080itH.LJ = true;
        C2048007tT.LIZIZ = true;
    }

    public static void resume() {
        C1264080itH.LJ = false;
        C2048007tT.LIZIZ = false;
    }

    public static boolean isInit() {
        if (MonitorManager.getAppMonitor() != null) {
            return true;
        }
        return false;
    }

    public static boolean isRunning() {
        C1265070ius c1265070ius;
        if (!C1264620iu9.LIZLLL() || (c1265070ius = C1265070ius.LJII) == null || !c1265070ius.LJ) {
            return false;
        }
        return true;
    }

    public static void clean() {
        try {
            Iterator<RunnableC1264070itG> it = RunnableC1264070itG.i.iterator();
            while (it.hasNext()) {
                RunnableC1264070itG next = it.next();
                next.c.clear();
                next.b.clear();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ev.EnsureDeliverer", "cle1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static int fixScudoVmaLeak() {
        Context contextLJ = C1264990iuk.LJ();
        if (contextLJ != null) {
            int iLIZ = NpthRepair.LIZ(contextLJ, false);
            if (iLIZ == 0) {
                int iLIZ2 = ScudoVmaLeakFixer.LIZ();
                try {
                    C1265600ivj appMonitor = MonitorManager.getAppMonitor();
                    if (appMonitor != null) {
                        appMonitor.addTag("fix_scudo", String.valueOf(iLIZ2));
                        return iLIZ2;
                    }
                    return iLIZ2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.rep6.RepairAdapter", "fixScudoVmaLeak", "java/lang/Throwable", ProfileManager.VERSION);
                    return iLIZ2;
                }
            }
            return iLIZ;
        }
        return -7;
    }

    public static void stopAnr() {
        C1265070ius c1265070ius;
        if (C1264620iu9.LIZLLL() && (c1265070ius = C1265070ius.LJII) != null && c1265070ius.LJ) {
            c1265070ius.LJ = false;
            c1265070ius.LIZIZ.getClass();
            C1265100iuv c1265100iuv = c1265070ius.LIZJ;
            if (c1265100iuv.LIZ) {
                c1265100iuv.LIZ = false;
                c1265100iuv.LIZIZ.stopWatching();
            }
            long j = c1265070ius.LIZLLL.LIZ;
            if (j != 0) {
                NativeBridge.nAnrNativeProfilerExit(j);
            }
            C1268740j0n c1268740j0n = C1268740j0n.LIZJ;
            c1268740j0n.LIZIZ = false;
            c1268740j0n.LIZ.LIZIZ = null;
            C1285860jSP.LJ(c1268740j0n);
        }
    }

    public static void dumpHprof(String str) {
        NativeBridge.LJIIL(str);
    }

    public static void ignoreExceptionTag(boolean z) {
        C1264590iu6.LJIJ = z;
    }

    public static void removeImportTag(String str) {
        C1264970iui.LIZIZ(str);
    }

    public static void setANRImprovementOpt(boolean z) {
        C1264740iuL.LIZLLL = z;
    }

    public static void setAlogFlushV2Addr(long j) {
        NativeBridge.LJJJJIZL(j);
    }

    public static void setAnrMonitorOpt(boolean z) {
        C1264740iuL.LIZ = z;
    }

    public static void setAnrResendSigquit(boolean z) {
        NativeBridge.LJJJJJL(z);
    }

    public static void setBusiness(String str) {
        C1264990iuk.LJII = str;
    }

    public static void setCrashAccessibilityEnable(boolean z) {
        C1264180itR.LIZIZ = z;
    }

    public static void setCurProcessName(String str) {
        C442860HIb.LIZ = str;
    }

    public static void setDumpAnrAsync(boolean z) {
        C1264620iu9.LIZLLL = z;
    }

    public static void setOpenNewAnrMonitor(boolean z) {
        C1264740iuL.LIZIZ = z;
    }

    public static void setRequestIntercept(InterfaceC1264850iuW interfaceC1264850iuW) {
        CrashUploader.setRequestIntercept(interfaceC1264850iuW);
    }

    public static void setRequestPermission(InterfaceC1264860iuX interfaceC1264860iuX) {
        CrashUploader.setRequestPermission(interfaceC1264860iuX);
    }

    public static void setUploadDelayTime(long j) {
        RunnableC1264640iuB.a = j;
    }

    public static void setUrlConnectionInterceptor(InterfaceC1264900iub interfaceC1264900iub) {
        CrashUploader.setUrlConnectionInterceptor(interfaceC1264900iub);
    }

    public static void setUseLocalDomain(boolean z) {
        C1264460itt.LJII = z;
    }

    public static void addWhiteLogType(String str) {
        RunnableC1264070itG.j.add(str);
    }

    public static void customActivityName(InterfaceC1264880iuZ interfaceC1264880iuZ) {
        C1265440ivT.LIZJ().getClass();
    }

    public static void removeTag(String str) {
        sCachedDataCenter.LJIIIIZZ(str);
    }

    public static void reportError(Throwable th) {
        C1265720ivv.LIZ.isReportErrorEnable();
    }

    public static void setAnrDisableDumpData(boolean z) {
        C1265070ius.LJIIIZ = !z;
    }

    public static void setCrashFilter(ICrashFilter iCrashFilter) {
        sCachedDataCenter.LJIILL = iCrashFilter;
    }

    public static void setCrashUploadCallback(InterfaceC1264790iuQ interfaceC1264790iuQ) {
        sCachedDataCenter.getClass();
    }

    public static void setEncryptImpl(InterfaceC1264810iuS interfaceC1264810iuS) {
        if (interfaceC1264810iuS != null) {
            C1264610iu8.LIZLLL = interfaceC1264810iuS;
        }
    }

    public static void setFixDumpStack(boolean z) {
        C1264520itz.LJI = z;
        C1264520itz.LJII = false;
    }

    public static void setIgnoreHandler(AbstractC1266770ixc abstractC1266770ixc) {
        C1265220iv7.LJFF.add(abstractC1266770ixc);
    }

    public static void setMaxCacheSize(int i) {
        if (i > 0) {
            RunnableC1264070itG.e = i;
        } else {
            int i2 = RunnableC1264070itG.e;
        }
    }

    public static void registerANRCallback(InterfaceC1258970il2 interfaceC1258970il2) {
        ((CopyOnWriteArrayList) sCachedDataCenter.LJIIIIZZ).add(interfaceC1258970il2);
    }

    public static void registerAnrUploadCallback(InterfaceC1260470inS interfaceC1260470inS) {
        ((CopyOnWriteArrayList) sCachedDataCenter.LJIIL).add(interfaceC1260470inS);
    }

    public static void registerHprofCallback(IOOMCallback iOOMCallback) {
        ((CopyOnWriteArrayList) sCachedDataCenter.LJII).add(iOOMCallback);
    }

    public static void registerOOMCallback(IOOMCallback iOOMCallback) {
        ((CopyOnWriteArrayList) sCachedDataCenter.LJI).add(iOOMCallback);
    }

    public static void registerPreANRCallback(InterfaceC1264830iuU interfaceC1264830iuU) {
        ((CopyOnWriteArrayList) sCachedDataCenter.LJIIJJI).add(interfaceC1264830iuU);
    }

    public static void removeCustomCrashReasonArray(String str) {
        ((ConcurrentHashMap) sCachedDataCenter.LJIILIIL).remove(str);
    }

    public static void setQueueLimitSize(int i) {
        if (i <= 0) {
            RunnableC1264070itG.g = true;
        } else {
            RunnableC1264070itG.f = i;
        }
    }

    public static void unregisterPreANRCallback(InterfaceC1264830iuU interfaceC1264830iuU) {
        ((CopyOnWriteArrayList) sCachedDataCenter.LJIIJJI).remove(interfaceC1264830iuU);
    }

    public static void addTags(Map<? extends String, ? extends String> map) {
        C1264590iu6 c1264590iu6 = sCachedDataCenter;
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    c1264590iu6.LIZJ(map);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.TagService", "addTags", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static int optMtkBuffer(int i) {
        int iLIZ;
        synchronized (C1264520itz.class) {
            Context contextLJ = C1264990iuk.LJ();
            if (contextLJ != null) {
                iLIZ = NpthRepair.LIZ(contextLJ, false);
                if (iLIZ == 0) {
                    return MTKBufferOpt.LIZ(i);
                }
            } else {
                iLIZ = -7;
            }
            return iLIZ;
        }
    }

    public static void reportDartError(String str) {
        if (C1264620iu9.LIZLLL() && !TextUtils.isEmpty(str)) {
            C1264140itN.LIZ(str, null, null, null);
        }
    }

    public static void setApplication(Application application) {
        if (application != null && C1264990iuk.LIZ().LIZJ == null) {
            C1264990iuk.LIZ().LIZJ = application;
        }
    }

    public static void setDomainName(String str) {
        try {
            C1264580iu5.LIZ(new URL(str).getHost());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.Npth", "setDomainName", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static int startOptMtkBuffer(int i) {
        int iLIZ;
        synchronized (C1264520itz.class) {
            Context contextLJ = C1264990iuk.LJ();
            if (contextLJ != null) {
                iLIZ = NpthRepair.LIZ(contextLJ, false);
                if (iLIZ == 0) {
                    return MTKBufferOpt.LIZ(i);
                }
            } else {
                iLIZ = -7;
            }
            return iLIZ;
        }
    }

    public static void addImportTags(Map<? extends String, ? extends String> map) {
        if (map != null && !map.isEmpty()) {
            if (!C1264620iu9.LIZLLL()) {
                ((ConcurrentHashMap) C1264970iui.LIZ).putAll(map);
                return;
            }
            Map<String, String> map2 = C1264970iui.LIZ;
            ((ConcurrentHashMap) map2).putAll(map);
            final HashMap map3 = new HashMap(map2);
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iuJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1264970iui.LIZJ(map3);
                }
            });
        }
    }

    public static void setTagCacheService(InterfaceC1264870iuY interfaceC1264870iuY) {
        Map mapLJJII;
        C1264590iu6 c1264590iu6 = sCachedDataCenter;
        if (NativeBridge.LJJIJIIJIL() && c1264590iu6.LJIILLIIL) {
            mapLJJII = NativeBridge.LJJII();
        } else {
            mapLJJII = c1264590iu6.LIZ;
        }
        HashMap map = new HashMap(mapLJJII);
        try {
            if (!map.isEmpty()) {
                c1264590iu6.LIZJ(map);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.TagService", "addTags", "java/lang/Throwable", ProfileManager.VERSION);
        }
        c1264590iu6.LIZ.clear();
    }

    public static void setTagOpt(boolean z) {
        final C1264590iu6 c1264590iu6 = sCachedDataCenter;
        if (!c1264590iu6.LJIILLIIL && z) {
            c1264590iu6.LJIILLIIL = true;
            if (!c1264590iu6.LIZ.isEmpty() && NativeBridge.LJJIJIIJIL()) {
                c1264590iu6.LJIIZILJ = false;
                HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        for (Map.Entry<String, String> entry : c1264590iu6.LIZ.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            if (!TextUtils.isEmpty(key)) {
                                NativeBridge.LJJJIL(key, value);
                            }
                        }
                        c1264590iu6.LJIIZILJ = true;
                    }
                });
            }
        }
        c1264590iu6.LJIILLIIL = z;
    }

    public static void enableGwpAsan(boolean z) throws IOException {
        if (z) {
            try {
                if (!NativeBridge.LJJIJIIJI()) {
                    C1264610iu8.LIZ();
                    return;
                }
                C1266430ix4 c1266430ix4LJ = C1266430ix4.LJ();
                if (c1266430ix4LJ.LJI) {
                    C1264610iu8.LIZ();
                    return;
                }
                int i = Build.VERSION.SDK_INT;
                if (i <= 34) {
                    new StringBuilder();
                    C1265900iwD c1265900iwD = C1265900iwD.LJII;
                    String strC = O.C(c1265900iwD.LIZ.getAbsolutePath(), "/", C1265010ium.LIZ());
                    if (!c1265900iwD.LIZ.exists()) {
                        c1265900iwD.LIZ.mkdirs();
                    }
                    String strLIZLLL = C1264990iuk.LIZLLL();
                    File file = new File(strLIZLLL, "xasan.config");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileUtils.LJI(file, new C1266190iwg(C1264460itt.LJI).LJII, false);
                    NativeResourceMonitor.LIZIZ(i, strC, strLIZLLL);
                    c1266430ix4LJ.LJI = true;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.res2.gwpasan.GwpAsanAdapter", "GwpAsanInit", "java/io/IOException", ProfileManager.VERSION);
                e.toString();
            }
        }
    }

    public static void setAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        addAttachUserData(attachUserData, crashType);
    }

    public static void addAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        sCachedDataCenter.LIZ(attachUserData, crashType);
    }

    public static void addAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        sCachedDataCenter.LIZ(attachUserData, crashType);
    }

    public static void addTag(String str, String str2) {
        sCachedDataCenter.LIZIZ(str, str2);
    }

    public static void registerSdk(String str, String str2) {
        sCachedDataCenter.LIZJ.put(str, str2);
    }

    public static void removeAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        sCachedDataCenter.LJII(attachUserData, crashType);
    }

    public static void removeAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        sCachedDataCenter.LJII(attachUserData, crashType);
    }

    public static void registerSdk(int i, String str) {
        sCachedDataCenter.LIZIZ.put(Integer.valueOf(i), str);
    }

    public static void setAnrInfoFileObserver(final String str, InterfaceC1264820iuT interfaceC1264820iuT) {
        HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iuD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1265070ius c1265070ius;
                if (C442860HIb.LJ(C1264990iuk.LJ()) && (c1265070ius = C1265070ius.LJII) != null) {
                    final C1265100iuv c1265100iuv = c1265070ius.LIZJ;
                    final String str2 = str;
                    c1265100iuv.getClass();
                    new FileObserver(str2, str2) { // from class: X.0iuy
                        @Override // android.os.FileObserver
                        public void onEvent(int i, String str3) throws IOException {
                            int i2;
                            if (TextUtils.isEmpty(str3)) {
                                return;
                            }
                            try {
                                throw null;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrInfoMonitor$2", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                                if (!TextUtils.isEmpty(null) || (i2 = new C1265260ivB().LIZLLL) != Process.myPid()) {
                                    return;
                                }
                                File file = new File(this.LIZ.LIZLLL, C1265100iuv.LIZIZ(i2, System.currentTimeMillis(), false));
                                File file2 = new File(this.LIZ.LIZLLL, "from_external_flag");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.cr.uti.FileSystemUtils", "createNewFile", "java/io/IOException", ProfileManager.VERSION);
                                    }
                                }
                                try {
                                    FileUtils.LJI(file, null, false);
                                } catch (IOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.cr.anr1.AnrInfoMonitor$2", "oe", "java/io/IOException", ProfileManager.VERSION);
                                    C1265110iuw.LIZJ(e2);
                                }
                            }
                        }
                    }.startWatching();
                }
            }
        });
    }

    public static void setCustomCrashReasonArrayLimit(String str, int i) {
        ((ConcurrentHashMap) sCachedDataCenter.LJIILJJIL).put(str, Integer.valueOf(i));
    }

    public static void unregisterHprofCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        ((CopyOnWriteArrayList) sCachedDataCenter.LJII).remove(iOOMCallback);
    }

    public static void unregisterOOMCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        ((CopyOnWriteArrayList) sCachedDataCenter.LJI).remove(iOOMCallback);
    }

    public static synchronized void initMiniApp(Context context, ICommonParams iCommonParams) {
        C1264620iu9.LIZ = true;
        init(context, iCommonParams, true, false, true, true);
    }

    public static void removeCrashInfoCallback(InterfaceC1264780iuP interfaceC1264780iuP, CrashType crashType) {
        if (interfaceC1264780iuP != null) {
            C1264590iu6 c1264590iu6 = sCachedDataCenter;
            synchronized (c1264590iu6.LJIIJ) {
                if (crashType == CrashType.ALL) {
                    c1264590iu6.LJIIJ.removeAll(interfaceC1264780iuP);
                } else {
                    c1264590iu6.LJIIJ.removeInList(crashType, interfaceC1264780iuP);
                }
            }
        }
    }

    public static void unregisterCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        C1264590iu6 c1264590iu6 = sCachedDataCenter;
        synchronized (c1264590iu6.LJ) {
            if (crashType == CrashType.ALL) {
                c1264590iu6.LJ.removeAll(iCrashCallback);
            } else {
                c1264590iu6.LJ.removeInList(crashType, iCrashCallback);
            }
        }
    }

    public static void unregisterPreCrashCallback(InterfaceC1266760ixb interfaceC1266760ixb, CrashType crashType) {
        C1264590iu6 c1264590iu6 = sCachedDataCenter;
        synchronized (c1264590iu6.LJIIIZ) {
            if (crashType == CrashType.ALL) {
                c1264590iu6.LJIIIZ.removeAll(interfaceC1266760ixb);
            } else {
                c1264590iu6.LJIIIZ.removeInList(crashType, interfaceC1266760ixb);
            }
        }
    }

    public static void addImportTag(String str, String str2) {
        if (str != null) {
            if (str2 == null) {
                C1264970iui.LIZIZ(str);
                return;
            }
            Map<String, String> map = C1264970iui.LIZ;
            ((ConcurrentHashMap) map).put(str, str2);
            if (!C1264620iu9.LIZLLL()) {
                return;
            }
            final HashMap map2 = new HashMap(map);
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iuI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1264970iui.LIZJ(map2);
                }
            });
        }
    }

    public static void addUserCrashInfoCallback(InterfaceC1264780iuP interfaceC1264780iuP, CrashType crashType) {
        if (interfaceC1264780iuP != null) {
            C1264590iu6 c1264590iu6 = sCachedDataCenter;
            synchronized (c1264590iu6.LJIIJ) {
                if (crashType == CrashType.ALL) {
                    c1264590iu6.LJIIJ.addMulti(interfaceC1264780iuP, CrashType.ANR, CrashType.LAUNCH, CrashType.JAVA, CrashType.DART, CrashType.GAME, CrashType.NATIVE);
                } else {
                    c1264590iu6.LJIIJ.add(crashType, interfaceC1264780iuP);
                }
            }
        }
    }

    public static void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        C1264590iu6 c1264590iu6 = sCachedDataCenter;
        synchronized (c1264590iu6.LJ) {
            if (crashType == CrashType.ALL) {
                c1264590iu6.LJ.addMulti(iCrashCallback, CrashType.NATIVE, CrashType.ANR, CrashType.JAVA, CrashType.LAUNCH);
            } else {
                c1264590iu6.LJ.add(crashType, iCrashCallback);
            }
        }
    }

    public static void registerCrashInfoCallback(C1264760iuN c1264760iuN, CrashType crashType) {
        C1264590iu6 c1264590iu6 = sCachedDataCenter;
        synchronized (c1264590iu6.LJFF) {
            if (crashType == CrashType.ALL) {
                c1264590iu6.LJFF.addMulti(c1264760iuN, CrashType.NATIVE, CrashType.ANR, CrashType.JAVA, CrashType.LAUNCH);
            } else {
                c1264590iu6.LJFF.add(crashType, c1264760iuN);
            }
        }
    }

    public static void registerPreCrashCallback(InterfaceC1266760ixb interfaceC1266760ixb, CrashType crashType) {
        C1264590iu6 c1264590iu6 = sCachedDataCenter;
        synchronized (c1264590iu6.LJIIIZ) {
            if (crashType == CrashType.ALL) {
                c1264590iu6.LJIIIZ.addMulti(interfaceC1266760ixb, CrashType.NATIVE, CrashType.ANR, CrashType.JAVA, CrashType.LAUNCH);
            } else {
                c1264590iu6.LJIIIZ.add(crashType, interfaceC1266760ixb);
            }
        }
    }

    public static void addCustomCrashReasonArray(String str, String str2) {
        C1264590iu6 c1264590iu6 = sCachedDataCenter;
        if (str2 == null) {
            c1264590iu6.getClass();
            return;
        }
        if (!((ConcurrentHashMap) c1264590iu6.LJIILIIL).containsKey(str)) {
            synchronized (c1264590iu6.LJIILIIL) {
                if (!((ConcurrentHashMap) c1264590iu6.LJIILIIL).containsKey(str)) {
                    ((ConcurrentHashMap) c1264590iu6.LJIILIIL).put(str, new LinkedList());
                }
            }
        }
        LinkedList linkedList = (LinkedList) ((ConcurrentHashMap) c1264590iu6.LJIILIIL).get(str);
        if (linkedList == null) {
            return;
        }
        synchronized (linkedList) {
            if (linkedList.contains(str2)) {
                return;
            }
            if (((ConcurrentHashMap) c1264590iu6.LJIILJJIL).containsKey(str)) {
                if (linkedList.size() > ((Integer) ((ConcurrentHashMap) c1264590iu6.LJIILJJIL).get(str)).intValue()) {
                    linkedList.removeFirst();
                }
                linkedList.add(str2);
            } else {
                linkedList.add(str2);
            }
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams) {
        if (isInit()) {
            return;
        }
        if (C1264650iuC.LIZLLL == null) {
            C1264650iuC.LIZLLL = new C1264650iuC();
        }
        final C1265600ivj c1265600ivjCreateInnerAppMonitor = MonitorManager.createInnerAppMonitor(context, iCommonParams);
        c1265600ivjCreateInnerAppMonitor.registerBodyHeaderDumper(new C1265380ivN(iCommonParams));
        new C1267020iy1() { // from class: X.0iuM
        };
        HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                new C1264460itt(c1265600ivjCreateInnerAppMonitor) { // from class: X.0itf
                    @Override // X.C1264310ite
                    public final RunnableC1265310ivG LIZIZ() {
                        return new C1265580ivh(this.LIZ);
                    }

                    @Override // X.C1264460itt
                    public final void LJIIIIZZ(JSONObject jSONObject) {
                        super.LJIIIIZZ(jSONObject);
                    }

                    @Override // X.C1264310ite
                    public final void LIZLLL(JSONObject jSONObject) {
                        if (C467960IGp.LIZJ().LIZJ) {
                            this.LIZJ = new C1264080itH();
                        } else {
                            super.LIZLLL(jSONObject);
                        }
                    }

                    @Override // X.C1264310ite
                    public final void LJ(JSONObject jSONObject) {
                        super.LJ(jSONObject);
                        C2048007tT c2048007tT = this.LIZIZ;
                        if (c2048007tT != null && c2048007tT.LIZ("npth_disk_event")) {
                            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itg
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        File[] fileArrListFiles = C1264990iuk.LJFF().listFiles();
                                        JSONObject jSONObject2 = new JSONObject();
                                        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                                            for (File file : fileArrListFiles) {
                                                jSONObject2.put(file.getName(), C1264350iti.LIZ(file));
                                            }
                                        }
                                        try {
                                            IApmAgent iApmAgent = (IApmAgent) ServiceManager.getService(IApmAgent.class);
                                            if (iApmAgent != null) {
                                                iApmAgent.monitorEvent("npth_disk_event", jSONObject2, null, null);
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.cr.CrashAgent", "moe", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.cr.uti.NpthDiskMonitor$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                    }
                }.LIZJ();
            }
        });
        C1264650iuC.LIZ();
    }

    public static void enableALogCollector(final String str, final InterfaceC1259880imV interfaceC1259880imV, final C0HKC c0hkc) {
        if (!TextUtils.isEmpty(str) && new File(str).exists() && !TextUtils.isEmpty(str) && C1264940iuf.LIZ == null) {
            C1264940iuf.LIZ = new InterfaceC1264960iuh(str, interfaceC1259880imV, c0hkc) { // from class: X.0ima
                public final File LIZ;
                public final InterfaceC1259880imV LIZIZ;
                public final C0HKC LIZJ;

                @Override // X.InterfaceC1264960iuh
                public final boolean isInit() {
                    return true;
                }

                @Override // X.InterfaceC1264960iuh
                public final void flush() {
                    InterfaceC1259880imV interfaceC1259880imV2 = this.LIZIZ;
                    if (interfaceC1259880imV2 != null) {
                        try {
                            ((C1259870imU) interfaceC1259880imV2).getClass();
                            ALog.flush();
                            ALog.forceLogSharding();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.cr.alo.AlogManager$InnerController", "flu", "java/lang/Throwable", ProfileManager.VERSION);
                            C1263980it7.LIZLLL(th);
                        }
                    }
                }

                @Override // X.InterfaceC1264960iuh
                public final List<String> LIZ(long j, String str2) {
                    if (this.LIZ.exists()) {
                        Object c0hkb = this.LIZJ;
                        if (c0hkb instanceof C0HKB) {
                            c0hkb = new C0HKB(str2);
                        }
                        try {
                            return ((C0HKB) c0hkb).LIZ(j, this.LIZ.getAbsolutePath());
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.cr.alo.AlogManager$InnerController", "col1", "java/lang/Throwable", ProfileManager.VERSION);
                            return null;
                        }
                    }
                    return null;
                }

                {
                    this.LIZ = new File(str);
                    this.LIZIZ = interfaceC1259880imV;
                    this.LIZJ = c0hkc;
                }
            };
        }
    }

    public static void reportGameException(final String str, final String str2, final String str3) {
        if (C1264620iu9.LIZLLL()) {
            if ((TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) || C1264170itQ.LIZ) {
                return;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final String name = ThreadMethodProxy.currentThread().getName();
            HandlerThreadC1252510iac.post(new Runnable(name, jCurrentTimeMillis, str, str2, str3) { // from class: X.0itP
                public CallbackRunnable _d_p;
                public final long a;
                public final String b;
                public final String c;
                public final String d;
                public final String e;

                @Override // java.lang.Runnable
                public final void run() {
                    C1265600ivj appMonitor = MonitorManager.getAppMonitor();
                    if (appMonitor == null) {
                        return;
                    }
                    try {
                        CrashBody crashBodyLIZ = C1264150itO.LIZ(appMonitor, this.d, this.a, this.b, this.c, this.e);
                        if (!CrashUploader.uploadEvent(UploaderUrl.getUrlByCrashTypeAndHeader(CrashType.GAME, crashBodyLIZ.getHeader().getJson()), crashBodyLIZ.getJson())) {
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.gam.GameCrash$UploadProcess", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }

                {
                    this.d = name;
                    this.a = jCurrentTimeMillis;
                    this.b = str;
                    this.c = str2;
                    this.e = str3;
                }
            });
        }
    }

    public static void reportBizException(String str, Throwable th, String str2, Map<String, String> map) {
        if (str != null && th != null) {
            reportBizException(str, th, str2, map, false);
        }
    }

    public static void reportDartError(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, IUploadCallback iUploadCallback) {
        if (C1264620iu9.LIZLLL() && !TextUtils.isEmpty(str)) {
            C1264140itN.LIZ(str, map, map2, iUploadCallback);
        }
    }

    public static synchronized void initMiniApp(Context context, ICommonParams iCommonParams, int i, String str) {
        C1264620iu9.LIZ = true;
        C1264620iu9.LIZIZ = i;
        C1264620iu9.LIZJ = str;
        init(context, iCommonParams, true, true, true, true);
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3) {
        init(context, iCommonParams, z, z, z2, z3);
    }

    public static synchronized EventMonitor initSDK(Context context, String str, int i, long j, String str2) {
        return MonitorManager.createEventMonitor(context, str, i, j, str2);
    }

    public static void reportBizException(String str, Throwable th, String str2, Map<String, String> map, Map<String, String> map2) {
        if (str != null && th != null) {
            reportBizException(str, th, str2, map, map2, false);
        }
    }

    public static void reportBizException(String str, Throwable th, String str2, Map<String, String> map, boolean z) {
        if (str != null && th != null) {
            RunnableC1264020itB.e.LIZIZ(str, th, str2, map, null, z);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4) {
        init(context, iCommonParams, z, z2, z3, z4, 0L);
    }

    public static void reportBizException(String str, Throwable th, String str2, Map<String, String> map, Map<String, String> map2, boolean z) {
        if (str != null && th != null) {
            RunnableC1264020itB.e.LIZIZ(str, th, str2, map, map2, z);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        init(null, context, iCommonParams, z, z2, z3, z4, j);
    }

    public static synchronized void init(Application application, Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        init(context, iCommonParams);
    }
}
