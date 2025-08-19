package com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.monitor;

import X.C13NT;
import X.C13S7;
import X.C13VL;
import X.C20049013Px;
import X.C20055213Sh;
import X.C20098413dj;
import X.C20098613dl;
import X.C20098913do;
import X.C20112513g0;
import X.C20112613g1;
import X.C20112913g4;
import X.C20113013g5;
import X.C20114213gH;
import X.C20114413gJ;
import X.C459970Hu4;
import X.C687002fR;
import X.InterfaceC20182613rJ;
import Y.ACallableS427S0100000_40;
import android.app.Activity;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.setting.DataSaverSetting;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.PreloadSessionManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class VideoPlayPerfMonitor implements InterfaceC20182613rJ {
    public final C20114413gJ a;
    public final Lazy b;
    public Aweme c;
    public ISimPlayer d;
    public long e;
    public long f;
    public long g;
    public long h;
    public final VideoPlayPerfMonitor$preCacheSizeMap$1 i;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
        OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPause(String str) {
        OnUIPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayRelease(String str) {
        OnUIPlayListener.CC.$default$onPlayRelease(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, boolean z) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str) {
        OnUIPlayListener.CC.$default$onPlaying(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSeekEnd(String str, boolean z) {
        OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // X.InterfaceC20182613rJ
    public final void release() {
        this.d = null;
        this.e = -1L;
        this.f = -1L;
        this.g = -1L;
        this.h = -1L;
    }

    @Override // X.InterfaceC20182613rJ
    public final void LIZLLL() {
        if (this.c != null && this.e == -1) {
            this.e = SystemClock.elapsedRealtime();
        }
    }

    @Override // X.InterfaceC20182613rJ
    public final void AP(ISimPlayer iSimPlayer) {
        this.d = iSimPlayer;
    }

    public final boolean LIZJ(String str) {
        String aid;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        Aweme aweme = this.c;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return Intrinsics.areEqual(str, aid);
    }

    public VideoPlayPerfMonitor(C20114413gJ param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        this.b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS338S0000000_40.get$arr$(68));
        this.e = -1L;
        this.f = -1L;
        this.g = -1L;
        this.h = -1L;
        this.i = new VideoPlayPerfMonitor$preCacheSizeMap$1();
    }

    public final int LIZIZ(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            if (this.i.containsKey((Object) str)) {
                Object obj = this.i.get((Object) str);
                Intrinsics.checkNotNull(obj);
                return ((Number) obj).intValue();
            }
            return LIZ(str);
        }
        return -1;
    }

    @Override // X.InterfaceC20182613rJ
    public final void setAweme(Aweme aweme) {
        String aid;
        Aweme aweme2 = this.c;
        String aid2 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            return;
        }
        this.c = aweme;
        this.e = -1L;
        this.f = -1L;
        this.g = -1L;
        this.h = -1L;
    }

    public final int LIZ(String str) {
        boolean z;
        VideoUrlModel playAddr;
        int i;
        Video video;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        int iLJJLIIJ = -1;
        if (z) {
            return -1;
        }
        Aweme aweme = this.c;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            playAddr = video.getPlayAddr();
        } else {
            playAddr = null;
        }
        SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(playAddr);
        if (((IVideoPreloadManager) this.b.getValue()).isCache(simVideoUrlModelLJIIJJI)) {
            iLJJLIIJ = ((IVideoPreloadManager) this.b.getValue()).LJJLIIJ(simVideoUrlModelLJIIJJI);
        } else if (PreloadSessionManager.LIZIZ.LIZ(str) == null) {
            iLJJLIIJ = -2;
        }
        VideoPlayPerfMonitor$preCacheSizeMap$1 videoPlayPerfMonitor$preCacheSizeMap$1 = this.i;
        if (iLJJLIIJ > 0) {
            i = iLJJLIIJ / 1024;
        } else {
            i = iLJJLIIJ;
        }
        videoPlayPerfMonitor$preCacheSizeMap$1.put(str, Integer.valueOf(i));
        return iLJJLIIJ;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        Boolean boolValueOf;
        String str2;
        String aid;
        String requestId;
        if (!LIZJ(str)) {
            return;
        }
        this.f = SystemClock.elapsedRealtime();
        this.g = -1L;
        if (this.e != -1) {
            C20098613dl c20098613dl = C20098613dl.LIZJ;
            C20098913do c20098913do = new C20098913do(0);
            c20098913do.LIZ.LIZ = this.a.LIZ;
            Aweme aweme = this.c;
            String simpleName = null;
            if (aweme != null) {
                boolValueOf = Boolean.valueOf(aweme.isAd());
            } else {
                boolValueOf = null;
            }
            if (CommonUtilsKt.LJIILL(boolValueOf)) {
                str2 = "Ads";
            } else {
                str2 = "Vod";
            }
            c20098913do.LIZ.LIZJ = str2;
            Aweme aweme2 = this.c;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            c20098913do.LIZ.LJIIIZ = aid;
            Aweme aweme3 = this.c;
            if (aweme3 != null) {
                requestId = aweme3.getRequestId();
            } else {
                requestId = null;
            }
            c20098913do.LIZ.LJI = requestId;
            c20098913do.LIZ.LJII = String.valueOf(SystemClock.elapsedRealtime() - this.e);
            c20098913do.LIZ.LJIILLIIL = String.valueOf(NetworkUtils.getNetworkTypeFast(AppContextManager.INSTANCE.getApplicationContext()));
            this.a.getClass();
            c20098913do.LIZ.LJIIJ = String.valueOf(0);
            c20098913do.LIZ.LJIILIIL = C687002fR.LIZIZ();
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                simpleName = currentActivity.getClass().getSimpleName();
            }
            C20098413dj c20098413dj = c20098913do.LIZ;
            c20098413dj.LJIIJJI = simpleName;
            c20098613dl.LIZLLL(str, c20098413dj);
            this.e = -1L;
        }
        LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        if (!LIZJ(str)) {
            return;
        }
        if (z && this.h == -1) {
            this.h = SystemClock.elapsedRealtime();
        }
        LJ(str, true, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        if (!LIZJ(str)) {
            return;
        }
        if (z && this.h == -1) {
            this.h = SystemClock.elapsedRealtime();
        }
        LJ(str, false, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        Integer numValueOf;
        Integer numValueOf2;
        Object obj;
        String str2;
        String aid;
        String videoId;
        String strValueOf;
        VideoUrlModel playAddr;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        Video video;
        Video video2;
        if (!LIZJ(str)) {
            return;
        }
        this.e = -1L;
        this.f = -1L;
        this.g = -1L;
        this.h = -1L;
        C20112913g4 c20112913g4 = new C20112913g4(0);
        PlayerConfig.Type playerType = null;
        if (mediaError != null) {
            numValueOf = Integer.valueOf(mediaError.errorCode);
        } else {
            numValueOf = null;
        }
        c20112913g4.LIZ = String.valueOf(numValueOf);
        if (mediaError != null) {
            numValueOf2 = Integer.valueOf(mediaError.errorExtra);
        } else {
            numValueOf2 = null;
        }
        c20112913g4.LIZIZ = String.valueOf(numValueOf2);
        if (mediaError != null) {
            obj = mediaError.extraInfo;
        } else {
            obj = null;
        }
        c20112913g4.LIZJ = String.valueOf(obj);
        Aweme aweme = this.c;
        if (aweme != null) {
            str2 = aweme.respFrom;
        } else {
            str2 = null;
        }
        c20112913g4.LJIIJJI = str2;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c20112913g4.LIZLLL = aid;
        Aweme aweme2 = this.c;
        if (aweme2 != null && (video2 = aweme2.getVideo()) != null) {
            videoId = video2.getVideoId();
        } else {
            videoId = null;
        }
        c20112913g4.LJ = videoId;
        String str3 = "0";
        if (mediaError == null) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(mediaError.codecType);
        }
        c20112913g4.LJFF = strValueOf;
        if (mediaError != null && mediaError.isDash) {
            str3 = ProfileManager.VERSION;
        }
        c20112913g4.LJI = str3;
        c20112913g4.LJII = String.valueOf(C20049013Px.LIZLLL());
        c20112913g4.LJIIIIZZ = String.valueOf(LIZIZ(str));
        Aweme aweme3 = this.c;
        if (aweme3 != null && (video = aweme3.getVideo()) != null) {
            playAddr = video.getPlayAddr();
        } else {
            playAddr = null;
        }
        c20112913g4.LJIIIZ = String.valueOf(playAddr);
        ISimPlayer iSimPlayer = this.d;
        if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
            playerType = videoInfoProvider.getPlayerType();
        }
        c20112913g4.LJIIJ = String.valueOf(playerType);
        Task.call(new ACallableS427S0100000_40(new C13VL(c20112913g4.LIZ, c20112913g4.LIZIZ, c20112913g4.LIZJ, c20112913g4.LIZLLL, c20112913g4.LJ, c20112913g4.LJFF, c20112913g4.LJI, null, null, c20112913g4.LJII, c20112913g4.LJIIIIZZ, null, null, c20112913g4.LJIIIZ, c20112913g4.LJIIJ, null, null, 0, null, null, null, 0, 0, null, null, null, false, c20112913g4.LJIIJJI), 41), MobClickHelper.getExecutorService());
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        VideoUrlModel playAddr;
        String aid;
        int iIntValue;
        float duration;
        int bitrate;
        int iLJIILL;
        int hwDecErrReason;
        int engineState;
        int iLJIILJJIL;
        int iIntValue2;
        int iLJIIL;
        int codecType;
        String str2;
        String dashVideoId;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        ISimPlayer.IVideoInfoProvider videoInfoProvider2;
        ISimPlayer.IVideoInfoProvider videoInfoProvider3;
        ISimPlayer.IVideoInfoProvider videoInfoProvider4;
        ISimPlayer.IVideoInfoProvider videoInfoProvider5;
        ISimPlayer.IVideoInfoProvider videoInfoProvider6;
        Video video;
        Video video2;
        if (!LIZJ(str)) {
            return;
        }
        if (this.f != -1) {
            Aweme aweme = this.c;
            Boolean boolValueOf = null;
            if (aweme != null && (video2 = aweme.getVideo()) != null) {
                playAddr = video2.getPlayAddr();
            } else {
                playAddr = null;
            }
            C20098613dl c20098613dl = C20098613dl.LIZJ;
            C20114213gH c20114213gH = new C20114213gH(0);
            Aweme aweme2 = this.c;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            c20114213gH.LIZ.LIZ = aid;
            c20114213gH.LIZ.LIZIZ = (int) (SystemClock.elapsedRealtime() - this.f);
            Integer numLIZ = C13NT.LIZ(playAddr);
            if (numLIZ != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = 0;
            }
            c20114213gH.LIZ.LIZJ = iIntValue;
            c20114213gH.LIZ.LJ = C20049013Px.LIZLLL();
            c20114213gH.LIZ.LJFF = C13NT.LIZIZ(playAddr);
            Aweme aweme3 = this.c;
            if (aweme3 != null && (video = aweme3.getVideo()) != null) {
                duration = video.getDuration();
            } else {
                duration = 0.0f;
            }
            c20114213gH.LIZ.LJII = duration;
            ISimPlayer iSimPlayer = this.d;
            if (iSimPlayer != null && (videoInfoProvider6 = iSimPlayer.getVideoInfoProvider()) != null) {
                bitrate = (int) videoInfoProvider6.getBitrate();
            } else {
                bitrate = 0;
            }
            c20114213gH.LIZ.LJIIIIZZ = bitrate;
            this.a.getClass();
            c20114213gH.LIZ.LJIIIZ = 0;
            c20114213gH.LIZ.LJIIJ = C687002fR.LIZIZ();
            ISimPlayer iSimPlayer2 = this.d;
            if (iSimPlayer2 != null && (videoInfoProvider5 = iSimPlayer2.getVideoInfoProvider()) != null) {
                iLJIILL = videoInfoProvider5.LJIILL();
            } else {
                iLJIILL = 0;
            }
            c20114213gH.LIZ.LJIIL = iLJIILL;
            if (playerFirstFrameEvent != null) {
                hwDecErrReason = playerFirstFrameEvent.getHwDecErrReason();
            } else {
                hwDecErrReason = 0;
            }
            c20114213gH.LIZ.LJIILIIL = hwDecErrReason;
            int iLJIILLIIL = -1;
            if (playerFirstFrameEvent != null) {
                engineState = playerFirstFrameEvent.getEngineState();
            } else {
                engineState = -1;
            }
            c20114213gH.LIZ.LJIILJJIL = engineState;
            ISimPlayer iSimPlayer3 = this.d;
            if (iSimPlayer3 != null && (videoInfoProvider4 = iSimPlayer3.getVideoInfoProvider()) != null) {
                iLJIILJJIL = (int) videoInfoProvider4.LJIILJJIL();
            } else {
                iLJIILJJIL = 0;
            }
            c20114213gH.LIZ.LJIILL = iLJIILJJIL;
            Integer numLIZIZ = C459970Hu4.LIZIZ();
            if (numLIZIZ != null) {
                iIntValue2 = numLIZIZ.intValue();
            } else {
                iIntValue2 = -1;
            }
            c20114213gH.LIZ.LJIILLIIL = iIntValue2;
            c20114213gH.LIZ.LJIIZILJ = NetworkUtils.getNetworkTypeDetail(AppContextManager.INSTANCE.getApplicationContext());
            c20114213gH.LIZ.LJIJ = DeviceInfo.LJIJI(r5.getApplicationContext()) / 1000;
            c20114213gH.LIZ.LJIJI = LIZIZ(str);
            ISimPlayer iSimPlayer4 = this.d;
            if (iSimPlayer4 != null && (videoInfoProvider3 = iSimPlayer4.getVideoInfoProvider()) != null) {
                iLJIILLIIL = videoInfoProvider3.LJIILLIIL();
            }
            c20114213gH.LIZ.LJIJJLI = iLJIILLIIL;
            ISimPlayer iSimPlayer5 = this.d;
            if (iSimPlayer5 != null && (videoInfoProvider2 = iSimPlayer5.getVideoInfoProvider()) != null) {
                iLJIIL = videoInfoProvider2.LJIIL();
            } else {
                iLJIIL = 0;
            }
            c20114213gH.LIZ.LJJI = iLJIIL;
            if (playerFirstFrameEvent != null) {
                codecType = playerFirstFrameEvent.getCodecType();
            } else {
                codecType = 0;
            }
            c20114213gH.LIZ.LJJII = codecType;
            ISimPlayer iSimPlayer6 = this.d;
            if (iSimPlayer6 != null && (videoInfoProvider = iSimPlayer6.getVideoInfoProvider()) != null) {
                boolValueOf = Boolean.valueOf(videoInfoProvider.LIZLLL());
            }
            c20114213gH.LIZ.LJJIII = CommonUtilsKt.LJIILL(boolValueOf) ? 1 : 0;
            this.a.getClass();
            c20114213gH.LIZ.LJJIIJ = 0;
            if (playAddr != null && (dashVideoId = playAddr.getDashVideoId()) != null && !StringsKt__StringsKt.isBlank(dashVideoId)) {
                str2 = "dash";
            } else {
                str2 = "mp4";
            }
            C20112513g0 c20112513g0 = c20114213gH.LIZ;
            c20112513g0.LJJIIZI = str2;
            c20098613dl.LJ(str, c20112513g0);
            this.f = -1L;
        }
        this.g = SystemClock.elapsedRealtime();
    }

    public final void LJ(String str, boolean z, boolean z2) {
        VideoUrlModel playAddr;
        long currentPosition;
        PlayerConfig.Type playerType;
        Boolean boolValueOf;
        int iLJJIIZI;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        Boolean boolValueOf2;
        ISimPlayer.IVideoInfoProvider videoInfoProvider2;
        ISimPlayer.IVideoInfoProvider videoInfoProvider3;
        ISimPlayer.IVideoInfoProvider videoInfoProvider4;
        Video video;
        Aweme aweme = this.c;
        String aid = null;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            playAddr = video.getPlayAddr();
        } else {
            playAddr = null;
        }
        C20113013g5 c20113013g5 = new C20113013g5(0);
        c20113013g5.LIZ.getClass();
        ISimPlayer iSimPlayer = this.d;
        if (iSimPlayer != null && (videoInfoProvider4 = iSimPlayer.getVideoInfoProvider()) != null) {
            currentPosition = videoInfoProvider4.getCurrentPosition();
        } else {
            currentPosition = -1;
        }
        c20113013g5.LIZ.LIZ = currentPosition;
        ISimPlayer iSimPlayer2 = this.d;
        if (iSimPlayer2 != null && (videoInfoProvider3 = iSimPlayer2.getVideoInfoProvider()) != null) {
            playerType = videoInfoProvider3.getPlayerType();
        } else {
            playerType = null;
        }
        c20113013g5.LIZ.LJFF = String.valueOf(playerType);
        Aweme aweme2 = this.c;
        if (aweme2 != null) {
            boolValueOf = Boolean.valueOf(aweme2.isAd());
        } else {
            boolValueOf = null;
        }
        boolean zLJIILL = CommonUtilsKt.LJIILL(boolValueOf);
        C20112613g1 c20112613g1 = c20113013g5.LIZ;
        c20112613g1.LIZIZ = zLJIILL ? 1 : 0;
        c20112613g1.LIZJ = this.h - this.g;
        String.valueOf(C13S7.LJII(playAddr));
        c20113013g5.LIZ.getClass();
        if (z) {
            DataSaverSetting dataSaverSetting = DataSaverSetting.INSTANCE;
            if (dataSaverSetting.showDataSaver()) {
                c20113013g5.LIZ.LJ = dataSaverSetting.applyDataSaver();
            }
        } else {
            ISimPlayer iSimPlayer3 = this.d;
            if (iSimPlayer3 != null && (videoInfoProvider = iSimPlayer3.getVideoInfoProvider()) != null) {
                iLJJIIZI = videoInfoProvider.LJJIIZI();
            } else {
                iLJJIIZI = -1;
            }
            c20113013g5.LIZ.LIZLLL = iLJJIIZI;
        }
        ISimPlayer iSimPlayer4 = this.d;
        if (iSimPlayer4 != null && (videoInfoProvider2 = iSimPlayer4.getVideoInfoProvider()) != null) {
            boolValueOf2 = Boolean.valueOf(videoInfoProvider2.LIZLLL());
        } else {
            boolValueOf2 = null;
        }
        c20113013g5.LIZ(Integer.valueOf(CommonUtilsKt.LJIILL(boolValueOf2) ? 1 : 0), "is_super_resolution");
        c20113013g5.LIZ(C13NT.LIZ(playAddr), "video_bitrate");
        c20113013g5.LIZ(Integer.valueOf(C20049013Px.LIZLLL()), "internet_speed");
        c20113013g5.LIZ(Integer.valueOf(C13NT.LIZIZ(playAddr)), "video_quality");
        Aweme aweme3 = this.c;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        }
        c20113013g5.LIZ(String.valueOf(aid), "group_id");
        C20098613dl.LIZJ.LJFF(c20113013g5.LIZ, str, z, z2);
    }
}
