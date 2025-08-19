package com.ss.android.ugc.aweme.account.service;

import O.O;
import X.C00CS;
import X.C0VEJ;
import X.C0VHK;
import X.C0VIH;
import X.C0VIY;
import X.C0VKB;
import X.C0VL0;
import X.C0VL1;
import X.C0VMX;
import X.C0VPB;
import X.C0VPS;
import X.C0VPV;
import X.C0VPW;
import X.C0VPX;
import X.C0VPY;
import X.C0VQK;
import X.C0VQO;
import X.C0VR4;
import X.C0VRX;
import X.C0VU8;
import X.C0VU9;
import X.C0VV5;
import X.C0VW1;
import X.C0X1W;
import X.C14NY;
import X.C18R7;
import X.C19927412rF;
import X.C793460Uxh;
import X.C793560Uxr;
import X.C793650Uy0;
import X.C793990UyY;
import X.C795680V3b;
import X.C797840VBj;
import X.C797950VBu;
import X.C798360VDj;
import X.C798370VDk;
import X.C798400VDn;
import X.C799290VGy;
import X.C799420VHl;
import X.C799690VIm;
import X.C800150VKg;
import X.C800170VKi;
import X.C800340VKz;
import X.C800360VLb;
import X.C800460VLl;
import X.C801390VPa;
import X.C801500VPl;
import X.C801550VPq;
import X.C802440VTb;
import X.C809190Vhy;
import X.C809310ViA;
import X.ExecutorC2017607oZ;
import X.InterfaceC1315350kDy;
import X.InterfaceC800540VLt;
import X.InterfaceC801350VOw;
import X.InterfaceC801370VOy;
import Y.AComparatorS72S0000000_19;
import Y.AContinuationS668S0100000_19;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.JsonUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.api.ICommonRequestApi;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.KickLogoutOptExperiment;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.common.TPLoginMethod;
import com.ss.android.ugc.aweme.account.business.experiment.AccountIntegratedLoginOpt;
import com.ss.android.ugc.aweme.account.business.experiment.AccountOneKeyTokenPrefetchDisableAdvance;
import com.ss.android.ugc.aweme.account.business.experiment.AccountOneKeyTokenPrefetchOpt;
import com.ss.android.ugc.aweme.account.business.experiment.TrustDataTimeOutSettings;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.login.DYLoginActivity;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeWrapActivity;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.logout.LogoutManager;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils;
import com.ss.android.ugc.aweme.account.business.phone.countrycode.ChooseCountryDialog;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.account.business.pushverify.PushConfirmHandler;
import com.ss.android.ugc.aweme.account.business.recover.RecoverAccountActivity;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper;
import com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager;
import com.ss.android.ugc.aweme.account.callback.OnCountryCodeChangeListener;
import com.ss.android.ugc.aweme.account.experiment.AccountBizRemoveLoginViewOpt;
import com.ss.android.ugc.aweme.account.experiment.AccountLogoutUseSaasExperiment;
import com.ss.android.ugc.aweme.account.experiment.AccountMultiTrustUserWhenLoginNewUiExperiment;
import com.ss.android.ugc.aweme.account.experiment.FullScreenShowThemForTest;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.account.experiment.PushSwitchSyncOptSettings;
import com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.loginguide.utils.LoginGuideKevaModelManager;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import com.ss.android.ugc.aweme.account.model.SubAccountCallbackType;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.network.AccountApiInModule;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.account.service.BaseLoginService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.account.ui.theme.FetchThemeConfigTask;
import com.ss.android.ugc.aweme.account.utils.AccountDataMonitor;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.im.OuterPush;
import com.ss.android.ugc.aweme.im.PushType;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class BaseLoginService implements ILoginService, ByteXGenericLifecycleObserver {
    public boolean a;
    public IAccountService.LoginParam b;
    public int c;
    public long d;
    public String e = "";
    public C0VPY f;

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final BaseLoginService LJJIZ() {
        this.a = true;
        return this;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final String LJJIIZ() {
        return C0VHK.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final String LJJJJI() {
        return C0VHK.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final boolean LJJJJLL() {
        IAccountService.LoginParam loginParam = this.b;
        if (loginParam != null) {
            return loginParam.LJ;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        IAccountService.LoginParam loginParam = this.b;
        if (loginParam != null && (loginParam.LIZ instanceof LifecycleOwner)) {
            ComponentCallbacks2 componentCallbacks2 = loginParam.LIZ;
            Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((LifecycleOwner) componentCallbacks2).getLifecycle().removeObserver(this);
        }
        this.b = null;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final InterfaceC801350VOw LJIIJ() {
        if (AccountLogoutUseSaasExperiment.LIZ()) {
            IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
            InterfaceC801370VOy interfaceC801370VOy = (InterfaceC801370VOy) IESAccountSaasKit.LIZ(InterfaceC801370VOy.class);
            if (interfaceC801370VOy != null) {
                return interfaceC801370VOy.LJIILIIL();
            }
            return null;
        }
        String str = C801550VPq.LIZ;
        return new InterfaceC801350VOw() { // from class: X.0VPo
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
            /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context] */
            @Override // X.InterfaceC801350VOw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C0VP6 r9, java.lang.Object r10, final X.C801270VOo r11) throws java.lang.Throwable {
                /*
                    r8 = this;
                    boolean r1 = com.ss.android.ugc.aweme.ab.KickLogoutOptExperiment.LIZ()
                    r0 = 0
                    if (r1 == 0) goto L6d
                    r2 = 0
                    if (r10 != 0) goto L27
                    java.lang.String r1 = r9.LIZ
                    java.lang.String r0 = "h5"
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    if (r0 == 0) goto L27
                    X.0VPW r10 = new X.0VPW
                    java.lang.String r0 = X.C800460VLl.LIZLLL()
                    r10.<init>(r0)
                    r10.LIZIZ = r2
                    java.lang.String r0 = r9.LIZ
                    r10.LIZJ = r0
                    java.lang.String r0 = r9.LIZIZ
                    r10.LIZLLL = r0
                L27:
                    java.lang.String r0 = r9.LIZIZ
                    X.0VPW r1 = X.C801550VPq.LIZIZ(r10, r0)
                    boolean r0 = r1.LJ
                    if (r0 == 0) goto L69
                    com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                    android.app.Activity r2 = r0.getCurrentActivity()
                    if (r2 == 0) goto L62
                    boolean r0 = r2.isFinishing()
                    if (r0 != 0) goto L62
                L3f:
                    boolean r0 = com.ss.android.ugc.aweme.account.experiment.AccountKickLogoutWhenDialogShowSettings.LIZ()
                    if (r0 == 0) goto L5c
                    X.0VQ4 r7 = new X.0VQ4
                    r7.<init>()
                L4a:
                    X.0VPy r0 = r1.LIZ()
                    java.lang.String r3 = r0.LIZIZ
                    java.lang.String r4 = r1.LJFF
                    java.util.ArrayList<kotlin.Pair<java.lang.String, java.lang.String>> r5 = r1.LJI
                    X.0VPy r6 = r1.LIZ()
                    X.C801580VPt.LIZIZ(r2, r3, r4, r5, r6, r7)
                    return
                L5c:
                    X.0VQ8 r7 = new X.0VQ8
                    r7.<init>()
                    goto L4a
                L62:
                    com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    android.content.Context r2 = r0.getApplicationContext()
                    goto L3f
                L69:
                    X.C801550VPq.LIZJ(r1, r11, r2)
                    return
                L6d:
                    r11.LIZ(r10, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C801530VPo.LIZ(X.0VP6, java.lang.Object, X.0VOo):void");
            }

            @Override // X.InterfaceC801350VOw
            public final void LIZIZ(C0VP6 c0vp6, C798910VFm c798910VFm, Object obj) throws JSONException {
                String str2;
                if (KickLogoutOptExperiment.LIZ()) {
                    C0VPW c0vpwLIZIZ = C801550VPq.LIZIZ(obj, c0vp6.LIZIZ);
                    Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
                    C793460Uxh.LIZ().LJ.LIZIZ();
                    if (c798910VFm.success) {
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
                        c793650Uy0.LJFF("uid", c0vpwLIZIZ.LIZ);
                        c793650Uy0.LJFF("logout_from", c0vpwLIZIZ.LIZLLL);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.logout.LogoutManagerV2", "com.ss.android.ugc.aweme.account.business.logout.LogoutManagerV2", "innerAfterPassportLogout", "(Lcom/bytedance/sdk/account/api/call/LogoutApiResponse;Lcom/ss/android/ugc/aweme/account/business/logout/LogoutParams;)V", ProfileManager.VERSION);
                        if (c0vps.LJ) {
                            c0vps.LIZJ++;
                        }
                        if (!TextUtils.isEmpty(c0vpwLIZIZ.LIZ) && MultiAccountsDataManager.LJIIJJI(c0vpwLIZIZ.LIZ)) {
                            AccountLog.LIZJ("LogoutManagerV2 switchLogout", "logout current user, login anotherOne, lastUid=" + AccountSwitcher.LJI);
                            AccountSwitcher.LJIIJ(AccountSwitcher.LJI, c0vpwLIZIZ.LJIIIIZZ);
                        } else {
                            AccountLog.LIZJ("LogoutManagerV2 logout", "logout current user");
                            C800460VLl.LJIIIIZZ(true);
                            C800380VLd c800380VLdLJIILJJIL = C800460VLl.LJIILJJIL();
                            C0VSS c0vss = new C0VSS();
                            c0vss.LIZ.putString("previous_uid", AccountSwitcher.LJI);
                            c0vss.LIZ.putString("logoutFrom", c0vpwLIZIZ.LIZLLL);
                            c0vss.LIZ.putSerializable("avoid_restart_data", c0vpwLIZIZ.LJIIIIZZ);
                            Bundle bundle = c0vss.LIZ;
                            c800380VLdLJIILJJIL.getClass();
                            C800380VLd.LIZIZ(bundle);
                            AccountSwitcher.LJI = "";
                            c0vps.LIZIZ(false);
                            Keva.getRepo("aweme_account_keva").storeLong("last_logout_time", System.currentTimeMillis());
                        }
                    } else {
                        C793650Uy0 c793650Uy02 = new C793650Uy0();
                        c793650Uy02.LJFF("status", "fail");
                        if (TextUtils.isEmpty(c798910VFm.errorMsg)) {
                            str2 = "";
                        } else {
                            str2 = c798910VFm.errorMsg;
                        }
                        c793650Uy02.LJFF("fail_info", str2);
                        c793650Uy02.LIZ(c798910VFm.error, "error_code");
                        c793650Uy02.LJFF("params_for_special", "uc_login");
                        c793650Uy02.LJFF("uid", c0vpwLIZIZ.LIZ);
                        c793650Uy02.LJFF("logout_from", c0vpwLIZIZ.LIZLLL);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_result", c793650Uy02.LIZ, "com.ss.android.ugc.aweme.account.business.logout.LogoutManagerV2", "com.ss.android.ugc.aweme.account.business.logout.LogoutManagerV2", "innerAfterPassportLogout", "(Lcom/bytedance/sdk/account/api/call/LogoutApiResponse;Lcom/ss/android/ugc/aweme/account/business/logout/LogoutParams;)V", ProfileManager.VERSION);
                        StringBuilder sb = new StringBuilder();
                        if (!TextUtils.isEmpty(c798910VFm.errorMsg)) {
                            sb.append(c798910VFm.errorMsg);
                            sb.append("|");
                        }
                        if (!TextUtils.isEmpty(c798910VFm.mDetailErrorMsg)) {
                            String strSubstring = c798910VFm.mDetailErrorMsg;
                            if (sb.length() > 300) {
                                strSubstring = strSubstring.substring(0, 300);
                            }
                            sb.append(strSubstring);
                        }
                        C0VQ5.LIZ(1, c798910VFm.error, "passport logout", sb.toString());
                        AccountLog.LIZJ("LogoutManagerV2logout", "getIBDAccountApi.logout failed, errorCode: " + c798910VFm.error + ", " + ((Object) sb));
                        C800460VLl.LJIIIIZZ(false);
                        if (c798910VFm.error != 2050) {
                            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), C793570Uxs.LIZ(c798910VFm)).show();
                        }
                    }
                    C801550VPq.LIZIZ = "";
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final List LJIILJJIL() {
        if (!C0VIH.LIZ(AppContextManager.INSTANCE.getApplicationContext())) {
            return new ArrayList();
        }
        LoginMethodManager.LIZ.getClass();
        Sequence map = SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.sortedWith(CollectionsKt___CollectionsKt.asSequence(LoginMethodManager.LIZ()), new AComparatorS72S0000000_19(23)), AFLambdaS377S0000000_19.get$arr$(260));
        SequencesKt___SequencesKt.take(map, 5);
        return SequencesKt___SequencesKt.toMutableList(map);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final boolean LJJIJ() {
        AwemeAccountStrategyService.LIZ.getClass();
        if (!C0VW1.LIZ().LIZ("force_login_guide").optBoolean("avoid_other_guide", false)) {
            return false;
        }
        if (DateUtils.LIZIZ(System.currentTimeMillis()) - DateUtils.LIZIZ(LoginGuideKevaModelManager.LIZ("common_login", "force_login_guide").LJFF()) >= 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJJJZ() {
        Activity[] activityStack;
        Lazy lazy = AccountBizRemoveLoginViewOpt.LIZ;
        if (((Number) AccountBizRemoveLoginViewOpt.LIZ.getValue()).intValue() > 0 && (activityStack = ActivityStack.getActivityStack()) != null) {
            for (Activity activity : activityStack) {
                if (activity instanceof BaseDYLoginActivity) {
                    ((BaseDYLoginActivity) activity).finish();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final List<C801390VPa> LJFF() {
        LinkedList linkedList = new LinkedList(CollectionsKt__CollectionsJVMKt.listOf(new C801390VPa("Phone", "mobile")));
        linkedList.add(new C801390VPa("头条", "toutiao_v2"));
        linkedList.add(new C801390VPa("QQ", "qzone_sns"));
        linkedList.add(new C801390VPa("微信", "weixin"));
        linkedList.add(new C801390VPa("微博", "sina_weibo"));
        return linkedList;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final List<JSONObject> LJJIIJZLJL() {
        Object next;
        LoginMethodManager.LIZ.getClass();
        List listLIZ = LoginMethodManager.LIZ();
        List<C801500VPl> list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(MultiAccountsDataManager.LIZLLL()), AFLambdaS377S0000000_19.get$arr$(261))));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (C801500VPl c801500VPl : list) {
            int i2 = i + 1;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                Object next2 = it.next();
                if (Intrinsics.areEqual(((BaseLoginMethod) next2).getUid(), c801500VPl.LJIIIZ())) {
                    arrayList2.add(next2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            if (!it2.hasNext()) {
                next = null;
            } else {
                next = it2.next();
                if (it2.hasNext()) {
                    Date expires = ((BaseLoginMethod) next).getExpires();
                    do {
                        Object next3 = it2.next();
                        Date expires2 = ((BaseLoginMethod) next3).getExpires();
                        if (expires.compareTo(expires2) < 0) {
                            next = next3;
                            expires = expires2;
                        }
                    } while (it2.hasNext());
                }
            }
            arrayList.add(new C0VR4(c801500VPl.LJFF(), c801500VPl.LJIIIZ(), C799290VGy.LIZ((BaseLoginMethod) next), i).LIZJ());
            i = i2;
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJI(String str) {
        PushSwitchAccountManager.LIZJ(str, null, null);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final boolean LJJJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return activity instanceof DYLoginActivity;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJJJJL(Context context) {
        LJJ(context, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJJJLI(Bundle bundle) {
        List<C0VL1> list = C0VIY.LIZ;
        C800340VKz.LIZ(bundle);
    }

    public static final class FetchDid<TTaskResult> implements Continuation<TTaskResult, TTaskResult> {
        public final WeakReference<IAccountService.LoginParam> a;
        public Function1<? super Boolean, Unit> b;

        public FetchDid(WeakReference<IAccountService.LoginParam> weakParam) {
            Intrinsics.checkNotNullParameter(weakParam, "weakParam");
            this.a = weakParam;
        }

        @Override // bolts.Continuation
        public final TTaskResult then(Task<TTaskResult> task) {
            WeakReference<Function1<Boolean, Unit>> weakReference;
            Function1<Boolean, Unit> function1;
            if (SettingsManager.getInstance().getBooleanValue("login_device_id_check_settings", true)) {
                if (C800150VKg.LIZ()) {
                    if (task == null) {
                        return null;
                    }
                    return task.getResult();
                }
                final IAccountService.LoginParam loginParam = this.a.get();
                if (loginParam == null) {
                    if (task == null) {
                        return null;
                    }
                    return task.getResult();
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                TimonTransmit.android_app_Activity_runOnUiThread(loginParam.LIZ, new Runnable() { // from class: X.0VHp
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!loginParam.LIZJ.getBoolean("is_ignore_show_loading", false)) {
                            Ref.ObjectRef<AccountStatusViewDialog> objectRef2 = objectRef;
                            C800170VKi c800170VKi = C800150VKg.LIZ;
                            Activity activity = loginParam.LIZ;
                            Intrinsics.checkNotNullExpressionValue(activity, "activity");
                            ?? accountStatusViewDialog = new AccountStatusViewDialog(activity, new C1256104p2(activity), R.style.__res_0x7f120641);
                            accountStatusViewDialog.enableBackPress(true);
                            objectRef2.element = accountStatusViewDialog;
                        }
                        C0X1W.LIZJ(objectRef.element);
                    }
                });
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                this.b = new ALambdaS492S0200000_19(objectRef, (Ref.ObjectRef<AccountStatusViewDialog>) taskCompletionSource, (TaskCompletionSource<Boolean>) 69);
                if (C00CS.LIZ) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "BaseLoginService$FetchDid_then");
                    transmitHandler.postDelayed(new Runnable(this) { // from class: X.0VKd
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ BaseLoginService.FetchDid<TTaskResult> a;

                        {
                            this.a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z;
                            boolean z2;
                            boolean z3;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("FetchDid timeout; fetchDidCallback is null -> ");
                            boolean z4 = true;
                            if (this.a.b == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            sb.append(z);
                            sb.append("; loadingDialog is null -> ");
                            if (objectRef.element == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            sb.append(z2);
                            AccountLog.LIZJ("loginService", StringBuilderCache.release(sb));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("account_login_fetch_did_timeout_fetchDidCallback=");
                            if (this.a.b == null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            sb2.append(z3);
                            sb2.append("_loadingDialog=");
                            if (objectRef.element != null) {
                                z4 = false;
                            }
                            sb2.append(z4);
                            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
                            Function1<? super Boolean, Unit> function12 = this.a.b;
                            if (function12 != null) {
                                function12.invoke(Boolean.FALSE);
                            }
                        }
                    }, PageSessionHandleDelay.DEFAULT);
                }
                Activity activity = loginParam.LIZ;
                Intrinsics.checkNotNullExpressionValue(activity, "activity");
                Function1<? super Boolean, Unit> function12 = this.b;
                C800170VKi c800170VKi = C800150VKg.LIZ;
                if (c800170VKi != null && (weakReference = c800170VKi.LIZ) != null && (function1 = weakReference.get()) != null) {
                    function1.invoke(Boolean.FALSE);
                }
                C800150VKg.LIZ = new C800170VKi(activity, function12);
                if (AppLog.getSwitchToBdtracker()) {
                    com.bytedance.applog.AppLog.resetAndReInstall(PageSessionHandleDelay.DEFAULT, null);
                } else {
                    DeviceRegisterManager.updateDidAndIid();
                }
                try {
                    taskCompletionSource.getTask().waitForCompletion();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.se.bas154", "the2", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
                if (task == null) {
                    return null;
                }
                return task.getResult();
            }
            if (task == null) {
                return null;
            }
            return task.getResult();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LIZJ(IAccountService.LoginParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        showLoginAndRegisterView(param);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJIJIL(C0VL0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<C0VL1> list = C0VIY.LIZ;
        C0VIY.LIZIZ.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJJJJ(C0VL0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<C0VL1> list = C0VIY.LIZ;
        C0VIY.LIZIZ.addIfAbsent(listener);
    }

    public Continuation<List<BaseLoginMethod>, Unit> LJJJJZI(final WeakReference<IAccountService.LoginParam> weakParam) {
        Intrinsics.checkNotNullParameter(weakParam, "weakParam");
        return new Continuation<TTaskResult, TContinuationResult>(weakParam) { // from class: X.0VHo
            public final WeakReference<IAccountService.LoginParam> a;

            public final IAccountService.LoginParam LIZ() {
                return this.a.get();
            }

            {
                Intrinsics.checkNotNullParameter(weakParam, "weakParam");
                this.a = weakParam;
            }

            /* JADX WARN: Type inference failed for: r0v44, types: [T, java.util.List] */
            @Override // bolts.Continuation
            public final TContinuationResult then(Task<TTaskResult> task) {
                BaseLoginMethod baseLoginMethodLIZLLL;
                List<String> arrayList;
                Activity activity;
                String string;
                PhoneNumberUtil.PhoneNumber phoneNumber;
                Bundle bundle;
                String string2;
                Bundle bundle2;
                Bundle bundle3;
                Bundle bundle4;
                Bundle bundle5;
                ArrayList<String> stringArrayList;
                Bundle bundle6;
                IAccountService.LoginParam loginParamLIZ = LIZ();
                if (loginParamLIZ != null && (bundle6 = loginParamLIZ.LIZJ) != null && bundle6.getBoolean("force_use_default_login_method", false)) {
                    baseLoginMethodLIZLLL = new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
                } else {
                    baseLoginMethodLIZLLL = LoginMethodManager.LIZLLL();
                }
                IAccountService.LoginParam loginParamLIZ2 = LIZ();
                if (loginParamLIZ2 == null || (bundle5 = loginParamLIZ2.LIZJ) == null || (stringArrayList = bundle5.getStringArrayList("authorize_hide_platforms")) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) stringArrayList)) == null) {
                    arrayList = new ArrayList();
                }
                LoginMethodManager.LIZ.getClass();
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll((List) callScope.getCallResult().value);
                StringBuilder sb = new StringBuilder();
                for (String str : arrayList) {
                    if (!StringsKt__StringsKt.contains$default((CharSequence) sb, (CharSequence) str, false, 2, (Object) null)) {
                        sb.append(str);
                        sb.append("|");
                    }
                }
                String string3 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                if (baseLoginMethodLIZLLL instanceof TPLoginMethod) {
                    TPLoginMethod tPLoginMethod = (TPLoginMethod) baseLoginMethodLIZLLL;
                    if (StringsKt__StringsKt.contains$default((CharSequence) string3, (CharSequence) tPLoginMethod.getPlatform(), false, 2, (Object) null) && !tPLoginMethod.getLoginFromFeedPage()) {
                        baseLoginMethodLIZLLL = new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
                    }
                }
                IAccountService.LoginParam loginParamLIZ3 = LIZ();
                if (loginParamLIZ3 != null && (activity = loginParamLIZ3.LIZ) != null) {
                    Intent intent = new Intent(activity, (Class<?>) DYLoginActivity.class);
                    IAccountService.LoginParam loginParamLIZ4 = LIZ();
                    if (loginParamLIZ4 != null && (bundle4 = loginParamLIZ4.LIZJ) != null) {
                        intent.putExtras(bundle4);
                    }
                    intent.putExtra("need_hide_login_way", string3);
                    intent.putExtra("login_last_platform_trust", baseLoginMethodLIZLLL.getLastIsReliableLogin());
                    intent.putExtra("trigger", 0);
                    IAccountService.LoginParam loginParamLIZ5 = LIZ();
                    if (loginParamLIZ5 != null && (bundle3 = loginParamLIZ5.LIZJ) != null) {
                        string = bundle3.getString("auth_from_app", "");
                    } else {
                        string = null;
                    }
                    intent.putExtra("auth_app", string);
                    IAccountService.LoginParam loginParamLIZ6 = LIZ();
                    if (loginParamLIZ6 != null && (bundle = loginParamLIZ6.LIZJ) != null && bundle.containsKey("force_use_login_method")) {
                        IAccountService.LoginParam loginParamLIZ7 = LIZ();
                        if (loginParamLIZ7 != null && (bundle2 = loginParamLIZ7.LIZJ) != null) {
                            string2 = bundle2.getString("force_use_login_method", "");
                        } else {
                            string2 = null;
                        }
                        intent.putExtra("FORCE_LOGIN_METHOD", string2);
                    }
                    if (baseLoginMethodLIZLLL.isEmpty()) {
                        BaseLoginMethod baseLoginMethodLJII = LoginMethodManager.LJII();
                        if ((baseLoginMethodLJII instanceof PhoneLoginMethod) && (phoneNumber = ((PhoneLoginMethod) baseLoginMethodLJII).getPhoneNumber()) != null) {
                            intent.putExtra("last_phone_number_logined", phoneNumber);
                        }
                    } else {
                        Intrinsics.checkNotNull(intent.putExtra("bundle_last_login_method", baseLoginMethodLIZLLL));
                    }
                    if (!activity.isFinishing()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                    } else {
                        intent.addFlags(268435456);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(AppContextManager.INSTANCE.getApplicationContext(), intent);
                    }
                    Keva.getRepo("login").storeLong("last_login_or_first_launch", System.currentTimeMillis());
                }
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final boolean LJIJJLI(String str) {
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.arrayListOf("com.ss.android.ugc.aweme.auth.AccountGroupAuthActivity", "com.ss.android.ugc.aweme.account.shared.auth.AccountGroupAuthActivity", "com.ss.android.ugc.aweme.lite.auth.AccountGroupAuthActivity"), str);
    }

    public final void LJJJLIIL(IAccountService.LoginParam loginParam) {
        this.b = loginParam;
        if (!this.a) {
            ComponentCallbacks2 componentCallbacks2 = loginParam.LIZ;
            if (componentCallbacks2 instanceof LifecycleOwner) {
                Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                ((LifecycleOwner) componentCallbacks2).getLifecycle().addObserver(this);
            }
        }
        this.a = false;
    }

    public static void LJJJLZIJ(Activity activity) {
        DmtDialog.Builder builder = new DmtDialog.Builder(activity);
        builder.setNegativeButton(activity.getString(R.string.__res_0x7f110ec2), new DialogInterface.OnClickListener() { // from class: X.0VPd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.setMessage(activity.getString(R.string.__res_0x7f11196d));
        builder.create().showDefaultDialog().setCanceledOnTouchOutside(true);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJIIL(PushType pushType) {
        Intrinsics.checkNotNullParameter(pushType, "pushType");
        PushSwitchAccountManager.LIZIZ = false;
        PushSwitchAccountManager.LIZJ("多账号通知切换完成,重置标记位", null, null);
        if (((Boolean) PushSwitchSyncOptSettings.LIZ.getValue()).booleanValue() && (pushType instanceof OuterPush)) {
            C809190Vhy.LIZ.setState(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final boolean LJIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = UserManager.c;
        if (C0VMX.LIZ.LIZIZ().isUserCancelled()) {
            Intent intent = new Intent(context, (Class<?>) RecoverAccountActivity.class);
            intent.addFlags(268435456);
            if (!TextUtils.isEmpty("enter_from_login_ui_routine")) {
                intent.putExtra("enter_from", "enter_from_login_ui_routine");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final String LJIJJ(boolean z) {
        if (TextUtils.isEmpty(this.e)) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.e = StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null);
        }
        String str = this.e;
        if (z) {
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            this.e = StringsKt__StringsJVMKt.replace$default(string2, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null);
        }
        return str;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0VPY, java.lang.Object] */
    public final void LJJJZ(final IAccountService.LoginParam loginParam) {
        if (loginParam.LIZJ.getBoolean("need_theme_config", false)) {
            FetchThemeConfigTask.a.getClass();
            if (!FetchThemeConfigTask.b) {
                ?? r1 = new InterfaceC800540VLt() { // from class: X.0VPY
                    @Override // X.InterfaceC800540VLt
                    public final void LIZ() {
                        FetchThemeConfigTask fetchThemeConfigTask = FetchThemeConfigTask.a;
                        C0VPY c0vpy = this.LIZ.f;
                        fetchThemeConfigTask.getClass();
                        if (c0vpy != null) {
                            ((ArrayList) FetchThemeConfigTask.c).remove(c0vpy);
                        }
                        this.LIZ.f = null;
                        this.LIZ.LJJJLL(loginParam);
                    }
                };
                this.f = r1;
                ((ArrayList) FetchThemeConfigTask.c).add(r1);
                FetchThemeConfigTask.LIZ();
                return;
            }
        }
        LJJJLL(loginParam);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJIILL(Uri uri) {
        String queryParameter;
        if (uri != null && (queryParameter = uri.getQueryParameter("open_id")) != null) {
            String str = C0VQO.LIZ;
            C0VQO.LIZ = queryParameter;
            C0VQO.LIZIZ = uri;
            if (!AccountProxyService.get().userService().isLogin()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("outside_app_");
                String queryParameter2 = uri.getQueryParameter("app_name");
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                sb.append(queryParameter2);
                String strRelease = StringBuilderCache.release(sb);
                AccountProxyService.get().addLoginOrLogoutListener(C0VQO.LIZJ);
                ILoginService iLoginServiceLoginService = AccountProxyService.get().loginService();
                IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    loginParamBuilder.setActivity(currentActivity);
                }
                loginParamBuilder.setEnterFrom(strRelease);
                loginParamBuilder.setEnterMethod("launch");
                iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
                return;
            }
            C0VQO.LIZ(uri, queryParameter);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0VPe] */
    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJIJI(String str) {
        if (str != null && str.length() != 0) {
            String currentUid = AccountProxyService.userService().getCurUserId();
            String currentSecUid = AccountProxyService.userService().getCurSecUserId();
            AccountSwitcher accountSwitcher = AccountSwitcher.LIZ;
            Intrinsics.checkNotNull(currentUid);
            Intrinsics.checkNotNull(currentSecUid);
            accountSwitcher.getClass();
            Intrinsics.checkNotNullParameter(currentUid, "currentUid");
            Intrinsics.checkNotNullParameter(currentSecUid, "currentSecUid");
            if ((StringExtKt.isNotNullOrEmpty(currentUid) && !Intrinsics.areEqual(currentUid, "0")) || (StringExtKt.isNotNullOrEmpty(currentSecUid) && !Intrinsics.areEqual(currentSecUid, "0"))) {
                Lazy lazy = AccountSwitcher.LJFF;
                C0VPX c0vpx = (C0VPX) ((Map) lazy.getValue()).get(str);
                if (c0vpx != 0 && !Intrinsics.areEqual(c0vpx.LIZ, currentUid) && !Intrinsics.areEqual(c0vpx.LIZIZ, currentSecUid)) {
                    c0vpx.LIZ(new Object() { // from class: X.0VPe
                    });
                }
                TypeIntrinsics.asMutableMap(lazy.getValue()).remove(str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final boolean LJJJIL(Uri uri) {
        String curSecUserId;
        boolean z;
        if (uri != null) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null) {
                curSecUserId = iAccountUserServiceUserService.getCurSecUserId();
            } else {
                curSecUserId = null;
            }
            String queryParameter = uri.getQueryParameter("sec_target_uid");
            if (!TextUtils.equals(ProfileManager.VERSION, uri.getQueryParameter("backstage_push"))) {
                AccountProxyService.loginService().LJJI("openurl 中未携带 backstage_push 标识");
                PushSwitchAccountManager.LJ(1, null, curSecUserId, queryParameter);
            } else {
                if (curSecUserId != null && curSecUserId.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && queryParameter != null && queryParameter.length() != 0) {
                    if (TextUtils.equals(curSecUserId, queryParameter)) {
                        PushSwitchAccountManager.LIZJ("needSwitchAccount false: 当前账号信息", null, null);
                        PushSwitchAccountManager.LJ(2, null, curSecUserId, queryParameter);
                        return false;
                    }
                    PushSwitchAccountManager.LIZJ("needSwitchAccount: true", null, null);
                    return true;
                }
                PushSwitchAccountManager.LIZJ("needSwitchAccount false: uid 无效", null, null);
                PushSwitchAccountManager.LJ(2, null, curSecUserId, queryParameter);
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final String LJJJJ(String str) {
        Object next;
        if (str != null && str.length() != 0) {
            LoginMethodManager.LIZ.getClass();
            List listLIZ = LoginMethodManager.LIZ();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                Object next2 = it.next();
                if (Intrinsics.areEqual(((BaseLoginMethod) next2).getUid(), str)) {
                    arrayList.add(next2);
                }
            }
            Iterator it2 = arrayList.iterator();
            if (!it2.hasNext()) {
                next = null;
            } else {
                next = it2.next();
                if (it2.hasNext()) {
                    Date expires = ((BaseLoginMethod) next).getExpires();
                    do {
                        Object next3 = it2.next();
                        Date expires2 = ((BaseLoginMethod) next3).getExpires();
                        if (expires.compareTo(expires2) < 0) {
                            next = next3;
                            expires = expires2;
                        }
                    } while (it2.hasNext());
                }
            }
            return C799290VGy.LIZ((BaseLoginMethod) next);
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJJJIZL(int i) throws JSONException {
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        AccountTimeConsumingMonitor accountTimeConsumingMonitorLIZ = C793460Uxh.LIZ();
        if (i != 0) {
            if (i == 1) {
                C0VPV c0vpv = accountTimeConsumingMonitorLIZ.LIZLLL;
                if (c0vpv.LIZLLL) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c0vpv.LIZJ.put("total_duration", jCurrentTimeMillis - c0vpv.LIZ);
                    c0vpv.LIZJ.put("handle_duration", jCurrentTimeMillis - c0vpv.LIZIZ);
                    C795680V3b.LIZ("switch_account_monitor", c0vpv.LIZJ);
                    c0vpv.LIZLLL = false;
                    return;
                }
                return;
            }
            return;
        }
        accountTimeConsumingMonitorLIZ.LIZIZ.LIZJ(false);
        C0VPS c0vps = accountTimeConsumingMonitorLIZ.LIZJ;
        if (!c0vps.LJ) {
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        c0vps.LIZLLL.put("total_duration", jCurrentTimeMillis2 - c0vps.LIZ);
        c0vps.LIZLLL.put("handle_duration", jCurrentTimeMillis2 - c0vps.LIZIZ);
        c0vps.LIZLLL.put("logout_account_count", c0vps.LIZJ);
        C795680V3b.LIZ("logout_success_monitor", c0vps.LIZLLL);
        c0vps.LJ = false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJIJIIJI(boolean z) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "ProfilePreferences", 0);
        if (this.d == 0) {
            this.c = sharedPreferences.getInt("last_upload_account_num", 0);
            this.d = sharedPreferences.getLong("last_upload_account_num_time", 0L);
        }
        int size = C800460VLl.LIZ().allUidList().size();
        if (!z) {
            if (C800460VLl.LJI()) {
                if (DateUtils.isSameDay(this.d) && this.c == size) {
                    return;
                }
            } else {
                return;
            }
        }
        this.c = size;
        this.d = Calendar.getInstance().getTime().getTime();
        sharedPreferences.edit().putInt("last_upload_account_num", this.c).apply();
        sharedPreferences.edit().putLong("last_upload_account_num_time", this.d).apply();
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZ(this.c, "account_num");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_account_status", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.service.BaseLoginService", "com.ss.android.ugc.aweme.account.service.BaseLoginService", "uploadAccountNum", "(Z)V", "0");
    }

    public final void LJJJLL(IAccountService.LoginParam loginParam) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loginService login start by ");
        sb.append(loginParam.LIZIZ);
        AccountLog.LIZJ("login", StringBuilderCache.release(sb));
        AccountDataMonitor.LIZIZ(0);
        C0VHK.LIZ = loginParam.LIZJ.getString("enter_method", "");
        C0VHK.LIZIZ = loginParam.LIZJ.getString("enter_from", "");
        String string = loginParam.LIZJ.getString("themeId", "");
        if (TextUtils.isEmpty(string) || TextUtils.equals(string, "default")) {
            Lazy lazy = FullScreenShowThemForTest.LIZ;
            if (!TextUtils.isEmpty((String) lazy.getValue())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("force use theme id ");
                sb2.append((String) lazy.getValue());
                AccountLog.LIZIZ(StringBuilderCache.release(sb2));
                loginParam.LIZJ.putString("themeId", (String) lazy.getValue());
            }
        }
        LoginMethodManager.LJFF(Task.UI_THREAD_EXECUTOR).onSuccess((Continuation<List<BaseLoginMethod>, TContinuationResult>) new Continuation() { // from class: X.02fa
            @Override // bolts.Continuation
            public final Object then(Task obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getResult();
            }
        }, Task.UI_THREAD_EXECUTOR).continueWith(new FetchDid(new WeakReference(loginParam)), Task.BACKGROUND_EXECUTOR).continueWith(LJJJJZI(new WeakReference<>(loginParam)));
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void showLoginAndRegisterView(final IAccountService.LoginParam param) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(param, "param");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C797840VBj c797840VBj = C793460Uxh.LIZ().LIZ;
        c797840VBj.LIZ = 0L;
        c797840VBj.LIZIZ = 0L;
        c797840VBj.LIZJ = "";
        c797840VBj.LIZLLL = new JSONObject();
        c797840VBj.LJ = false;
        c797840VBj.LIZ = System.currentTimeMillis();
        c797840VBj.LJ = true;
        C798360VDj.LIZ.LIZ();
        C798370VDk c798370VDk = C798360VDj.LIZJ;
        c798370VDk.LIZ = 0L;
        c798370VDk.LIZJ = null;
        c798370VDk.LIZLLL = null;
        c798370VDk.LIZIZ = false;
        c798370VDk.LIZ = System.currentTimeMillis();
        c798370VDk.LIZJ = new C798400VDn(0);
        c798370VDk.LIZIZ = true;
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            Log.INSTANCE.d("loginService", "showLoginAndRegisterView fail as PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()");
            Activity activity = param.LIZ;
            if (activity != null) {
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                String str = param.LIZIZ;
                if (str == null) {
                    str = "";
                }
                c793650Uy0.LJFF("enter_from", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("user_not_agree_privacy_policy", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.service.BaseLoginService", "com.ss.android.ugc.aweme.account.service.BaseLoginService", "showLoginAndRegisterView", "(Lcom/ss/android/ugc/aweme/account/service/IAccountService$LoginParam;)V", "0");
                DuxToast.showText(activity, "暂无法登录，请于首页个人信息保护指引弹窗操作同意");
            }
            IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult = param.LIZLLL;
            if (onLoginAndLogoutResult != null) {
                onLoginAndLogoutResult.onResult(1, 3, "");
                return;
            }
            return;
        }
        boolean z = param.LIZJ.getBoolean("only_one_login_activity", false);
        AccountLog.LIZIZ("BaseDYLoginActivity hasShown is " + BaseDYLoginActivity.o + ",only one login activity is " + z);
        if (BaseDYLoginActivity.o && z) {
            Log.INSTANCE.d("loginService", "showLoginAndRegisterView fail as BaseDYLoginActivity.hasShown");
            IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult2 = param.LIZLLL;
            if (onLoginAndLogoutResult2 != null) {
                onLoginAndLogoutResult2.onResult(1, 3, "");
                return;
            }
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            Log.INSTANCE.d("loginService", "showLoginAndRegisterView fail as businessService().isGuestMode()");
            if (param.LIZ != null) {
                IComplianceBusinessService iComplianceBusinessServiceBusinessService = ComplianceServiceProvider.businessService();
                Activity activity2 = param.LIZ;
                Intrinsics.checkNotNullExpressionValue(activity2, "activity");
                iComplianceBusinessServiceBusinessService.showExitGuestModeDialog(activity2);
            }
            IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult3 = param.LIZLLL;
            if (onLoginAndLogoutResult3 != null) {
                onLoginAndLogoutResult3.onResult(1, 3, "");
                return;
            }
            return;
        }
        boolean z2 = param.LIZJ.getBoolean("is_switching_account", false);
        if (AccountIntegratedLoginOpt.LIZ() && (!AccountProxyService.userService().isLogin() || (z2 && AccountMultiTrustUserWhenLoginNewUiExperiment.LIZ()))) {
            ArrayList<String> stringArrayList = param.LIZJ.getStringArrayList("trust_user_filter_list");
            if (stringArrayList == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(stringArrayList)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            FetchIntegratedLoginDataTask fetchIntegratedLoginDataTask = FetchIntegratedLoginDataTask.a;
            fetchIntegratedLoginDataTask.getClass();
            FetchIntegratedLoginDataTask.LJFF(listEmptyList, z2);
            if (((Boolean) AccountIntegratedLoginOpt.LIZIZ.getValue()).booleanValue()) {
                fetchIntegratedLoginDataTask.LJI(((Number) TrustDataTimeOutSettings.LIZ.getValue()).longValue());
            }
        }
        C0VRX.LIZ();
        if (C0VRX.LJJIII.LIZ) {
            AccountLog.LIZJ("loginService", "showLoginAndRegisterView, enable ip check opt, force refresh token");
            OneKeyLoginUtils.LJIIIIZZ("login_token_prefetch", true);
        } else if (AccountOneKeyTokenPrefetchOpt.LIZ() && ((Number) AccountOneKeyTokenPrefetchDisableAdvance.LIZ.getValue()).intValue() <= 0) {
            Lazy<PrefetchPhoneService> lazy2 = PrefetchPhoneService.LJII;
            if (C0VEJ.LIZ().LJ()) {
                OneKeyLoginUtils.LJIIIIZZ("login_token_prefetch", false);
            }
        }
        LJJJLIIL(param);
        C793990UyY.LIZ = "OpenLogin";
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            Log.INSTANCE.d("loginService", "showLoginAndRegisterView recursive as businessService().isGuestMode()");
            ComplianceServiceProvider.teenModeService().showLock(new InterfaceC1315350kDy<Boolean>() { // from class: X.0VPb
                @Override // X.InterfaceC1315350kDy
                public final void onSuccess(Boolean bool) {
                    bool.booleanValue();
                    this.LIZ.LJJJZ(param);
                }
            }, "");
        } else {
            LJJJZ(param);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LIZ(String str, String str2) {
        PushConfirmHandler.LIZIZ.getValue().LIZ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJII(String str, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        PushSwitchAccountManager.LIZIZ(str, callback);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJJ(Context context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (jSONObject != null) {
            C799690VIm.LIZ(context, null, jSONObject, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJIIJ(Context context, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            C802440VTb.LIZ((Activity) context, jSONObject, false, false, null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJ(URI uri, long j) {
        String string;
        CharSequence charSequenceSubSequence;
        C793560Uxr c793560Uxr;
        C797950VBu c797950VBu = C798360VDj.LIZIZ;
        if (c797950VBu.LIZJ && j > 50 && uri != null && (string = uri.toString()) != null && string.length() > 0 && (charSequenceSubSequence = string.subSequence(0, Math.min(StringsKt__StringsKt.getLastIndex(string), 100))) != null && new Regex("passport.*login").containsMatchIn(charSequenceSubSequence) && (c793560Uxr = c797950VBu.LJI) != null) {
            c793560Uxr.LIZLLL = j;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJII(String dTicket, String secUid) {
        Intrinsics.checkNotNullParameter(dTicket, "dTicket");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Regex regex = C800360VLb.LIZ;
        C800360VLb.LIZ(secUid).storeString("d_ticket", dTicket);
        KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme_user", 0).edit().putString("one_login_d_ticket", dTicket).apply();
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJIII(User user, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(user, "user");
        LoginMethodName loginMethodName = LoginMethodName.DEFAULT;
        CommonUserInfo.Companion.getClass();
        LoginMethodManager.LJIIJJI(new BaseLoginMethod(uid, loginMethodName, C799420VHl.LIZ(user), new Date(System.currentTimeMillis() + 2592000000L)));
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJIJIIJIL(String str, final C0VU9 c0vu9) {
        BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/transfer/get_token/", MapsKt__MapsKt.mapOf(TuplesKt.to("state", str), TuplesKt.to("response_format_type", "app")), new AbsApiCall<CommonRequestResponse>() { // from class: X.0VIJ
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                JSONObject jSONObject;
                CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                if (commonRequestResponse != null) {
                    jSONObject = commonRequestResponse.data;
                } else {
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    C0VID<String> c0vid = c0vu9;
                    if (c0vid != null) {
                        c0vid.onError(-1, "response data is null");
                        return;
                    }
                    return;
                }
                if (commonRequestResponse.success) {
                    String strOptString = commonRequestResponse.data.optString("token");
                    if (TextUtils.isEmpty(strOptString)) {
                        C0VID<String> c0vid2 = c0vu9;
                        if (c0vid2 == null) {
                            return;
                        }
                        c0vid2.onError(-1, "token is empty");
                        return;
                    }
                    C0VID<String> c0vid3 = c0vu9;
                    if (c0vid3 == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(strOptString);
                    c0vid3.onResponse(strOptString);
                    return;
                }
                C0VID<String> c0vid4 = c0vu9;
                if (c0vid4 == null) {
                    return;
                }
                c0vid4.onError(commonRequestResponse.error, commonRequestResponse.errorMsg);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJIJL(FragmentActivity fragmentActivity, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (fragmentActivity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("login_title", title);
        bundle.putString("loginDesc", title);
        bundle.putBoolean("is_login_guide", true);
        bundle.putString("login_guide_scene", "feed_btn");
        bundle.putBoolean("login_activity_without_anim", true);
        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
        loginParamBuilder.setActivity(fragmentActivity);
        loginParamBuilder.LIZLLL = bundle;
        loginParamBuilder.setEnterFrom("homepage_hot");
        loginParamBuilder.setEnterMethod("login_notify_button");
        loginParamBuilder.LJI = true;
        IAccountService.LoginParam loginParamBuild = loginParamBuilder.build();
        Intrinsics.checkNotNull(loginParamBuild);
        LIZJ(loginParamBuild);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJIJLIJ(IAccountService.LoginParam param, C801390VPa platformInfo) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(platformInfo, "platformInfo");
        LJJJLIIL(param);
        C0VHK.LIZ = param.LIZJ.getString("enter_method", "");
        C0VHK.LIZIZ = param.LIZJ.getString("enter_from", "");
        if (Intrinsics.areEqual(platformInfo.LIZIZ, "mobile")) {
            showLoginAndRegisterView(param);
            return;
        }
        Intent intent = new Intent(param.LIZ, (Class<?>) AuthorizeWrapActivity.class);
        intent.putExtras(param.LIZJ);
        intent.putExtra("platform", platformInfo.LIZIZ);
        intent.putExtra("is_login", true);
        intent.putExtra("enter_from", C0VHK.LIZIZ);
        intent.putExtra("enter_method", C0VHK.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(param.LIZ, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0VPR, com.bytedance.sdk.account.api.call.AbsApiCall] */
    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJJJL(final JSONObject jSONObject, final C14NY loginSuccessCallback) {
        if (jSONObject != null) {
            Intrinsics.checkNotNullParameter(loginSuccessCallback, "loginSuccessCallback");
            try {
                ICommonRequestApi commonRequestProxy = BDAccountDelegate.getCommonRequestProxy();
                Intrinsics.checkNotNullExpressionValue(commonRequestProxy, "getCommonRequestProxy(...)");
                ?? r5 = new AbsApiCall<CommonRequestResponse>() { // from class: X.0VPR
                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    public final void onResponse(BaseApiResponse baseApiResponse) {
                        JSONObject jSONObject2;
                        boolean z;
                        Object objOpt;
                        JSONObject jSONObject3;
                        boolean zOptBoolean = jSONObject.optBoolean("needUpdateUserInfo", false);
                        String strOptString = jSONObject.optString("callbackSchema");
                        if (baseApiResponse == null || (jSONObject3 = baseApiResponse.result) == null || (jSONObject2 = jSONObject3.optJSONObject("data")) == null) {
                            jSONObject2 = new JSONObject();
                        }
                        InterfaceC801440VPf interfaceC801440VPf = loginSuccessCallback;
                        if (baseApiResponse != null && baseApiResponse.success) {
                            z = true;
                        } else {
                            z = false;
                        }
                        interfaceC801440VPf.onSuccess(jSONObject2, z);
                        if (baseApiResponse != null && baseApiResponse.success) {
                            JSONObject jSONObject4 = baseApiResponse.result;
                            String string = null;
                            if (jSONObject4 != null && jSONObject4.opt("data") != null && zOptBoolean) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("fetch success, data: ");
                                JSONObject jSONObject5 = baseApiResponse.result;
                                if (jSONObject5 != null && (objOpt = jSONObject5.opt("data")) != null) {
                                    string = objOpt.toString();
                                }
                                sb.append(string);
                                AccountLog.LIZJ("AccountFetchWebEventUtils", StringBuilderCache.release(sb));
                                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                if (currentActivity != null) {
                                    JSONObject result = baseApiResponse.result;
                                    Intrinsics.checkNotNullExpressionValue(result, "result");
                                    C799690VIm.LIZ(currentActivity, strOptString, result, true);
                                }
                            }
                        }
                    }
                };
                String strOptString = jSONObject.optString("url");
                Map<String, String> mapJsonObjectToMap = JsonUtil.jsonObjectToMap(jSONObject.optJSONObject("params"));
                Map<String, String> mapJsonObjectToMap2 = JsonUtil.jsonObjectToMap(jSONObject.optJSONObject("data"));
                String strOptString2 = jSONObject.optString("methodName");
                if (Intrinsics.areEqual(strOptString2, "GET")) {
                    commonRequestProxy.LJFF(strOptString, mapJsonObjectToMap, r5);
                } else if (Intrinsics.areEqual(strOptString2, "POST")) {
                    commonRequestProxy.LJII(strOptString, mapJsonObjectToMap2, r5);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.acc25", "hacc1fetwee", "java/lang/Exception", ProfileManager.VERSION);
                AccountLog.LIZJ("AccountFetchWebEventUtils", O.C("fetch error: ", e.getMessage()));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void logout(String str, String str2) throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("concreateFrom = ");
        sb.append(str);
        sb.append(" from ");
        sb.append(str2);
        AccountLog.LIZJ("loginService logout", StringBuilderCache.release(sb));
        if (AccountLogoutUseSaasExperiment.LIZ()) {
            IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
            InterfaceC801370VOy interfaceC801370VOy = (InterfaceC801370VOy) IESAccountSaasKit.LIZ(InterfaceC801370VOy.class);
            if (interfaceC801370VOy != null) {
                interfaceC801370VOy.logout(str2, str);
                return;
            }
            return;
        }
        if (KickLogoutOptExperiment.LIZ()) {
            C0VPW c0vpw = new C0VPW(C800460VLl.LIZLLL());
            c0vpw.LIZIZ = false;
            c0vpw.LIZJ = str;
            c0vpw.LIZLLL = str2;
            BDAccountDelegate.createBDAccountApi(AppContextManager.INSTANCE.getApplicationContext()).LIZIZ(str2, null, c0vpw, null);
            return;
        }
        LogoutManager.inst().logout(str, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c2, code lost:
    
        if (r6.equals("LivePlayActivity") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cb, code lost:
    
        if (r6.equals("LiveGameActivity") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d4, code lost:
    
        if (r6.equals("LiveBroadcastActivity") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00dd, code lost:
    
        if (r6.equals("TransparentLiveBroadcastActivity") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e6, code lost:
    
        if (r6.equals("MomentActivity") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ef, code lost:
    
        if (r6.equals("VideoRecordNewActivity") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f8, code lost:
    
        if (r6.equals("LivePlayActivityV2") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010d, code lost:
    
        if (r7.getIntent().getBooleanExtra("is_cf", false) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0116, code lost:
    
        if (r6.equals("CloseFriendsActivity") == false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIZILJ(android.net.Uri r9, com.ss.android.ugc.aweme.im.PushType r10) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.service.BaseLoginService.LJIIZILJ(android.net.Uri, com.ss.android.ugc.aweme.im.PushType):boolean");
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJIL(String str, Pair<Float, Float> pair, Bitmap bitmap) throws UnsupportedEncodingException {
        C18R7.LIZ(str, pair, bitmap);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJIL(C801500VPl switchTargetUser, Bundle bundle, C19927412rF c19927412rF) throws JSONException {
        Intrinsics.checkNotNullParameter(switchTargetUser, "switchTargetUser");
        AccountSwitcher.LJIIIIZZ(null, switchTargetUser, bundle, c19927412rF);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJI(Activity activity, List<String> list, final OnCountryCodeChangeListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0X1W.LIZJ(new ChooseCountryDialog(activity, list, new C0VV5() { // from class: X.0VPc
            @Override // X.C0VV5
            public final void LJJLIIIJILLIZJL(CountryCode countryCode) {
                Intrinsics.checkNotNullParameter(countryCode, "<destruct>");
                String str = countryCode.LIZJ;
                String str2 = countryCode.LIZLLL;
                OnCountryCodeChangeListener onCountryCodeChangeListener = listener;
                if (onCountryCodeChangeListener != null) {
                    onCountryCodeChangeListener.onChanged(str2, str);
                }
            }
        }));
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJIIIZ(Activity activity, C809310ViA params, C0VQK callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PushSwitchAccountManager.LJIIIZ(activity, params, callback);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJIILLIIL(String str, String str2, final C0VU8 c0vu8) {
        BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/transfer/token_auth/", MapsKt__MapsKt.mapOf(TuplesKt.to("token", str), TuplesKt.to("state", str2), TuplesKt.to("response_format_type", "app")), new AbsApiCall<CommonRequestResponse>() { // from class: X.0VIC
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                C810030VjK c810030VjK;
                C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                if (c795340V1t == null) {
                    C0VID<User> c0vid = c0vu8;
                    if (c0vid != null) {
                        c0vid.onError(-1, "response is null");
                        return;
                    }
                    return;
                }
                if (c795340V1t.success && (c810030VjK = c795340V1t.LIZ) != null) {
                    C0V6R.LIZJ(Scene.LOGIN, Step.TOKEN_LOGIN, c810030VjK);
                    C800370VLc.LIZ(new Bundle()).continueWith((Continuation<Bundle, TContinuationResult>) new Continuation() { // from class: X.0VI3
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            User userLIZJ = C800460VLl.LIZJ();
                            MultiAccountsDataManager.LJIILIIL(userLIZJ.getNickname(), C800420VLh.LIZ(userLIZJ));
                            return userLIZJ;
                        }
                    }, Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS668S0100000_19(c0vu8, 28), Task.UI_THREAD_EXECUTOR);
                } else {
                    C0VID<User> c0vid2 = c0vu8;
                    if (c0vid2 == null) {
                        return;
                    }
                    c0vid2.onError(c795340V1t.error, c795340V1t.errorMsg);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJIFFI(Activity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        Intent intent = new Intent(activity, (Class<?>) MultiAccountsManagerActivity.class);
        intent.putExtra("enterFrom", str);
        intent.putExtra("enterMethod", str2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJJIIZI(String str, String str2, String str3) {
        if (AccountLogoutUseSaasExperiment.LIZ()) {
            IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
            InterfaceC801370VOy interfaceC801370VOy = (InterfaceC801370VOy) IESAccountSaasKit.LIZ(InterfaceC801370VOy.class);
            if (interfaceC801370VOy != null) {
                interfaceC801370VOy.LJIJJLI(new C0VPB(str, str2, str3));
                return;
            }
            return;
        }
        C0VPW c0vpw = new C0VPW(C800460VLl.LIZLLL());
        c0vpw.LIZIZ = true;
        c0vpw.LJ = true;
        TTTokenManager.LJIIJ(c0vpw, str, str2, str3);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0VK9, com.google.common.util.concurrent.FutureCallback] */
    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LIZLLL(String ticket, final FragmentActivity context, final WeakHandler handler) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        final ?? r4 = new FutureCallback<String>() { // from class: X.0VK9
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                BaseLoginService baseLoginService = this.LIZ;
                Activity activity = context;
                baseLoginService.getClass();
                BaseLoginService.LJJJLZIJ(activity);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(String str) {
                JSONObject jSONObject;
                try {
                    jSONObject = new JSONObject(str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.se.BaseLoginService$loginByTicket$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                    jSONObject = null;
                }
                String strQueryString = JsonUtils.queryString(jSONObject, "message", null);
                if (jSONObject != null && Boolean.valueOf(jSONObject.has("message")) != null) {
                    if (jSONObject.has("message") && TextUtils.equals(strQueryString, "success")) {
                        try {
                            C810030VjK c810030VjKLIZ = C0V2W.LIZ(jSONObject);
                            if (c810030VjKLIZ != null) {
                                C800460VLl.LJIILIIL(c810030VjKLIZ);
                                C800460VLl.LIZ().queryUser(handler, "LoginService_loginByTicket_onSuccess");
                                return;
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.se.BaseLoginService$loginByTicket$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e2, "aweme-account-throwable");
                        }
                        BaseLoginService baseLoginService = this.LIZ;
                        Activity activity = context;
                        baseLoginService.getClass();
                        BaseLoginService.LJJJLZIJ(activity);
                        return;
                    }
                    BaseLoginService baseLoginService2 = this.LIZ;
                    Activity activity2 = context;
                    baseLoginService2.getClass();
                    BaseLoginService.LJJJLZIJ(activity2);
                    return;
                }
                BaseLoginService baseLoginService3 = this.LIZ;
                Activity activity3 = context;
                baseLoginService3.getClass();
                BaseLoginService.LJJJLZIJ(activity3);
            }
        };
        String str = AccountApiInModule.LIZ;
        if (PassportErrorInterceptRefactorExp.LIZ()) {
            HashMap map = new HashMap();
            map.put("verify_ticket", ticket);
            BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/user/login_by_verify_ticket/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V0r
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    JSONObject jSONObject;
                    if (baseApiResponse != null && (jSONObject = baseApiResponse.result) != null) {
                        r4.onSuccess(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    } else {
                        r4.onFailure(new Exception("response is null"));
                    }
                }
            });
        } else {
            AccountApiInModule.Api api = AccountApiInModule.LIZIZ;
            C800460VLl.LJ().LJIILIIL();
            Futures.addCallback(api.loginByTicket(ticket, 1), r4, ExecutorC2017607oZ.b);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJIIIIZZ(LifecycleOwner lifecycleOwner, IAccountSwitchRestartHandler.SwitchFrom switchFrom, IAccountSwitchRestartHandler activityStackHandler) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(switchFrom, "switchFrom");
        Intrinsics.checkNotNullParameter(activityStackHandler, "activityStackHandler");
        String callerUid = AccountProxyService.userService().getCurUserId();
        String callerSecUid = AccountProxyService.userService().getCurSecUserId();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(ActivityStack.getTopActivity(), "//user/profile");
        smartRouteBuildRoute.withParam("uid", callerUid);
        smartRouteBuildRoute.withParam("sec_user_id", callerSecUid);
        smartRouteBuildRoute.withParam("show_quick_switch_account", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("quick_switch_enter_from", switchFrom.getValue());
        smartRouteBuildRoute.open();
        AccountSwitcher accountSwitcher = AccountSwitcher.LIZ;
        Intrinsics.checkNotNull(callerUid);
        Intrinsics.checkNotNull(callerSecUid);
        accountSwitcher.getClass();
        Intrinsics.checkNotNullParameter(callerUid, "callerUid");
        Intrinsics.checkNotNullParameter(callerSecUid, "callerSecUid");
        ((Map) AccountSwitcher.LJFF.getValue()).put(switchFrom.getValue(), new C0VPX(callerUid, callerSecUid, activityStackHandler));
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LIZIZ(Context context, C801500VPl switchTargetUser, Bundle bundle, C0VQK c0vqk) throws JSONException {
        Intrinsics.checkNotNullParameter(switchTargetUser, "switchTargetUser");
        AccountSwitcher.LJIIIIZZ(context, switchTargetUser, bundle, c0vqk);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(android.content.Context r9, java.lang.String r10, java.util.ArrayList<kotlin.Pair<java.lang.String, java.lang.String>> r11, X.C801630VPy r12) {
        /*
            r8 = this;
            r2 = r9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "message:"
            r1.append(r0)
            r3 = 0
            r6 = r12
            if (r6 == 0) goto L9d
            java.lang.String r0 = r6.LIZIZ
        L10:
            r1.append(r0)
            java.lang.String r0 = ", url:"
            r1.append(r0)
            r4 = r10
            r1.append(r4)
            java.lang.String r0 = ", sessionDropProtocolType:"
            r1.append(r0)
            if (r6 == 0) goto L9b
            int r0 = r6.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L29:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "loginService kick logout"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.account.experiment.AccountLogoutUseSaasExperiment.LIZ()
            r5 = r11
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit r0 = com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit.LIZ
            java.lang.Class<X.0VOy> r0 = X.InterfaceC801370VOy.class
            X.0VD4 r0 = com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit.LIZ(r0)
            X.0VOy r0 = (X.InterfaceC801370VOy) r0
            if (r0 == 0) goto L4b
            r0.LIZJ(r4, r5, r6)
        L4b:
            r0 = 2
            com.ss.android.ugc.aweme.account.utils.AccountDataMonitor.LIZIZ(r0)
            return
        L50:
            boolean r0 = com.ss.android.ugc.aweme.ab.KickLogoutOptExperiment.LIZ()
            if (r0 == 0) goto L7b
            X.0VPW r2 = new X.0VPW
            java.lang.String r0 = X.C800460VLl.LIZLLL()
            r2.<init>(r0)
            r0 = 1
            r2.LIZIZ = r0
            r2.LJ = r0
            r2.LJFF = r4
            r2.LJI = r5
            r2.LIZIZ(r6)
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            X.0V0J r1 = com.bytedance.sdk.account.impl.BDAccountDelegate.createBDAccountApi(r0)
            java.lang.String r0 = "sdk_expired_logout"
            r1.LIZIZ(r0, r3, r2, r3)
            goto L4b
        L7b:
            if (r2 != 0) goto L8b
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r2 = r0.getCurrentActivity()
            if (r2 == 0) goto L94
            boolean r0 = r2.isFinishing()
            if (r0 != 0) goto L94
        L8b:
            if (r6 == 0) goto L8f
            java.lang.String r3 = r6.LIZIZ
        L8f:
            r7 = 0
            X.C801580VPt.LIZIZ(r2, r3, r4, r5, r6, r7)
            goto L4b
        L94:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r2 = r0.getApplicationContext()
            goto L8b
        L9b:
            r0 = r3
            goto L29
        L9d:
            r0 = r3
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.service.BaseLoginService.LJJ(android.content.Context, java.lang.String, java.util.ArrayList, X.0VPy):void");
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILoginService
    public final void LJIIJJI(Activity activity, boolean z, List<String> trustUserFilterList, String str, Function2<? super SubAccountCallbackType, ? super Map<String, ? extends Object>, Unit> runnable) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(trustUserFilterList, "trustUserFilterList");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LJFF.LIZ(str);
        CreateSubAccountHelper createSubAccountHelper = CreateSubAccountHelper.LIZ;
        if (str == null) {
            str = "";
        }
        C0VKB c0vkb = new C0VKB(str, z, trustUserFilterList, runnable);
        createSubAccountHelper.getClass();
        CreateSubAccountHelper.LIZLLL(activity, c0vkb);
    }
}
