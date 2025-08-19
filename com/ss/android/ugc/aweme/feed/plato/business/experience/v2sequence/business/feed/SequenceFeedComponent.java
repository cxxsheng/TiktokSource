package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed;

import X.AnonymousClass1463;
import X.C03I9;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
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
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedJXFeaturePackTimingAB;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SequenceFeedComponent extends AbsFeedComponent {
    public final Lazy j;
    public final SequenceFeedComponent$mFeedPlayListener$1 k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SequenceFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Aweme currentItem;
        if (!((Boolean) FeedJXFeaturePackTimingAB.LIZ.getValue()).booleanValue() || !(this.a.getActivityP() instanceof AnonymousClass1463) || (currentItem = this.a.feedDataContext().getCurrentItem()) == null) {
            return;
        }
        for (C03I9 c03i9 : (List) this.j.getValue()) {
            String eventType = this.a.getFeedParamP().getEventType();
            this.a.getFeedParamP().getPreviousPage();
            c03i9.LIZLLL(currentItem, eventType);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.SequenceFeedComponent$mFeedPlayListener$1] */
    public SequenceFeedComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(465));
        this.k = new FeedPlayContextObserver() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.SequenceFeedComponent$mFeedPlayListener$1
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
                LIZ(param, (SequenceFeedComponent$mFeedPlayListener$1$onPausePlay$1) new Function4<C03I9, String, Aweme, String, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.SequenceFeedComponent$mFeedPlayListener$1$onPausePlay$1
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(C03I9 c03i9, String str, Aweme aweme, String str2) {
                        C03I9 listener = c03i9;
                        String eventType = str;
                        Aweme aweme2 = aweme;
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        listener.LIZ(aweme2, eventType);
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                LIZ(param, (SequenceFeedComponent$mFeedPlayListener$1$onRenderReady$1) new Function4<C03I9, String, Aweme, String, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.SequenceFeedComponent$mFeedPlayListener$1$onRenderReady$1
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(C03I9 c03i9, String str, Aweme aweme, String str2) {
                        C03I9 listener = c03i9;
                        String eventType = str;
                        Aweme aweme2 = aweme;
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        listener.LIZIZ(aweme2, eventType, str2);
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                LIZ(param, (SequenceFeedComponent$mFeedPlayListener$1$onResumePlay$1) new Function4<C03I9, String, Aweme, String, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.SequenceFeedComponent$mFeedPlayListener$1$onResumePlay$1
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(C03I9 c03i9, String str, Aweme aweme, String str2) {
                        C03I9 listener = c03i9;
                        String eventType = str;
                        Aweme aweme2 = aweme;
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        listener.LIZJ(aweme2, eventType, str2);
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            public final void LIZ(FeedPlayBaseParam feedPlayBaseParam, Function4<? super C03I9, ? super String, ? super Aweme, ? super String, Unit> function4) {
                IFeedViewHolder viewHolderByAwemeId = feedContext.getViewHolderByAwemeId(feedPlayBaseParam.getId());
                if (viewHolderByAwemeId != null && viewHolderByAwemeId.getAweme() != null) {
                    List list = (List) this.j.getValue();
                    InterfaceC1659530tB6 interfaceC1659530tB6 = feedContext;
                    for (Object obj : list) {
                        String eventType = interfaceC1659530tB6.getFeedParamP().getEventType();
                        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                        Aweme aweme = viewHolderByAwemeId.getAweme();
                        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                        function4.invoke(obj, eventType, aweme, interfaceC1659530tB6.getFeedParamP().getPreviousPage());
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        if (currentItem == null) {
            return;
        }
        for (C03I9 c03i9 : (List) this.j.getValue()) {
            String eventType = this.a.getFeedParamP().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            this.a.getFeedParamP().getPreviousPage();
            c03i9.LIZ(currentItem, eventType);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        if (currentItem == null) {
            return;
        }
        for (C03I9 c03i9 : (List) this.j.getValue()) {
            String eventType = this.a.getFeedParamP().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            c03i9.LIZJ(currentItem, eventType, this.a.getFeedParamP().getPreviousPage());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        Aweme item = this.a.feedDataContext().getItem(i);
        if (item == null) {
            return;
        }
        for (C03I9 c03i9 : (List) this.j.getValue()) {
            String eventType = this.a.getFeedParamP().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            c03i9.LJ(eventType, item, this.a.getFeedParamP().getPreviousPage());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        this.a.feedPlayerContext().observer(LJJLIIJ(), this.k);
    }
}
