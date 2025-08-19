package com.ss.android.ugc.aweme.interaction.barrage.quick;

import X.AbstractC1321470kNq;
import X.C03CW;
import X.C03F7;
import X.C0VSS;
import X.C1025120cfr;
import X.C1044620dBJ;
import X.C1051100dLl;
import X.C1073220dvR;
import X.C1075890dzk;
import X.C10W6;
import X.C114G;
import X.C1318760kJT;
import X.C1348180l4v;
import X.C1348190l4w;
import X.C1353540lDZ;
import X.C1383980m0f;
import X.C1383990m0g;
import X.C1384000m0h;
import X.C1384010m0i;
import X.C1384070m0o;
import X.C1384110m0s;
import X.C1384180m0z;
import X.C1384210m12;
import X.C1655810t56;
import X.C1672530tW4;
import X.C16EO;
import X.C19452010wl;
import X.C19512111Fk;
import X.C2081007yn;
import X.C21629419e5;
import X.C21629519e6;
import X.C715600RvP;
import X.C818380Vwn;
import X.C8244033v;
import X.C8339037m;
import X.InterfaceC1659530tB6;
import Y.AObjectS166S0100000_29;
import Y.AObserverS235S0100000_1;
import Y.AObserverS259S0100000_29;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interaction.api.barrage.BarrageAndBottomBarAdaptLargeFontExp;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.interaction.barrage.BarrageListView;
import com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView;
import com.ss.android.ugc.aweme.interaction.barrage.exps.FixBarrageModeCleanMode;
import com.ss.android.ugc.aweme.interaction.barrage.quick.BarragePresenter;
import com.ss.android.ugc.aweme.interaction.barrage.widget.BarrageTagLayout;
import com.ss.android.ugc.aweme.interaction.barrage.widget.VideoDescBarrageItemView;
import com.ss.android.ugc.aweme.interaction.barrage.widget.VideoMusicTitleLayout;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.metrics.DislikeEvent;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AwemeLiteInteractionStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class BarragePresenter extends C818380Vwn {
    public static final /* synthetic */ int B = 0;
    public C1384010m0i A;

    /* renamed from: m, reason: collision with root package name */
    public BarrageListView f10928m;
    public C1384180m0z n;
    public C1348190l4w o;
    public IPinchViewModel p;
    public VideoItemParams q;
    public C1318760kJT r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10929t;
    public boolean v;
    public boolean u = true;
    public final Function1<? super C21629419e5, Unit> w = new ALambdaS913S0100000_29(this, 379);
    public final Function1<C715600RvP, Unit> x = new ALambdaS913S0100000_29(this, 378);
    public final AObjectS166S0100000_29 y = new AObjectS166S0100000_29(this, 159);
    public final AObjectS166S0100000_29 z = new AObjectS166S0100000_29(this, BalanceExecutionNormalLow.ID);

    @Subscribe
    public final void onEventDiggUpdate(C1384000m0h c1384000m0h) {
    }

    public final C1383980m0f X() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || c1025120cfr.isDetached() || !c1025120cfr.isAdded()) {
            return null;
        }
        return (C1383980m0f) ViewModelProviders.of(c1025120cfr).get(C1383980m0f.class);
    }

    public final boolean Y() {
        Integer numValueOf;
        String eventType;
        C114G c114g = C114G.LIZIZ;
        VideoItemParams videoItemParams = this.q;
        Aweme aweme = null;
        if (videoItemParams != null) {
            numValueOf = Integer.valueOf(videoItemParams.LJI());
        } else {
            numValueOf = null;
        }
        VideoItemParams videoItemParams2 = this.q;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams3 = this.q;
        if (videoItemParams3 != null) {
            aweme = videoItemParams3.getAweme();
        }
        return c114g.LJI(aweme, numValueOf, eventType);
    }

    public final boolean a0() {
        if (C8244033v.LIZ()) {
            VideoItemParams videoItemParams = this.d;
            if (videoItemParams == null || !C8339037m.LIZ(videoItemParams) || !C19452010wl.LIZIZ.LIZLLL().LJFF()) {
                return false;
            }
            return true;
        }
        VideoItemParams videoItemParams2 = this.q;
        if (videoItemParams2 == null) {
            return false;
        }
        return videoItemParams2.LJJJJIZL();
    }

    public final boolean c0() {
        Integer numValueOf;
        String eventType;
        FeedParam feedParamLJJ;
        C114G c114g = C114G.LIZIZ;
        VideoItemParams videoItemParams = this.q;
        Aweme aweme = null;
        if (videoItemParams != null) {
            numValueOf = Integer.valueOf(videoItemParams.LJI());
        } else {
            numValueOf = null;
        }
        VideoItemParams videoItemParams2 = this.q;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams3 = this.q;
        if (videoItemParams3 != null) {
            aweme = videoItemParams3.getAweme();
        }
        if (!c114g.LJI(aweme, numValueOf, eventType)) {
            return false;
        }
        VideoItemParams videoItemParams4 = this.q;
        if (videoItemParams4 != null && (feedParamLJJ = videoItemParams4.LJJ()) != null && feedParamLJJ.getIsInMentionFeed()) {
            return false;
        }
        return true;
    }

    @Override // X.C818380Vwn
    public final void unBind() {
        ViewGroup viewGroup;
        C1383980m0f c1383980m0fX;
        Aweme aweme;
        String aid;
        C1384180m0z c1384180m0z = this.n;
        if (c1384180m0z != null) {
            AObjectS166S0100000_29 observer = this.y;
            Intrinsics.checkNotNullParameter(observer, "observer");
            c1384180m0z.a.removeObserver(observer);
        }
        C1384180m0z c1384180m0z2 = this.n;
        if (c1384180m0z2 != null) {
            AObjectS166S0100000_29 observer2 = this.z;
            Intrinsics.checkNotNullParameter(observer2, "observer");
            c1384180m0z2.b.removeObserver(observer2);
        }
        C1384180m0z c1384180m0z3 = this.n;
        if (c1384180m0z3 != null && (aweme = this.j) != null && (aid = aweme.getAid()) != null) {
            c1384180m0z3.d.remove(aid);
        }
        BarrageListView barrageListView = this.f10928m;
        if (barrageListView != null) {
            for (BaseBarrageItemView baseBarrageItemView : CollectionsKt___CollectionsKt.toList(barrageListView.g)) {
                baseBarrageItemView.d.cancel();
                baseBarrageItemView.c = null;
            }
        }
        if (C8244033v.LIZ() && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.bh4)) != null && (c1383980m0fX = X()) != null) {
            c1383980m0fX.a.LIZ(viewGroup);
        }
    }

    @Override // X.C818380Vwn
    public final void T(VideoItemParams videoItemParams) {
        super.T(videoItemParams);
        this.q = videoItemParams;
    }

    @Subscribe
    public final void onForwardResultEvent(C1073220dvR c1073220dvR) {
        if (c1073220dvR != null && c1073220dvR.LIZIZ == 1) {
            c1073220dvR.getClass();
        }
    }

    public final void Z(Object obj) {
        JSONObject jSONObjectLJJIJIIJIL;
        VideoItemParams videoItemParams;
        Aweme aweme;
        if (C8244033v.LIZ() && (jSONObjectLJJIJIIJIL = this.videoItemParams.LJJIJIIJIL()) != null && (videoItemParams = this.d) != null && (aweme = videoItemParams.getAweme()) != null) {
            String strOptString = jSONObjectLJJIJIIJIL.optString("request_id");
            if (!TextUtils.isEmpty(strOptString)) {
                aweme.setRequestId(strOptString);
            }
            this.videoItemParams.mOnInternalEventListener.onInternalEvent(new C21629419e5(43, obj));
        }
    }

    @Subscribe
    public final void onFollowBtnDisplay(C1383990m0g followActionBtnDisplayEvent) {
        String aid;
        Intrinsics.checkNotNullParameter(followActionBtnDisplayEvent, "followActionBtnDisplayEvent");
        this.v = followActionBtnDisplayEvent.LIZ;
        if (C21629519e6.LJIJI(this.videoItemParams.getAweme()) && this.videoItemParams.LJJJJIZL()) {
            String str = followActionBtnDisplayEvent.LIZIZ;
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                V(followActionBtnDisplayEvent.LIZ);
            }
        }
    }

    public final void V(boolean z) {
        View view;
        View view2 = this.b;
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (z) {
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 96, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    public final void f0(boolean z) {
        Aweme aweme;
        String eventType;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.bh4);
        if (viewGroup == null) {
            return;
        }
        if (z) {
            C1383980m0f c1383980m0fX = X();
            if (c1383980m0fX != null) {
                VideoItemParams videoItemParams = this.d;
                IFeedViewHolder currentViewHolderP = null;
                if (videoItemParams != null) {
                    aweme = videoItemParams.getAweme();
                } else {
                    aweme = null;
                }
                VideoItemParams videoItemParams2 = this.d;
                if (videoItemParams2 != null) {
                    eventType = videoItemParams2.getEventType();
                } else {
                    eventType = null;
                }
                VideoItemParams videoItemParams3 = this.d;
                if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null) {
                    currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(R.id.b37));
                arrayList.add(Integer.valueOf(R.id.st2));
                c1383980m0fX.a.LIZJ(viewGroup, arrayList, aweme, eventType, currentViewHolderP);
                return;
            }
            return;
        }
        C1383980m0f c1383980m0fX2 = X();
        if (c1383980m0fX2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(R.id.b37));
        arrayList2.add(Integer.valueOf(R.id.st2));
        c1383980m0fX2.a.LIZIZ(arrayList2, viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0m0i, com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener] */
    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f10928m = (BarrageListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bpl);
        if (BarrageAndBottomBarAdaptLargeFontExp.LIZ()) {
            C19452010wl.LIZIZ.LIZIZ().LIZLLL(this.f10928m, -1, Integer.valueOf(ReportExperiment.MASK_REPORT), LargeFontRule.MAX_130);
        }
        if (C8244033v.LIZ() && this.A == null) {
            ?? r1 = new QIManagerBindListener() { // from class: X.0m0i
                @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
                public final void onBindInnerFinish() {
                    final boolean z;
                    C19452010wl c19452010wl = C19452010wl.LIZIZ;
                    if (c19452010wl.LIZLLL().LJFF() && C8339037m.LIZ(this.LIZ.videoItemParams)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zLJ = c19452010wl.LIZLLL().LJ();
                    if (((Boolean) FixBarrageModeCleanMode.LIZ.getValue()).booleanValue() && zLJ) {
                        Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                        final BarragePresenter barragePresenter = this.LIZ;
                        handlerLIZIZ.post(new Runnable() { // from class: X.0m0l
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Handler handlerMain = QExecutor.INSTANCE.main();
                                final BarragePresenter barragePresenter2 = barragePresenter;
                                final boolean z2 = z;
                                handlerMain.post(new Runnable() { // from class: X.0lDa
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        barragePresenter2.f0(z2);
                                    }
                                });
                            }
                        });
                        return;
                    }
                    this.LIZ.f0(z);
                }
            };
            this.A = r1;
            getQContext().getUiManager().addBindFinishListener(r1);
        }
    }

    @Subscribe
    public final void onFullFeedFragmentPageLifeCycleEvent(C1384070m0o event) {
        String aid;
        BarrageListView barrageListView;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZIZ;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (!TextUtils.equals(aid2, aid)) {
            return;
        }
        int i = event.LIZ;
        if (i != 1) {
            if (i == 2 && (barrageListView = this.f10928m) != null) {
                barrageListView.LJII();
                return;
            }
            return;
        }
        BarrageListView barrageListView2 = this.f10928m;
        if (barrageListView2 != null && barrageListView2.j) {
            barrageListView2.LJIIIZ();
        } else {
            e0(this.q);
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        String aid;
        C1318760kJT c1318760kJT;
        String aid2;
        Aweme aweme;
        C1384180m0z c1384180m0z;
        Map<String, VideoItemParams> map;
        Fragment fragment = this.c;
        if (fragment != null) {
            C1384180m0z c1384180m0z2 = (C1384180m0z) ViewModelProviders.of(fragment).get(C1384180m0z.class);
            c1384180m0z2.c = Y();
            this.n = c1384180m0z2;
            AObjectS166S0100000_29 observer = this.y;
            Intrinsics.checkNotNullParameter(observer, "observer");
            c1384180m0z2.a.observe(fragment, observer);
            C1384180m0z c1384180m0z3 = this.n;
            if (c1384180m0z3 != null) {
                AObjectS166S0100000_29 observer2 = this.z;
                Intrinsics.checkNotNullParameter(observer2, "observer");
                c1384180m0z3.b.observe(fragment, observer2);
            }
            this.o = (C1348190l4w) ViewModelProviders.of(fragment).get(C1348190l4w.class);
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                this.p = FeedPinchService.INSTANCE.getPinchViewModel(activity, this.h);
            }
        }
        Aweme aweme2 = this.j;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        VideoItemParams videoItemParams2 = this.q;
        if (videoItemParams2 != null && this.j != null && (c1384180m0z = this.n) != null && (map = c1384180m0z.d) != null) {
            map.put(aid, videoItemParams2);
        }
        String aid3 = null;
        if (videoItemParams != null) {
            c1318760kJT = videoItemParams.mDataCenter;
        } else {
            c1318760kJT = null;
        }
        this.r = c1318760kJT;
        BarrageListView barrageListView = this.f10928m;
        if (barrageListView != null) {
            barrageListView.setActionListener(this.x);
        }
        BarrageListView barrageListView2 = this.f10928m;
        if (barrageListView2 != null) {
            barrageListView2.setDataCenterListener(this.w);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awemeId:");
        Aweme aweme3 = this.j;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        sb.append(" param:");
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
            aid3 = aweme.getAid();
        }
        sb.append(aid3);
        sb.append(" bind ");
        CrashlyticsWrapper.logExcludePoorDevice("BarragePresenter", StringBuilderCache.release(sb));
    }

    public final void d0(boolean z) {
        String aid;
        String aid2;
        Aweme aweme;
        String aid3;
        String aid4;
        String authorUid;
        Aweme aweme2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarragePresenter onPageSelected selected=");
        sb.append(z);
        sb.append(" aid=");
        Aweme aweme3 = this.j;
        String aid5 = null;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1384210m12.LJIIJ(StringBuilderCache.release(sb));
        if (z) {
            String str = "";
            BarrageTagLayout.o = "";
            this.s = true;
            this.f10929t = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("awemeId:");
            Aweme aweme4 = this.j;
            if (aweme4 != null) {
                aid3 = aweme4.getAid();
            } else {
                aid3 = null;
            }
            sb2.append(aid3);
            sb2.append(" param:");
            VideoItemParams videoItemParams = this.q;
            if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                aid5 = aweme2.getAid();
            }
            sb2.append(aid5);
            sb2.append(" ON_PAGE_SELECTED ");
            CrashlyticsWrapper.logExcludePoorDevice("BarragePresenter", StringBuilderCache.release(sb2));
            e0(this.q);
            if (a0() && C21629519e6.LJJJJLL(this.j) && C21629519e6.LJIJI(this.videoItemParams.getAweme())) {
                V(this.v);
            }
            if (C8244033v.LIZ()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
                Aweme aweme5 = this.j;
                if (aweme5 == null || (aid4 = aweme5.getAid()) == null) {
                    aid4 = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid4);
                Aweme aweme6 = this.j;
                if (aweme6 != null && (authorUid = aweme6.getAuthorUid()) != null) {
                    str = authorUid;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_danmu_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.barrage.quick.BarragePresenter", "com.ss.android.ugc.aweme.interaction.barrage.quick.BarragePresenter", "mobVideoViewHolderShow", "()V", "0");
                return;
            }
            return;
        }
        this.u = false;
        this.s = false;
        BarrageListView barrageListView = this.f10928m;
        if (barrageListView != null) {
            barrageListView.LJFF();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("awemeId:");
        Aweme aweme7 = this.j;
        if (aweme7 != null) {
            aid2 = aweme7.getAid();
        } else {
            aid2 = null;
        }
        sb3.append(aid2);
        sb3.append(" param:");
        VideoItemParams videoItemParams2 = this.q;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
            aid5 = aweme.getAid();
        }
        sb3.append(aid5);
        sb3.append(" ON_PAGE_UNSELECTED ");
        CrashlyticsWrapper.logExcludePoorDevice("BarragePresenter", StringBuilderCache.release(sb3));
    }

    public final void e0(VideoItemParams videoItemParams) {
        String aid;
        String aid2;
        String aid3;
        String aid4;
        int awemeType;
        boolean z;
        boolean z2;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        AwemeLiteStruct liteInfoV22;
        AwemeRawAd awemeRawAdLIZIZ;
        int i;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarragePresenter refresh GONE aid=");
        Aweme aweme2 = this.j;
        Long creativeId = null;
        String aid5 = null;
        creativeId = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1384210m12.LJIIJ(StringBuilderCache.release(sb));
        BarrageListView barrageListView = this.f10928m;
        if (barrageListView != null) {
            barrageListView.setVisibility(8);
        }
        BarrageListView barrageListView2 = this.f10928m;
        if (barrageListView2 != null) {
            barrageListView2.LJFF();
        }
        if (!a0()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BarragePresenter refresh NOT in BarrageMode aid=");
            Aweme aweme3 = this.j;
            if (aweme3 != null) {
                aid5 = aweme3.getAid();
            }
            sb2.append(aid5);
            C1384210m12.LJIIJ(StringBuilderCache.release(sb2));
            return;
        }
        IPinchViewModel iPinchViewModel = this.p;
        if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
            return;
        }
        IPinchViewModel iPinchViewModel2 = this.p;
        if (iPinchViewModel2 != null && iPinchViewModel2.XA0()) {
            return;
        }
        BarrageListView barrageListView3 = this.f10928m;
        if (barrageListView3 != null) {
            barrageListView3.setVisibility(0);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("BarragePresenter refresh VISIBLE aid=");
        Aweme aweme4 = this.j;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        } else {
            aid2 = null;
        }
        sb3.append(aid2);
        C1384210m12.LJIIJ(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("awemeId: ");
        Aweme aweme5 = this.j;
        if (aweme5 != null) {
            aid3 = aweme5.getAid();
        } else {
            aid3 = null;
        }
        sb4.append(aid3);
        sb4.append(" videoItemParams: ");
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid4 = aweme.getAid();
        } else {
            aid4 = null;
        }
        sb4.append(aid4);
        sb4.append(" refresh");
        CrashlyticsWrapper.logExcludePoorDevice("BarragePresenter", StringBuilderCache.release(sb4));
        BarrageListView barrageListView4 = this.f10928m;
        if (barrageListView4 != null) {
            C1384110m0s c1384110m0s = new C1384110m0s();
            if (Y()) {
                i = 9;
            } else {
                i = 0;
            }
            c1384110m0s.LIZJ(i);
            c1384110m0s.LJII = this.j;
            c1384110m0s.LIZIZ = videoItemParams;
            barrageListView4.LIZLLL(c1384110m0s);
        }
        C1384180m0z c1384180m0z = this.n;
        if (c1384180m0z == null) {
            return;
        }
        String str = this.h;
        Aweme aweme6 = this.j;
        if (aweme6 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme6)) != null) {
            creativeId = awemeRawAdLIZIZ.getCreativeId();
        }
        Aweme aweme7 = this.j;
        if (aweme7 != null) {
            awemeType = aweme7.getAwemeType();
        } else {
            awemeType = 0;
        }
        boolean zC0 = c0();
        boolean zIsBrowseRecordBarrageEnabled = C19512111Fk.LIZIZ.isBrowseRecordBarrageEnabled();
        Aweme aweme8 = this.j;
        if (aweme8 != null && (liteInfoV22 = aweme8.getLiteInfoV2()) != null) {
            z = liteInfoV22.showCoinTab;
        } else {
            z = false;
        }
        Aweme aweme9 = this.j;
        if (aweme9 != null && (liteInfoV2 = aweme9.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null && awemeLiteInteractionStruct.tabType == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1384180m0z.al1(str, aweme6, creativeId, awemeType, zC0, zIsBrowseRecordBarrageEnabled, z, z2, false);
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        C1318760kJT c1318760kJT;
        C1318760kJT c1318760kJT2;
        QLiveData<Boolean> qLiveData;
        QLiveData<Pair<Boolean, Integer>> qLiveData2;
        C1348190l4w c1348190l4w;
        QLiveData<C1348180l4v> qLiveData3;
        Fragment fragment2;
        C1348190l4w c1348190l4w2;
        QLiveData<C1353540lDZ> qLiveData4;
        QLiveData<C2081007yn> qLiveData5;
        QLiveData<C1672530tW4> qLiveData6;
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<androidx.core.util.Pair<String, Integer>> qLiveData7;
        QLiveData<Boolean> qLiveData8;
        QLiveData<String> qLiveData9;
        QLiveData<Integer> qLiveData10;
        QLiveData<Integer> qLiveData11;
        QLiveData<Integer> qLiveData12;
        QLiveData<Boolean> qLiveData13;
        QLiveData<Boolean> qLiveData14;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData14 = feedItemFragmentVM.b) != null) {
            qLiveData14.observe(fragment, new AObserverS259S0100000_29(this, 95), true);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData13 = feedItemFragmentVM2.T) != null) {
            qLiveData13.observe(fragment, new AObserverS259S0100000_29(this, 96), true);
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData12 = feedItemFragmentVM3.f) != null) {
            qLiveData12.observe(fragment, new AObserverS259S0100000_29(this, 97));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.e;
        if (feedItemFragmentVM4 != null && (qLiveData11 = feedItemFragmentVM4.p6) != null) {
            qLiveData11.observe(fragment, new AObserverS259S0100000_29(this, 98));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.e;
        if (feedItemFragmentVM5 != null && (qLiveData10 = feedItemFragmentVM5.e) != null) {
            qLiveData10.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.0m0j
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Integer num) {
                    final int iIntValue = num.intValue();
                    Handler handlerMain = QExecutor.INSTANCE.main();
                    final BarragePresenter barragePresenter = this.a;
                    handlerMain.post(new Runnable() { // from class: X.0lDX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (iIntValue == 2) {
                                BarrageListView barrageListView = barragePresenter.f10928m;
                                if (barrageListView != null && barrageListView.j) {
                                    barrageListView.LJIIIZ();
                                } else {
                                    BarragePresenter barragePresenter2 = barragePresenter;
                                    barragePresenter2.e0(barragePresenter2.q);
                                }
                            }
                        }
                    });
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.e;
        if (feedItemFragmentVM6 != null && (qLiveData9 = feedItemFragmentVM6.f10066m) != null) {
            qLiveData9.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.0m0k
                @Override // X.AbstractC1321470kNq
                public final void LIZ(String str) {
                    final String data = str;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Handler handlerMain = QExecutor.INSTANCE.main();
                    final BarragePresenter barragePresenter = this.a;
                    handlerMain.post(new Runnable() { // from class: X.0m0E
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BarrageListView barrageListView;
                            BarrageListView barrageListView2;
                            BarrageListView barrageListView3;
                            String str2 = data;
                            int iHashCode = str2.hashCode();
                            if (iHashCode != -2058685350) {
                                if (iHashCode != -1661876786) {
                                    if (iHashCode == 307897710 && str2.equals("startPlayAnimation") && (barrageListView3 = barragePresenter.f10928m) != null) {
                                        Iterator it = ((ArrayList) barrageListView3.g).iterator();
                                        while (it.hasNext()) {
                                            BaseBarrageItemView baseBarrageItemView = (BaseBarrageItemView) it.next();
                                            if (baseBarrageItemView instanceof VideoDescBarrageItemView) {
                                                VideoMusicTitleLayout videoMusicTitleLayout = ((VideoDescBarrageItemView) baseBarrageItemView).z;
                                                if (!videoMusicTitleLayout.o) {
                                                    videoMusicTitleLayout.o = true;
                                                    MarqueeView marqueeView = videoMusicTitleLayout.n;
                                                    if (marqueeView != null) {
                                                        marqueeView.LIZIZ();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (!str2.equals("stopPlayAnimation") || (barrageListView2 = barragePresenter.f10928m) == null) {
                                    return;
                                }
                                Iterator it2 = ((ArrayList) barrageListView2.g).iterator();
                                while (it2.hasNext()) {
                                    BaseBarrageItemView baseBarrageItemView2 = (BaseBarrageItemView) it2.next();
                                    if (baseBarrageItemView2 instanceof VideoDescBarrageItemView) {
                                        VideoMusicTitleLayout videoMusicTitleLayout2 = ((VideoDescBarrageItemView) baseBarrageItemView2).z;
                                        if (!videoMusicTitleLayout2.o) {
                                            return;
                                        }
                                        videoMusicTitleLayout2.o = false;
                                        MarqueeView marqueeView2 = videoMusicTitleLayout2.n;
                                        if (marqueeView2 == null) {
                                            return;
                                        }
                                        marqueeView2.LIZJ();
                                        return;
                                    }
                                }
                                return;
                            }
                            if (!str2.equals("pausePlayAnimation") || (barrageListView = barragePresenter.f10928m) == null) {
                                return;
                            }
                            barrageListView.LJIIIIZZ();
                        }
                    });
                }
            });
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData8 = c1655810t56.f3556m) != null) {
            qLiveData8.observe(fragment, new AObserverS259S0100000_29(this, 99));
        }
        C1655810t56 c1655810t562 = this.f;
        if (c1655810t562 != null && (qLiveData7 = c1655810t562.o) != null) {
            qLiveData7.observe(fragment, new AObserverS259S0100000_29(this, 100));
        }
        C1655810t56 c1655810t563 = this.f;
        if (c1655810t563 != null && (qArchLiveData = c1655810t563.s) != null) {
            qArchLiveData.observe(fragment, new C03F7(new ALambdaS913S0100000_29(this, 380)), true);
        }
        C1655810t56 c1655810t564 = this.f;
        if (c1655810t564 != null && (qLiveData6 = c1655810t564.e) != null) {
            qLiveData6.observe(fragment, new AObserverS259S0100000_29(this, 90));
        }
        C1655810t56 c1655810t565 = this.f;
        if (c1655810t565 != null && (qLiveData5 = c1655810t565.f) != null) {
            qLiveData5.observe(fragment, new AObserverS259S0100000_29(this, 91));
        }
        IPinchViewModel iPinchViewModel = this.p;
        if (iPinchViewModel != null) {
            iPinchViewModel.V30(fragment, new AObjectS166S0100000_29(this, 161));
        }
        if (C19452010wl.LIZIZ.LIZLLL().LJ() && (fragment2 = this.c) != null && (c1348190l4w2 = this.o) != null && (qLiveData4 = c1348190l4w2.a) != null) {
            qLiveData4.observe(fragment2, new AObserverS259S0100000_29(this, 92));
        }
        Fragment fragment3 = this.c;
        if (fragment3 != null && (c1348190l4w = this.o) != null && (qLiveData3 = c1348190l4w.b) != null) {
            qLiveData3.observe(fragment3, new AObserverS259S0100000_29(this, 93));
        }
        if (C8244033v.LIZ()) {
            FeedItemFragmentVM feedItemFragmentVM7 = this.e;
            if (feedItemFragmentVM7 != null && (qLiveData2 = feedItemFragmentVM7.Q4) != null) {
                qLiveData2.observe(fragment, new AObserverS235S0100000_1(this, 25));
            }
            FeedItemFragmentVM feedItemFragmentVM8 = this.e;
            if (feedItemFragmentVM8 != null && (qLiveData = feedItemFragmentVM8.v6) != null) {
                qLiveData.observe(fragment, new AObserverS235S0100000_1(this, 26));
            }
            VideoItemParams videoItemParams = this.d;
            if (videoItemParams != null && (c1318760kJT2 = videoItemParams.mDataCenter) != null) {
                c1318760kJT2.al1("key_last_read_view_dismiss", new AObserverS259S0100000_29(this, 101), false);
            }
        }
        VideoItemParams videoItemParams2 = this.d;
        if (videoItemParams2 != null && (c1318760kJT = videoItemParams2.mDataCenter) != null) {
            c1318760kJT.al1("update_feeds_anchor", new AObserverS259S0100000_29(this, 94), false);
        }
    }

    @Subscribe
    public final void onCommentEvent(C1051100dLl event) {
        String aid;
        String authorUid;
        List<Comment> replyComments;
        Comment comment;
        User user;
        User user2;
        String aid2;
        String aid3;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        String str = "";
        int currentPosition = 0;
        String aid4 = null;
        if (i != 3) {
            if (i == 4) {
                try {
                    Object obj = event.LIZIZ;
                    if (obj instanceof Object[]) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<*>");
                        Object[] objArr = (Object[]) obj;
                        if (objArr.length != 2) {
                            return;
                        }
                        Object obj2 = objArr[0];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj2;
                        Aweme aweme = this.j;
                        if (aweme != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (!TextUtils.equals(str2, aid2) || !this.s) {
                            return;
                        }
                        Object obj3 = objArr[1];
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str3 = (String) obj3;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" mIsSelected ");
                        sb.append(this.s);
                        sb.append(" aid ");
                        Aweme aweme2 = this.j;
                        if (aweme2 != null) {
                            aid4 = aweme2.getAid();
                        }
                        sb.append(aid4);
                        sb.append(" cid ");
                        sb.append(str3);
                        StringBuilderCache.release(sb);
                        C1384180m0z c1384180m0z = this.n;
                        if (c1384180m0z != null) {
                            String str4 = this.h;
                            Aweme aweme3 = this.j;
                            if (aweme3 != null && (aid3 = aweme3.getAid()) != null) {
                                str = aid3;
                            }
                            c1384180m0z.Zk1(str4, str, str3);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.q.bar10", "ocom1e", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            return;
        }
        try {
            Object obj4 = event.LIZIZ;
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Array<kotlin.Any>");
            Object[] objArr2 = (Object[]) obj4;
            if (objArr2.length != 2) {
                return;
            }
            Object obj5 = objArr2[0];
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
            String str5 = (String) obj5;
            Aweme aweme4 = this.j;
            if (aweme4 != null) {
                aid = aweme4.getAid();
            } else {
                aid = null;
            }
            if (!TextUtils.equals(str5, aid) || !this.s) {
                return;
            }
            Object obj6 = objArr2[1];
            Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.model.Comment");
            Comment comment2 = (Comment) obj6;
            if (comment2 != null && (comment2.getEmoji() != null || C1044620dBJ.LJJI(comment2) || C1044620dBJ.LJJJJL(comment2) || C1044620dBJ.LJJIJIIJI(comment2))) {
                return;
            }
            String replyToUserId = comment2.getReplyToUserId();
            Aweme aweme5 = this.j;
            if (aweme5 != null) {
                authorUid = aweme5.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (Intrinsics.areEqual(replyToUserId, authorUid)) {
                Aweme aweme6 = this.j;
                if (aweme6 == null || (user2 = aweme6.getAuthor()) == null) {
                    user2 = new User();
                }
                comment2.setReplyToUserName(UserNameUtils.LIZIZ(user2, ""));
            }
            String replyToUserName = comment2.getReplyToUserName();
            if ((replyToUserName == null || replyToUserName.length() == 0) && (replyComments = comment2.getReplyComments()) != null && (comment = (Comment) CollectionsKt___CollectionsKt.firstOrNull((List) replyComments)) != null && (user = comment.getUser()) != null) {
                comment2.setReplyToUserName(UserNameUtils.LIZIZ(user, ""));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" mIsSelected ");
            sb2.append(this.s);
            sb2.append(" aid ");
            Aweme aweme7 = this.j;
            if (aweme7 != null) {
                aid4 = aweme7.getAid();
            }
            sb2.append(aid4);
            sb2.append(" cid ");
            Object obj7 = objArr2[1];
            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.model.Comment");
            sb2.append(((Comment) obj7).getCid());
            StringBuilderCache.release(sb2);
            C1384110m0s c1384110m0s = new C1384110m0s();
            c1384110m0s.LIZJ(1);
            c1384110m0s.LJII(comment2);
            Aweme aweme8 = this.j;
            c1384110m0s.LJII = aweme8;
            C1384180m0z c1384180m0z2 = this.n;
            if (c1384180m0z2 != null) {
                String str6 = this.h;
                BarrageListView barrageListView = this.f10928m;
                if (barrageListView != null) {
                    currentPosition = barrageListView.getCurrentPosition();
                }
                c1384180m0z2.Yk1(str6, aweme8, c1384110m0s, currentPosition, a0());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.int1.bar.q.bar10", "ocom1e", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public final void b0(User user, String str) {
        String aid;
        if (user == null) {
            return;
        }
        DislikeEvent dislikeEvent = new DislikeEvent();
        dislikeEvent.LIZJ = this.h;
        Aweme aweme = this.j;
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        dislikeEvent.LJJIIJZLJL = aid;
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        dislikeEvent.LJJJJZ = authorUid;
        dislikeEvent.LJJJLIIL = C16EO.LJJIJ(this.j);
        dislikeEvent.LJJJJZI = str;
        dislikeEvent.LIZ(new C03CW(this.j));
        dislikeEvent.post();
    }

    public final void W(int i, User user, String str) {
        if (!C10W6.LJJ(user.getUid())) {
            EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
            String str2 = this.h;
            enterPersonalDetailEvent.LIZJ = str2;
            enterPersonalDetailEvent.LLIIJI = str2;
            enterPersonalDetailEvent.LJJJJZ(this.j);
            enterPersonalDetailEvent.LJJLI = user.getUid();
            enterPersonalDetailEvent.LJJJJIZL(str);
            enterPersonalDetailEvent.post();
            Context context = this.a;
            if (context != null) {
                String str3 = this.h;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/profile");
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("uid", user.getUid());
                c0vss.LIZ.putString("sec_user_id", user.getSecUid());
                c0vss.LIZ.putString("enter_from", str3);
                c0vss.LIZ.putString("enter_from_request_id", user.getRequestId());
                c0vss.LIZ.putInt("follow_from_type_pre", i);
                c0vss.LIZ.putString("previous_recommend_reason", user.getRecommendReason());
                smartRouteBuildRoute.withParam(c0vss.LIZ);
                smartRouteBuildRoute.open();
            }
        }
    }
}
