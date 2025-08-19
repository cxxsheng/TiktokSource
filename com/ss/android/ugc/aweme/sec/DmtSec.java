package com.ss.android.ugc.aweme.sec;

import X.C0H26;
import X.C0H27;
import X.C0WBP;
import X.C0WJB;
import X.C0WK6;
import X.C0WKE;
import X.C0WLE;
import X.C0WMI;
import X.C0WMJ;
import X.C0WMS;
import X.C0WMT;
import X.C236100ou;
import X.C442280HFv;
import X.C442290HFw;
import X.C825350WJe;
import X.C825670WKk;
import X.C825750WKs;
import X.C825810WKy;
import X.InterfaceC442240HFr;
import X.InterfaceC442300HFx;
import X.InterfaceC442310HFy;
import X.InterfaceC805500Vc1;
import X.InterfaceC805580Vc9;
import X.InterfaceC823670WCs;
import Y.ACallableS407S0100000_20;
import Y.AContinuationS669S0100000_20;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.accountseal.AccountSealConfig;
import com.bytedance.accountseal.BdAccountSeal;
import com.bytedance.accountseal.domain.RegionType;
import com.bytedance.bdturing.EventReport;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.SecurityComplianceApi;
import com.bytedance.iac.iacGen.impl.SecurityComplianceImpl;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mobsec.metasec.core.c;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sec.DmtSec;
import com.ss.android.ugc.aweme.sec.accountseal.IdentityService;
import com.ss.android.ugc.aweme.sec.accountseal.SecAccountSealDialogInterceptor;
import com.ss.android.ugc.aweme.sec.captcha.SecCaptcha;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import ms.bd.c.y0;
import ms.bd.c.z0;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DmtSec {
    public static long BEGIN_TIME;
    public static C0WMI accountSeal;
    public static SecCaptcha captcha;
    public static String currentDid;
    public static String currentIid;
    public static boolean initSuccess;
    public static boolean isGenerateToken;
    public static Context mContext;
    public static Function0<Boolean> mIsGuestMode;
    public static Function0<Boolean> mIsTeenMode;
    public static int mModeChangeCounts;
    public static BroadcastReceiver mSecInitReceiver;
    public static MSManager msManager;
    public static boolean needUpdateDid;
    public static boolean needUpdateIid;
    public static C0WMT report;
    public static String targetDid;
    public static String targetIid;
    public static final DmtSec INSTANCE = new DmtSec();
    public static int collectMode = 99999;
    public static ArrayList<String> reportArray = new ArrayList<>();
    public static final Set<C0H27> mListeners = new LinkedHashSet();
    public static int appListCollectMinimize = 2;
    public static List<String> mComplianceScenes = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"login", "wallet_page", "lucky_ug_container", "withdraw_money", "caijing_cashdesk_request", "caijing_pay_request", "caijing_withdraw_request", "caijing_two_elements_validation", "caijing_two_elements_fast_sign", "caijing_risk_sign_sms_check_request", "caijing_risk_fast_sign_request", "caijing_risk_set_pay_pwd_request", "caijing_forget_pay_pwd_request", "caijing_risk_user_verify_result", "caijing_risk_bind_unionpay_request", "caijing_risk_unionpay_bind_card_request", "caijing_xyzf_withdraw_request", "caijing_risk_pay_request", "caijing_yx_withdraw", "caijing_yx_credit", "ad"});

    public final String onEvent() {
        return "";
    }

    public final long getBEGIN_TIME() {
        return BEGIN_TIME;
    }

    public final int getCollectMode() {
        return collectMode;
    }

    public final List<String> getMComplianceScenes() {
        return mComplianceScenes;
    }

    public final Function0<Boolean> getMIsGuestMode() {
        return mIsGuestMode;
    }

    public final Function0<Boolean> getMIsTeenMode() {
        return mIsTeenMode;
    }

    public final MSManager getMsManager() {
        return msManager;
    }

    public final boolean isGenerateToken() {
        return isGenerateToken;
    }

    private final void registerUserChangedObserver() {
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0Wac
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "DmtSec";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                DmtSec.report("login");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                DmtSec.report("login");
            }
        });
    }

    @JvmStatic
    public static final void dismissCaptcha() {
        if (initSuccess) {
            SecCaptcha secCaptcha = captcha;
            if (secCaptcha == null) {
                Intrinsics.throwUninitializedPropertyAccessException("captcha");
                secCaptcha = null;
            }
            C825670WKk c825670WKk = secCaptcha.e;
            if (c825670WKk != null && c825670WKk.LIZIZ) {
                c825670WKk.LIZJ.dismissVerifyDialog();
            }
        }
    }

    private final void configSecTokenListener() {
        C0H26 c0h26 = new C0H26(new C0H27() { // from class: X.0WML
            @Override // X.C0H27
            public final void onSuccess() {
                DmtSec.INSTANCE.reportEvent();
                Iterator<T> it = DmtSec.mListeners.iterator();
                while (it.hasNext()) {
                    ((C0H27) it.next()).onSuccess();
                }
            }
        });
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.ms.init");
        Context context = mContext;
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c0h26, intentFilter);
        }
        BEGIN_TIME = System.currentTimeMillis();
        Task.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT).continueWith(new AContinuationS669S0100000_20(c0h26, 6), Task.BACKGROUND_EXECUTOR);
    }

    private final String getLicenseStr() {
        SecurityComplianceApi securityComplianceApiLIZIZ;
        Intrinsics.checkNotNullParameter(IaC.INSTANCE, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SecurityComplianceApi.class, false);
        if (serviceFromMap != null) {
            securityComplianceApiLIZIZ = (SecurityComplianceApi) serviceFromMap;
        } else {
            securityComplianceApiLIZIZ = SecurityComplianceImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(securityComplianceApiLIZIZ, "getService(...)");
        securityComplianceApiLIZIZ.LIZ().getClass();
        return "bo95dJizD1WFcV03zOuLzN5Pn1sFtVa3szqiVQmflMJTNW0p0Kpqfw8D4i0zUlfrou4kuYt/i0521YRygM83dwv/wn3DD+TMJF+QFzW9wb8Qq2/1B4jPMbObrDNdyMMukpAYqy1fLWtbLGVIPxsFsZegwQy5lsRX9h49PH/Qx8MwgYvWvH7ZTFLV28LwTWZiljQyBPaBE+TsyumEu0Y+JRkeidHFEYcVs0yRoa+xC004hugQhdPupIt6dBiWA4phsB3fNJZjFTAKGE1lPB4gzt6Qf+FmlgZBbRvT8zekxTV2HZ5dUvSutB2/0QpbHKAvWL4DRA==";
    }

    public final void reportEvent() {
        if (isGenerateToken) {
            return;
        }
        int i = 1;
        isGenerateToken = true;
        long jCurrentTimeMillis = System.currentTimeMillis() - BEGIN_TIME;
        if (jCurrentTimeMillis >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            i = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("time", jCurrentTimeMillis / 1000);
        jSONObject.put("isSuccess", i);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("generate_meta_sec_token_status", jSONObject, "com.ss.android.ugc.aweme.sec.DmtSec", "com.ss.android.ugc.aweme.sec.DmtSec", "reportEvent", "()V", "0");
    }

    @JvmStatic
    public static final void finishInitAndProcessPending() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishInitAndProcessPending start :needUpdateDid = ");
        sb.append(needUpdateDid);
        sb.append("，needUpdateDid = ");
        sb.append(needUpdateIid);
        sb.append(' ');
        CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
        if (needUpdateDid || needUpdateIid) {
            String str = currentDid;
            if (str == null) {
                str = "";
            }
            String str2 = currentIid;
            if (str2 == null) {
                str2 = "";
            }
            if (needUpdateDid) {
                str = targetDid;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("targetDid");
                    str = null;
                }
                needUpdateDid = false;
            }
            if (needUpdateIid) {
                str2 = targetIid;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("targetIid");
                    str2 = null;
                }
                needUpdateIid = false;
            }
            updateDeviceIdAndInstallId(str, str2);
        }
        synchronized (INSTANCE) {
            ArrayList<String> arrayList = reportArray;
            if (!arrayList.isEmpty()) {
                Iterator<String> it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    String next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    report(next);
                }
            }
        }
        CrashlyticsWrapper.log(4, "Sec", "finishInitAndProcessPending finish");
    }

    public final void setParams() {
        String serverDeviceId;
        System.currentTimeMillis();
        String installId = "";
        if (AppLog.getServerDeviceId() == null) {
            serverDeviceId = "";
        } else {
            serverDeviceId = AppLog.getServerDeviceId();
        }
        if (AppLog.getInstallId() != null) {
            installId = AppLog.getInstallId();
        }
        System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setParams:did = ");
        sb.append(serverDeviceId);
        sb.append("  iid = ");
        sb.append(installId);
        CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dmt sec -> setParams  ... ");
        sb2.append(serverDeviceId);
        sb2.append("   ");
        sb2.append(System.currentTimeMillis());
        sb2.append("   ");
        sb2.append(Log.getStackTraceString(new Throwable()));
        sb2.append(' ');
        CrashlyticsWrapper.log(6, "meta_sec_sdk", StringBuilderCache.release(sb2));
        MSManager mSManager = msManager;
        if (mSManager != null) {
            mSManager.setDeviceID(serverDeviceId);
        }
        MSManager mSManager2 = msManager;
        if (mSManager2 != null) {
            mSManager2.setInstallID(installId);
        }
    }

    public final void setBEGIN_TIME(long j) {
        BEGIN_TIME = j;
    }

    public final void setCollectMode(int i) {
        collectMode = i;
    }

    public final void setGenerateToken(boolean z) {
        isGenerateToken = z;
    }

    public final void setMIsGuestMode(Function0<Boolean> function0) {
        mIsGuestMode = function0;
    }

    public final void setMIsTeenMode(Function0<Boolean> function0) {
        mIsTeenMode = function0;
    }

    public final void setMsManager(MSManager mSManager) {
        msManager = mSManager;
    }

    public final void setMComplianceScenes(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        mComplianceScenes = list;
    }

    @JvmStatic
    public static final void addSecInitTokenListener(C0H27 mSecInitTokenListener) {
        Intrinsics.checkNotNullParameter(mSecInitTokenListener, "mSecInitTokenListener");
        mListeners.add(mSecInitTokenListener);
    }

    @JvmStatic
    public static final void removeSecInitTokenListener(C0H27 mSecInitTokenListener) {
        Intrinsics.checkNotNullParameter(mSecInitTokenListener, "mSecInitTokenListener");
        mListeners.remove(mSecInitTokenListener);
    }

    public final void setSessionID(C0WMS c0wms) {
        System.currentTimeMillis();
        String sessionId = c0wms.getSessionId();
        if (sessionId == null) {
            sessionId = "";
        }
        System.currentTimeMillis();
        System.currentTimeMillis();
        MSManager mSManager = msManager;
        if (mSManager != null) {
            mSManager.setSessionID(sessionId);
        }
        System.currentTimeMillis();
    }

    @JvmStatic
    public static final boolean isCaptchaUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!initSuccess) {
            return false;
        }
        SecCaptcha secCaptcha = captcha;
        if (secCaptcha == null) {
            Intrinsics.throwUninitializedPropertyAccessException("captcha");
            secCaptcha = null;
        }
        secCaptcha.getClass();
        if (url.length() == 0) {
            return false;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "/passport/", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "/login/", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean needVerifyImage(int i) {
        if (!initSuccess) {
            return false;
        }
        SecCaptcha secCaptcha = captcha;
        if (secCaptcha == null) {
            Intrinsics.throwUninitializedPropertyAccessException("captcha");
            secCaptcha = null;
        }
        secCaptcha.getClass();
        if (i != 3058 && i != 3059 && i != 1104 && i != 1105) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void updateDeviceId(String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDeviceId:did = ");
        sb.append(deviceId);
        CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
        if (initSuccess) {
            String str = currentIid;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentIid");
                str = null;
            }
            updateDeviceIdAndInstallId(deviceId, str);
            return;
        }
        targetDid = deviceId;
        needUpdateDid = true;
    }

    @JvmStatic
    public static final void updateInstallId(String iid) {
        Intrinsics.checkNotNullParameter(iid, "iid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateInstallId:iid = ");
        sb.append(iid);
        CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
        if (initSuccess) {
            String str = currentDid;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentDid");
                str = null;
            }
            updateDeviceIdAndInstallId(str, iid);
            return;
        }
        targetIid = iid;
        needUpdateIid = true;
    }

    @JvmStatic
    public static final synchronized void report(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Function0<Boolean> function0 = mIsTeenMode;
        if (function0 != null && function0.invoke().booleanValue()) {
            collectMode = 280;
            MSManager mSManager = msManager;
            if (mSManager != null) {
                mSManager.setCollectMode(280);
            }
        } else {
            Function0<Boolean> function02 = mIsGuestMode;
            if (function02 != null && function02.invoke().booleanValue()) {
                collectMode = 290;
                MSManager mSManager2 = msManager;
                if (mSManager2 != null) {
                    mSManager2.setCollectMode(290);
                }
            } else {
                int i = appListCollectMinimize;
                if (i == 1) {
                    if (AccountProxyService.userService().isLogin() && (Intrinsics.areEqual(scene, "login") || Intrinsics.areEqual(scene, "withdraw_money"))) {
                        collectMode = 99999;
                        MSManager mSManager3 = msManager;
                        if (mSManager3 != null) {
                            mSManager3.setCollectMode(99999);
                        }
                    }
                } else if (i == 2) {
                    if (Intrinsics.areEqual(scene, "login") || Intrinsics.areEqual(scene, "withdraw_money")) {
                        collectMode = 99999;
                        MSManager mSManager4 = msManager;
                        if (mSManager4 != null) {
                            mSManager4.setCollectMode(99999);
                        }
                    }
                } else if (i == 3 && AccountProxyService.userService().isLogin()) {
                    collectMode = 99999;
                    MSManager mSManager5 = msManager;
                    if (mSManager5 != null) {
                        mSManager5.setCollectMode(99999);
                    }
                }
            }
        }
        if (initSuccess) {
            System.currentTimeMillis();
            C0WMT report2 = report;
            if (report2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("report");
                report2 = null;
            }
            Intrinsics.checkNotNullParameter(report2, "report");
            report2.getClass();
            MSManager mSManager6 = report2.LIZ;
            if (mSManager6 != null) {
                mSManager6.report(scene);
            }
            System.currentTimeMillis();
        } else {
            reportArray.add(scene);
        }
    }

    private final int collectMode(boolean z, boolean z2) {
        if (z2) {
            return 280;
        }
        if (z) {
            return 290;
        }
        if (!ArraysKt___ArraysKt.contains(new int[]{1, 2}, appListCollectMinimize)) {
            if (appListCollectMinimize == 3 && !AccountProxyService.userService().isLogin()) {
                return 810;
            }
            return 99999;
        }
        return 810;
    }

    public final Map<String, String> frameSign(String string2sign, int i) {
        Map<String, String> mapFrameSign;
        Map<String, String> mapEmptyMap;
        Intrinsics.checkNotNullParameter(string2sign, "string2sign");
        if (initSuccess) {
            MSManager mSManager = msManager;
            if (mSManager != null) {
                mapFrameSign = mSManager.frameSign(string2sign, i);
            } else {
                mapFrameSign = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("frame sign result:");
            if (mapFrameSign == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            } else {
                mapEmptyMap = mapFrameSign;
            }
            sb.append(new JSONObject(mapEmptyMap));
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            return mapFrameSign;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @JvmStatic
    public static final void updateDeviceIdAndInstallId(String deviceId, String iid) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(iid, "iid");
        CrashlyticsWrapper.log(4, "Sec", "updateDeviceIdAndInstallId");
        if (initSuccess) {
            currentDid = deviceId;
            currentIid = iid;
            System.currentTimeMillis();
            if (!TextUtils.isEmpty(deviceId)) {
                BEGIN_TIME = System.currentTimeMillis();
                Task.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.0WMN
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        DmtSec.INSTANCE.reportEvent();
                        return Unit.INSTANCE;
                    }
                }, Task.BACKGROUND_EXECUTOR);
            }
            MSManager mSManager = msManager;
            if (mSManager != null) {
                mSManager.setDeviceID(deviceId);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dmt sec -> updateDeviceIdAndInstallId  ... ");
            sb.append(deviceId);
            sb.append("   ");
            sb.append(System.currentTimeMillis());
            sb.append("   ");
            sb.append(Log.getStackTraceString(new Throwable()));
            sb.append(' ');
            CrashlyticsWrapper.log(6, "meta_sec_sdk", StringBuilderCache.release(sb));
            MSManager mSManager2 = msManager;
            if (mSManager2 != null) {
                mSManager2.setInstallID(iid);
            }
            report("did-iid-update");
            System.currentTimeMillis();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateDeviceIdAndInstallId if :did = ");
            sb2.append(deviceId);
            sb2.append("  iid = ");
            sb2.append(iid);
            CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb2));
            SecCaptcha secCaptcha = captcha;
            if (secCaptcha == null) {
                Intrinsics.throwUninitializedPropertyAccessException("captcha");
                secCaptcha = null;
            }
            secCaptcha.LIZJ(deviceId, iid);
            return;
        }
        targetIid = iid;
        targetDid = deviceId;
        needUpdateIid = true;
        needUpdateDid = true;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("updateDeviceIdAndInstallId else :did = ");
        sb3.append(deviceId);
        sb3.append("  iid = ");
        sb3.append(iid);
        CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb3));
    }

    @JvmStatic
    public static final void setCollectMode(boolean z, boolean z2, boolean z3) {
        int iCollectMode = INSTANCE.collectMode(z, z2);
        collectMode = iCollectMode;
        MSManager mSManager = msManager;
        if (mSManager != null) {
            mSManager.setCollectMode(iCollectMode);
        }
        mModeChangeCounts++;
        if (z3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mode_change_");
            sb.append(mModeChangeCounts);
            report(StringBuilderCache.release(sb));
        }
    }

    @JvmStatic
    public static final void popCaptchaV2(String riskInfo, final Activity activity, C825810WKy listener) {
        Intrinsics.checkNotNullParameter(riskInfo, "riskInfo");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (initSuccess) {
            System.currentTimeMillis();
            final SecCaptcha secCaptcha = captcha;
            if (secCaptcha == null) {
                Intrinsics.throwUninitializedPropertyAccessException("captcha");
                secCaptcha = null;
            }
            secCaptcha.getClass();
            if (TextUtils.isEmpty(secCaptcha.b.LIZLLL) && AppLog.getInstallId() != null) {
                C825750WKs c825750WKs = secCaptcha.b;
                String installId = AppLog.getInstallId();
                Intrinsics.checkNotNullExpressionValue(installId, "getInstallId(...)");
                c825750WKs.getClass();
                c825750WKs.LIZLLL = installId;
                C825750WKs c825750WKs2 = secCaptcha.b;
                secCaptcha.LIZJ(c825750WKs2.LJ, c825750WKs2.LIZLLL);
            }
            if (activity.isFinishing()) {
                CrashlyticsWrapper.log(4, "Sec", "popCaptcha-activity-finishing");
            } else {
                secCaptcha.f = new WeakReference<>(activity);
                secCaptcha.g = listener;
                TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0WMP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentCallbacks2 componentCallbacks2 = activity;
                        if (componentCallbacks2 instanceof LifecycleOwner) {
                            ((LifecycleOwner) componentCallbacks2).getLifecycle().addObserver(secCaptcha);
                        }
                    }
                });
                String str = secCaptcha.i;
                String userId = secCaptcha.c.getUserId();
                String str2 = "";
                if (userId == null) {
                    userId = "";
                }
                if (!Intrinsics.areEqual(str, userId)) {
                    String userId2 = secCaptcha.c.getUserId();
                    if (userId2 == null) {
                        userId2 = "";
                    }
                    secCaptcha.i = userId2;
                    String sessionId = secCaptcha.c.getSessionId();
                    if (sessionId != null) {
                        str2 = sessionId;
                    }
                    secCaptcha.h = str2;
                }
                secCaptcha.LIZIZ().setDeviceId(secCaptcha.b.LJ);
                secCaptcha.LIZIZ().setInstallId(secCaptcha.b.LIZLLL);
                secCaptcha.LIZIZ().setSessionId(secCaptcha.h);
                String language = secCaptcha.c.getLanguage();
                if (language != null) {
                    secCaptcha.LIZIZ().setLanguage(language);
                }
                if (secCaptcha.e != null) {
                    C0WBP.LIZ = 1;
                }
                C0WK6 c0wk6 = new C0WK6(riskInfo);
                C825670WKk c825670WKk = secCaptcha.e;
                if (c825670WKk != null) {
                    c825670WKk.LJII(activity, c0wk6, secCaptcha);
                }
            }
            System.currentTimeMillis();
        }
    }

    @JvmStatic
    public static final void popCaptcha(int i, final Activity activity, C825810WKy listener) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (initSuccess) {
            System.currentTimeMillis();
            final SecCaptcha secCaptcha = captcha;
            if (secCaptcha == null) {
                Intrinsics.throwUninitializedPropertyAccessException("captcha");
                secCaptcha = null;
            }
            secCaptcha.getClass();
            if (TextUtils.isEmpty(secCaptcha.b.LIZLLL) && AppLog.getInstallId() != null) {
                C825750WKs c825750WKs = secCaptcha.b;
                String installId = AppLog.getInstallId();
                Intrinsics.checkNotNullExpressionValue(installId, "getInstallId(...)");
                c825750WKs.getClass();
                c825750WKs.LIZLLL = installId;
                C825750WKs c825750WKs2 = secCaptcha.b;
                secCaptcha.LIZJ(c825750WKs2.LJ, c825750WKs2.LIZLLL);
            }
            if (activity.isFinishing()) {
                CrashlyticsWrapper.log(4, "Sec", "popCaptcha-activity-finishing");
            } else {
                secCaptcha.f = new WeakReference<>(activity);
                secCaptcha.g = listener;
                TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0WMO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentCallbacks2 componentCallbacks2 = activity;
                        if (componentCallbacks2 instanceof LifecycleOwner) {
                            ((LifecycleOwner) componentCallbacks2).getLifecycle().addObserver(secCaptcha);
                        }
                    }
                });
                secCaptcha.LIZIZ().setChallengeCode(i);
                String str = secCaptcha.i;
                String userId = secCaptcha.c.getUserId();
                String str2 = "";
                if (userId == null) {
                    userId = "";
                }
                if (!Intrinsics.areEqual(str, userId)) {
                    String userId2 = secCaptcha.c.getUserId();
                    if (userId2 == null) {
                        userId2 = "";
                    }
                    secCaptcha.i = userId2;
                    String sessionId = secCaptcha.c.getSessionId();
                    if (sessionId != null) {
                        str2 = sessionId;
                    }
                    secCaptcha.h = str2;
                }
                secCaptcha.LIZIZ().setDeviceId(secCaptcha.b.LJ);
                secCaptcha.LIZIZ().setInstallId(secCaptcha.b.LIZLLL);
                secCaptcha.LIZIZ().setSessionId(secCaptcha.h);
                String language = secCaptcha.c.getLanguage();
                if (language != null) {
                    secCaptcha.LIZIZ().setLanguage(language);
                }
                final C825670WKk c825670WKk = secCaptcha.e;
                if (c825670WKk != null) {
                    C0WBP.LIZ = 1;
                    C825350WJe c825350WJe = new C825350WJe(c825670WKk.LIZ.getChallengeCode());
                    if (c825350WJe.LJIIIIZZ == -1) {
                        c825350WJe.LJIIIIZZ = 2;
                    }
                    EventReport.LJJI(c825350WJe);
                    Pair<Boolean, String> pairLIZJ = c825670WKk.LIZJ(activity, c825350WJe, secCaptcha);
                    if (!((Boolean) pairLIZJ.first).booleanValue()) {
                        C0WLE.LIZ().LIZLLL(c825350WJe);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BdTuring_v1_");
                        sb.append((String) pairLIZJ.second);
                        EventReport.LJJIII(c825350WJe, StringBuilderCache.release(sb));
                    } else {
                        EventReport.LJJII(c825350WJe);
                        c825350WJe.LIZIZ = c825670WKk.LIZ.getMaskCancel();
                        C0WJB c0wjb = new C0WJB() { // from class: X.0WKt
                            @Override // X.C0WJB
                            public final void onSuccess(int i2, JSONObject jSONObject) {
                                secCaptcha.onSuccess(i2, jSONObject);
                            }

                            @Override // X.C0WJB
                            public final void LIZ(int i2, JSONObject jSONObject) throws JSONException {
                                if (i2 == 10 && jSONObject != null && !TextUtils.isEmpty(jSONObject.optString("decision"))) {
                                    c825670WKk.LJIIIZ(activity, jSONObject.optString("decision"), secCaptcha, jSONObject.optJSONObject("query"));
                                    return;
                                }
                                secCaptcha.LIZ(i2, jSONObject);
                            }
                        };
                        if (c825350WJe.LJFF) {
                            c825670WKk.LJI(activity, c825350WJe, c0wjb);
                        } else {
                            c825670WKk.LJ(c825350WJe, c0wjb);
                        }
                    }
                }
            }
            System.currentTimeMillis();
        }
    }

    public final void unseal(Context context, String uid, String secUid, InterfaceC805580Vc9 interfaceC805580Vc9, final InterfaceC805500Vc1 interfaceC805500Vc1) throws JSONException {
        C825670WKk c825670WKk;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        String str = "";
        if (initSuccess) {
            C0WMI c0wmi = accountSeal;
            if (c0wmi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accountSeal");
                c0wmi = null;
            }
            c0wmi.getClass();
            if (!c0wmi.LIZLLL && (c825670WKk = c0wmi.LIZJ.e) != null) {
                C0WMJ c0wmj = new C0WMJ();
                String aid = String.valueOf(c0wmi.LIZIZ.LIZIZ);
                Intrinsics.checkNotNullParameter(aid, "aid");
                c0wmj.LIZ = aid;
                String appName = c0wmi.LIZIZ.LIZJ;
                Intrinsics.checkNotNullParameter(appName, "appName");
                c0wmj.LJI = appName;
                String appVerison = AppContextManager.INSTANCE.getVersionName();
                Intrinsics.checkNotNullParameter(appVerison, "appVerison");
                c0wmj.LJ = appVerison;
                RegionType regionType = RegionType.REGION_CN;
                Intrinsics.checkNotNullParameter(regionType, "regionType");
                c0wmj.LIZLLL = regionType;
                String did = c0wmi.LIZIZ.LJ;
                Intrinsics.checkNotNullParameter(did, "did");
                c0wmj.LIZIZ = did;
                String iid = c0wmi.LIZIZ.LIZLLL;
                Intrinsics.checkNotNullParameter(iid, "iid");
                c0wmj.LIZJ = iid;
                JSONObject theme = c0wmi.LJ;
                Intrinsics.checkNotNullParameter(theme, "theme");
                c0wmj.LJII = theme;
                c0wmj.LJIIIIZZ = new SecAccountSealDialogInterceptor();
                Context applicationContext = c0wmi.LIZ.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                AccountSealConfig accountSealConfig = new AccountSealConfig();
                accountSealConfig.LIZ = c0wmj.LIZ;
                accountSealConfig.LIZJ = c0wmj.LIZIZ;
                accountSealConfig.LIZLLL = c0wmj.LIZJ;
                RegionType regionType2 = c0wmj.LIZLLL;
                Intrinsics.checkNotNullParameter(regionType2, "<set-?>");
                accountSealConfig.LJ = regionType2;
                accountSealConfig.LJFF = c0wmj.LJ;
                accountSealConfig.LJI = c0wmj.LJFF;
                accountSealConfig.LJII = c0wmj.LJI;
                accountSealConfig.LJIIJJI = applicationContext.getApplicationContext();
                accountSealConfig.LJIIIIZZ = c0wmj.LJII;
                accountSealConfig.LJIIIZ = c0wmj.LJIIIIZZ;
                BdAccountSeal bdAccountSeal = BdAccountSeal.INSTANCE;
                bdAccountSeal.init(accountSealConfig);
                bdAccountSeal.addProcessor(new C0WKE(c825670WKk));
                c0wmi.LIZLLL = true;
            }
            if (!c0wmi.LIZLLL) {
                if (interfaceC805500Vc1 != null) {
                    InterfaceC805500Vc1.LIZ.getClass();
                    interfaceC805500Vc1.onResult(2, "");
                    return;
                }
                return;
            }
            SecCaptcha secCaptcha = c0wmi.LIZJ;
            secCaptcha.getClass();
            if (TextUtils.isEmpty(secCaptcha.b.LIZLLL) && AppLog.getInstallId() != null) {
                C825750WKs c825750WKs = secCaptcha.b;
                String installId = AppLog.getInstallId();
                Intrinsics.checkNotNullExpressionValue(installId, "getInstallId(...)");
                c825750WKs.getClass();
                c825750WKs.LIZLLL = installId;
                C825750WKs c825750WKs2 = secCaptcha.b;
                secCaptcha.LIZJ(c825750WKs2.LJ, c825750WKs2.LIZLLL);
            }
            String sessionId = secCaptcha.c.getSessionId();
            if (sessionId != null) {
                str = sessionId;
            }
            secCaptcha.h = str;
            secCaptcha.LIZIZ().setDeviceId(secCaptcha.b.LJ);
            secCaptcha.LIZIZ().setInstallId(secCaptcha.b.LIZLLL);
            secCaptcha.LIZIZ().setSessionId(secCaptcha.h);
            String language = secCaptcha.c.getLanguage();
            if (language != null) {
                secCaptcha.LIZIZ().setLanguage(language);
            }
            C825670WKk c825670WKk2 = c0wmi.LIZJ.e;
            if (c825670WKk2 != null) {
                IdentityService identityService = IdentityService.INSTANCE;
                identityService.setSecVerifyService(interfaceC805580Vc9);
                c825670WKk2.LIZ(identityService);
            }
            BdAccountSeal.INSTANCE.unseal(context, uid, secUid, BdAccountSeal.NativeThemeMode.DARK, new InterfaceC823670WCs() { // from class: X.0Vc2
                @Override // X.InterfaceC823670WCs
                public final void LJJII(String str2) {
                    InterfaceC805500Vc1 interfaceC805500Vc12 = interfaceC805500Vc1;
                    if (interfaceC805500Vc12 != null) {
                        if (str2 == null) {
                            str2 = "";
                        }
                        interfaceC805500Vc12.LJJII(str2);
                    }
                }

                @Override // X.InterfaceC823670WCs
                public final void onResult(int i, String str2) {
                    InterfaceC805500Vc1 interfaceC805500Vc12 = interfaceC805500Vc1;
                    if (interfaceC805500Vc12 != null) {
                        if (str2 == null) {
                            str2 = "";
                        }
                        interfaceC805500Vc12.onResult(i, str2);
                    }
                }
            });
            return;
        }
        if (interfaceC805500Vc1 == null) {
            return;
        }
        InterfaceC805500Vc1.LIZ.getClass();
        interfaceC805500Vc1.onResult(2, "");
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0HFv, com.bytedance.mobsec.metasec.core.c] */
    @JvmStatic
    public static final void init(Context context, String language, int i, String appName, String channel, boolean z, C0WMS secService, final Function0<Boolean> isGuestMode, final Function0<Boolean> isTeenMode, boolean z2, int i2, Map<String, String> customTags) {
        String serverDeviceId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(secService, "secService");
        Intrinsics.checkNotNullParameter(isGuestMode, "isGuestMode");
        Intrinsics.checkNotNullParameter(isTeenMode, "isTeenMode");
        Intrinsics.checkNotNullParameter(customTags, "customTags");
        mIsTeenMode = isTeenMode;
        mIsGuestMode = isGuestMode;
        appListCollectMinimize = i2;
        mSecInitReceiver = new C0H26(new C0H27() { // from class: X.0WMM
            @Override // X.C0H27
            public final void onSuccess() {
                DmtSec.INSTANCE.reportEvent();
                Iterator<T> it = DmtSec.mListeners.iterator();
                while (it.hasNext()) {
                    ((C0H27) it.next()).onSuccess();
                }
            }
        });
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.ms.init");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, mSecInitReceiver, intentFilter);
        System.currentTimeMillis();
        System.currentTimeMillis();
        DmtSec dmtSec = INSTANCE;
        final int iCollectMode = dmtSec.collectMode(isGuestMode.invoke().booleanValue(), isTeenMode.invoke().booleanValue());
        final String strValueOf = String.valueOf(i);
        final String licenseStr = dmtSec.getLicenseStr();
        ?? r10 = new c.a<C442280HFv>(strValueOf, licenseStr, iCollectMode) { // from class: X.0HFv
        };
        r10.LJIIJ = 0;
        ((HashMap) r10.LJIILJJIL).put("tk_key", "douyin");
        if (!customTags.isEmpty()) {
            r10.LJIILIIL = customTags;
        }
        if (appListCollectMinimize == 3) {
            y0.a().a(new InterfaceC442240HFr() { // from class: X.0WMK
                @Override // X.InterfaceC442240HFr
                public final boolean LIZ(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Scene.SCENE_SERVICE, str);
                    DmtSec dmtSec2 = DmtSec.INSTANCE;
                    jSONObject.put("collect_mode", dmtSec2.getCollectMode());
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("sec_lib_report", jSONObject, "com.ss.android.ugc.aweme.sec.ComplianceScene", "com.ss.android.ugc.aweme.sec.ComplianceScene", "isComplianceScene", "(Ljava/lang/String;)Z", "0");
                    return CollectionsKt___CollectionsKt.contains(dmtSec2.getMComplianceScenes(), str);
                }
            });
        }
        r10.LJIILL = new InterfaceC442300HFx() { // from class: X.0Hvh
            @Override // X.InterfaceC442300HFx
            public final String LIZ() {
                if (AppLog.getServerDeviceId() != null) {
                    return AppLog.getServerDeviceId();
                }
                return "";
            }
        };
        z0.a().a(new InterfaceC442310HFy() { // from class: X.018p
            @Override // X.InterfaceC442310HFy
            public final String LIZ() {
                String stringValue = SettingsManager.getInstance().getStringValue("metasec_sdk_config_center", "");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                return stringValue;
            }
        });
        if (r10.LJIIJ != -1) {
            MSManagerUtils.init(context, new C442290HFw(r10));
            msManager = MSManagerUtils.get(String.valueOf(i));
            System.currentTimeMillis();
            System.currentTimeMillis();
            System.currentTimeMillis();
            report = new C0WMT(msManager);
            boolean z3 = C236100ou.LIZ;
            if (!((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.01Ve
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    CallScope callScope = (CallScope) obj;
                    callScope.on(2, new Function0() { // from class: X.01Vf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.FALSE;
                        }
                    });
                    return callScope.onDefault(new Function0() { // from class: X.01Vd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            boolean z4;
                            if (Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() && !C236100ou.LIZ) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            return Boolean.valueOf(z4);
                        }
                    });
                }
            })).booleanValue() && !z2) {
                dmtSec.setSessionID(secService);
            } else {
                Task.call(new ACallableS407S0100000_20(secService, 23), ThreadPoolHelper.getIOExecutor());
            }
            String installId = "";
            if (AppLog.getServerDeviceId() == null) {
                serverDeviceId = "";
            } else {
                serverDeviceId = AppLog.getServerDeviceId();
            }
            if (AppLog.getInstallId() != null) {
                installId = AppLog.getInstallId();
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initCaptchaParams:did = ");
                sb.append(serverDeviceId);
                sb.append("  iid = ");
                sb.append(installId);
                CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
                Intrinsics.checkNotNull(installId);
                Intrinsics.checkNotNull(serverDeviceId);
                C825750WKs c825750WKs = new C825750WKs(language, i, appName, installId, serverDeviceId, channel);
                System.currentTimeMillis();
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                captcha = new SecCaptcha(applicationContext, c825750WKs, secService);
                System.currentTimeMillis();
                Context applicationContext2 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                SecCaptcha secCaptcha = captcha;
                if (secCaptcha == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("captcha");
                    secCaptcha = null;
                }
                accountSeal = new C0WMI(applicationContext2, c825750WKs, secCaptcha);
            }
            dmtSec.registerUserChangedObserver();
            initSuccess = true;
            CrashlyticsWrapper.log(4, "Sec", "secInitSuccessFlag");
            finishInitAndProcessPending();
            CrashlyticsWrapper.log(4, "Sec", "finishInitAndProcessPending finish");
            System.currentTimeMillis();
            if (appListCollectMinimize == 2) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "DmtSec_init");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0WMQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DmtSec.appListCollectMinimize = 0;
                        DmtSec.setCollectMode(isGuestMode.invoke().booleanValue(), isTeenMode.invoke().booleanValue(), false);
                    }
                }, 30000L);
                Logger.getLogger("secCollect").info("30s退出最小化采集");
                return;
            }
            return;
        }
        throw new IllegalArgumentException("MSConfig init error");
    }
}
