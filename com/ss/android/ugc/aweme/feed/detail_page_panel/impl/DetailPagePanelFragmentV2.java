package com.ss.android.ugc.aweme.feed.detail_page_panel.impl;

import X.C098S;
import X.C1059150dYk;
import X.C1070760drT;
import X.C1077180e1p;
import X.C1227550hwM;
import X.C1227560hwN;
import X.C1227770hwi;
import X.C1229190hz0;
import X.C1229240hz5;
import X.C1229290hzA;
import X.C1229320hzD;
import X.C1229360hzH;
import X.C1229410hzM;
import X.C1229440hzP;
import X.C1318760kJT;
import X.C140Z;
import X.C14HE;
import X.C21588519Ua;
import X.C21588619Ub;
import X.C21588719Uc;
import X.C2205661BEb;
import X.C554160Lhb;
import X.C809600Vid;
import X.InterfaceC1009270cGI;
import X.InterfaceC1058130dX6;
import X.InterfaceC1067450dm8;
import X.InterfaceC1079350e5K;
import X.InterfaceC1090940eO1;
import X.InterfaceC1146560fpj;
import X.InterfaceC1659530tB6;
import X.InterfaceC21561519Jq;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedEnableFollowAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedHeightConfigAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelCloseSpeedExperiment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelOpenSpeedExperiment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelRootModule;
import com.ss.android.ugc.aweme.feed.detail_page_panel.reporter.DetailPagePanelReporter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.mensa.config.FeedVideoTitleEventExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.AnimatedConstraintLayout;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS97S0201000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class DetailPagePanelFragmentV2 extends Fragment implements InterfaceC1079350e5K, SceneInterface {
    public static boolean v;
    public static boolean w;
    public static boolean x;
    public AnimatedConstraintLayout c;
    public View d;
    public View e;
    public DetailPagePanelParams f;
    public boolean g;
    public final Lazy h = FeedDescExternalKt.LIZLLL(AFLambdaS324S0000000_26.get$arr$(307));
    public final Lazy j = FeedDescExternalKt.LIZLLL(new ALambdaS857S0100000_26(this, 253));
    public int k = -1;
    public final C21588719Uc l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9840m;
    public int n;
    public final Lazy o;
    public boolean p;
    public C1227550hwM q;
    public boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public DetailPagePanelLayout f9841t;
    public boolean u;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/detail_page_panel/impl/DetailPagePanelFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DetailPagePanelFragmentV2";
    }

    public final DetailPagePanelViewModel AV() {
        return (DetailPagePanelViewModel) this.o.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        v = isShowing();
        w = CV();
    }

    public final int xV() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final boolean CV() {
        DetailPagePanelViewModel detailPagePanelViewModelAV;
        QArchLiveData<Boolean> qArchLiveData;
        if (!isShowing() || (detailPagePanelViewModelAV = AV()) == null || (qArchLiveData = detailPagePanelViewModelAV.o) == null || !Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public final void FV() {
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        DetailPagePanelParams detailPagePanelParams = this.f;
        if (detailPagePanelParams != null) {
            detailPagePanelParams.e = System.currentTimeMillis();
        }
        DetailPagePanelViewModel detailPagePanelViewModelAV = AV();
        if (detailPagePanelViewModelAV != null && (qArchLiveData = detailPagePanelViewModelAV.b) != null) {
            qArchLiveData.setValue(DetailPagePanelLifecycle.SHOW);
        }
        DetailPagePanelTracker.LJ(this.f);
    }

    public final boolean GV() {
        Aweme aweme;
        DetailPagePanelParams detailPagePanelParams = this.f;
        if (detailPagePanelParams != null) {
            aweme = detailPagePanelParams.getAweme();
        } else {
            aweme = null;
        }
        return C098S.LIZIZ(Boolean.valueOf(DetailPagePanelProxy.LJIIJJI(aweme)));
    }

    public final boolean isShowing() {
        AnimatedConstraintLayout animatedConstraintLayout;
        if (!isVisible() || (animatedConstraintLayout = this.c) == null || animatedConstraintLayout.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        super.onPause();
        DetailPagePanelViewModel detailPagePanelViewModelAV = AV();
        if (detailPagePanelViewModelAV != null && (qArchLiveData = detailPagePanelViewModelAV.b) != null) {
            qArchLiveData.setValue(DetailPagePanelLifecycle.PAUSE);
        }
        v = false;
        w = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        super.onResume();
        DetailPagePanelViewModel detailPagePanelViewModelAV = AV();
        if (detailPagePanelViewModelAV != null && (qArchLiveData = detailPagePanelViewModelAV.b) != null) {
            qArchLiveData.setValue(DetailPagePanelLifecycle.RESUME);
        }
    }

    public final int uV() {
        if (this.n <= 0) {
            this.n = C1077180e1p.LIZ(this.f, getActivity());
        }
        return this.n;
    }

    public final DetailPagePanelLayout zV() {
        DetailPagePanelLayout detailPagePanelLayout;
        if (this.f9841t == null) {
            View view = getView();
            if (view instanceof DetailPagePanelLayout) {
                detailPagePanelLayout = (DetailPagePanelLayout) view;
            } else {
                detailPagePanelLayout = null;
            }
            this.f9841t = detailPagePanelLayout;
        }
        return this.f9841t;
    }

    public final int getPanelCollapseHeight() {
        if (!GV()) {
            if (!GV()) {
                AnimatedConstraintLayout animatedConstraintLayout = this.c;
                if (animatedConstraintLayout != null) {
                    return animatedConstraintLayout.getHeight();
                }
                return 0;
            }
            View view = this.e;
            int[] iArr = new int[2];
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
            }
            int i = iArr[1];
            AnimatedConstraintLayout animatedConstraintLayout2 = this.c;
            int[] iArr2 = new int[2];
            if (animatedConstraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(animatedConstraintLayout2, iArr2);
            }
            return i - iArr2[1];
        }
        return wV();
    }

    public final boolean vV() {
        DetailPagePanelLayout.DetailPagePanelState state;
        DetailPagePanelLayout.DetailPagePanelState state2;
        DetailPagePanelLayout detailPagePanelLayoutZV = zV();
        DetailPagePanelLayout.DetailPagePanelState state3 = null;
        if (detailPagePanelLayoutZV != null) {
            state = detailPagePanelLayoutZV.getState();
        } else {
            state = null;
        }
        if (state != DetailPagePanelLayout.DetailPagePanelState.STATE_COLLAPSED) {
            DetailPagePanelLayout detailPagePanelLayoutZV2 = zV();
            if (detailPagePanelLayoutZV2 != null) {
                state2 = detailPagePanelLayoutZV2.getState();
            } else {
                state2 = null;
            }
            if (state2 != DetailPagePanelLayout.DetailPagePanelState.STATE_EXPANDED) {
                DetailPagePanelLayout detailPagePanelLayoutZV3 = zV();
                if (detailPagePanelLayoutZV3 != null) {
                    state3 = detailPagePanelLayoutZV3.getState();
                }
                if (state3 != DetailPagePanelLayout.DetailPagePanelState.STATE_HOLD) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final int wV() {
        Aweme aweme;
        VideoItemParams videoItemParams;
        Lazy lazy = DetailPagePanelC2FeedHeightConfigAB.LIZ;
        DetailPagePanelParams detailPagePanelParams = this.f;
        if (detailPagePanelParams != null && (videoItemParams = detailPagePanelParams.b) != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        Context context = getContext();
        int iUV = uV();
        float fLIZ = DetailPagePanelC2FeedHeightConfigAB.LIZ(aweme);
        if (fLIZ > 0.0f) {
            return (int) Math.min(ScreenUtils.getScreenHeight(context) * fLIZ, iUV);
        }
        return iUV;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        v = false;
        w = false;
        if (C1229320hzD.LIZ) {
            FpsMonitorFactory.Companion.getClass();
            FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("sc_video_click");
            if (fpsMonitorLIZ != null) {
                fpsMonitorLIZ.stop();
            }
            C1229320hzD.LIZ = false;
        }
        C1227560hwN.LIZ();
        C1229190hz0 c1229190hz0 = C1229290hzA.LIZ;
        if (!c1229190hz0.LIZJ) {
            ThreadUtils.LIZ(c1229190hz0.LJ);
            c1229190hz0.LIZ("sc_first_video_show_total", -2);
            c1229190hz0.LIZ("sc_cover_status", -2);
            c1229190hz0.LJ();
        }
        Lazy lazy = DetailPagePanelReporter.LIZ;
        x = false;
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (iPadCommonServiceDelegate.isPad()) {
            iPadCommonServiceDelegate.LJIIJJI((InterfaceC21561519Jq) this.s.getValue());
        }
    }

    public DetailPagePanelFragmentV2() {
        C21588519Ua c21588519Ua = new C21588519Ua(0.0f, 0.0f, PanelType.DETAIL_PAGE);
        C21588719Uc c21588719Uc = c21588519Ua.LIZ;
        c21588719Uc.LJ = true;
        c21588719Uc.LIZLLL = C14HE.LJIJ;
        c21588519Ua.LIZ.LJIIJ = DetailPagePanelOpenSpeedExperiment.LIZ() - 30;
        c21588519Ua.LIZ.LJIIJJI = DetailPagePanelCloseSpeedExperiment.LIZ() - 30;
        c21588519Ua.LIZIZ(C1059150dYk.LIZ(false));
        c21588519Ua.LIZ(C1059150dYk.LIZ(false));
        this.l = c21588519Ua.LIZ;
        this.f9840m = FeedDescExternalKt.LIZLLL(new ALambdaS857S0100000_26(this, 254));
        this.n = -1;
        this.o = FeedDescExternalKt.LIZLLL(new ALambdaS857S0100000_26(this, 255));
        this.p = true;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 252));
    }

    public final void onHidden() throws JSONException {
        String eventType;
        OnShowHeightChangeListener onShowHeightChangeListener;
        Aweme aweme;
        InterfaceC1058130dX6 interfaceC1058130dX6;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        QLiveData<VideoItemParams> qLiveData;
        VideoItemParams value;
        QArchLiveData<Boolean> qArchLiveData2;
        C554160Lhb c554160LhbLIZJ;
        QLiveData<Boolean> qLiveData2;
        C1070760drT.LIZIZ("on panel hidden", true);
        DetailPagePanelParams detailPagePanelParams = this.f;
        if (detailPagePanelParams != null) {
            detailPagePanelParams.isDetailPagePanelShow = false;
            VideoItemParams videoItemParams = detailPagePanelParams.b;
            if (videoItemParams != null) {
                videoItemParams.isDetailPagePanelShow = false;
            }
        }
        String[] strArr = FeedVideoTitleEventExp.LIZ;
        String eventType2 = null;
        if (detailPagePanelParams != null) {
            eventType = detailPagePanelParams.getEventType();
        } else {
            eventType = null;
        }
        if (FeedVideoTitleEventExp.LIZ(eventType) && (c554160LhbLIZJ = C1229410hzM.LIZJ(getActivity())) != null && (qLiveData2 = c554160LhbLIZJ.a) != null) {
            qLiveData2.setValue(Boolean.FALSE);
        }
        this.p = true;
        if (DetailPagePanelC2FeedEnableFollowAB.LIZ()) {
            DetailPagePanelViewModel detailPagePanelViewModelAV = AV();
            if (detailPagePanelViewModelAV != null && (qArchLiveData2 = detailPagePanelViewModelAV.k) != null) {
                qArchLiveData2.setValue(Boolean.FALSE);
            }
            this.u = false;
        }
        DetailPagePanelParams detailPagePanelParams2 = this.f;
        if (detailPagePanelParams2 != null && (interfaceC1659530tB6 = detailPagePanelParams2.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.H0) != null && (value = qLiveData.getValue()) != null) {
            value.isDetailPagePanelShow = false;
        }
        DetailPagePanelViewModel detailPagePanelViewModelAV2 = AV();
        if (detailPagePanelViewModelAV2 != null && (qArchLiveData = detailPagePanelViewModelAV2.b) != null) {
            qArchLiveData.setValue(DetailPagePanelLifecycle.HIDDEN);
        }
        C1229240hz5 c1229240hz5 = (C1229240hz5) this.h.getValue();
        DetailPagePanelParams detailPagePanelParams3 = this.f;
        if (detailPagePanelParams3 != null) {
            c1229240hz5.getClass();
            C1318760kJT c1318760kJT = detailPagePanelParams3.mDataCenter;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(Boolean.FALSE, "dpp_show");
            }
        }
        QUIManager qUIManager = c1229240hz5.LIZ;
        if (qUIManager != null) {
            DetailPagePanelRootModule detailPagePanelRootModule = c1229240hz5.LIZIZ;
            if (detailPagePanelRootModule == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootModule");
                detailPagePanelRootModule = null;
            }
            qUIManager.unbind(detailPagePanelRootModule.getClass());
        }
        if (GeneralVideoScalingSettings.LIZ()) {
            C21588719Uc c21588719Uc = this.l;
            c21588719Uc.LIZ = 0.0f;
            c21588719Uc.LIZIZ = xV();
            DetailPagePanelParams detailPagePanelParams4 = this.f;
            if (detailPagePanelParams4 != null && (interfaceC1058130dX6 = detailPagePanelParams4.i) != null) {
                interfaceC1058130dX6.LIZ(C21588619Ub.LIZ(this.l));
            }
        } else {
            DetailPagePanelParams detailPagePanelParams5 = this.f;
            if (detailPagePanelParams5 != null && (onShowHeightChangeListener = detailPagePanelParams5.h) != null) {
                onShowHeightChangeListener.onShowHeightChange(0.0f, xV());
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            final ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.emg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.07lu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                });
            }
        }
        DetailPagePanelParams detailPagePanelParams6 = this.f;
        if (detailPagePanelParams6 != null) {
            aweme = detailPagePanelParams6.getAweme();
        } else {
            aweme = null;
        }
        DetailPagePanelParams detailPagePanelParams7 = this.f;
        if (detailPagePanelParams7 != null) {
            eventType2 = detailPagePanelParams7.getEventType();
        }
        C1229440hzP.LIZJ(aweme, "video_title_function", eventType2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.h.getValue().getClass();
        x = true;
        C2205661BEb.LIZ.getClass();
        C2205661BEb.LIZIZ = false;
    }

    public final void EV(String str) {
        QArchLiveData<Pair<Float, Float>> qArchLiveData;
        C140Z c140z;
        BaseListFragmentPanel baseListFragmentPanelHV;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData3;
        QArchLiveData<String> qArchLiveData4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on panel hiding ");
        sb.append(str);
        C1070760drT.LIZIZ(StringBuilderCache.release(sb), true);
        DetailPagePanelViewModel detailPagePanelViewModelAV = AV();
        if (detailPagePanelViewModelAV != null && (qArchLiveData4 = detailPagePanelViewModelAV.c) != null) {
            qArchLiveData4.setValue(str);
        }
        DetailPagePanelTracker.LIZJ(str, this.f);
        DetailPagePanelViewModel detailPagePanelViewModelAV2 = AV();
        if (detailPagePanelViewModelAV2 != null && (qArchLiveData3 = detailPagePanelViewModelAV2.b) != null) {
            qArchLiveData3.setValue(DetailPagePanelLifecycle.HIDING);
        }
        DetailPagePanelViewModel detailPagePanelViewModelAV3 = AV();
        if (detailPagePanelViewModelAV3 != null && (qArchLiveData2 = detailPagePanelViewModelAV3.o) != null) {
            qArchLiveData2.setValue(Boolean.FALSE);
        }
        w = false;
        this.u = false;
        DetailPagePanelParams detailPagePanelParams = this.f;
        Aweme aweme = null;
        if (detailPagePanelParams != null && (videoItemParams = detailPagePanelParams.b) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            DetailPagePanelParams detailPagePanelParams2 = this.f;
            if (detailPagePanelParams2 != null) {
                aweme = detailPagePanelParams2.getAweme();
            }
            C1227770hwi.LJI(aweme, feedPlayerContext);
        }
        DetailPagePanelParams detailPagePanelParams3 = this.f;
        if (detailPagePanelParams3 != null && detailPagePanelParams3.D) {
            IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
            FragmentActivity activity = getActivity();
            companion.getClass();
            ActivityResultCaller activityResultCallerLIZ = IMFPageAbility.Companion.LIZ(activity);
            if (activityResultCallerLIZ instanceof InterfaceC1090940eO1) {
                activityResultCallerLIZ = ((InterfaceC1090940eO1) activityResultCallerLIZ).LJJLIL();
            } else if (activityResultCallerLIZ instanceof InterfaceC1146560fpj) {
                activityResultCallerLIZ = ((InterfaceC1146560fpj) activityResultCallerLIZ).LJJLIL();
            } else if (activityResultCallerLIZ instanceof InterfaceC1009270cGI) {
                activityResultCallerLIZ = ((InterfaceC1009270cGI) activityResultCallerLIZ).getFragment();
            }
            if ((activityResultCallerLIZ instanceof C140Z) && (c140z = (C140Z) activityResultCallerLIZ) != null && (baseListFragmentPanelHV = c140z.HV()) != null) {
                baseListFragmentPanelHV.getFeedContext();
                C1227770hwi.LJI(baseListFragmentPanelHV.feedDataContext().getCurrentItem(), baseListFragmentPanelHV.feedPlayerContext());
            }
        }
        DetailPagePanelViewModel detailPagePanelViewModelAV4 = AV();
        if (detailPagePanelViewModelAV4 != null && (qArchLiveData = detailPagePanelViewModelAV4.l) != null) {
            qArchLiveData.setValue(TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(xV())));
        }
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        if (!Intrinsics.areEqual(str, "recommend_page")) {
            return null;
        }
        return new InterfaceC1067450dm8() { // from class: X.0hz3
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params) {
                String eventType;
                Intrinsics.checkNotNullParameter(params, "params");
                DetailPagePanelParams detailPagePanelParams = this.a.f;
                if (detailPagePanelParams != null) {
                    eventType = detailPagePanelParams.getEventType();
                } else {
                    eventType = null;
                }
                params.LIZJ(eventType, "previous_page", false, "default");
            }
        };
    }

    public final void HV(boolean z, boolean z2) {
        String eventType;
        QArchLiveData<Pair<Float, Float>> qArchLiveData;
        C554160Lhb c554160LhbLIZJ;
        QLiveData<Boolean> qLiveData;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData2;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        QLiveData<VideoItemParams> qLiveData2;
        VideoItemParams value;
        DetailPagePanelParams detailPagePanelParams = this.f;
        if (detailPagePanelParams != null) {
            detailPagePanelParams.isDetailPagePanelShow = true;
            VideoItemParams videoItemParams = detailPagePanelParams.b;
            if (videoItemParams != null) {
                videoItemParams.isDetailPagePanelShow = true;
            }
            InterfaceC1659530tB6 interfaceC1659530tB6 = detailPagePanelParams.mFeedContext;
            if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData2 = feedVM.H0) != null && (value = qLiveData2.getValue()) != null) {
                value.isDetailPagePanelShow = true;
            }
        }
        DetailPagePanelViewModel detailPagePanelViewModelAV = AV();
        if (detailPagePanelViewModelAV != null && (qArchLiveData2 = detailPagePanelViewModelAV.b) != null) {
            qArchLiveData2.setValue(DetailPagePanelLifecycle.SHOWING);
        }
        String[] strArr = FeedVideoTitleEventExp.LIZ;
        DetailPagePanelParams detailPagePanelParams2 = this.f;
        if (detailPagePanelParams2 != null) {
            eventType = detailPagePanelParams2.getEventType();
        } else {
            eventType = null;
        }
        if (FeedVideoTitleEventExp.LIZ(eventType) && (c554160LhbLIZJ = C1229410hzM.LIZJ(getActivity())) != null && (qLiveData = c554160LhbLIZJ.a) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        if (!z2) {
            DetailPagePanelLayout detailPagePanelLayoutZV = zV();
            if (detailPagePanelLayoutZV != null) {
                DetailPagePanelLayout.LIZIZ(detailPagePanelLayoutZV, DetailPagePanelLayout.DetailPagePanelState.STATE_COLLAPSED, z, new ALambdaS857S0100000_26(this, 256), new ALambdaS857S0100000_26(this, 257), false, 16);
            }
        } else {
            C809600Vid.LIZIZ(getView(), this.f, new Animator.AnimatorListener() { // from class: X.0hz4
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.FV();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.FV();
                }
            });
        }
        DetailPagePanelViewModel detailPagePanelViewModelAV2 = AV();
        if (detailPagePanelViewModelAV2 != null && (qArchLiveData = detailPagePanelViewModelAV2.l) != null) {
            qArchLiveData.setValue(TuplesKt.to(Float.valueOf(xV()), Float.valueOf(0.0f)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x052d  */
    /* JADX WARN: Type inference failed for: r0v217, types: [X.0hwM] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r23, android.os.Bundle r24) {
        /*
            Method dump skipped, instructions count: 1592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.impl.DetailPagePanelFragmentV2.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null && viewGroup != null) {
            ALambdaS97S0201000_1 aLambdaS97S0201000_1 = new ALambdaS97S0201000_1(activity, viewGroup, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0836, 0);
            C1229360hzH.LIZ = false;
            Nita.INSTANCE.getClass();
            return Nita.LJIIIIZZ(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0836, activity, "detail_page_panel_view", aLambdaS97S0201000_1);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0836, viewGroup, false);
    }

    @Deprecated(message = "不能直接使用，需要调用 triggerPanelHide 保证其在复用场景下，被正确更新")
    public final void BV(String str, boolean z, boolean z2) {
        DetailPagePanelLifecycle value;
        OnShowHeightChangeListener onShowHeightChangeListener;
        InterfaceC1058130dX6 interfaceC1058130dX6;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        DetailPagePanelViewModel detailPagePanelViewModelAV = AV();
        Boolean boolValueOf = null;
        if (detailPagePanelViewModelAV != null && (qArchLiveData = detailPagePanelViewModelAV.b) != null) {
            value = qArchLiveData.getValue();
        } else {
            value = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide by ");
        sb.append(str);
        sb.append(" with anim ");
        sb.append(z);
        sb.append(", cur is ");
        sb.append(value);
        C1070760drT.LIZIZ(StringBuilderCache.release(sb), true);
        if (!z2) {
            DetailPagePanelLifecycle max = DetailPagePanelLifecycle.PAUSE;
            Intrinsics.checkNotNullParameter(max, "max");
            if (value == null || value.ordinal() >= max.ordinal()) {
                return;
            }
        }
        EV(str);
        DetailPagePanelParams detailPagePanelParams = this.f;
        if (detailPagePanelParams != null) {
            boolValueOf = Boolean.valueOf(detailPagePanelParams.f9845m);
        }
        if (!C098S.LIZIZ(boolValueOf) && !Intrinsics.areEqual(str, "click_client_up")) {
            DetailPagePanelLayout detailPagePanelLayoutZV = zV();
            if (detailPagePanelLayoutZV != null) {
                DetailPagePanelLayout.LIZIZ(detailPagePanelLayoutZV, DetailPagePanelLayout.DetailPagePanelState.STATE_HIDDEN, z, null, null, false, 28);
                return;
            }
            return;
        }
        if (GeneralVideoScalingSettings.LIZ()) {
            C21588719Uc c21588719Uc = this.l;
            c21588719Uc.LIZ = 0.0f;
            c21588719Uc.LIZIZ = xV();
            DetailPagePanelParams detailPagePanelParams2 = this.f;
            if (detailPagePanelParams2 != null && (interfaceC1058130dX6 = detailPagePanelParams2.i) != null) {
                interfaceC1058130dX6.LIZ(C21588619Ub.LIZ(this.l));
            }
        } else {
            DetailPagePanelParams detailPagePanelParams3 = this.f;
            if (detailPagePanelParams3 != null && (onShowHeightChangeListener = detailPagePanelParams3.h) != null) {
                onShowHeightChangeListener.onShowHeightChange(0.0f, xV());
            }
        }
        C809600Vid.LIZ(new AnimatorListenerAdapter() { // from class: X.0hwL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                DetailPagePanelLayout detailPagePanelLayoutZV2 = this.a.zV();
                if (detailPagePanelLayoutZV2 != null) {
                    DetailPagePanelLayout.LIZIZ(detailPagePanelLayoutZV2, DetailPagePanelLayout.DetailPagePanelState.STATE_HIDDEN, false, null, null, false, 28);
                }
            }
        }, getView());
    }
}
