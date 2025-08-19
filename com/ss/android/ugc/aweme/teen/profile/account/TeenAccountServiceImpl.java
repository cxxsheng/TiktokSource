package com.ss.android.ugc.aweme.teen.profile.account;

import X.AbstractC1307960k23;
import X.AbstractC1308120k2J;
import X.C1028703tS;
import X.C1307970k24;
import X.InterfaceC1308090k2G;
import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAccountServiceImpl implements ITeenAccountService {
    public static volatile TeenAccountServiceImpl LIZ;

    public static TeenAccountServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TeenAccountServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenAccountServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final TeenUserSelf getCurUser() {
        boolean z = C1307970k24.LIZ;
        return C1307970k24.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final boolean hasPulledUserInfo() {
        boolean z = C1307970k24.LIZ;
        return C1307970k24.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final boolean hasLogin() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final String getCurUserId() {
        String uid;
        boolean z = C1307970k24.LIZ;
        TeenUserSelf teenUserSelfLIZ = C1307970k24.LIZ();
        if (teenUserSelfLIZ == null || (uid = teenUserSelfLIZ.getUid()) == null) {
            return "0";
        }
        return uid;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final TeenUserSelf getTeenUserCopy() {
        boolean z = C1307970k24.LIZ;
        return (TeenUserSelf) GsonProtectorUtils.fromJson(new Gson(), GsonProtectorUtils.toJson(new Gson(), C1307970k24.LIZ()), TeenUserSelf.class);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final int getAge() {
        if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            boolean z = C1307970k24.LIZ;
            Context context = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNullParameter(context, "context");
            return Settings.Secure.getInt(context.getContentResolver(), "minors_mode_age_range", 0);
        }
        boolean z2 = C1307970k24.LIZ;
        TeenUserSelf teenUserSelfLIZ = C1307970k24.LIZ();
        if (teenUserSelfLIZ != null) {
            return teenUserSelfLIZ.getAge();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final Pair<Integer, String> getGenderAndBirthday() {
        int gender;
        String birthday;
        boolean z = C1307970k24.LIZ;
        TeenUserSelf teenUserSelfLIZ = C1307970k24.LIZ();
        if (teenUserSelfLIZ != null) {
            gender = teenUserSelfLIZ.getGender();
        } else {
            gender = 0;
        }
        Integer numValueOf = Integer.valueOf(gender);
        TeenUserSelf teenUserSelfLIZ2 = C1307970k24.LIZ();
        if (teenUserSelfLIZ2 == null || (birthday = teenUserSelfLIZ2.getBirthday()) == null) {
            birthday = "";
        }
        return new Pair<>(numValueOf, birthday);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void addLoginLogoutListener(C1028703tS c1028703tS) {
        AccountService.LIZLLL().addLoginOrLogoutListener(c1028703tS);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void removeLoginLogoutListener(C1028703tS c1028703tS) {
        if (c1028703tS != null) {
            AccountService.LIZLLL().removeLoginOrLogoutListener(c1028703tS);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void removeTeenAccountChangeListener(AbstractC1307960k23 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        boolean z = C1307970k24.LIZ;
        ((CopyOnWriteArrayList) C1307970k24.LIZLLL).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void updateCurrentUser(TeenUserSelf userSelf) {
        Intrinsics.checkNotNullParameter(userSelf, "userSelf");
        boolean z = C1307970k24.LIZ;
        C1307970k24.LIZLLL(userSelf);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void addTeenAccountChangeListener(AbstractC1307960k23 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        boolean z = C1307970k24.LIZ;
        if (!C1307970k24.LIZ) {
            C1307970k24.LIZIZ();
            AccountProxyService.userService().addUserChangeListener(C1307970k24.LJ);
            C1307970k24.LIZ = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) C1307970k24.LIZLLL;
        if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void queryUser(Integer num, InterfaceC1308090k2G interfaceC1308090k2G) {
        boolean z = C1307970k24.LIZ;
        C1307970k24.LIZJ(num, interfaceC1308090k2G);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final String getAgeFormat(Integer num, Integer num2) {
        Context context = AppContextManager.INSTANCE.getApplicationContext();
        if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            boolean z = C1307970k24.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            int i = Settings.Secure.getInt(context.getContentResolver(), "minors_mode_age_range", 0);
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return "未知";
                            }
                            return "16-18岁";
                        }
                        return "12-16岁";
                    }
                    return "8-12岁";
                }
                return "3-8岁";
            }
            return "不满3岁";
        }
        int age = getAge();
        if (age <= 0) {
            if (num != null) {
                String string = context.getString(num.intValue());
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = context.getString(R.string.__res_0x7f1189be);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (age == 5) {
            String string3 = context.getString(R.string.__res_0x7f118995);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (age >= 190) {
            if (num2 != null) {
                String string4 = context.getString(num2.intValue());
                Intrinsics.checkNotNull(string4);
                return string4;
            }
            String string5 = context.getString(R.string.__res_0x7f118963);
            Intrinsics.checkNotNull(string5);
            return string5;
        }
        int i2 = age / 10;
        if (age <= 60 && age % 10 >= 5) {
            String string6 = context.getString(R.string.__res_0x7f118962, Integer.valueOf(i2));
            Intrinsics.checkNotNull(string6);
            return string6;
        }
        String string7 = context.getString(R.string.__res_0x7f118961, Integer.valueOf(i2));
        Intrinsics.checkNotNull(string7);
        return string7;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void showLogin(Context context, String enterFrom, String enterMethod, Bundle bundle, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        AccountProxyService.showLogin(context, enterFrom, enterMethod, bundle, new AbstractC1308120k2J() { // from class: X.0k2I
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
    }
}
