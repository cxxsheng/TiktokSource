package com.ss.android.ugc.aweme.share;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareFlavorServiceImpl implements ShareFlavorService {
    public static volatile ShareFlavorServiceImpl LIZ;

    public static ShareFlavorServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (ShareFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareFlavorService
    public final void LIZ(String filePath, EventJsonBuilder eventJsonBuilder) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(eventJsonBuilder, "eventJsonBuilder");
    }

    @Override // com.ss.android.ugc.aweme.share.ShareFlavorService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.share.ShareFlavorService
    public final void LIZJ() {
    }

    public static ShareFlavorService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ShareFlavorService.class, false);
        if (serviceFromMap != null) {
            return (ShareFlavorService) serviceFromMap;
        }
        return LIZLLL();
    }
}
