package com.ss.android.ugc.aweme.account.business.logout;

import O.O;
import X.C0V0J;
import X.C0VIE;
import X.C0VMX;
import X.C0VPS;
import X.C0VQ0;
import X.C0VQ5;
import X.C0VQG;
import X.C0VQV;
import X.C0VSS;
import X.C0VXG;
import X.C19512111Fk;
import X.C3250017t;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C795740V3h;
import X.C798910VFm;
import X.C800380VLd;
import X.C800420VLh;
import X.C800460VLl;
import X.C801670VQc;
import Y.AContinuationS305S0200000_19;
import Y.AObjectS191S0200000_19;
import Y.ARunnableS156S0200000_19;
import Y.ARunnableS355S0100000_19;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.common.applog.AppLog;
import com.ss.android.token.TTTokenMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.logout.LogoutManager;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class LogoutManager {
    public static final String CHECKOUT;
    public static volatile LogoutManager logoutManager;
    public String curLogoutUid = "";
    public C0V0J mIBDAccountAPI;

    public void computeNumOfUidsOnDevice() {
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0VPw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("uid_recorder", 0);
                String[] stringArray = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getStringArray("logged_in_uids", new String[20]);
                int i = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("num_of_logged_in_uids", 0);
                try {
                    String secUid = C800460VLl.LIZJ().getSecUid();
                    if (secUid == null) {
                        secUid = "";
                    }
                    if (!TextUtils.isEmpty(secUid) && !this.a.containsInArray(stringArray, Math.min(i, 20), secUid)) {
                        stringArray[i % 20] = secUid;
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringArray("logged_in_uids", stringArray);
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("num_of_logged_in_uids", i + 1);
                    }
                    AccountLog.LIZJ("$TAG logout", "save logged_in_uids");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log9.LogoutManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                }
            }
        });
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        sb.append("/aweme/v1/check/out/");
        CHECKOUT = StringBuilderCache.release(sb);
    }

    private C0V0J getIBDAccountAPI() {
        if (this.mIBDAccountAPI == null) {
            this.mIBDAccountAPI = BDAccountDelegate.createBDAccountApi(AppContextManager.INSTANCE.getApplicationContext());
        }
        return this.mIBDAccountAPI;
    }

    public static LogoutManager inst() {
        if (logoutManager == null) {
            synchronized (LogoutManager.class) {
                if (logoutManager == null) {
                    logoutManager = new LogoutManager();
                }
            }
        }
        return logoutManager;
    }

    public static /* synthetic */ void lambda$checkHotsoonOnlyBindQQ$5(Function1 function1) {
        function1.invoke(Boolean.FALSE);
    }

    public void checkHotsoonOnlyBindQQ(Function1<Boolean, Void> function1) {
        AwemePaasTargetUtilsKt.call(new AObjectS191S0200000_19(function1, this, 2));
    }

    public static /* synthetic */ void lambda$checkUserKickLogout$3(SingleEmitter singleEmitter) {
        AccountLog.LIZJ("LogoutManager checkUser", "start, start network get");
        NetworkProxyAccount.LIZ.LJ(CHECKOUT);
        singleEmitter.onSuccess("sdk_expired_logout");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleHotsoonCallback, reason: merged with bridge method [inline-methods] */
    public void lambda$checkHotsoonOnlyBindQQ$4(Function1<Boolean, Void> function1) {
        if (TextUtils.isEmpty(AccountProxyService.userService().getCurUser().getBindPhone())) {
            C800420VLh.LIZIZ().continueWithTask(new AContinuationS305S0200000_19(function1, this, 1), Task.UI_THREAD_EXECUTOR);
        } else {
            function1.invoke(Boolean.FALSE);
        }
    }

    public void doOnNetError(Throwable th) {
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            C0VQ5.LIZ(1, apiServerException.getErrorCode(), "checkout", apiServerException.getErrorMsg());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed, errorMsg is ");
            sb.append(apiServerException.getErrorMsg());
            AccountLog.LIZJ("LogoutManager checkUser", StringBuilderCache.release(sb));
            C800460VLl.LJIIIIZZ(false);
        }
    }

    private boolean onlyBindQQ(JSONObject jSONObject) {
        if (!jSONObject.has("message") || !TextUtils.equals(jSONObject.optString("message"), "success")) {
            return false;
        }
        C0VQG c0vqg = (C0VQG) GsonProtectorUtils.fromJson(new Gson(), jSONObject.optString("data"), C0VQG.class);
        if (c0vqg.LIZ.size() != 1 || c0vqg.LIZ.get(0) == null || !TextUtils.equals(c0vqg.LIZ.get(0).LIZJ, "qzone_sns")) {
            return false;
        }
        return true;
    }

    public void logout(String str, String str2) throws Throwable {
        logout(str, str2, null);
    }

    private boolean isLogoutFromRight(String str, String str2) {
        if (TextUtils.equals(str, "user_logout")) {
            return true;
        }
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return !TextUtils.equals(str2, "user_logout");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CallResult lambda$checkHotsoonOnlyBindQQ$6(Function1 function1, CallScope callScope) {
        callScope.on(3, new ARunnableS156S0200000_19(this, function1, 2));
        return callScope.onDefault(new ARunnableS355S0100000_19(function1, 9));
    }

    public static /* synthetic */ void lambda$checkUser$1(String str, SingleEmitter singleEmitter) {
        AccountLog.LIZJ("LogoutManager checkUser", "start, start network get");
        NetworkProxyAccount.LIZ.LJ(CHECKOUT);
        singleEmitter.onSuccess(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$handleHotsoonCallback$7(Function1 function1, Task task) {
        if (task.isCompleted()) {
            try {
                if (onlyBindQQ(new JSONObject((String) task.getResult()))) {
                    function1.invoke(Boolean.TRUE);
                    return null;
                }
                function1.invoke(Boolean.FALSE);
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log9.log21", "lam1hot1cal17", "java/lang/Exception", ProfileManager.VERSION);
                function1.invoke(Boolean.FALSE);
                return null;
            }
        }
        function1.invoke(Boolean.FALSE);
        return null;
    }

    public void kickLogout(String str, ArrayList<Pair<String, String>> arrayList) throws Throwable {
        AvoidRestartData avoidRestartDataLIZ = C801670VQc.LIZ();
        if (TextUtils.isEmpty(str)) {
            logout("", "sdk_expired_logout", avoidRestartDataLIZ);
            return;
        }
        computeNumOfUidsOnDevice();
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService.isLogin()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final User curUser = iAccountUserServiceUserService.getCurUser();
            this.curLogoutUid = curUser.getUid();
            AccountLog.LIZJ("LogoutManager", O.C("current kickLogout uid = ", this.curLogoutUid));
            LoginMethodManager.LJFF(Task.UI_THREAD_EXECUTOR).onSuccess(new Continuation() { // from class: X.0VQB
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    return LogoutManager.lambda$kickLogout$2(curUser, jCurrentTimeMillis, task);
                }
            });
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_logout_from_right", false);
            jSONObject.put("logout_from", "sdk_expired_logout");
            jSONObject.put("type", "other");
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, Log.getStackTraceString(new Exception()));
            TerminalMonitor.monitorStatusRate("dmt_logout", 0, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log9.log21", "kiclog4", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
        AccountSwitcher.LJI = iAccountUserServiceUserService.getCurUserId();
        checkUserKickLogout(str, arrayList, avoidRestartDataLIZ);
        Keva.getRepo("login").storeLong("last_logout_time", System.currentTimeMillis());
    }

    private void checkUserKickLogout(final String str, final ArrayList<Pair<String, String>> arrayList, final AvoidRestartData avoidRestartData) throws Throwable {
        Single.create(new SingleOnSubscribe() { // from class: X.0VQD
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                LogoutManager.lambda$checkUserKickLogout$3(singleEmitter);
            }
        }).subscribeOn(Schedulers.io()).subscribe(new SingleObserver<String>() { // from class: X.0VPx
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                this.d.doOnNetError(th);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(String str2) {
                String str3 = str2;
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = arrayList;
                    if (arrayList3 != null) {
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            arrayList2.add(new C0VXG((String) pair.getFirst(), (String) pair.getSecond()));
                        }
                    }
                    this.d.handleCheckKickNonExceptionResponse(str3, str, arrayList2, avoidRestartData);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log9.LogoutManager$4", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                }
            }
        });
    }

    public boolean containsInArray(String[] strArr, int i, String str) {
        for (int i2 = 0; i2 < i; i2++) {
            if (TextUtils.equals(strArr[i2], str)) {
                return true;
            }
        }
        return false;
    }

    private void checkUser(final String str, boolean z, AvoidRestartData avoidRestartData) throws Throwable {
        C795740V3h c795740V3h = AccountTimeConsumingMonitor.LIZ().LJ;
        c795740V3h.LIZ("/aweme/v1/check/out/");
        Single.create(new SingleOnSubscribe() { // from class: X.0VQE
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                LogoutManager.lambda$checkUser$1(str, singleEmitter);
            }
        }).subscribeOn(Schedulers.io()).subscribe(new C0VQ0(this, c795740V3h, z, avoidRestartData));
    }

    public static /* synthetic */ List lambda$kickLogout$2(User user, long j, Task task) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            C0VIE.LIZ();
        } else {
            if (user.isUserCancelled()) {
                LoginMethodManager.LJIIL(user.getUid());
            } else {
                LoginMethodManager.LJIIL(user.getUid());
            }
            LoginMethodManager.LJIILJJIL(user);
        }
        return (List) task.getResult();
    }

    public void handleCheckoutNonExceptionResponse(final String str, boolean z, final AvoidRestartData avoidRestartData) {
        Object obj;
        final String strLIZLLL = C800460VLl.LIZLLL();
        HashMap map = new HashMap();
        String str2 = "0";
        if (!C800460VLl.LIZ().isLogin()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("user_was_login", obj);
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            str2 = ProfileManager.VERSION;
        }
        map.put("adolescent_model", str2);
        if (!z) {
            map.put("abn_block", ProfileManager.VERSION);
        }
        final C795740V3h c795740V3h = AccountTimeConsumingMonitor.LIZ().LJ;
        c795740V3h.LIZ("/user/logout/");
        getIBDAccountAPI().logout(str, map, new AbsApiCall<C798910VFm>() { // from class: X.0VPs
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) throws JSONException {
                String str3;
                c795740V3h.LIZIZ();
                if (baseApiResponse.success) {
                    this.g.handleLogoutSuccess(str, strLIZLLL, avoidRestartData);
                } else {
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    c793650Uy0.LJFF("status", "fail");
                    if (TextUtils.isEmpty(baseApiResponse.errorMsg)) {
                        str3 = "";
                    } else {
                        str3 = baseApiResponse.errorMsg;
                    }
                    c793650Uy0.LJFF("fail_info", str3);
                    c793650Uy0.LIZ(baseApiResponse.error, "error_code");
                    c793650Uy0.LJFF("params_for_special", "uc_login");
                    c793650Uy0.LJFF("uid", strLIZLLL);
                    c793650Uy0.LJFF("logout_from", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.logout.LogoutManager", "com.ss.android.ugc.aweme.account.business.logout.LogoutManager$3", "onResponse", "(Lcom/bytedance/sdk/account/api/call/LogoutApiResponse;)V", "0");
                    StringBuilder sb = new StringBuilder();
                    if (!TextUtils.isEmpty(baseApiResponse.errorMsg)) {
                        sb.append(baseApiResponse.errorMsg);
                        sb.append("|");
                    }
                    if (!TextUtils.isEmpty(baseApiResponse.mDetailErrorMsg)) {
                        String strSubstring = baseApiResponse.mDetailErrorMsg;
                        if (sb.length() > 300) {
                            strSubstring = strSubstring.substring(0, 300);
                        }
                        sb.append(strSubstring);
                    }
                    C0VQ5.LIZ(1, baseApiResponse.error, "passport logout", sb.toString());
                    AccountLog.LIZJ("LogoutManagerlogout", "getIBDAccountApi.logout failed, errorCode: " + baseApiResponse.error + ", " + ((Object) sb));
                    C800460VLl.LJIIIIZZ(false);
                    if (baseApiResponse.error != 2050) {
                        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), C793570Uxs.LIZ(baseApiResponse)).show();
                    }
                }
                this.g.curLogoutUid = "";
            }
        });
    }

    private void logout(final String str, String str2, AvoidRestartData avoidRestartData) throws Throwable {
        String str3;
        String str4;
        int i;
        computeNumOfUidsOnDevice();
        AccountTimeConsumingMonitor.LIZ().LIZJ.LIZ(str, str2);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService.isLogin()) {
            final User curUser = iAccountUserServiceUserService.getCurUser();
            this.curLogoutUid = curUser.getUid();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current logout uid = ");
            sb.append(this.curLogoutUid);
            AccountLog.LIZJ("LogoutManager", StringBuilderCache.release(sb));
            final long jCurrentTimeMillis = System.currentTimeMillis();
            LoginMethodManager.LJFF(Task.UI_THREAD_EXECUTOR).onSuccess(new Continuation() { // from class: X.0VQA
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    return LogoutManager.lambda$logout$0(str, curUser, jCurrentTimeMillis, task);
                }
            });
        }
        boolean z = true;
        try {
            boolean zIsLogoutFromRight = isLogoutFromRight(str, str2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_logout_from_right", zIsLogoutFromRight);
            if (TextUtils.isEmpty(str2)) {
                str3 = "none";
            } else {
                str3 = str2;
            }
            jSONObject.put("logout_from", str3);
            if (TextUtils.isEmpty(str)) {
                str4 = "other";
            } else {
                str4 = str;
            }
            jSONObject.put("type", str4);
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, Log.getStackTraceString(new Exception()));
            if (zIsLogoutFromRight) {
                i = 0;
            } else {
                i = 1;
            }
            TerminalMonitor.monitorStatusRate("dmt_logout", i, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log9.log21", "log4", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
        AccountSwitcher.LJI = iAccountUserServiceUserService.getCurUserId();
        if (!TextUtils.equals(str, "settings_logout") || !C3250017t.LIZ()) {
            z = false;
        }
        checkUser(str2, z, avoidRestartData);
        Keva.getRepo("login").storeLong("last_logout_time", System.currentTimeMillis());
    }

    public void handleLogoutSuccess(String str, String str2, AvoidRestartData avoidRestartData) throws JSONException {
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C0VPS c0vps = C793460Uxh.LIZ().LIZJ;
        if (c0vps.LJ) {
            c0vps.LIZIZ = System.currentTimeMillis();
        }
        AppLog.setUserId(0L);
        AppLog.setSessionKey("");
        C0VQV.LIZLLL.LIZLLL(AppContextManager.INSTANCE.getApplicationContext());
        String str3 = UserManager.c;
        C0VMX.LIZ.LJI();
        C0VQ5.LIZ(0, 0, "", "");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("status", "success");
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("fail_info", "");
        c793650Uy0.LIZ(0, "error_code");
        c793650Uy0.LJFF("uid", str2);
        c793650Uy0.LJFF("logout_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.logout.LogoutManager", "com.ss.android.ugc.aweme.account.business.logout.LogoutManager", "handleLogoutSuccess", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/account/service/AvoidRestartData;)V", "0");
        if (c0vps.LJ) {
            c0vps.LIZJ++;
        }
        boolean zLJIIJJI = MultiAccountsDataManager.LJIIJJI(str2);
        boolean zMultiAccountReverseCloseEntrance = C19512111Fk.LIZIZ.multiAccountReverseCloseEntrance();
        if (zLJIIJJI && !zMultiAccountReverseCloseEntrance) {
            AccountLog.LIZJ("LogoutManager switchLogout", "logout current user, login anotherOne");
            AccountSwitcher.LJIIJ(AccountSwitcher.LJI, avoidRestartData);
            return;
        }
        AccountLog.LIZJ("LogoutManager logout", "logout current user");
        C800380VLd c800380VLdLJIILJJIL = C800460VLl.LJIILJJIL();
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("previous_uid", AccountSwitcher.LJI);
        c0vss.LIZ.putString("logoutFrom", str);
        c0vss.LIZ.putSerializable("avoid_restart_data", avoidRestartData);
        Bundle bundle = c0vss.LIZ;
        c800380VLdLJIILJJIL.getClass();
        C800380VLd.LIZIZ(bundle);
        C800460VLl.LJIIIIZZ(true);
        AccountSwitcher.LJI = "";
        c0vps.LIZIZ(false);
        Keva.getRepo("aweme_account_keva").storeLong("last_logout_time", System.currentTimeMillis());
    }

    public static /* synthetic */ List lambda$logout$0(String str, User user, long j, Task task) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            C0VIE.LIZ();
        } else {
            if (TextUtils.equals("h5_delete_account", str) || !user.isUserCancelled()) {
                LoginMethodManager.LJIIL(user.getUid());
            } else {
                LoginMethodManager.LJIIL(user.getUid());
            }
            LoginMethodManager.LJIILJJIL(user);
        }
        return (List) task.getResult();
    }

    public void handleCheckKickNonExceptionResponse(final String str, String str2, List<C0VXG> list, final AvoidRestartData avoidRestartData) {
        Object obj;
        final String strLIZLLL = C800460VLl.LIZLLL();
        boolean zIsLogin = C800460VLl.LIZ().isLogin();
        TTTokenMonitor.LJII(str2, list, zIsLogin);
        HashMap map = new HashMap();
        String str3 = ProfileManager.VERSION;
        if (!zIsLogin) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("user_was_login", obj);
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            str3 = "0";
        }
        map.put("adolescent_model", str3);
        if (!TextUtils.isEmpty(str2)) {
            String path = Uri.parse(str2).getPath();
            if (!TextUtils.isEmpty(path)) {
                map.put("from_path", path);
            }
        }
        getIBDAccountAPI().logout(str, map, new AbsApiCall<C798910VFm>() { // from class: X.0VPr
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                String str4;
                if (baseApiResponse.success) {
                    AppLog.setUserId(0L);
                    AppLog.setSessionKey("");
                    C0VQV.LIZLLL.LIZLLL(AppContextManager.INSTANCE.getApplicationContext());
                    String str5 = UserManager.c;
                    C0VMX.LIZ.LJI();
                    C0VQ5.LIZ(0, 0, "", "");
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    c793650Uy0.LJFF("status", "success");
                    c793650Uy0.LJFF("params_for_special", "uc_login");
                    c793650Uy0.LJFF("fail_info", "");
                    c793650Uy0.LIZ(0, "error_code");
                    c793650Uy0.LJFF("uid", strLIZLLL);
                    c793650Uy0.LJFF("logout_from", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.logout.LogoutManager", "com.ss.android.ugc.aweme.account.business.logout.LogoutManager$5", "onResponse", "(Lcom/bytedance/sdk/account/api/call/LogoutApiResponse;)V", "0");
                    if (MultiAccountsDataManager.LJIIJJI(strLIZLLL)) {
                        AccountLog.LIZJ("LogoutManager switchLogout", "logout current user, login anotherOne");
                        AccountSwitcher.LJIIJ(AccountSwitcher.LJI, avoidRestartData);
                    } else {
                        AccountLog.LIZJ("LogoutManager logout", "logout current user");
                        C800460VLl.LJIIIIZZ(true);
                        C800380VLd c800380VLdLJIILJJIL = C800460VLl.LJIILJJIL();
                        C0VSS c0vss = new C0VSS();
                        c0vss.LIZ.putString("previous_uid", AccountSwitcher.LJI);
                        c0vss.LIZ.putString("logoutFrom", str);
                        c0vss.LIZ.putSerializable("avoid_restart_data", avoidRestartData);
                        Bundle bundle = c0vss.LIZ;
                        c800380VLdLJIILJJIL.getClass();
                        C800380VLd.LIZIZ(bundle);
                        AccountSwitcher.LJI = "";
                        Keva.getRepo("aweme_account_keva").storeLong("last_logout_time", System.currentTimeMillis());
                    }
                } else {
                    C793650Uy0 c793650Uy02 = new C793650Uy0();
                    c793650Uy02.LJFF("status", "fail");
                    if (TextUtils.isEmpty(baseApiResponse.errorMsg)) {
                        str4 = "";
                    } else {
                        str4 = baseApiResponse.errorMsg;
                    }
                    c793650Uy02.LJFF("fail_info", str4);
                    c793650Uy02.LIZ(baseApiResponse.error, "error_code");
                    c793650Uy02.LJFF("params_for_special", "uc_login");
                    c793650Uy02.LJFF("uid", strLIZLLL);
                    c793650Uy02.LJFF("logout_from", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_result", c793650Uy02.LIZ, "com.ss.android.ugc.aweme.account.business.logout.LogoutManager", "com.ss.android.ugc.aweme.account.business.logout.LogoutManager$5", "onResponse", "(Lcom/bytedance/sdk/account/api/call/LogoutApiResponse;)V", "0");
                    StringBuilder sb = new StringBuilder();
                    if (!TextUtils.isEmpty(baseApiResponse.errorMsg)) {
                        sb.append(baseApiResponse.errorMsg);
                        sb.append("|");
                    }
                    if (!TextUtils.isEmpty(baseApiResponse.mDetailErrorMsg)) {
                        String strSubstring = baseApiResponse.mDetailErrorMsg;
                        if (sb.length() > 300) {
                            strSubstring = strSubstring.substring(0, 300);
                        }
                        sb.append(strSubstring);
                    }
                    C0VQ5.LIZ(1, baseApiResponse.error, "passport logout", sb.toString());
                    AccountLog.LIZJ("LogoutManagerlogout", "getIBDAccountApi.logout failed, errorCode: " + baseApiResponse.error + ", " + ((Object) sb));
                    C800460VLl.LJIIIIZZ(false);
                    if (baseApiResponse.error != 2050) {
                        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), C793570Uxs.LIZ(baseApiResponse)).show();
                    }
                }
                this.f.curLogoutUid = "";
            }
        });
    }
}
