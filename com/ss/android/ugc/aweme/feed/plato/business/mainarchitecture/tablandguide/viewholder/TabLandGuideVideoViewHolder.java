package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder;

import O.O;
import X.AnonymousClass1018;
import X.AnonymousClass1019;
import X.C085A;
import X.C09IS;
import X.C09IT;
import X.C1027820ckD;
import X.C13HX;
import X.C13IA;
import X.C13IG;
import X.C19518411Hv;
import X.C1D5G;
import X.C20035813Kv;
import X.C20186613rx;
import X.C20191113sg;
import X.C20191713sm;
import X.C2209211BRs;
import X.C2227308hI;
import X.C502650Jgi;
import X.C502660Jgj;
import X.C905303Yy;
import X.InterfaceC1668770tQ0;
import X.InterfaceC20190913se;
import X.InterfaceC20191313si;
import Y.ACListenerS32S0200000_19;
import Y.AObjectS162S0100000_24;
import Y.ATListenerS645S0100000_40;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideDirection;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideMobEvent;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStyleType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.ability.TabLandGuideTriggerEventConsumer;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuide;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService;
import com.ss.android.ugc.aweme.homepage.landing.listen.HomePageTabsOnSelectDelegte;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;

@Deprecated(message = "建议使用 TabLandGuideModule 代替，同时注意打开 FeedTabLandModuleExp 开关")
/* loaded from: classes36.dex */
public final class TabLandGuideVideoViewHolder extends VideoViewHolder implements InterfaceC20191313si {
    public static final /* synthetic */ int P4 = 0;
    public final AObjectS162S0100000_24 A4;
    public C1027820ckD B4;
    public Integer C4;
    public Integer D4;
    public Integer E4;
    public final AtomicBoolean F4;
    public TabLandGuideDirection G4;
    public TabLandGuideTriggerEventConsumer H4;
    public boolean I4;
    public boolean J4;
    public IHomePageTabsChangeService K4;
    public float L4;
    public final CoroutineScope M4;
    public final CoroutineScope N4;
    public final C20186613rx O4;
    public final VideoViewHolderProducerParams k4;
    public final TabLandGuideType l4;
    public final C20035813Kv m4;
    public TabLandGuideTriggerEventType n4;
    public final ViewGroup o4;
    public final View p4;
    public final PenetrateTouchRelativeLayout q4;
    public final DuxTextView r4;
    public final View s4;
    public final DuxImageView t4;
    public final DuxTextView u4;
    public final DuxImageView v4;
    public String w4;
    public final Lazy x4;
    public final Lazy y4;
    public final Lazy z4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 35;
    }

    @Override // X.InterfaceC20191313si
    public final String b21() {
        return this.w4;
    }

    @Override // X.InterfaceC20191313si
    public final TabLandGuideType iy0() {
        return this.l4;
    }

    @Override // X.InterfaceC20191313si
    public final String getAwemeId() {
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    @Override // X.InterfaceC20191313si
    public final String Is0() {
        Aweme aweme;
        VideoItemParams videoItemParams = getVideoItemParams();
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            return aweme.getAuthorUid();
        }
        return null;
    }

    public final void LJLL() {
        Aweme aweme;
        Integer num = this.C4;
        String str = this.w4;
        VideoItemParams videoItemParams = getVideoItemParams();
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        C13HX.LIZIZ(aweme, num, str, "TabLandGuideVideoViewHolder");
    }

    public final TabLandGuideDirection LJLJI() {
        String strLIZJ;
        String str = "unknow";
        try {
            try {
                FragmentActivity fragmentActivityRequireActivity = this.M.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                strLIZJ = C2209211BRs.LIZ(fragmentActivityRequireActivity).d.LIZJ("HOME");
                if (strLIZJ == null) {
                    strLIZJ = "unknow";
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.vie.tab26", "cal3tabdir5", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(O.C("Try exception occur ", e.getMessage()));
                strLIZJ = "unknow";
            }
            String str2 = this.w4;
            if (str2 != null) {
                str = str2;
            }
            FragmentActivity activity = this.M.getActivity();
            Intrinsics.checkNotNull(activity);
            return C20191113sg.LIZJ(activity, str, strLIZJ);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.vie.tab26", "cal3tabdir5", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("Try exception occur ", e2.getMessage()));
            ALog.e("TabLandGuideVideoViewHolder", "tab direction get exception occur");
            return TabLandGuideDirection.UnKnow;
        }
    }

    public final String LJLJLJ() {
        String str;
        C1027820ckD c1027820ckD = this.B4;
        Aweme aweme = null;
        if (c1027820ckD == null) {
            return null;
        }
        String str2 = c1027820ckD.LJFF;
        if (str2 != null && str2.length() != 0 && (str = this.w4) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1051643920) {
                if (iHashCode != 226429261) {
                    if (iHashCode == 910603205 && str.equals("homepage_mall")) {
                        Lazy lazy = BusinessTabLandGuide.LIZ;
                        VideoItemParams videoItemParams = getVideoItemParams();
                        if (videoItemParams != null) {
                            aweme = videoItemParams.getAweme();
                        }
                        return BusinessTabLandGuide.LIZ(aweme, str2);
                    }
                    return str2;
                }
                if (!str.equals("homepage_groupon")) {
                    return str2;
                }
            } else if (!str.equals("homepage_nearby")) {
                return str2;
            }
            VideoItemParams videoItemParams2 = getVideoItemParams();
            if (videoItemParams2 != null) {
                aweme = videoItemParams2.getAweme();
            }
            return C13HX.LIZ(aweme, str2);
        }
        return str2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        String aid;
        String str;
        C1D5G c1d5g;
        super.onViewHolderUnSelected();
        Aweme aweme = this.mAweme;
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        String str3 = this.w4;
        if (str3 != null) {
            str2 = str3;
        }
        EventBusWrapper.post(new AnonymousClass1018(aid, str2, Float.valueOf(this.L4)));
        TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer = this.H4;
        if (tabLandGuideTriggerEventConsumer != null) {
            EventBusWrapper.unregister(tabLandGuideTriggerEventConsumer);
        }
        TabLandGuideStyleType tabLandGuideStyleType = null;
        this.H4 = null;
        this.F4.set(false);
        this.k4.LIZLLL.feedPlayerContext().removeObserverForever(this.O4);
        IHomePageTabsChangeService iHomePageTabsChangeService = this.K4;
        if (iHomePageTabsChangeService != null) {
            iHomePageTabsChangeService.removeAllHomePageTabsChangeListener();
        }
        this.K4 = null;
        C1027820ckD c1027820ckD = this.B4;
        if (c1027820ckD != null) {
            tabLandGuideStyleType = c1027820ckD.LJ;
        }
        if (tabLandGuideStyleType == TabLandGuideStyleType.Bubble && (str = this.w4) != null && (c1d5g = (C1D5G) this.x4.getValue()) != null) {
            c1d5g.Bh1(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() throws JSONException {
        String aid;
        Aweme aweme;
        if (FeedTabLandingExperiment.LIZLLL) {
            LJLLI("call super unbind");
            super.unBind();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbind for aid = ");
        VideoItemParams videoItemParams = getVideoItemParams();
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        LJLLI(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.async$default(this.N4, null, null, new AnonymousClass1(null), 3, null);
        this.J4 = false;
        this.I4 = false;
        this.w4 = null;
        this.B4 = null;
        this.C4 = null;
        this.D4 = null;
        this.E4 = null;
        this.F4.set(false);
        this.k4.LIZLLL.feedPlayerContext().removeObserverForever(this.O4);
        HomePageTabsOnSelectDelegte.LIZ().removeAllHomePageTabsChangeListener();
        TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer = this.H4;
        if (tabLandGuideTriggerEventConsumer != null) {
            EventBusWrapper.unregister(tabLandGuideTriggerEventConsumer);
        }
        this.H4 = null;
    }

    public final void LJLJL() {
        C20035813Kv c20035813Kv;
        String aid;
        MobEventParamsKey mobEventParamsKey;
        String aid2;
        String authorUid;
        String value;
        String aid3;
        String authorUid2;
        Aweme aweme;
        Aweme aweme2;
        TabLandGuideType tabLandGuideType = this.l4;
        TabLandGuideType tabLandGuideType2 = TabLandGuideType.Recomment2OtherTab;
        String authorUid3 = null;
        TabLandGuideStyleType tabLandGuideStyleType = null;
        if (tabLandGuideType == tabLandGuideType2) {
            String value2 = MobEventParamsKey.EnterMethod.getValue();
            VideoItemParams videoItemParams = getVideoItemParams();
            if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                aid3 = aweme2.getAid();
            } else {
                aid3 = null;
            }
            VideoItemParams videoItemParams2 = getVideoItemParams();
            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                authorUid2 = aweme.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            C20191713sm.LIZLLL = new C19518411Hv(value2, aid3, authorUid2);
        }
        InterfaceC20190913se interfaceC20190913se = new InterfaceC20190913se() { // from class: X.13sa
            @Override // X.InterfaceC20190913se
            public final void onFail() {
            }

            /* JADX WARN: Type inference failed for: r0v20, types: [T, kotlin.Unit] */
            @Override // X.InterfaceC20190913se
            public final void onSuccess() {
                TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = this.LIZ;
                TabLandGuideType tabLandGuideType3 = tabLandGuideVideoViewHolder.l4;
                String aid4 = null;
                if (tabLandGuideType3 == TabLandGuideType.Recomment2OtherTab) {
                    Aweme aweme3 = tabLandGuideVideoViewHolder.mAweme;
                    if (aweme3 != null) {
                        aid4 = aweme3.getAid();
                    }
                    C20191713sm.LIZ = "homepage_hot";
                    C20191713sm.LIZJ = aid4;
                    C20191713sm.LIZIZ = this.LIZ.w4;
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    Lazy lazy = TabLandGuideStrategy.LIZ;
                    TabLandGuideStrategy.LJ(this.LIZ.w4);
                } else if (tabLandGuideType3 == TabLandGuideType.OtherTab2RecommendTab) {
                    C20191713sm.LIZ = null;
                    C20191713sm.LIZJ = "";
                    C20191713sm.LIZIZ = null;
                }
                if (C20210113vk.LIZIZ.LIZ()) {
                    TabLandGuideSettings.LIZ.getClass();
                    if (TabLandGuideSettings.LIZIZ().LIZ() != null) {
                        new C14E1(TabLandGuideSettings.LIZIZ().LIZ()).LJ(C20191713sm.LIZIZ, C20191713sm.LIZ, this.LIZ.LJLJLJ());
                    }
                }
            }
        };
        TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer = this.H4;
        if (tabLandGuideTriggerEventConsumer != null) {
            tabLandGuideTriggerEventConsumer.LIZ(this.w4, LJLJLJ(), new ALambdaS513S0200000_40(interfaceC20190913se, this, 15));
        }
        TabLandGuideType tabLandGuideType3 = this.l4;
        if (tabLandGuideType3 == tabLandGuideType2) {
            View view = this.s4;
            Aweme aweme3 = this.mAweme;
            String value3 = TabLandGuideMobEvent.Click.getValue();
            Aweme aweme4 = this.mAweme;
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            } else {
                aid2 = null;
            }
            Aweme aweme5 = this.mAweme;
            if (aweme5 != null) {
                authorUid = aweme5.getAuthorUid();
            } else {
                authorUid = null;
            }
            String str = this.w4;
            C1027820ckD c1027820ckD = this.B4;
            if (c1027820ckD != null) {
                tabLandGuideStyleType = c1027820ckD.LJ;
            }
            if (tabLandGuideStyleType == TabLandGuideStyleType.GuideMask) {
                if (c1027820ckD != null && c1027820ckD.LJI != null) {
                    value = "new_btn";
                } else {
                    value = MobEventParamsKey.TransTypeBtn.getValue();
                }
            } else {
                value = MobEventParamsKey.TransTypeBubble.getValue();
            }
            C13IG.LIZ(view, aweme3, this.n4, value3, "homepage_hot", aid2, authorUid, str, value);
            return;
        }
        if (tabLandGuideType3 != TabLandGuideType.OtherTab2RecommendTab || (c20035813Kv = this.m4) == null) {
            return;
        }
        View view2 = this.s4;
        Aweme aweme6 = this.mAweme;
        String value4 = TabLandGuideMobEvent.Click.getValue();
        String strLJFF = this.m4.LJFF();
        Aweme aweme7 = this.mAweme;
        if (aweme7 != null) {
            aid = aweme7.getAid();
        } else {
            aid = null;
        }
        Aweme aweme8 = this.mAweme;
        if (aweme8 != null) {
            authorUid3 = aweme8.getAuthorUid();
        }
        String str2 = this.w4;
        if (c20035813Kv.LIZJ() == 0) {
            mobEventParamsKey = MobEventParamsKey.TransTypeBtn;
        } else {
            mobEventParamsKey = MobEventParamsKey.TransTypeBubble;
        }
        C13IG.LIZ(view2, aweme6, this.n4, value4, strLJFF, aid, authorUid3, str2, mobEventParamsKey.getValue());
    }

    public final void LJLLI(String str) {
        ALog.i("TabLandGuideVideoViewHolder", str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean blockCommonCleanModeEvent(boolean z) {
        ViewGroup itemViewContainer = this.o4;
        Intrinsics.checkNotNullExpressionValue(itemViewContainer, "itemViewContainer");
        if (itemViewContainer.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder$unBind$1", f = "TabLandGuideVideoViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder$unBind$1, reason: invalid class name */
    /* loaded from: classes14.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TabLandGuideVideoViewHolder.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ViewGroup viewGroup = TabLandGuideVideoViewHolder.this.o4;
                Intrinsics.checkNotNullExpressionValue(viewGroup, "access$getItemViewContainer$p(...)");
                CJPayViewExtensionsKt.viewGone(viewGroup);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void LJLLL(UrlModel urlModel) {
        if (urlModel != null) {
            CJPayViewExtensionsKt.viewVisible(this.v4);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(C085A.LIZIZ(6));
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            DisplayMetrics displayMetrics = C09IS.LIZ;
            lightenImageRequestBuilderLoad.LIZLLL(C09IT.LIZIZ(this.v4));
            lightenImageRequestBuilderLoad.intoImageView(this.v4);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        CJPayViewExtensionsKt.viewGone(this.v4);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        String aid;
        super.bind(aweme);
        Aweme aweme2 = getVideoItemParams().getAweme();
        String aid2 = null;
        if (aweme2 != null && (aid = aweme2.getAid()) != null && aid.length() != 0) {
            String aid3 = getVideoItemParams().getAweme().getAid();
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid3, aid2)) {
                this.I4 = LJLJJLL(aweme);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        String aid;
        String aid2;
        InterfaceC1668770tQ0 interfaceC1668770tQ0;
        String aid3;
        super.onViewHolderSelected(i);
        this.L4 = 0.0f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderSelected for awemeid = ");
        Aweme aweme = this.mAweme;
        String string = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",postion = ");
        sb.append(i);
        sb.append(", tablandinfo = ");
        C1027820ckD c1027820ckD = this.B4;
        if (c1027820ckD != null) {
            string = c1027820ckD.toString();
        }
        sb.append(string);
        LJLLI(StringBuilderCache.release(sb));
        Aweme aweme2 = this.mAweme;
        String str = "";
        if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
            aid2 = "";
        }
        String str2 = this.w4;
        if (str2 == null) {
            str2 = "";
        }
        EventBusWrapper.post(new AnonymousClass1019(aid2, str2));
        if (!this.I4 || (this.l4 == TabLandGuideType.Recomment2OtherTab && (this.B4 == null || this.w4 == null))) {
            this.I4 = LJLJJLL(this.mAweme);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("because before bind support false, then re init struct,mIsSupportTabLandGuide = ");
            sb2.append(this.I4);
            LJLLI(StringBuilderCache.release(sb2));
        }
        if (!this.I4) {
            Aweme aweme3 = this.mAweme;
            if (aweme3 == null || (aid3 = aweme3.getAid()) == null) {
                aid3 = "";
            }
            String str3 = this.w4;
            if (str3 != null) {
                str = str3;
            }
            EventBusWrapper.post(new C13IA(aid3, str, TabLandNotShowReason.NotSupport));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onViewHolder selected, landType = ");
        sb3.append(this.l4.name());
        sb3.append(",landtargetid = ");
        sb3.append(this.w4);
        LJLLI(StringBuilderCache.release(sb3));
        TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer = this.H4;
        if (tabLandGuideTriggerEventConsumer != null) {
            EventBusWrapper.unregister(tabLandGuideTriggerEventConsumer);
        }
        this.H4 = new TabLandGuideTriggerEventConsumer(new WeakReference(this), new WeakReference(this.M));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.o4, new ATListenerS645S0100000_40(this, 2));
        View view = this.s4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS32S0200000_19(view, this, 25));
        this.k4.LIZLLL.feedPlayerContext().observerForever(this.O4);
        if (this.K4 == null) {
            this.K4 = HomePageTabsOnSelectDelegte.LIZ();
        }
        IHomePageTabsChangeService iHomePageTabsChangeService = this.K4;
        if (iHomePageTabsChangeService != null) {
            iHomePageTabsChangeService.registerHomePageTabsChangeListener(new ALambdaS924S0100000_40(this, 103));
        }
        VideoItemParams videoItemParams = getVideoItemParams();
        if (videoItemParams != null && (interfaceC1668770tQ0 = videoItemParams.mECVideoViewHolder) != null) {
            interfaceC1668770tQ0.LIZLLL(new ALambdaS924S0100000_40(this, 104));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x020b A[PHI: r1 r5
      0x020b: PHI (r1v6 java.lang.CharSequence) = (r1v3 java.lang.CharSequence), (r1v7 java.lang.CharSequence) binds: [B:124:0x0209, B:120:0x0201] A[DONT_GENERATE, DONT_INLINE]
      0x020b: PHI (r5v4 X.0ciq) = (r5v2 X.0ciq), (r5v7 X.0ciq) binds: [B:124:0x0209, B:120:0x0201] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x026f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJLJJLL(com.ss.android.ugc.aweme.feed.model.Aweme r15) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder.LJLJJLL(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // X.InterfaceC20191313si
    public final void nc1(boolean z, TabLandGuideTriggerEventType tabLandGuideTriggerEventType) {
        LJLLILLLL(true, tabLandGuideTriggerEventType);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void isCleanMode(View view, boolean z) {
        ViewGroup itemViewContainer = this.o4;
        Intrinsics.checkNotNullExpressionValue(itemViewContainer, "itemViewContainer");
        if (itemViewContainer.getVisibility() == 0) {
            return;
        }
        super.isCleanMode(view, z);
    }

    public final void LJLLILLLL(boolean z, TabLandGuideTriggerEventType tabLandGuideTriggerEventType) {
        boolean z2;
        String aid;
        Object second;
        String aid2;
        Aweme aweme;
        InterfaceC1668770tQ0 interfaceC1668770tQ0;
        String aid3;
        Aweme aweme2;
        String aid4;
        Aweme aweme3;
        FragmentActivity fragmentActivityRequireActivity;
        String eventType;
        Fragment fragment;
        Fragment fragment2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showTabLandGuideLanding ");
        sb.append(z);
        LJLLI(StringBuilderCache.release(sb));
        VideoItemParams videoItemParams = getVideoItemParams();
        if (videoItemParams != null && (fragment2 = videoItemParams.fragment) != null && fragment2.isAdded()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String aid5 = null;
        if (z2) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            VideoItemParams videoItemParams2 = getVideoItemParams();
            if (videoItemParams2 != null && (fragment = videoItemParams2.fragment) != null) {
                fragmentActivityRequireActivity = fragment.requireActivity();
            } else {
                fragmentActivityRequireActivity = null;
            }
            VideoItemParams videoItemParams3 = getVideoItemParams();
            if (videoItemParams3 != null) {
                eventType = videoItemParams3.getEventType();
            } else {
                eventType = null;
            }
            IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(fragmentActivityRequireActivity, eventType);
            if (pinchViewModel != null && pinchViewModel.Eg1()) {
                return;
            }
        }
        if (this.o4.getVisibility() == 0) {
            if (z) {
                return;
            }
        } else if (z) {
            if (this.J4) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("had show before for same aid ");
                Aweme aweme4 = this.mAweme;
                if (aweme4 != null) {
                    aid5 = aweme4.getAid();
                }
                sb2.append(aid5);
                LJLLI(StringBuilderCache.release(sb2));
                return;
            }
            TabLandGuideType tabLandGuideType = this.l4;
            if (tabLandGuideType == TabLandGuideType.Recomment2OtherTab) {
                C905303Yy c905303Yy = FeedTabLandingExperiment.LIZ;
                String str = "";
                if (!FeedTabLandingExperiment.LIZ(this.w4)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("don't in exp for ");
                    sb3.append(this.w4);
                    LJLLI(StringBuilderCache.release(sb3));
                    VideoItemParams videoItemParams4 = getVideoItemParams();
                    if (videoItemParams4 == null || (aweme3 = videoItemParams4.getAweme()) == null || (aid4 = aweme3.getAid()) == null) {
                        aid4 = "";
                    }
                    String str2 = this.w4;
                    if (str2 != null) {
                        str = str2;
                    }
                    EventBusWrapper.post(new C13IA(aid4, str, TabLandNotShowReason.NotHitAb));
                    return;
                }
                VideoItemParams videoItemParams5 = getVideoItemParams();
                if (videoItemParams5 != null && (interfaceC1668770tQ0 = videoItemParams5.mECVideoViewHolder) != null && interfaceC1668770tQ0.isVisible()) {
                    ALog.i("TabLandGuideVideoViewHolder", "because mECVideoViewHolder showing , don't show tabland guide");
                    VideoItemParams videoItemParams6 = getVideoItemParams();
                    if (videoItemParams6 == null || (aweme2 = videoItemParams6.getAweme()) == null || (aid3 = aweme2.getAid()) == null) {
                        aid3 = "";
                    }
                    String str3 = this.w4;
                    if (str3 != null) {
                        str = str3;
                    }
                    EventBusWrapper.post(new C13IA(aid3, str, TabLandNotShowReason.ECCardShowing));
                    return;
                }
                Lazy lazy = TabLandGuideStrategy.LIZ;
                Pair pairLIZ = TabLandGuideStrategy.LIZ();
                String str4 = this.w4;
                if (str4 == null) {
                    str4 = "none";
                }
                Pair pairLIZJ = TabLandGuideStrategy.LIZJ(str4);
                if (((Boolean) pairLIZJ.getFirst()).booleanValue() && ((Boolean) pairLIZ.getFirst()).booleanValue()) {
                    TabLandGuideDirection tabLandGuideDirectionLJLJI = LJLJI();
                    this.G4 = tabLandGuideDirectionLJLJI;
                    TabLandGuideDirection tabLandGuideDirection = TabLandGuideDirection.UnKnow;
                    if (tabLandGuideDirectionLJLJI == tabLandGuideDirection) {
                        VideoItemParams videoItemParams7 = getVideoItemParams();
                        if (videoItemParams7 == null || (aweme = videoItemParams7.getAweme()) == null || (aid2 = aweme.getAid()) == null) {
                            aid2 = "";
                        }
                        String str5 = this.w4;
                        if (str5 != null) {
                            str = str5;
                        }
                        EventBusWrapper.post(new C13IA(aid2, str, TabLandNotShowReason.NotFindDirection));
                    }
                    if (this.G4 == tabLandGuideDirection || this.q4 == null) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.async$default(this.N4, null, null, new TabLandGuideVideoViewHolder$showTabGuideLanding$2$1(this, tabLandGuideTriggerEventType, null), 3, null);
                    this.J4 = true;
                    return;
                }
                Aweme aweme5 = this.mAweme;
                if (aweme5 == null || (aid = aweme5.getAid()) == null) {
                    aid = "";
                }
                String str6 = this.w4;
                if (str6 != null) {
                    str = str6;
                }
                if (((Boolean) pairLIZJ.getFirst()).booleanValue()) {
                    second = pairLIZ.getSecond();
                } else {
                    second = pairLIZJ.getSecond();
                }
                EventBusWrapper.post(new C13IA(aid, str, (TabLandNotShowReason) second));
                return;
            }
            if (tabLandGuideType == TabLandGuideType.OtherTab2RecommendTab) {
                Lazy lazy2 = TabLandGuideStrategy.LIZ;
                String str7 = TabLandGuideStrategy.LIZIZ;
                if (str7 == null) {
                    return;
                }
                Boolean bool = (Boolean) ((HashMap) TabLandGuideStrategy.LJ.getValue()).get(str7);
                if (bool != null && bool.booleanValue()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("had show back hot for ");
                    sb4.append(str7);
                    LJLLI(StringBuilderCache.release(sb4));
                    return;
                }
                C20035813Kv c20035813Kv = this.m4;
                if (c20035813Kv != null) {
                    int iLIZJ = c20035813Kv.LIZJ();
                    if (iLIZJ != 0) {
                        if (iLIZJ != 1) {
                            return;
                        }
                        BuildersKt__Builders_commonKt.async$default(this.N4, null, null, new TabLandGuideVideoViewHolder$showTabGuideLanding$3$3(this, null), 3, null);
                        return;
                    } else {
                        BuildersKt__Builders_commonKt.async$default(this.N4, null, null, new TabLandGuideVideoViewHolder$showTabGuideLanding$3$1(this, null), 3, null);
                        BuildersKt__Builders_commonKt.async$default(this.M4, null, null, new TabLandGuideVideoViewHolder$showTabGuideLanding$3$2(this, tabLandGuideTriggerEventType, null), 3, null);
                        return;
                    }
                }
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.async$default(this.N4, null, null, new TabLandGuideVideoViewHolder$showTabGuideLanding$4(this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.13rx] */
    public TabLandGuideVideoViewHolder(VideoViewHolderProducerParams params, TabLandGuideType tabLandGuideType, C20035813Kv c20035813Kv) {
        LayoutInflater layoutInflater;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tabLandGuideType, "tabLandGuideType");
        this.k4 = params;
        this.l4 = tabLandGuideType;
        this.m4 = c20035813Kv;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.zwl);
        this.o4 = viewGroup;
        FragmentActivity activity = params.LJ.getActivity();
        View viewInflate = (activity == null || (layoutInflater = activity.getLayoutInflater()) == null || (viewInflate = layoutInflater.inflate(R.layout.__res_0x7f0d09d1, viewGroup)) == null) ? LayoutInflater.from(this.I).inflate(R.layout.__res_0x7f0d09d1, viewGroup) : viewInflate;
        this.p4 = viewInflate;
        this.q4 = this.x;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zwm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.r4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zwk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.s4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zwn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.t4 = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zwi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.u4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zwh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.v4 = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.x4 = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(260));
        this.y4 = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(429));
        this.z4 = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, BuildConfig.VERSION_CODE));
        this.A4 = new AObjectS162S0100000_24(this, 65);
        this.F4 = new AtomicBoolean(false);
        this.G4 = TabLandGuideDirection.UnKnow;
        CoroutineContext coroutineContextPlus = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        CoroutineExceptionHandler.Key key = CoroutineExceptionHandler.Key;
        this.M4 = CoroutineScopeKt.CoroutineScope(coroutineContextPlus.plus(new C502650Jgi(key)));
        this.N4 = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()).plus(new C502660Jgj(key)));
        this.O4 = new FeedPlayContextObserver() { // from class: X.13rx
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0 | FeedPlayContextObserver.G0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam param) {
                String aid;
                Integer num;
                int duration;
                Aweme aweme;
                Video video;
                Aweme aweme2;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, param);
                TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onplayCompletedFirst ,aid = ");
                VideoItemParams videoItemParams = this.a.getVideoItemParams();
                if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                tabLandGuideVideoViewHolder.LJLLI(StringBuilderCache.release(sb));
                TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder2 = this.a;
                tabLandGuideVideoViewHolder2.L4 = 100.0f;
                if (tabLandGuideVideoViewHolder2.F4.get()) {
                    return;
                }
                TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder3 = this.a;
                if (tabLandGuideVideoViewHolder3.w4 != null && (num = tabLandGuideVideoViewHolder3.C4) != null) {
                    num.intValue();
                    TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder4 = this.a;
                    if (tabLandGuideVideoViewHolder4.E4 != null) {
                        VideoItemParams videoItemParams2 = tabLandGuideVideoViewHolder4.getVideoItemParams();
                        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (video = aweme.getVideo()) != null) {
                            duration = video.getDuration();
                        } else {
                            duration = 0;
                        }
                        Integer num2 = this.a.E4;
                        Intrinsics.checkNotNull(num2);
                        if (duration < num2.intValue() * 1000) {
                            EventBusWrapper.post(TabLandGuideTriggerEventType.PlayProgress);
                            this.a.LJLL();
                            this.a.F4.set(true);
                            return;
                        }
                    }
                    Integer num3 = this.a.C4;
                    if (num3 != null && num3.intValue() == 100) {
                        EventBusWrapper.post(TabLandGuideTriggerEventType.PlayProgress);
                        this.a.LJLL();
                        this.a.F4.set(true);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                boolean z;
                Integer num;
                Aweme aweme;
                Video video;
                String aid;
                Aweme aweme2;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                if (this.a.L4 < param.LJFF()) {
                    this.a.L4 = param.LJFF();
                }
                TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = this.a;
                tabLandGuideVideoViewHolder.getClass();
                String strLIZJ = param.LIZJ();
                int duration = 0;
                if (strLIZJ != null && strLIZJ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    String strLIZJ2 = param.LIZJ();
                    VideoItemParams videoItemParams = tabLandGuideVideoViewHolder.getVideoItemParams();
                    if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (!Intrinsics.areEqual(strLIZJ2, aid)) {
                        return;
                    }
                }
                if (tabLandGuideVideoViewHolder.F4.get() || tabLandGuideVideoViewHolder.w4 == null || (num = tabLandGuideVideoViewHolder.C4) == null) {
                    return;
                }
                num.intValue();
                if (tabLandGuideVideoViewHolder.D4 != null) {
                    float fLJFF = (param.LJFF() / 100) * (param.LIZLLL() / 1000.0f);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cur curPlayTime ");
                    sb.append(fLJFF);
                    tabLandGuideVideoViewHolder.LJLLI(StringBuilderCache.release(sb));
                    Intrinsics.checkNotNull(tabLandGuideVideoViewHolder.D4);
                    if (fLJFF >= r0.intValue()) {
                        EventBusWrapper.post(TabLandGuideTriggerEventType.PlayDuration);
                        tabLandGuideVideoViewHolder.LJLL();
                        tabLandGuideVideoViewHolder.F4.set(true);
                    }
                }
                if (tabLandGuideVideoViewHolder.E4 != null) {
                    VideoItemParams videoItemParams2 = tabLandGuideVideoViewHolder.getVideoItemParams();
                    if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (video = aweme.getVideo()) != null) {
                        duration = video.getDuration();
                    }
                    Integer num2 = tabLandGuideVideoViewHolder.E4;
                    Intrinsics.checkNotNull(num2);
                    if (duration < num2.intValue() * 1000) {
                        return;
                    }
                }
                float fLJFF2 = param.LJFF();
                Integer num3 = tabLandGuideVideoViewHolder.C4;
                Intrinsics.checkNotNull(num3);
                float fIntValue = num3.intValue();
                TabLandGuideType tabLandGuideType2 = tabLandGuideVideoViewHolder.l4;
                if (tabLandGuideType2 == TabLandGuideType.Recomment2OtherTab) {
                    if (fLJFF2 - fIntValue < 0.01d) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("post trigger player progress for ");
                    sb2.append(tabLandGuideVideoViewHolder.l4);
                    tabLandGuideVideoViewHolder.LJLLI(StringBuilderCache.release(sb2));
                    EventBusWrapper.post(TabLandGuideTriggerEventType.PlayProgress);
                    tabLandGuideVideoViewHolder.LJLL();
                    tabLandGuideVideoViewHolder.F4.set(true);
                    return;
                }
                if (tabLandGuideType2 != TabLandGuideType.OtherTab2RecommendTab || fLJFF2 - fIntValue < 0.01d) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("trigger with player progress for ");
                sb3.append(tabLandGuideVideoViewHolder.l4);
                tabLandGuideVideoViewHolder.LJLLI(StringBuilderCache.release(sb3));
                tabLandGuideVideoViewHolder.LJLLILLLL(true, null);
                tabLandGuideVideoViewHolder.F4.set(true);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }
}
