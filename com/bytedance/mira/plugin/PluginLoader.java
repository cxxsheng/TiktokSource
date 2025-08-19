package com.bytedance.mira.plugin;

import X.C02TI;
import X.C363101Mk;
import X.C440040H7f;
import X.C457700HqP;
import X.C457750HqU;
import X.C457880Hqh;
import X.C458010Hqu;
import X.C458830HsE;
import X.C458880HsJ;
import X.C459140Hsj;
import X.InterfaceC458960HsR;
import android.R;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.MiraPluginEventListener;
import com.bytedance.mira.core.PluginClassLoader;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.pm.ReceiverInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.RegisterDexOptAB;
import com.ss.android.ugc.aweme.lancet.mira.opt.RegisterDexFileOptLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class PluginLoader {
    public static final TransmitHandler LIZIZ;
    public static Map<String, PluginClassLoader> sCachedPluginClassLoader;
    public final Handler LIZ;

    public static synchronized boolean LIZLLL(String str, ComponentInfo componentInfo) {
        return LIZ(str, componentInfo);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PluginLoader_<clinit>_sMainHandler");
        LIZIZ = transmitHandler;
        sCachedPluginClassLoader = new ConcurrentHashMap(1);
    }

    public PluginLoader(TransmitHandler transmitHandler) {
        this.LIZ = transmitHandler;
    }

    public static void LJIIIZ(Plugin plugin) {
        long j;
        if (plugin.n < 3) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                    if (C457700HqP.LIZ().LIZJ) {
                        j = PageSessionHandleDelay.DEFAULT;
                    } else {
                        j = C457700HqP.LIZ().LIZLLL.LJIJ;
                    }
                } else {
                    j = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                }
                synchronized (plugin.A) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PluginLoader waitInstallIfNeed, pkg = ");
                    sb.append(plugin.a);
                    sb.append(", time = ");
                    sb.append(j);
                    MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
                    if (plugin.n < 3 && plugin.y.get() > 0) {
                        plugin.A.wait(j);
                    }
                }
            } catch (Throwable th) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PluginLoader waitInstallIfNeed failed, pkg = ");
                sb2.append(plugin.a);
                MiraLogger.LIZIZ("mira/load", StringBuilderCache.release(sb2), th);
            }
        }
    }

    public static void LJIIIIZZ(ApplicationInfo applicationInfo) {
        List<ReceiverInfo> listEmptyList;
        int i;
        try {
            listEmptyList = C457880Hqh.LJI().LJJJIL(0, applicationInfo.packageName);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager getReceivers failed.", e);
            listEmptyList = Collections.emptyList();
        }
        if (listEmptyList != null && listEmptyList.size() > 0) {
            PluginClassLoader pluginClassLoader = sCachedPluginClassLoader.get(applicationInfo.packageName);
            PackageManager packageManager = Mira.LIZ.getPackageManager();
            for (ReceiverInfo receiverInfo : listEmptyList) {
                String packageName = Mira.LIZ.getPackageName();
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(packageName, receiverInfo.a));
                List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, R.attr.theme);
                if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                    try {
                        BroadcastReceiver broadcastReceiver = (BroadcastReceiver) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(pluginClassLoader, receiverInfo.a).newInstance();
                        for (IntentFilter intentFilter : receiverInfo.b) {
                            int i2 = Build.VERSION.SDK_INT;
                            if (i2 >= 34 || (i2 == 33 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                                if (receiverInfo.c) {
                                    i = 2;
                                } else {
                                    i = 4;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(Mira.LIZ, broadcastReceiver, intentFilter, i);
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(Mira.LIZ, broadcastReceiver, intentFilter);
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PluginLoader registerReceivers, ");
                        sb.append(broadcastReceiver);
                        sb.append(", ");
                        sb.append(applicationInfo.packageName);
                        MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
                    } catch (Exception e2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PluginLoader registerReceivers failed, ");
                        sb2.append(receiverInfo.a);
                        sb2.append("pkg = ");
                        sb2.append(applicationInfo.packageName);
                        MiraLogger.LIZIZ("mira/load", StringBuilderCache.release(sb2), e2);
                    }
                }
            }
        }
    }

    public static void LJII(String str, PluginClassLoader pluginClassLoader) {
        if (!C363101Mk.LIZ.contains(str)) {
            if (RegisterDexOptAB.LIZ != 0) {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(".R");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb), true, pluginClassLoader);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PluginLoader registerDexFile Success, ");
                    sb2.append(str);
                    MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb2));
                } catch (Throwable th) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PluginLoader registerDexFile Fail, ");
                    sb3.append(str);
                    MiraLogger.LIZIZ("mira/load", StringBuilderCache.release(sb3), th);
                }
            }
            RegisterDexFileOptLancet.registerDexOptV1(OldPluginService.createIPluginServicebyMonsterPlugin(false).getApplicationInfo(str, 0), pluginClassLoader);
            RegisterDexFileOptLancet.registerOptV2(str, pluginClassLoader);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(android.content.pm.ApplicationInfo r10, java.lang.Object r11) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.plugin.PluginLoader.LJI(android.content.pm.ApplicationInfo, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0331 A[Catch: all -> 0x03b7, TryCatch #1 {, blocks: (B:31:0x00c3, B:33:0x00c9, B:35:0x00d3, B:37:0x00dd, B:40:0x00fa, B:42:0x0100, B:43:0x011c, B:45:0x0121, B:46:0x0142, B:48:0x0148, B:50:0x0150, B:52:0x0158, B:55:0x0170, B:57:0x0176, B:60:0x0190, B:62:0x0198, B:65:0x01b2, B:67:0x01b8, B:70:0x01d2, B:72:0x01da, B:74:0x01ee, B:77:0x020d, B:79:0x0226, B:80:0x0229, B:82:0x0235, B:90:0x025f, B:92:0x029f, B:93:0x02c3, B:95:0x02ea, B:96:0x02ee, B:99:0x030d, B:101:0x0333, B:103:0x0349, B:104:0x034d, B:98:0x030a, B:100:0x0331, B:107:0x035a, B:84:0x0239, B:86:0x0241, B:88:0x0253, B:110:0x0378, B:113:0x038f), top: B:127:0x00c3, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0349 A[Catch: all -> 0x03b7, TryCatch #1 {, blocks: (B:31:0x00c3, B:33:0x00c9, B:35:0x00d3, B:37:0x00dd, B:40:0x00fa, B:42:0x0100, B:43:0x011c, B:45:0x0121, B:46:0x0142, B:48:0x0148, B:50:0x0150, B:52:0x0158, B:55:0x0170, B:57:0x0176, B:60:0x0190, B:62:0x0198, B:65:0x01b2, B:67:0x01b8, B:70:0x01d2, B:72:0x01da, B:74:0x01ee, B:77:0x020d, B:79:0x0226, B:80:0x0229, B:82:0x0235, B:90:0x025f, B:92:0x029f, B:93:0x02c3, B:95:0x02ea, B:96:0x02ee, B:99:0x030d, B:101:0x0333, B:103:0x0349, B:104:0x034d, B:98:0x030a, B:100:0x0331, B:107:0x035a, B:84:0x0239, B:86:0x0241, B:88:0x0253, B:110:0x0378, B:113:0x038f), top: B:127:0x00c3, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x034d A[Catch: all -> 0x03b7, TRY_LEAVE, TryCatch #1 {, blocks: (B:31:0x00c3, B:33:0x00c9, B:35:0x00d3, B:37:0x00dd, B:40:0x00fa, B:42:0x0100, B:43:0x011c, B:45:0x0121, B:46:0x0142, B:48:0x0148, B:50:0x0150, B:52:0x0158, B:55:0x0170, B:57:0x0176, B:60:0x0190, B:62:0x0198, B:65:0x01b2, B:67:0x01b8, B:70:0x01d2, B:72:0x01da, B:74:0x01ee, B:77:0x020d, B:79:0x0226, B:80:0x0229, B:82:0x0235, B:90:0x025f, B:92:0x029f, B:93:0x02c3, B:95:0x02ea, B:96:0x02ee, B:99:0x030d, B:101:0x0333, B:103:0x0349, B:104:0x034d, B:98:0x030a, B:100:0x0331, B:107:0x035a, B:84:0x0239, B:86:0x0241, B:88:0x0253, B:110:0x0378, B:113:0x038f), top: B:127:0x00c3, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020d A[Catch: all -> 0x03b7, TRY_ENTER, TryCatch #1 {, blocks: (B:31:0x00c3, B:33:0x00c9, B:35:0x00d3, B:37:0x00dd, B:40:0x00fa, B:42:0x0100, B:43:0x011c, B:45:0x0121, B:46:0x0142, B:48:0x0148, B:50:0x0150, B:52:0x0158, B:55:0x0170, B:57:0x0176, B:60:0x0190, B:62:0x0198, B:65:0x01b2, B:67:0x01b8, B:70:0x01d2, B:72:0x01da, B:74:0x01ee, B:77:0x020d, B:79:0x0226, B:80:0x0229, B:82:0x0235, B:90:0x025f, B:92:0x029f, B:93:0x02c3, B:95:0x02ea, B:96:0x02ee, B:99:0x030d, B:101:0x0333, B:103:0x0349, B:104:0x034d, B:98:0x030a, B:100:0x0331, B:107:0x035a, B:84:0x0239, B:86:0x0241, B:88:0x0253, B:110:0x0378, B:113:0x038f), top: B:127:0x00c3, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02ea A[Catch: all -> 0x03b7, TRY_LEAVE, TryCatch #1 {, blocks: (B:31:0x00c3, B:33:0x00c9, B:35:0x00d3, B:37:0x00dd, B:40:0x00fa, B:42:0x0100, B:43:0x011c, B:45:0x0121, B:46:0x0142, B:48:0x0148, B:50:0x0150, B:52:0x0158, B:55:0x0170, B:57:0x0176, B:60:0x0190, B:62:0x0198, B:65:0x01b2, B:67:0x01b8, B:70:0x01d2, B:72:0x01da, B:74:0x01ee, B:77:0x020d, B:79:0x0226, B:80:0x0229, B:82:0x0235, B:90:0x025f, B:92:0x029f, B:93:0x02c3, B:95:0x02ea, B:96:0x02ee, B:99:0x030d, B:101:0x0333, B:103:0x0349, B:104:0x034d, B:98:0x030a, B:100:0x0331, B:107:0x035a, B:84:0x0239, B:86:0x0241, B:88:0x0253, B:110:0x0378, B:113:0x038f), top: B:127:0x00c3, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r17, android.content.pm.ComponentInfo r18) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.plugin.PluginLoader.LIZ(java.lang.String, android.content.pm.ComponentInfo):boolean");
    }

    public final boolean LJ(String str, ComponentInfo componentInfo) throws Throwable {
        Plugin pluginLJII;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginLoader loadPlugin, pkg = ");
        sb.append(str);
        MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
        if (!C458830HsE.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PluginLoader loadPlugin, mira not init, pkg = ");
            sb2.append(str);
            MiraLogger.LJ("mira/load", StringBuilderCache.release(sb2));
            return false;
        }
        final Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
        if (pluginLIZJ == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PluginLoader loadPlugin, plugin == null, pkg = ");
            sb3.append(str);
            MiraLogger.LJ("mira/load", StringBuilderCache.release(sb3));
            return false;
        }
        if (!C440040H7f.LIZJ(Mira.LIZ) && pluginLIZJ.LJIIZILJ() && (pluginLJII = C457880Hqh.LJII(str)) != null && pluginLJII.LJIILL()) {
            if (pluginLJII.n >= 7) {
                i = 7;
            } else {
                i = 4;
            }
            pluginLIZJ.n = i;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("PluginLoader modifyStatusFromMainProcess, RESOLVED, pkg = ");
            sb4.append(str);
            MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb4));
        }
        if (pluginLIZJ.LJIILJJIL()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("PluginLoader loadPlugin, ACTIVE, ");
            sb5.append(str);
            MiraLogger.LJ("mira/load", StringBuilderCache.release(sb5));
            return true;
        }
        LJIIIZ(pluginLIZJ);
        if (pluginLIZJ.LJIIZILJ()) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("PluginLoader loadPlugin, UN_INSTALLED, ");
            sb6.append(str);
            MiraLogger.LJ("mira/load", StringBuilderCache.release(sb6));
            return false;
        }
        if (pluginLIZJ.LJIILJJIL()) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("PluginLoader loadPlugin, ACTIVE, ");
            sb7.append(str);
            MiraLogger.LJ("mira/load", StringBuilderCache.release(sb7));
            return true;
        }
        synchronized (pluginLIZJ) {
            try {
                if (pluginLIZJ.LJIILJJIL()) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("PluginLoader loadPlugin, ACTIVE, ");
                    sb8.append(str);
                    MiraLogger.LJ("mira/load", StringBuilderCache.release(sb8));
                    return true;
                }
                List<InterfaceC458960HsR> list = C457700HqP.LIZ().LJIIIZ;
                if (list != null && list.size() > 0) {
                    Iterator<InterfaceC458960HsR> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(pluginLIZJ.a);
                    }
                }
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("loadPlugin:");
                sb9.append(str);
                C458880HsJ c458880HsJ = new C458880HsJ("mira/load", "PluginLoader", StringBuilderCache.release(sb9));
                C459140Hsj.LIZIZ().LIZLLL(30000, pluginLIZJ.c, System.currentTimeMillis(), pluginLIZJ.a);
                if (pluginLIZJ.n == 4 || pluginLIZJ.n == 6) {
                    pluginLIZJ.n = 5;
                    boolean zLJIIJJI = C457880Hqh.LJIIJJI(pluginLIZJ);
                    if (zLJIIJJI) {
                        pluginLIZJ.n = 7;
                    } else {
                        pluginLIZJ.n = 6;
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("plugin:");
                        sb10.append(pluginLIZJ.a);
                        sb10.append(" versionCode:");
                        sb10.append(pluginLIZJ.c);
                        sb10.append("resolve failed.");
                        RuntimeException runtimeException = new RuntimeException(StringBuilderCache.release(sb10));
                        runtimeException.setStackTrace(ThreadMethodProxy.currentThread().getStackTrace());
                        C459140Hsj.LIZIZ().LIZJ(32001, pluginLIZJ.c, System.currentTimeMillis(), pluginLIZJ.a, runtimeException);
                    }
                    c458880HsJ.LIZIZ("resolve:" + zLJIIJJI);
                }
                if (pluginLIZJ.n == 7) {
                    boolean zLIZLLL = LIZLLL(str, componentInfo);
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("launchPluginApp:");
                    sb11.append(zLIZLLL);
                    c458880HsJ.LIZ(StringBuilderCache.release(sb11));
                    if (zLIZLLL) {
                        C459140Hsj.LIZIZ().LIZ(31000, pluginLIZJ.a, pluginLIZJ.c, System.currentTimeMillis() - c458880HsJ.LIZLLL, null, System.currentTimeMillis());
                        pluginLIZJ.n = 8;
                    } else {
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("plugin:");
                        sb12.append(pluginLIZJ.a);
                        sb12.append(" versionCode:");
                        sb12.append(pluginLIZJ.c);
                        sb12.append("load failed.");
                        RuntimeException runtimeException2 = new RuntimeException(StringBuilderCache.release(sb12));
                        runtimeException2.setStackTrace(ThreadMethodProxy.currentThread().getStackTrace());
                        C459140Hsj.LIZIZ().LIZJ(32000, pluginLIZJ.c, System.currentTimeMillis(), pluginLIZJ.a, runtimeException2);
                    }
                }
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append("PluginLoader loadFinished, ");
                sb13.append(pluginLIZJ);
                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb13));
                if (!pluginLIZJ.LJIILJJIL()) {
                    return false;
                }
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append("PluginLoader postResult, ACTIVE ");
                sb14.append(pluginLIZJ.a);
                MiraLogger.LIZ("mira/load", StringBuilderCache.release(sb14));
                this.LIZ.post(new Runnable() { // from class: X.0HsK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<MiraPluginEventListener> list2 = C457700HqP.LIZ().LJII;
                        if (list2 != null && list2.size() > 0) {
                            Iterator<MiraPluginEventListener> it2 = list2.iterator();
                            while (it2.hasNext()) {
                                it2.next().onPluginLoaded(pluginLIZJ.a);
                            }
                        }
                    }
                });
                return true;
            } catch (Throwable th) {
                th = th;
                while (true) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
    }

    public static void LIZJ(Context context, String str, String str2) {
        try {
            List listLJIILLIIL = C457880Hqh.LJI().LJIILLIIL(0, str, str2);
            if (listLJIILLIIL != null && listLJIILLIIL.size() > 0) {
                Iterator it = listLJIILLIIL.iterator();
                while (it.hasNext()) {
                    ProviderInfo providerInfo = (ProviderInfo) it.next();
                    if (context.getPackageManager().resolveContentProvider(providerInfo.authority, ViewCompat.MEASURED_STATE_TOO_SMALL) != null) {
                        it.remove();
                    }
                    if (!TextUtils.equals(providerInfo.applicationInfo.packageName, context.getPackageName())) {
                        providerInfo.applicationInfo.packageName = context.getPackageName();
                    }
                }
                try {
                    C02TI.LIZLLL(C457750HqU.LIZIZ(), "installContentProviders", context, listLJIILLIIL);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ActivityThreadHelper installContentProviders, size = ");
                    sb.append(listLJIILLIIL.size());
                    MiraLogger.LJ("mira/load", StringBuilderCache.release(sb));
                } catch (Exception e) {
                    MiraLogger.LIZIZ("mira/load", "ActivityThreadHelper installContentProviders failed.", e);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PluginLoader installContentProviders, ");
                sb2.append(listLJIILLIIL);
                sb2.append(", ");
                sb2.append(str);
                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb2));
            }
        } catch (Exception e2) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager getProviders failed.", e2);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(3:66|37|(0))|64|45|61|46|49|50) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x018a, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x018b, code lost:
    
        com.bytedance.mira.log.MiraLogger.LIZIZ("mira/load", "ActivityThreadHelper getInstrumentation failed.", r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010f A[Catch: Exception -> 0x0131, TRY_LEAVE, TryCatch #7 {Exception -> 0x0131, blocks: (B:37:0x00e3, B:39:0x010f), top: B:66:0x00e3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.Object r8, java.lang.CharSequence r9, android.content.pm.ApplicationInfo r10) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.plugin.PluginLoader.LJFF(java.lang.Object, java.lang.CharSequence, android.content.pm.ApplicationInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x030c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.mira.core.PluginClassLoader LIZIZ(com.bytedance.mira.plugin.Plugin r21, android.content.pm.ApplicationInfo r22, java.io.File r23) {
        /*
            Method dump skipped, instructions count: 960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.plugin.PluginLoader.LIZIZ(com.bytedance.mira.plugin.Plugin, android.content.pm.ApplicationInfo, java.io.File):com.bytedance.mira.core.PluginClassLoader");
    }
}
