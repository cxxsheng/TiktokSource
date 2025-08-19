package com.ss.android.ugc.aweme.c2recommend.component.feed;

import X.C098S;
import X.C112J;
import X.C112K;
import X.C1397950mNC;
import X.C1690660tzJ;
import X.C1BN0;
import X.C21625019dN;
import X.C2207031BJi;
import X.C2207051BJk;
import X.C2372109Bc;
import X.C551110Lcg;
import X.C851703Ei;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import X.ViewOnTouchListenerC1079040e4p;
import Y.AObjectS182S0100000_46;
import Y.AObjectS96S0200000_46;
import Y.AObserverS273S0100000_46;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent;
import com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent$scheduleShowPinchQuitGuide$1;
import com.ss.android.ugc.aweme.c2recommend.entrance.guide.C2RecommendTrigger;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntranceConfigExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntranceCrashFixExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntrancePerformanceOptExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchViewInflateOpt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.api.FeedC2RecommendService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class C2PinchEntranceComponent extends AbsFeedComponent {
    public final Lazy A;
    public C2PinchEntranceComponent$scheduleShowPinchQuitGuide$1 B;
    public final Lazy C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final String j;
    public final HashSet<String> k;
    public final HashSet<String> l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f8827m;
    public View n;
    public ViewStub o;
    public ViewGroup p;
    public View q;
    public ImageView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public IPinchViewModel f8828t;
    public boolean u;
    public boolean v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "C2PinchEntranceComponent";
    }

    public final void LJLIL() {
        Aweme currentAweme;
        Aweme currentAweme2;
        Aweme currentAweme3;
        BaseFeedViewHolder baseFeedViewHolder;
        VideoItemParams videoItemParams;
        Keva keva = ViewOnTouchListenerC1079040e4p.f2926m;
        if (C2207031BJi.LIZ()) {
            Aweme currentAweme4 = getCurrentAweme();
            if (currentAweme4 == null || currentAweme4.getAwemeType() != 0 || (((currentAweme = getCurrentAweme()) != null && currentAweme.isAd()) || (((currentAweme2 = getCurrentAweme()) != null && currentAweme2.isStory()) || ((currentAweme3 = getCurrentAweme()) != null && currentAweme3.isSlides)))) {
                this.l.clear();
                return;
            }
            IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
            Boolean boolValueOf = null;
            if ((currentViewHolderP instanceof VideoViewHolder) && (baseFeedViewHolder = (BaseFeedViewHolder) currentViewHolderP) != null) {
                VideoItemParams videoItemParams2 = baseFeedViewHolder.getVideoItemParams();
                if ((videoItemParams2 != null && videoItemParams2.LJJJLL()) || ((videoItemParams = baseFeedViewHolder.getVideoItemParams()) != null && videoItemParams.LJJJLIIL())) {
                    this.l.clear();
                    return;
                }
                C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) this.y.getValue();
                if (c2PreviewViewModel != null) {
                    boolValueOf = Boolean.valueOf(c2PreviewViewModel.bl1());
                }
                if (C098S.LIZIZ(boolValueOf)) {
                    this.l.clear();
                    return;
                } else {
                    PopViewManager.LJIIIIZZ(LJJLIIJ(), new String[]{"C2PinchEntranceTrigger"}, new ALambdaS832S0100000_1(this, 112));
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, LJJLIIJ(), LJJLIIJ()), C2RecommendTrigger.LIZ);
                    return;
                }
            }
            return;
        }
        this.a.feedPlayerContext().removeObserverForever((C1397950mNC) this.C.getValue());
        EventBusWrapper.unregister(this);
    }

    public final void LJL(boolean z) {
        LJJZ(z);
        if (z) {
            if (!this.E) {
                ViewGroup viewGroup = this.p;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                View view = this.q;
                if (view != null) {
                    view.setVisibility(0);
                }
                this.E = true;
                return;
            }
            return;
        }
        if (!this.E) {
            return;
        }
        ViewGroup viewGroup2 = this.p;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        View view2 = this.q;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.E = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        Keva keva = ViewOnTouchListenerC1079040e4p.f2926m;
        if (C2207031BJi.LIZ()) {
            this.a.feedPlayerContext().removeObserverForever((C1397950mNC) this.C.getValue());
            EventBusWrapper.unregister(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        FeedC2RecommendService feedC2RecommendService = FeedC2RecommendService.INSTANCE;
        if (feedC2RecommendService.isPinchingQuitC2Feed()) {
            feedC2RecommendService.setIsPinchingQuitC2Feed(false);
        }
        Keva keva = ViewOnTouchListenerC1079040e4p.f2926m;
        if (C2207031BJi.LIZ()) {
            this.a.feedPlayerContext().observerForever((C1397950mNC) this.C.getValue());
            EventBusWrapper.register(this);
        }
    }

    @Subscribe
    public final void onClickDislikeEvent(C2372109Bc event) {
        String aid;
        String nickname;
        User author;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZIZ;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            String str = this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDislikeUpdate: ");
            Aweme aweme2 = event.LIZIZ;
            if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            ALog.i(str, StringBuilderCache.release(sb));
            this.k.add(aid);
        }
    }

    @Subscribe
    public final void onDislikeUpdateEvent(C21625019dN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ) {
            String str = this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDislikeUpdate: ");
            sb.append(event.LIZ);
            ALog.i(str, StringBuilderCache.release(sb));
            this.k.add(event.LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2PinchEntranceComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "C2PinchEntranceLog";
        this.k = new HashSet<>();
        this.l = new HashSet<>();
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 259));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 260));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 111));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 258));
        this.A = LazyKt__LazyJVMKt.lazy((C2PinchEntranceComponent$mMainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent$mMainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "C2PinchEntranceComponent$mMainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 143));
    }

    public final void LJJZ(boolean z) {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        C2207051BJk c2207051BJkLIZJ;
        if ((!((Boolean) C2PinchViewInflateOpt.LIZ.getValue()).booleanValue() || z) && !this.D) {
            if (((Boolean) C2PinchEntranceCrashFixExp.LIZ.getValue()).booleanValue()) {
                try {
                    ViewStub viewStub = this.o;
                    if (viewStub != null) {
                        viewStub.inflate();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.com3.f.C2PinchEntranceComponent", "safetyInit", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(this.j, e.getMessage());
                }
            } else {
                ViewStub viewStub2 = this.o;
                if (viewStub2 != null) {
                    viewStub2.inflate();
                }
            }
            View view = this.n;
            ImageView imageView = null;
            if (view != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.td8);
            } else {
                viewGroup = null;
            }
            this.p = viewGroup;
            View view2 = this.n;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.td7);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view3 = this.n;
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.td9);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View view4 = this.n;
            if (view4 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.td__res_0x7f0a7fc6);
            }
            this.r = imageView;
            if (C2TopHeaderRefactor.LIZ()) {
                if (C2TopHeaderRefactor.LIZIZ().LIZJ() == 1) {
                    ImageView imageView2 = this.r;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R.drawable.__res_0x7f081ef4);
                    }
                } else {
                    ImageView imageView3 = this.r;
                    if (imageView3 != null) {
                        imageView3.setImageResource(R.drawable.__res_0x7f081ef5);
                    }
                }
            } else if ((((Number) C2PinchEntrancePerformanceOptExp.LIZ.getValue()).intValue() & 1) != 0) {
                ImageView imageView4 = this.r;
                if (imageView4 != null) {
                    imageView4.setImageResource(R.drawable.__res_0x7f081ef6);
                }
            } else {
                ImageView imageView5 = this.r;
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.__res_0x7f081ef3);
                }
            }
            View view5 = this.n;
            if (view5 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.tej)) != null) {
                if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
                    c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZJ();
                } else {
                    c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZ;
                }
                textView.setText(c2207051BJkLIZJ.LJIIIIZZ());
            }
            this.D = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C2207051BJk c2207051BJkLIZJ;
        C2OtherEntranceViewModel c2OtherEntranceViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        LifecycleOwner viewLifecycleOwner;
        Keva keva = ViewOnTouchListenerC1079040e4p.f2926m;
        ViewStub viewStub = null;
        if (C2207031BJi.LIZIZ()) {
            C2AcViewModel c2AcViewModelLIZ = C551110Lcg.LIZ(LJJLIIJ());
            Fragment fragment = getFragment();
            if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
                c2AcViewModelLIZ.g.observe(viewLifecycleOwner, new AObserverS273S0100000_46(this, 1));
            }
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.1BJf
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        C2PinchEntranceComponent c2PinchEntranceComponent;
                        C2PinchEntranceComponent$scheduleShowPinchQuitGuide$1 c2PinchEntranceComponent$scheduleShowPinchQuitGuide$1;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        if (!Intrinsics.areEqual(tabId, "homepage_square") && (c2PinchEntranceComponent$scheduleShowPinchQuitGuide$1 = (c2PinchEntranceComponent = this.a).B) != null) {
                            QmiHandler.removeCallbacks2((Handler) c2PinchEntranceComponent.A.getValue(), c2PinchEntranceComponent$scheduleShowPinchQuitGuide$1);
                            c2PinchEntranceComponent.B = null;
                        }
                    }
                }, "homepage_hot_container");
            }
        }
        FeedC2RecommendService feedC2RecommendService = FeedC2RecommendService.INSTANCE;
        if (C098S.LIZ(Boolean.valueOf(feedC2RecommendService.isPinchEntranceShowMobed()))) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_entrance_show", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("entrance_type", "pinch")), "com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent", "com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
            feedC2RecommendService.setPinchEntranceShowMobed(true);
        }
        if (C2PinchEntranceConfigExp.LIZIZ()) {
            if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
                c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZJ();
            } else {
                c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZ;
            }
            if (c2207051BJkLIZJ.LJIIIIZZ().length() > 0) {
                this.n = view;
                if (view != null) {
                    viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.td_);
                }
                this.o = viewStub;
                IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(getNullableActivity(), getEventType());
                this.f8828t = pinchViewModel;
                if (pinchViewModel != null) {
                    pinchViewModel.TI0(getFragment(), new AObjectS96S0200000_46(this, pinchViewModel, 0));
                    pinchViewModel.tK(getFragment(), new AObjectS182S0100000_46(this, 28));
                    pinchViewModel.CM0(getFragment(), new AObjectS96S0200000_46(this, pinchViewModel, 1));
                }
                Fragment fragment2 = getFragment();
                if (fragment2 != null && (c2OtherEntranceViewModel = (C2OtherEntranceViewModel) this.z.getValue()) != null && (mutableLiveData = c2OtherEntranceViewModel.f) != null) {
                    mutableLiveData.observe(fragment2, new C851703Ei(new ALambdaS930S0100000_46(this, 126)));
                }
            }
        }
    }
}
