package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule;

import X.C09F3;
import X.C09FX;
import X.C1682200tlf;
import X.C1683830toI;
import X.C1683860toL;
import X.C1683920toR;
import X.C1683940toT;
import X.C1683950toU;
import X.C1683960toV;
import X.C1683980toX;
import X.C1684110tok;
import X.C19NQ;
import X.C2308008uJ;
import X.C2313208v9;
import X.C2335208yh;
import X.C872440Y4h;
import Y.AObserverS397S0200000_33;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.exp.CopyRightLVideoMidAdsExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.juggle.ab.LandscapeColouringSceneOpt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.local_test.services.comment.IDanmakuTestService;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeCoverOptExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeFullScreenExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeMultiSpeedSettings;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeVideoSurfaceViewExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.LandscapeMLVideoMidAdsPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLVideoAutoPlayNextPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeFunctionPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeVideoSizePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OPaymentPreviewVideoProgressPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoMobPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoPlayerPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoSpeedPlayMobPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.above.LandscapeAboveControlModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeBelowControlModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeBottomChapterSeekBarModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeSubtitleModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.LandscapeControlModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.LandscapeKeepBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.gesture.OLandscapeGesturePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LVideoEndingPointQualityExp;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoAutoPlayNextExp;
import com.ss.android.ugc.aweme.longvideoplus.settings.MLVideoMidAdsSetting;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLTopTabPinExp;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.ml.video.channel.api.SessionPlayScene;
import com.ss.android.ugc.aweme.ml.video.channel.api.SessionPlayState;
import com.ss.android.ugc.aweme.ml.video.viewmodel.EpisodeMetaViewModel;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.o.oplayer.modules.gesture.DVideoGestureModule;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.service.IPlayletModulesService;
import com.ss.android.ugc.aweme.playlet.service.PlayletModulesService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.uimodule.PlayletSeriesICPModule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class LandscapeORootModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeORootModule";
    }

    public LandscapeORootModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (((Boolean) LandscapeColouringSceneOpt.LIZ.getValue()).booleanValue()) {
            Fragment fragment = getUiManager().getFragment();
            Intrinsics.checkNotNull(fragment);
            return new C09F3(fragment);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v92, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        IPlayletModulesService iPlayletModulesServiceLIZLLL;
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        LandscapeActivityVM viewModel = (LandscapeActivityVM) ViewModelProviders.of(fragment.requireActivity()).get(LandscapeActivityVM.class);
        final Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        C1683830toI c1683830toI = new C1683830toI(DPlayerScene.LANDSCAPE);
        c1683830toI.LIZ.LJ = -1;
        c1683830toI.LJII(viewModel.LLIIJLIL());
        C1683860toL c1683860toL = new C1683860toL();
        c1683860toL.LIZJ = ((Boolean) LandscapeVideoSurfaceViewExperiment.LIZ.getValue()).booleanValue();
        c1683860toL.LIZIZ = true;
        c1683860toL.LIZLLL = true;
        c1683830toI.LJFF(c1683860toL);
        C1683940toT c1683940toT = new C1683940toT();
        c1683940toT.LIZIZ = R.id.smr;
        c1683940toT.LJ = true;
        Lazy lazy = LandscapeCoverOptExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() >= 1) {
            z = true;
        } else {
            z = false;
        }
        c1683940toT.LIZLLL = !z;
        if (((Number) lazy.getValue()).intValue() >= 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1683940toT.LJI = z2;
        if (((Number) lazy.getValue()).intValue() >= 2) {
            j = 2000;
        } else {
            j = 0;
        }
        c1683940toT.LJII = j;
        if (((Number) lazy.getValue()).intValue() >= 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        c1683940toT.LJIIIIZZ = z3;
        DClientConfig dClientConfig = c1683830toI.LIZ;
        dClientConfig.getClass();
        dClientConfig.LJIILL = c1683940toT;
        C1683980toX c1683980toX = new C1683980toX();
        c1683980toX.LJFF = true;
        c1683980toX.LJIIIIZZ = true;
        c1683980toX.LIZJ = 8.0f;
        c1683980toX.LJI = LandscapeFullScreenExperiment.LIZ();
        c1683980toX.LJII = LandscapeFullScreenExperiment.LIZ();
        c1683830toI.LIZ.LJIIJJI = c1683980toX;
        C1683920toR c1683920toR = new C1683920toR();
        c1683920toR.LIZJ = LandscapeMultiSpeedSettings.LIZ();
        c1683830toI.LIZ.LJIILIIL = c1683920toR;
        C1683960toV c1683960toV = new C1683960toV();
        c1683960toV.LIZ = false;
        c1683830toI.LIZ.LJIJI = c1683960toV;
        C1683950toU c1683950toU = new C1683950toU();
        c1683950toU.LIZ = false;
        c1683950toU.LJ = PageSessionHandleDelay.DEFAULT;
        c1683950toU.LJI = 0.7f;
        c1683950toU.LJII = 0.4f;
        c1683830toI.LIZ.LJIJ = c1683950toU;
        c1683830toI.LIZ(new LandscapeBelowControlModule());
        c1683830toI.LIZ(new LandscapeControlModule());
        c1683830toI.LIZ(new LandscapeAboveControlModule());
        PlayletServiceProvider.INSTANCE.getClass();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletModulesService.class, false);
        if (serviceFromMap != null) {
            iPlayletModulesServiceLIZLLL = (IPlayletModulesService) serviceFromMap;
        } else {
            iPlayletModulesServiceLIZLLL = PlayletModulesService.LIZLLL();
        }
        Intrinsics.checkNotNullExpressionValue(iPlayletModulesServiceLIZLLL, "getService(...)");
        PlayletSeriesICPModule playletSeriesICPModuleLIZIZ = iPlayletModulesServiceLIZLLL.LIZIZ();
        if (playletSeriesICPModuleLIZIZ != null) {
            c1683830toI.LIZ(playletSeriesICPModuleLIZIZ);
        }
        c1683830toI.LIZIZ(new LandscapeDanmakuModule(), DVideoGestureModule.class);
        Object service = ServiceManager.get().getService(IDanmakuTestService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        if (((IDanmakuTestService) service).needDanmakuDebugPanel()) {
            c1683830toI.LIZLLL(new LandscapeFragmentBasePresenter(fragment2) { // from class: X.0VvA
                @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
                public final void LLLII() {
                    Aweme aweme;
                    this.k = true;
                    Object service2 = ServiceManager.get().getService(IDanmakuTestService.class);
                    Intrinsics.checkNotNullExpressionValue(service2, "getService(...)");
                    IDanmakuTestService iDanmakuTestService = (IDanmakuTestService) service2;
                    LandscapeFeedItem landscapeFeedItem = this.l;
                    if (landscapeFeedItem != null) {
                        aweme = landscapeFeedItem.getAweme();
                    } else {
                        aweme = null;
                    }
                    iDanmakuTestService.onSwitchAweme(aweme);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment2);
                    Intrinsics.checkNotNullParameter(fragment2, "fragment");
                }
            });
        }
        c1683830toI.LIZIZ(new LandscapeBottomChapterSeekBarModule(), DVideoGestureModule.class);
        c1683830toI.LIZIZ(new LandscapeSubtitleModule(), DVideoGestureModule.class);
        c1683830toI.LIZLLL(new LandscapeFragmentBasePresenter(fragment2) { // from class: X.0903
            public LandscapeFeedItem u;

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLI() {
                this.k = false;
                LLLIILIL("onFragmentPaused");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLII() {
                this.k = true;
                LLLIILIL("onFragmentResumed");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLIIIIL() {
                this.j = true;
                LLLIILIL("onFragmentStarted");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLIIIL() {
                this.j = false;
                LLLIILIL("onFragmentStopped");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onUnBind() {
                super.onUnBind();
                LLLIILIL("onUnBind");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment2);
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLIIL(LandscapeFeedItem model) {
                Intrinsics.checkNotNullParameter(model, "model");
                LLLIILIL("onBind");
                this.u = model;
                LLJZIJLIL().a = getQContext().getUiManager();
                LLJLIL(model);
            }

            public final void LLLIILIL(String str) {
                String desc;
                Aweme aweme;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FragmentLifecyclePresenter: msg(");
                sb.append(str);
                sb.append(") aweme( ");
                LandscapeFeedItem landscapeFeedItem = this.u;
                if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                    desc = aweme.getDesc();
                } else {
                    desc = null;
                }
                sb.append(desc);
                sb.append(") fragment(");
                sb.append(getFragment().hashCode());
                sb.append(')');
                StringBuilderCache.release(sb);
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLIIII(boolean z4) {
                C2312108uy c2312108uy;
                MutableLiveData<Boolean> mutableLiveData;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFragmentSelect(");
                sb.append(z4);
                sb.append(')');
                LLLIILIL(StringBuilderCache.release(sb));
                if (z4) {
                    LLJZ().z = getFragment();
                    LandscapeFeedItem landscapeFeedItem = this.u;
                    if (landscapeFeedItem != null) {
                        LLJZ().Jl1(landscapeFeedItem);
                    }
                } else {
                    LLJZ().z = null;
                }
                Fragment fragment3 = getQContext().getFragment();
                if (fragment3 != null && (c2312108uy = (C2312108uy) getQContext().asyncVmOfFragment(C2312108uy.class, fragment3)) != null && (mutableLiveData = c2312108uy.Q) != null) {
                    mutableLiveData.setValue(Boolean.valueOf(z4));
                }
            }
        });
        if (CopyRightLVideoMidAdsExperiment.LIZ() && Intrinsics.areEqual(viewModel.y1, "homepage_hot")) {
            c1683830toI.LIZLLL(new LandscapeMLVideoMidAdsPresenter(fragment2));
            if (MLVideoMidAdsSetting.LIZ().LJII()) {
                c1683830toI.LIZLLL(new LandscapeFragmentBasePresenter(fragment2) { // from class: X.09Ci
                    public LandscapeFeedItem u;

                    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
                    public final void LLJJL() {
                        int iLJIILLIIL;
                        int iLJIIIIZZ;
                        Aweme aweme;
                        super.LLJJL();
                        LandscapeFeedItem landscapeFeedItem = this.u;
                        if (landscapeFeedItem != null) {
                            List<LandscapeFeedItem> list = LLJZ().jl1().getList();
                            if ((!list.isEmpty()) && (iLJIILLIIL = LLJZ().jl1().LJIILLIIL(landscapeFeedItem)) >= 0 && (iLJIIIIZZ = iLJIILLIIL + MLVideoMidAdsSetting.LIZ().LJIIIIZZ()) < list.size() && (aweme = list.get(iLJIIIIZZ).getAweme()) != null) {
                                AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
                                if (anonymousClass1454.LJIIJJI(aweme, LLJZ().y1) && !anonymousClass1454.LJFF()) {
                                    String str = LLJZ().y1;
                                    if (str == null) {
                                        str = "";
                                    }
                                    anonymousClass1454.LJ(aweme, "landscape_mode", str, "LandscapeMLVideoMidAdPreloadPresenter", true);
                                }
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragment2);
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                    }

                    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
                    public final void LLLFZ(View view, QModel qModel) {
                        LandscapeFeedItem landscapeFeedItem;
                        Intrinsics.checkNotNullParameter(view, "view");
                        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
                            this.u = landscapeFeedItem;
                        }
                    }
                });
            }
        }
        c1683830toI.LIZLLL(new OVideoPlayerPresenter(fragment2));
        c1683830toI.LIZLLL(new C1684110tok(fragment2));
        c1683830toI.LIZLLL(new C2335208yh(fragment2));
        c1683830toI.LIZLLL(new OPaymentPreviewVideoProgressPresenter(fragment2));
        c1683830toI.LIZLLL(new C1682200tlf(fragment2));
        if (LongVideoAutoPlayNextExp.LIZ()) {
            c1683830toI.LIZLLL(new OLVideoAutoPlayNextPresenter(fragment2));
        }
        c1683830toI.LIZLLL(new OVideoMobPresenter(fragment2));
        c1683830toI.LIZLLL(new OVideoSpeedPlayMobPresenter(fragment2));
        c1683830toI.LIZLLL(new C09FX(fragment2));
        c1683830toI.LIZLLL(new OLandscapeFunctionPresenter(fragment2));
        c1683830toI.LIZLLL(new LandscapeFragmentBasePresenter(fragment2) { // from class: X.08tJ
            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onUnBind() {
                super.onUnBind();
                EventBusWrapper.unregister(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment2);
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLIIII(boolean z4) {
                if (!z4) {
                    if (!LLJZ().Bl1()) {
                        LLJZIJLIL().v1.postValue(new C2302508tQ(false, 1, false, 28));
                    }
                } else {
                    if (LLJZ().E4 != 5) {
                        return;
                    }
                    LLJZIJLIL().v1.setValue(new C2302508tQ(false, 0, false, 28));
                }
            }

            @Subscribe
            public final void showPlayControllerView(C2301908tK event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.b) {
                    C2302508tQ value = LLJZIJLIL().v1.getValue();
                    if (value != null && value.LIZ == 0) {
                        return;
                    }
                    LLJZIJLIL().v1.setValue(new C2302508tQ(false, 0, false, 30));
                }
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLFZ(View view, QModel qModel) {
                DPlayerState playerState;
                InterfaceC2302008tL value;
                C09DR player;
                Intrinsics.checkNotNullParameter(view, "view");
                EventBusWrapper.register(this);
                if (Intrinsics.areEqual(LLJLLL().a.getValue(), Boolean.TRUE)) {
                    LLJZIJLIL().v1.setValue(new C2302508tQ(false, 0, false, 28));
                    return;
                }
                LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
                if (landscapeFeedItemLLFZ == null) {
                    return;
                }
                if (landscapeFeedItemLLFZ.isFirstEnter()) {
                    if (LLJZ().P2) {
                        LLJZIJLIL().v1.setValue(new C2302508tQ(false, 2, false, 28));
                        LLJZ().P2 = false;
                        return;
                    } else if (landscapeFeedItemLLFZ.getPausePlayOnFeed()) {
                        LLJZIJLIL().v1.setValue(new C2302508tQ(false, 0, false, 28));
                        return;
                    } else {
                        LLJZIJLIL().v1.setValue(new C2302508tQ(false, 2, false, 28));
                        return;
                    }
                }
                InterfaceC1684230tow interfaceC1684230tow = this.h;
                String compilationPlayMethod = null;
                if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                    playerState = player.getPlayerState();
                } else {
                    playerState = null;
                }
                if (playerState == DPlayerState.STATE_PLAYING) {
                    if (LLJZ().Bl1() || ((value = LLJZIJLIL().V2.getValue()) != null && value.getType() > 0)) {
                        LLJZIJLIL().v1.setValue(new C2302508tQ(false, 2, false, 28));
                        return;
                    } else {
                        LLJZIJLIL().v1.setValue(new C2302508tQ(false, 0, false, 28));
                        return;
                    }
                }
                if (LLJZ().Bl1()) {
                    LLJZIJLIL().v1.setValue(new C2302508tQ(false, 2, false, 28));
                    return;
                }
                LandscapeFeedItem landscapeFeedItem = this.l;
                if (landscapeFeedItem != null) {
                    compilationPlayMethod = landscapeFeedItem.getCompilationPlayMethod();
                }
                if (Intrinsics.areEqual(compilationPlayMethod, "click") && LLJZ().E4 == 2) {
                    LLJZIJLIL().v1.setValue(new C2302508tQ(false, 0, false, 28));
                } else {
                    LLJZIJLIL().v1.setValue(new C2302508tQ(false, 1, false, 28));
                }
            }
        });
        if (LandscapeFullScreenExperiment.LIZ()) {
            c1683830toI.LIZLLL(new OLandscapeVideoSizePresenter(fragment2));
        }
        if (!BgAudioPlaybackModeConfig.LIZIZ() && KeepBgPlayServiceImpl.LJFF().LIZIZ()) {
            c1683830toI.LIZLLL(new LandscapeKeepBgPlayPresenter(fragment2));
        }
        if (((Boolean) LVideoEndingPointQualityExp.LIZ.getValue()).booleanValue()) {
            c1683830toI.LIZLLL(new C872440Y4h(fragment2));
        }
        c1683830toI.LIZLLL(new C2308008uJ(fragment2));
        c1683830toI.LIZLLL(new C2313208v9(fragment2));
        c1683830toI.LIZLLL(new C19NQ(fragment2));
        c1683830toI.LIZLLL(new LandscapeFragmentBasePresenter(fragment2) { // from class: X.09Bt
            public LandscapeFeedItem u;

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLII() {
                String aid;
                String aid2;
                String aid3;
                Aweme aweme;
                this.k = true;
                LandscapeFeedItem landscapeFeedItem = LLJZ().l;
                if (landscapeFeedItem == null) {
                    return;
                }
                LandscapeFeedItem landscapeFeedItem2 = this.u;
                if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme2 = landscapeFeedItem.getAweme();
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid, aid2)) {
                    return;
                }
                if (landscapeFeedItem.getNeedDelete() && !LLJZ().Al1()) {
                    Aweme aweme3 = landscapeFeedItem.getAweme();
                    if (aweme3 != null && (aid3 = aweme3.getAid()) != null) {
                        LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
                        Runnable runnable = new Runnable() { // from class: X.09Bu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LLJZ().Il1();
                            }
                        };
                        landscapeActivityVMLLJZ.getClass();
                        landscapeActivityVMLLJZ.jl1().LJJII(runnable, aid3);
                    } else {
                        return;
                    }
                }
                LLJZ().l = null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment2);
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLFZ(View view, QModel qModel) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
                this.u = (LandscapeFeedItem) qModel;
            }
        });
        c1683830toI.LIZLLL(new LandscapeFragmentBasePresenter(fragment2) { // from class: X.0tpb
            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onUnBind() {
                super.onUnBind();
                EpisodeMetaViewModel episodeMetaViewModelLIZ = EpisodeMetaViewModel.Companion.LIZ(getQContext().getUiManager().getFragment());
                if (episodeMetaViewModelLIZ != null) {
                    Disposable disposable = episodeMetaViewModelLIZ.a;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    episodeMetaViewModelLIZ.a = null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment2);
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLFZ(View view, QModel qModel) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
                LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
                EpisodeMetaViewModel episodeMetaViewModelLIZ = EpisodeMetaViewModel.Companion.LIZ(getFragment());
                if (episodeMetaViewModelLIZ == null) {
                    return;
                }
                Disposable disposable = episodeMetaViewModelLIZ.a;
                if (disposable != null) {
                    disposable.dispose();
                }
                episodeMetaViewModelLIZ.a = null;
                if (C1695730u7U.LJJIIZ(landscapeFeedItem.getAweme())) {
                    episodeMetaViewModelLIZ.Yk1(C1695730u7U.LJIIZILJ(landscapeFeedItem.getAweme()), C1695730u7U.LJIJJLI(landscapeFeedItem.getAweme()));
                }
                episodeMetaViewModelLIZ.b.observe(getQContext().lifecycleOwner(), new AObserverS397S0200000_33(landscapeFeedItem, this, 11));
            }
        });
        c1683830toI.LIZLLL(new OLandscapeGesturePresenter(fragment2));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (ContinuePlayConditionOpt.LIZ()) {
                c1683830toI.LIZLLL(new LandscapeFragmentBasePresenter(fragment2) { // from class: X.0Y4i
                    public final C0Y0R u;

                    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
                    public final void onUnBind() {
                        C09DR player;
                        super.onUnBind();
                        InterfaceC1684230tow interfaceC1684230towLIZ = C872460Y4j.LIZ(getQContext());
                        if (interfaceC1684230towLIZ != null && (player = interfaceC1684230towLIZ.getPlayer()) != null) {
                            player.LLJIJIL(this.u);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Y0R] */
                    {
                        super(fragment2);
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        this.u = new InterfaceC1689750txq() { // from class: X.0Y0R
                            @Override // X.InterfaceC1689750txq
                            public final void LJIILL() {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void LJIJ() {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void LJJZZIII(boolean z4) {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void LJLLJ(float f) {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void LJLLLLLL(float f, int i) {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void LLILZ(long j2, long j3) {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void O0(BarrageMaskData barrageMaskData) {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void X0() {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void j1() {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void jr(int i, long j2) {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBufferedPercent(String str, long j2, int i) {
                                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j2, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBufferedTimeMs(String str, long j2) {
                                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j2);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBuffering(String str, boolean z4) {
                                OnUIPlayListener.CC.$default$onBuffering(this, str, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBuffering(String str, boolean z4, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onBuffering(this, str, z4, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBuffering(boolean z4) {
                                OnUIPlayListener.CC.$default$onBuffering(this, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onCompleteLoaded(String str, boolean z4) {
                                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onDecoderBuffering(String str, boolean z4) {
                                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onDecoderBuffering(String str, boolean z4, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z4, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onDecoderBuffering(boolean z4) {
                                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j2, long j3, Map map) {
                                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j2, j3, map);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPause() {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPausePlay(String str) {
                                OnUIPlayListener.CC.$default$onPausePlay(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayCompleted(String str) {
                                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayPause(String str) {
                                OnUIPlayListener.CC.$default$onPlayPause(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayPrepare(String str) {
                                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayPrepared(String str) {
                                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayProgressChange(float f) {
                                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayProgressChange(String str, long j2, long j3, boolean z4) {
                                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j2, j3, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayRelease(String str) {
                                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPlayStop() {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str, boolean z4) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlaying(String str) {
                                OnUIPlayListener.CC.$default$onPlaying(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPreRenderReady(String str) {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPreparePlay(String str) {
                                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPrepared() {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPreparing() {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onRenderFirstFrame() {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onReplay() {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onResume() {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onResumePlay(String str) {
                                OnUIPlayListener.CC.$default$onResumePlay(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onSeekEnd(String str, boolean z4) {
                                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPlayCompleted() {
                                Aweme aweme;
                                LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
                                if (landscapeFeedItemLLFZ != null && (aweme = landscapeFeedItemLLFZ.getAweme()) != null) {
                                    C1693360u3f.LJIIJJI(aweme, LLJZ().g1);
                                }
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void Ya(DPlayerState newState) {
                                Intrinsics.checkNotNullParameter(newState, "newState");
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final void onPlayProgressChange(String str, long j2, long j3) {
                                Aweme aweme;
                                Aweme aweme2;
                                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j2, j3);
                                LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
                                if (landscapeFeedItemLLFZ != null && (aweme2 = landscapeFeedItemLLFZ.getAweme()) != null) {
                                    C1693360u3f.LJIIJ(LLJZ().g1, aweme2, null, j2);
                                }
                                String str2 = C1693360u3f.LIZ;
                                LandscapeFeedItem landscapeFeedItemLLFZ2 = LLFZ();
                                if (landscapeFeedItemLLFZ2 != null && (aweme = landscapeFeedItemLLFZ2.getAweme()) != null) {
                                    aweme.getAid();
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
                    public final void LLLFZ(View view, QModel qModel) {
                        C09DR player;
                        Intrinsics.checkNotNullParameter(view, "view");
                        InterfaceC1684230tow interfaceC1684230towLIZ = C872460Y4j.LIZ(getQContext());
                        if (interfaceC1684230towLIZ != null && (player = interfaceC1684230towLIZ.getPlayer()) != null) {
                            player.LJLZ(this.u);
                        }
                    }
                });
            }
            MLTopTabPinExp.LIZ.getClass();
            if (MLTopTabPinExp.LJFF && Intrinsics.areEqual(viewModel.u1, "homepage_mediumvideo")) {
                c1683830toI.LIZLLL(new LandscapeFragmentBasePresenter(fragment2) { // from class: X.0tln
                    public final C1682270tlm u;

                    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
                    public final void onUnBind() {
                        C09DR player;
                        super.onUnBind();
                        InterfaceC1684230tow interfaceC1684230tow = this.h;
                        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                            player.LLJIJIL(this.u);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tlm] */
                    {
                        super(fragment2);
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        this.u = new InterfaceC1689750txq() { // from class: X.0tlm
                            @Override // X.InterfaceC1689750txq
                            public final void LJIILL() {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void LJIJ() {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void LJJZZIII(boolean z4) {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void LJLLJ(float f) {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void LJLLLLLL(float f, int i) {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void LLILZ(long j2, long j3) {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void O0(BarrageMaskData barrageMaskData) {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void X0() {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void j1() {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void jr(int i, long j2) {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBufferedPercent(String str, long j2, int i) {
                                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j2, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBufferedTimeMs(String str, long j2) {
                                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j2);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBuffering(String str, boolean z4) {
                                OnUIPlayListener.CC.$default$onBuffering(this, str, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBuffering(String str, boolean z4, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onBuffering(this, str, z4, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onBuffering(boolean z4) {
                                OnUIPlayListener.CC.$default$onBuffering(this, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onCompleteLoaded(String str, boolean z4) {
                                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onDecoderBuffering(String str, boolean z4) {
                                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onDecoderBuffering(String str, boolean z4, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z4, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onDecoderBuffering(boolean z4) {
                                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j2, long j3, Map map) {
                                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j2, j3, map);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPausePlay(String str) {
                                OnUIPlayListener.CC.$default$onPausePlay(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPlayCompleted() {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayPause(String str) {
                                OnUIPlayListener.CC.$default$onPlayPause(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayPrepare(String str) {
                                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayPrepared(String str) {
                                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayProgressChange(float f) {
                                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayProgressChange(String str, long j2, long j3) {
                                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j2, j3);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayProgressChange(String str, long j2, long j3, boolean z4) {
                                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j2, j3, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayRelease(String str) {
                                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPlayStop() {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayStop(String str, boolean z4) {
                                OnUIPlayListener.CC.$default$onPlayStop(this, str, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlaying(String str) {
                                OnUIPlayListener.CC.$default$onPlaying(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPreRenderReady(String str) {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPreparePlay(String str) {
                                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPrepared() {
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPreparing() {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onReplay() {
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onResumePlay(String str) {
                                OnUIPlayListener.CC.$default$onResumePlay(this, str);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onSeekEnd(String str, boolean z4) {
                                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z4);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onPause() {
                                Aweme aweme;
                                IMLVideoChannelService.LIZ.getClass();
                                IMLVideoChannelService iMLVideoChannelServiceLIZ = C1268960j19.LIZ();
                                LandscapeFeedItem landscapeFeedItem = this.a.l;
                                if (landscapeFeedItem != null) {
                                    aweme = landscapeFeedItem.getAweme();
                                } else {
                                    aweme = null;
                                }
                                iMLVideoChannelServiceLIZ.LJJIJL(aweme, SessionPlayState.PAUSED, SessionPlayScene.LANDSCAPE_FLOW);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onRenderFirstFrame() {
                                Aweme aweme;
                                IMLVideoChannelService.LIZ.getClass();
                                IMLVideoChannelService iMLVideoChannelServiceLIZ = C1268960j19.LIZ();
                                LandscapeFeedItem landscapeFeedItem = this.a.l;
                                if (landscapeFeedItem != null) {
                                    aweme = landscapeFeedItem.getAweme();
                                } else {
                                    aweme = null;
                                }
                                iMLVideoChannelServiceLIZ.LJJIJL(aweme, SessionPlayState.PLAYING, SessionPlayScene.LANDSCAPE_FLOW);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void onResume() {
                                Aweme aweme;
                                IMLVideoChannelService.LIZ.getClass();
                                IMLVideoChannelService iMLVideoChannelServiceLIZ = C1268960j19.LIZ();
                                LandscapeFeedItem landscapeFeedItem = this.a.l;
                                if (landscapeFeedItem != null) {
                                    aweme = landscapeFeedItem.getAweme();
                                } else {
                                    aweme = null;
                                }
                                iMLVideoChannelServiceLIZ.LJJIJL(aweme, SessionPlayState.PLAYING, SessionPlayScene.LANDSCAPE_FLOW);
                            }

                            @Override // X.InterfaceC1689750txq
                            public final void Ya(DPlayerState newState) {
                                Intrinsics.checkNotNullParameter(newState, "newState");
                            }

                            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                            public final void onPlayCompleted(String str) {
                                Aweme aweme;
                                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                                IMLVideoChannelService.LIZ.getClass();
                                IMLVideoChannelService iMLVideoChannelServiceLIZ = C1268960j19.LIZ();
                                LandscapeFeedItem landscapeFeedItem = this.a.l;
                                if (landscapeFeedItem != null) {
                                    aweme = landscapeFeedItem.getAweme();
                                } else {
                                    aweme = null;
                                }
                                iMLVideoChannelServiceLIZ.LJJIJL(aweme, SessionPlayState.COMPLETED, SessionPlayScene.LANDSCAPE_FLOW);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
                    public final void LLLIIL(LandscapeFeedItem model) {
                        C09DR player;
                        Intrinsics.checkNotNullParameter(model, "model");
                        InterfaceC1684230tow interfaceC1684230tow = this.h;
                        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                            player.LJLZ(this.u);
                        }
                    }
                });
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        DClientConfig dClientConfig2 = c1683830toI.LIZ;
        return CollectionsKt__CollectionsJVMKt.listOf(new DVideoContainerModule(dClientConfig2, dClientConfig2.LJ, dClientConfig2.LJFF));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.init(context);
        getUiManager().setBindInnerOpt(true);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context);
    }
}
