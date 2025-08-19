package com.ss.android.ugc.aweme.xtab;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.xtab.service.XTabServiceImp;

/* loaded from: classes38.dex */
public final class XTabService implements IXTabService {
    public static final XTabService INSTANCE = new XTabService();
    public final /* synthetic */ IXTabService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.xtab.IXTabService
    public String getShowingXTabChannel() {
        return this.$$delegate_0.getShowingXTabChannel();
    }

    @Override // com.ss.android.ugc.aweme.xtab.IXTabService
    public String getXTabName() {
        return this.$$delegate_0.getXTabName();
    }

    public XTabService() {
        IXTabService iXTabServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXTabService.class, false);
        if (serviceFromMap != null) {
            iXTabServiceLIZ = (IXTabService) serviceFromMap;
        } else {
            iXTabServiceLIZ = XTabServiceImp.LIZ();
        }
        this.$$delegate_0 = iXTabServiceLIZ;
    }
}
