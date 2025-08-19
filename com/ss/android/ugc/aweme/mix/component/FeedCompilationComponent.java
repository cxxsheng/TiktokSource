package com.ss.android.ugc.aweme.mix.component;

import X.C03F8;
import X.C1397990mNG;
import X.C1689420txJ;
import X.C1690660tzJ;
import X.C1694520u5X;
import X.C1694890u68;
import X.C1697760uAl;
import X.C1699130uCy;
import X.C1699210uD6;
import X.C1699570uDg;
import X.C1699650uDo;
import X.C1699660uDp;
import X.C556810Lls;
import X.InterfaceC1659530tB6;
import X.RunnableC1699160uD1;
import X.RunnableC1699170uD2;
import Y.AComparatorS56S0000000_2;
import Y.AObjectS144S0100000_4;
import Y.AObjectS84S0200000_29;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.experiment.CompilationAutoShowPanelInnerExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.experiment.CompilationPlayFinishExperiment;
import com.ss.android.ugc.aweme.feed.experiment.CompilationPlayObserverOptExperiment;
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
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.mix2btn.Mix2BtnViewModel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.model.MixPageConfig;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS31S0010000_21;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedCompilationComponent extends AbsFeedComponent {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f11292t = 0;
    public String j;
    public LoadingDialog k;
    public RunnableC1699160uD1 l;

    /* renamed from: m, reason: collision with root package name */
    public RunnableC1699170uD2 f11293m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final C1397990mNG q;
    public final AObjectS84S0200000_29 r;
    public final AObjectS144S0100000_4 s;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedCompilationComponent";
    }

    public final C1699570uDg LJL() {
        return (C1699570uDg) this.o.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        EventBusWrapper.register(this);
    }

    public final void LJLIL(Aweme aweme) {
        boolean z;
        NextLiveData<Aweme> nextLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyNextEpLoaded: ");
        if (aweme != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i("FeedCompilationComponent", StringBuilderCache.release(sb));
        Mix2BtnViewModel mix2BtnViewModel = (Mix2BtnViewModel) this.n.getValue();
        if (mix2BtnViewModel != null && (nextLiveData = mix2BtnViewModel.f) != null) {
            nextLiveData.setValue(aweme);
        }
    }

    public final void LJLJJLL(C556810Lls c556810Lls) {
        LifecycleOwner fragment;
        C556810Lls c556810Lls2;
        LiveData liveDataOl1;
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        Lazy lazy = CompilationPlayObserverOptExperiment.LIZ;
        if (((Number) CompilationPlayObserverOptExperiment.LIZ.getValue()).intValue() == 1 && (fragment = getFragment()) != null) {
            if (c556810Lls != null && (aVar = c556810Lls.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.e) != null) {
                mutableLiveData.removeObservers(fragment);
            }
            C1699570uDg c1699570uDgLJL = LJL();
            if (c1699570uDgLJL != null && (c556810Lls2 = c1699570uDgLJL.a) != null && (liveDataOl1 = c556810Lls2.ol1()) != null) {
                liveDataOl1.removeObservers(fragment);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0mNG] */
    public FeedCompilationComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 577));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 539));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 572));
        this.q = new FeedPlayContextObserver() { // from class: X.0mNG
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0;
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
            public final void Pz(FeedPlayProgressParam param) {
                float f;
                Intrinsics.checkNotNullParameter(param, "param");
                if (C21629519e6.LJJJIL(this.a.getCurrentAweme())) {
                    return;
                }
                if (CompilationPlayFinishExperiment.LIZIZ()) {
                    f = 1.0f;
                } else {
                    f = 50.0f;
                }
                if (param.LJFF() > f) {
                    feedContext.feedPlayerContext().removeObserverForever(this);
                    this.a.LJJZ(0, null);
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
        };
        this.r = new AObjectS84S0200000_29(this, feedContext, 2);
        this.s = new AObjectS144S0100000_4(this, 246);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0100  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r7) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.component.FeedCompilationComponent.onPageSelected(int):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Mix2BtnViewModel mix2BtnViewModel;
        Fragment fragment = getFragment();
        if (fragment != null && (mix2BtnViewModel = (Mix2BtnViewModel) this.n.getValue()) != null) {
            mix2BtnViewModel.b.observe(fragment, new C03F8(new ALambdaS885S0100000_1(this, 223)));
            QLiveData qLiveData = (QLiveData) mix2BtnViewModel.a.getValue();
            Fragment fragment2 = getFragment();
            Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            qLiveData.observe(fragment2, this.s);
            NextLiveData<String> nextLiveData = mix2BtnViewModel.c;
            Fragment fragment3 = getFragment();
            Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            nextLiveData.observe(fragment3, new C03F8(new ALambdaS888S0100000_4(this, 583)));
            NextLiveData<String> nextLiveData2 = mix2BtnViewModel.d;
            Fragment fragment4 = getFragment();
            Intrinsics.checkNotNull(fragment4, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            nextLiveData2.observe(fragment4, new C03F8(new ALambdaS888S0100000_4(this, 584)));
            NextLiveData<Boolean> nextLiveData3 = mix2BtnViewModel.e;
            Fragment fragment5 = getFragment();
            Intrinsics.checkNotNull(fragment5, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            nextLiveData3.observe(fragment5, new C03F8(new ALambdaS888S0100000_4(this, 585)));
        }
    }

    public final void LJJZ(int i, String str) {
        C556810Lls c556810Lls;
        long j;
        long j2;
        Context contextP;
        Aweme currentAweme;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        MixStruct mixInfo2;
        MixStatisStruct mixStatisStruct2;
        C1699570uDg c1699570uDgLJL = LJL();
        if (c1699570uDgLJL != null && (c556810Lls = c1699570uDgLJL.a) != null) {
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null && (mixInfo2 = currentAweme2.getMixInfo()) != null && (mixStatisStruct2 = mixInfo2.statis) != null) {
                j = mixStatisStruct2.currentEpisode;
            } else {
                j = Long.MAX_VALUE;
            }
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null && (mixInfo = currentAweme3.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
                j2 = mixStatisStruct.updatedToEpisode;
            } else {
                j2 = Long.MIN_VALUE;
            }
            if (j >= j2) {
                if (i != 0) {
                    if (i == 1 && (currentAweme = getCurrentAweme()) != null) {
                        LJLJI(currentAweme, null, str);
                        return;
                    }
                    return;
                }
                LJLIL(null);
                return;
            }
            long j3 = 1 + j;
            if (c556810Lls.Ql1(j3)) {
                if (i != 0) {
                    if (i == 1) {
                        Aweme awemeIl1 = c556810Lls.Il1(j3);
                        if (awemeIl1 != null) {
                            LJLJI(awemeIl1, Boolean.FALSE, str);
                            return;
                        } else {
                            LJLJI(getCurrentAweme(), null, str);
                            return;
                        }
                    }
                    return;
                }
                LJLIL(c556810Lls.Il1(j3));
                return;
            }
            if (BaseDataFlowViewModel.this.q) {
                if (i != 0) {
                    if (i == 1) {
                        this.l = new RunnableC1699160uD1(this, c556810Lls, j, str);
                        LoadingDialog loadingDialog = this.k;
                        if ((loadingDialog == null || !loadingDialog.isShowing()) && Intrinsics.areEqual(BaseDataFlowViewModel.this.e.getValue(), Boolean.TRUE) && (contextP = this.a.getContextP()) != null) {
                            this.k = LoadingDialog.show(contextP, "");
                        }
                    }
                } else {
                    this.f11293m = new RunnableC1699170uD2(this, c556810Lls, j);
                }
                c556810Lls.rl1(null);
            }
        }
    }

    public final void LJLJI(Aweme aweme, Boolean bool, String str) {
        boolean zBooleanValue;
        String aid;
        String str2;
        String aid2;
        String authorUid;
        String aid3;
        String str3;
        String strOptString;
        C556810Lls c556810Lls;
        C1699660uDp c1699660uDpLIZ;
        CompilationFlow compilationFlowLIZ;
        String first;
        VideoItemParams videoItemParams;
        Aweme aweme2;
        String strRelease = str;
        if (aweme == null) {
            return;
        }
        int i = 0;
        if (C1694890u68.LJ(aweme)) {
            zBooleanValue = false;
        } else if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else if (C1699130uCy.LJIIJJI(aweme)) {
            zBooleanValue = true;
        } else {
            zBooleanValue = ((Boolean) CompilationAutoShowPanelInnerExp.LIZ.getValue()).booleanValue();
        }
        if (strRelease == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click_");
            sb.append(getEventType());
            sb.append("_bar");
            strRelease = StringBuilderCache.release(sb);
        }
        String aid4 = aweme.getAid();
        Aweme currentAweme = getCurrentAweme();
        List<Aweme> listNl1 = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(aid4, aid);
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null && (aweme2 = videoItemParams.getAweme()) != null) {
            i = aweme2.photosCurPos;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow", "homepage_fresh", "homepage_familiar"});
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        MixVideoParam mixVideoParam = new MixVideoParam();
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null) {
            str2 = mixInfo.mixId;
        } else {
            str2 = null;
        }
        mixVideoParam.setMixId(str2);
        mixVideoParam.setMixInfo(aweme.getMixInfo());
        mixVideoParam.setAid(aweme.getAid());
        mixVideoParam.setPreviousPage(getEventType());
        mixVideoParam.enterMethod = strRelease;
        mixVideoParam.enterEpisode = C1694890u68.LJFF(aweme);
        mixVideoParam.setFeedMixBar(true);
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            aid2 = currentAweme2.getAid();
        } else {
            aid2 = null;
        }
        mixVideoParam.feedAid = aid2;
        Aweme currentAweme3 = getCurrentAweme();
        if (currentAweme3 != null) {
            authorUid = currentAweme3.getAuthorUid();
        } else {
            authorUid = null;
        }
        mixVideoParam.feedAuthorId = authorUid;
        mixVideoParam.setStructureEnterMethod("compilation_bar");
        mixVideoParam.setShowDialogMixList(zBooleanValue);
        mixVideoParam.compensateVideoPlayEvent = zAreEqual;
        mixVideoParam.setPhotoPosition(i);
        mixVideoParam.compilationEnterMethod = strRelease;
        mixVideoParam.showMixCollectHint = aweme.showMixCollectHint;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(getFragment());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        mixVideoParam.setSourceBtmToken(btmSDK.createJumpSourceBtmToken("c70244.d2137", pageFinderVia, null));
        String str4 = "";
        if (!listListOf.contains(getEventType())) {
            aid3 = "";
        } else {
            aid3 = aweme.getAid();
        }
        mixVideoParam.setMixFromGroupId(aid3);
        mixVideoParam.setOfflineType(aweme.getOfflineType());
        AhaUtil.Companion.getClass();
        Json json = Json.INSTANCE;
        MixStruct mixInfo2 = aweme.getMixInfo();
        if (mixInfo2 != null) {
            str3 = mixInfo2.extra;
        } else {
            str3 = null;
        }
        JSONObject jSONObjectString2JSONObject = json.string2JSONObject(str3);
        if (jSONObjectString2JSONObject != null) {
            strOptString = jSONObjectString2JSONObject.optString("log_extra");
        } else {
            strOptString = null;
        }
        mixVideoParam.setLogExtra(strOptString);
        if (Intrinsics.areEqual(getEventType(), "homepage_mediumvideo") && LJJLIL() == 0) {
            HashMap<String, String> logExtraMap = mixVideoParam.logExtraMap;
            Intrinsics.checkNotNullExpressionValue(logExtraMap, "logExtraMap");
            logExtraMap.put("compilation_recommend_type", C1689420txJ.LIZJ(aweme));
            HashMap<String, String> logExtraMap2 = mixVideoParam.logExtraMap;
            Intrinsics.checkNotNullExpressionValue(logExtraMap2, "logExtraMap");
            Pair<String, String> pairLIZIZ = C1689420txJ.LIZIZ(aweme);
            if (pairLIZIZ != null && (first = pairLIZIZ.getFirst()) != null) {
                str4 = first;
            }
            logExtraMap2.put("data_type", str4);
            HashMap<String, String> logExtraMap3 = mixVideoParam.logExtraMap;
            Intrinsics.checkNotNullExpressionValue(logExtraMap3, "logExtraMap");
            logExtraMap3.put("card_type", C1689420txJ.LIZ(aweme));
        }
        if (!C1697760uAl.LIZIZ.LJIIZILJ(aweme) && !C1694520u5X.LIZIZ.LJIIJJI(aweme)) {
            if (aweme.getOfflineType() == 1) {
                OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                List listLJIIZILJ = OfflineActiveDownloadManager.LJIIZILJ();
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) listLJIIZILJ).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getMixId(), aweme.getMixId())) {
                        arrayList.add(next);
                    }
                }
                listNl1 = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS56S0000000_2(11));
            } else {
                long jLJFF = C1694890u68.LJFF(aweme);
                C1699210uD6 c1699210uD6 = (C1699210uD6) this.p.getValue();
                if (c1699210uD6 != null && (c1699660uDpLIZ = C1699650uDo.LIZ(c1699210uD6.Yk1(null), jLJFF, null, null, 6)) != null && (compilationFlowLIZ = c1699660uDpLIZ.LIZ()) != null && (listNl1 = compilationFlowLIZ.nl1()) != null && (!((ArrayList) listNl1).isEmpty())) {
                    if (listNl1 == null) {
                        listNl1 = CollectionsKt__CollectionsJVMKt.listOf(aweme);
                    }
                } else {
                    C1699570uDg c1699570uDgLJL = LJL();
                    if (c1699570uDgLJL != null && (c556810Lls = c1699570uDgLJL.a) != null) {
                        listNl1 = c556810Lls.nl1();
                        if (listNl1 == null) {
                        }
                    }
                    listNl1 = CollectionsKt__CollectionsJVMKt.listOf(aweme);
                }
            }
        }
        C1699130uCy.LIZ.LIZJ(fragmentActivityLJJLIIJ, mixVideoParam, aweme, listNl1, new MixPageConfig(new ALambdaS31S0010000_21(zAreEqual, 1), false, 0, 6, null));
    }
}
