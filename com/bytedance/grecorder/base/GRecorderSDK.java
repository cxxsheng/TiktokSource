package com.bytedance.grecorder.base;

import X.C1799610wp2;
import X.C1799960wpb;
import X.C1799970wpc;
import X.C1799990wpe;
import X.InterfaceC1800110wpq;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.grecorder.base.GRecorderSDK;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class GRecorderSDK {
    public static Context LIZ = null;
    public static boolean LIZIZ = false;
    public static String LIZJ = "default";
    public static String LIZLLL = null;
    public static String LJ = null;
    public static String LJFF = null;
    public static String LJI = null;
    public static String LJII = null;
    public static long customKeyFrameIntervalUs = -1;

    public static boolean isSupportRecord() {
        return true;
    }

    public static boolean isSuggestRecord() {
        if (!LIZIZ) {
            RecorderLog.LIZIZ("GRecorderSDK", "get isSuggestRecord failed, GRecorderSDK has not init.");
            return false;
        }
        return C1799960wpb.LIZ().LJ.LIZ;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [X.0wpa, java.lang.Thread] */
    public static int init(Context context, JSONObject jSONObject) throws JSONException {
        String str;
        if (context != null && jSONObject != null) {
            if (LIZIZ) {
                return 2;
            }
            LIZIZ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GRecorderSDK(0.1.28-rc.4-sc-bugfix-2) init: ");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            RecorderLog.LJI("GRecorderSDK", StringBuilderCache.release(sb));
            LIZ = context.getApplicationContext();
            LIZJ = jSONObject.optString("game_name");
            LIZLLL = jSONObject.optString("did");
            LJ = jSONObject.optString("host_aid");
            LJFF = jSONObject.optString(Constants.EXTRA_KEY_APP_VERSION);
            LJI = jSONObject.optString("update_version_code");
            if (jSONObject.has("channel")) {
                LJII = jSONObject.optString("channel");
            } else {
                if (C1799990wpe.LIZ()) {
                    str = "local_test";
                } else {
                    str = "update_verity";
                }
                LJII = str;
            }
            Context context2 = LIZ;
            String str2 = LIZLLL;
            String str3 = LJ;
            String str4 = LJFF;
            String str5 = LJI;
            String str6 = LJII;
            SDKMonitor sDKMonitor = C1799610wp2.LIZ;
            JSONObject jSONObject2 = new JSONObject();
            if (str2 == null) {
                str2 = "";
            }
            try {
                jSONObject2.put("device_id", str2);
                if (str6 == null) {
                    str6 = "";
                }
                jSONObject2.put("channel", str6);
                jSONObject2.put("sdk_version", "0.1.28-rc.4-sc-bugfix-2");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.gre3.ba.mon.Monitor", "initMonitorSDK", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (str3 == null) {
                str3 = "";
            }
            try {
                jSONObject2.put("host_aid", str3);
                if (str4 == null) {
                    str4 = "";
                }
                jSONObject2.put(Constants.EXTRA_KEY_APP_VERSION, str4);
                if (str5 == null) {
                    str5 = "";
                }
                jSONObject2.put("update_version_code", str5);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.gre3.ba.mon.Monitor", "initMonitorSDK", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            List listAsList = Arrays.asList("https://mon.snssdk.com/monitor/appmonitor/v2/settings", "https://monsetting.toutiao.com/monitor/appmonitor/v2/settings");
            List listAsList2 = Arrays.asList("https://mon.snssdk.com/monitor/collect/", "https://mon.toutiao.com/monitor/collect/", "https://mon.toutiaocloud.com/monitor/collect/", "https://mon.toutiaocloud.net/monitor/collect/");
            SDKMonitorUtils.setConfigUrl("3060", listAsList);
            SDKMonitorUtils.setDefaultReportUrl("3060", listAsList2);
            SDKMonitorUtils.initMonitor(context2, "3060", jSONObject2, null);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.crash.Npth").getMethod("registerSdk", Integer.TYPE, String.class), null, new Object[]{Integer.valueOf("3060"), "0.1.28-rc.4-sc-bugfix-2"});
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.gre3.ba.mon.Monitor", "initNpth", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initNpth:");
                sb2.append(e3.getMessage());
                RecorderLog.LIZIZ("MonitorLog", StringBuilderCache.release(sb2));
            }
            ((CopyOnWriteArrayList) C1799960wpb.LIZ().LIZIZ).add(new InterfaceC1800110wpq() { // from class: X.0wpf
                @Override // X.InterfaceC1800110wpq
                public final void onSettingsUpdate() {
                    RecorderLog.LIZLLL = C1799960wpb.LIZ().LJ.LJFF;
                }
            });
            C1799960wpb c1799960wpbLIZ = C1799960wpb.LIZ();
            if (RecorderLog.LIZJ()) {
                c1799960wpbLIZ.getClass();
                RecorderLog.LIZ("SettingsManager", "refreshSettings");
            }
            if (c1799960wpbLIZ.LIZLLL == null) {
                final C1799970wpc c1799970wpc = c1799960wpbLIZ.LIZJ;
                ?? r1 = new TransmitThread(c1799970wpc) { // from class: X.0wpa
                    public CallbackRunnable _d_p;
                    public final InterfaceC1800150wpu u;

                    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay((IContextGetter) this);
                            LIZLLL();
                        } finally {
                            StackCarrier.restore((IContextGetter) this);
                        }
                    }

                    public final void LIZLLL() throws JSONException, IOException {
                        String str7;
                        try {
                            str7 = "https://is.snssdk.com/service/settings/v3/?caller_name=grecorder_sdk&device_platform=android&package_name=" + GRecorderSDK.LIZ.getPackageName() + "&channel=" + GRecorderSDK.LJII + "&device_id=" + GRecorderSDK.LIZLLL + "&version_code=12892&device_type=" + URLEncoder.encode(Build.MODEL, "UTF-8");
                        } catch (UnsupportedEncodingException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.gre3.ba.set1.set22", "com_bytedance_grecorder_base_settings_SettingRequester_fork_by_async_run", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            str7 = null;
                        }
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("SettingRequester", "Request url = " + str7);
                        }
                        try {
                            HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str7));
                            httpURLConnection.setRequestMethod("GET");
                            httpURLConnection.connect();
                            int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                            if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                                InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                                char[] cArr = new char[1024];
                                StringBuilder sb3 = new StringBuilder();
                                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                while (true) {
                                    int i = inputStreamReader.read(cArr, 0, 1024);
                                    if (i < 0) {
                                        break;
                                    } else {
                                        sb3.append(cArr, 0, i);
                                    }
                                }
                                String string = sb3.toString();
                                RecorderLog.LJ("SettingRequester", "Request result = " + string);
                                JSONObject jSONObject3 = new JSONObject(string);
                                String strOptString = jSONObject3.optString("message");
                                if ("success".equals(strOptString)) {
                                    ((C1799970wpc) this.u).LIZIZ(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(jSONObject3, "data"), "settings"));
                                    return;
                                }
                                RecorderLog.LIZIZ("SettingRequester", "Request failed. Message = " + strOptString);
                                ((C1799970wpc) this.u).LIZ(null);
                                return;
                            }
                            RecorderLog.LIZIZ("SettingRequester", "Request failed. Http code = " + iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                            ((C1799970wpc) this.u).LIZ(null);
                        } catch (Exception e5) {
                            CatcherTrace.reportThrowable(e5, "c.b.gre3.ba.set1.set22", "com_bytedance_grecorder_base_settings_SettingRequester_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                            C1784450wQa.LIZ().getClass();
                            C1784450wQa.LJ(32000, "Request failed.");
                            RecorderLog.ILogger iLogger = RecorderLog.LIZ;
                            if (iLogger != null) {
                                iLogger.e(RecorderLog.LIZLLL("SettingRequester"), "Request failed.", e5);
                            } else {
                                RecorderLog.LIZLLL("SettingRequester");
                            }
                            ((C1799970wpc) this.u).LIZ(e5);
                        }
                    }

                    {
                        super("SettingRequester");
                        this.u = c1799970wpc;
                    }
                };
                c1799960wpbLIZ.LIZLLL = r1;
                ThreadMethodProxy.start(r1);
            }
            return 0;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("paramater illegal: context=");
        sb3.append(context);
        sb3.append(", paramsJson=");
        sb3.append(jSONObject);
        RecorderLog.LIZIZ("GRecorderSDK", StringBuilderCache.release(sb3));
        return 1;
    }
}
