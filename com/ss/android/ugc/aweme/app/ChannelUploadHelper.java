package com.ss.android.ugc.aweme.app;

import X.C0IJF;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ChannelUploadHelper {
    public static volatile String mChannel;
    public static String sDid;

    public static int getMaxPostTime() {
        return 5;
    }

    public static boolean supportReadChannel() {
        if (AppContextManager.INSTANCE.getAppId() == 1128) {
            return true;
        }
        return false;
    }

    public static String getChannel() {
        if (!supportReadChannel()) {
            return "";
        }
        if (TextUtils.isEmpty(mChannel)) {
            mChannel = C0IJF.LJIIL().LJI(AppContextManager.INSTANCE.getApplicationContext(), "pre_install_channel", null);
        }
        return mChannel;
    }

    public static String getSystemRecordChannel() {
        if (!supportReadChannel()) {
            return "";
        }
        if (TextUtils.isEmpty(mChannel)) {
            C0IJF c0ijfLJIIL = C0IJF.LJIIL();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            mChannel = c0ijfLJIIL.LJI(appContextManager.getApplicationContext(), "pre_install_channel", "");
            if (TextUtils.isEmpty(mChannel)) {
                String fileContent = getFileContent();
                if (!TextUtils.isEmpty(fileContent)) {
                    try {
                        String strOptString = new JSONObject(fileContent).optString("channel");
                        mChannel = strOptString;
                        C0IJF.LJIIL().LJIIJJI(appContextManager.getApplicationContext(), "pre_install_channel", strOptString);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.cha7", "gsysreccha2", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return mChannel;
    }

    public static void parseFile() {
        if (!supportReadChannel()) {
            return;
        }
        String fileContent = getFileContent();
        if (!TextUtils.isEmpty(fileContent)) {
            try {
                JSONObject jSONObject = new JSONObject(fileContent);
                String strOptString = jSONObject.optString("channel");
                jSONObject.optString("version");
                jSONObject.optInt("update_version_code");
                jSONObject.optString("product_name");
                mChannel = strOptString;
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                Context applicationContext = appContextManager.getApplicationContext();
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("package", appContextManager.getApplicationContext().getPackageName());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(appContextManager.getAppId());
                sb.append("");
                eventJsonBuilderNewBuilder.addValuePair(Constants.APP_ID, StringBuilderCache.release(sb));
                eventJsonBuilderNewBuilder.addValuePair("app_name", appContextManager.getAppName());
                eventJsonBuilderNewBuilder.addValuePair("device_id", AppLog.getServerDeviceId());
                eventJsonBuilderNewBuilder.addValuePair("system_record_channel", strOptString);
                eventJsonBuilderNewBuilder.addValuePair("channel", appContextManager.getChannel());
                MobClickHelper.onEvent(applicationContext, "pre_install_check", "app_start", "0", 0L, eventJsonBuilderNewBuilder.build());
                C0IJF.LJIIL().LJIIJJI(appContextManager.getApplicationContext(), "pre_install_channel", strOptString);
                reportPreinstallChannelByApi(sDid);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.cha7", "pafi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static String getFileContent() {
        if (!supportReadChannel()) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/data/etc/appchannel");
        String str = File.separator;
        sb.append(str);
        sb.append("oppo_aweme_156_pre_install.config");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/system/etc/appchannel");
        sb2.append(str);
        sb2.append("oppo_aweme_156_pre_install.config");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("/system/etc");
        sb3.append(str);
        sb3.append("oneplus_aweme_156_pre_install.config");
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("/system/etc");
        sb4.append(str);
        sb4.append("meizu_aweme_156_pre_install.config");
        String strRelease4 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("/system/etc");
        sb5.append(str);
        sb5.append("vivo_aweme_183_pre_install.config");
        String strRelease5 = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(getChannelPath("ro.preinstall.path"));
        sb6.append(str);
        sb6.append("vivo_aweme_183_pre_install.config");
        String strRelease6 = StringBuilderCache.release(sb6);
        String miuiChannelPath = getMiuiChannelPath("com.ss.android.ugc.aweme");
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("/system/etc");
        sb7.append(str);
        sb7.append("lenovo_aweme_183_pre_install.config");
        String strRelease7 = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("/system/etc");
        sb8.append(str);
        sb8.append("chuizi_aweme_400_pre_install.config");
        String strRelease8 = StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("/system/etc");
        sb9.append(str);
        sb9.append("aweme_400_pre_install.config");
        String strRelease9 = StringBuilderCache.release(sb9);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("/vendor/etc/cust");
        sb10.append(str);
        sb10.append("letv_aweme_400_pre_install.config");
        String strRelease10 = StringBuilderCache.release(sb10);
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("/system");
        sb11.append(str);
        sb11.append("hisense_aweme_400_pre_install.config");
        String strRelease11 = StringBuilderCache.release(sb11);
        String channelPath = getChannelPath("ro.com.ss.android.ugc.aweme");
        ArrayList arrayList = new ArrayList();
        arrayList.add(strRelease);
        arrayList.add(strRelease2);
        arrayList.add(channelPath);
        arrayList.add(strRelease3);
        arrayList.add(strRelease4);
        arrayList.add(strRelease6);
        arrayList.add(strRelease5);
        arrayList.add(strRelease7);
        arrayList.add(strRelease8);
        arrayList.add(strRelease10);
        arrayList.add(strRelease11);
        arrayList.add(strRelease9);
        if (!TextUtils.isEmpty(miuiChannelPath)) {
            arrayList.add(miuiChannelPath);
        }
        return readTextFile(arrayList);
    }

    public static String getChannelPath(String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.cha7", "gcha2pat", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String getMiuiChannelPath(String str) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.MiuiInit").getMethod("getMiuiChannelPath", String.class), null, new Object[]{str});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.cha7", "gmiucha2pat", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static void reportPreinstallChannelByApi(final String str) {
        if (!supportReadChannel()) {
            return;
        }
        sDid = str;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(mChannel)) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                final String str2 = mChannel;
                normalExecutor.execute(new Runnable(str2, str) { // from class: X.0HmM
                    public static volatile boolean c;
                    public CallbackRunnable _d_p;
                    public final String a;
                    public final String b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        Context applicationContext = appContextManager.getApplicationContext();
                        C0IJF c0ijfLJIIL = C0IJF.LJIIL();
                        if (c0ijfLJIIL.LIZIZ(applicationContext, "report_pre_install_channel", false)) {
                            return;
                        }
                        try {
                            if (c) {
                                return;
                            }
                            c = true;
                            int appId = appContextManager.getAppId();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("device_id", this.b);
                            jSONObject.put("system_record_channel", this.a);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(appId);
                            sb.append("");
                            jSONObject.put(Constants.APP_ID, StringBuilderCache.release(sb));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(System.currentTimeMillis() / 1000);
                            sb2.append("");
                            jSONObject.put("time", StringBuilderCache.release(sb2));
                            JSONObject jSONObject2 = new JSONObject(NetworkUtils.executePost(8192, "https://zlink.toutiao.com/api/preinstall_collect", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8"), NetworkUtils.CompressType.NONE, "application/json", (List<C1A6Y>) null));
                            int iOptInt = jSONObject2.optInt("code", -1);
                            String strOptString = jSONObject2.optString("message");
                            if (iOptInt == 0) {
                                c0ijfLJIIL.LJII(applicationContext, "report_pre_install_channel", true);
                                LIZ("", true);
                            } else {
                                c0ijfLJIIL.LJII(applicationContext, "report_pre_install_channel", false);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("code=");
                                sb3.append(iOptInt);
                                sb3.append(", msg = ");
                                sb3.append(strOptString);
                                LIZ(StringBuilderCache.release(sb3), false);
                            }
                            c = false;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.pre21", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            c0ijfLJIIL.LJII(applicationContext, "report_pre_install_channel", false);
                            LIZ(th.getMessage(), false);
                            c = false;
                        }
                    }

                    {
                        this.a = str2;
                        this.b = str;
                    }

                    public final void LIZ(String str3, boolean z) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("pre_install_channel", this.a);
                            jSONObject.put("result", z);
                            jSONObject.put("failed_reason", str3);
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("yz_channel_report_by_api", jSONObject, "com.ss.android.ugc.aweme.app.PreinstallChannelReporter", "com.ss.android.ugc.aweme.app.PreinstallChannelReporter", "reportPreInstallChannelByApiEvent", "(ZLjava/lang/String;)V", "0");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.pre21", "rpre1ins2cha2bapie", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                });
            } else {
                final String str3 = mChannel;
                new Runnable(str3, str) { // from class: X.0HmM
                    public static volatile boolean c;
                    public CallbackRunnable _d_p;
                    public final String a;
                    public final String b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        Context applicationContext = appContextManager.getApplicationContext();
                        C0IJF c0ijfLJIIL = C0IJF.LJIIL();
                        if (c0ijfLJIIL.LIZIZ(applicationContext, "report_pre_install_channel", false)) {
                            return;
                        }
                        try {
                            if (c) {
                                return;
                            }
                            c = true;
                            int appId = appContextManager.getAppId();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("device_id", this.b);
                            jSONObject.put("system_record_channel", this.a);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(appId);
                            sb.append("");
                            jSONObject.put(Constants.APP_ID, StringBuilderCache.release(sb));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(System.currentTimeMillis() / 1000);
                            sb2.append("");
                            jSONObject.put("time", StringBuilderCache.release(sb2));
                            JSONObject jSONObject2 = new JSONObject(NetworkUtils.executePost(8192, "https://zlink.toutiao.com/api/preinstall_collect", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8"), NetworkUtils.CompressType.NONE, "application/json", (List<C1A6Y>) null));
                            int iOptInt = jSONObject2.optInt("code", -1);
                            String strOptString = jSONObject2.optString("message");
                            if (iOptInt == 0) {
                                c0ijfLJIIL.LJII(applicationContext, "report_pre_install_channel", true);
                                LIZ("", true);
                            } else {
                                c0ijfLJIIL.LJII(applicationContext, "report_pre_install_channel", false);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("code=");
                                sb3.append(iOptInt);
                                sb3.append(", msg = ");
                                sb3.append(strOptString);
                                LIZ(StringBuilderCache.release(sb3), false);
                            }
                            c = false;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.pre21", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            c0ijfLJIIL.LJII(applicationContext, "report_pre_install_channel", false);
                            LIZ(th.getMessage(), false);
                            c = false;
                        }
                    }

                    {
                        this.a = str3;
                        this.b = str;
                    }

                    public final void LIZ(String str32, boolean z) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("pre_install_channel", this.a);
                            jSONObject.put("result", z);
                            jSONObject.put("failed_reason", str32);
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("yz_channel_report_by_api", jSONObject, "com.ss.android.ugc.aweme.app.PreinstallChannelReporter", "com.ss.android.ugc.aweme.app.PreinstallChannelReporter", "reportPreInstallChannelByApiEvent", "(ZLjava/lang/String;)V", "0");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.pre21", "rpre1ins2cha2bapie", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }.run();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x001b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x001b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008b A[Catch: IOException -> 0x00b3, TRY_ENTER, TryCatch #3 {IOException -> 0x00b3, blocks: (B:24:0x0068, B:42:0x008b, B:44:0x0090, B:46:0x0095, B:52:0x00a4, B:54:0x00a9, B:56:0x00ae), top: B:84:0x0068 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0090 A[Catch: IOException -> 0x00b3, TryCatch #3 {IOException -> 0x00b3, blocks: (B:24:0x0068, B:42:0x008b, B:44:0x0090, B:46:0x0095, B:52:0x00a4, B:54:0x00a9, B:56:0x00ae), top: B:84:0x0068 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4 A[Catch: IOException -> 0x00b3, TRY_ENTER, TryCatch #3 {IOException -> 0x00b3, blocks: (B:24:0x0068, B:42:0x008b, B:44:0x0090, B:46:0x0095, B:52:0x00a4, B:54:0x00a9, B:56:0x00ae), top: B:84:0x0068 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9 A[Catch: IOException -> 0x00b3, TryCatch #3 {IOException -> 0x00b3, blocks: (B:24:0x0068, B:42:0x008b, B:44:0x0090, B:46:0x0095, B:52:0x00a4, B:54:0x00a9, B:56:0x00ae), top: B:84:0x0068 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String readTextFile(java.util.List<java.lang.String> r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.ChannelUploadHelper.readTextFile(java.util.List):java.lang.String");
    }
}
