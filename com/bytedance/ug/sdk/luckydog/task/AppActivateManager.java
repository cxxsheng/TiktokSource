package com.bytedance.ug.sdk.luckydog.task;

import O.O;
import X.C20474714xK;
import X.C20475414xR;
import X.C20475514xS;
import X.C20475914xW;
import X.C20476014xX;
import X.C462330Hxs;
import X.InterfaceC204970152f;
import X.RunnableC20474014xD;
import X.RunnableC20474514xI;
import X.RunnableC20474614xJ;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogClipboardConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.model.LuckyDogCrossType;
import com.bytedance.ug.sdk.luckydog.api.model.LuckyDogSchemaBean;
import com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.AppActivateManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class AppActivateManager implements InterfaceC204970152f {
    public String A;
    public final EmptyLifecycleCallback B;
    public volatile boolean a;
    public volatile boolean b;
    public volatile boolean c;
    public final AtomicInteger d;
    public final TransmitHandler e;
    public volatile boolean f;
    public String g;
    public Boolean h;
    public String i;
    public volatile boolean j;
    public volatile boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8130m;
    public final ClipboardSwitchModel mClipboardSwitch;
    public String n;
    public String o;
    public volatile boolean p;
    public boolean q;
    public RunnableC20474614xJ r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f8131t;
    public final AtomicBoolean u;
    public String v;
    public String w;
    public Boolean x;
    public Boolean y;
    public String z;

    public static class ClipboardSwitchModel {
        public boolean isDisableWrite = false;
        public boolean isDisableClear = false;
        public String writeClipboardToast = "";
    }

    @Override // X.InterfaceC204970152f
    public final void onAccountBindUpdate() {
    }

    public static AppActivateManager getInstance() {
        return C20475414xR.LIZ;
    }

    public AppActivateManager() {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.d = atomicInteger;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AppActivateManager_<init>_mHandler");
        this.e = transmitHandler;
        this.p = false;
        this.q = false;
        this.r = null;
        this.mClipboardSwitch = new ClipboardSwitchModel();
        this.u = new AtomicBoolean(false);
        this.v = null;
        this.w = null;
        Boolean bool = Boolean.FALSE;
        this.x = bool;
        this.y = bool;
        this.z = null;
        this.A = "case_schema_reack_install";
        this.B = new EmptyLifecycleCallback() { // from class: X.14xQ
            @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
            public final void onEnterForeground(Activity activity) throws JSONException {
                LuckyDogLogger.i("AppActivateManager", "onEnterForeground onCall");
                if (this.a.f8131t && this.a.f) {
                    this.a.f8131t = false;
                    this.a.handleClipboard();
                }
            }
        };
        this.a = SharePrefHelper.getInstance("luckydog_task_union.prefs").getPref("key_is_reported", bool);
        this.b = SharePrefHelper.getInstance("luckydog_task_union.prefs").getPref("key_is_reported_from_schema", bool);
        atomicInteger.set(SharePrefHelper.getInstance("luckydog_task_union.prefs").getPref("key_read_clipboard_count", 0));
        LifecycleSDK.registerAppLifecycleCallback(this.B);
    }

    public void handleClipboard() throws JSONException {
        List<String> listLIZ;
        String strGroup;
        int iIndexOf;
        String strSubstring = null;
        if (this.b) {
            C20474714xK c20474714xK = C20474714xK.LJIIIIZZ;
            LuckyDogTaskManager.INSTANCE.getClass();
            c20474714xK.LIZIZ(LuckyDogTaskManager.LIZ(), null, "case_cross_clipboard_opt");
            LuckyDogLogger.i("AppActivateManager", "不读取剪切板, mIsReportedReackInstall = true");
            return;
        }
        if (this.d.get() < 1 && !this.f8131t) {
            if (!LifecycleSDK.isAppForeground()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleClipboard return， isForeGround: ");
                sb.append(LifecycleSDK.isAppForeground());
                sb.append(" isPrivacyOK: ");
                sb.append(this.f);
                sb.append(" isAppVisible: ");
                sb.append(LifecycleSDK.isAppVisible());
                LuckyDogLogger.i("AppActivateManager", StringBuilderCache.release(sb));
                this.f8131t = true;
                return;
            }
            C462330Hxs.LJFF("case_cross_clipboard_opt", true);
            LuckyDogApiConfigManager.INSTANCE.getClass();
            ILuckyDogClipboardConfig iLuckyDogClipboardConfig = LuckyDogApiConfigManager.LJII;
            if (iLuckyDogClipboardConfig != null) {
                listLIZ = iLuckyDogClipboardConfig.LIZ();
            } else {
                listLIZ = null;
            }
            SharePrefHelper.getInstance("luckydog_task_union.prefs").setPref("key_read_clipboard_count", this.d.incrementAndGet());
            if (listLIZ != null) {
                LuckyDogLogger.i("AppActivateManager", "extractShortTokenFromClipBoard onCall");
                if (listLIZ.size() <= 0) {
                    LuckyDogLogger.i("AppActivateManager", "strList is empty, return");
                } else {
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[0-9]+->[0-9]+_[^ ]+");
                    for (int i = 0; i < listLIZ.size(); i++) {
                        String str = listLIZ.get(i);
                        LuckyDogLogger.i("AppActivateManager", String.format("read %s from clipboard, try match regex pattern", str));
                        if (!TextUtils.isEmpty(str)) {
                            try {
                                Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str);
                                if (matcher.find()) {
                                    strGroup = matcher.group();
                                    LuckyDogLogger.i("AppActivateManager", String.format("fin match sub string: %s", strGroup));
                                    break;
                                }
                                continue;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.AppActivateManager", "extractShortTokenFromClipBoard", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("extractShortTokenFromClipBoard err, t=");
                                sb2.append(th);
                                LuckyDogLogger.e(StringBuilderCache.release(sb2));
                            }
                        }
                    }
                }
                strGroup = null;
                String strSubstring2 = "";
                if (strGroup != null && checkToAIDMatchSelf(strGroup)) {
                    C20474714xK.LJIIIIZZ.LIZ("case_cross_clipboard_opt");
                    LuckyDogSDKApiManager.getInstance().reportLuckServiceUsed("cross_zone_acquisition_clipboard", "");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("read matched content: ");
                    sb3.append(strGroup);
                    LuckyDogLogger.i("AppActivateManager", StringBuilderCache.release(sb3));
                    if (strGroup.contains("_") && (iIndexOf = strGroup.indexOf("_") + 1) < strGroup.length()) {
                        strSubstring = strGroup.substring(iIndexOf);
                    }
                    C462330Hxs.LJFF("case_cross_clipboard_opt", false);
                    LJI(strSubstring, false);
                    return;
                }
                if (strGroup == null) {
                    LJ("case_cross_clipboard_opt", "not_request", "empty_content", null);
                    return;
                }
                if (strGroup.contains("->") && strGroup.contains("_")) {
                    try {
                        strSubstring2 = strGroup.substring(strGroup.indexOf("->") + 2, strGroup.indexOf("_"));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.ta.AppActivateManager", "getToAid", "java/lang/Throwable", ProfileManager.VERSION);
                        LuckyDogLogger.e("AppActivateManager", th2.getLocalizedMessage(), th2);
                    }
                }
                LJ("case_cross_clipboard_opt", "not_request", "aid_not_match", strSubstring2);
                return;
            }
            return;
        }
        LuckyDogLogger.i("AppActivateManager", String.format("不读取剪切板, 是否延迟(mPendingHandleClipboard): %b, 已读次数(mReadCLipBoardCount): %d", Boolean.valueOf(this.f8131t), Integer.valueOf(this.d.get())));
    }

    public final synchronized void LJFF(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryReportAppActivate() on call; mIsReported = ");
        sb.append(this.a);
        sb.append("; mIsPrivacyOk = ");
        sb.append(this.f);
        LuckyDogLogger.i("AppActivateManager", StringBuilderCache.release(sb));
        if (this.a) {
            return;
        }
        if (!this.f) {
            this.s = true;
        } else {
            LuckyDogApiConfigManager.INSTANCE.execute(new RunnableC20474014xD(this, z));
        }
    }

    public boolean checkToAIDMatchSelf(String str) {
        if (str != null && str.contains("->") && str.contains("_")) {
            try {
                if (Integer.parseInt(str.substring(str.indexOf("->") + 2, str.indexOf("_"))) != LuckyDogApiConfigManager.INSTANCE.getAppId()) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.AppActivateManager", "checkToAIDMatchSelf", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e("AppActivateManager", O.C("func: checkToAIDMatchSelf, error: ", e.getLocalizedMessage()));
            }
        }
        return false;
    }

    @Override // X.InterfaceC204970152f
    public final void onAccountRefresh(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Conditions met: isLogin = ");
        sb.append(z);
        sb.append(", loginPendingCrossToken = ");
        sb.append(this.v);
        sb.append(", mIsReportedReackInstall = ");
        sb.append(this.b);
        LuckyDogLogger.d("AppActivateManager", StringBuilderCache.release(sb));
        if (z && !TextUtils.isEmpty(this.v) && !this.b) {
            LIZ(this.v, this.w, this.z, this.y.booleanValue(), this.A, this.x.booleanValue());
        }
    }

    public static void LIZJ(LuckyDogCrossType luckyDogCrossType, LuckyDogSchemaBean luckyDogSchemaBean) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyActivate called, type: ");
        sb.append(luckyDogCrossType.name());
        LuckyDogLogger.i("AppActivateManager", StringBuilderCache.release(sb));
        C20475514xS c20475514xS = new C20475514xS();
        c20475514xS.LIZ.getClass();
        c20475514xS.LIZ.getClass();
        luckyDogSchemaBean.getActivityId();
        c20475514xS.LIZ.getClass();
        luckyDogSchemaBean.getTargetPage();
        c20475514xS.LIZ.getClass();
        LuckyDogApiConfigManager.INSTANCE.getClass();
    }

    public final void LJI(String str, boolean z) {
        LuckyDogLogger.i("AppActivateManager", String.format("tryReportAppActivateFromClipboard() on call; mIsReportedReackInstall = %b, shortToken = %s mIsPrivacyOk = %b, isReTry = %b, currentThread = %s", Boolean.valueOf(this.b), str, Boolean.valueOf(this.f), Boolean.valueOf(z), ThreadMethodProxy.currentThread().getName()));
        if (TextUtils.isEmpty(str)) {
            LuckyDogLogger.i("AppActivateManager", "shortToken empty return");
            LJ("case_cross_clipboard_opt", "not_request", "token_empty", null);
            return;
        }
        if (this.c) {
            LuckyDogLogger.i("AppActivateManager", "reack install has requested by other path, not request reack install");
            return;
        }
        if (LIZIZ(str, "", "case_cross_clipboard_opt", false, z)) {
            LuckyDogLogger.i("AppActivateManager", "handleDIdEmpty return true, not request reack install");
        } else if (!this.p && this.r == null) {
            LIZLLL("", str, "", false, "case_cross_clipboard_opt", false);
        } else {
            LuckyDogLogger.i("AppActivateManager", "other path is requesting reack install, not request reack install");
            LJ("case_cross_clipboard_opt", "not_request", "is_requesting", null);
        }
    }

    public final void LJII(String str, boolean z) {
        LuckyDogLogger.i("AppActivateManager", String.format("tryReportAppActivateFromLaunchOpt() on call; mIsReportedReackInstall = %b, crossToken = %s mIsPrivacyOk = %b, isReTry = %b, currentThread = %s", Boolean.valueOf(this.b), str, Boolean.valueOf(this.f), Boolean.valueOf(z), ThreadMethodProxy.currentThread().getName()));
        if (TextUtils.isEmpty(str)) {
            LuckyDogLogger.i("AppActivateManager", "crossToken is empty, not request reack install");
        }
        if (this.b) {
            LuckyDogLogger.i("AppActivateManager", "mIsReportedReackInstall is true, not request reack install");
            C20474714xK c20474714xK = C20474714xK.LJIIIIZZ;
            LuckyDogTaskManager.INSTANCE.getClass();
            c20474714xK.LIZIZ(LuckyDogTaskManager.LIZ(), null, "case_cross_broadcast_opt");
            return;
        }
        if (this.c) {
            LuckyDogLogger.i("AppActivateManager", "reack install has requested by other path, not request reack install");
            return;
        }
        if (LIZIZ(str, "", "case_cross_broadcast_opt", false, z)) {
            LuckyDogLogger.i("AppActivateManager", "handleDIdEmpty return true, not request reack install");
        } else if (!this.p && this.r == null) {
            LIZLLL(str, "", "", false, "case_cross_broadcast_opt", z);
        } else {
            LuckyDogLogger.i("AppActivateManager", "other path is requesting reack install, not request reack install");
        }
    }

    public static void LJ(String str, String str2, String str3, String str4) {
        LuckyDogLogger.i("AppActivateManager", String.format("reportActivationClipboard onCall, from: %s, status: %s, reason: %s", str, str2, str3));
        try {
            if ("case_cross_clipboard_opt".equals(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fail_reason", str3);
                jSONObject.put("status", str2);
                if (!TextUtils.isEmpty(str4)) {
                    jSONObject.put("to_aid", str2);
                }
                LuckyDogAppLog.onAppLogEvent("luckydog_activation_clipboard", jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.AppActivateManager", "reportActivationClipboard", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("AppActivateManager", th.getLocalizedMessage(), th);
        }
    }

    public final void LJIIIIZZ(String str, String str2, boolean z, boolean z2) throws JSONException {
        LuckyDogLogger.i("AppActivateManager", String.format("tryReportAppActivateFromSchema() on call; mIsReportedReackInstall = %b, crossToken = %s mIsPrivacyOk = %b, isReTry = %b, currentThread = %s", Boolean.valueOf(this.b), str, Boolean.valueOf(this.f), Boolean.valueOf(z2), ThreadMethodProxy.currentThread().getName()));
        if (!this.b && !TextUtils.isEmpty(str)) {
            if (!this.f) {
                this.j = true;
                this.g = str;
                this.h = Boolean.valueOf(z);
                this.i = str2;
                return;
            }
            if (this.c) {
                LuckyDogLogger.i("AppActivateManager", "reack install has requested by other path, not request reack install");
                return;
            }
            if (LIZIZ(str, str2, "case_schema_reack_install", z, z2)) {
                LuckyDogLogger.i("AppActivateManager", "handleDIdEmpty return true, not request reack install");
                return;
            } else if (!this.p && this.r == null) {
                LIZLLL(str, "", str2, z, "case_schema_reack_install", z2);
                return;
            } else {
                LuckyDogLogger.i("AppActivateManager", "other path is requesting reack install, not request reack install");
                return;
            }
        }
        C20474714xK c20474714xK = C20474714xK.LJIIIIZZ;
        LuckyDogTaskManager.INSTANCE.getClass();
        c20474714xK.LIZIZ(LuckyDogTaskManager.LIZ(), null, "case_schema_reack_install");
    }

    public final boolean LIZIZ(final String str, String str2, final String str3, final boolean z, final boolean z2) {
        long crossReportWaitDidTime;
        if (this.k) {
            return true;
        }
        if (TextUtils.isEmpty(LuckyDogApiConfigManager.INSTANCE.getDeviceId()) && LuckyDogApiConfigManager.LIZ() && !this.u.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("请求reack_install之前检测到没有did, 强制等待, 拉新路径: ");
            sb.append(str3);
            LuckyDogLogger.i("AppActivateManager", StringBuilderCache.release(sb));
            this.o = str3;
            this.k = true;
            this.l = str;
            this.f8130m = z;
            this.n = str2;
            TransmitHandler transmitHandler = this.e;
            Runnable runnable = new Runnable() { // from class: X.14xP
                public CallbackRunnable _d_p;

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                java.lang.NullPointerException
                 */
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    long crossReportWaitDidTime2;
                    if (this.e.k) {
                        this.e.k = false;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("等待 ");
                        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                        luckyDogApiConfigManager.getClass();
                        AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.LJI;
                        if (appExtraConfig != null) {
                            crossReportWaitDidTime2 = appExtraConfig.getCrossReportWaitDidTime();
                        } else {
                            crossReportWaitDidTime2 = 2000;
                        }
                        sb2.append(crossReportWaitDidTime2);
                        sb2.append("ms后不再pending, 继续请求reack_install, did: ");
                        sb2.append(luckyDogApiConfigManager.getDeviceId());
                        LuckyDogLogger.i("AppActivateManager", StringBuilderCache.release(sb2));
                        this.e.u.compareAndSet(false, true);
                        String str4 = str3;
                        str4.getClass();
                        switch (str4.hashCode()) {
                            case -1986360516:
                                if (str4.equals("case_cross_clipboard_opt")) {
                                    this.e.LJI(str, z2);
                                    break;
                                }
                                break;
                            case -120297629:
                                if (str4.equals("case_schema_reack_install")) {
                                    AppActivateManager appActivateManager = this.e;
                                    appActivateManager.LJIIIIZZ(str, appActivateManager.n, z, z2);
                                    break;
                                }
                                break;
                            case 1122044135:
                                if (str4.equals("case_cross_broadcast_opt")) {
                                    this.e.LJII(str, z2);
                                    break;
                                }
                                break;
                        }
                        AppActivateManager appActivateManager2 = this.e;
                        appActivateManager2.l = "";
                        appActivateManager2.n = "";
                    }
                    QmiHandler.removeCallbacks2(this.e.e, this);
                }
            };
            AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.LJI;
            if (appExtraConfig != null) {
                crossReportWaitDidTime = appExtraConfig.getCrossReportWaitDidTime();
            } else {
                crossReportWaitDidTime = 2000;
            }
            transmitHandler.postDelayed(runnable, crossReportWaitDidTime);
            return true;
        }
        return false;
    }

    public final void LIZ(String str, String str2, String str3, boolean z, String str4, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real request reack install, from: ");
        sb.append(str4);
        LuckyDogLogger.i("AppActivateManager", StringBuilderCache.release(sb));
        LJ(str4, "request", "", null);
        this.p = true;
        LuckyDogApiConfigManager.INSTANCE.execute(new RunnableC20474514xI(this, str, str2, z2, str4, z, str3));
    }

    public final synchronized void LIZLLL(String str, String str2, String str3, boolean z, String str4, boolean z2) {
        if (this.b) {
            LuckyDogLogger.i("AppActivateManager", "mIsReportedReackInstall is true, not request reack install");
            return;
        }
        if (!C20475914xW.LIZ || LuckyDogApiConfigManager.INSTANCE.isLogin()) {
            LIZ(str, str2, str3, z, str4, z2);
        } else {
            LuckyDogLogger.i("AppActivateManager", "not login, not request reack install");
            C20476014xX.LIZ(this);
            this.v = str;
            this.w = str2;
            this.x = Boolean.valueOf(z2);
            this.A = str4;
            this.y = Boolean.valueOf(z);
            this.z = str3;
        }
    }
}
