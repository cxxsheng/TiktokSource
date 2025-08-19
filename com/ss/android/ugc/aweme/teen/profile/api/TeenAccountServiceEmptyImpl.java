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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAccountServiceEmptyImpl implements ITeenAccountService {
    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public void addLoginLogoutListener(C1028703tS c1028703tS) {
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public void addTeenAccountChangeListener(AbstractC1307960k23 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public int getAge() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public String getAgeFormat(Integer num, Integer num2) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public TeenUserSelf getCurUser() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public String getCurUserId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public TeenUserSelf getTeenUserCopy() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public boolean hasLogin() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public boolean hasPulledUserInfo() {
        return false;
    }

    public void init() {
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public void queryUser(Integer num, InterfaceC1308090k2G interfaceC1308090k2G) {
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public void removeLoginLogoutListener(C1028703tS c1028703tS) {
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public void removeTeenAccountChangeListener(AbstractC1307960k23 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public void showLogin(Context context, String enterFrom, String enterMethod, Bundle bundle, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public void updateCurrentUser(TeenUserSelf userSelf) {
        Intrinsics.checkNotNullParameter(userSelf, "userSelf");
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public Pair<Integer, String> getGenderAndBirthday() {
        return new Pair<>(-1, "");
    }
}
