package com.ss.android.ugc.aweme.collection;

import X.C086800Ed;
import X.C112J;
import X.C112K;
import X.C1341050ktQ;
import X.C1341130ktY;
import X.C144W;
import X.C1655810t56;
import X.C1ISK;
import X.C21629519e6;
import X.C2265751DfW;
import X.C792950Uws;
import X.InterfaceC1341310ktq;
import X.InterfaceC1658650t9g;
import X.InterfaceC1690940tzl;
import X.InterfaceC792710UwU;
import X.InterfaceC861103Hy;
import X.InterfaceC966010b8W;
import Y.ACListenerS42S0100000_4;
import Y.AObserverS238S0100000_4;
import Y.AObserverS258S0100000_28;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.collect.CollectGuideTrigger;
import com.ss.android.ugc.aweme.feed.experiment.FeedRightActionOptAB;
import com.ss.android.ugc.aweme.feed.experiment.ProfileCollectGuideExperiment;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.genre.CollectPadUISizeManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.FeedRightMenuEnlargeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.zoominsizemanager.CollectUISizeManager;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.feed.utils.ProfileCollectGuideHelper;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class FeedCollectPresenterV2 extends IExtendBusinessFeedAsyncPresenter<InterfaceC1690940tzl, InterfaceC966010b8W> {
    public static long G = -1;
    public static final Map<String, Float> H = new LinkedHashMap();
    public static final Map<String, Float> I = new LinkedHashMap();
    public boolean A;
    public FeedCollectPresenterV2$initCollectView$2$2 D;
    public LongTouchListener E;
    public FeedItemFragmentVM F;
    public final InterfaceC792710UwU x;
    public boolean z;
    public final C144W y = new C144W();
    public final Lazy B = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 86));
    public final List<Function0<Unit>> C = new ArrayList();

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC1690940tzl> LJJJJ() {
        return InterfaceC1690940tzl.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC966010b8W> LJJJJI() {
        return InterfaceC966010b8W.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final InterfaceC861103Hy LJJJIL() {
        return new InterfaceC1690940tzl() { // from class: X.0e1k
            @Override // X.InterfaceC1690940tzl
            public final void x() {
                try {
                    View viewLJJIJL = this.a.getQuery().LJIIJ(R.id.d68).LJJIJL();
                    if (viewLJJIJL != null) {
                        viewLJJIJL.performClick();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.FeedCollectPresenterV2$createAbility$1", "performCollectClick", "java/lang/Exception", ProfileManager.VERSION);
                    FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("collect click failed, error = ");
                    sb.append(e);
                    feedCommonLogger.e("FeedCollectPresenterV2", StringBuilderCache.release(sb), null);
                }
            }
        };
    }

    public final CollectClient<C1341050ktQ, C1341130ktY, FeedCollectView, CollectsResponse> LJJJJLI() {
        return (CollectClient) this.B.getValue();
    }

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        Iterator<Function0<Unit>> it = this.C.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        ((ArrayList) this.C).clear();
        EventBusWrapper.unregister(this);
        C144W c144w = this.y;
        c144w.getClass();
        EventBusWrapper.unregister(c144w);
    }

    @Override // X.C1348700l5l
    public final void LJJIJIL(VideoItemParams videoItemParams) {
        super.LJJIJIL(videoItemParams);
    }

    public FeedCollectPresenterV2(InterfaceC792710UwU interfaceC792710UwU) {
        this.x = interfaceC792710UwU;
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Pair<Float, String>> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM == null) {
            return;
        }
        this.F = feedItemFragmentVM;
        C1655810t56 c1655810t56 = (C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment);
        FeedItemFragmentVM feedItemFragmentVM2 = this.F;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.v2) != null) {
            qLiveData2.observe(fragment, new AObserverS238S0100000_4(this, 16));
        }
        c1655810t56.B.observe(fragment, new AObserverS258S0100000_28(this, 6));
        FeedItemFragmentVM feedItemFragmentVM3 = this.F;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.b) != null) {
            C792950Uws.LIZIZ(qLiveData, fragment, this.f, new Observer() { // from class: X.0l5e
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (!((Boolean) obj).booleanValue()) {
                        C19270310Kk.LIZIZ.LJIIL();
                        C19512111Fk.LIZIZ.onFeedItemUnselected();
                    }
                }
            });
        }
    }

    public final void LJJJJLL(String str) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (str != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.d6d)) != null) {
            PopViewManager.LJIIIIZZ(getQContext().lifecycleOwner(), new String[]{"CollectGuideTrigger"}, new ALambdaS859S0100000_28(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 88));
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, getQContext().context(), getQContext().lifecycleOwner()), CollectGuideTrigger.LIZ);
            this.z = true;
            ProfileCollectGuideHelper.LIZ.getClass();
            Keva kevaLIZIZ = ProfileCollectGuideHelper.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has_show_");
            sb.append(str);
            kevaLIZIZ.storeBoolean(ProfileCollectGuideHelper.LIZ(StringBuilderCache.release(sb)), true);
            ProfileCollectGuideHelper.LIZIZ().storeLong(ProfileCollectGuideHelper.LIZ("last_guide_bubble_show_timestamp"), System.currentTimeMillis());
            ProfileCollectGuideHelper.LIZIZ().storeInt(ProfileCollectGuideHelper.LIZ("total_show_times"), ProfileCollectGuideHelper.LIZIZ().getInt(ProfileCollectGuideHelper.LIZ("total_show_times"), 0) + 1);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
            eventMapBuilderNewBuilder.appendParam("group_id", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2", "com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2", "showCollectGuideBubble", "(Ljava/lang/String;)V", "0");
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        final View viewLJJIJL;
        if (videoItemParams == null) {
            return;
        }
        EventBusWrapper.register(this);
        C144W c144w = this.y;
        c144w.getClass();
        EventBusWrapper.register(c144w);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return;
        }
        this.z = false;
        CollectClient<C1341050ktQ, C1341130ktY, FeedCollectView, CollectsResponse> collectClientLJJJJLI = LJJJJLI();
        AsyncQuery query = getQuery();
        InterfaceC792710UwU interfaceC792710UwU = this.x;
        if (interfaceC792710UwU != null) {
            interfaceC792710UwU.LIZ();
        }
        FeedCollectView feedCollectView = new FeedCollectView(query, aweme, null, null);
        if (!C2265751DfW.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZJ()) {
            feedCollectView.setTextSize(CollectUISizeManager.Companion.LIZ());
        } else {
            feedCollectView.setTextSize(CollectPadUISizeManager.Companion.LIZ(feedCollectView.context()));
        }
        feedCollectView.setShadow(this.h.isAd());
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        if (interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJIIL(this.h)) {
            MomentService.INSTANCE.LJJJI().LIZIZ();
        }
        getQuery().LJJ(new ALambdaS553S0200000_28(feedCollectView, this, 22));
        C1341130ktY c1341130ktY = new C1341130ktY(aweme);
        String mEventType = this.i;
        Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
        collectClientLJJJJLI.LIZ(feedCollectView, c1341130ktY, mEventType, "feed_button", getQContext().lifecycleOwner());
        aweme.isCollected();
        LJJJJLI().LJ(new InterfaceC1341310ktq() { // from class: X.0kuO
            @Override // X.InterfaceC1341310ktq
            public final void LIZ(InterfaceC1340790kt0 collectData, ICollectEventManager.CollectEventReason reason, String from) {
                QLiveData<Boolean> qLiveData;
                boolean z;
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(from, "from");
                FeedItemFragmentVM feedItemFragmentVM = this.a.F;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.x4) != null) {
                    if (reason == ICollectEventManager.CollectEventReason.COLLECT_SUCCESS) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qLiveData.postValue(Boolean.valueOf(z));
                }
            }
        });
        CollectClient<C1341050ktQ, C1341130ktY, FeedCollectView, CollectsResponse> collectClientLJJJJLI2 = LJJJJLI();
        ALambdaS961S0100000_24 aLambdaS961S0100000_24 = new ALambdaS961S0100000_24(this, 7);
        collectClientLJJJJLI2.getClass();
        collectClientLJJJJLI2.LJIJJ = aLambdaS961S0100000_24;
        CollectClient<C1341050ktQ, C1341130ktY, FeedCollectView, CollectsResponse> collectClientLJJJJLI3 = LJJJJLI();
        ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(this, 133);
        collectClientLJJJJLI3.getClass();
        collectClientLJJJJLI3.LJIJJLI = aLambdaS908S0100000_24;
        ((ArrayList) this.C).add(LJJJJLI().LJFF(new FeedCollectPresenterV2$initClient$5(this)));
        ((ArrayList) this.C).add(new ALambdaS859S0100000_28(this, 87));
        getQuery().LJJ(new ALambdaS298S0300000_24(this, aweme, view, 4));
        if (LeftHandEnlargeAb.LIZIZ("favorite") && LeftHandEnlargeAb.LIZ(this.g) && (viewLJJIJL = getQuery().LJIIJ(R.id.d68).LJIJJLI().LJJIJL()) != null) {
            final boolean zLIZIZ = FeedRightMenuEnlargeHelper.LIZIZ();
            Runnable runnable = new Runnable() { // from class: X.0l5f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (zLIZIZ || (FeedRightActionOptAB.LIZ() && this.h.isAd())) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, new ACListenerS42S0100000_4(this, 178));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewLJJIJL, this.D);
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLJJIJL, this.E);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, null);
                        viewLJJIJL.setClickable(false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewLJJIJL, null);
                        viewLJJIJL.setLongClickable(false);
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLJJIJL, null);
                    }
                }
            };
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                runnable.run();
            } else {
                TimonTransmit.android_view_View_post(viewLJJIJL, runnable);
            }
        }
    }

    public final void LJJJJL(Float f, String str) {
        Aweme aweme;
        ExtraInfoModel extraInfoModel;
        IFeedDataContext iFeedDataContextFeedDataContext;
        int awemePosition;
        Video video;
        long j;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && ((Number) ProfileCollectGuideExperiment.LIZ.getValue()).intValue() != 0) {
            ProfileCollectGuideHelper.LIZ.getClass();
            if (str != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Keva kevaLIZIZ = ProfileCollectGuideHelper.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has_show_");
                sb.append(str);
                if (!kevaLIZIZ.getBoolean(ProfileCollectGuideHelper.LIZ(StringBuilderCache.release(sb)), false) && jCurrentTimeMillis - ProfileCollectGuideHelper.LIZIZ().getLong(ProfileCollectGuideHelper.LIZ("last_collect_timestamp"), 0L) >= 259200000 && jCurrentTimeMillis - ProfileCollectGuideHelper.LIZIZ().getLong(ProfileCollectGuideHelper.LIZ("last_guide_bubble_show_timestamp"), 0L) >= C086800Ed.LIZ * 3600000 && !ProfileCollectGuideHelper.LIZIZ().getBoolean(ProfileCollectGuideHelper.LIZ("has_revisit"), false) && ProfileCollectGuideHelper.LIZIZ().getInt(ProfileCollectGuideHelper.LIZ("total_show_times"), 0) < 2 && jCurrentTimeMillis - ProfileCollectGuideHelper.LIZIZ().getLong(ProfileCollectGuideHelper.LIZ("collect_click_conversion_success"), 0L) > 2592000000L && TextUtils.equals(str, aweme.getAid()) && f != null && (extraInfoModel = aweme.getExtraInfoModel()) != null && extraInfoModel.getShouldShowCollectGuideBubble() == 1 && AccountProxyService.userService().isLogin() && (awemePosition = (iFeedDataContextFeedDataContext = this.g.mFeedContext.feedDataContext()).getAwemePosition(str)) >= 3 && awemePosition == iFeedDataContextFeedDataContext.getCurrentPosition()) {
                    if (C21629519e6.LJJJJI(aweme)) {
                        List<ImageUrlStruct> list = aweme.images;
                        if (list != null) {
                            int size = list.size();
                            if (size >= 6) {
                                if (Intrinsics.areEqual(f, 5.0f)) {
                                    LJJJJLL(str);
                                    return;
                                }
                                return;
                            } else {
                                if (!Intrinsics.areEqual(f, size - 1)) {
                                    return;
                                }
                                LJJJJLL(str);
                                return;
                            }
                        }
                        return;
                    }
                    if (!C21629519e6.LJJLIIJ(aweme) || (video = aweme.getVideo()) == null) {
                        return;
                    }
                    int duration = video.getDuration();
                    long j2 = duration;
                    if (j2 > 33000) {
                        j = 30000;
                    } else {
                        j = j2 - PageSessionHandleDelay.DEFAULT;
                    }
                    if ((duration * f.floatValue()) / 100 < j) {
                        return;
                    }
                    LJJJJLL(str);
                }
            }
        }
    }
}
