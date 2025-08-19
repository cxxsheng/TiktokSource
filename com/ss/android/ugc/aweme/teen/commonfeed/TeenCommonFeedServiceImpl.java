package com.ss.android.ugc.aweme.teen.commonfeed;

import X.C1305710jyQ;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.aweme.teen.commonfeed.api.ITeenCommonFeedService;

/* loaded from: classes22.dex */
public final class TeenCommonFeedServiceImpl implements ITeenCommonFeedService {
    public static volatile TeenCommonFeedServiceImpl LIZ;

    public static TeenCommonFeedServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TeenCommonFeedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenCommonFeedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.api.ITeenCommonFeedService
    public final void addNitaView() {
        Nita.INSTANCE.addNitaView(new C1305710jyQ());
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.api.ITeenCommonFeedService
    public final void preloadNitaView() {
        Nita.INSTANCE.preCreateView("TeenCommonFeedNitaView", 1, null);
    }
}
