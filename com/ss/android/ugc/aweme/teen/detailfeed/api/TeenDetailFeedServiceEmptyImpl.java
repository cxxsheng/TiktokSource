package com.ss.android.ugc.aweme.teen.detailfeed.api;

import android.view.View;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenDetailFeedServiceEmptyImpl implements ITeenDetailFeedService {
    @Override // com.ss.android.ugc.aweme.teen.detailfeed.api.ITeenDetailFeedService
    public final void openMineWorkDetailFeed(View clickView, String mobEnterFrom, String aid, ViewModel outerViewModel) {
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mobEnterFrom, "mobEnterFrom");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(outerViewModel, "outerViewModel");
    }

    @Override // com.ss.android.ugc.aweme.teen.detailfeed.api.ITeenDetailFeedService
    public final void openMineWorkDetailFeed(View clickView, String mobEnterFrom, List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mobEnterFrom, "mobEnterFrom");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
    }
}
