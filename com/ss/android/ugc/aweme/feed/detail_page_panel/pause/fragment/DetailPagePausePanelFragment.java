package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.fragment;

import X.C098S;
import X.C1227770hwi;
import X.C1229170hyy;
import X.C1229180hyz;
import X.C2205661BEb;
import X.C513890Jyq;
import X.InterfaceC1659530tB6;
import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.fragment.DetailPagePausePanelFragment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.DPPPauseRootModule;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class DetailPagePausePanelFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int k = 0;
    public QUIManager c;
    public DPPPauseRootModule d;
    public DetailPagePanelParams f;
    public DetailPagePausePanelLayout h;
    public boolean j;
    public final Lazy e = FeedDescExternalKt.LIZLLL(new ALambdaS857S0100000_26(this, 266));
    public final Lazy g = FeedDescExternalKt.LIZLLL(new ALambdaS857S0100000_26(this, 265));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/detail_page_panel/pause/fragment/DetailPagePausePanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DetailPagePausePanelFragment";
    }

    public final DetailPagePanelViewModel uV() {
        return (DetailPagePanelViewModel) this.e.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        super.onPause();
        DetailPagePanelViewModel detailPagePanelViewModelUV = uV();
        if (detailPagePanelViewModelUV != null && (qArchLiveData = detailPagePanelViewModelUV.b) != null) {
            qArchLiveData.setValue(DetailPagePanelLifecycle.PAUSE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        super.onResume();
        DetailPagePanelViewModel detailPagePanelViewModelUV = uV();
        if (detailPagePanelViewModelUV != null && (qArchLiveData = detailPagePanelViewModelUV.b) != null) {
            qArchLiveData.setValue(DetailPagePanelLifecycle.RESUME);
        }
    }

    public final void vV() {
        VideoItemParams videoItemParamsLIZ;
        DetailPagePanelParams detailPagePanelParams = this.f;
        if (detailPagePanelParams != null) {
            detailPagePanelParams.isDetailPagePanelShow = false;
            VideoItemParams videoItemParams = detailPagePanelParams.b;
            if (videoItemParams != null) {
                videoItemParams.isDetailPagePanelShow = false;
            }
            VideoItemParams videoItemParams2 = detailPagePanelParams.b;
            if (videoItemParams2 != null && (videoItemParamsLIZ = C1227770hwi.LIZ(videoItemParams2)) != null) {
                videoItemParamsLIZ.isDetailPagePanelShow = false;
            }
        }
    }

    public final void xV() {
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        DetailPagePanelParams detailPagePanelParams = this.f;
        if (detailPagePanelParams != null) {
            detailPagePanelParams.e = System.currentTimeMillis();
        }
        DetailPagePanelViewModel detailPagePanelViewModelUV = uV();
        if (detailPagePanelViewModelUV != null && (qArchLiveData = detailPagePanelViewModelUV.b) != null) {
            qArchLiveData.setValue(DetailPagePanelLifecycle.SHOW);
        }
        DetailPagePanelTracker.LJ(this.f);
    }

    public final boolean isExpanded() {
        DetailPagePanelViewModel detailPagePanelViewModelUV;
        QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData;
        DetailPagePausePanelLayout.DetailPagePausePanelState value;
        if (!isVisible() || (detailPagePanelViewModelUV = uV()) == null || (qArchLiveData = detailPagePanelViewModelUV.u) == null || (value = qArchLiveData.getValue()) == null || !value.isAtLeast(DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_EXPANDED)) {
            return false;
        }
        return true;
    }

    public final void wV() {
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        Aweme aweme;
        VideoItemParams videoItemParamsLIZ;
        DetailPagePanelParams detailPagePanelParams = this.f;
        if (detailPagePanelParams != null) {
            detailPagePanelParams.isDetailPagePanelShow = true;
            VideoItemParams videoItemParams2 = detailPagePanelParams.b;
            if (videoItemParams2 != null) {
                videoItemParams2.isDetailPagePanelShow = true;
            }
            VideoItemParams videoItemParams3 = detailPagePanelParams.b;
            if (videoItemParams3 != null && (videoItemParamsLIZ = C1227770hwi.LIZ(videoItemParams3)) != null) {
                videoItemParamsLIZ.isDetailPagePanelShow = true;
            }
        }
        DetailPagePanelParams detailPagePanelParams2 = this.f;
        if (detailPagePanelParams2 != null && (videoItemParams = detailPagePanelParams2.b) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            DetailPagePanelParams detailPagePanelParams3 = this.f;
            if (detailPagePanelParams3 != null) {
                aweme = detailPagePanelParams3.getAweme();
            } else {
                aweme = null;
            }
            C1227770hwi.LJFF(feedPlayerContext, aweme);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C2205661BEb.LIZ.getClass();
        C2205661BEb.LIZIZ = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DetailPagePausePanelLayout detailPagePausePanelLayout;
        QArchLiveData<Aweme> qArchLiveData;
        QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData2;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData3;
        QArchLiveData<Boolean> qArchLiveData4;
        QArchLiveData<Unit> qArchLiveData5;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData6;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Aweme aweme = null;
        if (view instanceof DetailPagePausePanelLayout) {
            detailPagePausePanelLayout = (DetailPagePausePanelLayout) view;
        } else {
            detailPagePausePanelLayout = null;
        }
        this.h = detailPagePausePanelLayout;
        DetailPagePanelViewModel detailPagePanelViewModelUV = uV();
        if (detailPagePanelViewModelUV != null && (qArchLiveData6 = detailPagePanelViewModelUV.a) != null) {
            qArchLiveData6.observe(getViewLifecycleOwner(), new C513890Jyq(new ALambdaS910S0100000_26(this, 129)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelUV2 = uV();
        if (detailPagePanelViewModelUV2 != null && (qArchLiveData5 = detailPagePanelViewModelUV2.s) != null) {
            qArchLiveData5.observe(getViewLifecycleOwner(), new C513890Jyq(new ALambdaS910S0100000_26(this, 130)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelUV3 = uV();
        if (detailPagePanelViewModelUV3 != null && (qArchLiveData4 = detailPagePanelViewModelUV3.f) != null) {
            qArchLiveData4.observe(getViewLifecycleOwner(), new C513890Jyq(new ALambdaS910S0100000_26(this, 131)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelUV4 = uV();
        if (detailPagePanelViewModelUV4 != null && (qArchLiveData3 = detailPagePanelViewModelUV4.g) != null) {
            qArchLiveData3.observe(getViewLifecycleOwner(), new C513890Jyq(new ALambdaS910S0100000_26(this, 132)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelUV5 = uV();
        if (detailPagePanelViewModelUV5 != null && (qArchLiveData2 = detailPagePanelViewModelUV5.u) != null) {
            qArchLiveData2.observe(getViewLifecycleOwner(), new C513890Jyq(new ALambdaS910S0100000_26(this, 133)));
        }
        DetailPagePanelParams detailPagePanelParams = this.f;
        if (detailPagePanelParams != null && detailPagePanelParams.f9845m) {
            wV();
        }
        DPPPauseRootModule dPPPauseRootModule = new DPPPauseRootModule(view, this.f);
        QUIManager qUIManager = new QUIManager();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(dPPPauseRootModule, context);
        qUIManager.bind(DPPPauseRootModule.class, this.f);
        this.c = qUIManager;
        this.d = dPPPauseRootModule;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hyw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QArchLiveData<DetailPagePanelLifecycle> qArchLiveData7;
                final DetailPagePausePanelFragment detailPagePausePanelFragment = this.a;
                DetailPagePanelViewModel detailPagePanelViewModelUV6 = detailPagePausePanelFragment.uV();
                if (detailPagePanelViewModelUV6 != null && (qArchLiveData7 = detailPagePanelViewModelUV6.b) != null) {
                    qArchLiveData7.setValue(DetailPagePanelLifecycle.SHOWING);
                }
                DetailPagePanelParams detailPagePanelParams2 = detailPagePausePanelFragment.f;
                if (detailPagePanelParams2 != null && detailPagePanelParams2.f9845m) {
                    C809600Vid.LIZIZ(detailPagePausePanelFragment.getView(), detailPagePausePanelFragment.f, new Animator.AnimatorListener() { // from class: X.0hyv
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData8;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            DetailPagePanelViewModel detailPagePanelViewModelUV7 = detailPagePausePanelFragment.uV();
                            if (detailPagePanelViewModelUV7 != null && (qArchLiveData8 = detailPagePanelViewModelUV7.u) != null) {
                                qArchLiveData8.setValue(DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_FULLSCREEN);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData8;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            DetailPagePanelViewModel detailPagePanelViewModelUV7 = detailPagePausePanelFragment.uV();
                            if (detailPagePanelViewModelUV7 != null && (qArchLiveData8 = detailPagePanelViewModelUV7.u) != null) {
                                qArchLiveData8.setValue(DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_FULLSCREEN);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData8;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View view2 = detailPagePausePanelFragment.getView();
                            if (view2 != null) {
                                view2.setAlpha(1.0f);
                            }
                            DetailPagePanelViewModel detailPagePanelViewModelUV7 = detailPagePausePanelFragment.uV();
                            if (detailPagePanelViewModelUV7 != null && (qArchLiveData8 = detailPagePanelViewModelUV7.u) != null) {
                                qArchLiveData8.setValue(DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_SETTLING);
                            }
                        }
                    });
                    return;
                }
                DetailPagePausePanelLayout detailPagePausePanelLayout2 = detailPagePausePanelFragment.h;
                if (detailPagePausePanelLayout2 == null) {
                    return;
                }
                DetailPagePausePanelLayout.LIZIZ(detailPagePausePanelLayout2, DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_COLLAPSED, true, new ALambdaS857S0100000_26(detailPagePausePanelFragment, 267), new ALambdaS857S0100000_26(detailPagePausePanelFragment, 268), null, 16);
            }
        });
        C1229180hyz c1229180hyzLIZIZ = C1229170hyy.LIZIZ(this);
        if (c1229180hyzLIZIZ != null && (qArchLiveData = c1229180hyzLIZIZ.c) != null) {
            DetailPagePanelParams detailPagePanelParams2 = this.f;
            if (detailPagePanelParams2 != null) {
                aweme = detailPagePanelParams2.getAweme();
            }
            qArchLiveData.setValue(aweme);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        Boolean boolValueOf = null;
        if (activity == null) {
            return null;
        }
        DetailPagePanelParams detailPagePanelParams = this.f;
        if (detailPagePanelParams != null && detailPagePanelParams.f9845m) {
            i = R.layout.__res_0x7f0d0837;
        } else {
            i = R.layout.__res_0x7f0d0832;
        }
        if (detailPagePanelParams != null) {
            boolValueOf = Boolean.valueOf(detailPagePanelParams.LLIIIL());
        }
        if (C098S.LIZIZ(boolValueOf)) {
            Context context = inflater.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ThemeHelperKt.LIZIZ(context)), i, viewGroup, false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
