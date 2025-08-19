package com.ss.android.ugc.aweme.collect.halfscreen;

import X.C163Q;
import androidx.fragment.app.Fragment;
import com.bytedance.locallife.aweme.groupon.api.IHalfScreenGuideViewCreator;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.collect.DitoCollectFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiCollectViewCreator implements IHalfScreenGuideViewCreator {
    public IHalfScreenGuideViewCreator.ViewType getViewType() {
        return IHalfScreenGuideViewCreator.ViewType.COLLECT_PAGE;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.IHalfScreenGuideViewCreator
    public Fragment createView(String contentUrl) {
        Intrinsics.checkNotNullParameter(contentUrl, "contentUrl");
        DitoCollectFragment ditoCollectFragment = new DitoCollectFragment();
        C163Q c163q = C163Q.LIZ;
        RouteIntent.Builder builder = new RouteIntent.Builder();
        builder.withUrl(contentUrl);
        RouteIntent routeIntentBuild = builder.build();
        c163q.getClass();
        ditoCollectFragment.setArguments(C163Q.LIZIZ(routeIntentBuild));
        return ditoCollectFragment;
    }
}
