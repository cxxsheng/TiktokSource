package com.ss.android.ugc.aweme.pinch.common;

import X.C1072620duT;
import X.C1401720mTH;
import X.C1658270t94;
import X.C1658310t98;
import X.C1658370t9E;
import X.C1658470t9O;
import X.C1658500t9R;
import X.C1658820t9x;
import X.C1658870tA2;
import X.C1669410tR2;
import X.C1680320tid;
import X.C2049707tk;
import X.C21629519e6;
import X.C2319041FjH;
import X.C791502wI;
import X.InterfaceC1401730mTI;
import X.InterfaceC1657760t8F;
import X.InterfaceC1658360t9D;
import X.InterfaceC1668120tOx;
import X.InterfaceC1668180tP3;
import X.InterfaceC1669460tR7;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.INitaView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPIPService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.VideoPinchConfig;
import com.ss.android.ugc.aweme.feed.api.FeedC2RecommendService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pinch.FamiliarPIPServiceImpl;
import com.ss.android.ugc.aweme.pinch.experiment.PinchEnableSlideExp;
import com.ss.android.ugc.aweme.pinch.independency.quick.module.PinchModeWhiteListModule;
import com.ss.android.ugc.aweme.pinch.independency.ui.PinchDetailActivity;
import com.ss.android.ugc.aweme.pinch.quick.module.FeedPinchRootModule;
import com.ss.android.ugc.aweme.pinch.quick.module.PinchPagePausedImageModule;
import com.ss.android.ugc.aweme.pinch.quick.presenter.FeedPinchPresenterV2;
import com.ss.android.ugc.aweme.pinch.quick.presenter.ShrinkPinchPresenter;
import com.ss.android.ugc.aweme.pinch.quick.presenter.StoryProgressCleanModePresenter;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SingleCreationIgnoreTag
/* loaded from: classes28.dex */
public final class FeedPinchServiceImpl implements IFeedPinchService {
    public static volatile FeedPinchServiceImpl LIZ;

