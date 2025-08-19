package com.ss.android.ugc.aweme.setting.callback;

import X.C0W5X;
import X.C820240Vzn;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AutoAcceptReverseSettingCallback implements C0W5X {
    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        User curUser;
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (settings.LJJLJ() == 1 && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.isSecret()) {
            C820240Vzn.LIZIZ(0, "auto_accept_follow_request", AFLambdaS377S0000000_19.get$arr$(457));
        }
    }
}
