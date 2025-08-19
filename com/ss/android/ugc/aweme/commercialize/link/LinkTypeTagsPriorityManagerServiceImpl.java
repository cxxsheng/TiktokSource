package com.ss.android.ugc.aweme.commercialize.link;

import X.C19A2;
import com.ss.android.ugc.aweme.commercialize.service.ILinkTypeTagsPriorityManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes18.dex */
public final class LinkTypeTagsPriorityManagerServiceImpl implements ILinkTypeTagsPriorityManager {
    public static volatile LinkTypeTagsPriorityManagerServiceImpl LIZ;

    public static LinkTypeTagsPriorityManagerServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (LinkTypeTagsPriorityManagerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LinkTypeTagsPriorityManagerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ILinkTypeTagsPriorityManager
    public final boolean LIZ(Aweme aweme) {
        return C19A2.LIZIZ("shopping_cart", aweme, 0);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ILinkTypeTagsPriorityManager
    public final boolean LIZIZ(Aweme aweme) {
        return C19A2.LIZIZ("iron_man", aweme, 0);
    }
}
