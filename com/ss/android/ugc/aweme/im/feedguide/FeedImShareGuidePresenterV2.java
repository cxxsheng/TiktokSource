package com.ss.android.ugc.aweme.im.feedguide;

import X.C1754050vdY;
import X.C1849390y7K;
import X.C1849400y7L;
import X.C1D94;
import X.C1D99;
import X.C21643019gH;
import X.C3262018f;
import X.C968700bCr;
import X.C968710bCs;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.highperformanceview.layout.MeasureOnceFrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.cache.CacheBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.feedguide.displayer.FeedImShareGuideDisplayV2;
import com.ss.android.ugc.aweme.im.feedguide.displayer.GroupFeedImShareGuideDisplay;
import com.ss.android.ugc.aweme.im.service.experiment.ImDebugShareBtnSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FeedImShareGuidePresenterV2 extends FeedImShareGuidePresenter {
    public static final C1849400y7L Companion = new C1849400y7L();
    public static final ConcurrentMap<String, Boolean> canModuleShowMapV2;

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void doRealShow() {
        super.doRealShow();
        storeFreqAndShowTime();
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter
    public void tryToQueryData() {
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        tryShowModule(videoItemParams);
    }

    private final void storeFreqAndShowTime() {
        FeedImShareGuidePresenter.Companion.getClass();
        long jLIZIZ = C1D94.LIZIZ();
        storeFeedShareGuideBarFreqTime(jLIZIZ);
        C1754050vdY.LJ().LIZ.storeLong("key_feed_share_guide_bar_last_show_time", jLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public boolean meetPitayaGuideBtnType() {
        Aweme aweme = this.videoItemParams.getAweme();
        if ((aweme != null && aweme.getGuideBtnType() == 12) || ImDebugShareBtnSetting.LJ(12)) {
            return true;
        }
        return false;
    }

    static {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(C3262018f.LIZ);
        ConcurrentMap<String, Boolean> concurrentMapAsMap = cacheBuilderNewBuilder.build().asMap();
        Intrinsics.checkNotNullExpressionValue(concurrentMapAsMap, "asMap(...)");
        canModuleShowMapV2 = concurrentMapAsMap;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter
    public boolean isParentShow() {
        View view;
        if (!super.isParentShow()) {
            IMLog iMLog = IMLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" show it, parent view is ");
            sb.append(getView().getParent());
            sb.append(", visibility is ");
            Object parent = getView().getParent();
            Integer numValueOf = null;
            if ((parent instanceof MeasureOnceFrameLayout) && (view = (View) parent) != null) {
                numValueOf = Integer.valueOf(view.getVisibility());
            }
            sb.append(numValueOf);
            C21643019gH.LIZIZ(iMLog, StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter
    public void storeFeedShareGuideBarFreqTime(long j) {
        GroupFeedImShareGuideDisplay groupFeedImShareGuideDisplay = FeedImShareGuideDisplayV2.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        C1849390y7K.LIZ(videoItemParams).getClass();
        C1754050vdY.LJ().LIZ.storeLong("key_feed_share_guide_bar_freq_time_v2", j);
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void addMobParam(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        super.addMobParam(eventMapBuilder);
        eventMapBuilder.appendParam("show_type", "recall_for_share");
        C1849400y7L c1849400y7L = Companion;
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        c1849400y7L.getClass();
        eventMapBuilder.appendParam("recall_type", C1849400y7L.LIZ(videoItemParams));
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter, X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public boolean handleModuleVisibility(int i) {
        String aid = null;
        if (i == 0) {
            IMLog iMLog = IMLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" show it, aweme id is ");
            Aweme aweme = this.videoItemParams.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            sb.append(aid);
            C21643019gH.LIZIZ(iMLog, StringBuilderCache.release(sb));
            GroupFeedImShareGuideDisplay groupFeedImShareGuideDisplay = FeedImShareGuideDisplayV2.LIZ;
            VideoItemParams videoItemParams = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
            FeedImShareGuideDisplayV2 feedImShareGuideDisplayV2LIZ = C1849390y7K.LIZ(videoItemParams);
            VideoItemParams videoItemParams2 = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams2, "videoItemParams");
            feedImShareGuideDisplayV2LIZ.LIZIZ(this, videoItemParams2);
            return true;
        }
        makeUiStateWaiting();
        IMLog iMLog2 = IMLog.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" handleModuleVisibility not allow show, aweme id is ");
        Aweme aweme2 = this.videoItemParams.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        sb2.append(aid);
        C21643019gH.LIZJ(iMLog2, StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public boolean shouldShowAfterPriority(VideoItemParams videoItemParams) {
        String aid;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (!canShow()) {
            return false;
        }
        GroupFeedImShareGuideDisplay groupFeedImShareGuideDisplay = FeedImShareGuideDisplayV2.LIZ;
        FeedImShareGuideDisplayV2 feedImShareGuideDisplayV2LIZ = C1849390y7K.LIZ(videoItemParams);
        feedImShareGuideDisplayV2LIZ.getClass();
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            C21643019gH.LIZJ(IMLog.LIZ, " FeedImShareGuideDisplayV2 aweme is null");
        } else {
            FeedImShareGuidePresenter.Companion.getClass();
            if (!C1D94.LIZLLL(aweme)) {
                C21643019gH.LIZJ(IMLog.LIZ, " FeedImShareGuideDisplayV2 is not meet aweme video validate");
            } else {
                if (ImDebugShareBtnSetting.LIZLLL(12)) {
                    C21643019gH.LIZ(IMLog.LIZ, "FeedImShareGuideDisplayV2 force other btn show, so not show");
                } else if (aweme.getGuideBtnType() == 12 || ImDebugShareBtnSetting.LJ(12)) {
                    if (!feedImShareGuideDisplayV2LIZ.LIZ(videoItemParams)) {
                        C21643019gH.LIZJ(IMLog.LIZ, " FeedImShareGuideDisplayV2 share_btn_all_type is not meet, type is ");
                    } else {
                        Aweme aweme2 = videoItemParams.getAweme();
                        if (aweme2 == null) {
                            C21643019gH.LIZJ(IMLog.LIZ, "FeedImShareGuideDisplayV2 aweme is null ,so not show");
                        } else {
                            Companion.getClass();
                            int iLIZ = C1849400y7L.LIZ(videoItemParams);
                            C968700bCr c968700bCr = C968710bCs.LIZ;
                            List<Integer> listLIZJ = c968700bCr.LIZJ();
                            if (listLIZJ == null) {
                                listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                            }
                            if (!listLIZJ.contains(Integer.valueOf(iLIZ)) || C1D94.LJFF(this, aweme2, C1754050vdY.LJ().LIZ.getLong("key_feed_share_guide_bar_freq_time_v2", 0L), c968700bCr.LIZLLL())) {
                                return true;
                            }
                        }
                        IMLog iMLog = IMLog.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" FeedImShareGuideDisplayV2 is not meet frequency, last show time is ");
                        sb.append(C1754050vdY.LJ().LIZ.getLong("key_feed_share_guide_bar_freq_time_v2", 0L));
                        C21643019gH.LIZJ(iMLog, StringBuilderCache.release(sb));
                    }
                }
                IMLog iMLog2 = IMLog.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" FeedImShareGuideDisplayV2 aweme.guideBtnType is not IM_SHARE_GUIDE_V2, type is ");
                sb2.append(aweme.getGuideBtnType());
                C21643019gH.LIZJ(iMLog2, StringBuilderCache.release(sb2));
            }
        }
        C1D94 c1d94 = FeedImShareGuidePresenter.Companion;
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        ConcurrentMap[] concurrentMapArr = {canModuleShowMapV2};
        c1d94.getClass();
        C1D94.LIZ(aid, false, concurrentMapArr);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter
    public void observeToPrepareShow(Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        QContext qContext = getQContext();
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        ALambdaS984S0100000_48 aLambdaS984S0100000_48 = new ALambdaS984S0100000_48(this, 26);
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 177);
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        setObserver(new C1D99(qContext, videoItemParams, aLambdaS984S0100000_48, aLambdaS932S0100000_48));
        FeedImShareGuideObserver observer = getObserver();
        if (observer != null) {
            observer.LIZJ(fragment, feedItemViewModel);
        }
    }
}
