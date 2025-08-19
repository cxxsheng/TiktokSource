package com.bytedance.push;

import O.O;
import X.C0HAC;
import X.C0HAP;
import X.C0HAY;
import X.C0HBU;
import X.C0HD7;
import X.C0HI4;
import X.C0HK2;
import X.C0HKM;
import X.C0HRI;
import X.C0HTK;
import X.C0HVD;
import X.C0HYD;
import X.C0HZ1;
import X.C0HZ2;
import X.C0HZ3;
import X.C0HZA;
import X.C0HZJ;
import X.C0HZS;
import X.C0HZT;
import X.C440770HAa;
import X.C441060HBd;
import X.C443360HJz;
import X.C446560HWh;
import X.C447790HaQ;
import X.C449200Hch;
import X.C450540Her;
import X.InterfaceC445880HTr;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.GoogleCustomSysAlertDialogStatus;
import com.bytedance.android.service.manager.push.client.intelligence.IFeatureCallBack;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.process.cross.IMethodObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.push.interfaze.IAccountService;
import com.bytedance.common.push.interfaze.IPushCommonInitConfigProvider;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.push.PushImpl;
import com.bytedance.push.client.intelligence.FeatureCollectionHelper;
import com.bytedance.push.notification.PushMsgHandler;
import com.bytedance.push.settings.AliveOnlineSettings;
import com.bytedance.push.settings.IDataChangedListener;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class PushImpl {
    public static long LJ;
    public volatile C447790HaQ LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public C450540Her LIZLLL;

    public final C447790HaQ LIZIZ() {
        if (this.LIZ == null) {
            synchronized (this.LIZIZ) {
                if (this.LIZ == null) {
                    this.LIZ = C447790HaQ.LJJJJIZL;
                }
            }
        }
        return this.LIZ;
    }

    public final void LIZLLL() {
        final boolean zEquals = TextUtils.equals(LIZIZ().LJIIIIZZ, LIZIZ().LIZ.getPackageName());
        if (!ToolUtils.LJJIIZ(LIZIZ().LIZ)) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HZ7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C450550Hes c450550Hes;
                    PushImpl pushImpl = this.b;
                    C447790HaQ c447790HaQLIZIZ = pushImpl.LIZIZ();
                    boolean z = zEquals;
                    if (!PushServiceManager.get().getIPushStatisticsExternalService().isEnablePushStatistics()) {
                        if (((PushOnlineSettings) C0HTK.LIZ(c447790HaQLIZIZ.LIZ, PushOnlineSettings.class)).LLFZ()) {
                            if (z) {
                                c450550Hes = new C450550Hes(pushImpl.LIZ.LIZ, C0HZ3.LJIJJLI.LIZ, c447790HaQLIZIZ.LJIIL);
                            } else {
                                c450550Hes = new C450550Hes(pushImpl.LIZ.LIZ, C0HZ3.LJIJJLI.LIZ, null);
                            }
                            C450540Her c450540Her = new C450540Her(c450550Hes, C0HZ3.LJIJJLI.LIZ);
                            pushImpl.LIZLLL = c450540Her;
                            if (!c450540Her.d) {
                                c450540Her.d = true;
                                c450540Her.a.sendEmptyMessage(10085);
                            }
                            if (!z) {
                                C450540Her c450540Her2 = pushImpl.LIZLLL;
                                c450540Her2.getClass();
                                c450540Her2.a.sendEmptyMessageDelayed(10089, new Random().nextInt(60000));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    PushServiceManager.get().getIPushStatisticsExternalService().onProcessStart();
                }
            });
        }
        C0HZ3.LJIJJLI.LJI().LJIILIIL(LJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIIIIZZ() {
        PushChannelHelper.LJIIJJI(C0HAY.LIZ);
        Application application = C0HAY.LIZ;
        C0HZS c0hzsLIZIZ = PushChannelHelper.LJIIJJI(application).LIZIZ(10);
        if (c0hzsLIZIZ != 0 && c0hzsLIZIZ.isPushAvailable(application, 10) && (c0hzsLIZIZ instanceof C0HVD)) {
            try {
                return ((C0HVD) c0hzsLIZIZ).requestOpNotificationPermission(10);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.thi2.BaseChannelHelper", "requestNotificationPermissionBySysAlertForOp", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJ("PushChannelHelper", O.C("requestNotificationPermissionBySysAlertForOp error", Log.getStackTraceString(th)));
            }
        }
        C0HZA.LJIIIZ("PushChannelHelper", "requestNotificationPermissionBySysAlertForOp is not support on cur device");
        return false;
    }

    public final void LJIIJ() {
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        C0HZ1 c0hz1 = (C0HZ1) c0hz3.LJIIJ();
        synchronized (c0hz1) {
            if (c0hz1.e) {
                return;
            }
            if (!ToolUtils.LJJIFFI(c0hz1.b)) {
                return;
            }
            c0hz1.e = true;
            c0hz1.LJJ();
            if (c0hz1.d) {
                return;
            }
            c0hz1.d = true;
            C0HZA.LIZIZ("NON_MAIN_PROCESS_START_CONTROL", "ProcessManagerService-->startNonMainProcess");
            C0HZA.LIZIZ("NON_MAIN_PROCESS_START_CONTROL", "ProcessManagerService-->startNonMainProcess: enableMessageReceiver");
            C0HK2 c0hk2LIZIZ = C443360HJz.LIZJ(c0hz1.b).LIZIZ();
            if (c0hk2LIZIZ != null) {
                c0hk2LIZIZ.LIZIZ();
            }
            C0HZA.LIZIZ("NON_MAIN_PROCESS_START_CONTROL", "ProcessManagerService-->startNonMainProcess: start MessageLogClientManager");
            Context context = c0hz1.b;
            if (ToolUtils.LJJIFFI(context)) {
                C0HAP.LJ(context);
            }
            C0HZA.LIZIZ("NON_MAIN_PROCESS_START_CONTROL", "ProcessManagerService-->startNonMainProcess: start old redbadge pull strategy");
            C0HZA.LIZIZ("NON_MAIN_PROCESS_START_CONTROL", "ProcessManagerService-->startNonMainProcess: try register mi_push and u_m if needed");
            C0HZ2 c0hz2LJIILJJIL = c0hz3.LJIILJJIL();
            Context context2 = c0hz1.b;
            c0hz2LJIILJJIL.LIZJ(6, context2);
            c0hz2LJIILJJIL.LIZJ(1, context2);
            c0hz3.LJIILJJIL().LIZLLL(context2);
        }
    }

    public final void LIZJ() {
        if (this.LIZIZ.getAndSet(true)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initOnApplication , cur process is ");
        sb.append(LIZIZ().LJIIIIZZ);
        C0HZA.LJI("BDPush", StringBuilderCache.release(sb));
        final C446560HWh c446560HWhLIZIZ = C446560HWh.LIZIZ();
        c446560HWhLIZIZ.getClass();
        C447790HaQ c447790HaQ = C447790HaQ.LJJJJIZL;
        final Application application = c447790HaQ.LIZ;
        boolean z = c447790HaQ.LJJIIZ;
        final String str = c447790HaQ.LJJIIZI;
        C0HZA.LIZJ = z;
        if (!TextUtils.isEmpty(str) && C0HZA.LJ == null) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0I1o
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (C0HZA.LJ == null) {
                        C0HZA.LJ = ALog.createInstance(str, new ALogConfig.Builder(application).build());
                    }
                }
            });
        }
        if (TextUtils.isEmpty(C0HZA.LIZLLL)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BDPush-");
            sb2.append(ToolUtils.LJIIJ(application));
            C0HZA.LIZLLL = StringBuilderCache.release(sb2);
        }
        C0HAY.LIZ(C447790HaQ.LJJJJIZL.LIZ);
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HCU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C442440HGl.LIZIZ().LIZJ(C447790HaQ.LJJJJIZL.LIZ);
            }
        });
        C447790HaQ c447790HaQ2 = C447790HaQ.LJJJJIZL;
        if (!c447790HaQ2.LJJIL) {
            C0HYD c0hyd = new C0HYD(c447790HaQ2);
            C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
            c0hz3.LIZIZ = C447790HaQ.LJJJJIZL;
            c0hz3.LIZJ = c0hyd;
            PushCommonSupport.getInstance().getPushConfigurationService().injectConfiguration(C447790HaQ.LJJJJIZL.LIZ());
            PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCost();
        } else {
            C0HKM.LIZIZ(IPushCommonInitConfigProvider.class, new IPushCommonInitConfigProvider() { // from class: X.0HBg
                @Override // com.bytedance.common.push.interfaze.IPushCommonInitConfigProvider
                public final PushCommonConfiguration getConfiguration() {
                    return C447790HaQ.LJJJJIZL.LIZ();
                }

                @Override // com.bytedance.common.push.interfaze.IPushCommonInitConfigProvider
                public final List<IMethodObserver> getMethodObservers() {
                    ArrayList arrayList = new ArrayList();
                    if (ToolUtils.LJJIFFI(C447790HaQ.LJJJJIZL.LIZ)) {
                        arrayList.add(PushServiceManager.get().getPushExternalService().getIMultiProcessMonitor());
                    }
                    arrayList.add(C0HBG.LIZ());
                    return arrayList;
                }
            });
        }
        C0HZ3 c0hz32 = C0HZ3.LJIJJLI;
        c0hz32.LJIILIIL().initOnApplication(C447790HaQ.LJJJJIZL.LIZ);
        C0HZA.LIZ = C447790HaQ.LJJJJIZL.LJFF;
        C0HZA.LIZIZ = C447790HaQ.LJJJJIZL.LJI;
        C447790HaQ c447790HaQ3 = C447790HaQ.LJJJJIZL;
        if (!c447790HaQ3.LJJIL) {
            if (!TextUtils.isEmpty(c447790HaQ3.LJIILJJIL)) {
                C441060HBd.LIZ = C447790HaQ.LJJJJIZL.LJIILJJIL;
            }
            ToolUtils.LIZ = C447790HaQ.LJJJJIZL.LJIIIIZZ;
        }
        C0HKM.LIZIZ(C0HAC.class, new C0HAC() { // from class: X.0HBc
            @Override // X.C0HAC
            public final void tryInit() {
                C0HAY.LIZ(C447790HaQ.LJJJJIZL.LIZ);
            }
        });
        C0HKM.LIZIZ(C0HBU.class, new C0HBU() { // from class: X.0HK1
            @Override // X.C0HBU
            public final void LJJIJ() {
            }

            @Override // X.C0HBU
            public final void LJJJJJL() {
            }

            @Override // X.C0HBU
            public final void LJIILL() {
            }

            @Override // X.C0HBU
            public final Map<String, String> getHttpCommonParams() {
                return C0HZ3.LJIJJLI.LIZIZ();
            }

            @Override // X.C0HBU
            public final boolean LJJLJLI() {
                C0HK2 c0hk2LIZIZ = C443360HJz.LIZJ(C447790HaQ.LJJJJIZL.LIZ).LIZIZ();
                if (c0hk2LIZIZ != null) {
                    return c0hk2LIZIZ.LIZLLL();
                }
                return true;
            }

            @Override // X.C0HBU
            public final boolean LJIIIIZZ() {
                Application application2 = C447790HaQ.LJJJJIZL.LIZ;
                if (ToolUtils.LJJIFFI(application2)) {
                    if (((PushOnlineSettings) C0HTK.LIZ(C447790HaQ.LJJJJIZL.LIZ, PushOnlineSettings.class)).LJJIIZ()) {
                        return true;
                    }
                    if (!((PushOnlineSettings) C0HTK.LIZ(C447790HaQ.LJJJJIZL.LIZ, PushOnlineSettings.class)).LJIIIIZZ() || !C0HI4.LJIIJ()) {
                        return false;
                    }
                    return true;
                }
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(application2, "push_multi_process_config", 0);
                if (sharedPreferences.getBoolean("remove_auto_boot_v2", false)) {
                    return true;
                }
                if (!sharedPreferences.getBoolean("need_control_miui_flares_v2", true) || !C0HI4.LJIIJ()) {
                    return false;
                }
                return true;
            }

            @Override // X.C0HBU
            public final void LJJLIIIJLJLI(Bundle bundle) {
                if (TextUtils.isEmpty("red_badge_show")) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    for (String str2 : bundle.keySet()) {
                        jSONObject.put(str2, bundle.get(str2));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.leg.MessageData$2", "oev3", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                onEventV3("red_badge_show", jSONObject);
            }

            @Override // X.C0HBU
            public final void onEventV3(String str2, JSONObject jSONObject) {
                C0HK3 c0hk3 = C447790HaQ.LJJJJIZL.LJIIL;
                if (c0hk3 != null) {
                    c0hk3.onEventV3(str2, jSONObject);
                }
            }

            @Override // X.C0HBU
            public void onEvent(Context context, String str2, String str3, String str4, long j, long j2, JSONObject jSONObject) {
                C0HK3 c0hk3 = C447790HaQ.LJJJJIZL.LJIIL;
                if (c0hk3 != null) {
                    c0hk3.onEvent(context, str2, str3, str4, j, j2, jSONObject);
                }
            }
        });
        C0HKM.LIZIZ(InterfaceC445880HTr.class, new InterfaceC445880HTr() { // from class: X.0Gvu
            public final Map<Long, Pair<PushBody, Integer>> a = new ConcurrentHashMap();

            @Override // X.InterfaceC445880HTr
            public final int LJJJJ(PushBody pushBody) {
                if (pushBody == null) {
                    return 0;
                }
                Pair pair = (Pair) ((ConcurrentHashMap) this.a).get(Long.valueOf(pushBody.b));
                if (pair == null) {
                    return 0;
                }
                return ((Integer) pair.second).intValue();
            }

            @Override // X.InterfaceC445880HTr
            public final PushBody LJLIIL(long j) {
                Pair pair = (Pair) ((ConcurrentHashMap) this.a).get(Long.valueOf(j));
                if (pair != null) {
                    return (PushBody) pair.first;
                }
                return null;
            }

            @Override // X.InterfaceC445880HTr
            public final boolean LJJLJ(String str2) {
                Object obj;
                Iterator it = ((ConcurrentHashMap) this.a).entrySet().iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) ((Map.Entry) it.next()).getValue();
                    if (pair != null && (obj = pair.first) != null && TextUtils.equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((PushBody) obj).k), str2)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.InterfaceC445880HTr
            public final void LJJJJZ(int i, PushBody pushBody) {
                ((ConcurrentHashMap) this.a).put(Long.valueOf(pushBody.b), new Pair(pushBody, Integer.valueOf(i)));
            }
        });
        C0HKM.LIZIZ(IAccountService.class, C447790HaQ.LJJJJIZL.LJIJJLI);
        C0HKM.LIZIZ(C0HRI.class, new C0HRI() { // from class: X.0HIH
            public final C0HII a = new C0HBJ<SDKMonitor>() { // from class: X.0HII
                @Override // X.C0HBJ
                public final SDKMonitor create(Object[] objArr) {
                    SDKMonitorUtils.setDefaultReportUrl("3405", Collections.singletonList("https://mon.snssdk.com/monitor/collect/"));
                    SDKMonitorUtils.setConfigUrl("3405", Collections.singletonList("https://mon.snssdk.com/monitor/appmonitor/v2/settings"));
                    return SDKMonitorUtils.getInstance("3405");
                }
            };

            @Override // X.C0HRI
            public final void ensureNotReachHere() {
            }

            @Override // X.C0HRI
            public final void onUserActive() throws JSONException {
                C447790HaQ c447790HaQLIZJ = C0HZ3.LJIJJLI.LIZJ();
                JSONObject jSONObject = new JSONObject();
                try {
                    HashMap map = new HashMap();
                    C441120HBj.LIZIZ().LIZJ(map);
                    jSONObject.put("device_id", map.get("device_id"));
                    jSONObject.put("host_aid", c447790HaQLIZJ.LIZIZ);
                    jSONObject.put("sdk_version", "3.9.17-rc.0-bugfix");
                    jSONObject.put("channel", c447790HaQLIZJ.LJII);
                    jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, c447790HaQLIZJ.LJ);
                    jSONObject.put("update_version_code", c447790HaQLIZJ.LIZLLL);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.mon.PushSDKMonitor", "onUserActive", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                SDKMonitorUtils.initMonitor(C0HAY.LIZ, "3405", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0HBf
                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public final String getSessionId() {
                        return null;
                    }

                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public final Map<String, String> getCommonParams() {
                        Map<String, String> httpCommonParams = ((C0HBU) C0HKM.LIZ(C0HBU.class)).getHttpCommonParams();
                        httpCommonParams.put("oversea", "0");
                        httpCommonParams.remove("aid");
                        return httpCommonParams;
                    }
                });
            }

            @Override // X.C0HRI
            public final void monitorStatusAndDuration(String str2, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                get(new Object[0]).monitorStatusAndDuration(str2, i, jSONObject, jSONObject2);
            }

            @Override // X.C0HRI
            public final void monitorEvent(String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                JSONObject jSONObject4;
                String str3;
                if (jSONObject == null) {
                    jSONObject4 = new JSONObject();
                } else {
                    jSONObject4 = jSONObject;
                }
                try {
                    C0HZB.LIZIZ().getClass();
                    jSONObject4.put("ab_tag", C0HZB.LIZLLL().LJJJLZIJ());
                    jSONObject4.put(Constants.PHONE_BRAND, Build.BRAND.toLowerCase(Locale.ROOT));
                    if (C0HI4.LJIIIIZZ()) {
                        str3 = "harmony";
                    } else {
                        str3 = "android";
                    }
                    jSONObject4.put("os_detail_type", str3);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.mon.PushSDKMonitor", "moe", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (C0HZA.LIZ) {
                    JSONObject jSONObject5 = new JSONObject();
                    try {
                        jSONObject5.put("service_name", str2);
                        jSONObject5.put("category", jSONObject);
                        jSONObject5.put("metric", jSONObject2);
                        jSONObject5.put(MiPushMessage.KEY_EXTRA, jSONObject3);
                        C0HZA.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.pus.mon.PushSDKMonitor", "moe", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    }
                }
                get(new Object[0]).monitorEvent(str2, jSONObject4, jSONObject2, jSONObject3);
            }
        });
        C0HZ3.LJIIZILJ().init();
        if (PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCost() && ToolUtils.LJJIFFI(C447790HaQ.LJJJJIZL.LIZ)) {
            if (((C0HZ1) c0hz32.LJIIJ()).c == ToolUtils.LJII(C447790HaQ.LJJJJIZL.LIZ)) {
                c446560HWhLIZIZ.LIZ = true;
            }
        }
        if (!C447790HaQ.LJJJJIZL.LJJJ) {
            C446560HWh.LIZJ();
        }
        if (!ToolUtils.LJJIIZ(C447790HaQ.LJJJJIZL.LIZ)) {
            C446560HWh.LIZLLL();
        } else {
            PushServiceManager.get().getIAllianceService().doAfterProcessIsolationProtected(new Runnable() { // from class: X.0HZW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c446560HWhLIZIZ.getClass();
                    C446560HWh.LIZLLL();
                }
            });
        }
        if (ToolUtils.LJJIFFI(C447790HaQ.LJJJJIZL.LIZ)) {
            C447790HaQ c447790HaQ4 = C447790HaQ.LJJJJIZL;
            if (c447790HaQ4.LJIJJ) {
                AliveOnlineSettings aliveOnlineSettings = (AliveOnlineSettings) C0HTK.LIZ(c447790HaQ4.LIZ, AliveOnlineSettings.class);
                aliveOnlineSettings.LLIIJLIL();
                aliveOnlineSettings.LJJJJIZL();
                aliveOnlineSettings.LLIIIJ();
                aliveOnlineSettings.LJLLLLLL();
            }
            if (!C447790HaQ.LJJJJIZL.LJJJIL) {
                c446560HWhLIZIZ.LJFF();
            }
            if (C447790HaQ.LJJJJIZL.LJJIJIL) {
                C0HZT c0hzt = (C0HZT) c0hz32.LJIIL();
                c0hzt.getClass();
                ActivityLifecycleObserver.getIns().addActivityLifeCycleListener(c0hzt.LIZIZ);
                if (!ActivityLifecycleObserver.getIns().isBackGround()) {
                    ThreadPlus.submitRunnable(new C0HZJ(c0hzt));
                }
            }
            PushServiceManager.get().getIPermissionBootExternalService().initOnApplication();
            if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.optUidChangeByHostInvoke()) {
                if (PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCostV2()) {
                    C449200Hch.LIZ().LIZIZ(c0hz32, C447790HaQ.LJJJJIZL.LJIJJLI);
                } else {
                    C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HZK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C449200Hch.LIZ().LIZIZ(C0HZ3.LJIJJLI, C447790HaQ.LJJJJIZL.LJIJJLI);
                        }
                    });
                }
            }
        } else if (ToolUtils.LJJIII(C447790HaQ.LJJJJIZL.LIZ)) {
            C443360HJz.LIZJ(C447790HaQ.LJJJJIZL.LIZ).LIZ();
        } else {
            String strLJIIIIZZ = ToolUtils.LJIIIIZZ(C447790HaQ.LJJJJIZL.LIZ);
            if (strLJIIIIZZ != null && strLJIIIIZZ.endsWith(":pushservice")) {
                ToolUtils.LIZLLL = Boolean.FALSE;
                final C447790HaQ c447790HaQ5 = C447790HaQ.LJJJJIZL;
                C0HZA.LIZIZ("ProcessLifeCycleObserver", "init of push service process");
                C0HD7.LIZ(new Runnable() { // from class: X.0HZ8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C0HZ2 c0hz2LJIILJJIL = C0HZ3.LJIJJLI.LJIILJJIL();
                        c0hz2LJIILJJIL.getClass();
                        final Application application2 = C0HAY.LIZ;
                        C0HZ2.LIZ(application2);
                        try {
                            ((LocalSettings) C0HTK.LIZ(application2, LocalSettings.class)).registerValChanged(application2, "ali_push_type", "integer", new IDataChangedListener() { // from class: X.0HZZ
                                @Override // com.bytedance.push.settings.IDataChangedListener
                                public final void onChange() {
                                    C0HZ2 c0hz2 = c0hz2LJIILJJIL;
                                    Context context = application2;
                                    c0hz2.getClass();
                                    C0HZ2.LIZ(context);
                                }
                            });
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.pus.SenderService", "registerAliPushObserver", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        C443360HJz.LIZJ(c447790HaQ5.LIZ).LIZ();
                    }
                });
            }
        }
        LJ = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("init time cost:");
        sb3.append(LJ);
        C0HZA.LIZIZ("BDPush", StringBuilderCache.release(sb3));
        if (!LIZIZ().LJJIZ) {
            LIZLLL();
        }
    }

    public final boolean LIZ(Context context) {
        String str;
        String str2;
        String strAllowHwCustomSysAlertDialog = PushServiceManager.get().getIPermissionBootExternalService().allowHwCustomSysAlertDialog(context);
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.equals(strAllowHwCustomSysAlertDialog, ProfileManager.VERSION)) {
                str = "success";
            } else {
                str = strAllowHwCustomSysAlertDialog;
            }
            jSONObject.put("availability", str);
            if (C0HI4.LJIIIIZZ()) {
                str2 = "harmony";
            } else {
                str2 = "android";
            }
            jSONObject.put("os_detail_type", str2);
            String strLIZ = C0HI4.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                jSONObject.put("extra_rom_version", strLIZ);
            }
            jSONObject.put("dialog_type", "hw");
            jSONObject.put("device_manufacturer", Build.MANUFACTURER.toLowerCase());
            PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_custom_sys_dialog_availability", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.PushImpl", "allowHwCustomSysAlertDialog", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF(PushImpl.class.getName(), "error ", th);
        }
        return TextUtils.equals(strAllowHwCustomSysAlertDialog, ProfileManager.VERSION);
    }

    public final GoogleCustomSysAlertDialogStatus LJII(Context context) {
        String str;
        GoogleCustomSysAlertDialogStatus googleCustomSysAlertDialogStatusAllowGoogleCustomSysAlertDialog = PushServiceManager.get().getIPermissionBootExternalService().allowGoogleCustomSysAlertDialog(context);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sys_permission_enable", C0HI4.LIZLLL("persist.sys.permission.enable"));
            int i = Build.VERSION.SDK_INT;
            jSONObject.put("android_security_patch", Build.VERSION.SECURITY_PATCH);
            jSONObject.put("availability", googleCustomSysAlertDialogStatusAllowGoogleCustomSysAlertDialog.supportReason);
            if (C0HI4.LJIIIIZZ()) {
                str = "harmony";
            } else {
                str = "android";
            }
            jSONObject.put("os_detail_type", str);
            String strLIZ = C0HI4.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                jSONObject.put("extra_rom_version", strLIZ);
            }
            jSONObject.put("dialog_type", "google");
            jSONObject.put("device_manufacturer", Build.MANUFACTURER.toLowerCase());
            jSONObject.put("os_api", i);
            jSONObject.put("rom_version", C0HI4.LIZJ);
            PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_custom_sys_dialog_availability", jSONObject);
            return googleCustomSysAlertDialogStatusAllowGoogleCustomSysAlertDialog;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.PushImpl", "preCheckGoogleCustomSysAlertDialogStatus", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF(PushImpl.class.getName(), "error ", th);
            return googleCustomSysAlertDialogStatusAllowGoogleCustomSysAlertDialog;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011b A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02b3 A[Catch: all -> 0x02c7, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x02c7, blocks: (B:85:0x0291, B:87:0x0297, B:91:0x02b3), top: B:149:0x0291, outer: #0 }] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.util.Map r13) {
        /*
            Method dump skipped, instructions count: 1290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.push.PushImpl.LJIIIZ(java.util.Map):void");
    }

    public final void LJI(long j, final JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("id", j);
            jSONObject.put("timestamp", ToolUtils.LJFF());
            ThreadPlus.runOnChildThread(new Runnable() { // from class: com.bytedance.push.PushImpl.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0HZ3.LJIJJLI.LIZ();
                    FeatureCollectionHelper.getInstance(PushImpl.this.LIZIZ().LIZ).getFeatureForEventReport(new IFeatureCallBack() { // from class: com.bytedance.push.PushImpl.5.1
                        @Override // com.bytedance.android.service.manager.push.client.intelligence.IFeatureCallBack
                        public void onFeatureCallBack(JSONObject jSONObject2) throws JSONException {
                            if (jSONObject2 != null) {
                                try {
                                    jSONObject.put("client_feature", jSONObject2);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.pus.PushImpl$5$1", "onFeatureCallBack", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                            C0HZ3.LJIJJLI.LJII().onEventV3("push_clear_ug", jSONObject);
                        }
                    }, "event_push_clear_ug");
                }
            });
            C0HZ3.LJIJJLI.LJIILL().onNotificationDelete(j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.PushImpl", "onNotificationDelete", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LJFF(String str, String str2, boolean z) {
        PushServiceManager.get().getIPermissionBootExternalService().onNotificationPermissionDialogClickResult(str, "host", 0, 0, z, str2, ToolUtils.LIZLLL(C0HAY.LIZ), null);
    }

    public final void LJ(int i, int i2, Intent intent) {
        PushChannelHelper pushChannelHelperLJIIJJI = PushChannelHelper.LJIIJJI(C0HAY.LIZ);
        pushChannelHelperLJIIJJI.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onActivityResult]curSysPushAdapter:");
        sb.append(pushChannelHelperLJIIJJI.LIZJ);
        C0HZA.LIZIZ("PushChannelHelper", StringBuilderCache.release(sb));
        C0HVD c0hvd = pushChannelHelperLJIIJJI.LIZJ;
        if (c0hvd != null) {
            c0hvd.onActivityResult(i, i2, intent);
        }
    }

    public final void LJIIL(Context context, PushBody pushBody, boolean z, JSONObject jSONObject) {
        ((PushMsgHandler) C0HZ3.LJIJJLI.LJIIJJI()).LJIIJJI(context, pushBody, z, jSONObject);
    }

    public final void LJIIJJI(long j, Context context, String str, String str2, JSONObject jSONObject, boolean z) {
        ((PushMsgHandler) C0HZ3.LJIJJLI.LJIIJJI()).LJIIJ(context, j, str, str2, z, jSONObject, false);
    }
}
