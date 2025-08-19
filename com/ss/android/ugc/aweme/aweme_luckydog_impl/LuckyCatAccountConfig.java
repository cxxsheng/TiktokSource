package com.ss.android.ugc.aweme.aweme_luckydog_impl;

import X.C0WBQ;
import X.C0WJB;
import X.C0WK6;
import X.C1147990fs2;
import X.InterfaceC1144120fln;
import X.InterfaceC1158640g9D;
import X.InterfaceC2251311CxK;
import X.InterfaceC2251321CxL;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.bindlark.ILarkSSOAuthCallback;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.bindlark.LarkSSOAuthActivity;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.diff.depend.LuckyHostDependDefaultImpl;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class LuckyCatAccountConfig implements InterfaceC1158640g9D {
    @Override // X.InterfaceC1158640g9D
    public final void LIZ() {
    }

    @Override // X.InterfaceC1158640g9D
    public final String getSecUid() {
        String curSecUserId;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curSecUserId = iAccountUserServiceUserService.getCurSecUserId()) == null) {
            return "";
        }
        return curSecUserId;
    }

    @Override // X.InterfaceC1158640g9D
    public final String getUserId() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return curUserId;
    }

    @Override // X.InterfaceC1158640g9D
    public final boolean isLogin() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // X.InterfaceC1158640g9D
    public final String getBoundPhone() {
        User curUser;
        String bindPhone;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUser = iAccountUserServiceUserService.getCurUser()) == null || (bindPhone = curUser.getBindPhone()) == null) {
            return "";
        }
        return bindPhone;
    }

    @Override // X.InterfaceC1158640g9D
    public final String getNickname() {
        User curUser;
        String nickname;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUser = iAccountUserServiceUserService.getCurUser()) == null || (nickname = curUser.getNickname()) == null) {
            return "";
        }
        return nickname;
    }

    @Override // X.InterfaceC1158640g9D
    public final String getShortId() {
        User curUser;
        String shortId;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUser = iAccountUserServiceUserService.getCurUser()) == null || (shortId = curUser.getShortId()) == null) {
            return "";
        }
        return shortId;
    }

    @Override // X.InterfaceC1158640g9D
    public final String getUniqueID() {
        User curUser;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            curUser = iAccountUserServiceUserService.getCurUser();
        } else {
            curUser = null;
        }
        if (curUser != null) {
            String uniqueId = curUser.getUniqueId();
            if (uniqueId == null) {
                String shortId = curUser.getShortId();
                if (shortId != null) {
                    return shortId;
                }
            } else {
                return uniqueId;
            }
        }
        return "";
    }

    @Override // X.InterfaceC1158640g9D
    public final String getAvatarURL() {
        User curUser;
        UrlModel avatarMedium;
        List<String> urlList;
        String str;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUser = iAccountUserServiceUserService.getCurUser()) == null || (avatarMedium = curUser.getAvatarMedium()) == null || (urlList = avatarMedium.getUrlList()) == null || urlList.size() <= 0 || (str = urlList.get(0)) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1158640g9D
    public final void LJ(Activity activity) {
        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        if (iLoginServiceLoginService != null) {
            iLoginServiceLoginService.LJJJJJL(activity);
        }
    }

    @Override // X.InterfaceC1158640g9D
    public final void LIZJ(final InterfaceC2251311CxK interfaceC2251311CxK) {
        ILarkSSOAuthCallback iLarkSSOAuthCallback = new ILarkSSOAuthCallback() { // from class: com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyCatAccountConfig$bindLarkSSO$larkCallback$1
            @Override // com.ss.android.ugc.aweme.aweme_luckydog_impl.bindlark.ILarkSSOAuthCallback
            public void onFailed(String str) {
                this.this$0.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFailed, callbackData.code=");
                sb.append(str);
                C1147990fs2.LIZLLL("LuckyCatAccountConfig", StringBuilderCache.release(sb));
                InterfaceC2251311CxK interfaceC2251311CxK2 = interfaceC2251311CxK;
                if (interfaceC2251311CxK2 != null) {
                    interfaceC2251311CxK2.onFailed(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.aweme_luckydog_impl.bindlark.ILarkSSOAuthCallback
            public void onSuccess(String str) {
                this.this$0.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSuccess, callbackData.code=");
                sb.append(str);
                C1147990fs2.LIZLLL("LuckyCatAccountConfig", StringBuilderCache.release(sb));
                InterfaceC2251311CxK interfaceC2251311CxK2 = interfaceC2251311CxK;
                if (interfaceC2251311CxK2 != null) {
                    interfaceC2251311CxK2.onSuccess(str);
                }
            }
        };
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            LarkSSOAuthActivity.a = iLarkSSOAuthCallback;
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, new Intent(currentActivity, (Class<?>) LarkSSOAuthActivity.class));
        }
    }

    @Override // X.InterfaceC1158640g9D
    public final void LIZLLL(String str, final InterfaceC2251321CxL interfaceC2251321CxL) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popTuringVerifyView() called; decision = ");
        sb.append(str);
        sb.append('}');
        C1147990fs2.LIZLLL("LuckyCatAccountConfig", StringBuilderCache.release(sb));
        if (str == null) {
            str = "";
        }
        final C0WK6 c0wk6 = new C0WK6(str);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            C0WBQ.LIZ.LJII(currentActivity, c0wk6, new C0WJB() { // from class: X.1CxJ
                @Override // X.C0WJB
                public final void LIZ(int i, JSONObject jSONObject) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    this.a.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("popTuringVerifyView() onFail result = ");
                    sb2.append(c0wk6);
                    sb2.append(", extras = ");
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    C1147990fs2.LIZLLL("LuckyCatAccountConfig", StringBuilderCache.release(sb2));
                    InterfaceC2251321CxL interfaceC2251321CxL2 = interfaceC2251321CxL;
                    if (interfaceC2251321CxL2 != null) {
                        interfaceC2251321CxL2.onFail(i);
                    }
                }

                @Override // X.C0WJB
                public final void onSuccess(int i, JSONObject jSONObject) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    this.a.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("popTuringVerifyView() onSuccess result = ");
                    sb2.append(c0wk6);
                    sb2.append(", extras = ");
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    C1147990fs2.LIZLLL("LuckyCatAccountConfig", StringBuilderCache.release(sb2));
                    InterfaceC2251321CxL interfaceC2251321CxL2 = interfaceC2251321CxL;
                    if (interfaceC2251321CxL2 != null) {
                        interfaceC2251321CxL2.onSuccess(i);
                    }
                }
            });
        } else {
            C1147990fs2.LIZLLL("LuckyCatAccountConfig", "popTuringVerifyView() activity is null;");
        }
    }

    @Override // X.InterfaceC1158640g9D
    public final void LIZIZ(Activity activity, String str, String str2, Bundle bundle, InterfaceC1144120fln interfaceC1144120fln) {
        ILuckyHostDependApi iLuckyHostDependApiLJII;
        if (activity == null) {
            C1147990fs2.LIZLLL("LuckyCatAccountConfig", "login() called; activity 为空，return");
            return;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILuckyHostDependApi.class, false);
        if (serviceFromMap != null) {
            iLuckyHostDependApiLJII = (ILuckyHostDependApi) serviceFromMap;
        } else {
            iLuckyHostDependApiLJII = LuckyHostDependDefaultImpl.LJII();
        }
        if (iLuckyHostDependApiLJII != null) {
            iLuckyHostDependApiLJII.LJ(activity, str2, bundle, interfaceC1144120fln);
        }
    }
}
