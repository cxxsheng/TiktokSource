package com.ss.android.ugc.aweme.collection;

import X.C1022800cc7;
import X.C1073040dv9;
import X.C1341050ktQ;
import X.C19512111Fk;
import X.C2401111IsM;
import X.C559490LqC;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.ProfileCollectSureExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final /* synthetic */ class FeedCollectPresenterV2$initClient$5 extends FunctionReferenceImpl implements Function2<C1341050ktQ, Boolean, Unit> {
    public FeedCollectPresenterV2$initClient$5(Object obj) {
        super(2, obj, FeedCollectPresenterV2.class, "onCollectTrigger", "onCollectTrigger(Lcom/ss/android/ugc/aweme/platform/collect/imp/aweme/CollectDataAweme;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C1341050ktQ c1341050ktQ, Boolean bool) {
        invoke(c1341050ktQ, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C1341050ktQ p0, boolean z) {
        String aid;
        Aweme aweme;
        Aweme aweme2;
        QLiveData<Pair<C1341050ktQ, Boolean>> qLiveData;
        Intrinsics.checkNotNullParameter(p0, "p0");
        FeedCollectPresenterV2 feedCollectPresenterV2 = (FeedCollectPresenterV2) this.receiver;
        feedCollectPresenterV2.getClass();
        VideoControl videoControl = p0.LIZ.getVideoControl();
        if (videoControl != null && videoControl.timerStatus == 0) {
            DmtToast.makeNeutralToast(feedCollectPresenterV2.getQContext().context(), R.string.__res_0x7f11b731).show();
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = feedCollectPresenterV2.F;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.C4) != null) {
            qLiveData.setValue(TuplesKt.to(p0, Boolean.valueOf(z)));
        }
        Aweme aweme3 = feedCollectPresenterV2.h;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        C1022800cc7.LIZ(4, aid);
        if (!z) {
            return;
        }
        DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
        List<JumpTabInfoStruct> list = feedCollectPresenterV2.h.jumpTabInfoList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() > 0) {
                String aid2 = feedCollectPresenterV2.h.getAid();
                Intrinsics.checkNotNull(aid2);
                EventBusWrapper.post(new C1073040dv9(aid2, TabLandGuideTriggerEventType.Collect));
            }
        }
        if (!FeedTabLandingExperiment.LIZJ && (aweme2 = feedCollectPresenterV2.h) != null) {
            Lazy lazy = TabLandGuideStrategy.LIZ;
            if (!TabLandGuideStrategy.LJIILJJIL(aweme2.getAid())) {
                EventBusWrapper.post(TabLandGuideTriggerEventType.Collect);
            }
        }
        if (TextUtils.equals(feedCollectPresenterV2.g.getEventType(), "homepage_fresh")) {
            C2401111IsM.LIZIZ.LJJIFFI(feedCollectPresenterV2.h, "collection");
        }
        if (ProfileCollectSureExp.LIZLLL && !Intrinsics.areEqual(feedCollectPresenterV2.LJJJJLI().LIZJ(), "long_press_button")) {
            C19512111Fk.LIZIZ.showBigCollectAni(feedCollectPresenterV2.getQuery().LJIIJ(R.id.d68).LJJIJL(), p0.LIZ, feedCollectPresenterV2.getQContext().activity());
        }
        if (ProfileCollectSureExp.LIZJ) {
            C559490LqC.LIZIZ(80L);
        }
        if (!LVTServiceImpl.LJJI().LJIJJ() || (aweme = feedCollectPresenterV2.h) == null) {
            return;
        }
        if (!aweme.isCopyRightLongVideo() && !feedCollectPresenterV2.h.isSeriesAweme()) {
            return;
        }
        LVTServiceImpl.LJJI().LJIJJLI(feedCollectPresenterV2.getQContext().activity(), feedCollectPresenterV2.g.LJJ().getPreviousPage(), feedCollectPresenterV2.g.LJJ().getEventType());
    }
}
