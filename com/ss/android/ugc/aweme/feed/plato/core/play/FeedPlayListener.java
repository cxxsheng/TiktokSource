package com.ss.android.ugc.aweme.feed.plato.core.play;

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
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;

/* loaded from: classes28.dex */
public interface FeedPlayListener {

    /* loaded from: classes24.dex */
    public static final class DefaultImpls {
        public static void onSpeedChanged(FeedPlayListener feedPlayListener, FeedSpeedChangedParam feedSpeedChangedParam) {
        }
    }

    void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam);

    void I1(FeedTryPreRenderParam feedTryPreRenderParam);

    void In(FeedPlayReadyParam feedPlayReadyParam);

    void Ks(FeedSeekStartParam feedSeekStartParam);

    void LI(FeedPausePlayParam feedPausePlayParam);

    void LLLJ(FeedPlayReadyParam feedPlayReadyParam);

    void Na(FeedResumePlayParam feedResumePlayParam);

    void OG(FeedPlayReadyParam feedPlayReadyParam);

    void PJ(FeedSeekEndParam feedSeekEndParam);

    void Pz(FeedPlayProgressParam feedPlayProgressParam);

    void SL(FeedSubtitleInfoParam feedSubtitleInfoParam);

    void VC(FeedPlayProgressParam feedPlayProgressParam, String str);

    void Xu(FeedPlayProgressParam feedPlayProgressParam, String str, boolean z);

    void a4(FeedPlayStopParam feedPlayStopParam);

    void cI(FeedPlayFailedParam feedPlayFailedParam);

    void eN(FeedPlayingParam feedPlayingParam);

    void ip(FeedPlayCompletedParam feedPlayCompletedParam);

    void j9(FeedFirstFrameParam feedFirstFrameParam);

    void k4(FeedPlayBaseParam feedPlayBaseParam);

    void nj(FeedPlayBufferingParam feedPlayBufferingParam);

    void nm(FeedPlayCompletedParam feedPlayCompletedParam);

    void onManualResolutionChanged(String str, ManualResolution manualResolution, int i);

    void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam);

    void onVideoBitrateChanged(String str, IResolution iResolution, int i);

    void pz(FeedPlayCompletedParam feedPlayCompletedParam);

    void qe(FeedPlayPrepareParam feedPlayPrepareParam);

    void wm(FeedResumeParam feedResumeParam);

    void yD(FeedResumePlayParam feedResumePlayParam);

    void yF(boolean z);
}
