package com.ss.android.ugc.aweme.user.service;

import X.C08C4;
import X.C0V1H;
import X.C0VB7;
import X.C0VGV;
import X.C0VIE;
import X.C0VIH;
import X.C0VM0;
import X.C0VM1;
import X.C0VM2;
import X.C0VM6;
import X.C0VM7;
import X.C0VM8;
import X.C0VMP;
import X.C0VMS;
import X.C0VMU;
import X.C0VMX;
import X.C0VRX;
import X.C0VTE;
import X.C0VVW;
import X.C1008460cEz;
import X.C148200aj;
import X.C20343214c7;
import X.C212300l4;
import X.C795660V2z;
import X.C796530V6i;
import X.C798860VFh;
import X.C800360VLb;
import X.C800560VLv;
import X.C800580VLx;
import X.C800590VLy;
import X.C801500VPl;
import X.C801770VQm;
import X.C810080VjP;
import X.InterfaceC544290LGe;
import X.InterfaceC796550V6k;
import X.InterfaceC801370VOy;
import Y.AConsumerS106S0100000_19;
import Y.AContinuationS305S0200000_19;
import Y.AFunctionS452S0100000_19;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.lark.EnterpriseUserKeva;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi;
import com.ss.android.ugc.aweme.account.business.network.CheckAccountBackData;
import com.ss.android.ugc.aweme.account.business.network.CheckAccountBackResponse;
import com.ss.android.ugc.aweme.account.experiment.AccountLogoutUseSaasExperiment;
import com.ss.android.ugc.aweme.account.experiment.SmsLoginOpt;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.shared.writer.AccountWriter;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.aweme.user.compat.UserInfoCompat;
import com.ss.android.ugc.aweme.user.password.UserPasswordSetStatusManager;
import com.ss.android.ugc.aweme.user.trusted.TrustedEnvApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS70S0201000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AccountUserService implements IAccountUserService {
    public volatile boolean LIZ;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void forceSave() {
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isChildrenMode() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final List<String> allUidList() {
        return MultiAccountsDataManager.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getCommonEnterpriseAccountSource() {
        return EnterpriseUserKeva.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final int getUserAuthStatus() {
        C0VM7.LIZ.getClass();
        return C0VM7.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean hasCurUserSetPassword() {
        return UserPasswordSetStatusManager.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isNewUser() {
        C0VM7.LIZ.getClass();
        return C0VM7.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final User getCurUser() {
        String str = UserManager.c;
        return C0VMX.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getCurUserId() {
        String str = UserManager.c;
        return C0VMX.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final int getCurUserType() {
        return getCurUser().getUserType();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final C0VVW getFastLocalUser() {
        String str = UserManager.c;
        C0VMX.LIZ.getClass();
        return UserManager.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getLastUid() {
        String str = UserManager.c;
        C0VMX.LIZ.getClass();
        return C0VMP.LJIIIIZZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getSafeMobileInfo() {
        Lazy lazy = UserInfoCompat.LIZ;
        return UserInfoCompat.LIZIZ(getCurUserId());
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isFullUser() {
        return getCurUser().isFullUser();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isLogin() {
        String str = UserManager.c;
        return C0VMX.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean loginHistoryLegacyEnabled() {
        return C0VIH.LIZ(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean shouldSyncToToutiao() {
        if (C0VMS.LIZ().getInt("sync_to_toutiao", 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void checkIn() {
        init();
        String str = UserManager.c;
        WeakHandler weakHandler = C0VMX.LIZ.b;
        final String str2 = UserManager.c;
        C1008460cEz.LIZIZ().LIZ(weakHandler, new Callable() { // from class: com.ss.android.ugc.aweme.user.network.UserApi.3
            public final /* synthetic */ String a;

            /* renamed from: com.ss.android.ugc.aweme.user.network.UserApi$3$1 */
            public class AnonymousClass1 extends BDNetworkTagContextProviderAdapter {
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                ArrayList arrayList = new ArrayList();
                Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.user.network.UserApi.3.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                });
                arrayList.add(new C0VTE((String) pairBuildBDNetworkTag.first, (String) pairBuildBDNetworkTag.second));
                NetworkProxyAccount.LIZ.LJFF(str, arrayList);
                return null;
            }

            public AnonymousClass3(final String str22) {
                str = str22;
            }
        }, 113);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getUserMobileFromBDAccount() {
        String strLJI = C0VM8.LIZ(AppContextManager.INSTANCE.getApplicationContext()).LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getUserMobile(...)");
        return strLJI;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void init() {
        if (!this.LIZ) {
            addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0VlF
                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final String getListenerTag() {
                    return "com.ss.android.ugc.aweme.user.service.AccountUserChangeListener";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogout(User user) {
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserSwitched(User user, User user2) {
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogin(User user) throws JSONException {
                    EventBusWrapper.postSticky(new Object() { // from class: X.0VlG
                    });
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("code", 1);
                        jSONObject.put("user_id", user.getUid());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.us.se.acc39", "ouslog", "org/json/JSONException", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                        AccountLog.LIZJ("accountUserChange", "maybe newUser is null");
                    }
                    EventBusWrapper.postSticky(new C815850Vsi("userLogin", jSONObject));
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserInfoUpdate(User user, User user2) {
                    if (!IMProxy.get().getContactService().LJI()) {
                        IMProxy.get().getContactService().LJJIJ(IMProxy.get().getContactService().convert(user2));
                    }
                }
            });
            addUserChangeListener(new C801770VQm());
            addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0VnG
                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final String getListenerTag() {
                    return "SmartisanUserListener";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserInfoUpdate(User user, User newUser) {
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogin(User user) {
                    C812460VnF.LIZIZ("log_in");
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogout(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    Intent intent = new Intent("com.ss.android.ugc.aweme.logout");
                    intent.setPackage("com.smartisanos.keyguard");
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity != null) {
                        currentActivity.sendBroadcast(intent);
                    }
                    if (C812460VnF.LIZ()) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("session_id", "");
                        contentValues.put("install_id", "");
                        C0VO9.LIZIZ(new RunnableC636302Tm("log_out", contentValues), "SmartisanManager");
                    }
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserSwitched(User oldUser, User newUser) {
                    Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                    C812460VnF.LIZIZ("switch_account");
                }
            });
            this.LIZ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final Boolean isAccountHasOperatorMobile() {
        Lazy lazy = EnterpriseUserKeva.LIZ;
        return Boolean.valueOf(!TextUtils.isEmpty(EnterpriseUserKeva.LJ(getCurUserId())));
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isAccountHasSafeMobile() {
        Lazy lazy = UserInfoCompat.LIZ;
        return !TextUtils.isEmpty(UserInfoCompat.LIZIZ(getCurUserId()));
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isTTAvatarSyncOn() {
        String curSecUserId = getCurSecUserId();
        if (curSecUserId == null || curSecUserId.length() == 0) {
            return false;
        }
        return C800360VLb.LIZ(curSecUserId).getBoolean("tt_avatar_sync", false);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void queryUserWhenLaunch() {
        init();
        String str = UserManager.c;
        C1008460cEz.LIZIZ().LIZ(C0VMX.LIZ.b, new C0VM2(true, "AccountUserService_queryUserWhenLaunch"), 112);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getCurSecUserId() {
        String str = UserManager.c;
        UserManager userManager = C0VMX.LIZ;
        userManager.getClass();
        C0VVW c0vvwLIZLLL = UserManager.LIZLLL();
        if (TextUtils.isEmpty(c0vvwLIZLLL.LIZIZ())) {
            User userLIZIZ = userManager.LIZIZ();
            if (!TextUtils.isEmpty(userLIZIZ.getSecUid())) {
                return userLIZIZ.getSecUid();
            }
            return "";
        }
        return c0vvwLIZLLL.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final int getCurrentLoginHistoryState() {
        boolean z;
        Integer numValueOf;
        String curSecUserId = getCurSecUserId();
        Regex regex = C800360VLb.LIZ;
        if (curSecUserId != null && curSecUserId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return -1;
        }
        if (curSecUserId != null && curSecUserId.length() != 0) {
            numValueOf = Integer.valueOf(C800360VLb.LIZ(curSecUserId).getInt("save_login", -1));
        } else {
            numValueOf = -1;
        }
        if (numValueOf == null) {
            return -1;
        }
        return numValueOf.intValue();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getPhoneCountryCode() {
        String string = C800580VLx.LIZ.getString(C800580VLx.LIZ(), null);
        if (!TextUtils.isEmpty(string)) {
            Intrinsics.checkNotNull(string);
        } else {
            C0VM0 c0vm0LIZ = C800560VLv.LIZ();
            if (c0vm0LIZ == null || (string = c0vm0LIZ.LIZ()) == null) {
                return "";
            }
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getSafeMobileCountryCode() {
        Lazy lazy = UserInfoCompat.LIZ;
        String uid = getCurUserId();
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZ = UserInfoCompat.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("country_code_");
        sb.append(uid);
        String string = kevaLIZ.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isAccountOnlyHasSafeMobile() {
        Lazy lazy = UserInfoCompat.LIZ;
        if (!TextUtils.isEmpty(UserInfoCompat.LIZIZ(getCurUserId())) && TextUtils.isEmpty(getCurUser().getBindPhone())) {
            Lazy lazy2 = EnterpriseUserKeva.LIZ;
            if (TextUtils.isEmpty(EnterpriseUserKeva.LJ(getCurUserId()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isBusinessAccount() {
        if (getCurUserId().length() == 0) {
            return false;
        }
        Lazy lazy = EnterpriseUserKeva.LIZ;
        String uid = getCurUserId();
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = EnterpriseUserKeva.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_type_");
        sb.append(uid);
        if (kevaLIZLLL.getInt(StringBuilderCache.release(sb), 0) == 6) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isDMallAccount() {
        if (getCurUserId().length() == 0) {
            return false;
        }
        Lazy lazy = EnterpriseUserKeva.LIZ;
        String uid = getCurUserId();
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = EnterpriseUserKeva.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_type_");
        sb.append(uid);
        if (kevaLIZLLL.getInt(StringBuilderCache.release(sb), 0) == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isDouyinCommonEnterpriseAccountType() {
        if (getCurUserId().length() == 0) {
            return false;
        }
        Lazy lazy = EnterpriseUserKeva.LIZ;
        String uid = getCurUserId();
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = EnterpriseUserKeva.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_type_");
        sb.append(uid);
        if (kevaLIZLLL.getInt(StringBuilderCache.release(sb), 0) > 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isDouyinEnterpriseEmployee() {
        if (getCurUserId().length() == 0) {
            return false;
        }
        Lazy lazy = EnterpriseUserKeva.LIZ;
        String uid = getCurUserId();
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = EnterpriseUserKeva.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_type_");
        sb.append(uid);
        if (kevaLIZLLL.getInt(StringBuilderCache.release(sb), 0) == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isLarkEnterpriseEmployee() {
        if (getCurUserId().length() == 0) {
            return false;
        }
        Lazy lazy = EnterpriseUserKeva.LIZ;
        String uid = getCurUserId();
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = EnterpriseUserKeva.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_type_");
        sb.append(uid);
        if (kevaLIZLLL.getInt(StringBuilderCache.release(sb), 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getCurUserJsonString() {
        String string;
        String str = UserManager.c;
        C0VMX.LIZ.getClass();
        C0VMP c0vmp = C0VMP.LJIIIIZZ;
        String userId = c0vmp.LIZJ();
        c0vmp.LJFF.lock();
        try {
            C0VMU c0vmu = c0vmp.LIZLLL;
            c0vmu.getClass();
            Intrinsics.checkNotNullParameter(userId, "userId");
            if (!c0vmu.LIZJ && Intrinsics.areEqual(c0vmu.LIZIZ, userId)) {
                string = c0vmu.LJII().getString(c0vmu.LIZLLL(userId), "");
            } else {
                string = null;
            }
            return string;
        } finally {
            c0vmp.LJFF.unlock();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getEmailInfo() {
        Lazy lazy = EnterpriseUserKeva.LIZ;
        String uid = getCurUserId();
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = EnterpriseUserKeva.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("email_");
        sb.append(uid);
        String string = kevaLIZLLL.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() <= 0) {
            Lazy lazy2 = UserInfoCompat.LIZ;
            String uid2 = getCurUserId();
            Intrinsics.checkNotNullParameter(uid2, "uid");
            Keva kevaLIZ = UserInfoCompat.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("email_");
            sb2.append(uid2);
            String string2 = kevaLIZ.getString(StringBuilderCache.release(sb2), "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final C0VM6 getHMRegion() {
        boolean z;
        String str = C20343214c7.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = C20343214c7.LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        int i = 1;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !StringsKt__StringsJVMKt.startsWith$default(str, "cn", false, 2, null)) || Intrinsics.areEqual(str, "cn-mo") || Intrinsics.areEqual(str, "cn-hk") || Intrinsics.areEqual(str, "cn-tw")) && !Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
            i = 2;
        }
        Intrinsics.areEqual(str2, ProfileManager.VERSION);
        return new C0VM6(i, str);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final C795660V2z getOperatorUserInfo() {
        Lazy lazy = EnterpriseUserKeva.LIZ;
        String uid = getCurUserId();
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = EnterpriseUserKeva.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operator_user_id_");
        sb.append(uid);
        String string = kevaLIZLLL.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String uid2 = getCurUserId();
        Intrinsics.checkNotNullParameter(uid2, "uid");
        Keva kevaLIZLLL2 = EnterpriseUserKeva.LIZLLL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("operator_has_password_");
        sb2.append(uid2);
        int i = kevaLIZLLL2.getInt(StringBuilderCache.release(sb2), -1);
        String strLJ = EnterpriseUserKeva.LJ(getCurUserId());
        String uid3 = getCurUserId();
        Intrinsics.checkNotNullParameter(uid3, "uid");
        Keva kevaLIZLLL3 = EnterpriseUserKeva.LIZLLL();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("operator_mobile_country_code_");
        sb3.append(uid3);
        return new C795660V2z(string, i, strLJ, kevaLIZLLL3.getInt(StringBuilderCache.release(sb3), 86));
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getSessionKey() {
        String strLIZIZ;
        Keva keva = C800590VLy.LIZ;
        C0VRX.LIZ();
        if (C0VRX.LJJI) {
            String sessionKey = C0VM8.LIZ(AppContextManager.INSTANCE.getApplicationContext()).getSessionKey();
            Intrinsics.checkNotNullExpressionValue(sessionKey, "getSessionKey(...)");
            return sessionKey;
        }
        String string = C800590VLy.LIZ.getString(C800590VLy.LIZ(), null);
        if (!TextUtils.isEmpty(string)) {
            Intrinsics.checkNotNull(string);
            return string;
        }
        C0VM0 c0vm0LIZ = C800560VLv.LIZ();
        if (c0vm0LIZ != null && (strLIZIZ = c0vm0LIZ.LIZIZ()) != null) {
            return strLIZIZ;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void getSetPasswordStatus(C08C4 c08c4) {
        UserPasswordSetStatusManager.LIZ(c08c4);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void deleteVcdAccount(String str) {
        if (str == null) {
            return;
        }
        MultiAccountsDataManager.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final C801500VPl findSignificanUserInfo(String str) {
        return MultiAccountsDataManager.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final String getBusinessIdentityName(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return EnterpriseUserKeva.LIZ(uid);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final int getEnterpriseUserType(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return EnterpriseUserKeva.LIZJ(uid);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isMe(String str) {
        return StringUtils.equal(str, getCurUserId());
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isNullUid(String str) {
        String str2 = UserManager.c;
        C0VMX.LIZ.getClass();
        return UserManager.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void onTeenModeChanged(boolean z) {
        if (z) {
            AccountWriter.LIZLLL(null);
            C0VIE.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void addUserChangeListener(IAccountUserService.IAccountUserChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String str = UserManager.c;
        UserManager userManager = C0VMX.LIZ;
        userManager.getClass();
        if (!((CopyOnWriteArrayList) userManager.a).contains(listener)) {
            ((CopyOnWriteArrayList) userManager.a).add(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void queryUser(String str) {
        init();
        String str2 = UserManager.c;
        C1008460cEz.LIZIZ().LIZ(C0VMX.LIZ.b, new C0VM2(false, str), 112);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void queryUserWhenAccountCorrect(String str) {
        init();
        String str2 = UserManager.c;
        C1008460cEz.LIZIZ().LIZ(C0VMX.LIZ.b, new C0VM2(false, str), NitaOptAB.OPEN_ALL);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void removeUserChangeListener(IAccountUserService.IAccountUserChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String str = UserManager.c;
        UserManager userManager = C0VMX.LIZ;
        userManager.getClass();
        ((CopyOnWriteArrayList) userManager.a).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void setIsOldUser(boolean z) {
        SharePrefCache.inst().getIsOldUser().LIZLLL(Boolean.valueOf(z), false);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void updateTTAvatarSyncState(boolean z) {
        String curSecUserId = getCurSecUserId();
        if (curSecUserId != null && curSecUserId.length() > 0) {
            C800360VLb.LIZ(curSecUserId).storeBoolean("tt_avatar_sync", z);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.user.service.AccountUserService$checkAccountFallback$1", f = "AccountUserService.kt", i = {}, l = {490, 491}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.user.service.AccountUserService$checkAccountFallback$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Boolean, Unit> $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountUserService.this.new AnonymousClass1(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.user.service.AccountUserService$checkAccountFallback$1$1", f = "AccountUserService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.user.service.AccountUserService$checkAccountFallback$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function1<Boolean, Unit> $callback;
            public final /* synthetic */ CheckAccountBackResponse $result;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C03921(Function1<? super Boolean, Unit> function1, CheckAccountBackResponse checkAccountBackResponse, Continuation<? super C03921> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$result = checkAccountBackResponse;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03921(this.$callback, this.$result, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean can;
                CheckAccountBackData data;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Boolean, Unit> function1 = this.$callback;
                    if (function1 != null) {
                        CheckAccountBackResponse checkAccountBackResponse = this.$result;
                        if (checkAccountBackResponse != null && (data = checkAccountBackResponse.getData()) != null) {
                            can = data.getCan();
                        } else {
                            can = false;
                        }
                        function1.invoke(Boxing.boxBoolean(can));
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                BusinessAccountApi.Companion companion = BusinessAccountApi.LIZ;
                String curUserId = AccountUserService.this.getCurUserId();
                List<Integer> listListOf = CollectionsKt__CollectionsJVMKt.listOf(Boxing.boxInt(1));
                this.label = 1;
                obj = companion.LIZ(curUserId, listListOf, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C03921 c03921 = new C03921(this.$callback, (CheckAccountBackResponse) obj, null);
            this.label = 2;
            if (BuildersKt.withContext(main, c03921, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final boolean isAccountAssistRegister(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Lazy lazy = UserInfoCompat.LIZ;
        Keva kevaLIZ = UserInfoCompat.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("assist_register_");
        sb.append(uid);
        if (kevaLIZ.getInt(StringBuilderCache.release(sb), 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void logoutBackgroundUsersAndLogout(final String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        List<String> listLIZLLL = MultiAccountsDataManager.LIZLLL();
        if (listLIZLLL.size() < 2) {
            AccountProxyService.loginService().logout(enterFrom, "user_logout");
            return;
        }
        String str = UserManager.c;
        String strLIZJ = C0VMX.LIZ.LIZJ();
        int size = listLIZLLL.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                String str2 = listLIZLLL.get(size);
                if (!TextUtils.equals(str2, strLIZJ)) {
                    String str3 = UserManager.c;
                    C0VMX.LIZ.LIZ(str2);
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        BDAccountDelegate.createBDAccountApi(AppContextManager.INSTANCE.getApplicationContext()).LJJIJ(new AbsApiCall<C798860VFh>() { // from class: X.0VLz
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse logoutOthersApiResponse) {
                Intrinsics.checkNotNullParameter(logoutOthersApiResponse, "logoutOthersApiResponse");
                AccountProxyService.loginService().logout(enterFrom, "user_logout");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void updateUserInfo(C810080VjP c810080VjP) {
        Integer numValueOf;
        int i;
        JSONObject jSONObject;
        init();
        C0VM7.LIZ.getClass();
        C0VM7.LIZJ(c810080VjP);
        if (c810080VjP != null && (jSONObject = c810080VjP.LJIILJJIL) != null) {
            numValueOf = Integer.valueOf(jSONObject.optInt("user_device_record_status", -1));
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == -1) {
                AccountLog.LIZJ("UserService", "No data to upload");
                return;
            } else if (numValueOf.intValue() == 0) {
                if (loginHistoryLegacyEnabled()) {
                    i = 1;
                } else {
                    i = 2;
                }
                updateLoginHistoryState(null, i, null);
                return;
            }
        }
        AccountLog.LIZJ("UserService", "Server already knows about this state, no need to re-upload");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void refreshPassportUser(Function1<? super C0VGV, Unit> function1) {
        if (C212300l4.LIZ) {
            Flowable flowableLJJIFFI = Flowable.LJI(new InterfaceC544290LGe() { // from class: X.0VGc
                @Override // X.InterfaceC544290LGe
                public final void LIZ(final FlowableEmitter<C0VGV> emiter) {
                    Intrinsics.checkNotNullParameter(emiter, "emiter");
                    BDAccountDelegate.createBDAccountApi(AppContextManager.INSTANCE.getApplicationContext()).LJIILL(LiveAudienceAvatarConfig.DEFAULT, new C0VGQ() { // from class: X.0VGd
                        @Override // X.AbstractC795540V2n
                        public final void LJFF(BaseApiResponse baseApiResponse) {
                            if (baseApiResponse == null) {
                                emiter.onError(new Exception("response is null"));
                            } else {
                                emiter.onNext(baseApiResponse);
                            }
                        }

                        @Override // X.AbstractC795540V2n
                        public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                            if (baseApiResponse == null) {
                                emiter.onError(new Exception("response is null"));
                            } else {
                                emiter.onNext(baseApiResponse);
                            }
                        }
                    });
                }
            }, BackpressureStrategy.BUFFER).subscribeOn(Schedulers.io()).LJJIFFI(new AFunctionS452S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(493), 30));
            if (C148200aj.LIZ) {
                flowableLJJIFFI = flowableLJJIFFI.observeOn(Schedulers.io());
            }
            flowableLJJIFFI.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(function1, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 660), 227), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(function1, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 661), 227));
            return;
        }
        Flowable.LJIJ(new Callable() { // from class: X.0VKl
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C799190VGo.LJIILJJIL(AppContextManager.INSTANCE.getApplicationContext(), LiveAudienceAvatarConfig.DEFAULT, null).LIZJ();
            }
        }).subscribeOn(Schedulers.io()).LJJIFFI(new AFunctionS452S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(494), 30)).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(function1, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 662), 227), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(function1, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 663), 227));
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void delete(String str, String str2) {
        init();
        String str3 = UserManager.c;
        C0VMX.LIZ.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void updateCurUser(User user, String str) {
        init();
        String str2 = UserManager.c;
        C0VMX.LIZ.LJIIJ(user, str);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void checkAccountFallback(LifecycleOwner owner, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(owner), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(function1, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void queryUser(Handler handler, String str) {
        init();
        String str2 = UserManager.c;
        C0VMX.LIZ.getClass();
        C1008460cEz.LIZIZ().LIZ(handler, new C0VM2(false, str), 112);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void queryVerifyStatus(InterfaceC796550V6k interfaceC796550V6k, boolean z) {
        String str = UserManager.c;
        UserManager userManager = C0VMX.LIZ;
        if (!userManager.LJ()) {
            if (interfaceC796550V6k != null) {
                interfaceC796550V6k.LLJ(0, null);
            }
        } else {
            if (z) {
                if (interfaceC796550V6k != null) {
                    int iLIZ = C796530V6i.LIZ();
                    String strLIZJ = userManager.LIZJ();
                    Keva repo = Keva.getRepo("aweme_verify_info");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZJ);
                    sb.append("_verify_result_page_uniform_url");
                    interfaceC796550V6k.LLJ(iLIZ, repo.getString(StringBuilderCache.release(sb), null));
                    return;
                }
                return;
            }
            C796530V6i.LIZIZ(interfaceC796550V6k);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void fetchLoginHistoryState(final LifecycleOwner lifecycleOwner, Function1<? super Integer, Unit> function1) {
        Object objCreateFailure;
        Lazy lazy = TrustedEnvApi.LIZ;
        ALambdaS242S0300000_19 aLambdaS242S0300000_19 = new ALambdaS242S0300000_19(this, (AccountUserService) lifecycleOwner, (LifecycleOwner) function1, (Function1<? super Integer, Unit>) 29);
        try {
            objCreateFailure = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.user.trusted.TrustedEnvApi$getLoginHistoryFeatureState$requestTag$1$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    if (lifecycleOwner == null) {
                        return 0;
                    }
                    return 1;
                }
            }).second;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.us.tru1.tru4", "gloghisfeasta1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        String str = (String) objCreateFailure;
        TrustedEnvApi.EndPoints endPoints = TrustedEnvApi.LIZIZ;
        Intrinsics.checkNotNull(str);
        endPoints.getLoginHistoryFeatureState(str).continueWith(new AContinuationS305S0200000_19(aLambdaS242S0300000_19, lifecycleOwner, 7), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void onReceiveLongConnectionMessage(String str, int i) {
        if (i == 1) {
            if (AccountLogoutUseSaasExperiment.LIZ()) {
                IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
                InterfaceC801370VOy interfaceC801370VOy = (InterfaceC801370VOy) IESAccountSaasKit.LIZ(InterfaceC801370VOy.class);
                if (interfaceC801370VOy != null) {
                    if (str == null) {
                        str = "";
                    }
                    interfaceC801370VOy.LJIJJLI(new C0VM1(str));
                    return;
                }
                return;
            }
            C0VM8.LIZ(TTAccountInit.getConfig().getApplicationContext()).onReceiveLongConnectionMessage(str);
            return;
        }
        if (i != 1000 || !SmsLoginOpt.LIZ()) {
            return;
        }
        Iterator it = ((ArrayList) C0V1H.LIZ).iterator();
        while (it.hasNext()) {
            ((C0VB7) it.next()).onReceiveLongConnectionMessage(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService
    public final void updateLoginHistoryState(LifecycleOwner lifecycleOwner, int i, Function1<? super Integer, Unit> function1) {
        AccountLog.LIZJ("UserService user", "start upd login history state");
        Lazy lazy = TrustedEnvApi.LIZ;
        TrustedEnvApi.LIZIZ.setLoginHistoryFeatureState(i).continueWith(new AContinuationS305S0200000_19(new ALambdaS70S0201000_19(i, (int) this, (AccountUserService) function1, (Function1<? super Integer, Unit>) 10), lifecycleOwner, 8), Task.UI_THREAD_EXECUTOR);
    }
}
