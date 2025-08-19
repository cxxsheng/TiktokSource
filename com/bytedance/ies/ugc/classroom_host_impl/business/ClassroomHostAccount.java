package com.bytedance.ies.ugc.classroom_host_impl.business;

import X.C14KH;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.classroom.hostapi.business.IHostAccount;
import com.bytedance.classroom.hostapi.dependency.user.AvatarModel;
import com.bytedance.classroom.hostapi.dependency.user.ILoginCallback;
import com.bytedance.classroom.hostapi.dependency.user.IUserInfoChangedListener;
import com.bytedance.classroom.hostapi.dependency.user.UserProfile;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ClassroomHostAccount implements IHostAccount {
    public final List<IUserInfoChangedListener> accountChangeCallbacks = new ArrayList();
    public C14KH hostAccountChangedListener;

    @Override // com.bytedance.classroom.hostapi.business.base.IBaseHostAccount
    public boolean isLogin() {
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null && iAccountUserServiceUserService.getCurUser() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.14KH, com.ss.android.ugc.aweme.account.service.IAccountUserService$IAccountUserChangeListener] */
    private final void registerHostLoginListener() {
        if (this.hostAccountChangedListener == null) {
            ?? r1 = new IAccountUserService.IAccountUserChangeListener() { // from class: X.14KH
                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final String getListenerTag() {
                    return "ClassroomHostAccount.AccountChangeListener";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogin(User user) {
                    UserProfile userProfileConvertToUserprofile = this.a.convertToUserprofile(user);
                    Iterator<T> it = this.a.accountChangeCallbacks.iterator();
                    while (it.hasNext()) {
                        ((IUserInfoChangedListener) it.next()).onUserLogin(userProfileConvertToUserprofile);
                    }
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogout(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    UserProfile userProfileConvertToUserprofile = this.a.convertToUserprofile(user);
                    for (IUserInfoChangedListener iUserInfoChangedListener : this.a.accountChangeCallbacks) {
                        Intrinsics.checkNotNull(userProfileConvertToUserprofile);
                        iUserInfoChangedListener.onUserLogout(userProfileConvertToUserprofile);
                    }
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserInfoUpdate(User user, User newUser) {
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                    UserProfile userProfileConvertToUserprofile = this.a.convertToUserprofile(user);
                    UserProfile userProfileConvertToUserprofile2 = this.a.convertToUserprofile(newUser);
                    Intrinsics.checkNotNull(userProfileConvertToUserprofile2);
                    Iterator<T> it = this.a.accountChangeCallbacks.iterator();
                    while (it.hasNext()) {
                        ((IUserInfoChangedListener) it.next()).onUserInfoUpdate(userProfileConvertToUserprofile, userProfileConvertToUserprofile2);
                    }
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserSwitched(User oldUser, User newUser) {
                    Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                    UserProfile userProfileConvertToUserprofile = this.a.convertToUserprofile(oldUser);
                    UserProfile userProfileConvertToUserprofile2 = this.a.convertToUserprofile(newUser);
                    Intrinsics.checkNotNull(userProfileConvertToUserprofile2);
                    Iterator<T> it = this.a.accountChangeCallbacks.iterator();
                    while (it.hasNext()) {
                        ((IUserInfoChangedListener) it.next()).onUserInfoUpdate(userProfileConvertToUserprofile, userProfileConvertToUserprofile2);
                    }
                }
            };
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != 0) {
                iAccountUserServiceUserService.addUserChangeListener(r1);
            }
            this.hostAccountChangedListener = r1;
        }
    }

    private final void unRegisterHostLoginListener() {
        if (this.hostAccountChangedListener != null) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null) {
                C14KH c14kh = this.hostAccountChangedListener;
                Intrinsics.checkNotNull(c14kh);
                iAccountUserServiceUserService.removeUserChangeListener(c14kh);
            }
            this.hostAccountChangedListener = null;
        }
    }

    @Override // com.bytedance.classroom.hostapi.business.base.IBaseHostAccount
    public UserProfile user() {
        User curUser;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
            return convertToUserprofile(curUser);
        }
        return null;
    }

    @Override // com.bytedance.classroom.hostapi.business.base.IBaseHostAccount
    public boolean isNullUid(String str) {
        return AccountProxyService.userService().isNullUid(str);
    }

    @Override // com.bytedance.classroom.hostapi.business.base.IBaseHostAccount
    public void logout(String concreteFrom) {
        Intrinsics.checkNotNullParameter(concreteFrom, "concreteFrom");
        AccountProxyService.loginService().logout(concreteFrom, "user_logout");
    }

    @Override // com.bytedance.classroom.hostapi.business.base.IBaseHostAccount
    public void registerUserInfoChangedListener(IUserInfoChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        registerHostLoginListener();
        if (!this.accountChangeCallbacks.contains(listener)) {
            this.accountChangeCallbacks.add(listener);
        }
    }

    @Override // com.bytedance.classroom.hostapi.business.base.IBaseHostAccount
    public void unregisterUserInfoChangedListener(IUserInfoChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.accountChangeCallbacks.remove(listener);
        if (this.accountChangeCallbacks.isEmpty()) {
            unRegisterHostLoginListener();
        }
    }

    private final AvatarModel convertToAvatarModel(UrlModel urlModel) {
        if (urlModel == null) {
            return null;
        }
        return new AvatarModel(urlModel.getUri(), urlModel.getUrlList(), urlModel.getWidth(), urlModel.getHeight(), Long.valueOf(urlModel.getSize()), urlModel.getFileHash(), urlModel.getDownUrlList());
    }

    public final UserProfile convertToUserprofile(User user) {
        if (user == null) {
            return null;
        }
        return new UserProfile(user.getUid(), user.getSecUid(), user.getNameField(), user.getNickname(), user.getBindPhone(), convertToAvatarModel(user.getAvatarLarger()), convertToAvatarModel(user.getAvatarThumb()));
    }

    @Override // com.bytedance.classroom.hostapi.business.base.IBaseHostAccount
    public void login(Activity activity, String str, String str2, Bundle bundle, final ILoginCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
        loginParamBuilder.setActivity(activity);
        loginParamBuilder.setEnterFrom(str);
        loginParamBuilder.setEnterMethod(str2);
        loginParamBuilder.LIZLLL = bundle;
        loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.14KI
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
            public final void onResult(int i, int i2, Object obj) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            ILoginCallback iLoginCallback = callback;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("failed ");
                            sb.append(FormatExtensionKtKt.toJSONString(obj));
                            iLoginCallback.failed(i2, StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    ILoginCallback iLoginCallback2 = callback;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cancel ");
                    sb2.append(FormatExtensionKtKt.toJSONString(obj));
                    iLoginCallback2.failed(i2, StringBuilderCache.release(sb2));
                    return;
                }
                callback.success();
            }
        });
        iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
    }
}
