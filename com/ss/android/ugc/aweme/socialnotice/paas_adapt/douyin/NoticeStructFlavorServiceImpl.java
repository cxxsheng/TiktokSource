package com.ss.android.ugc.aweme.socialnotice.paas_adapt.douyin;

import X.InterfaceC821620W4v;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalUtilService;
import com.ss.android.ugc.aweme.socialnotice.paas_adapt.service.INoticeStructFlavorService;

/* loaded from: classes37.dex */
public final class NoticeStructFlavorServiceImpl implements INoticeStructFlavorService {
    public static volatile NoticeStructFlavorServiceImpl LIZ;

    public static NoticeStructFlavorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (NoticeStructFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NoticeStructFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.paas_adapt.service.INoticeStructFlavorService
    public final boolean is2EntranceByUser(boolean z) {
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
