package com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.maya;

import X.InterfaceC821620W4v;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalUtilService;
import com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.service.ISocialNoticeFlavorService;

/* loaded from: classes31.dex */
public final class SocialNoticeFlavorServiceImplForMaya implements ISocialNoticeFlavorService {
    @Override // com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.service.ISocialNoticeFlavorService
    public boolean shouldHideLeftMessageCountInNoticePage() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.awemepaas_adapt.service.ISocialNoticeFlavorService
    public boolean couldMergeEntranceLocalIn2EntranceStyle() {
        InterfaceC821620W4v b2CService;
        IExternalUtilService utilService;
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (utilService = iIMService.getUtilService()) != null && !utilService.LJII()) {
            return true;
        }
        IIMService iIMService2 = IMProxy.get();
        if (iIMService2 != null && (b2CService = iIMService2.getB2CService()) != null && b2CService.LIZIZ()) {
            return true;
        }
        return false;
    }
}
