package com.ss.android.ugc.aweme.legoImp.task.crash;

import X.C0H2B;
import X.InterfaceC2371021Hkv;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.legoImp.task.crash.SmartProtectorCallbackImpl;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedUnifiedSettingRequest;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class SmartProtectorCallbackImpl implements InterfaceC2371021Hkv {
    public Context context;

    @Override // X.InterfaceC2371021Hkv
    public String getDid() {
        return TeaAgent.getServerDeviceId();
    }

    public boolean nightMode() {
        return TiktokSkinHelper.isNightMode();
    }

    @Override // X.InterfaceC2371021Hkv
    public String getUid() {
        return AccountProxyService.userService().getCurUserId();
    }

    @Override // X.InterfaceC2371021Hkv
    public boolean isAppForeground() {
        try {
            return ActivityLifeObserver.getInstance().isForeground();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.cr.sma17", "isappfor3", "java/lang/Throwable", ProfileManager.VERSION);
            if (ActivityStack.getTopActivity() != null) {
                return true;
            }
            return false;
        }
    }

    public SmartProtectorCallbackImpl(Context context) {
        this.context = context;
    }

    @Override // X.InterfaceC2371021Hkv
    public void clearData(String[] strArr) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("config_center_repo", 1).clear();
            int i = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("config_center_repo_single_copy", 0).clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("settings_data_repo", 1).clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("abtest_data_repo", 1).clear();
            String[] strArr2 = {"activity_local.sp", "ttlive_setting_extra", "ttlive_sdk_shared_pref_cache_v2", "ttlive_sdk_shared_pref_cache", "annie_setting_sp"};
            String parent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.context).getParent();
            if (parent.endsWith("com.ss.android.ugc.aweme.lite")) {
                int i2 = 0;
                do {
                    File file = new File(String.format("%s/shared_prefs/%s.xml", parent, strArr2[i2]));
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    i2++;
                } while (i2 < 5);
            } else {
                do {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(strArr2[i], 1).clear();
                    i++;
                } while (i < 5);
            }
            LuckyDogSDK.clearLocalStorage();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.cr.sma17", "cled", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC2371021Hkv
    public void report(String str, JSONObject jSONObject) {
        eventV3(this.context, str, jSONObject);
    }

    @Override // X.InterfaceC2371021Hkv
    public void reportException(int i, Throwable th) {
        Ensure.ensureNotReachHereWithLogType("LOG_TYPE_SMART_PROTECTOR_EXCEPTION", th, String.format("SmartProtected stage: %d", Integer.valueOf(i)));
    }

    @Override // X.InterfaceC2371021Hkv
    public void loge(String str, String str2, int i) {
        if ((i & 2) == 2) {
            ALog.e(str, str2);
        }
    }

    @Override // X.InterfaceC2371021Hkv
    public void logi(String str, String str2, int i) {
        if ((i & 2) == 2) {
            ALog.i(str, str2);
        }
    }

    @Override // X.InterfaceC2371021Hkv
    public void rollBackABAndSettings(JsonObject jsonObject, long j, boolean z) {
        new CombinedUnifiedSettingRequest();
        CombinedUnifiedSettingRequest.LJIIIIZZ(jsonObject, null, null, j, z, false);
    }

    public static void eventV3(final Context context, final String str, final JSONObject jSONObject) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0H2B.LJI().LJ(new Runnable() { // from class: X.0in5
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                SmartProtectorCallbackImpl.lambda$eventV3$0(str, jSONObject, jCurrentTimeMillis, context);
            }
        });
        ApmAgent.monitorEvent(str, new JSONObject(), jSONObject, null);
    }

    @Override // X.InterfaceC2371021Hkv
    public void loge(String str, String str2, Throwable th, int i) {
        if ((i & 2) == 2) {
            ALog.e(str, str2, th);
        }
    }

    public static /* synthetic */ void lambda$eventV3$0(String str, JSONObject jSONObject, long j, Context context) throws JSONException {
        if (!StringUtils.isEmpty(str)) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("_event_v3", 1);
                jSONObject.put("event_v3_reserved_field_time_stamp", j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.cr.sma17", "lam90v3$", "org/json/JSONException", ProfileManager.VERSION);
            }
            AppLog.onEvent(context, "event_v3", str, (String) null, 0L, 0L, jSONObject);
        }
    }

    @Override // X.InterfaceC2371021Hkv
    public void reportStack(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                if ("java".equals(str2)) {
                    EventUploadQueue.enqueue(EventBody.wrapEnsure(new StackTraceElement(str2, str2, "reportStack.java", 1), str3, str, "threadname", true, "EnsureNotReachHere", str4));
                } else {
                    EventUploadQueue.enqueue(EventBody.wrapNativeEnsure(null, str3, str, "threadname", str4));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.cr.sma17", "rsta4", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