    public static FeedPinchServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FeedPinchServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedPinchServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final boolean getPinchBgSwitch() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final InterfaceC1668180tP3 getMobPinchBgHelper() {
        return C1658470t9O.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final IPIPService getPIPService() {
        return FamiliarPIPServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final IPinchService getPinchService() {
        return new IPinchService() { // from class: X.0t9H
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchService
            public final boolean canPinchSlideAndMoveToNext() {
                return PinchEnableSlideExp.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchService
            public final boolean isAnyViewInStableView() {
                if (C1658430t9K.LIZ > 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchService
            public final boolean isPinchDependentPage(FragmentActivity fragmentActivity) {
                return fragmentActivity instanceof PinchDetailActivity;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchService
            public final boolean isPhotoPinchViewEnable(Aweme aweme) {
                return C1658430t9K.LIZIZ(aweme);
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchService
            public final void setPinchStartTime(long j) {
                C1658820t9x.LIZ = j;
                C1658820t9x.LIZJ = System.currentTimeMillis();
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPinchService
            public final boolean isPinchingOrStableView(FragmentActivity fragmentActivity, String str) {
                IPinchViewModel iPinchViewModelLIZ = C1072620duT.LIZ(fragmentActivity, str);
                if (iPinchViewModelLIZ != null) {
                    if (iPinchViewModelLIZ.XA0() || iPinchViewModelLIZ.Eg1()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final InterfaceC1669460tR7 getSpeedService() {
        return C1669410tR2.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final boolean isPinchDetailInterceptResumePlay() {
        return C1658870tA2.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final boolean isSlidesLoopingBeforePinchPage() {
        return C1658870tA2.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final InterfaceC1668120tOx getPinchBgPlayNotificationController() {
        return new InterfaceC1668120tOx() { // from class: X.0t9Q
            @Override // X.InterfaceC1668120tOx
            public final void LIZ() {
                BinderC1668260tPB binderC1668260tPB = C1664560tJD.LIZ.LJ;
                if (binderC1668260tPB != null) {
                    binderC1668260tPB.LIZIZ(false);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final InterfaceC1657760t8F<C1658310t98> getVideoPinchUtil() {
        return new VideoPinchUtil();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final boolean isVideoPinchExperimentOn() {
        return C791502wI.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final Map<String, FluxComponentId> getPinchModeWhiteListModule() {
        Lazy lazy = PinchModeWhiteListModule.LIZ;
        return (HashMap) PinchModeWhiteListModule.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final int getPinchPlayStepSettings() {
        return SettingsManager.getInstance().getIntValue("pinch_view_playback_skip_interval", 15);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final void setPinchInterceptResumePlay(boolean z) {
        C1658870tA2.LJIIJ = false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final void setSlidesLoopingBeforePinchPage(boolean z) {
        C1658870tA2.LJIIIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final String getPinchContentType(Aweme aweme) {
        return C1658820t9x.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final QUIModule getPinchPagePausedImageModule(int i) {
        return new PinchPagePausedImageModule(i);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final QPresenter getStoryProgressCleanModePresenter(View view) {
        return new StoryProgressCleanModePresenter(view);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final QGroupPresenter getVideoPinchPresenter(final View view) {
        return new QGroupPresenter(view) { // from class: X.0t9M
            public final View a;

            {
                this.a = view;
                add(new FeedPinchPresenterV2(view));
                if (FeedC2RecommendService.INSTANCE.pinchToC2FeedEnable()) {
                    add(new ShrinkPinchPresenter());
                }
                add(new C1363830lUA(view));
                add(new C1655210t48(view));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final boolean showStoryProgressStyleInPinchView(Aweme aweme) {
        return C2049707tk.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final QUIModule getFeedPinchRootModule(View view) {
        if (view != null) {
            return new FeedPinchRootModule(view);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final C1658310t98 getVideoPinchParam(VideoPinchConfig videoPinchConfig) {
        Intrinsics.checkNotNullParameter(videoPinchConfig, "videoPinchConfig");
        return C1658500t9R.LIZ(videoPinchConfig);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final InterfaceC1658360t9D getPinchItemViewModel(Fragment fragment) {
        if (fragment != null && fragment.getActivity() != null) {
            return (C1658370t9E) ViewModelProviders.of(fragment).get(C1658370t9E.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final InterfaceC1401730mTI getPinchPageViewModel(FragmentActivity fragmentActivity) {
        C1401720mTH.e.getClass();
        if (fragmentActivity != null) {
            return (C1401720mTH) ViewModelProviders.of(fragmentActivity).get(C1401720mTH.class);
        }
        CrashlyticsWrapper.logException(new IllegalStateException("ViewModel Activity Null"));
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    @Deprecated(message = "Use getVideoPinchUtil(VideoPinchConfig) instead")
    public final InterfaceC1657760t8F<C1658310t98> getVideoPinchUtil(C1658310t98 pinchModel) {
        Intrinsics.checkNotNullParameter(pinchModel, "pinchModel");
        View viewInvoke = null;
        if (!(pinchModel instanceof C1658270t94)) {
            return null;
        }
        VideoPinchUtil videoPinchUtil = new VideoPinchUtil();
        C1658270t94 c1658270t94 = (C1658270t94) pinchModel;
        videoPinchUtil.LJIIZILJ(c1658270t94);
        Function0<? extends View> function0 = c1658270t94.LJIIIIZZ;
        if (function0 != null) {
            viewInvoke = function0.invoke();
        }
        videoPinchUtil.LJJIJIIJIL(viewInvoke);
        return videoPinchUtil;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final InterfaceC1657760t8F<C1658310t98> getVideoPinchUtil(VideoPinchConfig config) {
        View viewInvoke;
        Intrinsics.checkNotNullParameter(config, "config");
        VideoPinchUtil videoPinchUtil = new VideoPinchUtil();
        videoPinchUtil.LJIIZILJ(C1658500t9R.LIZ(config));
        Function0<View> originView = config.getOriginView();
        if (originView != null) {
            viewInvoke = originView.invoke();
        } else {
            viewInvoke = null;
        }
        videoPinchUtil.LJJIJIIJIL(viewInvoke);
        return videoPinchUtil;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final boolean isUnderPinchDependentActivity(Activity activity, String str) {
        return activity instanceof PinchDetailActivity;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final IPinchViewModel getPinchViewModel(FragmentActivity fragmentActivity, String str) {
        return C1072620duT.LIZ(fragmentActivity, str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final boolean isPinchBgPlayMode(FragmentActivity fragmentActivity, String str) {
        IPinchViewModel pinchViewModel = getPinchViewModel(fragmentActivity, str);
        if (pinchViewModel != null && pinchViewModel.HU0()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final View getPreloadView(Activity activity, int i) {
        if (activity == null) {
            return null;
        }
        INitaView nitaView = Nita.INSTANCE.getNitaView("feed_item_tag");
        nitaView.getClass();
        return C1680320tid.LIZ(nitaView, i, activity, true);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final boolean isPinchStablePage(Context context, String str) {
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        if (context != null) {
            fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        } else {
            fragmentActivityTryAsFragmentActivity = null;
        }
        IPinchViewModel pinchViewModel = getPinchViewModel(fragmentActivityTryAsFragmentActivity, str);
        if ((context instanceof PinchDetailActivity) || (pinchViewModel != null && pinchViewModel.Zj())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final boolean isPinchStableView(Context context, String str) {
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        if (context != null) {
            fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        } else {
            fragmentActivityTryAsFragmentActivity = null;
        }
        IPinchViewModel pinchViewModel = getPinchViewModel(fragmentActivityTryAsFragmentActivity, str);
        if (pinchViewModel != null && pinchViewModel.Eg1()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final int isFromPinchStableView(Context context, String str, Aweme aweme) {
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        String aid;
        Aweme awemeBB;
        String aid2 = null;
        if (context != null) {
            fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        } else {
            fragmentActivityTryAsFragmentActivity = null;
        }
        IPinchViewModel pinchViewModel = getPinchViewModel(fragmentActivityTryAsFragmentActivity, str);
        if (pinchViewModel != null && (awemeBB = pinchViewModel.bB()) != null) {
            aid = awemeBB.getAid();
        } else {
            aid = null;
        }
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        if (!Intrinsics.areEqual(aid, aid2) || pinchViewModel == null || !pinchViewModel.Eg1()) {
            return 0;
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final boolean isInLeftSlideArea(Context context, float f, float f2) {
        if (context != null) {
            int screenWidth = ScreenUtils.getScreenWidth(context);
            int screenHeight = ScreenUtils.getScreenHeight(context) - ScreenUtils.getNavigationBarHeight(context);
            float fDip2Px = screenWidth - UIUtils.dip2Px(60.0f);
            float fDip2Px2 = screenHeight - UIUtils.dip2Px(58.0f);
            if (fDip2Px > 0.0f && fDip2Px2 > 0.0f && f > fDip2Px && fDip2Px2 > f2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public final boolean supportHighPriorityToProfile(Context context, String str, Aweme aweme, Aweme aweme2) {
        if (!SettingsManager.getInstance().getBooleanValue("support_high_priority_to_profile", true) || C1669410tR2.LIZIZ.LIZ() || FeedPinchService.INSTANCE.isPinchStableView(context, str)) {
            return false;
        }
        if (C21629519e6.LJJJIL(aweme2) || FamiliarFeedService.INSTANCE.isMixWrappedAweme(aweme)) {
            return true;
        }
        if (C2319041FjH.LIZIZ.LJIIJ() && C21629519e6.LJIJI(aweme)) {
            return true;
        }
        return false;
    }
}
