package com.ss.android.ugc.aweme.account.credential;

import X.C0XJB;
import X.C10W6;
import X.C807320Vex;
import X.C807360Vf1;
import X.C807370Vf2;
import X.C807380Vf3;
import X.C807410Vf6;
import X.C808930VhY;
import X.InterfaceC454260Hkr;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountRedDotService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountRedDotServiceImpl implements IAccountRedDotService {
    public static volatile AccountRedDotServiceImpl LIZIZ;

    public static AccountRedDotServiceImpl LJII() {
        if (LIZIZ == null) {
            synchronized (AccountRedDotServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AccountRedDotServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountRedDotService
    public final C807370Vf2 LJ() {
        String uid;
        ConcurrentHashMap<String, C807370Vf2> concurrentHashMap = AccountCredentialPopManager.LIZ;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            uid = curUser.getUid();
        } else {
            uid = null;
        }
        return concurrentHashMap.get(uid);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountRedDotService
    public final void LIZIZ() {
        InterfaceC454260Hkr sideBarSettingManager;
        String strLJ;
        if (!C807360Vf1.LIZJ("side_bar_red_dot") && (sideBarSettingManager = HomeSideBarServiceProxy.INSTANCE.getSideBarSettingManager()) != null) {
            C807380Vf3 c807380Vf3LIZ = AccountCredentialPopManager.LIZ();
            if (c807380Vf3LIZ == null || (strLJ = c807380Vf3LIZ.LJ()) == null) {
                strLJ = "";
            }
            sideBarSettingManager.LIZIZ(strLJ, false, new C0XJB() { // from class: X.0Vf8
                @Override // X.C0XJB
                public final void onResult(int i) {
                    C807410Vf6 c807410Vf6 = C807360Vf1.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("res: ");
                    sb.append(i);
                    C807360Vf1.LJIIIZ(StringBuilderCache.release(sb));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountRedDotService
    public final void LIZ(C808930VhY c808930VhY) {
        AccountCredentialPopManager.LIZLLL("account_and_safety_page", c808930VhY);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountRedDotService
    public final boolean LIZLLL(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        return C807360Vf1.LIZJ(nodeId);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountRedDotService
    public final void LJI(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        C807360Vf1.LJIIJ(nodeId);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountRedDotService
    public final boolean LIZJ(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        C807410Vf6 c807410Vf6 = C807360Vf1.LIZ;
        String strLJIIIIZZ = C807360Vf1.LJIIIIZZ();
        if (strLJIIIIZZ != null) {
            return C807320Vex.LIZLLL(strLJIIIIZZ, nodeId);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountRedDotService
    public final void LJFF(String conditionType) {
        String strLJIIIIZZ;
        String uid;
        Keva kevaLJFF;
        Intrinsics.checkNotNullParameter(conditionType, "conditionType");
        int iHashCode = conditionType.hashCode();
        if (iHashCode != -733222370) {
            if (iHashCode != -160829652) {
                if (iHashCode == 1660864942 && conditionType.equals("auto_exit") && (strLJIIIIZZ = C807360Vf1.LJIIIIZZ()) != null && AccountCredentialPopManager.LIZ() != null) {
                    User userLIZJ = C10W6.LIZJ();
                    if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
                        uid = "";
                    }
                    if (C807320Vex.LJII(uid) && (kevaLJFF = C807320Vex.LJFF()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("key_red_dot_exit_time_");
                        sb.append(uid);
                        sb.append('_');
                        sb.append(strLJIIIIZZ);
                        kevaLJFF.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
                        return;
                    }
                    return;
                }
                return;
            }
            if (!conditionType.equals("first_show")) {
                return;
            }
            C807360Vf1.LJIIJJI();
            return;
        }
        if (!conditionType.equals("clear_flag")) {
            return;
        }
        C807360Vf1.LJFF(C807360Vf1.LIZ.LIZ);
        C807360Vf1.LJI();
    }
}
