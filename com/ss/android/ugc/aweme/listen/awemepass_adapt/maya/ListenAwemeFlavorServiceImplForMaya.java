package com.ss.android.ugc.aweme.listen.awemepass_adapt.maya;

import com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService;

/* loaded from: classes13.dex */
public final class ListenAwemeFlavorServiceImplForMaya implements IListenAwemeFlavorService {
    @Override // com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService
    public String getListenAwemeTitle() {
        return "听多闪";
    }

    @Override // com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService
    public boolean isListenAwemeEnableInDiscovery() {
        return true;
    }
}
