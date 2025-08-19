package com.ss.android.ugc.aweme.aggregation.story.module;

import X.C1666390tMA;
import X.C21621719cq;
import X.C21629519e6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.common.quick.uimodule.FamiliarFeedRootModule;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.slides.uimodule.StorySlidesTagModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryTagRootModule extends FamiliarFeedRootModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoryTagRootModule";
    }

    public StoryTagRootModule() {
        super(R.id.u6z);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Story24TagModule(-1));
        arrayList.add(FamiliarFeedService.INSTANCE.getStoryTagModule(-1));
        arrayList.add(new StorySlidesTagModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null || !(qModel instanceof VideoItemParams)) {
            return 8;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        if (C21621719cq.LJIIZILJ(videoItemParams)) {
            return 8;
        }
        if (C1666390tMA.LIZIZ.LJIIZILJ(videoItemParams.getAweme()) && (!videoItemParams.getAweme().isFamiliarGroup() || !C21629519e6.LJJJIL(videoItemParams.getAweme()))) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.familiar.common.quick.uimodule.FamiliarFeedRootModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }
}
