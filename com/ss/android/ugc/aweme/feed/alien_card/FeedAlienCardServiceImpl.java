package com.ss.android.ugc.aweme.feed.alien_card;

import X.C1675200taN;
import X.C1675600tb1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService;
import java.util.Set;

/* loaded from: classes28.dex */
public final class FeedAlienCardServiceImpl implements IFeedAlienCardService {
    public static volatile FeedAlienCardServiceImpl LIZ;

    public static FeedAlienCardServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (FeedAlienCardServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedAlienCardServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService
    public final Long LIZ() {
        Long l = C1675200taN.LJII;
        C1675200taN.LJII = null;
        return l;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService
    public final Long LIZLLL() {
        Long l = C1675200taN.LJI;
        C1675200taN.LJI = null;
        return l;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService
    public final boolean LIZIZ(Aweme aweme) {
        Set<String> set = C1675600tb1.LIZ;
        return C1675600tb1.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService
    public final String LIZJ(Aweme aweme) {
        Set<String> set = C1675600tb1.LIZ;
        return C1675600tb1.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedAlienCardService
    public final boolean LJ(Aweme aweme) {
        Set<String> set = C1675600tb1.LIZ;
        return C1675600tb1.LIZLLL(aweme);
    }
}
