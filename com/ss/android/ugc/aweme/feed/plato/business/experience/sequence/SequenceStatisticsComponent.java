package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence;

import X.C03RD;
import X.C03RL;
import X.C03RO;
import X.C1397220mM1;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import X.InterfaceC8395039q;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cache.experiment.UnconsumedDataUpdateExp;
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
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FixFeedIndexOOMConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.SequenceStatisticsComponent;
import com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.AppLogEventObserver;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SequenceStatisticsComponent extends AbsFeedComponent implements C03RD {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C03RO f9981m;
    public final C1397220mM1 n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SequenceStatisticsComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: X.03RM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJL();
            }
        }, 300L);
    }

    public final List<C03RL> LJJZ() {
        return (List) this.k.getValue();
    }

    @Override // X.C03RD
    public final boolean LJIL() {
        List list = (List) this.j.getValue();
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C03RD) it.next()).LJIL()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        if (((Boolean) FixFeedIndexOOMConfig.LIZ.getValue()).booleanValue()) {
            for (InterfaceC8395039q interfaceC8395039q : (List) this.l.getValue()) {
                String eventType = this.a.getFeedParamP().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                interfaceC8395039q.LJJL(eventType);
            }
        }
    }

    public final void LJL() {
        for (InterfaceC8395039q interfaceC8395039q : (List) this.l.getValue()) {
            Aweme currentItem = this.a.feedDataContext().getCurrentItem();
            if (currentItem != null) {
                String eventType = this.a.getFeedParamP().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                this.a.feedDataContext().getCurrentPosition();
                interfaceC8395039q.LLJJJJJIL(eventType, currentItem, this.a.feedDataContext().v3());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        PagerAdapter adapter;
        AbstractFeedAdapter abstractFeedAdapter;
        AppLogEventObserver.LIZ.remove(this);
        if ((((Number) UnconsumedDataUpdateExp.LIZ.getValue()).intValue() & 1) == 1) {
            try {
                VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
                Unit unit = null;
                if (!(verticalViewPagerLJFF instanceof VerticalViewPager) || verticalViewPagerLJFF == null) {
                    adapter = null;
                } else {
                    adapter = verticalViewPagerLJFF.getAdapter();
                }
                if ((adapter instanceof AbstractFeedAdapter) && (abstractFeedAdapter = (AbstractFeedAdapter) adapter) != null) {
                    abstractFeedAdapter.unregisterDataSetObserver(this.f9981m);
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.seq.SequenceStatisticsComponent", "odesv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: X.039p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC8395039q> list2 = (List) this.a.l.getValue();
                SequenceStatisticsComponent sequenceStatisticsComponent = this.a;
                for (InterfaceC8395039q interfaceC8395039q : list2) {
                    Aweme currentItem = sequenceStatisticsComponent.a.feedDataContext().getCurrentItem();
                    if (currentItem != null) {
                        String eventType = sequenceStatisticsComponent.a.getFeedParamP().getEventType();
                        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                        interfaceC8395039q.LLJJJJ(eventType, sequenceStatisticsComponent.a.feedDataContext().getCurrentPosition(), currentItem, sequenceStatisticsComponent.a.feedDataContext().v3());
                    }
                }
            }
        }, 300L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.03RO] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0mM1] */
    public SequenceStatisticsComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(430));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(432));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(431));
        this.f9981m = new DataSetObserver() { // from class: X.03RO
            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                super.onInvalidated();
            }

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                super.onChanged();
                final SequenceStatisticsComponent sequenceStatisticsComponent = this.LIZ;
                FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: X.03RN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        sequenceStatisticsComponent.LJL();
                    }
                }, 300L);
            }
        };
        this.n = new FeedPlayContextObserver() { // from class: X.0mM1
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.z0 | FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_PausePlay;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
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
            public final void LI(FeedPausePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
                IFeedViewHolder viewHolderByAwemeId = feedContext.getViewHolderByAwemeId(param.getId());
                if (viewHolderByAwemeId != null && viewHolderByAwemeId.getAweme() != null) {
                    List<C03RL> listLJJZ = this.LJJZ();
                    InterfaceC1659530tB6 interfaceC1659530tB6 = feedContext;
                    for (C03RL c03rl : listLJJZ) {
                        String eventType = interfaceC1659530tB6.getFeedParamP().getEventType();
                        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                        Aweme aweme = viewHolderByAwemeId.getAweme();
                        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                        c03rl.LIZ(aweme, eventType);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, param);
                IFeedViewHolder viewHolderByAwemeId = feedContext.getViewHolderByAwemeId(param.getId());
                if (viewHolderByAwemeId != null && viewHolderByAwemeId.getAweme() != null) {
                    List<C03RL> listLJJZ = this.LJJZ();
                    InterfaceC1659530tB6 interfaceC1659530tB6 = feedContext;
                    for (C03RL c03rl : listLJJZ) {
                        String eventType = interfaceC1659530tB6.getFeedParamP().getEventType();
                        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                        Aweme aweme = viewHolderByAwemeId.getAweme();
                        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                        c03rl.LJIILJJIL(aweme, eventType);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                IFeedViewHolder viewHolderByAwemeId = feedContext.getViewHolderByAwemeId(param.getId());
                if (viewHolderByAwemeId != null && viewHolderByAwemeId.getAweme() != null) {
                    List<C03RL> listLJJZ = this.LJJZ();
                    InterfaceC1659530tB6 interfaceC1659530tB6 = feedContext;
                    for (C03RL c03rl : listLJJZ) {
                        String eventType = interfaceC1659530tB6.getFeedParamP().getEventType();
                        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                        Aweme aweme = viewHolderByAwemeId.getAweme();
                        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                        c03rl.LIZIZ(aweme, eventType);
                    }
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
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResumeP:");
        sb.append(this.a.getFeedParamP().getEventType());
        sb.append(" id=");
        if (currentItem != null) {
            aid = currentItem.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Logger.e("FeedSequenceStatistics", StringBuilderCache.release(sb));
        if (currentItem != null) {
            for (C03RL c03rl : LJJZ()) {
                String eventType = this.a.getFeedParamP().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                c03rl.LIZIZ(currentItem, eventType);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String aid = this.a.getFeedParamP().getAid();
        String eventType = this.a.getFeedParamP().getEventType();
        if (aid != null && eventType != null) {
            Iterator<T> it = LJJZ().iterator();
            while (it.hasNext()) {
                ((C03RL) it.next()).LJI(eventType, aid);
            }
        }
        for (InterfaceC8395039q interfaceC8395039q : (List) this.l.getValue()) {
            String eventType2 = this.a.getFeedParamP().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
            interfaceC8395039q.LLJJJ(eventType2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePauseP:");
        sb.append(this.a.getFeedParamP().getEventType());
        sb.append(" id=");
        if (currentItem != null) {
            aid = currentItem.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Logger.e("FeedSequenceStatistics", StringBuilderCache.release(sb));
        if (currentItem != null) {
            for (C03RL c03rl : LJJZ()) {
                String eventType = this.a.getFeedParamP().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                c03rl.LIZ(currentItem, eventType);
            }
            for (C03RL c03rl2 : LJJZ()) {
                String eventType2 = this.a.getFeedParamP().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                c03rl2.LIZJ(currentItem, eventType2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        super.onPageSelected(i);
        Aweme item = this.a.feedDataContext().getItem(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected:");
        sb.append(this.a.getFeedParamP().getEventType());
        sb.append(" id=");
        if (item != null) {
            aid = item.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Logger.e("FeedSequenceStatistics", StringBuilderCache.release(sb));
        if (item != null) {
            for (C03RL c03rl : LJJZ()) {
                String eventType = this.a.getFeedParamP().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                c03rl.LJ(eventType, item);
            }
            for (InterfaceC8395039q interfaceC8395039q : (List) this.l.getValue()) {
                String eventType2 = this.a.getFeedParamP().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                interfaceC8395039q.LLJJJIL(eventType2, this.a.feedDataContext().getCurrentPosition(), item, this.a.feedDataContext().v3());
            }
        }
    }

    @Override // X.C03RD
    public final boolean LJJLIIIIJ(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = ((List) this.j.getValue()).iterator();
        while (it.hasNext()) {
            if (((C03RD) it.next()).LJJLIIIIJ(event, jSONObject)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C03RD
    public final void onEventV3(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = ((List) this.j.getValue()).iterator();
        while (it.hasNext()) {
            ((C03RD) it.next()).onEventV3(event, jSONObject);
        }
    }

    @Override // X.C03RD
    public void onMiscEvent(String logType, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(logType, "logType");
        Iterator it = ((List) this.j.getValue()).iterator();
        while (it.hasNext()) {
            ((C03RD) it.next()).onMiscEvent(logType, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Object objCreateFailure;
        this.a.feedPlayerContext().observer(LJJLIIJ(), this.n);
        CopyOnWriteArrayList<C03RD> copyOnWriteArrayList = AppLogEventObserver.LIZ;
        AppLogEventObserver.LIZ.add(this);
        if ((((Number) UnconsumedDataUpdateExp.LIZ.getValue()).intValue() & 1) == 1) {
            VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
            PagerAdapter adapter = null;
            if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
                adapter = verticalViewPagerLJFF.getAdapter();
            }
            if ((adapter instanceof AbstractFeedAdapter) && adapter != null) {
                try {
                    adapter.registerDataSetObserver(this.f9981m);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.seq.SequenceStatisticsComponent", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
    }

    @Override // X.C03RD
    public void onEvent(String category, String tag, String str, long j, long j2, String str2) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Iterator it = ((List) this.j.getValue()).iterator();
        while (it.hasNext()) {
            ((C03RD) it.next()).onEvent(category, tag, str, j, j2, str2);
        }
    }
}
