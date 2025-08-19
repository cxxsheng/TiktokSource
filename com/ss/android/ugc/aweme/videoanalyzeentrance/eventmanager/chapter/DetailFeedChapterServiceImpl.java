package com.ss.android.ugc.aweme.videoanalyzeentrance.eventmanager.chapter;

import X.C19UK;
import com.ss.android.ugc.aweme.chapter.IDetailFeedChapterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DetailFeedChapterServiceImpl implements IDetailFeedChapterService {
    public static volatile DetailFeedChapterServiceImpl LIZ;

    public static DetailFeedChapterServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DetailFeedChapterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DetailFeedChapterServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.chapter.IDetailFeedChapterService
    public final Aweme LIZ(String aid) {
        String aid2;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Aweme aweme2 = C19UK.LJIIIZ;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        if (!Intrinsics.areEqual(aid, aid2) || (aweme = C19UK.LJIIIZ) == null) {
            return null;
        }
        return aweme;
    }
}
