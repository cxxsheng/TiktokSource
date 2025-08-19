package com.ss.android.ugc.aweme.longvideoplus.feed.presenter;

import X.AnonymousClass1454;
import X.C1025120cfr;
import X.C1679780thl;
import X.C1695730u7U;
import X.C2377209Db;
import X.C619902Ne;
import X.C818150VwQ;
import X.InterfaceC1659530tB6;
import Y.AObserverS238S0100000_4;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.helper.HighlightPlayHelper;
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
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LongVideoFeedPlayerListenerPresenter extends C818150VwQ implements FeedPlayContextObserver {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 481));
    public C1679780thl b;
    public long c;
    public List<EpisodeHighlight> d;
    public AObserverS238S0100000_4 e;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.D0;
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        destroy();
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        destroy();
    }

    public final void destroy() {
        String eventType;
        Aweme aweme;
        C1679780thl c1679780thl;
        MutableLiveData<Pair<String, Long>> mutableLiveData;
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this);
        }
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        if (anonymousClass1454.LJIIJJI(aweme, eventType)) {
            AObserverS238S0100000_4 aObserverS238S0100000_4 = this.e;
            if (aObserverS238S0100000_4 != null && (c1679780thl = this.b) != null && (mutableLiveData = c1679780thl.v) != null) {
                mutableLiveData.removeObserver(aObserverS238S0100000_4);
            }
            this.e = null;
            this.b = null;
        }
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
    public final void j9(FeedFirstFrameParam param) {
        Aweme aweme;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Object obj;
        String aid;
        Aweme aweme2;
        String string;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && aweme.isCopyRightLongVideo()) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
            Aweme aweme3 = null;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                IRelatedVideoService.Companion companion = IRelatedVideoService.Companion;
                IResolution lastSelectResolution = companion.get().getLastSelectResolution(iPlayerManagerLJIIJ.LIZ());
                if (lastSelectResolution != null) {
                    IResolution currentResolution = iPlayerManagerLJIIJ.getCurrentResolution();
                    if (currentResolution != null) {
                        string = currentResolution.toString();
                    } else {
                        string = null;
                    }
                    if (!TextUtils.equals(string, lastSelectResolution.toString())) {
                        IRelatedVideoService iRelatedVideoService = companion.get();
                        VideoItemParams videoItemParams2 = this.videoItemParams;
                        if (videoItemParams2 != null) {
                            aweme3 = videoItemParams2.getAweme();
                        }
                        iRelatedVideoService.logChangeResolutionByRecord(aweme3, iPlayerManagerLJIIJ.getCurrentResolution(), lastSelectResolution, this.videoItemParams.getEventType(), "");
                        iPlayerManagerLJIIJ.configResolution(lastSelectResolution);
                    }
                }
                long currentPosition = iPlayerManagerLJIIJ.getCurrentPosition();
                HashMap map = new HashMap();
                String str = ProfileManager.VERSION;
                if (currentPosition != 0) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("is_zero", obj);
                VideoItemParams videoItemParams3 = this.videoItemParams;
                if (videoItemParams3 == null || (aweme2 = videoItemParams3.getAweme()) == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                if (!HighlightPlayHelper.LIZLLL(aid, this.videoItemParams.getEventType())) {
                    str = "0";
                }
                map.put("is_start_from_highlight", str);
                map.put("is_payment", "0");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("long_video_start_play_position", map, "com.ss.android.ugc.aweme.longvideoplus.feed.presenter.LongVideoFeedPlayerListenerPresenter", "com.ss.android.ugc.aweme.longvideoplus.feed.presenter.LongVideoFeedPlayerListenerPresenter", "onRenderFirstFrame", "(Lcom/ss/android/ugc/aweme/feed/model/FeedFirstFrameParam;)V", "0");
            }
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Aweme aweme;
        List<EpisodeHighlight> list;
        long duration;
        String eventType;
        Aweme aweme2;
        MutableLiveData<Pair<String, Long>> mutableLiveData;
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        Aweme aweme3;
        Video video;
        Aweme aweme4;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        super.onBindSafe(qModel);
        VideoItemParams videoItemParams = this.videoItemParams;
        C1679780thl c1679780thl = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (C1695730u7U.LJJIIZ(aweme) && (interfaceC1659530tB6 = this.videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observerForever(this);
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (aweme4 = videoItemParams2.getAweme()) != null && (lVideoBriefStruct = aweme4.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            list = episodeInfoStructNew.highlights;
        } else {
            list = null;
        }
        this.d = list;
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null && (aweme3 = videoItemParams3.getAweme()) != null && (video = aweme3.getVideo()) != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        this.c = duration;
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams4 = this.videoItemParams;
        if (videoItemParams4 != null) {
            eventType = videoItemParams4.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams5 = this.videoItemParams;
        if (videoItemParams5 != null) {
            aweme2 = videoItemParams5.getAweme();
        } else {
            aweme2 = null;
        }
        if (anonymousClass1454.LJIIJJI(aweme2, eventType)) {
            VideoItemParams videoItemParams6 = this.videoItemParams;
            if (videoItemParams6 != null && (c1025120cfr = videoItemParams6.feedItemFragment) != null && (activity = c1025120cfr.getActivity()) != null) {
                c1679780thl = (C1679780thl) ViewModelProviders.of(activity).get(C1679780thl.class);
            }
            this.b = c1679780thl;
            if (this.e == null) {
                this.e = new AObserverS238S0100000_4(this, 84);
            }
            AObserverS238S0100000_4 aObserverS238S0100000_4 = this.e;
            if (aObserverS238S0100000_4 != null && c1679780thl != null && (mutableLiveData = c1679780thl.v) != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), aObserverS238S0100000_4);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void VC(FeedPlayProgressParam param, String str) {
        Object next;
        String string;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
        List<EpisodeHighlight> list = this.d;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    EpisodeHighlight episodeHighlight = (EpisodeHighlight) next;
                    if (param.LJ() >= episodeHighlight.startTimeMillis && param.LJ() < episodeHighlight.endTimeMillis) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            EpisodeHighlight episodeHighlight2 = (EpisodeHighlight) next;
            if (episodeHighlight2 == null || (string = Long.valueOf(episodeHighlight2.highlightEpisodeId).toString()) == null) {
                string = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            C2377209Db c2377209Db = (C2377209Db) this.a.getValue();
            if (c2377209Db != null && !Intrinsics.areEqual(c2377209Db.f.getValue(), string)) {
                C619902Ne.LIZ(c2377209Db.f, string);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
