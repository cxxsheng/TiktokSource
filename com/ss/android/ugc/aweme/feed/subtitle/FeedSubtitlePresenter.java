package com.ss.android.ugc.aweme.feed.subtitle;

import X.C1670630tT0;
import X.C1671070tTi;
import X.C23646098f;
import X.C818150VwQ;
import X.C840690Wrg;
import X.C841580Wt7;
import X.C921303c8;
import Y.AConsumerS120S0100000_33;
import Y.AObjectS141S0100000_1;
import Y.AObserverS235S0100000_1;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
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
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.subtitle.FeedSubtitlePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.OriginalLanguageInfo;
import com.ss.ugc.aweme.SubtitleItem;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS82S0201000_33;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedSubtitlePresenter extends C818150VwQ {
    public View a;
    public DuxTextView b;
    public C841580Wt7 d;
    public Disposable e;
    public Disposable f;
    public long c = -1;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 401));

    public final boolean T(Aweme aweme) {
        ClaInfo claInfo;
        List<SubtitleItem> list;
        if (aweme == null || (claInfo = aweme.claInfo) == null || (list = claInfo.list) == null || !(!list.isEmpty())) {
            return false;
        }
        return true;
    }

    public final void V(boolean z) {
        if (z) {
            U(C23646098f.LIZIZ(), false, false);
            getQContext().getUiManager().setVisibility(FeedSubtitleModule.class, 0);
        } else {
            this.videoItemParams.mFeedContext.feedPlayerContext().LJJIJIIJIL(false);
            getQContext().getUiManager().setVisibility(FeedSubtitleModule.class, 8);
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.b.observe(fragment, new AObserverS235S0100000_1(this, 18));
        feedItemFragmentVM.W.observe(fragment, new AObserverS235S0100000_1(this, 19));
        if (ViewLeakFixV3.LIZ()) {
            lifecycleOwner = fragment;
        } else {
            lifecycleOwner = getQContext().lifecycleOwner();
        }
        ((C840690Wrg) this.g.getValue()).a.observe(lifecycleOwner, new C921303c8(new ALambdaS885S0100000_1(this, 173)));
        ((C840690Wrg) this.g.getValue()).b.observe(lifecycleOwner, new C921303c8(new ALambdaS885S0100000_1(this, 174)));
        final IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(this.videoItemParams.fragment.getActivity(), this.videoItemParams.getEventType());
        FeedPlayContextObserver feedPlayContextObserver = new FeedPlayContextObserver() { // from class: X.0mPU
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.X0 | FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
                if (!C23646098f.LIZ()) {
                    this.a.videoItemParams.mFeedContext.feedPlayerContext().LJJIJIIJIL(false);
                    return;
                }
                FeedSubtitlePresenter feedSubtitlePresenter = this.a;
                if (!feedSubtitlePresenter.T(feedSubtitlePresenter.videoItemParams.getAweme())) {
                    return;
                }
                this.a.V(true);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                String aid;
                String strLIZJ;
                Object parent;
                int width;
                float fLJII;
                DuxTextView duxTextView;
                FeedPlayerContext feedPlayerContext;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(param, "param");
                String id = param.getId();
                VideoItemParams videoItemParams = this.a.videoItemParams;
                View view = null;
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(id, aid) && (strLIZJ = param.LIZJ()) != null) {
                    FeedSubtitlePresenter feedSubtitlePresenter = this.a;
                    IPinchViewModel iPinchViewModel = pinchViewModel;
                    try {
                        JSONObject jSONObject = new JSONObject(strLIZJ);
                        long jOptLong = jSONObject.optLong("pts", 0L);
                        long jOptLong2 = jSONObject.optLong("duration", 0L);
                        if (jOptLong2 != 0 && jOptLong != feedSubtitlePresenter.c) {
                            feedSubtitlePresenter.c = jOptLong;
                            String strOptString = jSONObject.optString("info");
                            if (TextUtils.isEmpty(strOptString)) {
                                DuxTextView duxTextView2 = feedSubtitlePresenter.b;
                                if (duxTextView2 != null) {
                                    duxTextView2.setVisibility(8);
                                    return;
                                }
                                return;
                            }
                            View view2 = feedSubtitlePresenter.a;
                            if (view2 != null) {
                                parent = view2.getParent();
                            } else {
                                parent = null;
                            }
                            if (parent instanceof View) {
                                view = (View) parent;
                            }
                            if (view == null) {
                                width = 0;
                            } else {
                                width = view.getWidth();
                            }
                            InterfaceC1659530tB6 interfaceC1659530tB6 = feedSubtitlePresenter.videoItemParams.mFeedContext;
                            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                                fLJII = feedPlayerContext.LJII();
                            } else {
                                fLJII = 1.0f;
                            }
                            C841580Wt7 c841580Wt7 = feedSubtitlePresenter.d;
                            if (c841580Wt7 != null) {
                                Intrinsics.checkNotNull(strOptString);
                                c841580Wt7.LIZ(width, (long) (jOptLong2 / fLJII), strOptString);
                            }
                            if ((iPinchViewModel == null || !iPinchViewModel.YM0()) && (duxTextView = feedSubtitlePresenter.b) != null) {
                                duxTextView.setVisibility(0);
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sub9.FeedSubtitlePresenter$observeVM$playContextObserver$1", "onSubtitleInfo", "org/json/JSONException", ProfileManager.VERSION);
                        DuxTextView duxTextView3 = feedSubtitlePresenter.b;
                        if (duxTextView3 != null) {
                            duxTextView3.setVisibility(8);
                        }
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
        if (ViewLeakFixV3.LIZ()) {
            this.videoItemParams.mFeedContext.feedPlayerContext().observer(fragment, feedPlayContextObserver);
        } else {
            this.videoItemParams.mFeedContext.feedPlayerContext().observerForever(feedPlayContextObserver);
        }
        if (pinchViewModel != null) {
            pinchViewModel.sV(lifecycleOwner, new AObjectS141S0100000_1(this, 38));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        float fontScale;
        FontMode fontMode;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && videoItemParams.getAweme() != null) {
            this.a = getQuery().find(R.id.zfi).viewNullable();
            DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id.zgx).viewNullable();
            this.b = duxTextView;
            if (duxTextView != null) {
                this.d = new C841580Wt7(duxTextView);
                duxTextView.setVisibility(8);
                C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
                Aweme aweme = this.videoItemParams.getAweme();
                c1670630tT0.getClass();
                if (!C1670630tT0.LIZJ(aweme) && !C1670630tT0.LIZIZ(this.videoItemParams.getAweme())) {
                    duxTextView.setBackgroundResource(R.drawable.__res_0x7f0815bf);
                } else {
                    duxTextView.setBackgroundResource(R.drawable.__res_0x7f0815c0);
                }
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
                    fontScale = fontMode.getFontScale();
                } else {
                    fontScale = 1.0f;
                }
                duxTextView.setTextSize(0, Math.min(fontScale, 1.15f) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
    }

    public final void U(int i, boolean z, boolean z2) {
        Aweme aweme;
        int i2;
        OriginalLanguageInfo originalLanguageInfo;
        OriginalLanguageInfo originalLanguageInfo2;
        DuxTextView duxTextView;
        List<SubtitleItem> list;
        Object next;
        Long lValueOf;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            if (i != -1) {
                i2 = i;
            } else {
                ClaInfo claInfo = aweme.claInfo;
                if (claInfo != null && (originalLanguageInfo = claInfo.originalLanguageInfo) != null) {
                    i2 = originalLanguageInfo.languageId;
                } else {
                    i2 = 0;
                }
            }
            ClaInfo claInfo2 = aweme.claInfo;
            CharSequence text = null;
            if (claInfo2 != null && (list = claInfo2.list) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((SubtitleItem) next).languageId == i2) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                SubtitleItem subtitleItem = (SubtitleItem) next;
                if (subtitleItem != null && (lValueOf = Long.valueOf(subtitleItem.subId)) != null) {
                    if (!z) {
                        this.videoItemParams.mFeedContext.feedPlayerContext().LJJIJIIJIL(true);
                    }
                    this.videoItemParams.mFeedContext.feedPlayerContext().LJJIJIIJI(null, lValueOf.longValue());
                    if (z2) {
                        SubtitleAndTranslationApi.LIZ.getClass();
                        this.e = C1671070tTi.LIZ().switchLanguage(i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(133), 45));
                        return;
                    }
                    return;
                }
            }
            ClaInfo claInfo3 = aweme.claInfo;
            if (claInfo3 != null && (originalLanguageInfo2 = claInfo3.originalLanguageInfo) != null && originalLanguageInfo2.canTranslateRealtime) {
                DuxTextView duxTextView2 = this.b;
                if (duxTextView2 != null) {
                    text = duxTextView2.getText();
                }
                if (!TextUtils.isEmpty(text) && (duxTextView = this.b) != null) {
                    duxTextView.setVisibility(0);
                }
                String aid = aweme.getAid();
                if (aid == null) {
                    return;
                }
                SubtitleAndTranslationApi.LIZ.getClass();
                this.f = C1671070tTi.LIZ().realTimeTranslate(aid, i2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS82S0201000_33(this, i2, aweme, 2), 45));
                return;
            }
            if (!z) {
                return;
            }
            this.videoItemParams.mFeedContext.feedPlayerContext().LJJIJIIJIL(false);
        }
    }
}
