package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.component;

import X.C1043940dAD;
import X.C1229170hyy;
import X.C1229180hyz;
import X.C1229450hzQ;
import X.C1BN0;
import X.C1BTI;
import X.C1D5G;
import X.C20199513u2;
import X.C2372109Bc;
import X.C545980LMr;
import X.C857370XdU;
import X.C857510Xdi;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import Y.ACallableS16S1200000_4;
import Y.AObjectS164S0100000_26;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import bolts.Task;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.IDppPauseSettingService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.setting.services.DppPauseSettingImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes20.dex */
public final class DetailPagePauseFeedComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C1229450hzQ f9849m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "DetailPagePauseFeedComponent";
    }

    public final C1229180hyz LJJZ() {
        return (C1229180hyz) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        QArchLiveData<String> qArchLiveData;
        C1229180hyz c1229180hyzLJJZ = LJJZ();
        if (c1229180hyzLJJZ != null && (qArchLiveData = c1229180hyzLJJZ.a) != null) {
            qArchLiveData.setValue(null);
        }
    }

    public final boolean LJLIL() {
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatus() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        ComponentActivity componentActivity;
        C1BN0 mPFTabChangeAbility;
        EventBusWrapper.unregister(this);
        Activity activityP = this.a.getActivityP();
        if ((activityP instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityP) != null && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(componentActivity)) != null) {
            mPFTabChangeAbility.bH0(this.f9849m);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        LJL("page_select");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onConfigurationChanged(Configuration configuration) {
        C1229180hyz c1229180hyzLIZ;
        QArchLiveData<Aweme> qArchLiveData;
        if (LJLIL() && (c1229180hyzLIZ = C1229170hyy.LIZ(LJJLIIJ())) != null && (qArchLiveData = c1229180hyzLIZ.c) != null && qArchLiveData.getValue() != null) {
            LJL("click_blank");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0hzQ] */
    public DetailPagePauseFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(feedContext, 264));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 197));
        this.f9849m = new InterfaceC1234520i7b() { // from class: X.0hzQ
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                this.a.LJL("tab_change");
            }
        };
    }

    public final void LJL(String str) {
        C1229180hyz c1229180hyzLJJZ;
        QArchLiveData<Aweme> qArchLiveData;
        C1229180hyz c1229180hyzLJJZ2;
        QArchLiveData<Aweme> qArchLiveData2;
        if (((Boolean) DetailPagePauseConfig.LIZLLL.getValue()).booleanValue() && (c1229180hyzLJJZ = LJJZ()) != null && (qArchLiveData = c1229180hyzLJJZ.b) != null && qArchLiveData.getValue() != null && (c1229180hyzLJJZ2 = LJJZ()) != null && (qArchLiveData2 = c1229180hyzLJJZ2.b) != null) {
            qArchLiveData2.setValue(null);
        }
        if (DetailPagePauseConfig.LIZIZ()) {
            DetailPagePanelProxy.LIZ(LJJLIIJ(), str);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleDislikeEvent(C2372109Bc event) {
        C1229180hyz c1229180hyzLIZ;
        QArchLiveData<Aweme> qArchLiveData;
        Aweme value;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (DetailPagePauseConfig.LIZIZ() && (c1229180hyzLIZ = C1229170hyy.LIZ(LJJLIIJ())) != null && (qArchLiveData = c1229180hyzLIZ.c) != null && (value = qArchLiveData.getValue()) != null) {
            String aid2 = value.getAid();
            Aweme aweme = event.LIZIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                DetailPagePanelProxy.LIZ(LJJLIIJ(), "click_blank");
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCommentDialogEvent(C1043940dAD event) {
        boolean z;
        C1229180hyz c1229180hyzLIZ;
        QArchLiveData<Aweme> qArchLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!DetailPagePauseConfig.LIZIZ()) {
            return;
        }
        int i = event.LIZ;
        if (1 == i) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
        if (1 == i && LJLIL() && (c1229180hyzLIZ = C1229170hyy.LIZ(LJJLIIJ())) != null && (qArchLiveData = c1229180hyzLIZ.c) != null && qArchLiveData.getValue() != null) {
            LJL("click_blank");
        }
    }

    @Subscribe
    public final void onSeekBarDragEvent(C545980LMr event) {
        C1229180hyz c1229180hyzLIZ;
        QArchLiveData<Aweme> qArchLiveData;
        Aweme value;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (DetailPagePauseConfig.LIZIZ() && event.LIZ && (c1229180hyzLIZ = C1229170hyy.LIZ(LJJLIIJ())) != null && (qArchLiveData = c1229180hyzLIZ.c) != null && (value = qArchLiveData.getValue()) != null) {
            String aid2 = value.getAid();
            Aweme aweme = event.LIZIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                DetailPagePanelProxy.LIZ(LJJLIIJ(), "click_blank");
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlayerControllerVideoStatusEvent(PlayerControllerVideoStatusEvent event) {
        String aid;
        String aid2;
        Aweme aweme;
        String aid3;
        C20199513u2 c20199513u2V01;
        VideoItemParams videoItemParams;
        QArchLiveData<Aweme> qArchLiveData;
        Boolean boolValueOf;
        VideoItemParams videoItemParams2;
        QArchLiveData<String> qArchLiveData2;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(event, "event");
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        String str = null;
        if (currentViewHolderP != null && (aweme2 = currentViewHolderP.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        Boolean bool = event.LJFF;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            C1229180hyz c1229180hyzLJJZ = LJJZ();
            if (c1229180hyzLJJZ != null) {
                c1229180hyzLJJZ.d = "landscape_sync_pause";
            }
            C1229180hyz c1229180hyzLJJZ2 = LJJZ();
            if (c1229180hyzLJJZ2 != null && (qArchLiveData2 = c1229180hyzLJJZ2.a) != null) {
                qArchLiveData2.setValue(null);
            }
        } else if (event.LIZJ == 1 && Intrinsics.areEqual(event.LIZIZ, getEventType()) && Intrinsics.areEqual(event.getIsFromUser(), bool2)) {
            Aweme aweme3 = event.LIZ;
            if (aweme3 != null) {
                aid2 = aweme3.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid2, aid) && (aweme = event.LIZ) != null && (aid3 = aweme.getAid()) != null && aid3.length() != 0) {
                if (!C857370XdU.LIZIZ(aweme, getEventType())) {
                    IDppPauseSettingService iDppPauseSettingServiceLIZIZ = DppPauseSettingImpl.LIZIZ();
                    if (iDppPauseSettingServiceLIZIZ != null && !iDppPauseSettingServiceLIZIZ.isOpen()) {
                        C1229180hyz c1229180hyzLJJZ3 = LJJZ();
                        if (c1229180hyzLJJZ3 != null) {
                            c1229180hyzLJJZ3.d = "setting_close";
                        }
                    } else {
                        C1229180hyz c1229180hyzLJJZ4 = LJJZ();
                        if (c1229180hyzLJJZ4 != null) {
                            c1229180hyzLJJZ4.d = "aweme_invalid";
                        }
                    }
                } else {
                    IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(LJJLIIJ(), getEventType());
                    if (pinchViewModel != null && pinchViewModel.Eg1()) {
                        C1229180hyz c1229180hyzLJJZ5 = LJJZ();
                        if (c1229180hyzLJJZ5 != null) {
                            c1229180hyzLJJZ5.d = "avoid_pinch";
                        }
                    } else if (LJLIL() && this.l) {
                        C1229180hyz c1229180hyzLJJZ6 = LJJZ();
                        if (c1229180hyzLJJZ6 != null) {
                            c1229180hyzLJJZ6.d = "avoid_comment";
                        }
                    } else {
                        if (((Boolean) DetailPagePauseConfig.LIZLLL.getValue()).booleanValue()) {
                            C1229180hyz c1229180hyzLJJZ7 = LJJZ();
                            if (c1229180hyzLJJZ7 != null) {
                                c1229180hyzLJJZ7.d = "wait_show_btn";
                            }
                            C1229180hyz c1229180hyzLJJZ8 = LJJZ();
                            if (c1229180hyzLJJZ8 != null && (qArchLiveData = c1229180hyzLJJZ8.b) != null) {
                                qArchLiveData.setValue(aweme);
                            }
                        }
                        if (DetailPagePauseConfig.LIZIZ()) {
                            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                            if (mPFHomeTabBubbleAbility != null) {
                                c20199513u2V01 = mPFHomeTabBubbleAbility.V01();
                            } else {
                                c20199513u2V01 = null;
                            }
                            if (c20199513u2V01 instanceof C1BTI) {
                                C1229180hyz c1229180hyzLJJZ9 = LJJZ();
                                if (c1229180hyzLJJZ9 != null) {
                                    c1229180hyzLJJZ9.d = "avoid_bubble";
                                }
                            } else {
                                IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
                                if (currentViewHolderP2 != null && (videoItemParams = currentViewHolderP2.getVideoItemParams()) != null) {
                                    C857510Xdi c857510Xdi = new C857510Xdi();
                                    c857510Xdi.LIZ = Boolean.FALSE;
                                    C2VariableStore.INSTANCE.getClass();
                                    c857510Xdi.LIZIZ = C2VariableStore.LJII();
                                    DetailPagePanelProxy.LJIIL(LJJLIIJ(), videoItemParams, "video_play_pause", c857510Xdi);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (event.LIZJ == 1 && Intrinsics.areEqual(event.LIZIZ, getEventType())) {
            IFeedViewHolder currentViewHolderP3 = this.a.getCurrentViewHolderP();
            if (currentViewHolderP3 != null && (videoItemParams2 = currentViewHolderP3.getVideoItemParams()) != null) {
                boolValueOf = Boolean.valueOf(videoItemParams2.isDetailPagePausePanelShow);
            } else {
                boolValueOf = null;
            }
            C1229180hyz c1229180hyzLJJZ10 = LJJZ();
            if (c1229180hyzLJJZ10 != null) {
                str = c1229180hyzLJJZ10.d;
            }
            Task.callInBackground(new ACallableS16S1200000_4(event, boolValueOf, str, 4));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity fragmentActivity;
        LifecycleCoroutineScope lifecycleScope;
        EventBusWrapper.register(this);
        Activity activityP = this.a.getActivityP();
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(fragmentActivity);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(this.f9849m);
            }
            this.a.feedPlayerContext().observer(fragmentActivity, new FeedPlayContextObserver() { // from class: X.0mMl
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_Playing;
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
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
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
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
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
                public final void Na(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                    LIZ(param.getId());
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
                    LIZ(param.getId());
                }

                public final void LIZ(String str) {
                    String aid;
                    String value;
                    QArchLiveData<String> qArchLiveData;
                    QArchLiveData<String> qArchLiveData2;
                    Aweme aweme;
                    IFeedViewHolder currentViewHolderP = this.a.a.getCurrentViewHolderP();
                    if (currentViewHolderP != null && (aweme = currentViewHolderP.getAweme()) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    C1229180hyz c1229180hyzLJJZ = this.a.LJJZ();
                    if (c1229180hyzLJJZ != null && (qArchLiveData2 = c1229180hyzLJJZ.a) != null) {
                        value = qArchLiveData2.getValue();
                    } else {
                        value = null;
                    }
                    if (Intrinsics.areEqual(value, aid)) {
                        C1229180hyz c1229180hyzLJJZ2 = this.a.LJJZ();
                        if (c1229180hyzLJJZ2 != null && (qArchLiveData = c1229180hyzLJJZ2.a) != null) {
                            qArchLiveData.setValue(null);
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.areEqual(str, aid)) {
                        this.a.LJL("resume");
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
            if (DetailPagePauseConfig.LIZIZ()) {
                FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(fragmentActivity, getEventType());
                if (pinchViewModel != null) {
                    pinchViewModel.TI0(getFragment(), new AObjectS164S0100000_26(fragmentActivity, 57));
                }
                IPinchViewModel pinchViewModel2 = feedPinchService.getPinchViewModel(fragmentActivity, getEventType());
                if (pinchViewModel2 != null) {
                    pinchViewModel2.V30(getFragment(), new AObjectS164S0100000_26(fragmentActivity, 58));
                }
                Fragment fragment = getFragment();
                if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
                    lifecycleScope.launchWhenCreated(new DetailPagePauseFeedComponent$onViewCreated$1$4(this, null));
                }
            }
        }
    }
}
