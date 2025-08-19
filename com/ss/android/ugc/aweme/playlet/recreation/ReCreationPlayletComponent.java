package com.ss.android.ugc.aweme.playlet.recreation;

import X.C1398610mOG;
import X.C1690660tzJ;
import X.C1692800u2l;
import X.C783900UiH;
import X.InterfaceC1659530tB6;
import Y.AConsumerS116S0100000_29;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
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
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletReCreationContinuePlayService;
import com.ss.android.ugc.aweme.playlet.recreation.ReCreationKeva;
import com.ss.android.ugc.aweme.playlet.recreation.ReCreationPlayletComponent;
import com.ss.android.ugc.aweme.playlet.recreation.ReCreationPlayletReportApi;
import com.ss.android.ugc.aweme.playlet.recreation.ReCreationReportResponse;
import com.ss.ugc.aweme.TcrMatchSeriesInfo;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class ReCreationPlayletComponent extends AbsFeedComponent {
    public final String j;
    public boolean k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public Long f11649m;
    public Disposable n;
    public final C1398610mOG o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ReCreationPlayletComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        this.a.feedPlayerContext().removeObserverForever(this.o);
        this.k = false;
        LJL(this.l, "onDestroyView");
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
        LJL(this.l, "onPause");
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJLIL() {
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        long jLIZ = ((C783900UiH) ReCreationPlayletReportSetting.LIZIZ.getValue()).LIZ();
        if (jLIZ <= 0) {
            return;
        }
        this.n = Observable.interval(jLIZ, jLIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 467), 104), new AConsumerS116S0100000_29((Function1) AFLambdaS383S0000000_25.get$arr$(476), 104));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0mOG] */
    public ReCreationPlayletComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "ReCreationPlayletComponent";
        this.o = new FeedPlayContextObserver() { // from class: X.0mOG
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0 | FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.B0;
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
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                ReCreationPlayletComponent reCreationPlayletComponent = this.a;
                if (reCreationPlayletComponent.LJJZ(reCreationPlayletComponent.l)) {
                    this.a.LJLIL();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                Disposable disposable;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                ReCreationPlayletComponent reCreationPlayletComponent = this.a;
                if (reCreationPlayletComponent.LJJZ(reCreationPlayletComponent.l) && (disposable = this.a.n) != null && disposable.isDisposed()) {
                    this.a.LJLIL();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                Long lValueOf;
                Video video;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                ReCreationPlayletComponent reCreationPlayletComponent = this.a;
                Aweme aweme = reCreationPlayletComponent.l;
                if (aweme == null) {
                    return;
                }
                if (reCreationPlayletComponent.LJJZ(aweme) || C1692800u2l.LJI(this.a.l)) {
                    ReCreationPlayletComponent reCreationPlayletComponent2 = this.a;
                    Aweme currentAweme = reCreationPlayletComponent2.getCurrentAweme();
                    if (currentAweme != null && (video = currentAweme.getVideo()) != null) {
                        lValueOf = Long.valueOf((long) (video.getDuration() * (param.LJFF() / 100)));
                    } else {
                        lValueOf = Long.valueOf((long) (feedContext.feedPlayerContext().LJIIJ().getDuration() * (param.LJFF() / 100)));
                    }
                    reCreationPlayletComponent2.f11649m = lValueOf;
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

    public final boolean LJJZ(Aweme aweme) {
        TcrMatchSeriesInfo tcrMatchSeriesInfo;
        if (aweme == null || aweme.isSeriesAweme() || (tcrMatchSeriesInfo = aweme.tcrMatchSeriesInfo) == null || !tcrMatchSeriesInfo.tcrMatchNativeSeries) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        LJL(this.l, "handlePauseP");
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (this.k) {
            this.a.feedPlayerContext().removeObserverForever(this.o);
            this.k = false;
        }
        Aweme aweme = this.l;
        this.l = getCurrentAweme();
        LJL(aweme, "onPageSelected");
        this.f11649m = null;
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        this.n = null;
        if (LJJZ(this.l) || C1692800u2l.LJI(this.l)) {
            this.a.feedPlayerContext().observerForever(this.o);
            this.k = true;
        }
    }

    public final void LJL(final Aweme aweme, String str) {
        Long l;
        String aid;
        Long l2;
        String aid2;
        JSONObject jSONObjectOptJSONObject;
        long jLongValue;
        if (aweme == null) {
            return;
        }
        if (LJJZ(aweme) && (l2 = this.f11649m) != null && l2.longValue() >= ((C783900UiH) ReCreationPlayletReportSetting.LIZIZ.getValue()).LIZIZ() * 1000) {
            String str2 = this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportWatchHistory, enter_method: ");
            sb.append(str);
            sb.append(", aweme_id: ");
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            sb.append(aid2);
            sb.append(", currentPosition: ");
            sb.append(this.f11649m);
            ALog.i(str2, StringBuilderCache.release(sb));
            JSONObject videoTagsV2Json = aweme.getVideoTagsV2Json();
            if (videoTagsV2Json != null && (jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject("level1")) != null) {
                long jOptLong = jSONObjectOptJSONObject.optLong("tag_id");
                ReCreationPlayletReportApi.LIZ.getClass();
                ReCreationPlayletReportApi value = ReCreationPlayletReportApi.Companion.LIZIZ.getValue();
                String aid3 = aweme.getAid();
                Long l3 = this.f11649m;
                if (l3 != null) {
                    jLongValue = l3.longValue();
                } else {
                    jLongValue = 0;
                }
                value.reportReCreationPlaylet(aid3, jLongValue, jOptLong).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<ReCreationReportResponse>() { // from class: X.0mOI
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        String str3 = this.a.j;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("error ");
                        sb2.append(e.getMessage());
                        ALog.i(str3, StringBuilderCache.release(sb2));
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(ReCreationReportResponse reCreationReportResponse) {
                        ReCreationReportResponse t2 = reCreationReportResponse;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        String itemId = t2.getItemId();
                        if (itemId != null && itemId.length() != 0) {
                            Lazy lazy = ReCreationKeva.LIZ;
                            String seriesId = t2.getSeriesId();
                            String aid4 = aweme.getAid();
                            if (itemId != null && seriesId != null && aid4 != null) {
                                ReCreationKeva.LIZ().storeString("re_creation_playlet_item_id", itemId);
                                ReCreationKeva.LIZ().storeString("re_creation_playlet_series_id", seriesId);
                                ReCreationKeva.LIZ().storeString("re_creation_original_item_id", aid4);
                            }
                            String str3 = this.a.j;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("reportWatchHistory, itemId = ");
                            sb2.append(itemId);
                            ALog.i(str3, StringBuilderCache.release(sb2));
                        }
                    }
                });
                this.f11649m = null;
                return;
            }
            return;
        }
        if (!C1692800u2l.LJI(this.l) || (l = this.f11649m) == null) {
            return;
        }
        LruCache<String, Long> lruCache = PlayletReCreationContinuePlayService.LIZ;
        long jLongValue2 = l.longValue();
        if (C1692800u2l.LJI(aweme) && (aid = aweme.getAid()) != null) {
            PlayletReCreationContinuePlayService.LIZ.put(aid, Long.valueOf(jLongValue2));
        }
        this.f11649m = null;
    }
}
