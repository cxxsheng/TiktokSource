package com.bytedance.sync;

import X.C0H7W;
import X.C11IC;
import X.C14ZG;
import X.C14ZH;
import X.C14ZI;
import X.C20328114Zg;
import X.C20329314Zs;
import X.C20331314aC;
import X.C20331514aE;
import X.C20331814aH;
import X.C20331914aI;
import X.C20332014aJ;
import X.C20332114aK;
import X.C20332614aP;
import X.C439610H5o;
import X.InterfaceC20331014a9;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.crash.Npth;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.SyncBiz;
import com.bytedance.sync.SyncSDK;
import com.bytedance.sync.interfaze.ILogger;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Observer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class SyncSDK {
    public static Context application;
    public static Configuration configuration;
    public static volatile InterfaceC20331014a9 service;
    public static final AtomicBoolean sInited = new AtomicBoolean(false);
    public static final C20331814aH sCaches = new C20331814aH();
    public static final C20331314aC executor = new C20331314aC();
    public static final C20332014aJ sInitObservable = new C20332014aJ();

    public static boolean hasInit() {
        if (sInited.get() && service != null) {
            return true;
        }
        return false;
    }

    public static void trySyncDataFromServer() {
        if (hasInit()) {
            service.LIZIZ();
        }
    }

    static {
        try {
            Npth.registerSdk("4119", "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.SyncMonitor", "injectNpthVersion", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static Collection<C14ZI> getRegisteredBusinesses() {
        if (!hasInit()) {
            return null;
        }
        Collection<C14ZI> collectionLIZJ = service.LIZJ();
        if (collectionLIZJ != null) {
            Iterator<C14ZI> it = collectionLIZJ.iterator();
            while (it.hasNext()) {
                C14ZI next = it.next();
                if (next != null && next.LIZ.LIZ == 1) {
                    it.remove();
                }
            }
        }
        return collectionLIZJ;
    }

    public static void registerSyncBusiness() {
        SyncBiz.Builder builder = new SyncBiz.Builder(1L);
        builder.addOnUpdateListener(C20328114Zg.LIZJ(application));
        service.LJ(builder.build());
        for (Long l : C439610H5o.LIZ) {
            InterfaceC20331014a9 interfaceC20331014a9 = service;
            SyncBiz.Builder builder2 = new SyncBiz.Builder(l.longValue());
            builder2.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.14aD
                @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                public final void onDataUpdate(ISyncClient.Data data) {
                    if (data.data != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("recv mock data:");
                        sb.append(new String(data.data));
                        C20332614aP.LIZLLL(StringBuilderCache.release(sb));
                    }
                }
            });
            interfaceC20331014a9.LJ(builder2.build());
        }
    }

    public static void runAfterStart(Runnable runnable) {
        executor.LIZIZ(runnable);
    }

    public static List<ISyncClient.Data> getHistoryData(C20332114aK c20332114aK) {
        if (!hasInit()) {
            return null;
        }
        throw null;
    }

    public static void addInitObserver(Observer observer) {
        synchronized (SyncSDK.class) {
            if (hasInit()) {
                observer.update(sInitObservable, null);
            } else {
                sInitObservable.addObserver(observer);
            }
        }
    }

    public static void onReceiveWsEvent(final WsChannelMsg wsChannelMsg) {
        C20332614aP.LIZJ("onReceiveWsEvent");
        if (wsChannelMsg != null && wsChannelMsg.getService() == 20032) {
            executor.LIZIZ(new Runnable() { // from class: X.14aA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SyncSDK.service.onReceiveWsChannelEvent(wsChannelMsg);
                }
            });
        } else {
            C20332614aP.LIZLLL("onReceiveWsEvent not process. serviceId isn't 20032");
        }
    }

    public static void removeInitObserver(Observer observer) {
        try {
            sInitObservable.deleteObserver(observer);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.SyncSDK", "removeInitObserver", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static ISyncClient registerBusiness(final SyncBiz syncBiz) {
        if (syncBiz.LIZ == 1) {
            C20332614aP.LIZIZ("inner business,not allow to register");
            return null;
        }
        if (!hasInit()) {
            C20331814aH c20331814aH = sCaches;
            c20331814aH.getClass();
            final C20331514aE c20331514aE = new C20331514aE();
            c20331814aH.LIZ.LIZIZ(new Runnable() { // from class: X.14aF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (c20331514aE.LIZ) {
                        c20331514aE.LIZIZ = SyncSDK.registerBusiness(syncBiz);
                    }
                }
            });
            return c20331514aE;
        }
        return service.LJ(syncBiz);
    }

    public static void subscribeTopic(C20329314Zs c20329314Zs, C11IC<Void> c11ic) {
        service.LIZLLL(c20329314Zs, c11ic);
    }

    public static void unsubscribeTopic(C20329314Zs c20329314Zs, C11IC<Void> c11ic) {
        service.LIZ(c20329314Zs, c11ic);
    }

    public static ISyncClient registerBusiness(int i, OnDataUpdateListener onDataUpdateListener) {
        SyncBiz.Builder builder = new SyncBiz.Builder(i);
        builder.addOnUpdateListener(onDataUpdateListener);
        return registerBusiness(builder.build());
    }

    public static void init(Context context, Configuration configuration2) {
        synchronized (SyncSDK.class) {
            application = context;
            if (hasInit()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init ");
            sb.append(configuration2);
            sb.append(", sdk version = ");
            sb.append("");
            C20332614aP.LIZJ(StringBuilderCache.release(sb));
            ILogger iLogger = configuration2.LJIIIZ;
            if (iLogger != null) {
                C20332614aP.LIZ = iLogger;
            }
            configuration = configuration2;
            service = new C14ZH(context, configuration2);
            sInited.set(true);
            C20332014aJ c20332014aJ = sInitObservable;
            c20332014aJ.LIZ();
            c20332014aJ.deleteObservers();
            final C20331814aH c20331814aH = sCaches;
            if (((LinkedList) c20331814aH.LIZ.LIZ).size() > 0) {
                TTExecutors.getCPUThreadPool().submit(new Runnable() { // from class: X.14aG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c20331814aH.LIZ.LIZ();
                    }
                });
            }
        }
    }

    public static void start(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#start, did = ");
        sb.append(str);
        sb.append(", iid = ");
        sb.append(str2);
        C20332614aP.LIZLLL(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (hasInit()) {
                Context context = application;
                Configuration configuration2 = configuration;
                if (C14ZG.LIZJ == null) {
                    synchronized (C14ZG.class) {
                        if (C14ZG.LIZJ == null) {
                            C14ZG.LIZJ = new C14ZG();
                        }
                    }
                }
                C14ZG c14zg = C14ZG.LIZJ;
                c14zg.LIZ = context;
                c14zg.LIZIZ = configuration2;
                Context context2 = application;
                final Configuration configuration3 = configuration;
                Intrinsics.checkNotNullParameter(configuration3, "configuration");
                if (!TextUtils.isEmpty(configuration3.LJII)) {
                    C20331914aI.LIZIZ = true;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("device_id", str);
                            jSONObject.put("host_aid", configuration3.LIZ);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.sy.SyncMonitor", "in", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        SDKMonitorUtils.setDefaultReportUrl("4119", CollectionsKt__CollectionsJVMKt.listOf(Intrinsics.stringPlus(configuration3.LJII, "/monitor/collect/")));
                        SDKMonitorUtils.setConfigUrl("4119", CollectionsKt__CollectionsJVMKt.listOf(Intrinsics.stringPlus(configuration3.LJII, "/monitor/appmonitor/v2/settings")));
                        try {
                            if (configuration3.LJIIJ) {
                                jSONObject.put("channel", configuration3.LIZIZ.getCommonParams().get("channel"));
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.sy.SyncMonitor", "in", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        Intrinsics.checkNotNull(context2);
                        SDKMonitorUtils.initMonitor(context2, "4119", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0Hj2
                            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                            public final String getSessionId() {
                                return null;
                            }

                            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                            public final Map<String, String> getCommonParams() {
                                String str3;
                                Map<String, String> commonParam = configuration3.LIZIZ.getCommonParams();
                                Intrinsics.checkNotNullExpressionValue(commonParam, "commonParam");
                                if (configuration3.LJIIIIZZ) {
                                    str3 = ProfileManager.VERSION;
                                } else {
                                    str3 = "0";
                                }
                                commonParam.put("oversea", str3);
                                commonParam.remove("aid");
                                commonParam.put("host_aid", configuration3.LIZ);
                                return commonParam;
                            }
                        });
                        C20331914aI.LIZ = SDKMonitorUtils.getInstance("4119");
                        String strLJ = C0H7W.LJ(context2);
                        Intrinsics.checkNotNullExpressionValue(strLJ, "getCurProcessNameSuffix(context)");
                        C20331914aI.LIZJ = strLJ;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.sy.SyncMonitor", "in", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        C20331914aI.LIZIZ = false;
                    }
                }
                service.start(str);
                executor.LIZ();
                registerSyncBusiness();
                return;
            }
            throw new IllegalStateException("please init first");
        }
        C20332614aP.LIZJ("#start#ignore, did or iid is null");
    }
}
