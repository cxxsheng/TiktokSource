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
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener;
import com.xiaomi.clientreport.data.Config;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public interface FeedPlayContextObserver extends FeedPlayListener {
    public static final long y0 = 4294967295L;
    public static final long z0 = 1;
    public static final long FLAG_RenderFirstFrame = 2;
    public static final long A0 = 4;
    public static final long B0 = 8;
    public static final long FLAG_PausePlay = 16;
    public static final long FLAG_Playing = 32;
    public static final long C0 = 64;
    public static final long D0 = 128;
    public static final long E0 = 256;
    public static final long F0 = 512;
    public static final long G0 = 1024;
    public static final long I0 = 2048;
    public static final long J0 = 4096;
    public static final long K0 = 8192;
    public static final long M0 = 16384;
    public static final long N0 = 32768;
    public static final long O0 = 65536;
    public static final long Q0 = 131072;
    public static final long R0 = 262144;
    public static final long S0 = 524288;
    public static final long T0 = Config.DEFAULT_MAX_FILE_LENGTH;
    public static final long U0 = 2097152;
    public static final long W0 = 4194304;
    public static final long X0 = 8388608;
    public static final long Y0 = 16777216;
    public static final long Z0 = 33554432;
    public static final long a1 = 67108864;
    public static final long c1 = 67108864;
    public static final long d1 = 134217728;

    long getFeedPlayerContextFlags();

    /* loaded from: classes24.dex */
    public static final class DefaultImpls {
        public static void onHandlePlay(FeedPlayContextObserver feedPlayContextObserver, boolean z) {
        }

        public static void onSpeedChanged(FeedPlayContextObserver feedPlayContextObserver, FeedSpeedChangedParam feedSpeedChangedParam) {
            FeedPlayListener.DefaultImpls.onSpeedChanged(feedPlayContextObserver, feedSpeedChangedParam);
        }

        public static void beforeNotifyCompletedPlay(FeedPlayContextObserver feedPlayContextObserver, FeedPlayCompletedParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onBuffering(FeedPlayContextObserver feedPlayContextObserver, FeedPlayBufferingParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onPausePlay(FeedPlayContextObserver feedPlayContextObserver, FeedPausePlayParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onPlayCompleted(FeedPlayContextObserver feedPlayContextObserver, FeedPlayCompletedParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onPlayCompletedFirst(FeedPlayContextObserver feedPlayContextObserver, FeedPlayCompletedParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onPlayFailed(FeedPlayContextObserver feedPlayContextObserver, FeedPlayFailedParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onPlayPrepare(FeedPlayContextObserver feedPlayContextObserver, FeedPlayPrepareParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onPlayProgressChanged(FeedPlayContextObserver feedPlayContextObserver, FeedPlayProgressParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onPlayRelease(FeedPlayContextObserver feedPlayContextObserver, FeedPlayBaseParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onPlaying(FeedPlayContextObserver feedPlayContextObserver, FeedPlayingParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onRenderFirstFrame(FeedPlayContextObserver feedPlayContextObserver, FeedFirstFrameParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onRenderFirstFrameFromResume(FeedPlayContextObserver feedPlayContextObserver, FeedFirstFrameFromResumeParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onRenderReady(FeedPlayContextObserver feedPlayContextObserver, FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onResumeByUser(FeedPlayContextObserver feedPlayContextObserver, FeedResumeParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onResumePlay(FeedPlayContextObserver feedPlayContextObserver, FeedResumePlayParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        public static void onPlayProgressChanged(FeedPlayContextObserver feedPlayContextObserver, FeedPlayProgressParam param, String str) {
            Intrinsics.checkNotNullParameter(param, "param");
        }
    }
}
