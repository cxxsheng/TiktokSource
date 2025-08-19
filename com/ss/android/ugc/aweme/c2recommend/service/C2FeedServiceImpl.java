package com.ss.android.ugc.aweme.c2recommend.service;

import com.ss.android.ugc.aweme.ability.IC2FeedService;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.MFC2BottomTabEntranceComponent;
import com.ss.android.ugc.aweme.feed.component.MFC2CommonParamComponent;
import com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent;

/* loaded from: classes12.dex */
public final class C2FeedServiceImpl implements IC2FeedService {
    public static volatile C2FeedServiceImpl LIZ;

    public static C2FeedServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (C2FeedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new C2FeedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.IC2FeedService
    public final MFPreviewObserveComponent LIZ() {
        return new MFPreviewObserveComponent();
    }

    @Override // com.ss.android.ugc.aweme.ability.IC2FeedService
    public final MFC2BottomTabEntranceComponent LIZIZ() {
        return new MFC2BottomTabEntranceComponent();
    }

    @Override // com.ss.android.ugc.aweme.ability.IC2FeedService
    public final MFC2CommonParamComponent LIZJ() {
        return new MFC2CommonParamComponent();
    }
}
