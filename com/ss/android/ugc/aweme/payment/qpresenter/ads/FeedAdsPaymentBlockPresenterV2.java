package com.ss.android.ugc.aweme.payment.qpresenter.ads;

import X.C03O8;
import X.C1135660fY9;
import X.C1655770t52;
import X.C1670160tSF;
import X.C1684710tpi;
import X.C1690100tyP;
import X.C1690790tzW;
import X.C1691350u0Q;
import X.C1691380u0T;
import X.C1693080u3D;
import X.C1697090u9g;
import X.C429001ev;
import X.C778260UYb;
import X.C960800b07;
import X.InterfaceC1685090tqK;
import X.InterpolatorC1218690hi4;
import Y.ACListenerS45S0200000_33;
import Y.AObserverS263S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.format.DateUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.payment.experiment.AdsBlockCardClickAreaExperiment;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.abtest.PlayletIncentiveRoiAb;
import com.ss.android.ugc.pendant.abtest.PlayletIncentiveRoiHotAb;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.PreviewConfig;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedAdsPaymentBlockPresenterV2 extends C1690100tyP {
    public View E;
    public DuxTextView F;
    public boolean G;
    public CePaidEntrance H;
    public EntertainmentButtonInfo I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11531J = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 253));
    public final Lazy K = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 780));
    public Disposable L;

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIZ() {
        super.LJJIZ();
        Disposable disposable = this.L;
        if (disposable != null) {
            disposable.dispose();
        }
        this.L = null;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 779));
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJIL() {
        super.LJJJIL();
        EventBusWrapper.register(this);
        this.G = false;
        this.H = null;
        this.I = null;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 777));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJ() {
        super.LJJJJ();
        Disposable disposable = this.L;
        if (disposable != null) {
            disposable.dispose();
        }
        this.L = null;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 778));
        EventBusWrapper.unregister(this);
    }

    public final CeWatchStatus LJJL() {
        PreviewConfig previewConfigLJIJI = C1693080u3D.LJIJI(this.h);
        if (previewConfigLJIJI != null && previewConfigLJIJI.isPreview) {
            if (this.G) {
                return CeWatchStatus.TRY;
            }
            return CeWatchStatus.TRY_END;
        }
        return CeWatchStatus.NO_TRY;
    }

    public final void LJJLIIIJ() {
        FeedParam feedParamLJJ;
        boolean z;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        Aweme aweme = this.h;
        if (aweme == null) {
            return;
        }
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        CeWatchStatus ceWatchStatusLJJL = LJJL();
        CeButtonStatus ceButtonStatus = CeButtonStatus.EMPHASIZE;
        Aweme aweme2 = this.h;
        if (aweme2 != null && (entertainmentUIConfig = aweme2.entertainmentUiConfig) != null && (list = entertainmentUIConfig.blockCardButtons) != null && list.size() == 2) {
            z = true;
        } else {
            z = false;
        }
        CePaidEntrance cePaidEntrance = this.H;
        if (cePaidEntrance == null) {
            cePaidEntrance = CePaidEntrance.BACKGROUND_IAA;
        }
        Map<String, String> mapLIZIZ = C1691380u0T.LIZ(aweme, feedParamLJJ, CeButtonClickType.CLICK, new C1691350u0Q(ceButtonStatus, ceWatchStatusLJJL, cePaidEntrance, z), "FeedAdsPaymentBlockPresenterV2").LIZIZ();
        InterfaceC1685090tqK interfaceC1685090tqKLJJJZ = LJJJZ();
        if (interfaceC1685090tqKLJJJZ != null) {
            interfaceC1685090tqKLJJJZ.LJJIII(mapLIZIZ, Boolean.TRUE, false, AFLambdaS391S0000000_33.get$arr$(214));
        }
    }

    public final boolean LJJLI() {
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentUIConfig entertainmentUIConfig3;
        List<EntertainmentButtonInfo> list3;
        EntertainmentUIConfig entertainmentUIConfig4;
        List<EntertainmentButtonInfo> list4;
        if (!((Boolean) AdsBlockCardClickAreaExperiment.LIZJ.getValue()).booleanValue() || !Intrinsics.areEqual(this.g.getEventType(), "homepage_hot") || C1693080u3D.LJIILJJIL(this.h)) {
            return false;
        }
        Aweme aweme2 = this.h;
        if (aweme2 != null && (entertainmentUIConfig3 = aweme2.entertainmentUiConfig) != null && (list3 = entertainmentUIConfig3.blockCardButtons) != null && (!list3.isEmpty())) {
            Aweme aweme3 = this.h;
            if (aweme3 != null && (entertainmentUIConfig4 = aweme3.entertainmentUiConfig) != null && (list4 = entertainmentUIConfig4.blockCardButtons) != null) {
                for (EntertainmentButtonInfo entertainmentButtonInfo : list4) {
                    if (entertainmentButtonInfo.type == CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
                        this.H = CePaidEntrance.BACKGROUND_FREE;
                        this.I = entertainmentButtonInfo;
                    } else if (entertainmentButtonInfo.type == CeButtonType.BUTTON_TYPE_AD_CHARGE.getValue() && this.H == null) {
                        this.H = CePaidEntrance.BACKGROUND_IAA;
                        this.I = entertainmentButtonInfo;
                    }
                }
            }
        } else {
            Aweme aweme4 = this.h;
            if (aweme4 != null && (entertainmentUIConfig = aweme4.entertainmentUiConfig) != null && (list = entertainmentUIConfig.guidanceButtons) != null && (!list.isEmpty()) && (aweme = this.h) != null && (entertainmentUIConfig2 = aweme.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.guidanceButtons) != null) {
                for (EntertainmentButtonInfo entertainmentButtonInfo2 : list2) {
                    if (entertainmentButtonInfo2.type == CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue() || entertainmentButtonInfo2.type == CeButtonType.BUTTON_TYPE_GUIDE_WATCH_ALL_BLOCK_BOTTOM.getValue()) {
                        this.H = CePaidEntrance.BACKGROUND_FREE;
                        this.I = entertainmentButtonInfo2;
                    }
                }
            }
        }
        if (this.H == null) {
            return false;
        }
        return true;
    }

    public final void LJJLIIIIJ() {
        FeedParam feedParamLJJ;
        boolean z;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        FeedParam feedParamLJJ2;
        if (!LJJLI()) {
            return;
        }
        CePaidEntrance cePaidEntrance = this.H;
        CePaidEntrance cePaidEntrance2 = CePaidEntrance.BACKGROUND_FREE;
        String string = null;
        if (cePaidEntrance == cePaidEntrance2) {
            Aweme aweme = this.h;
            VideoItemParams videoItemParams = this.g;
            if (videoItemParams != null) {
                feedParamLJJ2 = videoItemParams.LJJ();
            } else {
                feedParamLJJ2 = null;
            }
            C03O8 c03o8LJFF = C1691380u0T.LJFF(aweme, feedParamLJJ2, cePaidEntrance2, "FeedAdsPaymentBlockPresenterV2");
            String str = this.i;
            Map<String, String> mapLIZIZ = c03o8LJFF.LIZIZ();
            Aweme aweme2 = this.h;
            Fragment fragment = getQContext().getUiManager().getFragment();
            if (fragment != null) {
                string = Integer.valueOf(fragment.hashCode()).toString();
            }
            C1690790tzW.LIZIZ(aweme2, str, "ce_iaacontent_innerblock_show_once", string, mapLIZIZ);
            return;
        }
        Aweme aweme3 = this.h;
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null) {
            feedParamLJJ = videoItemParams2.LJJ();
        } else {
            feedParamLJJ = null;
        }
        CeButtonStatus ceButtonStatus = CeButtonStatus.EMPHASIZE;
        CeWatchStatus ceWatchStatusLJJL = LJJL();
        Aweme aweme4 = this.h;
        if (aweme4 != null && (entertainmentUIConfig = aweme4.entertainmentUiConfig) != null && (list = entertainmentUIConfig.blockCardButtons) != null && list.size() == 2) {
            z = true;
        } else {
            z = false;
        }
        CePaidEntrance cePaidEntrance3 = this.H;
        if (cePaidEntrance3 == null) {
            cePaidEntrance3 = CePaidEntrance.BACKGROUND_IAA;
        }
        C03O8 c03o8LIZLLL = C1691380u0T.LIZLLL(aweme3, feedParamLJJ, false, new C1691350u0Q(ceButtonStatus, ceWatchStatusLJJL, cePaidEntrance3, z), "FeedAdsPaymentBlockPresenterV2", null, 32);
        C1697090u9g.LJIILJJIL(this.i, "ce_iaacontent_button_show", c03o8LIZLLL.LIZIZ(), this.h, null);
        String str2 = this.i;
        Map<String, String> mapLIZIZ2 = c03o8LIZLLL.LIZIZ();
        Aweme aweme5 = this.h;
        Fragment fragment2 = getQContext().getFragment();
        if (fragment2 != null) {
            string = Integer.valueOf(fragment2.hashCode()).toString();
        }
        C1690790tzW.LIZIZ(aweme5, str2, "ce_iaacontent_button_show_once", string, mapLIZIZ2);
    }

    @Override // X.C1690100tyP, X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Disposable disposable = this.L;
        if (disposable != null) {
            disposable.dispose();
        }
        this.L = null;
    }

    @Subscribe
    public final void onPlayletIncentiveLoadAdEvent(C1135660fY9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJLIIIJ();
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        super.LJJIJLIJ(fragment);
        if (fragment == null) {
            return;
        }
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).K4.observe(fragment, new AObserverS263S0100000_33(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        View view;
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        DuxTextView duxTextView;
        super.LJJJ(videoItemParams);
        this.G = false;
        View view2 = null;
        this.H = null;
        this.I = null;
        View viewLJJIJIL = getQuery().LJJIJIL();
        if (viewLJJIJIL != null) {
            ViewExtensionsKt.makeGone(viewLJJIJIL);
            view2 = viewLJJIJIL;
        }
        this.E = view2;
        this.F = (DuxTextView) getQuery().LJIIJ(R.id.s6s).LJJIJL();
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (duxTextView = this.F) != null) {
            duxTextView.setText(entertainmentUIConfig.maskText);
        }
        if (LJJLI() && (view = this.E) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS45S0200000_33(view, this, 18));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJLL(boolean z, Aweme aweme, C960800b07 params) {
        QLiveData<Boolean> qLiveData;
        Integer num;
        IVideoPendant iVideoPendantLIZIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        int iIntValue = 1;
        this.G = true;
        View view = this.E;
        if (view == null || ViewExtensionsKt.isVisibile(view)) {
            FeedItemFragmentVM feedItemFragmentVMLJJJJI = LJJJJI();
            if (feedItemFragmentVMLJJJJI != null && (qLiveData = feedItemFragmentVMLJJJJI.U5) != null) {
                qLiveData.postValue(Boolean.FALSE);
            }
            InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
            View view2 = this.E;
            Intrinsics.checkNotNull(view2);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0tza
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ALog.i("FeedAdsPaymentBlockPresenterV2", "隐藏付费阻断UI");
                    View view3 = this.a.E;
                    if (view3 != null) {
                        ViewExtensionsKt.makeGone(view3);
                    }
                }
            });
            animatorSet.start();
        }
        String seriesId = aweme.getSeriesId();
        if (seriesId == null) {
            seriesId = "";
        }
        if (PlayletIncentiveRoiAb.LIZ() || PlayletIncentiveRoiHotAb.LIZ()) {
            HashMap<String, Integer> map = C778260UYb.LIZ;
            if (map.containsKey(seriesId) && (num = map.get(seriesId)) != null && num.intValue() >= 6 && (!DateUtils.isToday(C429001ev.LIZ().getLong("stop_pendant_store_date", 0L)))) {
                C429001ev.LIZ().storeLong("stop_pendant_store_date", System.currentTimeMillis());
                IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
                if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
                    iVideoPendantLIZIZ.stopPendantCount();
                }
                EventBusWrapper.post(new Object() { // from class: X.0fZH
                });
                return;
            }
            if (map.containsKey(seriesId)) {
                Integer num2 = map.get(seriesId);
                if (num2 != null) {
                    iIntValue = 1 + num2.intValue();
                }
                map.put(seriesId, Integer.valueOf(iIntValue));
                return;
            }
            map.put(seriesId, 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJZ(boolean z, Aweme aweme, C1684710tpi params, Boolean bool, Boolean bool2) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        this.G = false;
        View view = this.E;
        if (view == null || !ViewExtensionsKt.isVisibile(view)) {
            FeedItemFragmentVM feedItemFragmentVMLJJJJI = LJJJJI();
            if (feedItemFragmentVMLJJJJI != null && (qLiveData = feedItemFragmentVMLJJJJI.U5) != null) {
                qLiveData.postValue(Boolean.TRUE);
            }
            InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
            View view2 = this.E;
            Intrinsics.checkNotNull(view2);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0tzb
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view3 = this.a.E;
                    if (view3 != null) {
                        ViewExtensionsKt.LJIIIIZZ(view3);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ALog.i("FeedAdsPaymentBlockPresenterV2", "展示付费阻断UI");
                    View view3 = this.a.E;
                    if (view3 != null) {
                        ViewExtensionsKt.LJIIIIZZ(view3);
                    }
                }
            });
            animatorSet.start();
        }
        LJJLIIIIJ();
        QContext qContext = getQContext();
        String mEventType = this.i;
        Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
        C1655770t52.LIZ(qContext, mEventType);
    }
}
