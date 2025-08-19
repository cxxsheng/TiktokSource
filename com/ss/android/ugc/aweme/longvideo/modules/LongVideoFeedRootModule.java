package com.ss.android.ugc.aweme.longvideo.modules;

import X.C2295808sL;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feedliveshare.api.model.ScreenChangedEvent;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.longvideo.modules.common.LongVideoBufferingModule;
import com.ss.android.ugc.aweme.longvideo.modules.common.LongVideoTipsModule;
import com.ss.android.ugc.aweme.longvideo.modules.horizontal.LongVideoFeedLandscapeBottomContainerModule;
import com.ss.android.ugc.aweme.longvideo.modules.vertical.below.LongVideoFeedVerticalBelowModule;
import com.ss.android.ugc.aweme.longvideo.modules.vertical.bottom.LongVideoFeedVerticalBottomContainerModule;
import com.ss.android.ugc.aweme.longvideo.modules.vertical.center.LongVideoFeedVerticalCenterModule;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoAutoPlayPresenter;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoCleanModeSeekBarPresenter;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedPreloadMetaPresenter;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedSubmitHistoryPresenter;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoGesturePresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes45.dex */
public final class LongVideoFeedRootModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongVideoFeedRootModule";
    }

    public LongVideoFeedRootModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LongVideoFeedLandscapeBottomContainerModule());
        arrayList.add(new LongVideoFeedVerticalBottomContainerModule());
        arrayList.add(new LongVideoFeedVerticalCenterModule());
        arrayList.add(new LongVideoFeedVerticalBelowModule());
        arrayList.add(new LongVideoTipsModule());
        arrayList.add(new LongVideoBufferingModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new AbsLVFeedPresenter() { // from class: X.08ho
            public final AObjectS144S0100000_4 b = new AObjectS144S0100000_4(this, 188);

            @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                NextLiveData<C2337008yz> nextLiveData;
                super.onUnBind();
                C2337208z1 c2337208z1T = T();
                if (c2337208z1T != null && (nextLiveData = c2337208z1T.a) != null) {
                    nextLiveData.removeObserver(this.b);
                }
            }

            @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
            public final void observeVM(Fragment fragment) {
                C2337208z1 c2337208z1T;
                NextLiveData<C2337008yz> nextLiveData;
                super.observeVM(fragment);
                if (fragment != null && (c2337208z1T = T()) != null && (nextLiveData = c2337208z1T.a) != null) {
                    nextLiveData.observe(fragment, this.b);
                }
            }

            @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
            public final void bind(VideoItemParams videoItemParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                if (videoItemParams.getAweme() != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p_r);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        if (videoItemParams.isFeedLongVideoCardInLandscape) {
                            marginLayoutParams.height = -1;
                        } else {
                            Aweme aweme = videoItemParams.getAweme();
                            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                            marginLayoutParams.height = (int) C1DW1.LJI(getQContext().context(), aweme);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
                    }
                }
            }
        });
        qGroupPresenter.add(new LongVideoGesturePresenter());
        qGroupPresenter.add(new C2295808sL());
        qGroupPresenter.add(new LongVideoFeedPreloadMetaPresenter());
        qGroupPresenter.add(new LongVideoAutoPlayPresenter());
        qGroupPresenter.add(new LongVideoCleanModeSeekBarPresenter());
        qGroupPresenter.add(new LongVideoFeedSubmitHistoryPresenter());
        qGroupPresenter.add(new AbsLVFeedPresenter() { // from class: X.08F5
            public FeedItemFragmentVM b;
            public final AObjectS144S0100000_4 c = new AObjectS144S0100000_4(this, 186);

            @Override // X.C818150VwQ
            public final void unBindSafe() {
                super.unBindSafe();
                FeedItemFragmentVM feedItemFragmentVM = this.b;
                if (feedItemFragmentVM != null) {
                    feedItemFragmentVM.b.removeObserver(this.c);
                }
            }

            @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
            public final void bind(VideoItemParams videoItemParams) {
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                QContext qContext = getQContext();
                C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                this.b = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
            }

            @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
            public final void observeVM(Fragment fragment) {
                super.observeVM(fragment);
                FeedItemFragmentVM feedItemFragmentVM = this.b;
                if (feedItemFragmentVM != null) {
                    feedItemFragmentVM.b.observe(getQContext().lifecycleOwner(), this.c);
                }
            }
        });
        qGroupPresenter.add(new AbsLVFeedPresenter() { // from class: X.08Ey
            @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
            public final void bind(VideoItemParams videoItemParams) {
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            }

            @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                if (EventBusWrapper.isRegistered(this)) {
                    EventBusWrapper.unregister(this);
                }
            }

            @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
            public final void observeVM(Fragment fragment) {
                super.observeVM(fragment);
                if (!EventBusWrapper.isRegistered(this)) {
                    EventBusWrapper.register(this);
                }
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onScreenChangedEvent(ScreenChangedEvent event) {
                String aid;
                InterfaceC1690590tzC interfaceC1690590tzCFeedMobContext;
                BaseListFragmentPanel baseListFragmentPanel;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                Intrinsics.checkNotNullParameter(event, "event");
                Aweme aweme = this.videoItemParams.getAweme();
                Boolean boolValueOf = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!Intrinsics.areEqual(aid, event.getAwemeId()) || NoDoubleClickUtils.isDoubleClick(getView())) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onScreenChangedEvent: aid = ");
                sb.append(event.getAwemeId());
                sb.append(", isLandscape: ");
                VideoItemParams videoItemParams = this.videoItemParams;
                if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
                    boolValueOf = Boolean.valueOf(C2297908sg.LIZJ(interfaceC1659530tB6));
                }
                sb.append(boolValueOf);
                ALog.i("lv_feed_share_tag", StringBuilderCache.release(sb));
                InterfaceC1659530tB6 interfaceC1659530tB62 = this.videoItemParams.mFeedContext;
                if ((interfaceC1659530tB62 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB62) != null) {
                    baseListFragmentPanel.getBaseVariables();
                }
                InterfaceC1659530tB6 interfaceC1659530tB63 = this.videoItemParams.mFeedContext;
                if (interfaceC1659530tB63 != null && (interfaceC1690590tzCFeedMobContext = interfaceC1659530tB63.feedMobContext()) != null) {
                    interfaceC1690590tzCFeedMobContext.LJIIJJI(this.videoItemParams.getAweme());
                }
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2c8d, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
