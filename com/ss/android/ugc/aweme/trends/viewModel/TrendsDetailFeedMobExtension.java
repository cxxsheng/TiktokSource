package com.ss.android.ugc.aweme.trends.viewModel;

import X.C03B7;
import X.C1068800doJ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailFeedParam;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrendsDetailFeedMobExtension extends DetailFeedMobExtension<DetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return new AnalysisStayTimeFragmentComponent.IEvent() { // from class: X.0kjr
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStart() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStop() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void sendEvent(long j) {
                Lazy lazy = TrendsDetailMobUtils.LIZ;
                HashMap<String, String> map = this.a.getDetailFeedContext().LJJIL().logExtra;
                IAVMobService iAVMobServiceLIZIZ = TrendsDetailMobUtils.LIZIZ();
                if (iAVMobServiceLIZIZ != null) {
                    iAVMobServiceLIZIZ.onEventV3("stay_time", map);
                }
            }
        };
    }

    private final void appendFeedParam(C03B7 c03b7, TrendsDetailFeedParam trendsDetailFeedParam) {
        if (trendsDetailFeedParam == null) {
            return;
        }
        C1068800doJ.LIZJ(c03b7, "from_group_id", trendsDetailFeedParam.getFromGroupId(), "default");
        C1068800doJ.LIZJ(c03b7, "trends_page_enter_method", trendsDetailFeedParam.getTrendsPageEnterMethod(), "default");
        C1068800doJ.LIZJ(c03b7, "item_hot_trends_type", trendsDetailFeedParam.getTrendsLabel(), "default");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        trackParams.LIZJ(ProfileManager.VERSION, "is_trends_page", false, "default");
        C1068800doJ.LIZJ(trackParams, "item_sucai_type", AwemeMaterialUtil.LIZIZ(aweme), "default");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        TrendsDetailFeedParam trendsDetailFeedParam = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        if (feedParamLJJ instanceof TrendsDetailFeedParam) {
            trendsDetailFeedParam = (TrendsDetailFeedParam) feedParamLJJ;
        }
        appendFeedParam(trackParams, trendsDetailFeedParam);
    }
}
