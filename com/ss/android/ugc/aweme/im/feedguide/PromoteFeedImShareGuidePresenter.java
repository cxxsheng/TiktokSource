package com.ss.android.ugc.aweme.im.feedguide;

import X.C1D94;
import X.C21643019gH;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImDebugShareBtnSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "新增FeedImShareGuidePresenterV2后，这个presenter被收敛进去了")
/* loaded from: classes44.dex */
public class PromoteFeedImShareGuidePresenter extends FeedImShareGuidePresenter {
    public final String TAG = "PromoteFeedImShareGuidePresenter";

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void doSpecialTaskAfterShareComplete() {
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public boolean enableRunTask() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public PTYTaskData getPTYTaskData() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void mobValidateClear(String str) {
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void onShowed() {
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter
    public void tryResetExitRecord(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public int animationHeight() {
        if (IMFeedShareGuideBarExperiment.LIZJ()) {
            return getSingleShareViewHeightPx();
        }
        return getMultiShareViewHeightPx();
    }

    public void showBottomInputView() {
        queryRelationDataAsync(new ALambdaS920S0100000_36(this, 158), AFLambdaS365S0000000_12.get$arr$(375));
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter, X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public boolean handleModuleVisibility(int i) {
        if (i == 0) {
            IMLog iMLog = IMLog.LIZ;
            showBottomInputView();
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.initView(rootView);
        resetBtnInfo();
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void addMobParam(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        super.addMobParam(eventMapBuilder);
        eventMapBuilder.appendParam("show_type", "boost_for_share");
        eventMapBuilder.appendParam("trigger_mode", "permanent");
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter, X.C818150VwQ
    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        if (!ImDebugShareBtnSetting.LIZIZ().LIZ()) {
            observePersist(fragment, (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public boolean shouldShowAfterPriority(VideoItemParams videoItemParams) {
        boolean z;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        Aweme aweme = videoItemParams.getAweme();
        if (BottomActionReverseConfig.LIZIZ(aweme, getDelegate().LIZ(videoItemParams), eventType, null)) {
            return false;
        }
        FeedImShareGuidePresenter.Companion.getClass();
        boolean zLIZLLL = C1D94.LIZLLL(aweme);
        boolean zCanShow = canShow();
        if ((aweme != null && aweme.getGuideBtnType() == 8) || ImDebugShareBtnSetting.LJ(8)) {
            z = true;
        } else {
            z = false;
        }
        if (!zLIZLLL || !zCanShow || !z) {
            return false;
        }
        if (!ImDebugShareBtnSetting.LIZLLL(8)) {
            return true;
        }
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(" force other btn show, so not show");
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter
    public void observeToPrepareShow(Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        if (ImDebugShareBtnSetting.LIZIZ().LIZ()) {
            final QContext qContext = getQContext();
            final VideoItemParams videoItemParams = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
            final ALambdaS984S0100000_48 aLambdaS984S0100000_48 = new ALambdaS984S0100000_48(this, 27);
            final ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 178);
            Intrinsics.checkNotNullParameter(qContext, "qContext");
            setObserver(new FeedImShareGuideObserver(qContext, videoItemParams, aLambdaS984S0100000_48, aLambdaS932S0100000_48) { // from class: X.1D9A
                public static final /* synthetic */ int LJIIIZ = 0;

                @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideObserver
                public final void LIZJ(Fragment fragment2, FeedItemFragmentVM feedItemViewModel2) {
                    Intrinsics.checkNotNullParameter(fragment2, "fragment");
                    Intrinsics.checkNotNullParameter(feedItemViewModel2, "feedItemViewModel");
                    LIZLLL(fragment2, feedItemViewModel2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(qContext, videoItemParams, aLambdaS984S0100000_48, aLambdaS932S0100000_48);
                    Intrinsics.checkNotNullParameter(qContext, "qContext");
                    Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                    Intrinsics.checkNotNullParameter(aLambdaS984S0100000_48, "prepareShower");
                    Intrinsics.checkNotNullParameter(aLambdaS932S0100000_48, "shouldShower");
                }
            });
            FeedImShareGuideObserver observer = getObserver();
            if (observer != null) {
                observer.LIZJ(fragment, feedItemViewModel);
            }
        }
    }
}
