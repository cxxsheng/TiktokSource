package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C094F;
import X.C09AK;
import X.C09C4;
import X.C09EF;
import X.C0O9A;
import X.C1044210dAe;
import X.C1050820dLJ;
import X.C1052170dNU;
import X.C1079290e5E;
import X.C1673290tXI;
import X.C1673300tXJ;
import X.C1694610u5g;
import X.C16EO;
import X.C1972707hK;
import X.C2316008vb;
import X.C2319108w6;
import X.C2373309Bo;
import X.C2376309Cs;
import X.C2376609Cv;
import X.C840703Ac;
import X.InterfaceC1052840dOZ;
import X.InterfaceC1057810dWa;
import X.InterfaceC2376009Cp;
import X.InterfaceC2376409Ct;
import X.InterfaceC2377009Cz;
import X.InterpolatorC836940Wld;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS144S0100000_4;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ImagesPreviewConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.InputAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RichEditorConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.WordCountConfig;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.ImagePageConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.experiment.CommentAdjustPanelBtnHotSpotExp;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.api.LandscapeFeedApi;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePanelPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapePostList;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapePostResponse;
import com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment;
import com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeMixPanelFragment;
import com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeRelatedVideoFragment;
import com.ss.android.ugc.aweme.longervideo.landscape.split.module.SplitFragmentRootModule;
import com.ss.android.ugc.aweme.longervideo.landscape.view.HorizontalSwipeContainer;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class LandscapePanelPresenter extends LandscapeActivityBasePresenter {
    public HorizontalSwipeContainer g;
    public DuxImageView h;
    public View i;
    public final ICastService j;
    public final C094F k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f11097m;
    public Fragment n;
    public int o;
    public final List<LandscapeFeedItem> p;
    public int q;
    public final LandscapePanelPresenter$panelProxy$1 r;
    public final C2373309Bo s;

    /* renamed from: t, reason: collision with root package name */
    public final C2376309Cs f11098t;
    public long u;
    public long v;
    public ValueAnimator w;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.w = null;
    }

    public final void n0() {
        ILandscapeDataSource iLandscapeDataSource = V().j;
        if (iLandscapeDataSource == null) {
            return;
        }
        V().jl1().LJJ(iLandscapeDataSource);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.09Bo] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.09Cs] */
    public LandscapePanelPresenter() {
        ICastService.Companion companion = ICastService.LIZ;
        this.j = companion.getInstance();
        this.k = companion.getInstance().getViewModel();
        this.p = new ArrayList();
        this.q = -1;
        this.r = new LandscapePanelPresenter$panelProxy$1(this);
        this.s = new InterfaceC2376009Cp() { // from class: X.09Bo
            @Override // X.InterfaceC2376009Cp
            public final void LIZ(LandscapeFeedItem feedItem) {
                Intrinsics.checkNotNullParameter(feedItem, "feedItem");
                String aid = null;
                if (C21629519e6.LJJJIL(feedItem.getAweme())) {
                    this.LIZ.k0(feedItem);
                } else if (!this.LIZ.V().C3) {
                    this.LIZ.V().E4 = 2;
                    this.LIZ.V().Ql1(feedItem);
                } else {
                    this.LIZ.V().E4 = 2;
                    int iLJIILLIIL = this.LIZ.V().jl1().LJIILLIIL(feedItem);
                    if (iLJIILLIIL != -1) {
                        this.LIZ.V().Cl1(iLJIILLIIL, null);
                    } else {
                        LandscapeActivityVM landscapeActivityVMV = this.LIZ.V();
                        landscapeActivityVMV.getClass();
                        if (!landscapeActivityVMV.Dl1(feedItem) && !landscapeActivityVMV.El1(feedItem)) {
                            if (landscapeActivityVMV.C3 && ((Boolean) landscapeActivityVMV.M4.getValue()).booleanValue() && !landscapeActivityVMV.cl1(feedItem)) {
                                landscapeActivityVMV.pl1(feedItem, null);
                            } else {
                                LandscapeFeedItem landscapeFeedItem = landscapeActivityVMV.A;
                                if (landscapeFeedItem != null && landscapeFeedItem.getNeedDelete()) {
                                    landscapeActivityVMV.bl1(feedItem);
                                } else {
                                    landscapeActivityVMV.Yk1(feedItem);
                                }
                            }
                        }
                    }
                }
                Aweme aweme = feedItem.getAweme();
                String str = this.LIZ.V().g1;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_more_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logLandscapeMorePageClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
            }
        };
        this.f11098t = new InterfaceC2376009Cp() { // from class: X.09Cs
            /* JADX WARN: Code restructure failed: missing block: B:80:0x0192, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r0) == false) goto L81;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:58:0x011c  */
            @Override // X.InterfaceC2376009Cp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(final com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r9) {
                /*
                    Method dump skipped, instructions count: 581
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2376309Cs.LIZ(com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem):void");
            }
        };
    }

    public final HashMap<String, String> c0() {
        String str;
        HashMap<String, String> map = new HashMap<>();
        C09C4 value = U().H.getValue();
        if (value != null && value.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_fitscreen", str);
        HashMap<String, String> map2 = V().G2;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        LandscapeFeedItem landscapeFeedItem = V().A;
        if (landscapeFeedItem != null && landscapeFeedItem.isFromMediumChannelPage()) {
            map.putAll(MLVideoCommonMobExtentionsKt.LJFF(landscapeFeedItem.getAweme(), "homepage_mediumvideo_detail"));
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        final DuxImageView duxImageView;
        this.g = (HorizontalSwipeContainer) getQuery().find(R.id.o2i).view();
        this.i = getQuery().find(R.id.s73).view();
        this.h = (DuxImageView) getQuery().find(R.id.s1y).view();
        V().V0.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, NitaOptAB.OPEN_ALL), true);
        DuxImageView duxImageView2 = this.h;
        if (duxImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS16S0200000_2(duxImageView2, this, 765));
        }
        if (((Boolean) CommentAdjustPanelBtnHotSpotExp.LIZ.getValue()).booleanValue() && (duxImageView = this.h) != null) {
            TimonTransmit.android_view_View_post(duxImageView, new Runnable() { // from class: X.03i4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    Integer numValueOf;
                    float f = 38;
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - C0G0D.LJI(Integer.valueOf(duxImageView.getWidth()));
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - C0G0D.LJI(Integer.valueOf(duxImageView.getHeight()));
                    ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
                    Integer numValueOf2 = null;
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    DuxImageView duxImageView3 = duxImageView;
                    int i = iRoundToInt / 2;
                    int i2 = iRoundToInt2 / 2;
                    duxImageView3.setPadding(duxImageView3.getPaddingLeft() + i, duxImageView.getPaddingTop() + i2, duxImageView.getPaddingRight() + i, duxImageView.getPaddingBottom() + i2);
                    DuxImageView duxImageView4 = duxImageView;
                    Integer numValueOf3 = Integer.valueOf(duxImageView4.getWidth() + iRoundToInt);
                    Integer numValueOf4 = Integer.valueOf(duxImageView.getHeight() + iRoundToInt2);
                    if (marginLayoutParams != null) {
                        numValueOf = Integer.valueOf(marginLayoutParams.topMargin);
                    } else {
                        numValueOf = null;
                    }
                    Integer numValueOf5 = Integer.valueOf(C0G0D.LJI(numValueOf) - i2);
                    if (marginLayoutParams != null) {
                        numValueOf2 = Integer.valueOf(marginLayoutParams.rightMargin);
                    }
                    C1044620dBJ.LJJJJZI(duxImageView4, numValueOf3, numValueOf4, null, numValueOf5, Integer.valueOf(C0G0D.LJI(numValueOf2) - i), null);
                }
            });
        }
        HorizontalSwipeContainer horizontalSwipeContainer = this.g;
        if (horizontalSwipeContainer != null) {
            horizontalSwipeContainer.setListener(new C0O9A() { // from class: X.09Cq
                @Override // X.C0O9A
                public final void onFling() {
                    this.LIZ.V().ql1(-3);
                }

                @Override // X.C0O9A
                public final void LIZ(float f) {
                    HorizontalSwipeContainer horizontalSwipeContainer2 = this.LIZ.g;
                    if (horizontalSwipeContainer2 != null) {
                        int width = horizontalSwipeContainer2.getWidth();
                        if (f > 0.0f) {
                            if (f > width / 2) {
                                this.LIZ.V().ql1(-3);
                            } else {
                                this.LIZ.V().b1.setValue(Float.valueOf(-1.0f));
                            }
                        }
                    }
                }

                @Override // X.C0O9A
                public final void LJ(float f) {
                    int width;
                    HorizontalSwipeContainer horizontalSwipeContainer2 = this.LIZ.g;
                    if (horizontalSwipeContainer2 != null && (width = horizontalSwipeContainer2.getWidth()) > 0 && f > 0.0f) {
                        float f2 = width;
                        if (f <= f2) {
                            this.LIZ.V().b1.setValue(Float.valueOf(f / f2));
                        }
                    }
                }
            });
        }
        V().V0.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 128), true);
        V().b1.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 129), true);
        V().B.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 130));
        V().f11115O.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 131));
        V().P.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 132));
        U().x.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 133));
        U().i.observe(getQContext().lifecycleOwner(), new C2316008vb(new ALambdaS888S0100000_4(this, 473)), true);
        U().w.observe(getQContext().lifecycleOwner(), new C2316008vb(new ALambdaS888S0100000_4(this, 472)));
    }

    public final void b0(boolean z) {
        float width;
        long j;
        HorizontalSwipeContainer horizontalSwipeContainer = this.g;
        if (horizontalSwipeContainer == null) {
            return;
        }
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.w = null;
        }
        if (z) {
            width = 0.0f;
        } else {
            width = horizontalSwipeContainer.getWidth();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(horizontalSwipeContainer.getTranslationX(), width);
        this.w = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 124));
        }
        ValueAnimator valueAnimator2 = this.w;
        if (valueAnimator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.08yc
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    this.a.V().L0.setValue(Boolean.FALSE);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.V().L0.setValue(Boolean.FALSE);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    this.a.V().L0.setValue(Boolean.TRUE);
                }
            });
        }
        ValueAnimator valueAnimator3 = this.w;
        if (valueAnimator3 != null) {
            valueAnimator3.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        }
        ValueAnimator valueAnimator4 = this.w;
        if (valueAnimator4 != null) {
            if (z) {
                j = 350;
            } else {
                j = 300;
            }
            valueAnimator4.setDuration(j);
        }
        ValueAnimator valueAnimator5 = this.w;
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
    }

    public final void k0(final LandscapeFeedItem landscapeFeedItem) {
        C1079290e5E c1079290e5E = C1079290e5E.LIZIZ;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        Aweme aweme = landscapeFeedItem.getAweme();
        String str = V().g1;
        SlidesDetailParamsProxy.Builder builderLIZ = C1673300tXJ.LIZ(SlidesDetailParams.Companion);
        builderLIZ.setOptMuteBGM(Boolean.FALSE);
        builderLIZ.LJFF(true);
        builderLIZ.LJIIIZ(true);
        builderLIZ.LJI(V().T1);
        builderLIZ.LJIIJ(26);
        C1673290tXI.LIZ(builderLIZ, V().g1);
        c1079290e5E.LIZ(new SlidesStartContext(fragmentActivityActivity, aweme, str, builderLIZ), new IEnterResultHandler(this) { // from class: X.0Y6Q
            public final /* synthetic */ LandscapePanelPresenter LIZIZ;

            @Override // com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler
            public final void onEnterFail() {
                Aweme aweme2 = landscapeFeedItem.getAweme();
                if (aweme2 == null) {
                    return;
                }
                DetailFeedParam detailFeedParam = new DetailFeedParam();
                LandscapePanelPresenter landscapePanelPresenter = this.LIZIZ;
                detailFeedParam.setAid(aweme2.getAid());
                detailFeedParam.setFrom(landscapePanelPresenter.V().p1);
                detailFeedParam.setEnterFrom(landscapePanelPresenter.V().g1);
                detailFeedParam.setPageType(26);
                detailFeedParam.setFromAwemeType(aweme2.getAwemeType());
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(this.LIZIZ.getQContext().activity());
                detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, CollectionsKt__CollectionsJVMKt.listOf(aweme2));
                detailFeedRouterBuildRoute.open();
            }

            {
                this.LIZIZ = this;
            }
        });
    }

    public final Fragment f0(int i) {
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5 = null;
        switch (i) {
            case 1:
                LandscapeFeedItem landscapeFeedItem = V().A;
                if (landscapeFeedItem != null) {
                    aweme = landscapeFeedItem.getAweme();
                } else {
                    aweme = null;
                }
                VideoCommentPageParam videoCommentPageParamD0 = d0("click_comment_icon", aweme);
                LandscapeFeedItem landscapeFeedItem2 = V().A;
                if (landscapeFeedItem2 != null && (aweme3 = landscapeFeedItem2.getAweme()) != null && aweme3.isCopyRightLongVideo()) {
                    Map<String, Object> mobExtra = videoCommentPageParamD0.getMobExtra();
                    ILongVideoPlusService.LIZ.getClass();
                    ILongVideoPlusService iLongVideoPlusServiceLIZ = ILongVideoPlusService.Companion.LIZ();
                    LandscapeFeedItem landscapeFeedItem3 = V().A;
                    if (landscapeFeedItem3 != null) {
                        aweme4 = landscapeFeedItem3.getAweme();
                    } else {
                        aweme4 = null;
                    }
                    mobExtra.putAll(iLongVideoPlusServiceLIZ.LJIJJ(null, aweme4, videoCommentPageParamD0.getEnterFrom()));
                }
                Map<String, Object> mobExtra2 = videoCommentPageParamD0.getMobExtra();
                C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
                LandscapeFeedItem landscapeFeedItem4 = V().A;
                if (landscapeFeedItem4 != null) {
                    aweme2 = landscapeFeedItem4.getAweme();
                } else {
                    aweme2 = null;
                }
                mobExtra2.putAll(c1694610u5g.LJIILL(aweme2));
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LLLIZZ(getQContext().activity(), CommentColorMode.MODE_DARK);
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                LandscapeFeedItem landscapeFeedItem5 = V().A;
                if (landscapeFeedItem5 != null) {
                    aweme5 = landscapeFeedItem5.getAweme();
                }
                Intrinsics.checkNotNull(aweme5);
                return commentServiceLLLL.LJIJJ(videoCommentPageParamD0, aweme5, true);
            case 2:
            case 5:
                LandscapeBaseListDataFragment landscapeBaseListDataFragment = new LandscapeBaseListDataFragment() { // from class: X.09JQ
                    @Override // X.InterfaceC2376409Ct
                    public final String T3() {
                        return "personal_panel";
                    }

                    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/longervideo/landscape/split/fragment/LandscapePersonalPanelFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "LandscapePersonalPanelFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment
                    public final QUIModule vV() {
                        return new SplitFragmentRootModule();
                    }

                    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Ep] */
                    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment
                    public final EzPagingSource<Integer, QModel> wV() {
                        final ?? r1 = new InterfaceC859290Xga((LandscapeActivityVM) this.h.getValue()) { // from class: X.09Ep
                            public final LandscapeActivityVM LIZ;
                            public C2381309Eq LIZIZ;

                            @Override // X.InterfaceC859290Xga
                            public final EzPagingResult<Integer, QModel> LIZIZ() {
                                long j;
                                EzPagingResult<Integer, QModel> ezPagingResultError;
                                Integer num;
                                List<Aweme> list;
                                boolean z;
                                Long lValueOf;
                                List<Aweme> list2;
                                LandscapeFeedItem landscapeFeedItem6 = this.LIZ.A;
                                if (landscapeFeedItem6 == null) {
                                    return EzPagingResult.Companion.error(new IllegalStateException("loadmore: feedItem is null"));
                                }
                                C2381309Eq c2381309Eq = this.LIZIZ;
                                if (c2381309Eq != null) {
                                    j = c2381309Eq.LIZLLL;
                                } else {
                                    j = 0;
                                }
                                LandscapePostResponse landscapePostResponseLIZLLL = LIZLLL(landscapeFeedItem6, j, 0);
                                if (landscapePostResponseLIZLLL != null) {
                                    if (landscapePostResponseLIZLLL.forwardList != null) {
                                        C2381309Eq c2381309Eq2 = this.LIZIZ;
                                        if (c2381309Eq2 != null) {
                                            LandscapePostList landscapePostList = landscapePostResponseLIZLLL.forwardList;
                                            if (landscapePostList != null && landscapePostList.hasMore == 1) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            c2381309Eq2.LIZIZ = z;
                                            if (landscapePostList != null) {
                                                lValueOf = Long.valueOf(landscapePostList.maxCursor);
                                            } else {
                                                lValueOf = null;
                                            }
                                            c2381309Eq2.LIZLLL = C0G0D.LJII(lValueOf);
                                            List<Aweme> list3 = c2381309Eq2.LJ;
                                            LandscapePostList landscapePostList2 = landscapePostResponseLIZLLL.forwardList;
                                            if (landscapePostList2 != null) {
                                                list2 = landscapePostList2.awemeList;
                                            } else {
                                                list2 = null;
                                            }
                                            ((ArrayList) list3).addAll(C0G0D.LIZ(list2));
                                        }
                                        EzPagingResult.Companion companion = EzPagingResult.Companion;
                                        C2381309Eq c2381309Eq3 = this.LIZIZ;
                                        if (c2381309Eq3 != null && c2381309Eq3.LIZIZ) {
                                            num = 1;
                                        } else {
                                            num = null;
                                        }
                                        LandscapePostList landscapePostList3 = landscapePostResponseLIZLLL.forwardList;
                                        if (landscapePostList3 != null) {
                                            list = landscapePostList3.awemeList;
                                        } else {
                                            list = null;
                                        }
                                        ezPagingResultError = companion.success(null, num, LJI(list));
                                    } else {
                                        ezPagingResultError = EzPagingResult.Companion.error(new IllegalStateException("loadmore: forwardList is null"));
                                    }
                                    if (ezPagingResultError != null) {
                                        return ezPagingResultError;
                                    }
                                }
                                return EzPagingResult.Companion.error(new IllegalStateException("loadmore: response error"));
                            }

                            @Override // X.InterfaceC859290Xga
                            public final EzPagingResult<Integer, QModel> LIZJ() {
                                long j;
                                EzPagingResult<Integer, QModel> ezPagingResultError;
                                Integer num;
                                List<Aweme> list;
                                boolean z;
                                Long lValueOf;
                                List<Aweme> list2;
                                LandscapeFeedItem landscapeFeedItem6 = this.LIZ.A;
                                if (landscapeFeedItem6 == null) {
                                    return EzPagingResult.Companion.error(new IllegalStateException("loadlatest: feedItem is null"));
                                }
                                C2381309Eq c2381309Eq = this.LIZIZ;
                                if (c2381309Eq != null) {
                                    j = c2381309Eq.LIZJ;
                                } else {
                                    j = 0;
                                }
                                LandscapePostResponse landscapePostResponseLIZLLL = LIZLLL(landscapeFeedItem6, j, 1);
                                if (landscapePostResponseLIZLLL != null) {
                                    if (landscapePostResponseLIZLLL.reverseList != null) {
                                        C2381309Eq c2381309Eq2 = this.LIZIZ;
                                        if (c2381309Eq2 != null) {
                                            LandscapePostList landscapePostList = landscapePostResponseLIZLLL.reverseList;
                                            if (landscapePostList != null && landscapePostList.hasMore == 1) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            c2381309Eq2.LIZ = z;
                                            if (landscapePostList != null) {
                                                lValueOf = Long.valueOf(landscapePostList.minCursor);
                                            } else {
                                                lValueOf = null;
                                            }
                                            c2381309Eq2.LIZJ = C0G0D.LJII(lValueOf);
                                            List<Aweme> list3 = c2381309Eq2.LJ;
                                            LandscapePostList landscapePostList2 = landscapePostResponseLIZLLL.reverseList;
                                            if (landscapePostList2 != null) {
                                                list2 = landscapePostList2.awemeList;
                                            } else {
                                                list2 = null;
                                            }
                                            ((ArrayList) list3).addAll(0, C0G0D.LIZ(list2));
                                        }
                                        EzPagingResult.Companion companion = EzPagingResult.Companion;
                                        C2381309Eq c2381309Eq3 = this.LIZIZ;
                                        if (c2381309Eq3 != null && c2381309Eq3.LIZ) {
                                            num = 1;
                                        } else {
                                            num = null;
                                        }
                                        LandscapePostList landscapePostList3 = landscapePostResponseLIZLLL.reverseList;
                                        if (landscapePostList3 != null) {
                                            list = landscapePostList3.awemeList;
                                        } else {
                                            list = null;
                                        }
                                        ezPagingResultError = companion.success(num, null, LJI(list));
                                    } else {
                                        ezPagingResultError = EzPagingResult.Companion.error(new IllegalStateException("loadlatest: reverseList is null"));
                                    }
                                    if (ezPagingResultError != null) {
                                        return ezPagingResultError;
                                    }
                                }
                                return EzPagingResult.Companion.error(new IllegalStateException("loadlatest: response error"));
                            }

                            @Override // X.InterfaceC859290Xga
                            public final EzPagingResult LIZ() {
                                Aweme aweme6;
                                String authorUid;
                                String parentAid;
                                Long lValueOf;
                                Integer num;
                                Integer num2;
                                boolean z;
                                boolean z2;
                                long j;
                                List<Aweme> list;
                                List<Aweme> list2;
                                List<Aweme> list3;
                                List<Aweme> list4;
                                List<Aweme> list5;
                                Integer num3;
                                Integer num4;
                                LandscapeFeedItem landscapeFeedItem6 = this.LIZ.A;
                                if (landscapeFeedItem6 == null) {
                                    return EzPagingResult.Companion.error(new IllegalStateException("refresh: feedItem is null"));
                                }
                                CoCreatorStruct coCreatorModel = landscapeFeedItem6.getCoCreatorModel();
                                List<Aweme> list6 = null;
                                if ((coCreatorModel == null || (authorUid = coCreatorModel.uid) == null) && ((aweme6 = landscapeFeedItem6.getAweme()) == null || (authorUid = aweme6.getAuthorUid()) == null)) {
                                    authorUid = "";
                                }
                                if (authorUid.length() == 0) {
                                    return EzPagingResult.Companion.error(new IllegalStateException("refresh: uid is null"));
                                }
                                LandscapeActivityVM landscapeActivityVM = this.LIZ;
                                landscapeActivityVM.getClass();
                                this.LIZIZ = (C2381309Eq) landscapeActivityVM.x4.get((Object) authorUid);
                                Aweme aweme7 = landscapeFeedItem6.getAweme();
                                if (aweme7 != null) {
                                    parentAid = aweme7.getAid();
                                } else {
                                    parentAid = null;
                                }
                                VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(landscapeFeedItem6.getAweme());
                                if (videoHighLightIdsLIZ != null) {
                                    parentAid = videoHighLightIdsLIZ.getParentAid();
                                }
                                C2381309Eq c2381309Eq = this.LIZIZ;
                                if (c2381309Eq != null && (list5 = c2381309Eq.LJ) != null) {
                                    ArrayList arrayList = (ArrayList) list5;
                                    if (!arrayList.isEmpty()) {
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), parentAid)) {
                                                EzPagingResult.Companion companion = EzPagingResult.Companion;
                                                C2381309Eq c2381309Eq2 = this.LIZIZ;
                                                if (c2381309Eq2 != null && c2381309Eq2.LIZ) {
                                                    num3 = 1;
                                                } else {
                                                    num3 = null;
                                                }
                                                C2381309Eq c2381309Eq3 = this.LIZIZ;
                                                if (c2381309Eq3 != null && c2381309Eq3.LIZIZ) {
                                                    num4 = 1;
                                                } else {
                                                    num4 = null;
                                                }
                                                C2381309Eq c2381309Eq4 = this.LIZIZ;
                                                if (c2381309Eq4 != null) {
                                                    list6 = c2381309Eq4.LJ;
                                                }
                                                return companion.success(num3, num4, LJI(list6));
                                            }
                                        }
                                    }
                                }
                                Aweme aweme8 = landscapeFeedItem6.getAweme();
                                if (aweme8 != null) {
                                    lValueOf = Long.valueOf(aweme8.getCreateTime());
                                } else {
                                    lValueOf = null;
                                }
                                long jLJII = C0G0D.LJII(lValueOf);
                                if (videoHighLightIdsLIZ != null) {
                                    jLJII = videoHighLightIdsLIZ.getParentCreateTime();
                                }
                                LandscapePostResponse landscapePostResponseLIZLLL = LIZLLL(landscapeFeedItem6, jLJII * 1000, 2);
                                if (landscapePostResponseLIZLLL != null) {
                                    Aweme aweme9 = landscapeFeedItem6.getAweme();
                                    if (aweme9 != null) {
                                        C2381309Eq c2381309Eq5 = new C2381309Eq();
                                        LandscapePostList landscapePostList = landscapePostResponseLIZLLL.reverseList;
                                        if (landscapePostList != null && landscapePostList.hasMore == 1) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        c2381309Eq5.LIZ = z;
                                        LandscapePostList landscapePostList2 = landscapePostResponseLIZLLL.forwardList;
                                        if (landscapePostList2 != null && landscapePostList2.hasMore == 1) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        c2381309Eq5.LIZIZ = z2;
                                        long j2 = 0;
                                        if (landscapePostList != null) {
                                            j = landscapePostList.minCursor;
                                        } else {
                                            j = 0;
                                        }
                                        c2381309Eq5.LIZJ = j;
                                        if (landscapePostList2 != null) {
                                            j2 = landscapePostList2.maxCursor;
                                        }
                                        c2381309Eq5.LIZLLL = j2;
                                        if (landscapePostList != null && (list3 = landscapePostList.awemeList) != null && !list3.isEmpty()) {
                                            List<Aweme> list7 = c2381309Eq5.LJ;
                                            LandscapePostList landscapePostList3 = landscapePostResponseLIZLLL.reverseList;
                                            if (landscapePostList3 != null) {
                                                list4 = landscapePostList3.awemeList;
                                            } else {
                                                list4 = null;
                                            }
                                            ((ArrayList) list7).addAll(C0G0D.LIZ(list4));
                                        }
                                        ((ArrayList) c2381309Eq5.LJ).add(aweme9);
                                        LandscapePostList landscapePostList4 = landscapePostResponseLIZLLL.forwardList;
                                        if (landscapePostList4 != null && (list = landscapePostList4.awemeList) != null && !list.isEmpty()) {
                                            List<Aweme> list8 = c2381309Eq5.LJ;
                                            LandscapePostList landscapePostList5 = landscapePostResponseLIZLLL.forwardList;
                                            if (landscapePostList5 != null) {
                                                list2 = landscapePostList5.awemeList;
                                            } else {
                                                list2 = null;
                                            }
                                            ((ArrayList) list8).addAll(C0G0D.LIZ(list2));
                                        }
                                        this.LIZIZ = c2381309Eq5;
                                    }
                                    String str = landscapePostResponseLIZLLL.userStatus;
                                    if (str != null) {
                                        if (str.length() > 0 && !AccountProxyService.userService().isMe(authorUid)) {
                                            this.LIZ.Nl1(true);
                                        } else {
                                            this.LIZ.Nl1(false);
                                        }
                                    }
                                    LandscapeActivityVM landscapeActivityVM2 = this.LIZ;
                                    C2381309Eq cache = this.LIZIZ;
                                    Intrinsics.checkNotNull(cache);
                                    landscapeActivityVM2.getClass();
                                    Intrinsics.checkNotNullParameter(cache, "cache");
                                    landscapeActivityVM2.x4.put(authorUid, cache);
                                    EzPagingResult.Companion companion2 = EzPagingResult.Companion;
                                    C2381309Eq c2381309Eq6 = this.LIZIZ;
                                    if (c2381309Eq6 != null && c2381309Eq6.LIZ) {
                                        num = 1;
                                    } else {
                                        num = null;
                                    }
                                    C2381309Eq c2381309Eq7 = this.LIZIZ;
                                    if (c2381309Eq7 != null && c2381309Eq7.LIZIZ) {
                                        num2 = 1;
                                    } else {
                                        num2 = null;
                                    }
                                    C2381309Eq c2381309Eq8 = this.LIZIZ;
                                    if (c2381309Eq8 != null) {
                                        list6 = c2381309Eq8.LJ;
                                    }
                                    return companion2.success(num, num2, LJI(list6));
                                }
                                return EzPagingResult.Companion.error(new IllegalStateException("response error"));
                            }

                            {
                                Intrinsics.checkNotNullParameter(activityVM, "activityVM");
                                this.LIZ = activityVM;
                            }

                            public final List<QModel> LJI(List<? extends Aweme> list) {
                                if (list != null) {
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                    for (Aweme aweme6 : list) {
                                        LandscapeFeedItem landscapeFeedItem6 = new LandscapeFeedItem();
                                        landscapeFeedItem6.setAweme(aweme6);
                                        landscapeFeedItem6.setFromPage(this.LIZ.p1);
                                        landscapeFeedItem6.setAncestorPage(this.LIZ.u1);
                                        arrayList.add(landscapeFeedItem6);
                                    }
                                    return arrayList;
                                }
                                return CollectionsKt__CollectionsKt.emptyList();
                            }

                            public static LandscapePostResponse LJ(SsResponse ssResponse) {
                                String imprId;
                                List<Aweme> list;
                                List<Aweme> list2;
                                List<Aweme> list3;
                                List<Aweme> list4 = null;
                                if (!ssResponse.isSuccessful() || ((LandscapePostResponse) ssResponse.body()).statusCode != 0) {
                                    return null;
                                }
                                LogPbBean logPbBean = ((LandscapePostResponse) ssResponse.body()).logPb;
                                if (logPbBean != null) {
                                    imprId = logPbBean.getImprId();
                                } else {
                                    imprId = null;
                                }
                                C1972707hK.LIZ.LJII(((LandscapePostResponse) ssResponse.body()).logPb, imprId);
                                LandscapePostList landscapePostList = ((LandscapePostResponse) ssResponse.body()).forwardList;
                                if (landscapePostList != null) {
                                    list = landscapePostList.awemeList;
                                } else {
                                    list = null;
                                }
                                if (list != null && !list.isEmpty()) {
                                    LandscapePostList landscapePostList2 = ((LandscapePostResponse) ssResponse.body()).forwardList;
                                    if (landscapePostList2 != null) {
                                        list3 = landscapePostList2.awemeList;
                                    } else {
                                        list3 = null;
                                    }
                                    Intrinsics.checkNotNull(list3);
                                    for (Aweme aweme6 : list3) {
                                        aweme6.setRequestId(imprId);
                                        AwemeService.LJIJI().LLIIIZ(aweme6);
                                    }
                                }
                                LandscapePostList landscapePostList3 = ((LandscapePostResponse) ssResponse.body()).reverseList;
                                if (landscapePostList3 != null && (list2 = landscapePostList3.awemeList) != null && !list2.isEmpty()) {
                                    LandscapePostList landscapePostList4 = ((LandscapePostResponse) ssResponse.body()).reverseList;
                                    if (landscapePostList4 != null) {
                                        list4 = landscapePostList4.awemeList;
                                    }
                                    Intrinsics.checkNotNull(list4);
                                    for (Aweme aweme7 : list4) {
                                        aweme7.setRequestId(imprId);
                                        AwemeService.LJIJI().LLIIIZ(aweme7);
                                    }
                                }
                                return (LandscapePostResponse) ssResponse.body();
                            }

                            public final void LJFF(SsResponse<LandscapePostResponse> ssResponse, long j) {
                                String imprId;
                                Integer numValueOf;
                                List<Aweme> list;
                                List<Aweme> list2;
                                LogPbBean logPbBean;
                                C2380809El c2380809El = new C2380809El();
                                c2380809El.LIZ = "/aweme/v1/landscape/post/";
                                c2380809El.LIZJ = j;
                                LandscapePostResponse landscapePostResponseBody = ssResponse.body();
                                if (landscapePostResponseBody != null && (logPbBean = landscapePostResponseBody.logPb) != null) {
                                    imprId = logPbBean.getImprId();
                                } else {
                                    imprId = null;
                                }
                                c2380809El.LJII = imprId;
                                String enterFrom = this.LIZ.g1;
                                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                                c2380809El.LJIIIIZZ = enterFrom;
                                LandscapePostResponse landscapePostResponseBody2 = ssResponse.body();
                                if (ssResponse.isSuccessful() && landscapePostResponseBody2 != null) {
                                    int i2 = landscapePostResponseBody2.statusCode;
                                    if (i2 == 0) {
                                        LandscapePostList landscapePostList = landscapePostResponseBody2.forwardList;
                                        LandscapePostList landscapePostList2 = landscapePostResponseBody2.reverseList;
                                        ArrayList arrayList = new ArrayList();
                                        if (landscapePostList != null && (list2 = landscapePostList.awemeList) != null) {
                                            arrayList.addAll(list2);
                                        }
                                        if (landscapePostList2 != null && (list = landscapePostList2.awemeList) != null) {
                                            arrayList.addAll(list);
                                        }
                                        if (!arrayList.isEmpty()) {
                                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                            Iterator it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                Aweme aweme6 = (Aweme) it.next();
                                                if (aweme6 != null) {
                                                    numValueOf = Integer.valueOf(aweme6.getAwemeType());
                                                } else {
                                                    numValueOf = null;
                                                }
                                                arrayList2.add(numValueOf);
                                            }
                                            String awemeTypeList = FormatExtensionKtKt.toJSONString(arrayList2);
                                            c2380809El.LIZIZ = true;
                                            Intrinsics.checkNotNullParameter(awemeTypeList, "awemeTypeList");
                                            c2380809El.LJ = awemeTypeList;
                                            c2380809El.LIZLLL = Integer.valueOf(arrayList.size());
                                        } else {
                                            c2380809El.LIZIZ = false;
                                            c2380809El.LJFF = 100001;
                                            c2380809El.LJI = "null_or_empty_list";
                                        }
                                    } else {
                                        c2380809El.LIZIZ = false;
                                        c2380809El.LJFF = Integer.valueOf(i2);
                                        c2380809El.LJI = landscapePostResponseBody2.statusMsg;
                                    }
                                } else {
                                    c2380809El.LIZIZ = false;
                                    c2380809El.LJFF = Integer.valueOf(ssResponse.code());
                                    c2380809El.LJI = ssResponse.message();
                                }
                                c2380809El.LIZ();
                            }

                            public final LandscapePostResponse LIZLLL(LandscapeFeedItem landscapeFeedItem6, long j, int i2) {
                                Aweme aweme6;
                                String secAuthorUid;
                                int i3;
                                String xiguaAuthorUid;
                                LandscapePostResponse landscapePostResponseLJ = null;
                                try {
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    if (landscapeFeedItem6.isFromXiGua()) {
                                        Aweme aweme7 = landscapeFeedItem6.getAweme();
                                        if (aweme7 == null || (xiguaAuthorUid = aweme7.getXiguaAuthorUid()) == null) {
                                            xiguaAuthorUid = "";
                                        }
                                        i3 = 1;
                                        secAuthorUid = "";
                                    } else {
                                        CoCreatorStruct coCreatorModel = landscapeFeedItem6.getCoCreatorModel();
                                        if ((coCreatorModel == null || (secAuthorUid = coCreatorModel.secUid) == null) && ((aweme6 = landscapeFeedItem6.getAweme()) == null || (secAuthorUid = aweme6.getSecAuthorUid()) == null)) {
                                            secAuthorUid = "";
                                        }
                                        i3 = 0;
                                        xiguaAuthorUid = "";
                                    }
                                    LandscapeFeedApi.LIZ.getClass();
                                    SsResponse<LandscapePostResponse> ssResponseExecute = C2381009En.LIZ().getLandscapePostList(secAuthorUid, j, 9, 9, i2, 0, i3, xiguaAuthorUid, "").execute();
                                    if (ssResponseExecute != null) {
                                        try {
                                            LJFF(ssResponseExecute, SystemClock.elapsedRealtime() - jElapsedRealtime);
                                            landscapePostResponseLJ = LJ(ssResponseExecute);
                                            return landscapePostResponseLJ;
                                        } catch (Exception e) {
                                            e = e;
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.spl15.lis.spl47", "gpores1", "java/lang/Exception", ProfileManager.VERSION);
                                            return landscapePostResponseLJ;
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                }
                                return landscapePostResponseLJ;
                            }
                        };
                        return new EzPagingSource<Integer, QModel>(r1) { // from class: X.0XgZ
                            public final InterfaceC859290Xga a;

                            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
                            public final Object getKey() {
                                return EzPagingSource.DefaultImpls.getKey(this);
                            }

                            {
                                Intrinsics.checkNotNullParameter(r1, "operator");
                                this.a = r1;
                            }

                            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
                            public final Object loadLatest(C0XH1<Integer> c0xh1, Continuation<? super EzPagingResult<Integer, QModel>> continuation) {
                                return this.a.LIZJ();
                            }

                            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
                            public final Object loadMore(C0XH1<Integer> c0xh1, Continuation<? super EzPagingResult<Integer, QModel>> continuation) {
                                return this.a.LIZIZ();
                            }

                            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
                            public final Object refresh(C0XH1<Integer> c0xh1, Continuation<? super EzPagingResult<Integer, QModel>> continuation) {
                                return this.a.LIZ();
                            }
                        };
                    }
                };
                C2376309Cs listener = this.f11098t;
                Intrinsics.checkNotNullParameter(listener, "listener");
                landscapeBaseListDataFragment.c = listener;
                return landscapeBaseListDataFragment;
            case 3:
                LandscapeMixPanelFragment landscapeMixPanelFragment = new LandscapeMixPanelFragment();
                C2376309Cs listener2 = this.f11098t;
                Intrinsics.checkNotNullParameter(listener2, "listener");
                landscapeMixPanelFragment.c = listener2;
                landscapeMixPanelFragment.l = new ALambdaS888S0100000_4(this, 471);
                return landscapeMixPanelFragment;
            case 4:
                return new C2319108w6();
            case 6:
                LandscapeRelatedVideoFragment landscapeRelatedVideoFragment = new LandscapeRelatedVideoFragment();
                C2373309Bo listener3 = this.s;
                Intrinsics.checkNotNullParameter(listener3, "listener");
                landscapeRelatedVideoFragment.h = listener3;
                return landscapeRelatedVideoFragment;
            case 7:
                C09AK c09ak = new C09AK();
                LandscapePanelPresenter$panelProxy$1 proxy = this.r;
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                c09ak.c = proxy;
                return c09ak;
            case 8:
                return new C2376609Cv();
            case 9:
                ILongVideoPlusService.LIZ.getClass();
                return ILongVideoPlusService.Companion.LIZ().LJJIIJ(V());
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0(InterfaceC1057810dWa interfaceC1057810dWa, String str) {
        Aweme aweme;
        InterfaceC2377009Cz interfaceC2377009Cz;
        LandscapeFeedItem landscapeFeedItem = V().A;
        Fragment fragment = null;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        VideoCommentPageParam videoCommentPageParamD0 = d0(str, aweme);
        interfaceC1057810dWa.onCommentRootChange(C1050820dLJ.LIZ(aweme));
        interfaceC1057810dWa.onPageParamChange(videoCommentPageParamD0, true);
        if (interfaceC1057810dWa instanceof Fragment) {
            fragment = (Fragment) interfaceC1057810dWa;
        }
        C1044210dAe c1044210dAeLIZ = C840703Ac.LIZ(fragment);
        if (c1044210dAeLIZ != null && (interfaceC2377009Cz = c1044210dAeLIZ.d) != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(c1044210dAeLIZ.c);
            interfaceC2377009Cz.LIZ(linkedHashSet);
        }
    }

    public final boolean e0(LandscapeFeedItem landscapeFeedItem, boolean z) {
        InterfaceC2376409Ct interfaceC2376409Ct;
        List<LandscapeFeedItem> listPw;
        InterfaceC2376409Ct interfaceC2376409Ct2;
        List<LandscapeFeedItem> listPw2;
        int i;
        if (z) {
            ActivityResultCaller activityResultCaller = this.n;
            if ((activityResultCaller instanceof InterfaceC2376409Ct) && (interfaceC2376409Ct2 = (InterfaceC2376409Ct) activityResultCaller) != null && (listPw2 = interfaceC2376409Ct2.pw()) != null) {
                int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends LandscapeFeedItem>) listPw2, V().jl1().getList().get(r1.LJIJ() - 1));
                if (iIndexOf < 0 || (i = iIndexOf + 1) >= listPw2.size()) {
                    return false;
                }
                return Intrinsics.areEqual(listPw2.get(i), landscapeFeedItem);
            }
        } else {
            ActivityResultCaller activityResultCaller2 = this.n;
            if ((activityResultCaller2 instanceof InterfaceC2376409Ct) && (interfaceC2376409Ct = (InterfaceC2376409Ct) activityResultCaller2) != null && (listPw = interfaceC2376409Ct.pw()) != null) {
                int iIndexOf2 = CollectionsKt___CollectionsKt.indexOf((List<? extends LandscapeFeedItem>) listPw, V().jl1().LJIILIIL(0));
                if (iIndexOf2 <= 0) {
                    return false;
                }
                return Intrinsics.areEqual(listPw.get(iIndexOf2 - 1), landscapeFeedItem);
            }
        }
        return true;
    }

    public final void i0(LandscapeFeedItem landscapeFeedItem, Function0<Unit> function0) {
        ILandscapeDataSource iLandscapeDataSource = V().j;
        if (iLandscapeDataSource == null) {
            return;
        }
        if (iLandscapeDataSource.checkItemValid(landscapeFeedItem.getAweme())) {
            if (function0 != null) {
                function0.invoke();
            }
            ((ArrayList) this.p).clear();
            ((ArrayList) this.p).add(landscapeFeedItem);
            return;
        }
        landscapeFeedItem.setNeedDelete(true);
        V().l = landscapeFeedItem;
        int size = this.q + 1;
        if (size > ((ArrayList) this.p).size()) {
            size = ((ArrayList) this.p).size();
        }
        if (size < 0) {
            size = 0;
        }
        ((ArrayList) this.p).add(size, landscapeFeedItem);
        n0();
    }

    public final VideoCommentPageParam d0(String str, Aweme aweme) {
        CommentStruct adCommentStruct;
        String uid;
        if (aweme != null) {
            boolean z = false;
            VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aweme.getAid(), V().g1, 0, CommentListScene.LANDSCAPE);
            String str2 = "";
            videoCommentPageParam.setRequestId(C09EF.LIZ("", 0, aweme, V().g1).optString("request_id"));
            User author = aweme.getAuthor();
            if (author != null && (uid = author.getUid()) != null) {
                str2 = uid;
            }
            videoCommentPageParam.setAuthorUid(str2);
            videoCommentPageParam.setEnterFrom(V().g1);
            videoCommentPageParam.setAwemeType(aweme.getAwemeType());
            videoCommentPageParam.setSource(0);
            videoCommentPageParam.setEnableComment(!aweme.isCmtSwt());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashMap<String, String> map = V().G2;
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            LandscapeFeedItem landscapeFeedItem = V().A;
            if (landscapeFeedItem != null && landscapeFeedItem.isFromMediumChannelPage()) {
                linkedHashMap.putAll(MLVideoCommonMobExtentionsKt.LJFF(landscapeFeedItem.getAweme(), "homepage_mediumvideo_detail"));
            }
            videoCommentPageParam.setExtra(linkedHashMap);
            videoCommentPageParam.setImagePageConfig(new ImagePageConfig(true, false, false, false, new ArrayList(), Integer.valueOf(R.id.o2i)));
            BravoInputConfig bravoInputConfig = new BravoInputConfig(CommentPublishScene.COMMENT_LIST, null, new InputAreaConfig(true, null, -1, null), null, null, null, new WordCountConfig(true, 0, false), new ImagesPreviewConfig(CommentMultiImageCountSetting.LIZ()), null, null, null, null, false, null, new CompatConfig(null, true, null, null, 32));
            bravoInputConfig.setRichEditorConfig(new RichEditorConfig(false, false, false, false, false, true, true, true, true, true, null, new ArrayList(), false));
            videoCommentPageParam.setBravoInputConfig(bravoInputConfig);
            videoCommentPageParam.setPreviousPage(V().u1);
            String str3 = null;
            if (AwemeRawAdExtensions.getAdCommentStruct(aweme) != null && (adCommentStruct = AwemeRawAdExtensions.getAdCommentStruct(aweme)) != null) {
                adCommentStruct.setAid(aweme.getAid());
            } else {
                adCommentStruct = null;
            }
            videoCommentPageParam.setAdCommentStruct(adCommentStruct);
            CommentService.LIZ.getClass();
            videoCommentPageParam.setCommentClose(CommentServiceImpl.LLLL().LLII(aweme));
            if (!CommentServiceImpl.LLLL().LLII(aweme) && !CommentServiceImpl.LLLL().LLILL(aweme)) {
                z = true;
            }
            videoCommentPageParam.setCommentLimited(z);
            videoCommentPageParam.setForceHideKeyboard(true);
            videoCommentPageParam.setEnterMethod(str);
            videoCommentPageParam.setLandscapeStatus(1);
            videoCommentPageParam.setLogPb(C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
            videoCommentPageParam.setFirstVideoInLandscape(V().ul1(aweme.getAid()));
            videoCommentPageParam.setOpenFromType(3);
            videoCommentPageParam.setOrientationMode(1);
            videoCommentPageParam.setCustomColorMode(CommentColorMode.MODE_DARK);
            videoCommentPageParam.setLandscapeSlide(Intrinsics.areEqual(str, "landscape_mode_slide_video"));
            CommentListPanelConfig.Companion.getClass();
            C1052170dNU c1052170dNU = new C1052170dNU();
            c1052170dNU.LJIIJ = true;
            videoCommentPageParam.setCommentListPanelConfig(c1052170dNU.LIZ());
            HashMap<String, String> map2 = V().G2;
            if (map2 != null) {
                str3 = map2.get("search_params");
            }
            videoCommentPageParam.setSearchParams(str3);
            videoCommentPageParam.setCanShowTimeComment(true);
            videoCommentPageParam.setCommentHostAwemePlayerDelegate(new InterfaceC1052840dOZ() { // from class: X.09Cx
                @Override // X.InterfaceC1052840dOZ
                public final void h() {
                }

                @Override // X.InterfaceC1052840dOZ
                public final boolean LLIL() {
                    ISimPlayer.IPlayState playState = this.a.V().LLIIJLIL().getPlayState();
                    if (playState == null || !playState.isPlaying()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC1052840dOZ
                public final void seek(float f) {
                    this.a.V().LLIIJLIL().seek(f);
                }

                @Override // X.InterfaceC1052840dOZ
                public final boolean LLILLIZIL(C1053950dQM c1053950dQM) {
                    ISimPlayer iSimPlayerLLIIJLIL = this.a.V().LLIIJLIL();
                    if (iSimPlayerLLIIJLIL != null) {
                        iSimPlayerLLIIJLIL.resume();
                        return true;
                    }
                    return true;
                }

                @Override // X.InterfaceC1052840dOZ
                public final boolean B(C1053950dQM c1053950dQM) {
                    ISimPlayer.IPlayState playState;
                    ISimPlayer iSimPlayerLLIIJLIL = this.a.V().LLIIJLIL();
                    if (iSimPlayerLLIIJLIL == null || (playState = iSimPlayerLLIIJLIL.getPlayState()) == null || !playState.isPlaying()) {
                        return false;
                    }
                    ISimPlayer iSimPlayerLLIIJLIL2 = this.a.V().LLIIJLIL();
                    if (iSimPlayerLLIIJLIL2 != null) {
                        iSimPlayerLLIIJLIL2.pause();
                    }
                    return true;
                }
            });
            return videoCommentPageParam;
        }
        throw new IllegalArgumentException();
    }
}
