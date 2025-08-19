package com.ss.android.ugc.aweme.account.service;

import X.C08C4;
import X.C0VGV;
import X.C0VM6;
import X.C0VVW;
import X.C795660V2z;
import X.C801500VPl;
import X.C810080VjP;
import X.InterfaceC796550V6k;
import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.model.AccountListenerWorkType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public interface IAccountUserService {
    void addUserChangeListener(IAccountUserChangeListener iAccountUserChangeListener);

    List<String> allUidList();

    void checkAccountFallback(LifecycleOwner lifecycleOwner, Function1<Boolean, Unit> function1);

    void checkIn();

    void delete(String str, String str2);

    void deleteVcdAccount(String str);

    void fetchLoginHistoryState(LifecycleOwner lifecycleOwner, Function1<Integer, Unit> function1);

    C801500VPl findSignificanUserInfo(String str);

    void forceSave();

    String getBusinessIdentityName(String str);

    String getCommonEnterpriseAccountSource();

    String getCurSecUserId();

    User getCurUser();

    String getCurUserId();

    String getCurUserJsonString();

    int getCurUserType();

    int getCurrentLoginHistoryState();

    String getEmailInfo();

    int getEnterpriseUserType(String str);

    C0VVW getFastLocalUser();

    C0VM6 getHMRegion();

    String getLastUid();

    C795660V2z getOperatorUserInfo();

    String getPhoneCountryCode();

    String getSafeMobileCountryCode();

    String getSafeMobileInfo();

    String getSessionKey();

    void getSetPasswordStatus(C08C4 c08c4);

    int getUserAuthStatus();

    String getUserMobileFromBDAccount();

    boolean hasCurUserSetPassword();

    void init();

    boolean isAccountAssistRegister(String str);

    Boolean isAccountHasOperatorMobile();

    boolean isAccountHasSafeMobile();

    boolean isAccountOnlyHasSafeMobile();

    boolean isBusinessAccount();

    boolean isChildrenMode();

    boolean isDMallAccount();

    boolean isDouyinCommonEnterpriseAccountType();

    boolean isDouyinEnterpriseEmployee();

    boolean isFullUser();

    boolean isLarkEnterpriseEmployee();

    boolean isLogin();

    boolean isMe(String str);

    boolean isNewUser();

    boolean isNullUid(String str);

    boolean isTTAvatarSyncOn();

    boolean loginHistoryLegacyEnabled();

    void logoutBackgroundUsersAndLogout(String str);

    void onReceiveLongConnectionMessage(String str, int i);

    void onTeenModeChanged(boolean z);

    void queryUser(Handler handler, String str);

    void queryUser(String str);

    void queryUserWhenAccountCorrect(String str);

    void queryUserWhenLaunch();

    void queryVerifyStatus(InterfaceC796550V6k interfaceC796550V6k, boolean z);

    void refreshPassportUser(Function1<C0VGV, Unit> function1);

    void removeUserChangeListener(IAccountUserChangeListener iAccountUserChangeListener);

    void setIsOldUser(boolean z);

    boolean shouldSyncToToutiao();

    void updateCurUser(User user, String str);

    void updateLoginHistoryState(LifecycleOwner lifecycleOwner, int i, Function1<Integer, Unit> function1);

    void updateTTAvatarSyncState(boolean z);

    void updateUserInfo(C810080VjP c810080VjP);

    public interface IAccountUserChangeListener {
        AccountListenerParam getListenerParam();

        String getListenerTag();

        void onUserInfoUpdate(User user, User user2);

        void onUserLogin(User user);

        void onUserLogout(User user);

        void onUserSwitched(User user, User user2);

        /* renamed from: com.ss.android.ugc.aweme.account.service.IAccountUserService$IAccountUserChangeListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static AccountListenerParam $default$getListenerParam(IAccountUserChangeListener iAccountUserChangeListener) {
                return new AccountListenerParam(AccountListenerWorkType.DURING_LOGIN_MAIN_THREAD);
            }
        }
    }
}
