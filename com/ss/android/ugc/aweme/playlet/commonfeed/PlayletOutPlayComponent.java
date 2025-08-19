package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1695610u7I;
import X.C1695660u7N;
import X.C1696530u8m;
import X.C1697370uA8;
import X.C1698720uCJ;
import X.C19891112lO;
import X.InterfaceC1659530tB6;
import X.InterfaceC1695680u7P;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdForcePlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.playlet.setting.PlayletBlackScreenFixSetting;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class PlayletOutPlayComponent extends AbsFeedComponent {
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletOutPlayComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletOutPlayComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 917));
    }

    @Subscribe
    public final void onEvent(C1696530u8m event) {
        Aweme aweme;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedVM2;
        MutableLiveData<Boolean> mutableLiveData;
        FeedItemFragmentVM feedVM3;
        QLiveData<Boolean> qLiveData2;
        BaseListFragmentPanel baseListFragmentPanel;
        C19891112lO baseVariables;
        FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo;
        MutableLiveData<Aweme> mutableLiveData2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(getEventType(), "homepage_hot") && (aweme = event.LIZ) != null) {
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null && !Intrinsics.areEqual(currentAweme.getAid(), aweme.getAid())) {
                C1697370uA8 c1697370uA8 = (C1697370uA8) this.j.getValue();
                if (c1697370uA8 != null && (mutableLiveData2 = c1697370uA8.b) != null) {
                    mutableLiveData2.setValue(aweme);
                }
                if (currentAweme.isSeriesContinueAdAweme()) {
                    C1697370uA8 c1697370uA82 = (C1697370uA8) this.j.getValue();
                    if (c1697370uA82 != null) {
                        c1697370uA82.e = "out_play";
                    }
                    FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo2 = aweme.getFeedAdForcePlayletExtraInfo();
                    if (feedAdForcePlayletExtraInfo2 != null && feedAdForcePlayletExtraInfo2.isForceVideo() && ((feedAdForcePlayletExtraInfo = aweme.getFeedAdForcePlayletExtraInfo()) == null || !feedAdForcePlayletExtraInfo.isForceVideoNatureSlide())) {
                        aweme.setFeedAdForcePlayletExtraInfo(new FeedAdForcePlayletExtraInfo(false, false, false));
                    }
                    aweme.setPlayletSourceExtraMob(C1698720uCJ.LIZIZ(currentAweme, getEventType()));
                }
                FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo3 = currentAweme.getFeedAdForcePlayletExtraInfo();
                if (feedAdForcePlayletExtraInfo3 != null && feedAdForcePlayletExtraInfo3.isForceVideo()) {
                    aweme.setFeedAdForcePlayletExtraInfo(new FeedAdForcePlayletExtraInfo(true, true, false));
                }
            }
            Map mapLJ = MobTrackerChain.Companion.LJ(getCurrentAweme(), getEventType());
            List<InterfaceC1695680u7P> list = C1695660u7N.LIZ;
            C1695660u7N.LIZIZ(getEventType(), new C1695610u7I(getCurrentAweme(), mapLJ), new C1695610u7I(aweme, mapLJ));
            ReplaceResult replaceResultLJIILJJIL = this.a.feedDataContext().LJIILJJIL("feed_refresh", aweme, LJJLIL());
            if (replaceResultLJIILJJIL != null && replaceResultLJIILJJIL.LIZ == 0) {
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
                if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null && (baseVariables = baseListFragmentPanel.getBaseVariables()) != null) {
                    baseVariables.LJI = aweme.getAid();
                }
                FeedPlayerContext feedPlayerContext = this.a.feedPlayerContext();
                if (feedPlayerContext != null) {
                    feedPlayerContext.LJJIZ();
                }
                if (PlayletBlackScreenFixSetting.LIZ().LIZ()) {
                    IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                    if (currentViewHolderP != null) {
                        currentViewHolderP.onViewHolderSelected(LJJLIL());
                    }
                } else if (PlayletBlackScreenFixSetting.LIZ().LIZIZ()) {
                    IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
                    if (currentViewHolderP2 != null && (feedVM3 = currentViewHolderP2.getFeedVM()) != null && (qLiveData2 = feedVM3.d) != null) {
                        qLiveData2.setValue(Boolean.TRUE);
                    }
                    IFeedViewHolder currentViewHolderP3 = this.a.getCurrentViewHolderP();
                    if (currentViewHolderP3 != null && (feedVM2 = currentViewHolderP3.getFeedVM()) != null && (mutableLiveData = feedVM2.e6) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                } else {
                    IFeedViewHolder currentViewHolderP4 = this.a.getCurrentViewHolderP();
                    if (currentViewHolderP4 != null && (feedVM = currentViewHolderP4.getFeedVM()) != null && (qLiveData = feedVM.d) != null) {
                        qLiveData.setValue(Boolean.TRUE);
                    }
                }
                aweme.appendMobParam("playlet_out_play_enter_method", "nature_slide");
                this.a.feedMobContext().LJ();
            }
        }
    }
}
