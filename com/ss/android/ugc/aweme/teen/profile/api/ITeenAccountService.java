package com.ss.android.ugc.aweme.teen.profile.api;

import X.AbstractC1307960k23;
import X.C1028703tS;
import X.InterfaceC1308090k2G;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public interface ITeenAccountService {
    void addLoginLogoutListener(C1028703tS c1028703tS);

    void addTeenAccountChangeListener(AbstractC1307960k23 abstractC1307960k23);

    int getAge();

    String getAgeFormat(Integer num, Integer num2);

    TeenUserSelf getCurUser();

    String getCurUserId();

    Pair<Integer, String> getGenderAndBirthday();

    TeenUserSelf getTeenUserCopy();

    boolean hasLogin();

    boolean hasPulledUserInfo();

    void queryUser(Integer num, InterfaceC1308090k2G interfaceC1308090k2G);

    void removeLoginLogoutListener(C1028703tS c1028703tS);

    void removeTeenAccountChangeListener(AbstractC1307960k23 abstractC1307960k23);

    void showLogin(Context context, String str, String str2, Bundle bundle, Function0<Unit> function0);

    void updateCurrentUser(TeenUserSelf teenUserSelf);
}
