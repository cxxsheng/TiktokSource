package com.ss.android.ugc.aweme.feed.controller;

import X.C1312000k8Z;
import X.C1399070mP0;
import X.C13KH;
import X.C13VN;
import X.C13ZS;
import X.C1665790tLC;
import X.C1690680tzL;
import X.C20073813Zl;
import X.C20077613aN;
import X.C20167713ou;
import X.C878700YSj;
import X.C960930b0K;
import X.InterfaceC1689870ty2;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS2S5100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPlayerWrapperV3 implements IPlayerManager {
    public static final Lazy<FeedPlayerWrapperV3> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(246));
    public final C1690680tzL LIZ = new C1690680tzL(DPlayerFeedUtilsKt.LJI());

    public final /* synthetic */ String LJIJJLI(Video video, boolean z, String str, boolean z2) {
        return C20073813Zl.LIZ(this, video, z, str, false, "", z2, -1, -1);
    }

    public final /* synthetic */ String LJJ(Video video, boolean z, String str) {
        return C20073813Zl.LIZIZ(this, video, z, str);
    }

    public final /* synthetic */ String LJJIFFI(Video video, int i) {
        return C20073813Zl.LJ(this, video, i);
    }

    public final /* synthetic */ String LJJIIJ(Video video, OnUIPlayListener onUIPlayListener, int i, String str) {
        return C20073813Zl.LJIIIIZZ(this, video, onUIPlayListener, i, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJLLI(Video video, OnUIPlayListener onUIPlayListener, int i, String str, String str2) {
        return C20073813Zl.LJFF(this, video, onUIPlayListener, i, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJLLJ(Video video, OnUIPlayListener onUIPlayListener, int i, String str, boolean z, String str2, boolean z2, boolean z3, int i2, int i3) {
        return C20073813Zl.LJII(this, video, onUIPlayListener, i, str, z, str2, z2, z3, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJLZ(Video video, OnUIPlayListener onUIPlayListener, int i, String str, String str2, boolean z) {
        return C20073813Zl.LJI(this, video, onUIPlayListener, i, str, str2, z);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJZI(Video video, int i, boolean z, String str, String str2, boolean z2) {
        return C20073813Zl.LIZJ(this, video, i, z, str, str2, z2);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void init() {
    }

    public final int LJII() {
        return C13KH.LJIILIIL().LIZIZ;
    }

    public final int LJIIIIZZ() {
        return C13KH.LJIILIIL().LIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJJI() {
        this.LIZ.LIZ.reset();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final ISimPlayer LLIIJLIL() {
        return DPlayerFeedUtilsKt.LJI();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final IResolution[] LIZ() {
        return this.LIZ.LIZ.getVideoInfoProvider().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final float LIZJ() {
        return this.LIZ.LIZ.getVideoInfoProvider().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean LIZLLL() {
        return this.LIZ.LIZ.getVideoInfoProvider().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIIIZ() {
        this.LIZ.LIZ();
        EventBusWrapper.post(new C960930b0K(false));
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIIL() {
        return this.LIZ.LIZ.getVideoInfoProvider().LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIILL() {
        return this.LIZ.LIZ.getVideoInfoProvider().LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIILLIIL() {
        return this.LIZ.LIZ.getVideoInfoProvider().LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIIZILJ() {
        return this.LIZ.LIZ.getVideoInfoProvider().LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIJJ() {
        this.LIZ.LIZ.getVideoInfoProvider().LJFF();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final SimVideoUrlModel LJJII() {
        return ((C1312000k8Z) this.LIZ.LIZ.getLegacy()).LIZ.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJJL() {
        DPlayerFeedUtilsKt.LJFF(null).LJLJJL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final IPlayerManager.PlayHost LJZ() {
        return DPlayerFeedUtilsKt.LJFF(null).LJZ();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LL() {
        DPlayerFeedUtilsKt.LJFF(null).LL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LLFII() {
        this.LIZ.LIZ.configGaussianParams(null);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final float getBitrate() {
        return this.LIZ.LIZ.getVideoInfoProvider().getBitrate();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider, X.InterfaceC1690710tzO
    public final long getCurrentPosition() {
        return this.LIZ.LIZ.getVideoInfoProvider().getCurrentPosition();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final IResolution getCurrentResolution() {
        return this.LIZ.LIZ.getVideoInfoProvider().getCurrentResolution();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final long getDuration() {
        return this.LIZ.LIZ.getVideoInfoProvider().getDuration();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final OnUIPlayListener getOnUIPlayListener() {
        return this.LIZ.LIZ.getOnUIPlayListener();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final PlayerConfig.Type getPlayerType() {
        return ISimPlayerService.Companion.get().getPlayerType();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int getVideoHeight() {
        return this.LIZ.LIZ.getVideoInfoProvider().getHeight();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final IPlayer.VideoInfo getVideoInfo() {
        return this.LIZ.LIZ.getVideoInfoProvider().getVideoInfo();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int getVideoWidth() {
        return this.LIZ.LIZ.getVideoInfoProvider().getWidth();
    }

    @Override // X.InterfaceC1690710tzO
    public final long getWatchedDuration() {
        return this.LIZ.LIZ.getVideoInfoProvider().getWatchedDuration();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean isMute() {
        return this.LIZ.LIZ.getVideoInfoProvider().isMute();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean isPlaying() {
        return this.LIZ.LIZ.getPlayState().isPlaying();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void startSamplePlayProgress() {
        this.LIZ.LIZ.getVideoInfoProvider().startSamplePlayProgress();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void stopSamplePlayProgress() {
        this.LIZ.LIZ.getVideoInfoProvider().stopSamplePlayProgress();
    }

    public final long LJIILIIL() {
        return (long) ((C1312000k8Z) this.LIZ.LIZ.getLegacy()).LIZ.mPlayer.LJJI(4);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIILJJIL() {
        return ((C1312000k8Z) this.LIZ.LIZ.getLegacy()).LIZ.mPlayer.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean isPrepared() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPrepared = ");
        sb.append(DPlayerFeedUtilsKt.LJFF(null).isPrepared());
        DPlayerLogger.LIZLLL(StringBuilderCache.release(sb));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJFF() {
        C1690680tzL c1690680tzL = this.LIZ;
        c1690680tzL.getClass();
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("s_simplayer_id = ");
        sb.append(Integer.toHexString(c1690680tzL.LIZ.hashCode()));
        DPlayerLogger.LJIIIZ("DFeedSimPlayerManager", "mute", StringBuilderCache.release(sb), null, null, null);
        c1690680tzL.LIZ.getConfigSetter().mute();
    }

    public final void LJIJ() {
        C1690680tzL c1690680tzL = this.LIZ;
        c1690680tzL.getClass();
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("s_simplayer_id = ");
        sb.append(Integer.toHexString(c1690680tzL.LIZ.hashCode()));
        DPlayerLogger.LJIIIZ("DFeedSimPlayerManager", "sleep", StringBuilderCache.release(sb), null, null, null);
        c1690680tzL.LIZ.reset();
        c1690680tzL.LIZ.sleep();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJLJ() {
        C1690680tzL c1690680tzL = this.LIZ;
        c1690680tzL.getClass();
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("s_simplayer_id = ");
        sb.append(Integer.toHexString(c1690680tzL.LIZ.hashCode()));
        DPlayerLogger.LJIIIZ("DFeedSimPlayerManager", "unMute", StringBuilderCache.release(sb), null, null, null);
        c1690680tzL.LIZ.getConfigSetter().unmute();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void release() {
        C1690680tzL c1690680tzL = this.LIZ;
        c1690680tzL.getClass();
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("s_simplayer_id = ");
        sb.append(Integer.toHexString(c1690680tzL.LIZ.hashCode()));
        DPlayerLogger.LJIIIZ("DFeedSimPlayerManager", "releaseSimPlayer", StringBuilderCache.release(sb), null, null, null);
        c1690680tzL.LIZ.reset();
        c1690680tzL.LIZ.release();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void resumePlay() {
        C1690680tzL c1690680tzL = this.LIZ;
        c1690680tzL.getClass();
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("s_simplayer_id = ");
        sb.append(Integer.toHexString(c1690680tzL.LIZ.hashCode()));
        DPlayerLogger.LJIIIZ("DFeedSimPlayerManager", "resume", StringBuilderCache.release(sb), null, null, null);
        c1690680tzL.LIZ.resume();
        EventBusWrapper.post(new C960930b0K(true));
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void stopPlay() {
        C1690680tzL c1690680tzL = this.LIZ;
        c1690680tzL.getClass();
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("s_simplayer_id = ");
        sb.append(Integer.toHexString(c1690680tzL.LIZ.hashCode()));
        DPlayerLogger.LJIIIZ("DFeedSimPlayerManager", "stop", StringBuilderCache.release(sb), null, null, null);
        c1690680tzL.LIZ.stop();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void setOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        this.LIZ.LIZ.setOnUIPlayListener(onUIPlayListener);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void setSpeed(float f) {
        this.LIZ.LIZ.setSpeed(f);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void simSeek(float f) {
        this.LIZ.LIZ.simSeek(f);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LIZIZ(int i) {
        this.LIZ.LIZ.getVideoInfoProvider().LIZIZ(i);
    }

    public final void LJIJI(boolean z) {
        this.LIZ.LIZ();
        EventBusWrapper.post(new C960930b0K(false));
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJL(IPlayerManager.PlayHost playHost) {
        DPlayerFeedUtilsKt.LJFF(null).LJLJL(playHost);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLLILLLL(PlayRequest pr) {
        Intrinsics.checkNotNullParameter(pr, "pr");
        DPlayerFeedUtilsKt.LJFF(null).LJLLILLLL(pr);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLLL(C13VN c13vn) {
        DPlayerLogger.LIZLLL("setReportListener");
        DPlayerFeedUtilsKt.LJFF(null).LJLLL(c13vn);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LLFF(Aweme aweme) {
        DPlayerFeedUtilsKt.LJFF(null).LLFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LLFFF(Aweme aweme) {
        DPlayerFeedUtilsKt.LJFF(null).LLFFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void seek(float f) {
        LJIJJ();
        this.LIZ.LIZ.seek(f);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final Observable<C1399070mP0> LJ(float f) {
        return Observable.fromCallable(this.LIZ.LIZ.getVideoInfoProvider().LJ(f));
    }

    @Override // X.InterfaceC773690UGm
    public final String LJI(String str) {
        IPlayer.VideoMediaMeta videoMediaMetaLJFF;
        ISimplifyPlayer iSimplifyPlayer = ((C1312000k8Z) this.LIZ.LIZ.getLegacy()).LIZ.mPlayer;
        if (iSimplifyPlayer == null || (videoMediaMetaLJFF = iSimplifyPlayer.LJFF()) == null) {
            videoMediaMetaLJFF = null;
        }
        return C1665790tLC.LIZIZ(videoMediaMetaLJFF, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final boolean LJIL(OnUIPlayListener onUIPlayListener) {
        return ((C1312000k8Z) this.LIZ.LIZ.getLegacy()).LIZ.mPlayer.LJIL(onUIPlayListener);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLJJLL(C20077613aN data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String strLJLJJLL = DPlayerFeedUtilsKt.LJFF(null).LJLJJLL(data);
        Intrinsics.checkNotNullExpressionValue(strLJLJJLL, "tryPlay(...)");
        return strLJLJJLL;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLJLLL(PlayRequest pr) {
        Intrinsics.checkNotNullParameter(pr, "pr");
        String strLJLJLLL = DPlayerFeedUtilsKt.LJFF(null).LJLJLLL(pr);
        Intrinsics.checkNotNullExpressionValue(strLJLJLLL, "tryPlayWithInitialStart(...)");
        return strLJLJLLL;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void configResolution(IResolution resolution) {
        C1690680tzL c1690680tzL = this.LIZ;
        c1690680tzL.getClass();
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        if (c1690680tzL.LIZ.getVideoInfoProvider().getCurrentResolution() != resolution) {
            c1690680tzL.LIZ.getConfigSetter().configResolution(resolution);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIIJ(Surface surface) {
        C1690680tzL c1690680tzL = this.LIZ;
        c1690680tzL.getClass();
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("surface = ");
        sb.append(surface);
        sb.append(", s_simplayer_id = ");
        sb.append(Integer.toHexString(c1690680tzL.LIZ.hashCode()));
        DPlayerLogger.LJIIIZ("DFeedSimPlayerManager", "setSurfaceDirectly", StringBuilderCache.release(sb), null, null, null);
        c1690680tzL.LIZ.setSurface(surface, true);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void setSurface(Surface surface) {
        C1690680tzL c1690680tzL = this.LIZ;
        c1690680tzL.getClass();
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("surface = ");
        sb.append(surface);
        sb.append(", s_simplayer_id = ");
        sb.append(Integer.toHexString(c1690680tzL.LIZ.hashCode()));
        DPlayerLogger.LJIIIZ("DFeedSimPlayerManager", "setSurface", StringBuilderCache.release(sb), null, null, null);
        c1690680tzL.LIZ.setSurface(surface);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final <T> T execCommand(PlayerCommand<T> command) {
        Intrinsics.checkNotNullParameter(command, "command");
        C1690680tzL c1690680tzL = this.LIZ;
        c1690680tzL.getClass();
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("command=");
        final String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        sb.append(C878700YSj.LIZIZ(command.getClass()));
        sb.append(", s_simplayer_id = ");
        sb.append(Integer.toHexString(c1690680tzL.LIZ.hashCode()));
        final String strRelease = StringBuilderCache.release(sb);
        if (DPlayerLogger.LJFF(DPlayerLogger.DPlayerLogLevel.DEBUG)) {
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            final Object[] objArr4 = objArr == true ? 1 : 0;
            SimRadar.exec(new Runnable() { // from class: com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger$logD$2
                public CallbackRunnable _d_p;
                public final /* synthetic */ String a = "DFeedSimPlayerManager";
                public final /* synthetic */ String b = "execCommand";

                @Override // java.lang.Runnable
                public final void run() {
                    DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
                    DPlayerLogger.LJI(DPlayerLogger.DPlayerLogLevel.DEBUG, (InterfaceC1689870ty2) DPlayerLogger.LJ.getValue(), new ALambdaS2S5100000_33(this.a, this.b, strRelease, str, objArr3, objArr4, 0));
                }
            });
        }
        return (T) c1690680tzL.LIZ.execCommand(command);
    }

    public final String LJJI(Video video, int i) {
        return LJJIFFI(video, i);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLL(Video video, int i) {
        return LJJI(video, i);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLFZ(Video video, C20167713ou c20167713ou) {
        return LLD(video, c20167713ou, 0, "player_manager");
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLII(Video video, boolean z) {
        return LLI(video, z, "player_manager");
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIIJJI(float f, float f2) {
        this.LIZ.LIZ.getConfigSetter().setVolume(f, f2);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJZL(C13ZS c13zs, Aweme aweme) {
        DPlayerLogger.LIZLLL("tryPlay");
        String strLJZL = DPlayerFeedUtilsKt.LJFF(null).LJZL(c13zs, aweme);
        Intrinsics.checkNotNullExpressionValue(strLJZL, "tryPlay(...)");
        return strLJZL;
    }

    public final String LJJIII(Video video, OnUIPlayListener onUIPlayListener, int i) {
        return LJJIIJ(video, onUIPlayListener, i, "player_manager");
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLLLL(Video video, OnUIPlayListener onUIPlayListener, String str) {
        return LLD(video, onUIPlayListener, 0, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLI(Video video, boolean z, String str) {
        return LJJ(video, z, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLD(Video video, OnUIPlayListener onUIPlayListener, int i, String str) {
        return LJJIIJ(video, onUIPlayListener, i, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLIFFJFJJ(Video video, boolean z, String str, boolean z2) {
        return LJIJJLI(video, z, str, z2);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLLLLLL(Video video, boolean z, int i, boolean z2, String str, boolean z3, String str2, boolean z4, int i2, int i3) {
        DPlayerLogger.LIZLLL("tryPlayWithInitialStart1");
        return DPlayerFeedUtilsKt.LJFF(null).LJLLLLLL(video, z, i, z2, str, z3, str2, z4, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLF(Video video, OnUIPlayListener onUIPlayListener, int i, String str, boolean z, String str2, boolean z2, boolean z3, int i2, int i3) {
        DPlayerLogger.LIZLLL("tryResumePlay");
        return DPlayerFeedUtilsKt.LJFF(null).LLF(video, onUIPlayListener, i, str, z, str2, z2, z3, i2, i3);
    }
}
