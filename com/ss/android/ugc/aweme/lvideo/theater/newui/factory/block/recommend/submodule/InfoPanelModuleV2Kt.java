package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoVHV2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class InfoPanelModuleV2Kt {
    public static final Job LIZ(RecommendVideoVHV2 recommendVideoVHV2, LifecycleCoroutineScope lifecycleScope, TheaterPageVM viewModel, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(recommendVideoVHV2, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        return lifecycleScope.launchWhenResumed(new InfoPanelModuleV2Kt$parserPanelColor$1(viewModel, urlModel, recommendVideoVHV2, null));
    }
}
