package com.ss.android.ugc.aweme.feed.bottombar.impl;

import X.C0M3A;
import X.C1079910e6E;
import android.app.Activity;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchGuideBarService;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SearchGuideBarServiceImpl implements ISearchGuideBarService {
    public static volatile SearchGuideBarServiceImpl LIZ;

    public static SearchGuideBarServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchGuideBarServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchGuideBarServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchGuideBarService
    public final boolean LIZ(Activity context, Aweme aweme) {
        DetailActivity detailActivity;
        C0M3A c0m3aQ4;
        DetailFeedContext detailFeedContext;
        FeedParam feedParamLJJIL;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof DetailActivity) {
            detailActivity = (DetailActivity) context;
        } else {
            detailActivity = null;
        }
        if (detailActivity == null || (c0m3aQ4 = detailActivity.q4()) == null || (detailFeedContext = c0m3aQ4.h) == null || (feedParamLJJIL = detailFeedContext.LJJIL()) == null) {
            return false;
        }
        return C1079910e6E.LIZ(aweme, feedParamLJJIL);
    }
}
