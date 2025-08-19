package com.ss.android.ugc.aweme.c2recommend.refreshopt.guide;

import X.C1022180cb7;
import X.C1D5G;
import X.C551110Lcg;
import X.C704302iE;
import X.InterfaceC1005100c9Z;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent;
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
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes36.dex */
public abstract class FeedAbsRefreshGuideComponent extends AbsFeedComponent {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final long j;
    public final long k;
    public final C704302iE l;

    /* renamed from: m, reason: collision with root package name */
    public int f8849m;

    public boolean LJJZ() {
        return false;
    }

    public abstract String LJLIL();

    public abstract String LJLJI();

    public abstract int LJLJJLL();

    public abstract int LJLJL();

    public abstract long LJLL();

    public abstract String LJLLJ();

    public abstract void LJLLLL(int i);

    public abstract void LJZ(long j);

    public void onClickEvent() {
    }

    public abstract void onShowEvent();

    public long LJLLI() {
        return this.j;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FeedAbsRefreshGuideComponent.class, "singleGuideLastTime", "getSingleGuideLastTime()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        n = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final boolean LJL() {
        if (LJJZ() || Intrinsics.areEqual(C551110Lcg.LIZ(LJJLIIJ()).g.getValue(), Boolean.TRUE) || LJLJL() >= 2) {
            return false;
        }
        return true;
    }

    public final void LJZI() {
        String strLJLLJ = LJLLJ();
        if (strLJLLJ == null) {
            return;
        }
        String strLJLIL = LJLIL();
        if (strLJLIL.length() == 0) {
            return;
        }
        C1022180cb7 c1022180cb7 = new C1022180cb7(strLJLLJ, strLJLIL, 5);
        c1022180cb7.LIZJ = 5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh_");
        sb.append(LJLJI());
        c1022180cb7.LIZ(StringBuilderCache.release(sb));
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.13ua
                @Override // X.InterfaceC1005100c9Z
                public final void onDismiss() {
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onFail(String failMessage) {
                    Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                }

                @Override // X.InterfaceC1005100c9Z
                public final void LIZ() {
                    this.LIZ.onClickEvent();
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onShow() {
                    this.LIZ.LJLLLL(this.LIZ.LJLJL() + 1);
                    this.LIZ.LJZ(System.currentTimeMillis());
                    FeedAbsRefreshGuideComponent feedAbsRefreshGuideComponent = this.LIZ;
                    feedAbsRefreshGuideComponent.l.LIZIZ(feedAbsRefreshGuideComponent, FeedAbsRefreshGuideComponent.n[0], Long.valueOf(System.currentTimeMillis()));
                    this.LIZ.onShowEvent();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onPageSelected(int i) {
        super.onPageSelected(i);
        this.f8849m++;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAbsRefreshGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = 259200000L;
        this.k = 86400000L;
        this.l = new C704302iE("asb_refresh_guide", "guide_show_last_time", Long.TYPE, 0, 24);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onViewCreated(View view, Bundle bundle) {
        if (!LJL()) {
            return;
        }
        FeedPlayerContext feedPlayerContext = this.a.feedPlayerContext();
        Fragment fragmentP = this.a.getFragmentP();
        Intrinsics.checkNotNull(fragmentP, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        feedPlayerContext.observer(fragmentP, new FeedPlayContextObserver() { // from class: X.13uB
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
                Intrinsics.checkNotNullParameter(param, "param");
                FeedAbsRefreshGuideComponent feedAbsRefreshGuideComponent = this.a;
                if (feedAbsRefreshGuideComponent.f8849m <= feedAbsRefreshGuideComponent.LJLJJLL()) {
                    return;
                }
                long jLongValue = ((Number) this.a.l.LIZ(FeedAbsRefreshGuideComponent.n[0])).longValue();
                FeedAbsRefreshGuideComponent feedAbsRefreshGuideComponent2 = this.a;
                if (jLongValue > 0 && System.currentTimeMillis() - jLongValue < feedAbsRefreshGuideComponent2.k) {
                    return;
                }
                long jLJLL = this.a.LJLL();
                FeedAbsRefreshGuideComponent feedAbsRefreshGuideComponent3 = this.a;
                if ((jLJLL > 0 && System.currentTimeMillis() - jLJLL < feedAbsRefreshGuideComponent3.LJLLI()) || !this.a.LJL()) {
                    return;
                }
                Aweme currentItem = this.a.a.feedDataContext().getCurrentItem();
                if (currentItem != null && currentItem.getAwemeType() != 0 && C098S.LIZ(Boolean.valueOf(currentItem.isStory())) && currentItem.getAwemeType() != 15 && currentItem.getAwemeType() != 14) {
                    return;
                }
                this.a.LJZI();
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
    }
}
