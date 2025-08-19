package com.ss.android.ugc.aweme.feed.detail_page_panel;

import X.C1025120cfr;
import X.C1080410e72;
import X.C1227770hwi;
import X.C1229160hyx;
import X.C1229170hyy;
import X.C1229180hyz;
import X.C1229190hz0;
import X.C1229200hz1;
import X.C1229290hzA;
import X.C1229320hzD;
import X.C1229360hzH;
import X.C1229410hzM;
import X.C1229530hzY;
import X.C1320780kMj;
import X.C1700380uEz;
import X.C1981707im;
import X.C21629519e6;
import X.C857510Xdi;
import X.C962120b2F;
import X.InterfaceC1659530tB6;
import X.RunnableC1229310hzC;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelEnablePageAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppEnlargeAuthorArea;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppEnlargeDescArea;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPauseBottomWordExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.SCFpsDropFrameSettings;
import com.ss.android.ugc.aweme.feed.detail_page_panel.impl.DetailPagePanelFragmentV2;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.fragment.DetailPagePausePanelFragment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.preload.DetailPagePanelDataPreloader;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedNitaExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.reporter.DetailPagePanelReporter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.FeedRightMenuEnlargeHelper;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DetailPagePanelProxy {
    public static boolean LIZ;
    public static String LIZIZ = "";

    public static boolean LJI() {
        if (!DetailPagePauseConfig.LIZ() && !DppPauseBottomWordExp.LIZ()) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJJI(Aweme aweme) {
        if (aweme == null || aweme.isAd()) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(String str) {
        if (!ArraysKt___ArraysKt.contains((String[]) DetailPagePanelEnablePageAB.LIZIZ.getValue(), str)) {
            if (Intrinsics.areEqual(str, "homepage_follow") && C1981707im.LIZ) {
                return true;
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJ(Activity activity) {
        if (!(activity instanceof FragmentActivity) || !DetailPagePanelConfig.LIZIZ()) {
            return false;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        if (C1229200hz1.LIZ(fragmentActivity)) {
            return true;
        }
        if (!LJI() || !C1229160hyx.LIZ(fragmentActivity)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJFF(VideoItemParams videoItemParams) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        VideoItemParams videoItemParams2;
        if (videoItemParams == null || !DetailPagePanelConfig.LIZIZ() || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) == null || (videoItemParams2 = currentViewHolderP.getVideoItemParams()) == null || !videoItemParams2.isDetailPagePanelShow) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(FragmentActivity activity) {
        DetailPagePanelFragmentV2 detailPagePanelFragmentV2;
        if (!(activity instanceof FragmentActivity) || !DetailPagePanelConfig.LIZIZ()) {
            return false;
        }
        if (LJI() && C1229160hyx.LIZ(activity)) {
            return true;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1229200hz1.LIZ(activity)) {
            Fragment fragmentFindFragmentByTag = activity.getSupportFragmentManager().findFragmentByTag("DetailPagePanelFragment");
            if ((fragmentFindFragmentByTag instanceof DetailPagePanelFragmentV2) && (detailPagePanelFragmentV2 = (DetailPagePanelFragmentV2) fragmentFindFragmentByTag) != null && detailPagePanelFragmentV2.u) {
                return true;
            }
        }
        if (!C1229200hz1.LIZ(activity) || !DetailPagePanelFragmentV2.w) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJII(Aweme aweme, String str) {
        if (aweme == null || !LIZJ(aweme, str) || PhotosService.LIZIZ.LJIIL(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIZ(Aweme aweme, String str) {
        if (aweme == null || PhotosService.LIZIZ.LJIIL(aweme) || !((Boolean) DppEnlargeAuthorArea.LIZ.getValue()).booleanValue() || !LIZJ(aweme, str)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJ(Aweme aweme, VideoItemParams videoItemParams) {
        String eventType;
        if (aweme == null || PhotosService.LIZIZ.LJIIL(aweme) || !((Boolean) DppEnlargeDescArea.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (LeftHandEnlargeAb.LIZ(videoItemParams) && FeedRightMenuEnlargeHelper.LIZIZ()) {
            return false;
        }
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (!LIZJ(aweme, eventType)) {
            return false;
        }
        return true;
    }

    public static void LIZ(FragmentActivity activity, String closeMethod) {
        QArchLiveData<Aweme> qArchLiveData;
        DetailPagePausePanelFragment detailPagePausePanelFragment;
        DetailPagePanelViewModel detailPagePanelViewModelUV;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        C1229180hyz c1229180hyzLIZ = C1229170hyy.LIZ(activity);
        if (c1229180hyzLIZ != null && (qArchLiveData = c1229180hyzLIZ.c) != null && qArchLiveData.getValue() != null) {
            Fragment fragmentFindFragmentByTag = activity.getSupportFragmentManager().findFragmentByTag("DetailPagePausePanelFragment");
            if ((fragmentFindFragmentByTag instanceof DetailPagePausePanelFragment) && (detailPagePausePanelFragment = (DetailPagePausePanelFragment) fragmentFindFragmentByTag) != null && (detailPagePanelViewModelUV = detailPagePausePanelFragment.uV()) != null && (qArchLiveData2 = detailPagePanelViewModelUV.a) != null) {
                qArchLiveData2.setValue(TuplesKt.to(closeMethod, Boolean.TRUE));
            }
        }
    }

    @JvmStatic
    public static final boolean LIZJ(Aweme aweme, String str) {
        if (aweme == null || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode() || !ComplianceServiceProvider.businessService().isPersonalRecommendOn() || !DetailPagePanelConfig.LIZIZ()) {
            return false;
        }
        if (C1700380uEz.LIZ(aweme) && (TextUtils.equals(str, "playlet") || TextUtils.equals(str, "homepage_hot") || TextUtils.equals(str, "homepage_follow") || TextUtils.equals(str, "playlet_center_page_stream") || TextUtils.equals(str, "homepage_playlet_stream"))) {
            return true;
        }
        if (C1080410e72.LIZ(aweme) && (TextUtils.equals(str, "homepage_follow") || TextUtils.equals(str, "homepage_hot"))) {
            return true;
        }
        if (aweme.isLive() || C21629519e6.LJJJIL(aweme) || ((aweme.isAd() && !CommonAdDataBaseUtils.LJJIZ(aweme)) || aweme.getAwemeType() == 127 || aweme.getAwemeType() == 128 || MusicCardExtKt.LIZIZ(aweme) || !LIZLLL(str))) {
            return false;
        }
        return true;
    }

    public static void LJIIL(FragmentActivity activity, VideoItemParams videoItemParams, String enterMethod, C857510Xdi launchParams) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        if (!videoItemParams.isDetailPagePanelShow && !videoItemParams.isDetailPagePausePanelShow) {
            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
            String value = C2Scene.FEED_RECOMMEND_PAGE.getValue();
            c2VariableStore.getClass();
            C2VariableStore.LJIIIZ(value).LJII = System.currentTimeMillis();
            videoItemParams.isDetailPagePausePanelShow = true;
            VideoItemParams videoItemParamsLIZ = C1227770hwi.LIZ(videoItemParams);
            if (videoItemParamsLIZ != null) {
                videoItemParamsLIZ.isDetailPagePausePanelShow = true;
            }
            DetailPagePausePanelFragment detailPagePausePanelFragment = new DetailPagePausePanelFragment();
            DetailPagePanelParams detailPagePanelParamsLIZ = C1320780kMj.LIZ(detailPagePausePanelFragment, videoItemParams);
            detailPagePanelParamsLIZ.d = enterMethod;
            detailPagePanelParamsLIZ.LLIIZ(launchParams);
            detailPagePausePanelFragment.f = detailPagePanelParamsLIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(activity.findViewById(R.id.content), com.ss.android.ugc.aweme.R.id.ggr);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                try {
                    FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.replace(com.ss.android.ugc.aweme.R.id.ggr, detailPagePausePanelFragment, "DetailPagePausePanelFragment");
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.det4.pau1.fra.DetailPagePausePanelFragment$Companion", "startPanel", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    videoItemParams.isDetailPagePausePanelShow = false;
                    if (videoItemParamsLIZ != null) {
                        videoItemParamsLIZ.isDetailPagePausePanelShow = false;
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final void LJIIIIZZ(final FragmentActivity fragmentActivity, final VideoItemParams videoItemParams, final String str, final C857510Xdi launchParams) {
        String aid;
        String aid2;
        long jLIZJ;
        C1025120cfr c1025120cfr;
        QLiveData<DetailPagePanelFlow> qLiveData;
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        if (fragmentActivity == null || videoItemParams == null) {
            return;
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(fragmentActivity)) {
                iPadMultiScreenDelegate.LIZJ(fragmentActivity, true, null, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy$launch$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        DetailPagePanelProxy.LJIIIIZZ(fragmentActivity, videoItemParams, str, launchParams);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
        }
        if (videoItemParams.isDetailPagePanelShow) {
            return;
        }
        String str2 = LIZIZ;
        Aweme aweme = videoItemParams.getAweme();
        DetailPagePanelFlow value = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        LIZ = Intrinsics.areEqual(str2, aid);
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        LIZIZ = aid2;
        SystemClock.elapsedRealtime();
        C1229190hz0 c1229190hz0 = C1229290hzA.LIZ;
        ((ConcurrentHashMap) c1229190hz0.LIZ).clear();
        ((ConcurrentHashMap) c1229190hz0.LIZIZ).clear();
        c1229190hz0.LIZJ = false;
        c1229190hz0.LIZLLL = false;
        ThreadUtils.LIZ(c1229190hz0.LJ);
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        C1229320hzD.LIZ = true;
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("sc_video_click");
        fpsMonitorCreate.putExtra("video_scene", eventType);
        fpsMonitorCreate.start();
        RunnableC1229310hzC runnableC1229310hzC = C1229320hzD.LIZIZ;
        C962120b2F c962120b2F = (C962120b2F) SCFpsDropFrameSettings.LIZIZ.getValue();
        if (c962120b2F != null) {
            jLIZJ = c962120b2F.LIZJ();
        } else {
            jLIZJ = 5000;
        }
        ThreadUtils.LIZJ(jLIZJ, runnableC1229310hzC);
        c1229190hz0.LIZIZ("sc_first_video_show_total");
        c1229190hz0.LIZIZ("sc_click_to_api");
        c1229190hz0.LIZ("previous_page", videoItemParams.getEventType());
        c1229190hz0.LIZ("enter_method", str);
        c1229190hz0.LIZ("is_double_column", 1);
        if (str == null) {
            str = "";
        }
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String value2 = C2Scene.FEED_RECOMMEND_PAGE.getValue();
        c2VariableStore.getClass();
        C2VariableStore.LJIIIZ(value2).LJII = System.currentTimeMillis();
        videoItemParams.isDetailPagePanelShow = true;
        VideoItemParams videoItemParamsLIZ = C1227770hwi.LIZ(videoItemParams);
        if (videoItemParamsLIZ != null) {
            videoItemParamsLIZ.isDetailPagePanelShow = true;
        }
        C1229360hzH.LIZLLL(fragmentActivity, "pos");
        DetailPagePanelDataPreloader.LIZJ(DetailPagePanelDataPreloader.PreloadSource.ON_LAUNCH, fragmentActivity, videoItemParams);
        DetailPagePanelFragmentV2 detailPagePanelFragmentV2 = new DetailPagePanelFragmentV2();
        DetailPagePanelParams detailPagePanelParamsLIZ = C1320780kMj.LIZ(detailPagePanelFragmentV2, videoItemParams);
        detailPagePanelParamsLIZ.d = str;
        detailPagePanelParamsLIZ.LLIIZ(launchParams);
        if (((Boolean) DPPC2FeedNitaExp.LIZJ.getValue()).booleanValue() && !C1700380uEz.LIZ(detailPagePanelParamsLIZ.getAweme()) && !C1080410e72.LIZ(detailPagePanelParamsLIZ.getAweme()) && (c1025120cfr = detailPagePanelParamsLIZ.feedItemFragment) != null) {
            C1229530hzY c1229530hzYLIZLLL = C1229410hzM.LIZLLL(c1025120cfr);
            if (c1229530hzYLIZLLL != null && (qLiveData = c1229530hzYLIZLLL.l) != null) {
                value = qLiveData.getValue();
            }
            Context context = c1025120cfr.getContext();
            if (context != null && (value == null || ((ArrayList) value.nl1()).isEmpty())) {
                IC2CardService.LIZ.getClass();
                IC2CardService.Companion.LIZ().LJIIJJI(context, "recommend_page", MapsKt__MapsKt.emptyMap());
            }
        }
        detailPagePanelFragmentV2.f = detailPagePanelParamsLIZ;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ViewGroup viewGroup = (ViewGroup) fragmentActivity.findViewById(R.id.content);
        Pair<Integer, Integer> pairLJL = CommentServiceImpl.LLLL().LJL();
        int childCount = viewGroup.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() == pairLJL.getFirst().intValue() || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() == pairLJL.getSecond().intValue())) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.emg) == null) {
            FrameLayout frameLayout = new FrameLayout(fragmentActivity);
            frameLayout.setId(com.ss.android.ugc.aweme.R.id.emg);
            SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.feed.detail_page_panel.impl.DetailPagePanelFragmentV2$Companion.start()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.MarginLayoutParams(-1, -1));
            viewGroup.addView(frameLayout, i);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.emg) == null) {
            videoItemParams.isDetailPagePanelShow = false;
            if (videoItemParamsLIZ != null) {
                videoItemParamsLIZ.isDetailPagePanelShow = false;
            }
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(com.ss.android.ugc.aweme.R.id.emg, detailPagePanelFragmentV2, "DetailPagePanelFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Lazy lazy = DetailPagePanelReporter.LIZ;
        if (!LIZ) {
            ((Map) DetailPagePanelReporter.LIZ.getValue()).clear();
        }
    }
}
