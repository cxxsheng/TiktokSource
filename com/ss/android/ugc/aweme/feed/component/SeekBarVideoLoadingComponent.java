package com.ss.android.ugc.aweme.feed.component;

import X.C1679780thl;
import X.C1679810tho;
import X.C21629519e6;
import X.InterfaceC1659530tB6;
import X.RunnableC1679800thn;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.component.SeekBarVideoLoadingComponent;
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
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.opt.SeekBarBufferBlockDragExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeekBarVideoLoadingComponent extends AbsFeedComponent {
    public C1679810tho j;
    public C1679780thl k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f9827m;
    public final TransmitHandler n;
    public final RunnableC1679800thn o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SeekBarVideoLoadingComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
    }

    public final boolean LJJZ() {
        Aweme currentAweme = getCurrentAweme();
        if ((currentAweme == null || !currentAweme.isStory()) && !C21629519e6.LJJJIL(getCurrentAweme()) && !C21629519e6.LJJJLL(getCurrentAweme())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        LJLJJLL("page_selected");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0thn] */
    public SeekBarVideoLoadingComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.f9827m = "";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SeekBarVideoLoadingComponent_<init>_mainThreadHandler");
        this.n = transmitHandler;
        this.o = new Runnable() { // from class: X.0thn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SeekBarVideoLoadingComponent seekBarVideoLoadingComponent = this.a;
                seekBarVideoLoadingComponent.l = false;
                seekBarVideoLoadingComponent.LJLJI(seekBarVideoLoadingComponent.f9827m);
            }
        };
    }

    public final void LJL(String str) {
        String aid;
        if (!this.l) {
            return;
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeDelayStartLoadingRunnable: enter_from = ");
        sb.append(str);
        sb.append(", aid = ");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        log.d("seek_bar_loading", StringBuilderCache.release(sb));
        this.l = false;
        QmiHandler.removeCallbacks2(this.n, this.o);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null) {
            this.k = (C1679780thl) ViewModelProviders.of(nullableActivity).get(C1679780thl.class);
        }
        Fragment fragment = getFragment();
        if (fragment != null) {
            this.a.feedPlayerContext().observer(fragment, new FeedPlayContextObserver() { // from class: X.0tpC
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.M0 | FeedPlayContextObserver.C0 | FeedPlayContextObserver.E0 | FeedPlayContextObserver.Y0 | FeedPlayContextObserver.Z0 | FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_PausePlay;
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
                public final void OG(FeedPlayReadyParam param) {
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
                    this.a.LJLJJLL("pause_play");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    this.a.LJLIL("resume_play");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (!this.a.a.feedPlayerContext().LJIJ()) {
                        this.a.LJLIL("seek_start");
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (param.LIZJ()) {
                        this.a.LJLJI("buffer_start");
                    } else {
                        this.a.LJLJJLL("buffer_end");
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    C1679780thl c1679780thl;
                    MutableLiveData<Boolean> mutableLiveData;
                    Intrinsics.checkNotNullParameter(param, "param");
                    this.a.getClass();
                    if (!SeekBarBufferBlockDragExperiment.LIZ() && (c1679780thl = this.a.k) != null && (mutableLiveData = c1679780thl.f3635t) != null) {
                        mutableLiveData.setValue(Boolean.FALSE);
                    }
                    this.a.LJL("render_first_frame");
                    SeekBarVideoLoadingComponent seekBarVideoLoadingComponent = this.a;
                    C1679810tho c1679810tho = seekBarVideoLoadingComponent.j;
                    if (c1679810tho != null && c1679810tho.LIZIZ) {
                        seekBarVideoLoadingComponent.LJLJJLL("render_first_frame");
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam param) {
                    C1679780thl c1679780thl;
                    MutableLiveData<Boolean> mutableLiveData;
                    Intrinsics.checkNotNullParameter(param, "param");
                    this.a.getClass();
                    if (!SeekBarBufferBlockDragExperiment.LIZ() && (c1679780thl = this.a.k) != null && (mutableLiveData = c1679780thl.f3635t) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                    this.a.LJLIL("play_prepare");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam param, String str) {
                    C1679780thl c1679780thl;
                    MutableLiveData<Boolean> mutableLiveData;
                    C1679780thl c1679780thl2;
                    MutableLiveData<Boolean> mutableLiveData2;
                    Intrinsics.checkNotNullParameter(param, "param");
                    boolean z = false;
                    if (!SeekBarBufferBlockDragExperiment.LIZ() && (c1679780thl = this.a.k) != null && (mutableLiveData = c1679780thl.f3635t) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1679780thl2 = this.a.k) != null && (mutableLiveData2 = c1679780thl2.f3635t) != null) {
                        mutableLiveData2.setValue(Boolean.FALSE);
                    }
                    SeekBarVideoLoadingComponent seekBarVideoLoadingComponent = this.a;
                    C1679810tho c1679810tho = seekBarVideoLoadingComponent.j;
                    if (c1679810tho != null && c1679810tho.LIZIZ) {
                        z = true;
                    }
                    if (z) {
                        seekBarVideoLoadingComponent.LJLJJLL("play_progress");
                    }
                    this.a.LJL("play_progress");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
    }

    public final void LJLIL(String str) {
        String aid;
        if (LJJZ()) {
            return;
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startDelayStartLoadingRunnable: enter_from = ");
        sb.append(str);
        sb.append(", aid = ");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        log.d("seek_bar_loading", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start_delay_loading_");
        sb2.append(str);
        LJL(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start_delay_loading_");
        sb3.append(str);
        this.f9827m = StringBuilderCache.release(sb3);
        this.l = true;
        this.n.postDelayed(this.o, 1500L);
    }

    public final void LJLJJLL(String str) {
        String aid;
        MutableLiveData<C1679810tho> mutableLiveData;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopLoadingProgressBarAnimation: enter_from = ");
        sb.append(str);
        sb.append(", aid = ");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        log.d("seek_bar_loading", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stop_loading_");
        sb2.append(str);
        LJL(StringBuilderCache.release(sb2));
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            C1679810tho c1679810tho = new C1679810tho();
            c1679810tho.LIZ = currentAweme2.getAid();
            c1679810tho.LIZIZ = false;
            this.j = c1679810tho;
            C1679780thl c1679780thl = this.k;
            if (c1679780thl != null && (mutableLiveData = c1679780thl.s) != null) {
                mutableLiveData.setValue(c1679810tho);
            }
        }
    }

    public final void LJLJI(String str) {
        String aid;
        String str2;
        MutableLiveData<C1679810tho> mutableLiveData;
        C1679810tho c1679810tho;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && !LJJZ()) {
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startLoadingProgressBarAnimation: enter_from = ");
            sb.append(str);
            sb.append(", aid = ");
            Aweme currentAweme2 = getCurrentAweme();
            String aid2 = null;
            if (currentAweme2 != null) {
                aid = currentAweme2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            log.d("seek_bar_loading", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start_loading_");
            sb2.append(str);
            LJL(StringBuilderCache.release(sb2));
            C1679810tho c1679810tho2 = this.j;
            if (c1679810tho2 != null) {
                str2 = c1679810tho2.LIZ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, currentAweme.getAid()) && (c1679810tho = this.j) != null && c1679810tho.LIZIZ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("startLoadingProgressBarAnimation:has start loading enter_from = ");
                sb3.append(str);
                sb3.append(", aid = ");
                Aweme currentAweme3 = getCurrentAweme();
                if (currentAweme3 != null) {
                    aid2 = currentAweme3.getAid();
                }
                sb3.append(aid2);
                log.d("seek_bar_loading", StringBuilderCache.release(sb3));
                return;
            }
            C1679810tho c1679810tho3 = new C1679810tho();
            c1679810tho3.LIZ = currentAweme.getAid();
            c1679810tho3.LIZIZ = true;
            this.j = c1679810tho3;
            C1679780thl c1679780thl = this.k;
            if (c1679780thl == null || (mutableLiveData = c1679780thl.s) == null) {
                return;
            }
            mutableLiveData.setValue(c1679810tho3);
        }
    }
}
