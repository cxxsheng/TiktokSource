package com.ss.android.ugc.aweme.ad.runtime.depend;

import X.C02YY;
import X.InterfaceC2252441Cz9;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ad.sdk.api.user.IAdUserDepend;
import com.bytedance.android.ad.sdk.model.UserInfo;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.TelecomCarrierService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BDASdkAdUserDepend implements IAdUserDepend {
    @Override // com.bytedance.android.ad.sdk.api.user.IAdUserDepend
    public final boolean hasLogin() {
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            return iAccountUserServiceUserService.isLogin();
        }
        return false;
    }

    @Override // com.bytedance.android.ad.sdk.api.user.IAdUserDepend
    public final String getCurrentTelecomCarrier() {
        C02YY c02yyCarrierService;
        IAccountService iAccountService = AccountProxyService.get();
        if (iAccountService != null && (c02yyCarrierService = iAccountService.carrierService()) != null) {
            return ((TelecomCarrierService) c02yyCarrierService).LIZIZ();
        }
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.user.IAdUserDepend
    public final UserInfo getCurrentUserInfo() {
        List<String> urlList;
        User curUser = AccountProxyService.userService().getCurUser();
        String str = null;
        if (curUser == null) {
            return null;
        }
        String uid = curUser.getUid();
        String secUid = curUser.getSecUid();
        String uniqueId = curUser.getUniqueId();
        String nickname = curUser.getNickname();
        UrlModel avatarMedium = curUser.getAvatarMedium();
        if (avatarMedium != null && (urlList = avatarMedium.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.first((List) urlList);
        }
        return new UserInfo(uid, secUid, uniqueId, nickname, str, curUser.isPhoneBinded());
    }

    @Override // com.bytedance.android.ad.sdk.api.user.IAdUserDepend
    public final void logout(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AccountProxyService.loginService().logout("h5", "user_logout");
    }

    @Override // com.bytedance.android.ad.sdk.api.user.IAdUserDepend
    public final void login(Context context, final InterfaceC2252441Cz9 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (hasLogin()) {
            callback.onSuccess();
            return;
        }
        Activity activity = ViewUtils.getActivity(context);
        if (activity == null) {
            callback.onFail();
        } else {
            AccountProxyService.showLogin(activity, "h5", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Cz8
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    callback.onSuccess();
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    InterfaceC2252441Cz9 interfaceC2252441Cz9 = callback;
                    String.valueOf(bundle);
                    interfaceC2252441Cz9.onFail();
                }
            });
        }
    }
}
