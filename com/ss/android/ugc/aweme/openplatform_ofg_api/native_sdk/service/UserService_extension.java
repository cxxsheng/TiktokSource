package com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service;

import X.C02YY;
import X.C1349110l6Q;
import X.InterfaceC1082190e9u;
import X.InterfaceC2358611HEi;
import X.InterfaceC2358681HEp;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.account.service.TelecomCarrierService;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgToken;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class UserService_extension {
    public static final UserService_extension INSTANCE = new UserService_extension();

    @JvmStatic
    public static final String getServerDeviceId(OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.user.deviceId");
        return TeaAgent.getServerDeviceId();
    }

    @JvmStatic
    public static final User getCurUser(IAccountUserService iAccountUserService, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iAccountUserService, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.user.userInfo");
        return iAccountUserService.getCurUser();
    }

    @JvmStatic
    public static final String getCurUserId(IAccountUserService iAccountUserService, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iAccountUserService, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.user.userInfo");
        return iAccountUserService.getCurUserId();
    }

    @JvmStatic
    public static final boolean isLogin(IAccountUserService iAccountUserService, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iAccountUserService, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.user.login");
        return iAccountUserService.isLogin();
    }

    @JvmStatic
    public static final void getAuthToken(C02YY c02yy, InterfaceC2358611HEi callback, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(c02yy, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.user.phone");
        ((TelecomCarrierService) c02yy).LIZ(callback);
    }

    @JvmStatic
    public static final void getMaskedPhoneInfo(C02YY c02yy, InterfaceC2358681HEp callback, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(c02yy, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.user.phone");
        ((TelecomCarrierService) c02yy).LIZJ(callback);
    }

    @JvmStatic
    public static final void showLoginAndRegisterView(ILoginService iLoginService, IAccountService.LoginParam param, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iLoginService, "<this>");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.user.login");
        iLoginService.showLoginAndRegisterView(param);
    }

    @JvmStatic
    public static final void followUserBySecUid(IIMService iIMService, String str, InterfaceC1082190e9u callback, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iIMService, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.user.follow");
        iIMService.getContactService().LJJJJIZL(callback, str);
    }

    @JvmStatic
    public static final void showLogin(Context context, String enterFrom, String enterMethod, Bundle bundle, AccountProxyService.OnLoginCallback onLoginCallback, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.user.login");
        AccountProxyService.loginService().LJJJJZ();
        AccountProxyService.showLogin(context, enterFrom, enterMethod, bundle, onLoginCallback);
    }

    @JvmStatic
    public static final FollowStatus follow(IUserService iUserService, String id, String secUserId, int i, int i2, int i3, String str, int i4, String str2, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iUserService, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.user.follow");
        return iUserService.LJJIJIL(i, i2, id, secUserId, str, i3, i4, str2);
    }
}
