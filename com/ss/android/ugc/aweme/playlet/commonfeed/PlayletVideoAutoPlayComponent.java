package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C0LMC;
import X.C1233050i5E;
import X.C13J7;
import X.C13S7;
import X.C1656390t62;
import X.C1678740tg5;
import X.C1690660tzJ;
import X.C1690690tzM;
import X.C1691500u0f;
import X.C1692520u2J;
import X.C1693640u47;
import X.C1693940u4b;
import X.C1694520u5X;
import X.C1694630u5i;
import X.C1695010u6K;
import X.C1695130u6W;
import X.C1695610u7I;
import X.C1695620u7J;
import X.C1695660u7N;
import X.C1695870u7i;
import X.C1697090u9g;
import X.C1697320uA3;
import X.C1697330uA4;
import X.C1697360uA7;
import X.C1697370uA8;
import X.C1697580uAT;
import X.C1697690uAe;
import X.C1697760uAl;
import X.C1698550uC2;
import X.C1698720uCJ;
import X.C1CZ5;
import X.C20055213Sh;
import X.C20073313Zg;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import X.InterfaceC1695680u7P;
import X.InterfaceC20053613Rr;
import Y.AObjectS151S0100000_13;
import Y.AObjectS170S0100000_33;
import Y.AObjectS87S0200000_33;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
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
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdForcePlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletAutoPlayIgnorePopView;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletAutoPlayTimeConfig;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletVideoAutoPlayComponent;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletVideoAutoPlayFailDetail;
import com.ss.android.ugc.aweme.playlet.exp.PlayletAutoPlayPrepareOpt;
import com.ss.android.ugc.aweme.playlet.exp.PlayletAutoPlayReplaceNextPrepareExp;
import com.ss.android.ugc.aweme.playlet.exp.PlayletPreloadSizeExp;
import com.ss.android.ugc.aweme.playlet.history.PlayletProgressHistoryManager;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.setting.PlayletAutoPlayAllowOpt;
import com.ss.android.ugc.aweme.playlet.setting.PlayletBlackScreenFixSetting;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.experiment.PrerenderWithoutSurfaceOptExperiment;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.SeriesHighlight;
import com.ss.ugc.aweme.SeriesOutflowContinuePlayInfo;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class PlayletVideoAutoPlayComponent extends AbsFeedComponent {
    public String A;
    public final Lazy B;
    public final Lazy C;
    public C1697580uAT D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC20053613Rr f11623J;
    public final C1697330uA4 K;
    public final C1697320uA3 L;
    public final AObjectS151S0100000_13 M;
    public final AObjectS170S0100000_33 N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS170S0100000_33 f11624O;
    public final AObjectS170S0100000_33 P;
    public final AObjectS170S0100000_33 Q;
    public AObjectS87S0200000_33 R;
    public Aweme j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f11625m;
    public boolean n;
    public boolean o;
    public String p;
    public final HashSet<String> q;
    public final HashMap<String, Long> r;
    public final HashMap<String, Long> s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<String, Integer> f11626t;
    public final HashMap<String, String> u;
    public final HashMap<String, String> v;
    public InterfaceC1685090tqK w;
    public final C1697360uA7 x;
    public int y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletVideoAutoPlayComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        LLIIJI();
    }

    public final DialogShowingManager LJLJL() {
        return (DialogShowingManager) this.B.getValue();
    }

    public final C1697370uA8 LJLL() {
        return (C1697370uA8) this.E.getValue();
    }

    public final C1695010u6K LJZL() {
        return (C1695010u6K) this.C.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        SeriesFlowVM seriesFlowVM;
        Aweme currentAweme = getCurrentAweme();
        boolean z = false;
        if (currentAweme != null && currentAweme.isSeriesContinueAdAweme()) {
            if (PlayletFeedInsertAdExp.LIZIZ().LJ() == 0 && PlayletFeedInsertAdExp.LIZIZ().LJFF() == 1) {
                z = true;
            }
            C1695010u6K c1695010u6KLJZL = LJZL();
            if (c1695010u6KLJZL != null) {
                seriesFlowVM = c1695010u6KLJZL.a;
            } else {
                seriesFlowVM = null;
            }
            Aweme awemeLJLLI = LJLLI(seriesFlowVM);
            if (PlayletAutoPlayPrepareOpt.LIZ()) {
                LLILL(awemeLJLLI, z);
            } else {
                LLILIL(awemeLJLLI, z);
            }
        }
    }

    public final String LJLJJLL() {
        HashMap<String, String> map = this.v;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.p);
        sb.append('_');
        sb.append(LJJLIL());
        return map.get(StringBuilderCache.release(sb));
    }

    public final long LJLLJ() {
        HashMap<String, Long> map = this.r;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.p);
        sb.append('_');
        sb.append(LJJLIL());
        Long l = map.get(StringBuilderCache.release(sb));
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final long LJLLLL() {
        HashMap<String, Long> map = this.s;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.p);
        sb.append('_');
        sb.append(LJJLIL());
        Long l = map.get(StringBuilderCache.release(sb));
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    public final int LJZ() {
        HashMap<String, Integer> map = this.f11626t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.p);
        sb.append('_');
        sb.append(LJJLIL());
        Integer num = map.get(StringBuilderCache.release(sb));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final String LJZI() {
        HashMap<String, String> map = this.u;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.p);
        sb.append('_');
        sb.append(LJJLIL());
        return map.get(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0037 A[PHI: r3
      0x0037: PHI (r3v2 long) = (r3v1 long), (r3v4 long) binds: [B:25:0x0034, B:18:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLI() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.getCurrentAweme()
            r5 = 1
            if (r1 != 0) goto L8
            return r5
        L8:
            boolean r0 = r1.isSeriesContinueAdAweme()
            if (r0 == 0) goto L15
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C1697690uAe.LIZIZ(r1)
            if (r1 != 0) goto L15
            return r5
        L15:
            com.ss.ugc.aweme.SeriesPlayDetailInfo r0 = r1.seriesPlayInfo
            if (r0 != 0) goto L3a
            com.ss.ugc.aweme.SeriesStructV2 r1 = r1.seriesInfo
            if (r1 == 0) goto L2e
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r1.stats
            if (r0 == 0) goto L2f
            long r3 = r0.currentEpisode
        L23:
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r1.stats
            if (r0 == 0) goto L37
            long r1 = r0.updatedToEpisode
        L29:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L2e
            r5 = 0
        L2e:
            return r5
        L2f:
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r1 == 0) goto L37
            goto L23
        L37:
            r1 = -9223372036854775808
            goto L29
        L3a:
            com.ss.ugc.aweme.SeriesOutflowContinuePlayInfo r0 = r0.outflowContinuePlayInfo
            r3 = 0
            if (r0 == 0) goto L47
            long r1 = r0.nextItemEpisode
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L47
            r5 = 0
        L47:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.commonfeed.PlayletVideoAutoPlayComponent.LLI():boolean");
    }

    public final void LLIIII() {
        String eventType;
        String aid;
        String eventType2 = getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        FeedParam paramP = this.a.getParamP();
        String seriesId = null;
        if (paramP != null) {
            eventType = paramP.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("current_aweme_id", aid);
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            seriesId = currentAweme2.getSeriesId();
        }
        eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
        eventMapBuilderNewBuilder.appendParam("new_api", "0");
        C1697090u9g.LJIILJJIL(eventType2, "playlet_auto_play_preload_start", eventMapBuilderNewBuilder.builder(), getCurrentAweme(), null);
    }

    public final void LLIIJI() {
        SeriesFlowVM seriesFlowVM;
        if (FeedPinchService.INSTANCE.isUnderPinchDependentActivity(this.a.getActivityP(), getEventType())) {
            return;
        }
        try {
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null && currentAweme.isSeriesAweme()) {
                C1695010u6K c1695010u6KLJZL = LJZL();
                if (c1695010u6KLJZL != null && (seriesFlowVM = c1695010u6KLJZL.a) != null) {
                    long jJl1 = seriesFlowVM.Jl1();
                    if (jJl1 > 0) {
                        PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIJIIJIL(new Pair<>(getEventType(), Long.valueOf(jJl1)));
                    }
                }
            } else {
                PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIJIIJIL(null);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.com12.pla89", "recpre1cuepigl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        C1695010u6K c1695010u6KLJZL;
        SeriesFlowVM seriesFlowVM;
        LiveData liveDataOl1;
        this.a.feedPlayerContext().removeObserverForever(this.K);
        this.a.feedPlayerContext().removeObserverForever(this.L);
        this.l = false;
        this.k = false;
        AObjectS87S0200000_33 aObjectS87S0200000_33 = this.R;
        if (aObjectS87S0200000_33 != null && (c1695010u6KLJZL = LJZL()) != null && (seriesFlowVM = c1695010u6KLJZL.a) != null && (liveDataOl1 = seriesFlowVM.ol1()) != null) {
            liveDataOl1.removeObserver(aObjectS87S0200000_33);
        }
        InterfaceC20053613Rr interfaceC20053613Rr = this.f11623J;
        if (interfaceC20053613Rr != null) {
            C13J7.LIZ().LJFF(interfaceC20053613Rr);
        }
        super.onDestroyView();
    }

    public final void LJLIL() {
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedVM2;
        MutableLiveData<Boolean> mutableLiveData;
        FeedItemFragmentVM feedVM3;
        QLiveData<Boolean> qLiveData2;
        String paymentEntranceKey;
        MutableLiveData<Boolean> mutableLiveData2;
        IPaymentService iPaymentServiceLJIILJJIL;
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ;
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            currentViewHolderP.onViewHolderDataChanged();
        }
        if (PlayletBlackScreenFixSetting.LIZ().LIZ()) {
            IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
            if (currentViewHolderP2 != null) {
                currentViewHolderP2.onViewHolderSelected(LJJLIL());
            }
        } else if (PlayletBlackScreenFixSetting.LIZ().LIZIZ()) {
            IFeedViewHolder currentViewHolderP3 = this.a.getCurrentViewHolderP();
            if (currentViewHolderP3 != null && (feedVM3 = currentViewHolderP3.getFeedVM()) != null && (qLiveData2 = feedVM3.d) != null) {
                qLiveData2.setValue(Boolean.TRUE);
            }
            IFeedViewHolder currentViewHolderP4 = this.a.getCurrentViewHolderP();
            if (currentViewHolderP4 != null && (feedVM2 = currentViewHolderP4.getFeedVM()) != null && (mutableLiveData = feedVM2.e6) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
        } else {
            IFeedViewHolder currentViewHolderP5 = this.a.getCurrentViewHolderP();
            if (currentViewHolderP5 != null && (feedVM = currentViewHolderP5.getFeedVM()) != null && (qLiveData = feedVM.d) != null) {
                qLiveData.setValue(Boolean.TRUE);
            }
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            currentAweme.setCeOuterVV(this.y);
        }
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            currentAweme2.setOutBlock(this.z);
        }
        if (C1694520u5X.LIZIZ.LJ(getCurrentAweme())) {
            this.z = true;
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null) {
                currentAweme3.setOutBlock(true);
            }
            MobTrackerChain.Companion.LIZIZ(getEventType(), "ce_is_out_block", ProfileManager.VERSION);
        }
        InterfaceC1685090tqK interfaceC1685090tqK = this.w;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LJJII(this.x);
        }
        InterfaceC1685090tqK interfaceC1685090tqKLJI = null;
        this.w = null;
        IFeedViewHolder currentViewHolderP6 = this.a.getCurrentViewHolderP();
        if (currentViewHolderP6 != null && (videoItemParams = currentViewHolderP6.getVideoItemParams()) != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            paymentEntranceKey = feedParamLJJ.getPaymentEntranceKey();
        } else {
            paymentEntranceKey = null;
        }
        Aweme currentAweme4 = getCurrentAweme();
        if (currentAweme4 != null) {
            if (paymentEntranceKey != null && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null) {
                interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(currentAweme4.getAid(), paymentEntranceKey);
            }
            this.w = interfaceC1685090tqKLJI;
        }
        InterfaceC1685090tqK interfaceC1685090tqK2 = this.w;
        if (interfaceC1685090tqK2 != null) {
            interfaceC1685090tqK2.LIZLLL(this.x);
        }
        C1697370uA8 c1697370uA8LJLL = LJLL();
        if (c1697370uA8LJLL != null && (mutableLiveData2 = c1697370uA8LJLL.c) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
    }

    public final void LLIIJLIL() {
        long j;
        String str;
        SeriesFlowVM seriesFlowVM;
        QLiveData<Boolean> qLiveData;
        String str2;
        FeedParam feedParamP;
        SeriesFlowVM seriesFlowVM2;
        QLiveData<Boolean> qLiveData2;
        SeriesStatsStruct seriesStatsStruct;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || !currentAweme.isSeriesAweme()) {
            return;
        }
        SeriesStructV2 seriesStructV2 = currentAweme.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            j = seriesStatsStruct.currentEpisode;
        } else {
            j = 1;
        }
        String previousPage = null;
        if (seriesStructV2 != null) {
            str = seriesStructV2.seriesId;
        } else {
            str = null;
        }
        this.p = str;
        C1695010u6K c1695010u6KLJZL = LJZL();
        if (c1695010u6KLJZL != null && (seriesFlowVM2 = c1695010u6KLJZL.a) != null && (qLiveData2 = seriesFlowVM2.M) != null) {
            qLiveData2.removeObserver(this.Q);
        }
        C1695010u6K c1695010u6KLJZL2 = LJZL();
        if (c1695010u6KLJZL2 != null) {
            SeriesFlowVM seriesFlowVM3 = new SeriesFlowVM(CollectionsKt__CollectionsKt.mutableListOf(currentAweme), LJLJI(currentAweme), j, LJLLJ(), LJZI(), LJLJJLL());
            seriesFlowVM3.A.setValue(this.p);
            String eventType = getEventType();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            seriesFlowVM3.B = eventType;
            GrantByStrategyConfig grantByStrategyConfig = currentAweme.grantByStrategyConfig;
            if (grantByStrategyConfig != null) {
                str2 = grantByStrategyConfig.grantStrategyType;
            } else {
                str2 = null;
            }
            seriesFlowVM3.D = str2;
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
            if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
                previousPage = feedParamP.getPreviousPage();
            }
            seriesFlowVM3.C = previousPage;
            seriesFlowVM3.F = LJLLLL();
            seriesFlowVM3.G = LJZ();
            if (CollectionsKt___CollectionsKt.contains(this.q, this.p)) {
                seriesFlowVM3.E = 1;
            }
            this.n = true;
            LLIFFJFJJ("refreshSeriesAweme");
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("disable_insert_ad", ProfileManager.VERSION));
            mapMutableMapOf.put("pre_series_aweme_index", Long.valueOf(LJLLLL()));
            mapMutableMapOf.put("pre_series_material_type", Integer.valueOf(LJZ()));
            LLII("refresh");
            seriesFlowVM3.qU(new HashMap<>(mapMutableMapOf));
            SeriesFlowVM seriesFlowVM4 = c1695010u6KLJZL2.a;
            if (seriesFlowVM4 != null) {
                seriesFlowVM4.onCleared();
            }
            c1695010u6KLJZL2.a = seriesFlowVM3;
        }
        C1695010u6K c1695010u6KLJZL3 = LJZL();
        if (c1695010u6KLJZL3 != null && (seriesFlowVM = c1695010u6KLJZL3.a) != null && (qLiveData = seriesFlowVM.M) != null) {
            qLiveData.observeForever(this.Q);
        }
        C1697580uAT c1697580uAT = this.D;
        if (c1697580uAT != null) {
            c1697580uAT.Yk1(currentAweme);
        }
    }

    public final void LLIFFJFJJ(String str) {
        ALog.i("PlayletAutoPlay", str);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        LLIIJI();
    }

    public static long LJLJI(Aweme aweme) {
        long j;
        long j2;
        SeriesStatsStruct seriesStatsStruct;
        SeriesPlayDetailInfo seriesPlayDetailInfo = aweme.seriesPlayInfo;
        if (seriesPlayDetailInfo == null) {
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                j2 = seriesStatsStruct.currentEpisode;
            } else {
                j2 = 1;
            }
            return j2 - 1;
        }
        SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo = seriesPlayDetailInfo.outflowContinuePlayInfo;
        if (seriesOutflowContinuePlayInfo != null) {
            j = seriesOutflowContinuePlayInfo.nextItemEpisode;
        } else {
            j = 1;
        }
        return j - 1;
    }

    public final void LLIIIZ(Aweme aweme) {
        String str;
        SeriesStructV2 seriesStructV2;
        String str2;
        C1695010u6K c1695010u6KLJZL;
        SeriesFlowVM seriesFlowVM;
        GrantByStrategyConfig grantByStrategyConfig = aweme.grantByStrategyConfig;
        if (grantByStrategyConfig != null) {
            str = grantByStrategyConfig.grantStrategyType;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "new_iaa_watch_free_btn") && (seriesStructV2 = aweme.seriesInfo) != null && (str2 = seriesStructV2.seriesId) != null) {
            this.q.add(str2);
            if (Intrinsics.areEqual(str2, this.p) && (c1695010u6KLJZL = LJZL()) != null && (seriesFlowVM = c1695010u6KLJZL.a) != null) {
                seriesFlowVM.E = 1;
            }
        }
    }

    public final Aweme LJLLI(SeriesFlowVM seriesFlowVM) {
        Aweme currentAweme;
        Integer numGl1;
        long j;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        if (seriesFlowVM == null || (currentAweme = getCurrentAweme()) == null) {
            return null;
        }
        if (currentAweme.isSeriesContinueAdAweme() && (currentAweme = C1697690uAe.LIZIZ(currentAweme)) == null) {
            return null;
        }
        SeriesPlayDetailInfo seriesPlayDetailInfo = currentAweme.seriesPlayInfo;
        if (seriesPlayDetailInfo == null) {
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null && (seriesStructV2 = currentAweme2.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                j = seriesStatsStruct.currentEpisode;
            } else {
                j = Long.MAX_VALUE;
            }
            Integer numGl12 = seriesFlowVM.Gl1(j);
            if (numGl12 == null) {
                return null;
            }
            return (Aweme) CollectionsKt___CollectionsKt.getOrNull(seriesFlowVM.nl1(), Math.abs(numGl12.intValue() + 1));
        }
        SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo = seriesPlayDetailInfo.outflowContinuePlayInfo;
        if (seriesOutflowContinuePlayInfo == null || (numGl1 = seriesFlowVM.Gl1(seriesOutflowContinuePlayInfo.nextItemEpisode)) == null) {
            return null;
        }
        return (Aweme) CollectionsKt___CollectionsKt.getOrNull(seriesFlowVM.nl1(), Math.abs(numGl1.intValue()));
    }

    public final void LLII(String str) {
        String eventType;
        String aid;
        String eventType2 = getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        FeedParam paramP = this.a.getParamP();
        String seriesId = null;
        if (paramP != null) {
            eventType = paramP.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("current_aweme_id", aid);
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            seriesId = currentAweme2.getSeriesId();
        }
        eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
        eventMapBuilderNewBuilder.appendParam("request_type", str);
        C1697090u9g.LJIILJJIL(eventType2, "playlet_auto_play_prerequest_start", eventMapBuilderNewBuilder.builder(), getCurrentAweme(), null);
    }

    public final void LLIIIILZ(long j) {
        String eventType;
        String aid;
        String eventType2 = getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        FeedParam paramP = this.a.getParamP();
        String seriesId = null;
        if (paramP != null) {
            eventType = paramP.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("cache_size", String.valueOf(j));
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("current_aweme_id", aid);
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            seriesId = currentAweme2.getSeriesId();
        }
        eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
        eventMapBuilderNewBuilder.appendParam("new_api", "0");
        C1697090u9g.LJIILJJIL(eventType2, "playlet_auto_play_preload_success", eventMapBuilderNewBuilder.builder(), getCurrentAweme(), null);
    }

    public final void LLIIIL(C1693640u47 c1693640u47) {
        C1693940u4b c1693940u4b;
        String seriesId;
        String seriesId2 = null;
        if ((c1693640u47 instanceof C1693940u4b) && (c1693940u4b = (C1693940u4b) c1693640u47) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("paySuccessObserver, result.seriesId: ");
            sb.append(c1693940u4b.LJIIZILJ);
            sb.append(", currentAweme.seriesId: ");
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                seriesId = currentAweme.getSeriesId();
            } else {
                seriesId = null;
            }
            sb.append(seriesId);
            LLIFFJFJJ(StringBuilderCache.release(sb));
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                seriesId2 = currentAweme2.getSeriesId();
            }
            if (TextUtils.equals(seriesId2, c1693940u4b.LJIIZILJ)) {
                kotlin.Pair[] pairArr = new kotlin.Pair[3];
                pairArr[0] = TuplesKt.to("enter_from", getEventType());
                String previousPage = this.a.getFeedParamP().getPreviousPage();
                if (previousPage == null) {
                    previousPage = "";
                }
                pairArr[1] = TuplesKt.to("previous_page", previousPage);
                pairArr[2] = TuplesKt.to(Scene.SCENE_SERVICE, "load_multiple_mix_video");
                MapsKt__MapsKt.mutableMapOf(pairArr);
                LLIIJLIL();
            }
        }
    }

    public final void LLIL(Aweme aweme) {
        String str;
        VideoItemParams videoItemParams;
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        if (!c1697760uAl.LIZIZ(aweme) && !C1691500u0f.LIZIZ.LIZ(aweme)) {
            return;
        }
        if (c1697760uAl.LIZIZ(aweme)) {
            str = "buy_panel";
        } else if (!C1691500u0f.LIZIZ.LIZ(aweme)) {
            return;
        } else {
            str = "vip_buy_panel";
        }
        EntBillPreloadViewModel entBillPreloadViewModel = (EntBillPreloadViewModel) this.I.getValue();
        Context context = getContext();
        String eventType = this.a.getFeedParamP().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            videoItemParams = currentViewHolderP.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        entBillPreloadViewModel.dl1(101, context, aweme, videoItemParams, eventType, str);
    }

    public final void LLILII(Aweme aweme) {
        if (aweme == null || C1694630u5i.LIZ(aweme)) {
            return;
        }
        LLIFFJFJJ("pre render next ");
        C20073313Zg c20073313Zg = new C20073313Zg();
        c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIIZ(aweme.getVideo());
        c20073313Zg.LJFF("playlet");
        c20073313Zg.LIZ.LJJIJIIJIL = PrerenderWithoutSurfaceOptExperiment.LIZ();
        c20073313Zg.LJ("auto_play_next");
        PlayRequest playRequestLIZ = c20073313Zg.LIZ();
        SimPlayOption simPlayOption = playRequestLIZ.LJJLIIIJLJLI;
        if (simPlayOption != null) {
            simPlayOption.LJIIJJI = C1698550uC2.LIZ(aweme);
        }
        C1690690tzM.LIZJ().getClass();
        DPlayerFeedUtilsKt.LJI().prepareNext(playRequestLIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0uA4] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0uA3] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0uA7] */
    public PlayletVideoAutoPlayComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.f11625m = 1.0f;
        this.q = new HashSet<>();
        this.r = new HashMap<>();
        this.s = new HashMap<>();
        this.f11626t = new HashMap<>();
        this.u = new HashMap<>();
        this.v = new HashMap<>();
        this.x = new C1CZ5() { // from class: X.0uA7
            @Override // X.C1CZ5
            public final void LJI(Long l) {
            }

            @Override // X.C1CZ5
            public final void LJIJI() {
            }

            @Override // X.C1CZ5
            public final void LJLJJI(C1670160tSF params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJFF(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJII(C960790b06 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIIJ(C960800b07 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILJJIL(C1695330u6q paymentData) {
                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
            }

            @Override // X.C1CZ5
            public final void LJJ(C1694230u54 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJI(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJJLZIJ(C964790b6Y params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILIIL(C1684710tpi params) {
                Intrinsics.checkNotNullParameter(params, "params");
                PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent = this.a;
                playletVideoAutoPlayComponent.z = true;
                Aweme currentAweme = playletVideoAutoPlayComponent.getCurrentAweme();
                if (currentAweme != null) {
                    currentAweme.setOutBlock(true);
                }
                MobTrackerChain.Companion.LIZIZ(this.a.getEventType(), "ce_is_out_block", ProfileManager.VERSION);
            }
        };
        this.y = 1;
        this.A = PlayletVideoAutoPlayFailDetail.NONE.getType();
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 655));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 922));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 920));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 923));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 921));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 918));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 919));
        this.K = new FeedPlayContextObserver() { // from class: X.0uA4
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
                SeriesFlowVM seriesFlowVM;
                Float fValueOf;
                Video video;
                MutableLiveData<Boolean> mutableLiveData;
                Aweme currentAweme;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                if (!C787202vb.LIZ(this.a.getEventType())) {
                    PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPlayProgressChanged, not meet condition: ");
                    sb.append(this.a.getEventType());
                    playletVideoAutoPlayComponent.LLIFFJFJJ(StringBuilderCache.release(sb));
                    PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent2 = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(PlayletVideoAutoPlayFailDetail.NOT_MEET_CONDITION.getType());
                    sb2.append(": ");
                    sb2.append(this.a.getEventType());
                    playletVideoAutoPlayComponent2.A = StringBuilderCache.release(sb2);
                    return;
                }
                if (this.a.getCurrentAweme() == null) {
                    this.a.LLIFFJFJJ("onPlayProgressChanged, currentAweme is null");
                    this.a.A = PlayletVideoAutoPlayFailDetail.GET_CURRENT_AWEME_FAILED_WHEN_PRELOAD.getType();
                    return;
                }
                Aweme currentAweme2 = this.a.getCurrentAweme();
                if (currentAweme2 != null && !currentAweme2.isSeriesAweme() && (currentAweme = this.a.getCurrentAweme()) != null && !currentAweme.isSeriesContinueAdAweme()) {
                    this.a.LLIFFJFJJ("onPlayProgressChanged, currentAweme is not series aweme or series continue ad aweme");
                    this.a.A = PlayletVideoAutoPlayFailDetail.CURRENT_AWEME_IS_NOT_SERIES_AWEME_WHEN_PRELOAD.getType();
                    return;
                }
                C1695010u6K c1695010u6KLJZL = this.a.LJZL();
                if (c1695010u6KLJZL != null && (mutableLiveData = c1695010u6KLJZL.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                    this.a.LLIFFJFJJ("onPlayProgressChanged, currentAweme should show auto enter guidance");
                    return;
                }
                C1695010u6K c1695010u6KLJZL2 = this.a.LJZL();
                if (c1695010u6KLJZL2 != null && (seriesFlowVM = c1695010u6KLJZL2.a) != null) {
                    Aweme currentAweme3 = this.a.getCurrentAweme();
                    if (currentAweme3 != null && (video = currentAweme3.getVideo()) != null) {
                        fValueOf = Float.valueOf(video.getDuration() * (1 - (param.LJFF() / 100)));
                    } else {
                        fValueOf = Float.valueOf(feedContext.feedPlayerContext().LJIIJ().getDuration() * (1 - (param.LJFF() / 100)));
                    }
                    PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent3 = this.a;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onPlayProgressChanged, remainPlayTime: ");
                    sb3.append(fValueOf);
                    playletVideoAutoPlayComponent3.A = StringBuilderCache.release(sb3);
                    if (fValueOf.floatValue() <= PlayletAutoPlayTimeConfig.LIZ().LIZIZ() && fValueOf.floatValue() > 0.0f) {
                        if (!C1697760uAl.LIZIZ.LIZIZ(this.a.getCurrentAweme()) && !C1694520u5X.LIZIZ.LJFF(this.a.getCurrentAweme())) {
                            if (!seriesFlowVM.Nl1(this.a.getCurrentAweme()) || !seriesFlowVM.Ml1(this.a.getCurrentAweme())) {
                                PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent4 = this.a;
                                if (!playletVideoAutoPlayComponent4.n) {
                                    playletVideoAutoPlayComponent4.LLIFFJFJJ("onPlayProgressChanged, time match trigger pre fetch");
                                    this.a.LJL(0);
                                    this.a.n = true;
                                    return;
                                }
                            }
                            if (seriesFlowVM.Ml1(this.a.getCurrentAweme())) {
                                this.a.LLFZ(seriesFlowVM);
                                this.a.A = "onPlayProgressChanged, hasNextEpisode: true";
                                return;
                            }
                            PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent5 = this.a;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onPlayProgressChanged, hasNextTwoEpisode: ");
                            sb4.append(seriesFlowVM.Nl1(this.a.getCurrentAweme()));
                            sb4.append(", hasPreload: ");
                            sb4.append(this.a.n);
                            sb4.append(", hasNextEpisode: ");
                            sb4.append(seriesFlowVM.Ml1(this.a.getCurrentAweme()));
                            playletVideoAutoPlayComponent5.A = StringBuilderCache.release(sb4);
                            return;
                        }
                        this.a.LLIFFJFJJ("onPlayProgressChanged, current is not paid");
                        this.a.A = PlayletVideoAutoPlayFailDetail.CURRENT_AWEME_IS_NOT_PAID_WHEN_PRELOAD.getType();
                        return;
                    }
                    return;
                }
                this.a.LLIFFJFJJ("onPlayProgressChanged, seriesFlowVM is null");
                this.a.A = PlayletVideoAutoPlayFailDetail.GET_SERIES_FLOW_VM_FAILED_WHEN_PRELOAD.getType();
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
        this.L = new FeedPlayContextObserver() { // from class: X.0uA3
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.F0 | FeedPlayContextObserver.C0 | FeedPlayContextObserver.FLAG_PausePlay;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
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
            public final void LI(FeedPausePlayParam param) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
                Aweme aweme2 = this.a.j;
                if (aweme2 != null && aweme2.isSeriesAweme() && (aweme = this.a.j) != null && aweme.getAid() != null) {
                    PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent = this.a;
                    PlayletProgressHistoryManager.LIZ.LJ(playletVideoAutoPlayComponent.getContext(), playletVideoAutoPlayComponent.j, "PlayletVideoAutoPlayComponent onPausePlay");
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                Aweme aweme;
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                Aweme aweme2 = this.a.j;
                if (aweme2 != null && aweme2.isSeriesAweme() && (aweme = this.a.j) != null && (aid = aweme.getAid()) != null) {
                    PlayletProgressHistoryManager playletProgressHistoryManager = PlayletProgressHistoryManager.LIZ;
                    PlayletProgressHistoryManager.LJFF((long) param.LJFF(), aid);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (C787202vb.LIZ(this.a.getEventType()) && !this.a.LLI()) {
                    this.a.LLIIZ(false, false);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam param) {
                Aweme currentAweme;
                boolean z;
                boolean z2;
                boolean z3;
                String strValueOf;
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
                if (!C787202vb.LIZ(this.a.getEventType())) {
                    return;
                }
                Aweme currentAweme2 = this.a.getCurrentAweme();
                if ((currentAweme2 != null && currentAweme2.isSeriesAweme()) || ((currentAweme = this.a.getCurrentAweme()) != null && currentAweme.isSeriesContinueAdAweme())) {
                    Aweme currentAweme3 = this.a.getCurrentAweme();
                    if (currentAweme3 != null && currentAweme3.isSeriesContinueAdAweme()) {
                        C1697370uA8 c1697370uA8LJLL = this.a.LJLL();
                        if (c1697370uA8LJLL != null) {
                            c1697370uA8LJLL.e = "finish_naturally";
                        }
                        C1697370uA8 c1697370uA8LJLL2 = this.a.LJLL();
                        if (c1697370uA8LJLL2 != null && (mutableLiveData = c1697370uA8LJLL2.d) != null) {
                            mutableLiveData.setValue(Boolean.TRUE);
                        }
                    }
                    Lazy lazy = PlayletAutoPlayAllowOpt.LIZIZ;
                    C1697400uAB c1697400uAB = (C1697400uAB) lazy.getValue();
                    if (c1697400uAB != null && !c1697400uAB.LIZ() && AppMonitor.INSTANCE.isAppBackground()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1697400uAB c1697400uAB2 = (C1697400uAB) lazy.getValue();
                    if (c1697400uAB2 != null && !c1697400uAB2.LIZIZ()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    VideoItemParams videoItemParams = null;
                    if (z2 && (this.a.LJLJL().isSharePanelShowing(true) || this.a.LJLJL().isCommentPanelShowing(true) || this.a.LJLJL().isLongPressLayerShowing(true) || this.a.LJLJL().getMovieAnchorDialogShowing(true))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z && !z3) {
                        this.a.getClass();
                        if (PlayletAutoPlayIgnorePopView.LIZIZ || !(!PopViewManager.LJFF().isEmpty())) {
                            if (!C1697760uAl.LIZIZ.LIZIZ(this.a.getCurrentAweme()) && !C1694520u5X.LIZIZ.LJFF(this.a.getCurrentAweme()) && !C1692490u2G.LIZIZ.LIZJ(this.a.getCurrentAweme()) && !C1691500u0f.LIZIZ.LIZ(this.a.getCurrentAweme())) {
                                this.a.LJL(1);
                                return;
                            }
                            C1694150u4w c1694150u4w = C1694150u4w.LIZIZ;
                            IFeedViewHolder currentViewHolderP = feedContext.getCurrentViewHolderP();
                            if (currentViewHolderP != null) {
                                videoItemParams = currentViewHolderP.getVideoItemParams();
                            }
                            if (c1694150u4w.LIZIZ(videoItemParams)) {
                                this.a.LLIIZ(false, false);
                                return;
                            } else {
                                this.a.LLIIZ(true, true);
                                return;
                            }
                        }
                    }
                    this.a.LLIIZ(true, true);
                    PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent = this.a;
                    playletVideoAutoPlayComponent.getClass();
                    if (AppMonitor.INSTANCE.isAppBackground()) {
                        strValueOf = PlayletVideoAutoPlayFailDetail.APP_BACKGROUND.getType();
                    } else if (playletVideoAutoPlayComponent.LJLJL().isSharePanelShowing(true)) {
                        strValueOf = PlayletVideoAutoPlayFailDetail.SHARE_PANEL_SHOWING.getType();
                    } else if (playletVideoAutoPlayComponent.LJLJL().isCommentPanelShowing(true)) {
                        strValueOf = PlayletVideoAutoPlayFailDetail.COMMENT_PANEL_SHOWING.getType();
                    } else if (playletVideoAutoPlayComponent.LJLJL().isLongPressLayerShowing(true)) {
                        strValueOf = PlayletVideoAutoPlayFailDetail.LONG_PRESS_LAYER_SHOWING.getType();
                    } else if (playletVideoAutoPlayComponent.LJLJL().getMovieAnchorDialogShowing(true)) {
                        strValueOf = PlayletVideoAutoPlayFailDetail.MOVIE_ANCHOR_DIALOG_SHOWING.getType();
                    } else {
                        List<String> listLJFF = PopViewManager.LJFF();
                        if (!(!listLJFF.isEmpty())) {
                            listLJFF = null;
                        }
                        strValueOf = String.valueOf(listLJFF);
                        if (strValueOf.length() <= 0) {
                            strValueOf = "";
                        }
                    }
                    PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent2 = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("other dialog showing, blockDetail: ");
                    sb.append(strValueOf);
                    playletVideoAutoPlayComponent2.LLIFFJFJJ(StringBuilderCache.release(sb));
                    this.a.LJJZ("block", strValueOf);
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
        this.M = new AObjectS151S0100000_13(this, 102);
        this.N = new AObjectS170S0100000_33(this, 375);
        this.f11624O = new AObjectS170S0100000_33(this, 377);
        this.P = new AObjectS170S0100000_33(this, 376);
        this.Q = new AObjectS170S0100000_33(this, 378);
    }

    public final void LJL(int i) {
        SeriesFlowVM seriesFlowVM;
        String str;
        C1695010u6K c1695010u6KLJZL = LJZL();
        if (c1695010u6KLJZL != null && (seriesFlowVM = c1695010u6KLJZL.a) != null && !LLI()) {
            if (i == 1) {
                Aweme aweme = seriesFlowVM.K;
                Boolean boolValueOf = null;
                if (aweme != null) {
                    LLD(aweme);
                    this.o = false;
                    seriesFlowVM.K = null;
                    return;
                }
                if (seriesFlowVM.Ml1(getCurrentAweme())) {
                    LLIFFJFJJ("has next go auto play");
                    this.n = false;
                    this.A = PlayletVideoAutoPlayFailDetail.NONE.getType();
                    Aweme awemeLJLLI = LJLLI(seriesFlowVM);
                    if (awemeLJLLI != null && awemeLJLLI.isSeriesAweme()) {
                        if (!C1678740tg5.LIZ(awemeLJLLI, getEventType())) {
                            LLIFFJFJJ("go next fail, freewatch iaa not allow");
                            LJJZ("nonext", "freewatch iaa not allow");
                            LLIIZ(true, true);
                            return;
                        } else {
                            if (!C1692520u2J.LIZIZ.LIZLLL(awemeLJLLI)) {
                                this.y++;
                            }
                            LLD(awemeLJLLI);
                            this.o = false;
                            return;
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get next fail, no next, is series aweme: ");
                    if (awemeLJLLI != null) {
                        boolValueOf = Boolean.valueOf(awemeLJLLI.isSeriesAweme());
                    }
                    sb.append(boolValueOf);
                    LLIFFJFJJ(StringBuilderCache.release(sb));
                    if (awemeLJLLI != null && !awemeLJLLI.isSeriesAweme()) {
                        str = "is not series aweme";
                    } else {
                        str = "unknown";
                    }
                    LJJZ("nonext", str);
                    LLIIZ(true, true);
                    return;
                }
                String type = seriesFlowVM.L;
                if (type != null) {
                    Intrinsics.checkNotNull(type);
                } else if (this.n) {
                    type = PlayletVideoAutoPlayFailDetail.REQUESTING.getType();
                } else {
                    type = this.A;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("has next fail, ");
                sb2.append(type);
                LLIFFJFJJ(StringBuilderCache.release(sb2));
                LJJZ("nonext", type);
                LLIIZ(true, true);
                return;
            }
            if (BaseDataFlowViewModel.this.q) {
                LLII("auto_play");
                if (((ArrayList) seriesFlowVM.nl1()).size() == 1 || (((ArrayList) seriesFlowVM.nl1()).size() <= 2 && seriesFlowVM.H)) {
                    LLIFFJFJJ("trigger fetch refresh");
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("disable_insert_ad", ProfileManager.VERSION));
                    mapMutableMapOf.put("pre_series_aweme_index", Long.valueOf(LJLLLL()));
                    mapMutableMapOf.put("pre_series_material_type", Integer.valueOf(LJZ()));
                    seriesFlowVM.qU(new HashMap<>(mapMutableMapOf));
                } else {
                    LLIFFJFJJ("trigger fetch load more");
                    Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("disable_insert_ad", ProfileManager.VERSION));
                    mapMutableMapOf2.put("pre_series_aweme_index", Long.valueOf(LJLLLL()));
                    mapMutableMapOf2.put("pre_series_material_type", Integer.valueOf(LJZ()));
                    seriesFlowVM.rl1(new HashMap<>(mapMutableMapOf2));
                }
                LifecycleOwner fragmentP = this.a.getFragmentP();
                if (fragmentP != null) {
                    AObjectS87S0200000_33 aObjectS87S0200000_33 = new AObjectS87S0200000_33(seriesFlowVM, this, 26);
                    this.R = aObjectS87S0200000_33;
                    seriesFlowVM.ol1().observe(fragmentP, aObjectS87S0200000_33);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLD(Aweme aweme) {
        float speed;
        boolean z;
        String aid;
        T nextAweme;
        C0LMC c0lmc;
        Integer numValueOf;
        String str;
        String aid2;
        T nextAweme2;
        BaseListFragmentPanel baseListFragmentPanel;
        MutableLiveData<Aweme> mutableLiveData;
        IFeedViewHolder currentViewHolderP;
        ViewParent parent;
        ViewGroup viewGroup;
        IFeedViewHolder currentViewHolderP2;
        VideoItemParams videoItemParams;
        Fragment fragment;
        FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo;
        FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo2;
        FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo3;
        String playletFromGroupId;
        String playletFromGroupId2;
        String string;
        String isBargeInPlaylet;
        String str2;
        SeriesHighlight seriesHighlight;
        String str3;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        this.a.feedMobContext().LJIJJ(getCurrentAweme());
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
            speed = videoInfoProvider.getSpeed();
        } else {
            speed = 1.0f;
        }
        this.f11625m = speed;
        aweme.setPlaySlideMethod("nature_slide");
        MobTracker mobTracker = MobTracker.INSTANCE;
        String eventType = getEventType();
        mobTracker.getClass();
        MobTracker.LIZJ(eventType, "play_video_method", "nature_slide");
        VideoItemParams videoItemParams2 = null;
        if (getCurrentAweme() != null) {
            Aweme currentAweme = getCurrentAweme();
            Intrinsics.checkNotNull(currentAweme);
            String playletFromGroupId3 = currentAweme.getPlayletFromGroupId();
            if (playletFromGroupId3 == null || playletFromGroupId3.length() == 0) {
                C1697090u9g.LJIILJJIL(getEventType(), "natural_slide_play_once", null, getCurrentAweme(), null);
            }
        }
        LLIFFJFJJ("go next ");
        String playletFromGroupId4 = aweme.getPlayletFromGroupId();
        if (playletFromGroupId4 != null && playletFromGroupId4.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str4 = "";
        if (z) {
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 == null || ((playletFromGroupId = currentAweme2.getPlayletFromGroupId()) == null && (playletFromGroupId = currentAweme2.getAid()) == null)) {
                playletFromGroupId = "";
            }
            aweme.setPlayletFromGroupId(playletFromGroupId);
            C1695130u6W c1695130u6W = new C1695130u6W(currentAweme2);
            if (MobExp.LIZ()) {
                Map mapLJ = MobTrackerChain.Companion.LJ(currentAweme2, getEventType());
                List<InterfaceC1695680u7P> list = C1695660u7N.LIZ;
                C1695660u7N.LIZIZ(getEventType(), new C1695610u7I(currentAweme2, mapLJ), new C1695610u7I(aweme, mapLJ));
            } else {
                String eventType2 = getEventType();
                if (currentAweme2 == null || ((playletFromGroupId2 = currentAweme2.getPlayletFromGroupId()) == null && (playletFromGroupId2 = currentAweme2.getAid()) == null)) {
                    playletFromGroupId2 = "";
                }
                MobTracker.LIZJ(eventType2, "from_group_id", playletFromGroupId2);
                MobTracker.LIZ(getEventType(), "from_group_id", aweme.getPlayletFromGroupId());
                MobTracker.LIZ(getEventType(), "group_id", aweme.getAid());
                Map<String, String> mapLIZ = c1695130u6W.LIZ().LIZ();
                LLIILZL(currentAweme2, aweme, "from_group_item_panytype", mapLIZ.get("ce_item_pany_type"));
                LLIILZL(currentAweme2, aweme, "from_group_item_succtype", mapLIZ.get("ce_item_pany_type"));
                if (currentAweme2 != null) {
                    string = Long.valueOf(currentAweme2.getSeriesCurrentEpisode()).toString();
                } else {
                    string = null;
                }
                LLIILZL(currentAweme2, aweme, "from_group_item_index", string);
                String isBargeInPlaylet2 = aweme.getIsBargeInPlaylet();
                if (isBargeInPlaylet2 == null || isBargeInPlaylet2.length() == 0) {
                    if (currentAweme2 == null || (isBargeInPlaylet = currentAweme2.getIsBargeInPlaylet()) == null) {
                        isBargeInPlaylet = "";
                    }
                    aweme.setIsBargeInPlaylet(isBargeInPlaylet);
                    if (!TextUtils.isEmpty(aweme.getIsBargeInPlaylet())) {
                        MobTracker.LIZJ(getEventType(), "is_barge_in_playlet", aweme.getIsBargeInPlaylet());
                        String eventType3 = getEventType();
                        String isBargeInPlaylet3 = aweme.getIsBargeInPlaylet();
                        if (isBargeInPlaylet3 == null) {
                            isBargeInPlaylet3 = "";
                        }
                        MobTracker.LIZLLL(eventType3, "is_barge_in_playlet", isBargeInPlaylet3);
                        MobTracker.LIZ(getEventType(), "is_barge_in_playlet", aweme.getIsBargeInPlaylet());
                    }
                }
                Map mapLJII = MobTracker.LJII(currentAweme2, getEventType(), false);
                if (mapLJII == null || (str3 = (String) mapLJII.get("from_ce_item_id")) == null || str3.length() == 0) {
                    if (C1695870u7i.LIZ(currentAweme2)) {
                        String eventType4 = getEventType();
                        if (currentAweme2 != null && (seriesHighlight = currentAweme2.seriesHighlight) != null) {
                            str2 = seriesHighlight.parentItemId;
                        } else {
                            str2 = null;
                        }
                        MobTracker.LIZJ(eventType4, "from_ce_item_id", str2);
                        MobTracker.LIZJ(getEventType(), "from_group_type", "highlight");
                    } else {
                        MobTracker.LIZJ(getEventType(), "from_group_type", LiveAudienceAvatarConfig.DEFAULT);
                    }
                }
            }
        }
        Aweme currentAweme3 = getCurrentAweme();
        if (currentAweme3 != null && currentAweme3.isSeriesContinueAdAweme() && (feedAdForcePlayletExtraInfo2 = aweme.getFeedAdForcePlayletExtraInfo()) != null && feedAdForcePlayletExtraInfo2.isForceVideo() && ((feedAdForcePlayletExtraInfo3 = aweme.getFeedAdForcePlayletExtraInfo()) == null || !feedAdForcePlayletExtraInfo3.isForceVideoNatureSlide())) {
            aweme.setFeedAdForcePlayletExtraInfo(new FeedAdForcePlayletExtraInfo(false, false, false));
        }
        Aweme currentAweme4 = getCurrentAweme();
        if (currentAweme4 != null && (feedAdForcePlayletExtraInfo = currentAweme4.getFeedAdForcePlayletExtraInfo()) != null && feedAdForcePlayletExtraInfo.isForceVideo()) {
            aweme.setFeedAdForcePlayletExtraInfo(new FeedAdForcePlayletExtraInfo(true, true, false));
        }
        aweme.setPlayletSourceExtraMob(C1698720uCJ.LIZIZ(getCurrentAweme(), getEventType()));
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.a;
        if (interfaceC1659530tB62 != null && (currentViewHolderP2 = interfaceC1659530tB62.getCurrentViewHolderP()) != null && (videoItemParams = currentViewHolderP2.getVideoItemParams()) != null && (fragment = videoItemParams.fragment) != null) {
            C1233050i5E.LIZ(fragment).a.setValue(aweme.getPlayletFromGroupId());
        }
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        boolean zLIZ = feedPinchService.getSpeedService().LIZ();
        if (feedPinchService.getSpeedService().LIZ() && PlayletAutoPlayLongPressFix.LIZIZ) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
            if (verticalViewPagerLJFF != null) {
                parent = verticalViewPagerLJFF.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.dispatchTouchEvent(motionEventObtain);
            }
        }
        C1695620u7J c1695620u7J = C1695620u7J.LIZIZ;
        InterfaceC1659530tB6 interfaceC1659530tB63 = this.a;
        if (interfaceC1659530tB63 != null && (currentViewHolderP = interfaceC1659530tB63.getCurrentViewHolderP()) != null) {
            videoItemParams2 = currentViewHolderP.getVideoItemParams();
        }
        c1695620u7J.LJ(aweme, videoItemParams2);
        C1697370uA8 c1697370uA8LJLL = LJLL();
        if (c1697370uA8LJLL != null && (mutableLiveData = c1697370uA8LJLL.b) != null) {
            mutableLiveData.setValue(aweme);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC1659530tB6 interfaceC1659530tB64 = this.a;
        if (interfaceC1659530tB64 instanceof C0LMC) {
            try {
                if ((interfaceC1659530tB64 instanceof C0LMC) && (c0lmc = (C0LMC) interfaceC1659530tB64) != null) {
                    nextAweme = c0lmc.getNextAweme(getCurrentAweme());
                } else {
                    nextAweme = 0;
                }
                objectRef.element = nextAweme;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.com12.pla89", "goToNextEpisode", "java/lang/Exception", ProfileManager.VERSION);
            }
            InterfaceC1659530tB6 interfaceC1659530tB65 = this.a;
            Intrinsics.checkNotNull(interfaceC1659530tB65, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel");
            if (((C0LMC) interfaceC1659530tB65).R8(LJJLIL(), aweme)) {
                LJLIL();
                if (!zLIZ) {
                    NextLiveData<Triple<String, String, Float>> nextLiveData = ((C1656390t62) ViewModelProviders.of(LJJLIIJ()).get(C1656390t62.class)).a;
                    Aweme currentAweme5 = getCurrentAweme();
                    if (currentAweme5 != null && (aid = currentAweme5.getAid()) != null) {
                        str4 = aid;
                    }
                    nextLiveData.postValue(new Triple<>(str4, getEventType(), Float.valueOf(this.f11625m)));
                }
                LLIIIZ(aweme);
                if (((Boolean) PlayletAutoPlayReplaceNextPrepareExp.LIZ.getValue()).booleanValue()) {
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "PlayletVideoAutoPlayComponent_goToNextEpisode");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0LS3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LLILII(objectRef.element);
                        }
                    }, 2000L);
                    return;
                }
                return;
            }
            LJJZ("replace", "DetailFragmentPanel");
            return;
        }
        try {
            if ((interfaceC1659530tB64 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB64) != null) {
                nextAweme2 = baseListFragmentPanel.getNextAweme(getCurrentAweme());
            } else {
                nextAweme2 = 0;
            }
            objectRef.element = nextAweme2;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.com12.pla89", "goToNextEpisode", "java/lang/Exception", ProfileManager.VERSION);
        }
        ReplaceResult replaceResultLJIILJJIL = this.a.feedDataContext().LJIILJJIL("playlet_video", aweme, LJJLIL());
        if (replaceResultLJIILJJIL != null && replaceResultLJIILJJIL.LIZ == 0) {
            LJLIL();
            if (!zLIZ) {
                NextLiveData<Triple<String, String, Float>> nextLiveData2 = ((C1656390t62) ViewModelProviders.of(LJJLIIJ()).get(C1656390t62.class)).a;
                Aweme currentAweme6 = getCurrentAweme();
                if (currentAweme6 != null && (aid2 = currentAweme6.getAid()) != null) {
                    str4 = aid2;
                }
                nextLiveData2.postValue(new Triple<>(str4, getEventType(), Float.valueOf(this.f11625m)));
            }
            LLIIIZ(aweme);
            if (((Boolean) PlayletAutoPlayReplaceNextPrepareExp.LIZ.getValue()).booleanValue()) {
                TransmitHandler transmitHandler2 = new TransmitHandler();
                QmiHandler.setName2(transmitHandler2, "PlayletVideoAutoPlayComponent_goToNextEpisode");
                transmitHandler2.postDelayed(new Runnable() { // from class: X.0LS4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LLILII(objectRef.element);
                    }
                }, 2000L);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status_code: ");
        if (replaceResultLJIILJJIL != null) {
            numValueOf = Integer.valueOf(replaceResultLJIILJJIL.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", status_msg: ");
        if (replaceResultLJIILJJIL != null) {
            str = replaceResultLJIILJJIL.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        LJJZ("replace", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0257  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLFZ(com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM r15) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.commonfeed.PlayletVideoAutoPlayComponent.LLFZ(com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r21) {
        /*
            Method dump skipped, instructions count: 1109
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.commonfeed.PlayletVideoAutoPlayComponent.onPageSelected(int):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1697580uAT c1697580uAT;
        Fragment fragment = getFragment();
        if (fragment != null) {
            c1697580uAT = (C1697580uAT) ViewModelProviders.of(fragment).get(C1697580uAT.class);
        } else {
            c1697580uAT = null;
        }
        this.D = c1697580uAT;
    }

    public final void LLIIZ(boolean z, boolean z2) {
        ISimPlayer iSimPlayerLLIIJLIL;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL();
            if (iSimPlayerLLIIJLIL != null) {
                iSimPlayerLLIIJLIL.setLoop(z);
            }
        } else {
            iSimPlayerLLIIJLIL = null;
        }
        if (z && z2) {
            this.a.feedMobContext().LJIJJ(getCurrentAweme());
            if (iSimPlayerLLIIJLIL != null) {
                iSimPlayerLLIIJLIL.seek(0.0f);
                iSimPlayerLLIIJLIL.resume();
            }
        }
    }

    public final void LJJZ(String str, String str2) {
        String eventType;
        String aid;
        String eventType2 = getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        FeedParam paramP = this.a.getParamP();
        String seriesId = null;
        if (paramP != null) {
            eventType = paramP.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
        eventMapBuilderNewBuilder.appendParam("detail", str2);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("current_aweme_id", aid);
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            seriesId = currentAweme2.getSeriesId();
        }
        eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
        C1697090u9g.LJIILJJIL(eventType2, "playlet_auto_play_fail_event", eventMapBuilderNewBuilder.builder(), getCurrentAweme(), null);
    }

    public final void LLILIL(final Aweme aweme, boolean z) {
        boolean z2;
        VideoUrlModel playAddr;
        if (aweme == null) {
            return;
        }
        if (PlayletAutoPlayOpt.LIZ(aweme) && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            playAddr = video.getPlayAddr();
        } else {
            playAddr = null;
        }
        if (C13S7.LIZLLL(playAddr) > PlayletAutoPlayTimeConfig.LIZ().LIZ()) {
            LLIFFJFJJ("next is cached skip preload ");
            if (z2) {
                LLILII(aweme);
                return;
            }
            return;
        }
        LLIFFJFJJ("preload next ");
        final SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
        if (z2) {
            InterfaceC20053613Rr interfaceC20053613Rr = this.f11623J;
            if (interfaceC20053613Rr != null) {
                C13J7.LIZ().LJFF(interfaceC20053613Rr);
            }
            InterfaceC20053613Rr interfaceC20053613Rr2 = new InterfaceC20053613Rr() { // from class: X.0uAJ
                @Override // X.InterfaceC20053613Rr
                public final /* synthetic */ void onAllUrlInvalid(String str, boolean z3) {
                }

                @Override // X.InterfaceC20053613Rr
                public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
                    C1024360ced.LIZ(this, j, j2, str);
                }

                @Override // X.InterfaceC20053613Rr
                public /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject) {
                    C1024360ced.LIZIZ(this, i, jSONObject);
                }

                @Override // X.InterfaceC20053613Rr
                public /* bridge */ /* synthetic */ void onStrategyEvent(String str, int i, int i2, String str2) {
                    C1024360ced.LIZJ(this, str, i, i2, str2);
                }

                @Override // X.InterfaceC20053613Rr
                public final void onDownloadProgress(String str, long j, long j2) {
                    if (simVideoUrlModelLIZJ.hasValidDash()) {
                        if (Intrinsics.areEqual(C13QI.LIZIZ(str), simVideoUrlModelLIZJ.getDashVideoId()) && j2 > PlayletAutoPlayTimeConfig.LIZ().LIZ()) {
                            this.LLILII(aweme);
                            C13J7.LIZ().LJFF(this);
                            this.LLIIIILZ(j2);
                            return;
                        }
                        return;
                    }
                    if (!Intrinsics.areEqual(str, simVideoUrlModelLIZJ.getBitRatedRatioUri()) || j2 <= PlayletAutoPlayTimeConfig.LIZ().LIZ()) {
                        return;
                    }
                    this.LLILII(aweme);
                    C13J7.LIZ().LJFF(this);
                    this.LLIIIILZ(j2);
                }
            };
            this.f11623J = interfaceC20053613Rr2;
            C13J7.LIZ().LJJIJLIJ(interfaceC20053613Rr2);
        }
        if (((Boolean) PlayletPreloadSizeExp.LIZ.getValue()).booleanValue()) {
            C13J7.LIZ().LJJJLL(simVideoUrlModelLIZJ, 921600L);
        } else {
            C13J7.LIZ().LJJLIIIIJ(simVideoUrlModelLIZJ);
        }
        LLIIII();
    }

    public final void LLILL(Aweme aweme, boolean z) {
        boolean z2;
        if (aweme == null) {
            return;
        }
        if (PlayletAutoPlayOpt.LIZ(aweme) && z) {
            z2 = true;
            LLILII(aweme);
        } else {
            z2 = false;
        }
        LLIFFJFJJ("preload next ");
        final SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
        if (z2) {
            InterfaceC20053613Rr interfaceC20053613Rr = this.f11623J;
            if (interfaceC20053613Rr != null) {
                C13J7.LIZ().LJFF(interfaceC20053613Rr);
            }
            InterfaceC20053613Rr interfaceC20053613Rr2 = new InterfaceC20053613Rr() { // from class: X.0uAL
                @Override // X.InterfaceC20053613Rr
                public final /* synthetic */ void onAllUrlInvalid(String str, boolean z3) {
                }

                @Override // X.InterfaceC20053613Rr
                public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
                    C1024360ced.LIZ(this, j, j2, str);
                }

                @Override // X.InterfaceC20053613Rr
                public /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject) {
                    C1024360ced.LIZIZ(this, i, jSONObject);
                }

                @Override // X.InterfaceC20053613Rr
                public /* bridge */ /* synthetic */ void onStrategyEvent(String str, int i, int i2, String str2) {
                    C1024360ced.LIZJ(this, str, i, i2, str2);
                }

                @Override // X.InterfaceC20053613Rr
                public final void onDownloadProgress(String str, long j, long j2) {
                    if (simVideoUrlModelLIZJ.hasValidDash()) {
                        if (Intrinsics.areEqual(C13QI.LIZIZ(str), simVideoUrlModelLIZJ.getDashVideoId()) && j2 > PlayletAutoPlayTimeConfig.LIZ().LIZ()) {
                            C13J7.LIZ().LJFF(this);
                            this.LLIIIILZ(j2);
                            return;
                        }
                        return;
                    }
                    if (!Intrinsics.areEqual(str, simVideoUrlModelLIZJ.getBitRatedRatioUri()) || j2 <= PlayletAutoPlayTimeConfig.LIZ().LIZ()) {
                        return;
                    }
                    C13J7.LIZ().LJFF(this);
                    this.LLIIIILZ(j2);
                }
            };
            this.f11623J = interfaceC20053613Rr2;
            C13J7.LIZ().LJJIJLIJ(interfaceC20053613Rr2);
        }
        C13J7.LIZ().LJJJLL(simVideoUrlModelLIZJ, 921600L);
        LLIIII();
    }

    public static void LLIILZL(Aweme aweme, Aweme aweme2, String str, String str2) {
        HashMap<String, String> mobParams;
        String str3;
        if (aweme != null && (mobParams = aweme.getMobParams()) != null && (str3 = mobParams.get(str)) != null && str3.length() != 0) {
            aweme2.appendMobParam(str, str3);
        } else {
            if (str2 == null) {
                return;
            }
            aweme2.appendMobParam(str, str2);
        }
    }

    public final void LLIILII(long j, Aweme aweme, List list, boolean z) {
        String str;
        C1695010u6K c1695010u6KLJZL = LJZL();
        if (c1695010u6KLJZL != null) {
            SeriesFlowVM seriesFlowVM = new SeriesFlowVM(list, LJLJI(aweme), j, LJLLJ(), LJZI(), LJLJJLL());
            seriesFlowVM.A.setValue(this.p);
            seriesFlowVM.F = LJLLLL();
            seriesFlowVM.G = LJZ();
            String eventType = getEventType();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            seriesFlowVM.B = eventType;
            GrantByStrategyConfig grantByStrategyConfig = aweme.grantByStrategyConfig;
            String previousPage = null;
            if (grantByStrategyConfig != null) {
                str = grantByStrategyConfig.grantStrategyType;
            } else {
                str = null;
            }
            seriesFlowVM.D = str;
            FeedParam feedParamP = this.a.getFeedParamP();
            if (feedParamP != null) {
                previousPage = feedParamP.getPreviousPage();
            }
            seriesFlowVM.C = previousPage;
            if (CollectionsKt___CollectionsKt.contains(this.q, this.p)) {
                seriesFlowVM.E = 1;
            }
            seriesFlowVM.H = z;
            SeriesFlowVM seriesFlowVM2 = c1695010u6KLJZL.a;
            if (seriesFlowVM2 != null) {
                seriesFlowVM2.onCleared();
            }
            c1695010u6KLJZL.a = seriesFlowVM;
        }
        this.n = false;
        this.A = PlayletVideoAutoPlayFailDetail.NONE.getType();
    }
}
