package com.ss.android.ugc.aweme.awemepaas_adapt;

import X.C0FQE;
import X.C1748690vUu;
import X.InterfaceC1851510yAk;
import android.text.TextUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultChatRoomFlavorService implements IIMChatRoomFlavorService {
    public static volatile DefaultChatRoomFlavorService LIZ;

    public static DefaultChatRoomFlavorService LJ() {
        if (LIZ == null) {
            synchronized (DefaultChatRoomFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultChatRoomFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IIMChatRoomFlavorService
    public final void LIZJ() {
    }

    public static IIMChatRoomFlavorService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMChatRoomFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IIMChatRoomFlavorService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IIMChatRoomFlavorService
    public final void LIZIZ(InputPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IIMChatRoomFlavorService
    public final void LIZ(String str, String str2) {
        Integer numValueOf;
        if (!TextUtils.isEmpty(str)) {
            if (C1748690vUu.LIZ(str2)) {
                numValueOf = Integer.valueOf(Intrinsics.areEqual(str2, C0FQE.LIZIZ().getUid()) ? 1 : 0);
            } else {
                numValueOf = null;
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1851510yAk moment = platformAbility.getMoment();
            String strLJJLIIIJL = platformAbility.getMoment().LJJLIIIJL();
            platformAbility.getMoment().LJJJIL();
            moment.LJJIIJ(numValueOf, null, "chat", strLJJLIIIJL, "feed", str);
        }
    }
}
