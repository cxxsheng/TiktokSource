package com.ss.android.ugc.aweme.downgradeimpl;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.ILongLinkMessageService;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.RemoteLongLinkMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DowngradeLongLinkServiceImpl implements ILongLinkMessageService {
    public static volatile DowngradeLongLinkServiceImpl LIZ;

    public static DowngradeLongLinkServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (DowngradeLongLinkServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DowngradeLongLinkServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.innerpush.ILongLinkMessageService
    public final void LIZ(RemoteLongLinkMessage remoteNotice) {
        Intrinsics.checkNotNullParameter(remoteNotice, "remoteNotice");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.innerpush.ILongLinkMessageService
    public final void LIZIZ() {
    }

    public static ILongLinkMessageService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILongLinkMessageService.class, false);
        if (serviceFromMap != null) {
            return (ILongLinkMessageService) serviceFromMap;
        }
        return LIZLLL();
    }
}
