package com.ss.android.ugc.aweme.components.video.playbox;

import X.C0Y35;
import X.C13NO;
import X.C13VN;
import X.C20055213Sh;
import X.C20059213Tv;
import X.CallableC20112213fx;
import Y.ACallableS133S0200000_40;
import Y.ACallableS33S1200000_40;
import android.net.Uri;
import android.os.Debug;
import android.os.SystemClock;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.components.video.playbox.VideoEventReporter;
import com.ss.android.ugc.aweme.experiment.SimReporterOldReporterOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.PreloadSessionManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class VideoEventReporter implements C0Y35 {
    public Uri a;
    public Aweme b;
    public String c;
    public IPlayerManager d;
    public ConcurrentHashMap<String, Object> e;
    public boolean j;
    public boolean k;
    public long f = -1;
    public long g = -1;
    public long h = -1;
    public long i = -1;
    public final VideoEventReporter$sourceIdSessionIdMap$1 l = new VideoEventReporter$sourceIdSessionIdMap$1();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9262m = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS338S0000000_40.get$arr$(246));
    public final VideoEventReporter$preCacheSizeMap$1 n = new VideoEventReporter$preCacheSizeMap$1();
    public final C13VN o = new C20059213Tv() { // from class: X.13VN
        @Override // X.InterfaceC1689710txm
        public final HashMap<String, Object> onReportPlayResponse(String str) {
            return this.a.LIZIZ(Boolean.FALSE);
        }

        @Override // X.InterfaceC1689710txm
        public final HashMap<String, Object> onReportPreparePlay(String str) {
            return this.a.LIZIZ(Boolean.FALSE);
        }

        @Override // X.InterfaceC1689710txm
        public final HashMap<String, Object> LJJJI(String str, boolean z) {
            return this.a.LIZIZ(Boolean.FALSE);
        }

        @Override // X.InterfaceC1689710txm
        public final HashMap onReportPlayFailed(int i, String str) {
            return this.a.LIZIZ(Boolean.FALSE);
        }

        @Override // X.InterfaceC1689710txm
        public final HashMap<String, Object> onReportVideoBuffering(String str, boolean z) {
            return this.a.LIZIZ(Boolean.FALSE);
        }

        @Override // X.InterfaceC1689710txm
        public final HashMap<String, Object> LJJIJIIJIL(String str, JSONObject jSONObject) {
            HashMap<String, Object> map = new HashMap<>();
            VideoEventReporter videoEventReporter = this.a;
            map.put("EnableIesRouteExperiment", 1);
            ConcurrentHashMap<String, Object> concurrentHashMap = videoEventReporter.e;
            if (concurrentHashMap != null) {
                map.putAll(concurrentHashMap);
            }
            return map;
        }
    };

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
    public final void onBuffering(boolean z) {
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
    public final void onDecoderBuffering(boolean z) {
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
    public final void onPausePlay(String str) {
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
    public final void onPlayFailed(MediaError mediaError) {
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
    public final void onPlayProgressChange(float f) {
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
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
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
    public final void onRetryOnError(MediaError mediaError) {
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

    @Override // X.C0Y35
    public final void release() {
        this.d = null;
        LJIIJJI();
    }

    public final void LJIIJ() {
        if (LJII()) {
            return;
        }
        this.f = -1L;
    }

    public final void LJIIJJI() {
        this.f = -1L;
        this.g = -1L;
        this.h = -1L;
        this.i = -1L;
        this.c = null;
    }

    public final String LJ() {
        if (!TextUtils.isEmpty(this.c)) {
            return (String) this.l.get((Object) this.c);
        }
        return null;
    }

    public final boolean LJII() {
        if (this.k && ((Boolean) SimReporterOldReporterOpt.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.C0Y35
    public final void TT() {
        if (LJII()) {
            return;
        }
        if ((this.b != null || this.a != null) && this.f == -1) {
            this.f = SystemClock.elapsedRealtime();
        }
    }

    public final void LJIIL(HashMap<String, Object> log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.e = new ConcurrentHashMap<>(log);
    }

    public final void LJIILIIL(Uri uri) {
        if (!Intrinsics.areEqual(uri, this.a)) {
            this.a = uri;
            LJIIJJI();
        }
    }

    public static void LIZ(Callable callable) {
        try {
            Result.m1866constructorimpl(Task.call(callable, Task.BACKGROUND_EXECUTOR));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com7.vi.pla55.vid249", "caloba", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C0Y35
    public final void setAweme(Aweme aweme) {
        String aid;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (!Intrinsics.areEqual(aid, aid2)) {
            this.b = aweme;
            LJIIJJI();
        }
    }

    public final HashMap<String, Object> LIZIZ(Boolean bool) {
        ConcurrentHashMap<String, Object> concurrentHashMap = this.e;
        if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
            HashMap<String, Object> map = new HashMap<>();
            ConcurrentHashMap<String, Object> concurrentHashMap2 = this.e;
            Intrinsics.checkNotNull(concurrentHashMap2);
            map.putAll(concurrentHashMap2);
            return map;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return new HashMap<>();
        }
        return null;
    }

    public final int LJFF(String str) {
        boolean z;
        VideoUrlModel playAddr;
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
        if (this.n.containsKey((Object) str)) {
            Object obj = this.n.get((Object) str);
            Intrinsics.checkNotNull(obj);
            return ((Number) obj).intValue();
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Aweme aweme = this.b;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                playAddr = video.getPlayAddr();
            } else {
                playAddr = null;
            }
            SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(playAddr);
            if (((IVideoPreloadManager) this.f9262m.getValue()).isCache(simVideoUrlModelLJIIJJI)) {
                iLJJLIIJ = ((IVideoPreloadManager) this.f9262m.getValue()).LJJLIIJ(simVideoUrlModelLJIIJJI);
                if (iLJJLIIJ > 0) {
                    iLJJLIIJ /= 1024;
                }
            } else if (PreloadSessionManager.LIZIZ.LIZ(str) == null) {
                iLJJLIIJ = -2;
            }
            this.n.put(str, Integer.valueOf(iLJJLIIJ));
        }
        return iLJJLIIJ;
    }

    public final int LJI(String str) {
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        ISimPlayer iSimPlayerLLIIJLIL;
        IPlayerManager iPlayerManager = this.d;
        SimVideoUrlModel simVideoUrlModelLJJIFFI = null;
        if (iPlayerManager != null && (iSimPlayerLLIIJLIL = iPlayerManager.LLIIJLIL()) != null) {
            videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider();
            if (videoInfoProvider != null) {
                simVideoUrlModelLJJIFFI = videoInfoProvider.LJJIFFI(str);
            }
        } else {
            videoInfoProvider = null;
        }
        if (simVideoUrlModelLJJIFFI == null) {
            return -1;
        }
        if (simVideoUrlModelLJJIFFI.hasDashBitrateAndSelectAsMp4()) {
            SimBitRate hitDashVideoBitrate = simVideoUrlModelLJJIFFI.getHitDashVideoBitrate();
            if (hitDashVideoBitrate == null) {
                return -1;
            }
            return hitDashVideoBitrate.getQualityType();
        }
        if (!TextUtils.isEmpty(SessionManager.LJJIIZ.LJII(str))) {
            IPlayer.VideoInfo videoInfo = videoInfoProvider.getVideoInfo();
            if (videoInfo == null) {
                return -1;
            }
            return videoInfo.LJII;
        }
        C13NO hitBitrate = simVideoUrlModelLJJIFFI.getHitBitrate();
        if (hitBitrate == null) {
            return -1;
        }
        return hitBitrate.getQualityType();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        if (LJII()) {
            return;
        }
        LJFF(str);
        this.c = str;
        this.g = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty(str)) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            VideoEventReporter$sourceIdSessionIdMap$1 videoEventReporter$sourceIdSessionIdMap$1 = this.l;
            Intrinsics.checkNotNull(str);
            videoEventReporter$sourceIdSessionIdMap$1.put(str, strValueOf);
        }
        if (!LJII() && this.e != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "0";
            if (this.f != -1) {
                objectRef.element = String.valueOf(SystemClock.elapsedRealtime() - this.f);
            }
            LIZ(new ACallableS33S1200000_40(this, objectRef, str, 1));
        }
        this.h = 0L;
        this.j = false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        if (LJII()) {
            return;
        }
        LIZ(new CallableC20112213fx(false, this, str, z));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        LJIIJJI();
        if (LJII() || this.e == null) {
            return;
        }
        LIZ(new ACallableS133S0200000_40(mediaError, this, 2));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject playinfo) {
        Intrinsics.checkNotNullParameter(playinfo, "playinfo");
        OnUIPlayListener.CC.$default$onPlayStop(this, str, playinfo);
        if (LJII()) {
            return;
        }
        LIZ(new ACallableS33S1200000_40(playinfo, this, str, 0));
    }

    @Override // X.C0Y35
    public final void Pv(IPlayerManager iPlayerManager, Boolean bool) {
        if (bool != null) {
            this.k = bool.booleanValue();
        }
        this.d = iPlayerManager;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ConcurrentHashMap<String, Object> concurrentHashMap = this.e;
            if (concurrentHashMap != null) {
                concurrentHashMap.put("sub_enter_from", "");
            }
            IPlayerManager iPlayerManager2 = this.d;
            if (iPlayerManager2 != null) {
                iPlayerManager2.LJLLL(this.o);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        if (LJII()) {
            return;
        }
        if (z && this.i == -1) {
            this.i = SystemClock.elapsedRealtime();
        }
        this.j = z;
        LIZ(new CallableC20112213fx(true, this, str, z));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(final String str, final PlayerFirstFrameEvent playerFirstFrameEvent) {
        String strValueOf;
        if (LJII() || this.e == null) {
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        if (this.f != -1) {
            strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.f);
            this.f = -1L;
        } else {
            strValueOf = "0";
        }
        if (this.g != -1) {
            intRef.element = (int) (SystemClock.elapsedRealtime() - this.g);
            this.g = -1L;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final HashMap<String, Object> mapLIZIZ = LIZIZ(Boolean.TRUE);
        if (mapLIZIZ != null) {
            mapLIZIZ.put("fe_duration", strValueOf);
        } else {
            mapLIZIZ = null;
        }
        LIZ(new Callable() { // from class: X.13fv
            /* JADX WARN: Type inference failed for: r0v0, types: [T, android.os.Debug$MemoryInfo] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object aid;
                VideoUrlModel playAddr;
                int iIntValue;
                float duration;
                int bitrate;
                int iLJIILL;
                int hwDecErrReason;
                int engineState;
                int iLIZJ;
                Integer numLIZIZ;
                int iLJIIL;
                int codecType;
                String str2;
                Video video;
                VideoUrlModel playAddr2;
                Video video2;
                Video video3;
                objectRef.element = new Debug.MemoryInfo();
                Debug.getMemoryInfo(objectRef.element);
                C20098613dl c20098613dl = C20098613dl.LIZJ;
                String str3 = this.c;
                int i = 0;
                C20114213gH c20114213gH = new C20114213gH(0);
                Aweme aweme = this.b;
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = this.a;
                }
                String strValueOf2 = String.valueOf(aid);
                C20112513g0 c20112513g0 = c20114213gH.LIZ;
                c20112513g0.LIZ = strValueOf2;
                c20112513g0.LIZIZ = intRef.element;
                Aweme aweme2 = this.b;
                String dashVideoId = null;
                if (aweme2 != null && (video3 = aweme2.getVideo()) != null) {
                    playAddr = video3.getPlayAddr();
                } else {
                    playAddr = null;
                }
                Integer numLIZ = C13NT.LIZ(playAddr);
                if (numLIZ != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                c20114213gH.LIZ.LIZJ = iIntValue;
                c20114213gH.LIZ.LJ = C20049013Px.LIZLLL();
                c20114213gH.LIZ.LJFF = this.LJI(str);
                Aweme aweme3 = this.b;
                float totalPss = 0.0f;
                if (aweme3 != null && (video2 = aweme3.getVideo()) != null) {
                    duration = video2.getDuration();
                } else {
                    duration = 0.0f;
                }
                c20114213gH.LIZ.LJII = duration;
                IPlayerManager iPlayerManager = this.d;
                if (iPlayerManager != null) {
                    bitrate = (int) iPlayerManager.getBitrate();
                } else {
                    bitrate = 0;
                }
                C20112513g0 c20112513g02 = c20114213gH.LIZ;
                c20112513g02.LJIIIIZZ = bitrate;
                c20112513g02.LJIIIZ = 0;
                c20114213gH.LIZ.LJIIJ = C687002fR.LIZIZ();
                IPlayerManager iPlayerManager2 = this.d;
                if (iPlayerManager2 != null) {
                    iLJIILL = iPlayerManager2.LJIILL();
                } else {
                    iLJIILL = 0;
                }
                c20114213gH.LIZ.LJIIL = iLJIILL;
                PlayerFirstFrameEvent playerFirstFrameEvent2 = playerFirstFrameEvent;
                if (playerFirstFrameEvent2 != null) {
                    hwDecErrReason = playerFirstFrameEvent2.getHwDecErrReason();
                } else {
                    hwDecErrReason = 0;
                }
                c20114213gH.LIZ.LJIILIIL = hwDecErrReason;
                PlayerFirstFrameEvent playerFirstFrameEvent3 = playerFirstFrameEvent;
                int iLJIILLIIL = -1;
                if (playerFirstFrameEvent3 != null) {
                    engineState = playerFirstFrameEvent3.getEngineState();
                } else {
                    engineState = -1;
                }
                c20114213gH.LIZ.LJIILJJIL = engineState;
                IPlayerManager iPlayerManager3 = this.d;
                if (iPlayerManager3 != null) {
                    iLIZJ = (int) iPlayerManager3.LIZJ();
                } else {
                    iLIZJ = 0;
                }
                c20114213gH.LIZ.LJIILL = iLIZJ;
                if (C459970Hu4.LIZIZ() != null) {
                    numLIZIZ = C459970Hu4.LIZIZ();
                } else {
                    numLIZIZ = -1;
                }
                Intrinsics.checkNotNull(numLIZIZ);
                c20114213gH.LIZ.LJIILLIIL = numLIZIZ.intValue();
                c20114213gH.LIZ.LJIIZILJ = NetworkUtils.getNetworkTypeDetail(AppContextManager.INSTANCE.getApplicationContext());
                Debug.MemoryInfo memoryInfo = objectRef.element;
                if (memoryInfo != null) {
                    totalPss = memoryInfo.getTotalPss();
                }
                c20114213gH.LIZ.LJIJ = totalPss;
                IPlayerManager iPlayerManager4 = this.d;
                if (iPlayerManager4 != null) {
                    iLJIILLIIL = iPlayerManager4.LJIILLIIL();
                }
                c20114213gH.LIZ.LJIJJLI = iLJIILLIIL;
                IPlayerManager iPlayerManager5 = this.d;
                if (iPlayerManager5 != null) {
                    iLJIIL = iPlayerManager5.LJIIL();
                } else {
                    iLJIIL = 0;
                }
                c20114213gH.LIZ.LJJI = iLJIIL;
                PlayerFirstFrameEvent playerFirstFrameEvent4 = playerFirstFrameEvent;
                if (playerFirstFrameEvent4 != null) {
                    codecType = playerFirstFrameEvent4.getCodecType();
                } else {
                    codecType = 0;
                }
                c20114213gH.LIZ.LJJII = codecType;
                IPlayerManager iPlayerManager6 = this.d;
                if (iPlayerManager6 != null) {
                    Intrinsics.checkNotNull(iPlayerManager6);
                    if (iPlayerManager6.LIZLLL()) {
                        i = 1;
                    }
                }
                c20114213gH.LIZ.LJJIII = i;
                Aweme aweme4 = this.b;
                if (aweme4 != null && (video = aweme4.getVideo()) != null && (playAddr2 = video.getPlayAddr()) != null) {
                    dashVideoId = playAddr2.getDashVideoId();
                }
                if (TextUtils.isEmpty(dashVideoId)) {
                    str2 = "mp4";
                } else {
                    str2 = "dash";
                }
                c20114213gH.LIZ.LJJIIZI = str2;
                this.LJ();
                c20114213gH.LIZ.getClass();
                c20114213gH.LIZ.LJIJI = this.LJFF(str);
                HashMap<String, Object> map = mapLIZIZ;
                Intrinsics.checkNotNull(map);
                Intrinsics.checkNotNullParameter(map, "map");
                for (String str4 : map.keySet()) {
                    Object obj = map.get(str4);
                    if (obj != null) {
                        c20114213gH.LIZ.LJJIJIL.put(str4, obj);
                    }
                }
                c20098613dl.LJ(str3, c20114213gH.LIZ);
                return Unit.INSTANCE;
            }
        });
        this.h = SystemClock.elapsedRealtime();
    }
}
