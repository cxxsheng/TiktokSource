package com.ss.android.ugc.aweme.xbridge.depend.runtime;

import X.C0VL0;
import X.C809980VjF;
import X.C809990VjG;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.XHostUserDependImpl;
import com.ss.android.ugc.aweme.xbridge.utils.LoginDelegateActivity;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes13.dex */
public final class XHostUserDependImpl implements IHostUserDepend {
    public IHostUserDepend.ILoginStatusCallback LIZ;
    public final C809990VjG LIZIZ = new C0VL0() { // from class: X.0VjG
        @Override // X.C0VL0
        public final void onStart() {
        }

        @Override // X.C0VL0
        public final void onComplete() {
            this.LIZ.LIZ(XHostUserDependImpl.LoginStatus.LOGGEDIN);
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoginStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoginStatus[] $VALUES;
        public static final LoginStatus CANCELLED;
        public static final LoginStatus LOGGEDIN;

        public static EnumEntries<LoginStatus> getEntries() {
            return $ENTRIES;
        }

        public static LoginStatus[] values() {
            return (LoginStatus[]) $VALUES.clone();
        }

        static {
            LoginStatus loginStatus = new LoginStatus("LOGGEDIN", 0);
            LOGGEDIN = loginStatus;
            LoginStatus loginStatus2 = new LoginStatus("CANCELLED", 1);
            CANCELLED = loginStatus2;
            LoginStatus[] loginStatusArr = {loginStatus, loginStatus2};
            $VALUES = loginStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loginStatusArr);
        }

        public static LoginStatus valueOf(String str) {
            return (LoginStatus) Enum.valueOf(LoginStatus.class, str);
        }

        public LoginStatus(String str, int i) {
        }
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend
    public final String getSecUid() {
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            return iAccountUserServiceUserService.getCurSecUserId();
        }
        return null;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend
    public final String getUserId() {
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            return iAccountUserServiceUserService.getCurUserId();
        }
        return null;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend
    public final boolean hasLogin() {
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            return iAccountUserServiceUserService.isLogin();
        }
        return false;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend
    public final String getBoundPhone() {
        User curUser;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
            return curUser.getBindPhone();
        }
        return null;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend
    public final String getNickname() {
        User curUser;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
            return curUser.getNickname();
        }
        return null;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend
    public final IHostUserDepend.UserModelExt getUserModelExt() {
        String shortId;
        User curUser;
        IHostUserDepend.UserModelExt userModelExt = new IHostUserDepend.UserModelExt();
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUser = iAccountUserServiceUserService.getCurUser()) == null || (shortId = curUser.getShortId()) == null) {
            shortId = "";
        }
        userModelExt.setShortID(shortId);
        return userModelExt;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend
    public final String getAvatarURL() {
        User curUser;
        UrlModel avatarMedium;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && (avatarMedium = curUser.getAvatarMedium()) != null && avatarMedium.getUrlList() != null) {
            Intrinsics.checkNotNull(avatarMedium.getUrlList());
            if (!r0.isEmpty()) {
                List<String> urlList = avatarMedium.getUrlList();
                Intrinsics.checkNotNull(urlList);
                return urlList.get(0);
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend
    public final String getUniqueID() {
        User curUser;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
            if (TextUtils.isEmpty(curUser.getUniqueId())) {
                return curUser.getShortId();
            }
            return curUser.getUniqueId();
        }
        return "";
    }

    public final void LIZ(LoginStatus loginStatus) {
        if (loginStatus == LoginStatus.CANCELLED) {
            IHostUserDepend.ILoginStatusCallback iLoginStatusCallback = this.LIZ;
            if (iLoginStatusCallback != null) {
                iLoginStatusCallback.onFail();
            }
        } else {
            IHostUserDepend.ILoginStatusCallback iLoginStatusCallback2 = this.LIZ;
            if (iLoginStatusCallback2 != null) {
                iLoginStatusCallback2.onSuccess();
            }
        }
        this.LIZ = null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onXLoginEvent(C809980VjF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.unregister(this);
        if (!Intrinsics.areEqual(event.LIZ, "LOGGEDIN")) {
            LIZ(LoginStatus.CANCELLED);
        } else {
            LIZ(LoginStatus.LOGGEDIN);
        }
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend
    public final void logout(Activity activity, IHostUserDepend.ILogoutStatusCallback logoutStatusCallback, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(logoutStatusCallback, "logoutStatusCallback");
        AccountProxyService.loginService().LJJJJJL(activity);
        logoutStatusCallback.onSuccess();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a A[PHI: r3
      0x004a: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:15:0x0048, B:13:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void login(android.app.Activity r7, com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend.ILoginStatusCallback r8, java.util.Map<java.lang.String, java.lang.String> r9) {
        /*
            r6 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "loginStatusCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6.LIZ = r8
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            if (r9 == 0) goto L39
            java.util.Set r0 = r9.entrySet()
            if (r0 == 0) goto L39
            java.util.Iterator r2 = r0.iterator()
        L1d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r5.putString(r1, r0)
            goto L1d
        L39:
            java.lang.String r4 = ""
            if (r9 == 0) goto L47
            java.lang.String r0 = "enterFrom"
            java.lang.Object r3 = r9.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L4a
        L47:
            r3 = r4
            if (r9 == 0) goto L55
        L4a:
            java.lang.String r0 = "enterMethod"
            java.lang.Object r0 = r9.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L55
            r4 = r0
        L55:
            com.ss.android.ugc.aweme.account.service.ILoginService r2 = com.ss.android.ugc.aweme.account.AccountProxyService.loginService()
            com.ss.android.ugc.aweme.account.service.IAccountService$LoginParamBuilder r1 = new com.ss.android.ugc.aweme.account.service.IAccountService$LoginParamBuilder
            r1.<init>()
            r1.LIZLLL = r5
            r1.setActivity(r7)
            r1.setEnterFrom(r3)
            r1.setEnterMethod(r4)
            r0 = 1
            r1.LJFF = r0
            X.0VjH r0 = new X.0VjH
            r0.<init>()
            r1.setOnLoginAndLogoutResult(r0)
            com.ss.android.ugc.aweme.account.service.IAccountService$LoginParam r0 = r1.build()
            r2.showLoginAndRegisterView(r0)
            X.0VjG r0 = r6.LIZIZ
            r2.LJJJJJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xbridge.depend.runtime.XHostUserDependImpl.login(android.app.Activity, com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend$ILoginStatusCallback, java.util.Map):void");
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend
    public final void login(Activity activity, IHostUserDepend.ILoginStatusCallback loginStatusCallback, Map<String, String> map, IHostUserDepend.LoginParamsExt params) {
        Set<Map.Entry<String, String>> setEntrySet;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(loginStatusCallback, "loginStatusCallback");
        Intrinsics.checkNotNullParameter(params, "params");
        EventBusWrapper.register(this);
        this.LIZ = loginStatusCallback;
        Bundle bundle = new Bundle();
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        Intent intent = new Intent(activity, (Class<?>) LoginDelegateActivity.class);
        intent.putExtra("extra_params", bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
