package com.ss.android.ugc.aweme.im.sdk.iescore.depend;

import X.AbstractC20438914rY;
import X.C0FQE;
import X.C20437914rO;
import X.C20440214rl;
import X.C20456814uR;
import X.C568800MCl;
import X.InterfaceC19388710mY;
import X.InterfaceC20452714tm;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class AccountDependImpl extends AbstractC20438914rY implements InterfaceC19388710mY {
    public static final AccountDependImpl a;
    public static final Lazy b;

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
    public final String LIZJ() {
        return PlatformAbility.LIZIZ.getHostEnv().getToken();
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
        AccountDependImpl accountDependImpl = new AccountDependImpl();
        a = accountDependImpl;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(407));
        PlatformAbility.LIZIZ.getAccount().LIZLLL(accountDependImpl);
    }

    @Override // X.AbstractC20438914rY
    public final void LIZ(InterfaceC20452714tm callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((CopyOnWriteArraySet) b.getValue()).add(callback);
    }

    @Override // X.InterfaceC19388710mY
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        String uid;
        String secUid;
        AccountChangeType accountChangeType;
        User user2;
        C20440214rl c20440214rlLIZ;
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountResult: ");
        sb.append(i);
        sb.append(", ");
        sb.append(z);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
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
        c20437914rO.LIZJ("AccountDependService", StringBuilderCache.release(sb));
        if (!z) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAccount().LJIJI();
        if (i == 1) {
            accountChangeType = AccountChangeType.LOGIN;
        } else {
            platformAbility.getAccount().LJIILLIIL();
            if (i == 3) {
                accountChangeType = AccountChangeType.LOGOUT;
            } else {
                platformAbility.getAccount().LJIIJ();
                if (i == 2) {
                    accountChangeType = AccountChangeType.SWITCH;
                } else {
                    accountChangeType = AccountChangeType.UNKNOWN;
                }
            }
        }
        if (user == null) {
            user2 = C0FQE.LIZIZ();
        } else {
            user2 = user;
        }
        Intrinsics.checkNotNullParameter(user2, "user");
        if (((Boolean) IMAccountChangeResultSetting.LIZ.getValue()).booleanValue()) {
            Iterator it = ((CopyOnWriteArraySet) b.getValue()).iterator();
            while (it.hasNext()) {
                InterfaceC20452714tm interfaceC20452714tm = (InterfaceC20452714tm) it.next();
                if (user != null) {
                    c20440214rlLIZ = C20456814uR.LIZ(user);
                } else {
                    c20440214rlLIZ = null;
                }
                interfaceC20452714tm.onAccountChange(accountChangeType, c20440214rlLIZ);
            }
            return;
        }
        Iterator it2 = ((CopyOnWriteArraySet) b.getValue()).iterator();
        while (it2.hasNext()) {
            ((InterfaceC20452714tm) it2.next()).onAccountChange(accountChangeType, C20456814uR.LIZ(user2));
        }
    }
}
