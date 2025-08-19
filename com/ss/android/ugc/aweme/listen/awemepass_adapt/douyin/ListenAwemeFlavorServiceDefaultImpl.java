package com.ss.android.ugc.aweme.listen.awemepass_adapt.douyin;

import X.C815630VsM;
import com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService;

/* loaded from: classes13.dex */
public final class ListenAwemeFlavorServiceDefaultImpl implements IListenAwemeFlavorService {
    public static volatile ListenAwemeFlavorServiceDefaultImpl LIZ;

    public static ListenAwemeFlavorServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (ListenAwemeFlavorServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new ListenAwemeFlavorServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService
    public final boolean isListenAwemeEnableInDiscovery() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService
    public final String getListenAwemeTitle() {
        return C815630VsM.LIZ().LIZJ();
    }
}
