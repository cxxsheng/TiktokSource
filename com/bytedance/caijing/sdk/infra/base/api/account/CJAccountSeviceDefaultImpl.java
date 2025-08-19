package com.bytedance.caijing.sdk.infra.base.api.account;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class CJAccountSeviceDefaultImpl implements CJAccountService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public void addHostAccountKickOutHandler(HostKickOutHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public void addHostLoginStatusChangeListener(HostLoginStatusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public void addTokenInitListener(IHostTokenInitListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public void getLatestUserInfoOpt(Function1<? super HostUserInfo, Unit> onSuc, Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuc, "onSuc");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public String getUserId() {
        return "";
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public void hostShowLogin(Activity activity, CJHostLoginParams params, HostLoginResultCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public boolean isTTTokenInit() {
        return false;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public void removeHostAccountKickOutHandler(HostKickOutHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public void removeHostLoginStatusChangeListener(HostLoginStatusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public void showSwitchAccount(Activity activity, ICJPaySwitchAccountCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public void showSwitchAccount(LifecycleOwner lifecycleOwner, String enterFrom, AvoidRestartData avoidRestartData, ICJPaySwitchAccountCallback callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public List<String> allUidList() {
        return CollectionsKt__CollectionsJVMKt.listOf("");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public List<String> switchAccountNeedKeepActivitys() {
        return CollectionsKt__CollectionsJVMKt.listOf("");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public HostUserInfo getHostCurrentUserInfo() {
        return new HostUserInfo("", "", "", "", "");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService
    public void queryShareAccount(String accountType, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(Boolean.FALSE);
    }
}
