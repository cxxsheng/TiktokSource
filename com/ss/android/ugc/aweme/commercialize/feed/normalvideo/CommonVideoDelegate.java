package com.ss.android.ugc.aweme.commercialize.feed.normalvideo;

import X.C1025120cfr;
import X.C1318760kJT;
import X.C1552100qNp;
import X.C21393118h4;
import X.C21398418hv;
import X.C21402218iX;
import X.C21402418iZ;
import X.C21402918ie;
import X.C215293197g;
import X.C501040Je7;
import X.C787810Uoa;
import X.C929080aAx;
import X.C951690alQ;
import X.InterfaceC1557270qWA;
import X.InterfaceC1666790tMo;
import X.InterfaceC21402018iV;
import X.InterfaceC21402118iW;
import X.InterfaceC21402318iY;
import Y.AObjectS157S0100000_19;
import Y.AObserverS249S0100000_19;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.base.exp.AdComponentViewLeakFixV1;
import com.ss.android.ugc.aweme.commercialize.LidarXMockLocalTestSwitch;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdIdentifyHelper;
import com.ss.android.ugc.aweme.commercialize.feed.atm.AtmSDKInitHelper;
import com.ss.android.ugc.aweme.commercialize.feed.normalvideo.CommonVideoDelegate;
import com.ss.android.ugc.aweme.commercialize.rank.ActionMaskAB;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.ad.info.IAdInfoVisualService;
import com.ss.android.ugc.aweme.local_test.services.lidar.ILidarXMockService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CommonVideoDelegate implements InterfaceC1666790tMo {
    public final View LIZ;
    public final int LIZIZ;
    public String LIZJ;
    public IFeedViewHolder LIZLLL;
    public Aweme LJ;
    public C1318760kJT LJFF;
    public C21398418hv LJI;
    public final FeedFirstItemLoadingReportDelegate LJII;
    public InterfaceC21402118iW LJIIIIZZ;
    public InterfaceC21402318iY LJIIIZ;
    public InterfaceC21402018iV LJIIJ;
    public AObjectS157S0100000_19 LJIIJJI;
    public final Lazy LJIIL;
    public final C21402218iX LJIILIIL;

    @Override // X.InterfaceC1666790tMo
    public final void LIZJ() {
        C215293197g.LIZIZ.LJJIIJ().onResumePlay(this.LIZJ);
    }

    @Override // X.InterfaceC1666790tMo
    public final void LLJ() {
        C21398418hv c21398418hv = this.LJI;
        if (c21398418hv != null) {
            c21398418hv.LIZ().clear();
        }
    }

    @Override // X.InterfaceC1666790tMo
    public final void onPlaying() {
        C215293197g.LIZIZ.LJJJI().onPlaying();
    }

    @Override // X.InterfaceC1666790tMo
    public final void LIZ() {
        C215293197g c215293197g = C215293197g.LIZIZ;
        c215293197g.LJJIIJ().onPausePlay(this.LIZJ);
        c215293197g.LJJJI().LIZ();
    }

    @Override // X.InterfaceC1666790tMo
    public final void LJ() throws JSONException {
        C787810Uoa.LJII(((C929080aAx) this.LJIIL.getValue()).LIZ);
        C21398418hv c21398418hv = this.LJI;
        if (c21398418hv != null) {
            c21398418hv.LIZ().clear();
        }
        this.LJII.LJ();
    }

    public final int LJIIIZ() {
        VideoItemParams videoItemParams;
        IFeedViewHolder iFeedViewHolder = this.LIZLLL;
        if (iFeedViewHolder != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null) {
            return videoItemParams.LJIJ();
        }
        return 0;
    }

    @Override // X.InterfaceC1666790tMo
    public final void onDestroy() {
        C21398418hv c21398418hv = this.LJI;
        if (c21398418hv != null) {
            c21398418hv.LIZLLL = null;
            c21398418hv.LIZIZ();
            c21398418hv.LIZJ = null;
        }
        InterfaceC21402318iY interfaceC21402318iY = this.LJIIIZ;
        if (interfaceC21402318iY != null) {
            interfaceC21402318iY.LIZIZ();
        }
    }

    @Override // X.InterfaceC1666790tMo
    public final void onPlayComplete() {
        C215293197g c215293197g = C215293197g.LIZIZ;
        c215293197g.LJJJI().LIZLLL();
        c215293197g.LJJIL().onCompletedPlay(this.LIZJ);
    }

    @Override // X.InterfaceC1666790tMo
    public final void onRecycle() {
        if (AdComponentViewLeakFixV1.LIZ()) {
            InterfaceC21402318iY interfaceC21402318iY = this.LJIIIZ;
            if (interfaceC21402318iY != null) {
                interfaceC21402318iY.LIZLLL();
            }
            this.LJIIJ = new C21402918ie();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1666790tMo
    public final void LJI() {
        Fragment fragment;
        C1318760kJT c1318760kJT = this.LJFF;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(null, "video_stop_dou_plus_guide_animation");
        }
        C21398418hv c21398418hv = this.LJI;
        if (c21398418hv != null && (fragment = c21398418hv.LIZIZ) != 0 && fragment.getActivity() != null && fragment.isAdded()) {
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
            ((FeedItemFragmentVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(FeedItemFragmentVM.class)).I.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1666790tMo
    public final void onUnBind() {
        AObjectS157S0100000_19 aObjectS157S0100000_19;
        IFeedViewHolder iFeedViewHolder;
        FeedItemFragmentVM feedVM;
        QLiveData<Integer> qLiveData;
        AtmSDKInitHelper.LIZJ = null;
        C21398418hv c21398418hv = this.LJI;
        if (c21398418hv != null) {
            c21398418hv.LIZLLL = null;
            c21398418hv.LIZIZ();
            c21398418hv.LIZJ = null;
        }
        InterfaceC21402318iY interfaceC21402318iY = this.LJIIIZ;
        if (interfaceC21402318iY != null) {
            interfaceC21402318iY.LJ();
        }
        this.LJII.LIZLLL = null;
        if (((Boolean) CommonVideoDelegateObserveOpt.LIZ.getValue()).booleanValue() && (aObjectS157S0100000_19 = this.LJIIJJI) != null && (iFeedViewHolder = this.LIZLLL) != null && (feedVM = iFeedViewHolder.getFeedVM()) != null && (qLiveData = feedVM.e) != null) {
            qLiveData.removeObserver(aObjectS157S0100000_19);
        }
        EventBusWrapper.unregister(this.LJIILIIL);
    }

    @Override // X.InterfaceC1666790tMo
    public final void LIZIZ() {
        VideoItemParams videoItemParams;
        C787810Uoa.LJFF(((C929080aAx) this.LJIIL.getValue()).LIZ, ArraysKt___ArraysKt.toList(ConvertPageType.values()));
        C21398418hv c21398418hv = this.LJI;
        if (c21398418hv != null) {
            c21398418hv.LIZ().clear();
        }
        this.LJII.LIZIZ();
        Aweme aweme = this.LJ;
        Fragment fragment = null;
        if (aweme != null) {
            C215293197g.LIZIZ.LJJIIJ().LJJIII(aweme, this.LIZJ);
            if (aweme.isAd()) {
                ((IAdInfoVisualService) ServiceManager.get().getService(IAdInfoVisualService.class)).setAdInfo(AwemeRawAdExtensions.LIZIZ(this.LJ), null, this.LJIIJ);
            } else {
                ((IAdInfoVisualService) ServiceManager.get().getService(IAdInfoVisualService.class)).clearAdInfo();
            }
        }
        ISearchService.Companion.LIZ(ISearchService.LIZ).LJJIII(this.LJ, this.LIZJ);
        IFeedViewHolder iFeedViewHolder = this.LIZLLL;
        if (iFeedViewHolder != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null) {
            fragment = videoItemParams.fragment;
        }
        FeedAdIdentifyHelper.LJI(LJIIIZ(), fragment);
    }

    @Override // X.InterfaceC1666790tMo
    public final void LIZLLL() throws JSONException {
        String aid;
        final String groupIdForMob;
        VideoItemParams videoItemParams;
        C21398418hv c21398418hv;
        String aid2;
        Fragment fragment;
        C215293197g.LIZIZ.LJJIIJ().LJIILJJIL(this.LJ, this.LIZJ);
        this.LJII.LIZLLL();
        Aweme aweme = this.LJ;
        Fragment fragment2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.LJ;
        if (aweme2 != null) {
            groupIdForMob = aweme2.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        if (((C21402418iZ) ActionMaskAB.LIZIZ.getValue()).LIZ() && (c21398418hv = this.LJI) != null) {
            C501040Je7 c501040Je7 = new C501040Je7(aid, ((C21402418iZ) r1.getValue()).LIZIZ() * 1000, 0, null, new Function2<String, Long, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.normalvideo.CommonVideoDelegate$initActionMaskTaskTracker$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Long l) {
                    l.longValue();
                    final String str2 = groupIdForMob;
                    try {
                        new Callable() { // from class: X.0aQl
                            @Override // java.util.concurrent.Callable
                            public final Object call() throws JSONException {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("already_play_time", ((C21402418iZ) ActionMaskAB.LIZIZ.getValue()).LIZIZ());
                                    jSONObject.put("group_id", str2);
                                    jSONObject.put("enter_from", "homepage_hot");
                                    C215293197g.LIZIZ.LJJIIJ().u0("real_time_play", jSONObject);
                                    return null;
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.normalvideo.CommonVideoDelegate$initActionMaskTaskTracker$1$callable$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
                                    return null;
                                }
                            }
                        }.call();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.normalvideo.CommonVideoDelegate$initActionMaskTaskTracker$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return Unit.INSTANCE;
                }
            }, 12);
            Aweme aweme3 = c21398418hv.LIZLLL;
            if (aweme3 != null) {
                aid2 = aweme3.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid2, aid) && c501040Je7.LIZJ >= 1) {
                c21398418hv.LIZ().add(new C21393118h4(c501040Je7));
                QPlayVM qPlayVM = c21398418hv.LIZJ;
                if (qPlayVM != null && (fragment = c21398418hv.LIZIZ) != null) {
                    qPlayVM.h.observe(fragment, (Observer) c21398418hv.LJ.getValue());
                    qPlayVM.f10002m.observe(fragment, (Observer) c21398418hv.LJFF.getValue());
                    qPlayVM.c.observe(fragment, (Observer) c21398418hv.LJI.getValue());
                }
            }
        }
        IFeedViewHolder iFeedViewHolder = this.LIZLLL;
        if (iFeedViewHolder != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null) {
            fragment2 = videoItemParams.fragment;
        }
        FeedAdIdentifyHelper.LJ(LJIIIZ(), fragment2);
    }

    @Override // X.InterfaceC1666790tMo
    public final void LJII(C1318760kJT c1318760kJT) {
        this.LJFF = c1318760kJT;
    }

    @Override // X.InterfaceC1666790tMo
    public final void onPageScrollStateChanged(int i) {
        Fragment fragment;
        VideoItemParams videoItemParams;
        if (i == 0) {
            IFeedViewHolder iFeedViewHolder = this.LIZLLL;
            if (iFeedViewHolder != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null) {
                fragment = videoItemParams.fragment;
            } else {
                fragment = null;
            }
            FeedAdIdentifyHelper.LJII(LJIIIZ(), fragment);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1666790tMo
    public final void LJIIIIZZ(String str) {
        Fragment fragment;
        C1318760kJT c1318760kJT = this.LJFF;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(str, "video_show_dou_plus_guide_animation");
        }
        C21398418hv c21398418hv = this.LJI;
        if (c21398418hv != null && (fragment = c21398418hv.LIZIZ) != 0 && fragment.getActivity() != null && fragment.isAdded()) {
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
            ((FeedItemFragmentVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(FeedItemFragmentVM.class)).H.setValue(str);
        }
    }

    public final void onReceiveJsBridgeEvent(final C1552100qNp jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if ((!(ActivityStack.getValidTopActivity() instanceof InterfaceC1557270qWA) || !TextUtils.equals(jsEvent.LIZ, "openLightLandingPage")) && TextUtils.equals(jsEvent.LIZ, "closeLightLandingPage")) {
            EventBusWrapper.post(new Object(jsEvent) { // from class: X.0qUP
                {
                    Intrinsics.checkNotNullParameter(jsEvent, "event");
                }
            });
        }
    }

    @Override // X.InterfaceC1666790tMo
    public final void LLLJIL(String str, boolean z) {
        InterfaceC21402318iY interfaceC21402318iY = this.LJIIIZ;
        if (interfaceC21402318iY != null) {
            interfaceC21402318iY.LIZJ(str, z);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.18iX] */
    public CommonVideoDelegate(View rootView, int i) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZIZ = i;
        this.LJII = new FeedFirstItemLoadingReportDelegate();
        this.LJIIJ = new InterfaceC21402018iV() { // from class: X.18ic
            @Override // X.InterfaceC21402018iV
            public final InterfaceC1564960qiZ LJ() {
                return new InterfaceC1564960qiZ() { // from class: X.18id
                    @Override // X.InterfaceC1564960qiZ
                    public final void LIZ(int i2) {
                    }

                    @Override // X.InterfaceC1564960qiZ
                    public final /* synthetic */ void LIZIZ() {
                    }
                };
            }

            @Override // X.InterfaceC21402018iV
            public final Object LIZIZ() {
                return this.LIZ.LIZLLL;
            }

            @Override // X.InterfaceC21402018iV
            public final C21615119bm LIZJ() {
                return new C21615119bm();
            }

            @Override // X.InterfaceC21401718iS
            public final Aweme getAweme() {
                return this.LIZ.LJ;
            }

            @Override // X.InterfaceC21402018iV
            public final String getEventType() {
                return this.LIZ.LIZJ;
            }

            @Override // X.InterfaceC21402018iV
            public final View getRootView() {
                return this.LIZ.LIZ;
            }

            @Override // X.InterfaceC21402018iV
            public final Surface LJFF() {
                IFeedPlayerView feedPlayerView;
                IFeedViewHolder iFeedViewHolder = this.LIZ.LIZLLL;
                if (iFeedViewHolder != null && (feedPlayerView = iFeedViewHolder.getFeedPlayerView()) != null) {
                    return feedPlayerView.getSurface();
                }
                return null;
            }

            @Override // X.InterfaceC21402018iV
            public final Fragment getFragment() {
                VideoItemParams videoItemParams;
                IFeedViewHolder iFeedViewHolder = this.LIZ.LIZLLL;
                if (iFeedViewHolder != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null) {
                    return videoItemParams.feedItemFragment;
                }
                return null;
            }

            @Override // X.InterfaceC21401718iS
            public final int getPageType() {
                VideoItemParams videoItemParams;
                IFeedViewHolder iFeedViewHolder = this.LIZ.LIZLLL;
                if (iFeedViewHolder != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null) {
                    return videoItemParams.getPageType();
                }
                return 0;
            }

            @Override // X.InterfaceC21402018iV
            public final String LIZ() {
                VideoItemParams videoItemParams;
                Fragment fragment;
                BaseListFragmentPanel baseListFragmentPanelHV;
                Aweme currentAweme;
                IFeedViewHolder iFeedViewHolder = this.LIZ.LIZLLL;
                if (iFeedViewHolder == null || (videoItemParams = iFeedViewHolder.getVideoItemParams()) == null || (fragment = videoItemParams.fragment) == null || !(fragment instanceof C140Z) || (baseListFragmentPanelHV = ((C140Z) fragment).HV()) == null || (currentAweme = baseListFragmentPanelHV.getCurrentAweme()) == null) {
                    return null;
                }
                return currentAweme.getAid();
            }
        };
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 257));
        final WeakReference weakReference = new WeakReference(this);
        this.LJIILIIL = new Object(weakReference) { // from class: X.18iX
            public final WeakReference<CommonVideoDelegate> LIZ;

            {
                Intrinsics.checkNotNullParameter(weakReference, "weakRef");
                this.LIZ = weakReference;
            }

            @Subscribe
            public final void onReceiveJsBridgeEvent(C1552100qNp jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                CommonVideoDelegate commonVideoDelegate = this.LIZ.get();
                if (commonVideoDelegate != null) {
                    commonVideoDelegate.onReceiveJsBridgeEvent(jsEvent);
                }
            }
        };
    }

    @Override // X.InterfaceC1666790tMo
    public final void LJFF(Aweme aweme, IFeedViewHolder iFeedViewHolder, String eventType) {
        IFeedViewHolder iFeedViewHolder2;
        VideoItemParams videoItemParams;
        Fragment fragment;
        IFeedViewHolder iFeedViewHolder3;
        FeedItemFragmentVM feedVM;
        QLiveData<Integer> qLiveData;
        VideoItemParams videoItemParams2;
        VideoItemParams videoItemParams3;
        Fragment fragment2;
        FeedItemFragmentVM feedVM2;
        QLiveData<Integer> qLiveData2;
        QPlayVM qPlayVM;
        Fragment fragment3;
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams4;
        VideoItemParams videoItemParams5;
        ILidarXMockService lidarMockService;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (((Boolean) LidarXMockLocalTestSwitch.LIZ.getValue()).booleanValue() && (lidarMockService = LocalTest.get().getLidarMockService()) != null) {
            lidarMockService.tryToMockWhenBind();
        }
        this.LJ = aweme;
        this.LIZJ = eventType;
        Fragment fragment4 = null;
        if (iFeedViewHolder instanceof IFeedViewHolder) {
            iFeedViewHolder2 = iFeedViewHolder;
        } else {
            iFeedViewHolder2 = null;
        }
        this.LIZLLL = iFeedViewHolder2;
        Lazy lazy = AtmSDKInitHelper.LIZ;
        AtmSDKInitHelper.LIZ(this.LJIIJ.getFragment());
        if (this.LJI == null) {
            IFeedViewHolder iFeedViewHolder4 = this.LIZLLL;
            if (iFeedViewHolder4 != null && (videoItemParams5 = iFeedViewHolder4.getVideoItemParams()) != null) {
                fragment3 = videoItemParams5.fragment;
            } else {
                fragment3 = null;
            }
            IFeedViewHolder iFeedViewHolder5 = this.LIZLLL;
            if (iFeedViewHolder5 != null && (videoItemParams4 = iFeedViewHolder5.getVideoItemParams()) != null) {
                c1025120cfr = videoItemParams4.feedItemFragment;
            } else {
                c1025120cfr = null;
            }
            this.LJI = new C21398418hv(fragment3, c1025120cfr);
        }
        C21398418hv c21398418hv = this.LJI;
        if (c21398418hv != null) {
            c21398418hv.LIZLLL = aweme;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c21398418hv.LIZ, null, true);
            if (viewModelProviderLIZ != null) {
                qPlayVM = (QPlayVM) viewModelProviderLIZ.get(QPlayVM.class);
            } else {
                qPlayVM = null;
            }
            c21398418hv.LIZJ = qPlayVM;
        }
        if (((Boolean) CommonVideoDelegateObserveOpt.LIZ.getValue()).booleanValue()) {
            IFeedViewHolder iFeedViewHolder6 = this.LIZLLL;
            if (iFeedViewHolder6 != null && (videoItemParams3 = iFeedViewHolder6.getVideoItemParams()) != null && (fragment2 = videoItemParams3.fragment) != null) {
                AObjectS157S0100000_19 aObjectS157S0100000_19 = new AObjectS157S0100000_19(aweme, 45);
                IFeedViewHolder iFeedViewHolder7 = this.LIZLLL;
                if (iFeedViewHolder7 != null && (feedVM2 = iFeedViewHolder7.getFeedVM()) != null && (qLiveData2 = feedVM2.e) != null) {
                    qLiveData2.observe(fragment2, aObjectS157S0100000_19);
                }
                this.LJIIJJI = aObjectS157S0100000_19;
            }
        } else {
            IFeedViewHolder iFeedViewHolder8 = this.LIZLLL;
            if (iFeedViewHolder8 != null && (videoItemParams = iFeedViewHolder8.getVideoItemParams()) != null && (fragment = videoItemParams.fragment) != null && (iFeedViewHolder3 = this.LIZLLL) != null && (feedVM = iFeedViewHolder3.getFeedVM()) != null && (qLiveData = feedVM.e) != null) {
                qLiveData.observe(fragment, new AObserverS249S0100000_19(aweme, 14));
            }
        }
        if (!CommercializeGlueService.LJJIFFI().LJIILIIL(aweme)) {
            if (this.LJIIIIZZ == null) {
                this.LJIIIIZZ = CommercializeGlueService.LJJIFFI().LJIIL();
            }
            InterfaceC21402118iW interfaceC21402118iW = this.LJIIIIZZ;
            if (interfaceC21402118iW != null) {
                interfaceC21402118iW.LIZ(this.LJIIJ, this.LIZIZ, new CommonVideoDelegate$bindCore$1(this));
            }
        }
        EventBusWrapper.register(this.LJIILIIL);
        this.LJII.LJFF(aweme, iFeedViewHolder, eventType);
        IFeedViewHolder iFeedViewHolder9 = this.LIZLLL;
        if (iFeedViewHolder9 != null && (videoItemParams2 = iFeedViewHolder9.getVideoItemParams()) != null) {
            fragment4 = videoItemParams2.fragment;
        }
        FeedAdIdentifyHelper.LJFF(LJIIIZ(), fragment4);
    }
}
