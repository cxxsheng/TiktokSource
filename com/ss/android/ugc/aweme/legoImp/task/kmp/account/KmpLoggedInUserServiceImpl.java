package com.ss.android.ugc.aweme.legoImp.task.kmp.account;

import X.C971210bGu;
import X.C971220bGv;
import X.C971270bH0;
import X.InterfaceC971190bGs;
import X.InterfaceC971230bGw;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class KmpLoggedInUserServiceImpl implements InterfaceC971190bGs {
    public static final KmpLoggedInUserServiceImpl LIZ = new KmpLoggedInUserServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(737));
    public static final List<InterfaceC971230bGw> LIZJ = new ArrayList();

    @Override // X.InterfaceC971190bGs
    public final String LIZ() {
        return ((IAccountUserService) LIZIZ.getValue()).getCurUserId();
    }

    @Override // X.InterfaceC971190bGs
    public final boolean hasLogin() {
        return ((IAccountUserService) LIZIZ.getValue()).isLogin();
    }

    @Override // X.InterfaceC971190bGs
    public final C971210bGu getCurrentUser() {
        User curUser = ((IAccountUserService) LIZIZ.getValue()).getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        return C971270bH0.LIZ(curUser);
    }

    @Override // X.InterfaceC971190bGs
    public final void LIZIZ(C971220bGv callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) LIZJ).add(callback);
    }
}
