package com.ss.android.common.applog;

import X.C0H2B;
import X.C21653419hx;
import X.C21669919kc;
import X.InterfaceC21655219iF;
import android.accounts.Account;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class TeaAgent {
    public static void onAppQuit() {
        AppLog.onAppQuit();
    }

    public static void onQuit() {
        AppLog.onQuit();
    }

    public static void tryWaitDeviceInit() {
        AppLog.tryWaitDeviceInit();
    }

    public static String getAbSDKVersion() {
        return AppLog.getAbSDKVersion();
    }

    public static String getAppVersionMinor() {
        return AppLog.getAppVersionMinor();
    }

    public static String getClientUDID() {
        return AppLog.getClientId();
    }

    public static JSONObject getHeaderCopy() {
        return AppLog.getHeaderCopy();
    }

    public static String getInstallId() {
        return AppLog.getInstallId();
    }

    public static String getServerDeviceId() {
        return AppLog.getServerDeviceId();
    }

    public static String getSessionKey() {
        return AppLog.getSessionKey();
    }

    public static void activeUser(Context context) {
        AppLog.activeUser(context);
    }

    public static void addSessionHook(InterfaceC21655219iF interfaceC21655219iF) {
        AppLog.addSessionHook(interfaceC21655219iF);
    }

    public static void getSSIDs(Map<String, String> map) {
        AppLog.getSSIDs(map);
    }

    public static void onActivityCreate(String str) {
        AppLog.onActivityCreate(str);
    }

    public static void registerGlobalEventCallback(GlobalEventCallback globalEventCallback) {
        AppLog.registerGlobalEventCallback(globalEventCallback);
    }

    public static void removeSessionHook(InterfaceC21655219iF interfaceC21655219iF) {
        AppLog.removeSessionHook(interfaceC21655219iF);
    }

    public static void setAbSDKVersion(String str) {
        AppLog.setAbSDKVersion(str);
    }

    public static void setAppVersionMinor(String str) {
        AppLog.setAppVersionMinor(str);
    }

    public static void setConfigUpdateListener(AppLog.ConfigUpdateListenerEnhanced configUpdateListenerEnhanced) {
        AppLog.setConfigUpdateListener(configUpdateListenerEnhanced);
    }

    public static void setDefaultUserAgent(String str) {
        AppLog.setDefaultUserAgent(str);
    }

    public static void setSessionHook(InterfaceC21655219iF interfaceC21655219iF) {
        AppLog.setSessionHook(interfaceC21655219iF);
    }

    public static void setSessionKey(String str) {
        AppLog.setSessionKey(str);
    }

    public static String getSigHash(Context context) {
        return AppLog.getSigHash(context);
    }

    public static void onActivityCreate(Context context) {
        AppLog.onActivityCreate(context);
    }

    public static void onPause(Context context) {
        AppLog.onPause(context);
    }

    public static void onResume(Context context) {
        AppLog.onResume(context);
    }

    public static void init(C21653419hx c21653419hx) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config");
        sb.append("can not be null");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void onTaskPause(Context context) {
        final C21669919kc c21669919kcLIZIZ = C21669919kc.LIZIZ(context);
        c21669919kcLIZIZ.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0H2B.LJI().LJ(new Runnable() { // from class: X.19kg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21661019jB c21661019jB;
                if (c21669919kcLIZIZ.LIZIZ) {
                    c21669919kcLIZIZ.LIZIZ = false;
                    C21669919kc c21669919kc = c21669919kcLIZIZ;
                    if (c21669919kc.LIZJ && (c21661019jB = c21669919kc.LJ) != null) {
                        c21661019jB.LJI = jCurrentTimeMillis;
                        C0H2B c0h2bLJI = C0H2B.LJI();
                        RunnableC21671219kp runnableC21671219kp = c21669919kcLIZIZ.LJIIIZ;
                        if (runnableC21671219kp != null) {
                            c0h2bLJI.removeCallbacks(runnableC21671219kp);
                            c0h2bLJI.LJII().postDelayed(runnableC21671219kp, 15000L);
                        } else {
                            c0h2bLJI.getClass();
                        }
                        C21669919kc c21669919kc2 = c21669919kcLIZIZ;
                        c21669919kc2.LJI.LIZLLL(c21669919kc2.LJ);
                        QmiHandler.removeMessages2(c21669919kcLIZIZ.LIZ(), 1);
                    }
                }
            }
        });
    }

    public static void onTaskResume(Context context) {
        final C21669919kc c21669919kcLIZIZ = C21669919kc.LIZIZ(context);
        c21669919kcLIZIZ.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0H2B.LJI().LJ(new Runnable() { // from class: X.19kb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!c21669919kcLIZIZ.LIZIZ) {
                    c21669919kcLIZIZ.LIZIZ = true;
                    C21669919kc c21669919kc = c21669919kcLIZIZ;
                    if (c21669919kc.LIZJ) {
                        c21669919kc.LIZ = true;
                        C21661019jB c21661019jB = c21669919kc.LJ;
                        if (c21661019jB == null) {
                            c21669919kc.LJ = new C21661019jB(jCurrentTimeMillis);
                            c21669919kcLIZIZ.LJI.LIZ();
                            C21669919kc c21669919kc2 = c21669919kcLIZIZ;
                            c21669919kc2.LIZJ(c21669919kc2.LJ.LIZIZ);
                            return;
                        }
                        long j = jCurrentTimeMillis - c21661019jB.LJI;
                        if (j <= 15000) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("task time diff ");
                            sb.append(j);
                            sb.append(" , is less than ");
                            sb.append(15000L);
                            sb.append(" so , merge in previous session");
                            StringBuilderCache.release(sb);
                            C0H2B.LJI().removeCallbacks(c21669919kcLIZIZ.LJIIIZ);
                            C21669919kc c21669919kc3 = c21669919kcLIZIZ;
                            C21661019jB c21661019jB2 = c21669919kc3.LJ;
                            c21661019jB2.LJII += j;
                            c21661019jB2.LJI = jCurrentTimeMillis;
                            c21669919kc3.LJI.LIZLLL(c21661019jB2);
                            C21669919kc c21669919kc4 = c21669919kcLIZIZ;
                            c21669919kc4.LIZJ(c21669919kc4.LJ.LIZIZ);
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("task time diff ");
                        sb2.append(j);
                        sb2.append(" , is bigger than ");
                        sb2.append(15000L);
                        sb2.append(" so close current session and create new session");
                        StringBuilderCache.release(sb2);
                        C0H2B.LJI().removeCallbacks(c21669919kcLIZIZ.LJIIIZ);
                        c21669919kcLIZIZ.LJIIIZ.run();
                        c21669919kcLIZIZ.LJ = new C21661019jB(jCurrentTimeMillis);
                        c21669919kcLIZIZ.LJI.LIZ();
                        C21669919kc c21669919kc5 = c21669919kcLIZIZ;
                        c21669919kc5.LIZJ(c21669919kc5.LJ.LIZIZ);
                    }
                }
            }
        });
    }

    public static void clearDidAndIid(Context context, String str) {
        AppLog.clearDidAndIid(context, str);
    }

    public static void setAccount(Context context, Account account) {
        AppLog.setAccount(context, account);
    }

    public static void onEvent(Context context, String str) {
        onEvent(context, "event_v1", str, null, 0L, 0L, false, null);
    }

    public static void onPause(Context context, String str, int i) {
        AppLog.onPause(context, str, i);
    }

    public static void onResume(Context context, String str, int i) {
        AppLog.onResume(context, str, i);
    }

    public static void recordMiscLog(Context context, String str, JSONObject jSONObject) {
        AppLog.recordMiscLog(context, str, jSONObject);
    }

    public static void onEvent(Context context, String str, String str2) {
        onEvent(context, "event_v1", str, str2, 0L, 0L, false, null);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2) {
        onEvent(context, str, str2, str3, j, j2, false, null);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        onEvent(context, str, str2, str3, j, j2, false, jSONObject);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z) {
        onEvent(context, str, str2, str3, j, j2, z, null);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) {
        GlobalProxyLancet.com_bytedance_android_btm_aop_BtmEventLancet_onEvent_com_bytedance_android_atm_impl_hook_AtmAppLogLancet_onEvent(context, str, str2, str3, j, j2, z, jSONObject);
    }
}
