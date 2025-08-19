package com.ss.android.ugc.aweme.account.service;

import X.C02YY;
import X.C0V67;
import X.C0VH9;
import X.C0VOT;
import X.C0VYM;
import X.C0VZB;
import X.InterfaceC793790UyE;
import X.InterfaceC799770VIu;
import X.InterfaceC800500VLp;
import X.InterfaceC800550VLu;
import X.InterfaceC801110VNy;
import X.InterfaceC801680VQd;
import X.InterfaceC801860VQv;
import X.InterfaceC803670VXu;
import X.InterfaceC803680VXv;
import X.InterfaceC803690VXw;
import X.InterfaceC803700VXx;
import X.InterfaceC803950VYw;
import X.InterfaceC803970VYy;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.ss.android.TTAccountConfig;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.model.AccountListenerWorkType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import java.util.List;

/* loaded from: classes13.dex */
public interface IAccountService {

    public interface OnLoginAndLogoutResult {
        void onResult(int i, int i2, Object obj);
    }

    InterfaceC803670VXu accountExperimentService();

    InterfaceC803680VXv accountInitService();

    IAccountPrivilegesService accountPrivilegesService();

    void addAutoSyncAccount(Context context, long j);

    void addLoginOrLogoutListener(ILoginOrLogoutListener iLoginOrLogoutListener);

    void addTokenInitListener(C0VYM c0vym);

    IBindService bindService();

    Bundle buildSwitchBundle(boolean z);

    C02YY carrierService();

    InterfaceC803690VXw getDuoshsanLoginService();

    BaseComponentGroup<ViewModel> getMAAccountComponentGroup();

    BaseComponent<ViewModel> getMABannedComponent();

    List<BaseComponent<ViewModel>> getMPFComponents();

    String getSDKVersion();

    TTAccountConfig getTTAccountConfig();

    C0VZB getTTTokenConfig();

    String getUserTTToken();

    boolean hasAccountSDKInitialized();

    boolean hasInitialized();

    boolean hasTTTokenInited();

    InterfaceC803700VXx hybridService();

    void initAccountSync(InterfaceC801860VQv interfaceC801860VQv);

    C0VOT interceptorService();

    void login(LoginParam loginParam);

    ILoginService loginService();

    C0V67 nonMainlandService();

    void notifyAbRequestReturn();

    void notifyTokenInitComplete();

    InterfaceC799770VIu onekeyLoginService();

    InterfaceC800500VLp passwordService();

    InterfaceC800550VLu prefetchPhoneService();

    void registerKickLogoutHandler(InterfaceC801680VQd interfaceC801680VQd);

    void removeLoginOrLogoutListener(ILoginOrLogoutListener iLoginOrLogoutListener);

    void removeTokenInitListener(C0VYM c0vym);

    void tryInit();

    void tryInitAccountSDK();

    InterfaceC801110VNy twoStepVerificationService();

    void unregisterKickLogoutHandler(InterfaceC801680VQd interfaceC801680VQd);

    IAccountUserService userService();

    InterfaceC793790UyE vcdService();

    IVerificationService verificationService();

    public static class LoginParamBuilder {
        public Activity LIZ;
        public String LIZIZ;
        public String LIZJ;
        public Bundle LIZLLL;
        public OnLoginAndLogoutResult LJ;
        public boolean LJFF;
        public boolean LJI;
        public InterfaceC803970VYy LJII;
        public InterfaceC803950VYw LJIIIIZZ;
        public C0VH9 LJIIIZ;

        public LoginParam build() {
            return new LoginParam(this);
        }

        public LoginParamBuilder setActivity(Activity activity) {
            this.LIZ = activity;
            return this;
        }

        public LoginParamBuilder setEnterFrom(String str) {
            this.LIZIZ = str;
            return this;
        }

        public LoginParamBuilder setEnterMethod(String str) {
            this.LIZJ = str;
            return this;
        }

        public LoginParamBuilder setOnLoginAndLogoutResult(OnLoginAndLogoutResult onLoginAndLogoutResult) {
            this.LJ = onLoginAndLogoutResult;
            return this;
        }
    }

    public interface ILoginOrLogoutListener {
        AccountListenerParam getListenerParam();

        String getListenerTag();

        void onAccountResult(int i, boolean z, int i2, User user);

        /* renamed from: com.ss.android.ugc.aweme.account.service.IAccountService$ILoginOrLogoutListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static AccountListenerParam $default$getListenerParam(ILoginOrLogoutListener iLoginOrLogoutListener) {
                return new AccountListenerParam(AccountListenerWorkType.DURING_LOGIN_MAIN_THREAD);
            }
        }
    }

    public static class LoginParam {
        public final Activity LIZ;
        public final String LIZIZ;
        public final Bundle LIZJ;
        public final OnLoginAndLogoutResult LIZLLL;
        public final boolean LJ;
        public final InterfaceC803970VYy LJFF;
        public final InterfaceC803950VYw LJI;
        public final C0VH9 LJII;

        public LoginParam(LoginParamBuilder loginParamBuilder) {
            boolean z;
            this.LIZ = loginParamBuilder.LIZ;
            String str = loginParamBuilder.LIZIZ;
            this.LIZIZ = str;
            String str2 = loginParamBuilder.LIZJ;
            Bundle bundle = loginParamBuilder.LIZLLL;
            bundle = bundle == null ? new Bundle() : bundle;
            this.LIZJ = bundle;
            this.LIZLLL = loginParamBuilder.LJ;
            this.LJ = loginParamBuilder.LJFF;
            if (!loginParamBuilder.LJI && !bundle.getBoolean("show_half_page", false)) {
                z = false;
            } else {
                z = true;
            }
            boolean z2 = bundle.getBoolean("need_detain", false);
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("enter_from", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString("enter_method", str2);
            }
            bundle.putBoolean("show_half_page", z);
            bundle.putBoolean("need_detain", z2);
            this.LJFF = loginParamBuilder.LJII;
            this.LJI = loginParamBuilder.LJIIIIZZ;
            this.LJII = loginParamBuilder.LJIIIZ;
        }
    }
}
