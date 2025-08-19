package com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService;

/* loaded from: classes12.dex */
public final class MomentFlavorServiceImpl implements IMomentFlavorService {
    public static volatile MomentFlavorServiceImpl LIZ;

    public static MomentFlavorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (MomentFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MomentFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService
    public final boolean momentPullTitleWidgetCanClick() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService
    public final String momentPullTitleWidgetText() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService
    public final Boolean notShowMomentIcon() {
        return null;
    }
}
