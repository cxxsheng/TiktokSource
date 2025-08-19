package com.ss.android.ugc.aweme.detail.extensions.mob;

import X.C03B7;
import X.InterfaceC566440M3j;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.extensions.BaseDetailFeedExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class DetailFeedMobExtension<PARAM extends FeedParam> extends BaseDetailFeedExtension<PARAM> {
    public boolean appendParamForPanelEvent(String panelEventName, InterfaceC566440M3j detailParamProvider) {
        Intrinsics.checkNotNullParameter(panelEventName, "panelEventName");
        Intrinsics.checkNotNullParameter(detailParamProvider, "detailParamProvider");
        return false;
    }

    public boolean enableStayTime() {
        return false;
    }

    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return null;
    }
}
