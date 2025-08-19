package com.ss.android.ugc.aweme.im.business.group.groupchains.data;

import X.C1731270v2o;
import X.InterfaceC1724130urI;
import X.InterfaceC19388710mY;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.group.groupchains.data.GroupChainsDataRepository;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupChainsDataRepository {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(426));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(425));

    static {
        PlatformAbility.LIZIZ.getAccount().LIZLLL(new InterfaceC19388710mY() { // from class: X.0urH
            @Override // X.InterfaceC19388710mY
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getAccount().LJIILLIIL();
                if (i != 3) {
                    platformAbility.getAccount().LJIIJ();
                    if (i != 2) {
                        return;
                    }
                }
                ((InterfaceC1724130urI) GroupChainsDataRepository.LIZ.getValue()).clearAll();
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupChainsDataRepository clear ");
                sb.append(i);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        });
    }

    public static C1731270v2o LIZ(String convId, String chainsId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(chainsId, "chainsId");
        Lazy lazy = LIZ;
        C1731270v2o c1731270v2oLIZIZ = ((InterfaceC1724130urI) lazy.getValue()).LIZIZ(convId, chainsId);
        if (c1731270v2oLIZIZ != null) {
            return c1731270v2oLIZIZ;
        }
        C1731270v2o c1731270v2oLIZIZ2 = ((InterfaceC1724130urI) LIZIZ.getValue()).LIZIZ(convId, chainsId);
        if (c1731270v2oLIZIZ2 != null && convId.length() > 0) {
            ((InterfaceC1724130urI) lazy.getValue()).LIZJ(convId, c1731270v2oLIZIZ2);
            return c1731270v2oLIZIZ2;
        }
        return null;
    }

    public static void LIZIZ(String convId, C1731270v2o groupChains, String from) {
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(groupChains, "groupChains");
        Intrinsics.checkNotNullParameter(from, "from");
        String strLIZIZ = groupChains.LIZIZ();
        if (strLIZIZ == null) {
            return;
        }
        C1731270v2o c1731270v2oLIZ = LIZ(convId, strLIZIZ);
        if (c1731270v2oLIZ != null) {
            iLIZLLL = c1731270v2oLIZ.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveGroupChains start from: ");
        sb.append(from);
        sb.append("convId:");
        sb.append(convId);
        sb.append(" chainsId:");
        sb.append(strLIZIZ);
        sb.append(" oldVersion:");
        sb.append(iLIZLLL);
        sb.append(" curVersion:");
        sb.append(groupChains.LIZLLL());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (groupChains.LIZLLL() > iLIZLLL) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveGroupChains success from: ");
            sb2.append(from);
            sb2.append(" convId:");
            sb2.append(convId);
            sb2.append(" chainsId:");
            sb2.append(strLIZIZ);
            sb2.append(' ');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            ((InterfaceC1724130urI) LIZ.getValue()).LIZJ(convId, groupChains);
            ((InterfaceC1724130urI) LIZIZ.getValue()).LIZJ(convId, groupChains);
        }
    }
}
