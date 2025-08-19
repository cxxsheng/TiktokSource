package com.ss.android.ugc.aweme.account;

import X.C0VH9;
import X.InterfaceC793790UyE;
import X.InterfaceC800500VLp;
import X.InterfaceC801110VNy;
import X.InterfaceC803680VXv;
import X.InterfaceC803700VXx;
import X.InterfaceC803950VYw;
import X.InterfaceC803970VYy;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountPrivilegesService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.account.service.ILoginService;

/* loaded from: classes13.dex */
public final class AccountProxyService {
    public static volatile IAccountService sSsrvice;

    public interface OnLoginCallback {

        /* renamed from: com.ss.android.ugc.aweme.account.AccountProxyService$OnLoginCallback$-CC, reason: invalid class name */
        /* loaded from: classes23.dex */
        public final /* synthetic */ class CC {
            public static void $default$onResultCancelled(OnLoginCallback onLoginCallback, Bundle bundle) {
            }
        }

        void onResultCancelled(Bundle bundle);

        void onResultOK();
    }

    public static IAccountService get() {
        tryInit();
        return sSsrvice;
    }

    public static InterfaceC803680VXv accountLegoTaskService() {
        tryInit();
        return sSsrvice.accountInitService();
    }

    public static IAccountPrivilegesService accountPrivilegesService() {
        tryInit();
        return sSsrvice.accountPrivilegesService();
    }

    public static IBindService bindService() {
        tryInit();
        return sSsrvice.bindService();
    }

    public static InterfaceC803700VXx hybridService() {
        tryInit();
        return sSsrvice.hybridService();
    }

    public static ILoginService loginService() {
        tryInit();
        return sSsrvice.loginService();
    }

    public static InterfaceC800500VLp passwordService() {
        tryInit();
        return sSsrvice.passwordService();
    }

    public static void tryInit() {
        if (sSsrvice == null) {
            sSsrvice = AccountService.LIZLLL();
        }
    }

    public static InterfaceC801110VNy twoStepVerificationService() {
        tryInit();
        return sSsrvice.twoStepVerificationService();
    }

    public static IAccountUserService userService() {
        tryInit();
        return sSsrvice.userService();
    }

    public static InterfaceC793790UyE vcdService() {
        tryInit();
        return sSsrvice.vcdService();
    }

    public static void showLogin(Context context, String str, String str2) {
        showLogin(context, str, str2, null, null);
    }

    public static /* synthetic */ void lambda$showLogin$0(OnLoginCallback onLoginCallback, int i, int i2, Object obj) {
        if (onLoginCallback != null && i == 1) {
            if (i2 == 1) {
                onLoginCallback.onResultOK();
            } else {
                onLoginCallback.onResultCancelled(null);
            }
        }
    }

    public static /* synthetic */ void lambda$showLogin$1(OnLoginCallback onLoginCallback, int i, int i2, Object obj) {
        if (onLoginCallback != null && i == 1) {
            if (i2 == 1) {
                onLoginCallback.onResultOK();
            } else {
                onLoginCallback.onResultCancelled(null);
            }
        }
    }

    public static void showLogin(Context context, String str, String str2, Bundle bundle) {
        showLogin(context, str, str2, bundle, null);
    }

    public static void showLogin(Context context, String str, String str2, Bundle bundle, OnLoginCallback onLoginCallback) {
        showLogin(context, str, str2, bundle, onLoginCallback, null, null);
    }

    public static void showLogin(Context context, String str, String str2, Bundle bundle, final OnLoginCallback onLoginCallback, C0VH9 c0vh9) {
        if (!(context instanceof Activity)) {
            return;
        }
        IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult = new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VXt
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
            public final void onResult(int i, int i2, Object obj) {
                AccountProxyService.lambda$showLogin$1(onLoginCallback, i, i2, obj);
            }
        };
        ILoginService iLoginServiceLoginService = loginService();
        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
        loginParamBuilder.setActivity((Activity) context);
        loginParamBuilder.setEnterFrom(str);
        loginParamBuilder.setEnterMethod(str2);
        loginParamBuilder.LIZLLL = bundle;
        boolean z = false;
        if (bundle != null && bundle.getBoolean("only_login", false)) {
            z = true;
        }
        loginParamBuilder.LJFF = z;
        loginParamBuilder.setOnLoginAndLogoutResult(onLoginAndLogoutResult);
        loginParamBuilder.LJIIIZ = c0vh9;
        iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
    }

    public static void showLogin(Context context, String str, String str2, Bundle bundle, final OnLoginCallback onLoginCallback, InterfaceC803970VYy interfaceC803970VYy, InterfaceC803950VYw interfaceC803950VYw) {
        if (!(context instanceof Activity)) {
            return;
        }
        IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult = new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VXs
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
            public final void onResult(int i, int i2, Object obj) {
                AccountProxyService.lambda$showLogin$0(onLoginCallback, i, i2, obj);
            }
        };
        ILoginService iLoginServiceLoginService = loginService();
        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
        loginParamBuilder.setActivity((Activity) context);
        loginParamBuilder.setEnterFrom(str);
        loginParamBuilder.setEnterMethod(str2);
        loginParamBuilder.LIZLLL = bundle;
        boolean z = false;
        if (bundle != null && bundle.getBoolean("only_login", false)) {
            z = true;
        }
        loginParamBuilder.LJFF = z;
        loginParamBuilder.setOnLoginAndLogoutResult(onLoginAndLogoutResult);
        loginParamBuilder.LJII = interfaceC803970VYy;
        loginParamBuilder.LJIIIIZZ = interfaceC803950VYw;
        iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
    }
}
