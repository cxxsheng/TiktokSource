package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay;

import X.C1328480kZ9;
import X.C1399830mQE;
import X.C1399840mQF;
import X.C1678800tgB;
import X.C1678830tgE;
import X.C815310Vrq;
import X.InterfaceC1659530tB6;
import X.InterfaceC1678850tgG;
import X.InterfaceC20106713f4;
import X.InterfaceC20194413tD;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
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
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay.ListenAwemeComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay.ListenAwemeSpeedSyncAb;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.listen.IListenAwemeService;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AwemeListenStruct;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ListenAwemeComponent extends AbsFeedComponent {
    public static final Set<String> o = SetsKt__SetsKt.setOf((Object[]) new String[]{"content_aggregation", "", null});
    public final Lazy j;
    public final C1678800tgB k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C1678830tgE f9934m;
    public C1399840mQF n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ListenAwemeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, (C1399830mQE) this.j.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        C1399840mQF c1399840mQF = this.n;
        if (c1399840mQF != null) {
            c1399840mQF.b = false;
        }
        ((IListenAwemeService) this.l.getValue()).LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void showLoadMoreError(Exception err) {
        InterfaceC1678850tgG interfaceC1678850tgG;
        Intrinsics.checkNotNullParameter(err, "err");
        C1678830tgE c1678830tgE = this.f9934m;
        if (c1678830tgE != null && (interfaceC1678850tgG = c1678830tgE.LIZ) != null) {
            interfaceC1678850tgG.Fh(err);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tgB] */
    public ListenAwemeComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 325));
        this.k = new InterfaceC20194413tD() { // from class: X.0tgB
            @Override // X.InterfaceC20194413tD
            public final void LJ() {
            }

            @Override // X.InterfaceC20194413tD
            public final void LIZ(Aweme aweme, EntranceParam entranceParam, C1678810tgC status) {
                String aid;
                String aid2;
                final String aid3;
                FragmentActivity fragmentActivity;
                String aid4;
                Intrinsics.checkNotNullParameter(entranceParam, "entranceParam");
                Intrinsics.checkNotNullParameter(status, "status");
                ListenAwemeComponent listenAwemeComponent = this.LIZ;
                String aid5 = null;
                listenAwemeComponent.f9934m = null;
                listenAwemeComponent.a.feedPlayerContext().LJIIJ().LLIIJLIL().setLoop(true);
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                Aweme currentAweme = this.LIZ.getCurrentAweme();
                if (currentAweme == null || (aid2 = currentAweme.getAid()) == null) {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid, aid2)) {
                    this.LIZ.a.feedPlayerContext().LJIIJ().setSpeed(status.LIZ);
                    FragmentActivity fragmentActivityLJJLIIJ = this.LIZ.LJJLIIJ();
                    if (!fragmentActivityLJJLIIJ.isDestroyed()) {
                        ((C1656390t62) new ViewModelProvider(fragmentActivityLJJLIIJ).get(C1656390t62.class)).e = true;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exit listen  ");
                    sb.append(status.LIZ);
                    ALog.d("ListenAwemeComponent", StringBuilderCache.release(sb));
                }
                if (!Intrinsics.areEqual("homepage_hot", this.LIZ.getEventType()) && !C816080Vt5.LIZ.LJII(this.LIZ.getEventType())) {
                    C1399840mQF c1399840mQF = this.LIZ.n;
                    if (c1399840mQF != null) {
                        c1399840mQF.b = true;
                    }
                    if (aweme != null && (aid4 = aweme.getAid()) != null && aid4.length() > 0) {
                        Integer numValueOf = Integer.valueOf(this.LIZ.a.feedDataContext().getAwemePosition(aid4));
                        ListenAwemeComponent listenAwemeComponent2 = this.LIZ;
                        int iIntValue = numValueOf.intValue();
                        if (iIntValue >= 0 && iIntValue < listenAwemeComponent2.a.feedDataContext().getItemCount()) {
                            ListenAwemeComponent listenAwemeComponent3 = this.LIZ;
                            int iIntValue2 = numValueOf.intValue();
                            listenAwemeComponent3.getClass();
                            ListenAwemeComponent.LJJZ(aweme);
                            listenAwemeComponent3.a.feedViewPagerContext().LJIILJJIL(iIntValue2);
                            FeedPlayerContext feedPlayerContext = listenAwemeComponent3.a.feedPlayerContext();
                            String aid6 = aweme.getAid();
                            if (aid6 == null) {
                                aid6 = "";
                            }
                            feedPlayerContext.LJJIIJZLJL(aid6);
                        }
                    }
                } else {
                    this.LIZ.getClass();
                    ListenAwemeComponent.LJJZ(aweme);
                    final ListenAwemeComponent listenAwemeComponent4 = this.LIZ;
                    listenAwemeComponent4.getClass();
                    if (aweme != null && !C2272281Dq3.LIZIZ.LIZJ(aweme) && (aid3 = aweme.getAid()) != null && aid3.length() > 0) {
                        int awemePosition = listenAwemeComponent4.a.feedDataContext().getAwemePosition(aid3);
                        if (awemePosition >= 0) {
                            listenAwemeComponent4.a.feedViewPagerContext().LJIILJJIL(awemePosition);
                            listenAwemeComponent4.a.feedPlayerContext().LJJIIJZLJL(aid3);
                            listenAwemeComponent4.a.feedPlayerContext().LJIIJ().setSpeed(status.LIZ);
                        } else {
                            int itemCount = listenAwemeComponent4.a.feedDataContext().getItemCount();
                            Integer numValueOf2 = Integer.valueOf(listenAwemeComponent4.LJJLIL());
                            if (numValueOf2.intValue() < itemCount) {
                                itemCount = numValueOf2.intValue() + 1;
                            }
                            listenAwemeComponent4.a.feedDataContext().LJIILL("listen_sync_feed", aweme, itemCount);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("insert status ");
                            sb2.append(aid3);
                            ALog.d("ListenAwemeComponent", StringBuilderCache.release(sb2));
                            listenAwemeComponent4.a.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mO0
                                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                                }

                                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                                }

                                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                                public final long getFeedPlayerContextFlags() {
                                    return FeedPlayContextObserver.B0;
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
                                    IFeedViewHolder currentViewHolder;
                                    ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
                                    Intrinsics.checkNotNullParameter(param, "param");
                                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("resume play ");
                                    sb3.append(param.getId());
                                    sb3.append(' ');
                                    sb3.append(aid3);
                                    ALog.d("ListenAwemeComponent", StringBuilderCache.release(sb3));
                                    if (Intrinsics.areEqual(param.getId(), aid3) && (currentViewHolder = listenAwemeComponent4.getCurrentViewHolder()) != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolder.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
                                        contentConsumptionViewHolderDelegate.hideCover("bg_play");
                                    }
                                    listenAwemeComponent4.a.feedPlayerContext().removeObserverForever(this);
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
                            int awemePosition2 = listenAwemeComponent4.a.feedDataContext().getAwemePosition(aid3);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("insert newPos === ");
                            sb3.append(itemCount);
                            sb3.append(' ');
                            sb3.append(awemePosition2);
                            ALog.d("ListenAwemeComponent", StringBuilderCache.release(sb3));
                            listenAwemeComponent4.a.feedViewPagerContext().LJIILJJIL(awemePosition2);
                            listenAwemeComponent4.a.feedPlayerContext().LJJIIJZLJL(aid3);
                            listenAwemeComponent4.a.feedPlayerContext().LJIIJ().setSpeed(status.LIZ);
                            if (aweme.getOtherParam("to_listen_aweme") == null) {
                                listenAwemeComponent4.a.getFeedParamP().setEnterMethodValue("slide");
                            }
                        }
                    }
                }
                ListenAwemeComponent listenAwemeComponent5 = this.LIZ;
                listenAwemeComponent5.getClass();
                if (aweme != null && aweme.getOtherParam("to_listen_aweme") == null) {
                    listenAwemeComponent5.a.feedMobContext().LJ();
                }
                ((IListenAwemeService) this.LIZ.l.getValue()).LJIIIIZZ(this);
                if (((Boolean) ListenAwemeSpeedSyncAb.LIZ.getValue()).booleanValue()) {
                    Activity activityP = this.LIZ.a.getActivityP();
                    if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
                        ListenAwemeComponent listenAwemeComponent6 = this.LIZ;
                        NextLiveData<Triple<String, String, Float>> nextLiveData = ((C1656390t62) ViewModelProviders.of(fragmentActivity).get(C1656390t62.class)).a;
                        Aweme currentAweme2 = listenAwemeComponent6.getCurrentAweme();
                        if (currentAweme2 != null) {
                            aid5 = currentAweme2.getAid();
                        }
                        nextLiveData.setValue(new Triple<>(aid5, listenAwemeComponent6.a.getFeedParamP().getEventType(), Float.valueOf(listenAwemeComponent6.a.feedPlayerContext().LJII())));
                    }
                }
            }
        };
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(318));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public static void LJJZ(Aweme aweme) {
        AwemeListenStruct awemeListenStruct;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (aweme == null || (awemeListenStruct = aweme.awemeListenStruct) == null) {
                awemeListenStruct = new AwemeListenStruct();
            }
            awemeListenStruct.musicCoverListen = 1;
            if (aweme != null) {
                aweme.awemeListenStruct = awemeListenStruct;
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (aweme != null) {
            aweme.putOtherParams("from_listen_aweme", 1);
        }
        AwemeService.LJIJI().LLIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        InterfaceC1678850tgG interfaceC1678850tgG;
        Intrinsics.checkNotNullParameter(list, "list");
        C1678830tgE c1678830tgE = this.f9934m;
        if (c1678830tgE != null && (interfaceC1678850tgG = c1678830tgE.LIZ) != null) {
            interfaceC1678850tgG.Eh(list, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        InterfaceC1678850tgG interfaceC1678850tgG;
        Intrinsics.checkNotNullParameter(list, "list");
        C1678830tgE c1678830tgE = this.f9934m;
        if (c1678830tgE != null && (interfaceC1678850tgG = c1678830tgE.LIZ) != null) {
            interfaceC1678850tgG.Dh(list, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1399840mQF c1399840mQF = (C1399840mQF) ViewModelProviders.of(LJJLIIJ()).get(C1399840mQF.class);
        this.n = c1399840mQF;
        Fragment fragment = getFragment();
        if (fragment != null) {
            c1399840mQF.a.observe(fragment, new Observer<C815310Vrq>() { // from class: X.0tgD
                /* JADX WARN: Removed duplicated region for block: B:61:0x01a4  */
                /* JADX WARN: Type inference failed for: r3v32, types: [X.0tgE] */
                /* JADX WARN: Type inference failed for: r3v33, types: [X.0tgE] */
                @Override // androidx.lifecycle.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onChanged(java.lang.Object r39) {
                    /*
                        Method dump skipped, instructions count: 544
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1678820tgD.onChanged(java.lang.Object):void");
                }
            });
        }
        Fragment fragment2 = getFragment();
        if (fragment2 != null) {
            C1328480kZ9.LIZ(fragment2).LIZIZ(InterfaceC20106713f4.class, (C1399830mQE) this.j.getValue());
        }
    }
}
