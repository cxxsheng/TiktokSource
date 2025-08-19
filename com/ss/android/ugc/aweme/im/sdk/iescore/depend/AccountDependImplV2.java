package com.ss.android.ugc.aweme.im.sdk.iescore.depend;

import X.AbstractC20438914rY;
import X.C0FQE;
import X.C20437914rO;
import X.C20440214rl;
import X.C20456814uR;
import X.C568800MCl;
import X.InterfaceC19389010mb;
import X.InterfaceC20452714tm;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class AccountDependImplV2 extends AbstractC20438914rY implements InterfaceC19389010mb {
    public static final AccountDependImplV2 a;
    public static final Lazy b;

    @Override // X.InterfaceC19389010mb
    public final String getListenerTag() {
        return "AccountDependImplV2";
    }

    @Override // X.AbstractC20438914rY
    public final String LIZJ() {
        return TTTokenManager.LJFF();
    }

    @Override // X.AbstractC20438914rY
    public final String LIZLLL() {
        return C0FQE.LIZ();
    }

    @Override // X.AbstractC20438914rY
    public final boolean LJ() {
        return C568800MCl.LJ();
    }

    @Override // X.AbstractC20438914rY
    public final C20440214rl LIZIZ() {
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null) {
            return C20456814uR.LIZ(userLIZIZ);
        }
        return null;
    }

    @Override // X.AbstractC20438914rY
    public final boolean LJFF() {
        if (PlatformAbility.LIZIZ.getAccount().isNewUser()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC20438914rY
    public final boolean LJI() {
        return PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON();
    }

    static {
        AccountDependImplV2 accountDependImplV2 = new AccountDependImplV2();
        a = accountDependImplV2;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(408));
        PlatformAbility.LIZIZ.getAccount().LJIJJ(accountDependImplV2);
    }

    @Override // X.AbstractC20438914rY
    public final void LIZ(InterfaceC20452714tm callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((CopyOnWriteArraySet) b.getValue()).add(callback);
    }

    @Override // X.InterfaceC19389010mb
    public final void onUserLogin(User user) {
        String uid;
        String secUid;
        C20440214rl c20440214rlLIZ;
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserLogin:  ");
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", ");
        if (user != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        sb.append(secUid);
        c20437914rO.LIZJ("AccountDependServiceV2", StringBuilderCache.release(sb));
        Iterator it = ((CopyOnWriteArraySet) b.getValue()).iterator();
        while (it.hasNext()) {
            InterfaceC20452714tm interfaceC20452714tm = (InterfaceC20452714tm) it.next();
            AccountChangeType accountChangeType = AccountChangeType.LOGIN;
            if (user != null) {
                c20440214rlLIZ = C20456814uR.LIZ(user);
            } else {
                c20440214rlLIZ = null;
            }
            interfaceC20452714tm.onAccountChange(accountChangeType, c20440214rlLIZ);
        }
    }

    @Override // X.InterfaceC19389010mb
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserLogout:  ");
        sb.append(user.getUid());
        sb.append(", ");
        sb.append(user.getSecUid());
        c20437914rO.LIZJ("AccountDependServiceV2", StringBuilderCache.release(sb));
        Iterator it = ((CopyOnWriteArraySet) b.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC20452714tm) it.next()).onAccountChange(AccountChangeType.LOGOUT, C20456814uR.LIZ(user));
        }
    }

    @Override // X.InterfaceC19389010mb
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserInfoUpdate:  ");
        sb.append(newUser.getUid());
        sb.append(", ");
        sb.append(newUser.getSecUid());
        c20437914rO.LIZJ("AccountDependServiceV2", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC19389010mb
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserSwitched: ");
        sb.append(oldUser.getUid());
        sb.append(", ");
        sb.append(oldUser.getSecUid());
        sb.append(", ");
        sb.append(newUser.getUid());
        sb.append(", ");
        sb.append(newUser.getSecUid());
        c20437914rO.LIZJ("AccountDependServiceV2", StringBuilderCache.release(sb));
        Iterator it = ((CopyOnWriteArraySet) b.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC20452714tm) it.next()).onAccountChange(AccountChangeType.SWITCH, C20456814uR.LIZ(newUser));
        }
    }
}
