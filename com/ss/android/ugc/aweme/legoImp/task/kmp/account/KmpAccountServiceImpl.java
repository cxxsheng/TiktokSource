package com.ss.android.ugc.aweme.legoImp.task.kmp.account;

import X.InterfaceC971140bGn;
import X.InterfaceC971190bGs;
import com.bytedance.kmp.account.IKmpAccountService;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.legoImp.task.kmp.account.KmpAccountActionServiceImpl;
import com.ss.android.ugc.aweme.legoImp.task.kmp.account.KmpLoggedInUserServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class KmpAccountServiceImpl implements IKmpAccountService {
    public static volatile KmpAccountServiceImpl LIZ;

    public static KmpAccountServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (KmpAccountServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new KmpAccountServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.account.IKmpAccountService
    public final InterfaceC971140bGn LJJJIL() {
        return KmpAccountActionServiceImpl.LIZ;
    }

    @Override // com.bytedance.kmp.account.IKmpAccountService
    public final InterfaceC971190bGs LJJJJIZL() {
        return KmpLoggedInUserServiceImpl.LIZ;
    }

    public KmpAccountServiceImpl() {
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0bGz
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "KmpAccount";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                Iterator it = ((ArrayList) KmpAccountActionServiceImpl.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC971200bGt) it.next()).LIZLLL();
                }
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                Iterator it = ((ArrayList) KmpAccountActionServiceImpl.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC971200bGt) it.next()).LIZIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                KmpLoggedInUserServiceImpl kmpLoggedInUserServiceImpl = KmpLoggedInUserServiceImpl.LIZ;
                Iterator<InterfaceC971230bGw> it = KmpLoggedInUserServiceImpl.LIZJ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(C971270bH0.LIZ(newUser));
                }
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                Iterator it = ((ArrayList) KmpAccountActionServiceImpl.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC971200bGt) it.next()).LIZJ();
                }
            }
        });
    }
}
