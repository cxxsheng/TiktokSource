package com.bytedance.locallife.host.account;

import X.C161Z;
import X.C166J;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LifeAccountService implements C166J {
    public static final LifeAccountService LIZ = new LifeAccountService();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(42));

    @Override // X.C166J
    public final boolean isLogin() {
        return ((IAccountUserService) LIZIZ.getValue()).isLogin();
    }

    static {
        new SparseArray();
        new SparseArray();
    }

    @Override // X.C166J
    public final String getSecUid() {
        User curUser;
        String secUid;
        IAccountUserService iAccountUserService = (IAccountUserService) LIZIZ.getValue();
        if (iAccountUserService == null || (curUser = iAccountUserService.getCurUser()) == null || (secUid = curUser.getSecUid()) == null) {
            return "";
        }
        return secUid;
    }

    @Override // X.C166J
    public final String getUid() {
        String curUserId = ((IAccountUserService) LIZIZ.getValue()).getCurUserId();
        if (curUserId == null) {
            return "";
        }
        return curUserId;
    }

    @Override // X.C166J
    public final void LIZ(Context context, String enterFrom, String enterMethod, final C161Z callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AccountProxyService.showLogin(context, enterFrom, enterMethod, null, new AccountProxyService.OnLoginCallback() { // from class: X.161Y
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                callback.onResultOK();
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle) {
                callback.LIZ();
            }
        });
    }
}
