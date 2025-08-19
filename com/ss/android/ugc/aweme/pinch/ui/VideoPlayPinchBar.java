package com.ss.android.ugc.aweme.pinch.ui;

import X.AbstractC1072460duD;
import X.C0XNL;
import X.C1020003s3;
import X.C1075890dzk;
import X.C1076240e0J;
import X.C1655700t4v;
import X.C1655810t56;
import X.C1658270t94;
import X.C16EO;
import X.C1B2O;
import X.InterfaceC1657860t8P;
import X.InterfaceC1658440t9L;
import X.InterfaceC1659530tB6;
import X.ViewOnTouchListenerC2204408db;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS80S0200000_24;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoPlayPinchBar extends AbstractC1072460duD {
    public IPinchViewModel g;
    public final AObjectS80S0200000_24 h;

    private final String getMultiProgressBarStr() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        InterfaceC1658440t9L interfaceC1658440t9LFeedStoryContext;
        C1658270t94 pinchParams = getPinchParams();
        if (pinchParams != null && (interfaceC1659530tB6 = pinchParams.LJIIZILJ) != null && (interfaceC1658440t9LFeedStoryContext = interfaceC1659530tB6.feedStoryContext()) != null && interfaceC1658440t9LFeedStoryContext.LJII()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    private final Aweme getWrappedOriginAweme() {
        C1658270t94 pinchParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        InterfaceC1658440t9L interfaceC1658440t9LFeedStoryContext;
        if (!LIZIZ() || (pinchParams = getPinchParams()) == null || (interfaceC1659530tB6 = pinchParams.LJIIZILJ) == null || (interfaceC1658440t9LFeedStoryContext = interfaceC1659530tB6.feedStoryContext()) == null) {
            return null;
        }
        return interfaceC1658440t9LFeedStoryContext.LJ();
    }

    public final boolean LIZIZ() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        InterfaceC1658440t9L interfaceC1658440t9LFeedStoryContext;
        C1658270t94 pinchParams = getPinchParams();
        if (pinchParams != null && (interfaceC1659530tB6 = pinchParams.LJIIZILJ) != null && (interfaceC1658440t9LFeedStoryContext = interfaceC1659530tB6.feedStoryContext()) != null) {
            return interfaceC1658440t9LFeedStoryContext.LJII();
        }
        return false;
    }

    private final InterfaceC1657860t8P getStoryFeedViewModel() {
        Fragment parentFragment;
        String str;
        Fragment fragment;
        C1658270t94 pinchParams = getPinchParams();
        if (pinchParams != null && (fragment = pinchParams.LIZIZ) != null) {
            parentFragment = fragment.getParentFragment();
        } else {
            parentFragment = null;
        }
        if (!(parentFragment instanceof C1B2O) || parentFragment == null) {
            return null;
        }
        IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
        C1658270t94 pinchParams2 = getPinchParams();
        if (pinchParams2 == null || (str = pinchParams2.LJ) == null) {
            str = "";
        }
        return familiarStoryService.LJIILLIIL(parentFragment, str);
    }

    private final List<Aweme> getStoryList() {
        InterfaceC1657860t8P storyFeedViewModel = getStoryFeedViewModel();
        String storyWrappedAwemeId = null;
        if (LIZIZ()) {
            if (storyFeedViewModel == null) {
                return null;
            }
            Aweme aweme = getAweme();
            if (aweme != null) {
                storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
            }
            return storyFeedViewModel.MG(storyFeedViewModel.Y01(storyWrappedAwemeId));
        }
        Aweme aweme2 = getAweme();
        if (aweme2 == null) {
            return null;
        }
        return CollectionsKt__CollectionsKt.mutableListOf(aweme2);
    }

    @Override // X.AbstractC1072460duD, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.VideoPlayPinchBar", "com_ss_android_ugc_aweme_pinch_ui_VideoPlayPinchBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(C1075890dzk c1075890dzk) {
        Aweme awemeHk;
        C1658270t94 pinchParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        C1655810t56 feedFamiliarVM;
        QLiveData<C1075890dzk> qLiveData;
        Object obj = c1075890dzk.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.story.model.StoryProgressParams");
        C1076240e0J c1076240e0J = (C1076240e0J) obj;
        InterfaceC1657860t8P storyFeedViewModel = getStoryFeedViewModel();
        Aweme wrappedOriginAweme = getWrappedOriginAweme();
        String aid = null;
        if (storyFeedViewModel != null) {
            awemeHk = storyFeedViewModel.hk(c1076240e0J.LIZ, wrappedOriginAweme);
        } else {
            awemeHk = null;
        }
        if (awemeHk != null) {
            aid = awemeHk.getAid();
        }
        if (C1020003s3.LIZ(aid, c1076240e0J.LIZJ) && (pinchParams = getPinchParams()) != null && (interfaceC1659530tB6 = pinchParams.LJIIZILJ) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (feedFamiliarVM = currentViewHolderP.getFeedFamiliarVM()) != null && (qLiveData = feedFamiliarVM.b) != null) {
            qLiveData.setValue(c1075890dzk);
        }
    }

    public final void LIZJ(String str) {
        String str2;
        int i;
        int iIntValue;
        int i2;
        String mixId;
        String seriesId;
        Integer num;
        FeedPlayerContext feedPlayerContext;
        C1658270t94 pinchParams = getPinchParams();
        Object objValueOf = "";
        if (pinchParams == null || (str2 = pinchParams.LJ) == null) {
            str2 = "";
        }
        C1658270t94 pinchParams2 = getPinchParams();
        int i3 = 1;
        if (pinchParams2 != null && (feedPlayerContext = pinchParams2.LJIILLIIL) != null && feedPlayerContext.LJIJI(getAweme())) {
            i = 1;
        } else {
            i = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(getAweme()));
        Aweme aweme = getAweme();
        String aid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            objValueOf = Integer.valueOf(aweme2.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", objValueOf);
        Aweme aweme3 = getAweme();
        if (aweme3 != null && (num = aweme3.duration) != null && num.intValue() > 0) {
            iIntValue = num.intValue() / 1000;
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("item_duration", iIntValue);
        Aweme aweme4 = getAweme();
        if (aweme4 != null && (seriesId = aweme4.getSeriesId()) != null && seriesId.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
        }
        Aweme aweme5 = getAweme();
        if (aweme5 != null && (mixId = aweme5.getMixId()) != null && mixId.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("compilation_id", mixId);
        }
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("is_pause", i);
        eventMapBuilderNewBuilder.appendParam("is_multi", getMultiProgressBarStr());
        eventMapBuilderNewBuilder.appendParam("bar_type", "PinchProgress");
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", "0");
        IPinchViewModel iPinchViewModel = this.g;
        if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("pinch_zoom", i2);
        IPinchViewModel iPinchViewModel2 = this.g;
        if (iPinchViewModel2 == null || !iPinchViewModel2.Eg1()) {
            i3 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_clear", i3);
        eventMapBuilderNewBuilder.appendParam("to_status", "5");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_progress_bar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.ui.VideoPlayPinchBar", "com.ss.android.ugc.aweme.pinch.ui.VideoPlayPinchBar", "mobClickProgressBar", "(Ljava/lang/String;)V", "0");
    }

    public final void LIZLLL(int i) {
        FeedPlayerContext feedPlayerContext;
        C1658270t94 pinchParams;
        Aweme aweme;
        Video video;
        int iCurrentPosition;
        FeedPlayerContext feedPlayerContext2;
        C1658270t94 pinchParams2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        QLiveData<Pair<Float, String>> qLiveData;
        Aweme aweme2;
        String aid;
        C1658270t94 pinchParams3;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        IFeedViewHolder currentViewHolderP2;
        FeedItemFragmentVM feedVM2;
        QLiveData<Pair<Float, String>> qLiveData2;
        Aweme aweme3;
        String aid2;
        C1658270t94 pinchParams4;
        InterfaceC1659530tB6 interfaceC1659530tB63;
        IFeedViewHolder currentViewHolderP3;
        FeedItemFragmentVM feedVM3;
        QLiveData<Pair<Float, String>> qLiveData3;
        Aweme aweme4;
        String aid3;
        C1658270t94 pinchParams5;
        InterfaceC1659530tB6 interfaceC1659530tB64;
        IFeedViewHolder currentViewHolderP4;
        FeedItemFragmentVM feedVM4;
        QLiveData<Pair<Float, String>> qLiveData4;
        Aweme aweme5;
        String aid4;
        Function0<Boolean> function0;
        FeedPlayerContext feedPlayerContext3;
        FeedPlayerContext feedPlayerContext4;
        C1658270t94 pinchParams6;
        Aweme aweme6;
        Video video2;
        int iCurrentPosition2;
        int iVq;
        Aweme aweme7;
        String aid5;
        int iVq2;
        Aweme aweme8;
        String aid6;
        int iVq3;
        Aweme aweme9;
        String aid7;
        FeedPlayerContext feedPlayerContext5;
        Aweme aweme10;
        if (getAweme() == null) {
            return;
        }
        boolean zLJIJJ = false;
        String str = "";
        Aweme aweme11 = null;
        String storyWrappedAwemeId = null;
        if (LIZIZ()) {
            int i2 = i * 1000;
            C1658270t94 pinchParams7 = getPinchParams();
            if (pinchParams7 != null && (feedPlayerContext4 = pinchParams7.LJIILLIIL) != null && (pinchParams6 = getPinchParams()) != null && (aweme6 = pinchParams6.LJII) != null && (video2 = aweme6.getVideo()) != null) {
                int duration = video2.getDuration();
                C1658270t94 pinchParams8 = getPinchParams();
                if (pinchParams8 != null && (feedPlayerContext5 = pinchParams8.LJIILLIIL) != null) {
                    C1658270t94 pinchParams9 = getPinchParams();
                    if (pinchParams9 != null) {
                        aweme10 = pinchParams9.LJII;
                    } else {
                        aweme10 = null;
                    }
                    iCurrentPosition2 = feedPlayerContext5.currentPosition(aweme10);
                } else {
                    iCurrentPosition2 = 0;
                }
                int i3 = duration - iCurrentPosition2;
                if (i2 > 0) {
                    if (i3 >= i2) {
                        float f = ((iCurrentPosition2 + i2) * 100.0f) / duration;
                        if (!this.e) {
                            InterfaceC1657860t8P storyFeedViewModel = getStoryFeedViewModel();
                            if (storyFeedViewModel != null) {
                                iVq3 = storyFeedViewModel.Vq(getWrappedOriginAweme());
                            } else {
                                iVq3 = 0;
                            }
                            C1658270t94 pinchParams10 = getPinchParams();
                            if (pinchParams10 != null && (aweme9 = pinchParams10.LJII) != null && (aid7 = aweme9.getAid()) != null) {
                                str = aid7;
                            }
                            LJ(new C1075890dzk("on_progress_update", new C1076240e0J(iVq3, 0, f, str)));
                        }
                        feedPlayerContext4.LJJIIZ(f);
                        return;
                    }
                    IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
                    if (familiarStoryService.LJ()) {
                        familiarStoryService.LIZLLL(false);
                    }
                    IPinchViewModel iPinchViewModel = this.g;
                    if (iPinchViewModel == null) {
                        return;
                    }
                    C1655700t4v c1655700t4v = new C1655700t4v();
                    c1655700t4v.LIZ = 1;
                    Aweme aweme12 = getAweme();
                    if (aweme12 != null) {
                        storyWrappedAwemeId = aweme12.getStoryWrappedAwemeId();
                    }
                    c1655700t4v.LIZIZ = storyWrappedAwemeId;
                    iPinchViewModel.Ig1(c1655700t4v);
                    return;
                }
                if (i2 >= 0) {
                    return;
                }
                if (iCurrentPosition2 >= Math.abs(i2)) {
                    float f2 = ((iCurrentPosition2 + i2) * 100.0f) / duration;
                    if (!this.e) {
                        InterfaceC1657860t8P storyFeedViewModel2 = getStoryFeedViewModel();
                        if (storyFeedViewModel2 != null) {
                            iVq2 = storyFeedViewModel2.Vq(getWrappedOriginAweme());
                        } else {
                            iVq2 = 0;
                        }
                        C1658270t94 pinchParams11 = getPinchParams();
                        if (pinchParams11 != null && (aweme8 = pinchParams11.LJII) != null && (aid6 = aweme8.getAid()) != null) {
                            str = aid6;
                        }
                        LJ(new C1075890dzk("on_progress_update", new C1076240e0J(iVq2, 0, f2, str)));
                    }
                    feedPlayerContext4.LJJIIZ(f2);
                    return;
                }
                if (!this.e) {
                    InterfaceC1657860t8P storyFeedViewModel3 = getStoryFeedViewModel();
                    if (storyFeedViewModel3 != null) {
                        iVq = storyFeedViewModel3.Vq(getWrappedOriginAweme());
                    } else {
                        iVq = 0;
                    }
                    C1658270t94 pinchParams12 = getPinchParams();
                    if (pinchParams12 != null && (aweme7 = pinchParams12.LJII) != null && (aid5 = aweme7.getAid()) != null) {
                        str = aid5;
                    }
                    LJ(new C1075890dzk("on_progress_update", new C1076240e0J(iVq, 0, 0.0f, str)));
                }
                feedPlayerContext4.LJJIIZ(0.0f);
                return;
            }
            return;
        }
        int i4 = i * 1000;
        C1658270t94 pinchParams13 = getPinchParams();
        if (pinchParams13 == null || (feedPlayerContext = pinchParams13.LJIILLIIL) == null || (pinchParams = getPinchParams()) == null || (aweme = pinchParams.LJII) == null || (video = aweme.getVideo()) == null) {
            return;
        }
        int duration2 = video.getDuration();
        C1658270t94 pinchParams14 = getPinchParams();
        if (pinchParams14 != null && (feedPlayerContext3 = pinchParams14.LJIILLIIL) != null) {
            C1658270t94 pinchParams15 = getPinchParams();
            if (pinchParams15 != null) {
                aweme11 = pinchParams15.LJII;
            }
            iCurrentPosition = feedPlayerContext3.currentPosition(aweme11);
        } else {
            iCurrentPosition = 0;
        }
        int i5 = duration2 - iCurrentPosition;
        C1658270t94 pinchParams16 = getPinchParams();
        if (pinchParams16 != null && (function0 = pinchParams16.LJJIIJZLJL) != null && function0.invoke().booleanValue()) {
            zLJIJJ = true;
        } else {
            C1658270t94 pinchParams17 = getPinchParams();
            if (pinchParams17 != null && (feedPlayerContext2 = pinchParams17.LJIILLIIL) != null) {
                zLJIJJ = feedPlayerContext2.LJIJJ();
            }
        }
        if (i4 > 0) {
            if (i5 >= i4) {
                float f3 = ((iCurrentPosition + i4) * 100.0f) / duration2;
                if (!zLJIJJ && (pinchParams5 = getPinchParams()) != null && (interfaceC1659530tB64 = pinchParams5.LJIIZILJ) != null && (currentViewHolderP4 = interfaceC1659530tB64.getCurrentViewHolderP()) != null && (feedVM4 = currentViewHolderP4.getFeedVM()) != null && (qLiveData4 = feedVM4.v2) != null) {
                    Float fValueOf = Float.valueOf(f3);
                    C1658270t94 pinchParams18 = getPinchParams();
                    if (pinchParams18 != null && (aweme5 = pinchParams18.LJII) != null && (aid4 = aweme5.getAid()) != null) {
                        str = aid4;
                    }
                    qLiveData4.setValue(new Pair<>(fValueOf, str));
                }
                feedPlayerContext.LJJIIZ(f3);
                return;
            }
            feedPlayerContext.LJJIIZ(0.0f);
            if (zLJIJJ || (pinchParams4 = getPinchParams()) == null || (interfaceC1659530tB63 = pinchParams4.LJIIZILJ) == null || (currentViewHolderP3 = interfaceC1659530tB63.getCurrentViewHolderP()) == null || (feedVM3 = currentViewHolderP3.getFeedVM()) == null || (qLiveData3 = feedVM3.v2) == null) {
                return;
            }
            Float fValueOf2 = Float.valueOf(0.0f);
            C1658270t94 pinchParams19 = getPinchParams();
            if (pinchParams19 != null && (aweme4 = pinchParams19.LJII) != null && (aid3 = aweme4.getAid()) != null) {
                str = aid3;
            }
            qLiveData3.setValue(new Pair<>(fValueOf2, str));
            return;
        }
        if (i4 >= 0) {
            return;
        }
        if (iCurrentPosition >= Math.abs(i4)) {
            float f4 = ((iCurrentPosition + i4) * 100.0f) / duration2;
            if (!zLJIJJ && (pinchParams3 = getPinchParams()) != null && (interfaceC1659530tB62 = pinchParams3.LJIIZILJ) != null && (currentViewHolderP2 = interfaceC1659530tB62.getCurrentViewHolderP()) != null && (feedVM2 = currentViewHolderP2.getFeedVM()) != null && (qLiveData2 = feedVM2.v2) != null) {
                Float fValueOf3 = Float.valueOf(f4);
                C1658270t94 pinchParams20 = getPinchParams();
                if (pinchParams20 != null && (aweme3 = pinchParams20.LJII) != null && (aid2 = aweme3.getAid()) != null) {
                    str = aid2;
                }
                qLiveData2.setValue(new Pair<>(fValueOf3, str));
            }
            feedPlayerContext.LJJIIZ(f4);
            return;
        }
        if (!zLJIJJ && (pinchParams2 = getPinchParams()) != null && (interfaceC1659530tB6 = pinchParams2.LJIIZILJ) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.v2) != null) {
            Float fValueOf4 = Float.valueOf(0.0f);
            C1658270t94 pinchParams21 = getPinchParams();
            if (pinchParams21 != null && (aweme2 = pinchParams21.LJII) != null && (aid = aweme2.getAid()) != null) {
                str = aid;
            }
            qLiveData.setValue(new Pair<>(fValueOf4, str));
        }
        feedPlayerContext.LJJIIZ(0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayPinchBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMRootView(), R.id.bl__res_0x7f0a0ecd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMRootView(), R.id.jh7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = new AObjectS80S0200000_24(this, context, 14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMRootView(), new View.OnClickListener() { // from class: X.04hO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1208704hO.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1208704hO viewOnClickListenerC1208704hO, View view) {
                String simpleName;
                viewOnClickListenerC1208704hO.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1208704hO.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.VideoPlayPinchBar$1", "com_ss_android_ugc_aweme_pinch_ui_VideoPlayPinchBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3344));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 3345));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
    }
}
