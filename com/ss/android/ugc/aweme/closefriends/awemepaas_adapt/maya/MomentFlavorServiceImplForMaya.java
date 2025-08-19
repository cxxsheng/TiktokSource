package com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.maya;

import com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService;

/* loaded from: classes31.dex */
public final class MomentFlavorServiceImplForMaya implements IMomentFlavorService {
    public boolean canShowMemoriesButtonInMomentTab() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService
    public boolean momentPullTitleWidgetCanClick() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService
    public String momentPullTitleWidgetText() {
        return "聊天";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.awemepaas_adapt.service.IMomentFlavorService
    public Boolean notShowMomentIcon() {
        return Boolean.TRUE;
    }
}
