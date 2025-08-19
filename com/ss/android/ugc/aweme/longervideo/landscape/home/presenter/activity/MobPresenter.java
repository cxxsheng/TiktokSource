package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C09C3;
import X.C09CE;
import X.C1669080tQV;
import X.C1693080u3D;
import X.C1695730u7U;
import X.C16EO;
import X.C1972707hK;
import X.C20092213cj;
import X.C2315108vS;
import X.C23524093n;
import X.C23646098f;
import X.C23668099b;
import X.C2379609Dz;
import X.C500540JdJ;
import X.C870140Xy5;
import Y.AObjectS144S0100000_4;
import android.app.Activity;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationMobHelper;
import com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.MobPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.mob.event.LandscapeErrorMonitorEvent;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class MobPresenter extends LandscapeActivityBasePresenter {
    public String j;
    public PlaybackMode k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11102m;
    public long n;
    public boolean o;
    public long p;
    public int q;
    public long r;
    public long s;
    public final Map<String, Long> g = new LinkedHashMap();
    public final Map<String, Long> h = new LinkedHashMap();
    public float i = 1.0f;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11103t = LazyKt__LazyJVMKt.lazy((MobPresenter$checkPointHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.MobPresenter$checkPointHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MobPresenter$checkPointHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final C09C3 u = new Runnable() { // from class: X.09C3
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Aweme aweme;
            MobPresenter mobPresenter = this.a;
            mobPresenter.r = 0L;
            mobPresenter.s = 60000L;
            String str = mobPresenter.j;
            if (str != null) {
                LandscapeFeedItem landscapeFeedItemKl1 = mobPresenter.V().kl1(str);
                if (landscapeFeedItemKl1 != null && (aweme = landscapeFeedItemKl1.getAweme()) != null) {
                    String str2 = mobPresenter.V().g1;
                    long currentPosition = mobPresenter.V().LLIIJLIL().getVideoInfoProvider().getCurrentPosition();
                    int i = mobPresenter.q;
                    mobPresenter.q = i + 1;
                    EventMapBuilder eventMapBuilderLJIIIZ = C09CE.LJIIIZ(aweme, str2);
                    eventMapBuilderLJIIIZ.appendParam("order", i);
                    eventMapBuilderLJIIIZ.appendParam("is_landscape_status", ProfileManager.VERSION);
                    eventMapBuilderLJIIIZ.appendParam("play_video_method", aweme.getPlaySlideMethod());
                    if (C1693080u3D.LJIIJJI(aweme)) {
                        eventMapBuilderLJIIIZ.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
                        eventMapBuilderLJIIIZ.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
                        eventMapBuilderLJIIIZ.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
                        eventMapBuilderLJIIIZ.appendParam("aweme_album_id", C2378609Dp.LJFF(aweme));
                        eventMapBuilderLJIIIZ.appendParam("aweme_episode_id", C2378609Dp.LJI(aweme));
                        eventMapBuilderLJIIIZ.appendParam("play_time", currentPosition);
                    }
                    C1697090u9g.LJIILJJIL(str2, "video_play_check_point", eventMapBuilderLJIIIZ.builder(), aweme, null);
                }
                mobPresenter.i0();
            }
        }
    };
    public final AObjectS144S0100000_4 v = new AObjectS144S0100000_4(this, 138);
    public final AObjectS144S0100000_4 w = new AObjectS144S0100000_4(this, 139);
    public final AObjectS144S0100000_4 x = new AObjectS144S0100000_4(this, 142);
    public final AObjectS144S0100000_4 y = new AObjectS144S0100000_4(this, 143);
    public final AObjectS144S0100000_4 z = new AObjectS144S0100000_4(this, 141);
    public final AObjectS144S0100000_4 A = new AObjectS144S0100000_4(this, 137);
    public final C870140Xy5 B = new OnUIPlayListener() { // from class: X.0Xy5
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
        public final /* synthetic */ void onBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z);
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
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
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
        public final void onPlayCompleted(String str) {
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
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
        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPause(String str) {
            OnUIPlayListener.CC.$default$onPlayPause(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepare(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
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
        public final /* synthetic */ void onPreparePlay(String str) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPreparePlay(String str, PlayerEvent playerEvent) {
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
        public final /* synthetic */ void onResumePlay(String str) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str);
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

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayCompleted(String str, int i) {
            PlayProgressStruct playProgressStruct;
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
            if (awemeById != null && (playProgressStruct = awemeById.playProgress) != null) {
                playProgressStruct.watchTimes = i;
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPausePlay(String str, PlayerEvent playerEvent) {
            Activity activityActivityNullable = this.a.getQContext().activityNullable();
            if ((activityActivityNullable == null || !activityActivityNullable.isFinishing()) && str != null) {
                MobPresenter mobPresenter = this.a;
                LandscapeFeedItem landscapeFeedItemKl1 = mobPresenter.V().kl1(str);
                mobPresenter.c0(str, landscapeFeedItemKl1);
                mobPresenter.b0(str, landscapeFeedItemKl1);
                mobPresenter.e0();
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            Activity activityActivityNullable = this.a.getQContext().activityNullable();
            if (activityActivityNullable != null && activityActivityNullable.isFinishing()) {
                return;
            }
            MobPresenter mobPresenter = this.a;
            mobPresenter.getClass();
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (!Intrinsics.areEqual(appMonitor.getCurrentActivity(), mobPresenter.getQContext().activityNullable()) && !appMonitor.isAppBackground()) {
                return;
            }
            MobPresenter mobPresenter2 = this.a;
            mobPresenter2.j = str;
            if (str != null) {
                mobPresenter2.V().kl1(str);
                mobPresenter2.m0(null, str);
                mobPresenter2.k0(null, str);
                mobPresenter2.q = 1;
                mobPresenter2.r = 0L;
                mobPresenter2.s = 0L;
                mobPresenter2.i0();
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onResumePlay(String str, PlayerEvent playerEvent) {
            Activity activityActivityNullable = this.a.getQContext().activityNullable();
            if (activityActivityNullable != null && activityActivityNullable.isFinishing()) {
                return;
            }
            MobPresenter mobPresenter = this.a;
            mobPresenter.getClass();
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (!Intrinsics.areEqual(appMonitor.getCurrentActivity(), mobPresenter.getQContext().activityNullable()) && !appMonitor.isAppBackground()) {
                return;
            }
            MobPresenter mobPresenter2 = this.a;
            mobPresenter2.j = str;
            if (str != null) {
                mobPresenter2.V().kl1(str);
                mobPresenter2.m0(null, str);
                mobPresenter2.k0(null, str);
                if (mobPresenter2.q == 0) {
                    mobPresenter2.q = 1;
                    mobPresenter2.r = 0L;
                    mobPresenter2.s = 0L;
                    mobPresenter2.i0();
                    return;
                }
                mobPresenter2.i0();
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
            if (str != null) {
                MobPresenter mobPresenter = this.a;
                LandscapeFeedItem landscapeFeedItemKl1 = mobPresenter.V().kl1(str);
                mobPresenter.c0(str, landscapeFeedItemKl1);
                mobPresenter.b0(str, landscapeFeedItemKl1);
            }
        }
    };

    public final void e0() {
        long jCurrentTimeMillis = this.s - (System.currentTimeMillis() - this.r);
        this.s = jCurrentTimeMillis;
        if (Math.abs(jCurrentTimeMillis) < 1000) {
            this.s = 0L;
        }
        QmiHandler.removeCallbacks2((Handler) this.f11103t.getValue(), this.u);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void a0() {
        C20092213cj.b.LJFF(this.B);
        LifecycleOwnerKt.getLifecycleScope(getQContext().lifecycleOwner()).launchWhenCreated(new MobPresenter$observeBgPlayingStatus$1(this, null));
        U().i.observe(getQContext().lifecycleOwner(), new C23524093n(new ALambdaS888S0100000_4(this, 479)), true);
        U().q.observe(getQContext().lifecycleOwner(), new C23524093n(new ALambdaS888S0100000_4(this, 480)));
        U().l.observe(getQContext().lifecycleOwner(), new C23524093n(new ALambdaS888S0100000_4(this, 481)), true);
    }

    public final void i0() {
        QmiHandler.removeCallbacks2((Handler) this.f11103t.getValue(), this.u);
        long j = this.s;
        if (1 <= j && j < 60000) {
            ((Handler) this.f11103t.getValue()).postDelayed(this.u, this.s);
        } else {
            ((Handler) this.f11103t.getValue()).postDelayed(this.u, 60000L);
            this.s = 60000L;
        }
        this.r = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C20092213cj.b.LJI(this.B);
        QmiHandler.removeCallbacks2((Handler) this.f11103t.getValue(), this.u);
        C23668099b.LIZIZ = null;
        C23668099b.LIZJ = null;
        C23668099b.LIZLLL = null;
        C23668099b.LJ = null;
        V().B.removeObserver(this.v);
        V().u.removeObserver(this.w);
        U().L.removeObserver(this.x);
        U().K.removeObserver(this.z);
        U().M.removeObserver(this.y);
        U().f.removeObserver(this.A);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        this.n = ComplianceServiceProvider.antiAddictionService().getTimingCloseTotalTime() * 1000;
        V().B.observeForever(this.v);
        V().u.observeForever(this.w);
        U().d.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 140), true);
        U().K.observeForever(this.z);
        U().M.observeForever(this.y);
        V().N.observe(getQContext().lifecycleOwner(), new C23524093n(new ALambdaS888S0100000_4(this, 477)), true);
        U().B.observe(getQContext().lifecycleOwner(), new C23524093n(new ALambdaS888S0100000_4(this, 478)));
        U().L.observeForever(this.x);
        U().f.observeForever(this.A);
    }

    public final void f0(int i) {
        String str = this.j;
        if (str != null) {
            LandscapeFeedItem landscapeFeedItemKl1 = V().kl1(str);
            if (this.h.containsKey(str)) {
                b0(str, landscapeFeedItemKl1);
                k0(null, str);
                return;
            }
            LandscapeErrorMonitorEvent landscapeErrorMonitorEvent = new LandscapeErrorMonitorEvent();
            landscapeErrorMonitorEvent.LIZ(V().g1);
            landscapeErrorMonitorEvent.LIZIZ(i);
            landscapeErrorMonitorEvent.LIZJ = "play_time_empty";
            landscapeErrorMonitorEvent.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("group_id", str)));
            landscapeErrorMonitorEvent.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final HashMap<String, String> T(LandscapeFeedItem landscapeFeedItem) {
        String aid;
        String strIl1;
        Aweme aweme;
        HashMap<String, String> mapT = super.T(landscapeFeedItem);
        mapT.put("is_small_window", String.valueOf(C2315108vS.LIZJ(Boolean.valueOf(this.f11102m))));
        if (this.f11102m) {
            String strLIZ = C1669080tQV.LIZ(Integer.valueOf(this.l));
            if (strLIZ == null) {
                strLIZ = "";
            }
            mapT.put("window_size", strLIZ);
            mapT.put("small_window_enter_method", "switch_to_background");
            mapT.put("small_window_type", "landscape");
        }
        long j = this.n;
        if (j > 0) {
            mapT.put("timing_close_time_status", String.valueOf(j));
        }
        if (KeepBgPlayServiceImpl.LJFF().LIZIZ()) {
            C09CE.LJ(V().t4.getValue(), V().u4, V().z, mapT);
        }
        if (landscapeFeedItem != null && landscapeFeedItem.isFirstVideoReported()) {
            strIl1 = "landscape_auto";
        } else {
            LandscapeActivityVM landscapeActivityVMV = V();
            if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            strIl1 = landscapeActivityVMV.il1(aid);
        }
        if (landscapeFeedItem != null) {
            landscapeFeedItem.setFirstVideoReported(false);
        }
        mapT.put("play_method", strIl1);
        return mapT;
    }

    public final void k0(Long l, String str) {
        long jCurrentTimeMillis;
        if (!this.h.containsKey(str)) {
            Map<String, Long> map = this.h;
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            map.put(str, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public final void m0(Long l, String str) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        if (!this.g.containsKey(str)) {
            Map<String, Long> map = this.g;
            if (l != null) {
                jCurrentTimeMillis2 = l.longValue();
            } else {
                jCurrentTimeMillis2 = System.currentTimeMillis();
            }
            map.put(str, Long.valueOf(jCurrentTimeMillis2));
        }
        Lazy lazy = SubtitleAndTranslationMobHelper.LIZ;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        SubtitleAndTranslationMobHelper.LIZJ(jCurrentTimeMillis, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v3 */
    public final void d0(Long l, boolean z) {
        String aid;
        ?? IsFirst;
        Aweme awemeById;
        String string;
        String string2;
        MixStatisStruct mixStatisStruct;
        String string3;
        LandscapeListData inputListData;
        List<Aweme> list;
        Aweme aweme;
        long jElapsedRealtime;
        if (z) {
            if (l != null) {
                jElapsedRealtime = l.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            this.p = jElapsedRealtime;
            return;
        }
        if (this.p <= 0) {
            return;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.p;
        if (jElapsedRealtime2 < 0) {
            return;
        }
        this.p = 0L;
        LandscapeActivityVM landscapeActivityVMV = V();
        String str = landscapeActivityVMV.g1;
        String str2 = landscapeActivityVMV.C1;
        String str3 = landscapeActivityVMV.p1;
        ILandscapeDataSource iLandscapeDataSource = landscapeActivityVMV.j;
        if (iLandscapeDataSource != null && (inputListData = iLandscapeDataSource.getInputListData()) != null && (list = inputListData.LIZ) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        LandscapeFeedItem landscapeFeedItem = landscapeActivityVMV.A;
        if (landscapeFeedItem != null) {
            IsFirst = landscapeFeedItem.isFirst();
        } else {
            IsFirst = 0;
        }
        String value = landscapeActivityVMV.B.getValue();
        String str4 = landscapeActivityVMV.P3;
        String str5 = landscapeActivityVMV.V3;
        boolean z2 = landscapeActivityVMV.T2;
        HashMap<String, String> mapT = T(landscapeActivityVMV.A);
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI == null || (awemeById = iAwemeServiceLJIJI.getAwemeById(value)) == null) {
            return;
        }
        ?? eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("aweme_type", awemeById.getAwemeType());
        String str6 = "";
        if (aid == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("ancestor_group_id", aid);
        eventMapBuilder.appendParam("group_id", C1695730u7U.LJJI(awemeById));
        eventMapBuilder.appendParam("duration", jElapsedRealtime2);
        eventMapBuilder.appendParam("ancestor_enter_from", str3);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilder.appendParam("enter_landscape_method", str2);
        Integer num = C23668099b.LIZIZ;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        eventMapBuilder.appendParamIfNotNull("rotate_angle_xy", string);
        Integer num2 = C23668099b.LIZLLL;
        if (num2 != null) {
            string2 = num2.toString();
        } else {
            string2 = null;
        }
        eventMapBuilder.appendParamIfNotNull("rotate_angle_z", string2);
        eventMapBuilder.appendParam("is_fake_landscape", LongerVideoSizeUtils.LIZ(awemeById) ? 1 : 0);
        eventMapBuilder.appendParam("is_landscape_first", IsFirst);
        eventMapBuilder.appendParam("is_from_pinchview", z2 ? 1 : 0);
        eventMapBuilder.appendParamIfNotNull("feed_author_id", str5);
        eventMapBuilder.appendParamIfNotNull("feed_group_id", str4);
        eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(awemeById.getRequestId()));
        String mixId = awemeById.getMixId();
        if (mixId == null) {
            mixId = "";
        }
        eventMapBuilder.appendParam("compilation_id", mixId);
        MixStruct mixInfo = awemeById.getMixInfo();
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null && (string3 = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
            str6 = string3;
        }
        eventMapBuilder.appendParam("compilation_order", str6);
        eventMapBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(awemeById));
        eventMapBuilder.appendParam("episode_type", C1695730u7U.LJJ(awemeById));
        eventMapBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(awemeById));
        eventMapBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(awemeById));
        eventMapBuilder.appendParam(mapT);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_mode_stay_time", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logStayTime", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/HashMap;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b0(java.lang.String r27, com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r28) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.MobPresenter.b0(java.lang.String, com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem):void");
    }

    public final void c0(String str, LandscapeFeedItem landscapeFeedItem) {
        float currentPosition;
        String str2;
        String str3;
        int iIntValue;
        String string;
        String string2;
        int i;
        String str4;
        String string3;
        MixStatisStruct mixStatisStruct;
        if (landscapeFeedItem == null) {
            LandscapeErrorMonitorEvent landscapeErrorMonitorEvent = new LandscapeErrorMonitorEvent();
            landscapeErrorMonitorEvent.LIZ(V().g1);
            landscapeErrorMonitorEvent.LIZIZ(BuildConfig.VERSION_CODE);
            landscapeErrorMonitorEvent.LIZJ = "play_time_empty";
            landscapeErrorMonitorEvent.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("group_id", str)));
            landscapeErrorMonitorEvent.LIZLLL();
            return;
        }
        Long l = (Long) ((LinkedHashMap) this.g).get(str);
        if (l != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
            this.g.remove(str);
            if (ICastService.LIZ.getInstance().LJIIIZ(V().getCurrentAweme(), V().y1, true)) {
                LandscapeErrorMonitorEvent landscapeErrorMonitorEvent2 = new LandscapeErrorMonitorEvent();
                landscapeErrorMonitorEvent2.LIZ(V().g1);
                landscapeErrorMonitorEvent2.LIZIZ(10008);
                landscapeErrorMonitorEvent2.LIZJ = "play_time_empty";
                landscapeErrorMonitorEvent2.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("group_id", str)));
                landscapeErrorMonitorEvent2.LIZLLL();
                return;
            }
            long j = 0;
            if (Long.valueOf(V().LLIIJLIL().getVideoInfoProvider().getDuration()).longValue() != 0) {
                currentPosition = r8.getVideoInfoProvider().getCurrentPosition() / r6.longValue();
            } else {
                currentPosition = 0.0f;
            }
            Aweme aweme = landscapeFeedItem.getAweme();
            if (aweme != null) {
                HashMap<String, String> mapT = T(landscapeFeedItem);
                PlayProgressStruct playProgressStruct = aweme.playProgress;
                if (playProgressStruct != null) {
                    j = playProgressStruct.playProgress;
                }
                mapT.put("end_moment", String.valueOf(j));
                if (C23646098f.LIZ()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                mapT.put("is_subtitle_open", str2);
                Lazy lazy = SubtitleAndTranslationMobHelper.LIZ;
                mapT.put("subtitle_duration", String.valueOf(SubtitleAndTranslationMobHelper.LIZ(aweme.getAid())));
                String str5 = V().g1;
                String enterMethod = V().il1(aweme.getAid());
                String str6 = V().C1;
                if (aweme.isCopyRightLongVideo() && V().u1.length() > 0) {
                    str3 = V().u1;
                } else {
                    str3 = V().p1;
                }
                boolean zIsFirst = landscapeFeedItem.isFirst();
                Integer value = V().V0.getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                String feedGroupId = landscapeFeedItem.getFeedGroupId();
                String feedAuthorId = landscapeFeedItem.getFeedAuthorId();
                String compilationPlayScene = landscapeFeedItem.getCompilationPlayScene();
                String compilationPlayMethod = landscapeFeedItem.getCompilationPlayMethod();
                String str7 = V().b;
                String str8 = V().c;
                HashMap<String, String> map = V().G2;
                Float fValueOf = Float.valueOf(currentPosition);
                boolean zIsAutoPlay = landscapeFeedItem.isAutoPlay();
                boolean z = V().T2;
                int i2 = V().g;
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", str5);
                eventMapBuilder.appendParam("enter_method", enterMethod);
                ILongVideoPlusService.LIZ.getClass();
                eventMapBuilder.appendParam((Map<? extends String, ? extends String>) ILongVideoPlusService.Companion.LIZ().LJIJJ(null, aweme, str5));
                eventMapBuilder.appendParam(C500540JdJ.LIZIZ.LIZIZ(aweme, str5));
                eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
                eventMapBuilder.appendParam("group_id", aweme.getAid());
                eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
                String str9 = "";
                if (str6 == null) {
                    str6 = "";
                }
                eventMapBuilder.appendParam("enter_landscape_method", str6);
                Integer num = C23668099b.LIZIZ;
                if (num != null) {
                    string = num.toString();
                } else {
                    string = null;
                }
                eventMapBuilder.appendParamIfNotNull("rotate_angle_xy", string);
                Integer num2 = C23668099b.LIZLLL;
                if (num2 != null) {
                    string2 = num2.toString();
                } else {
                    string2 = null;
                }
                eventMapBuilder.appendParamIfNotNull("rotate_angle_z", string2);
                eventMapBuilder.appendParamIfNotNull("feed_group_id", feedGroupId);
                eventMapBuilder.appendParamIfNotNull("feed_author_id", feedAuthorId);
                eventMapBuilder.appendParamIfNotNull("compilation_play_scene", compilationPlayScene);
                eventMapBuilder.appendParamIfNotNull("compilation_play_method", compilationPlayMethod);
                eventMapBuilder.appendParam("duration", jCurrentTimeMillis);
                if (iIntValue > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                eventMapBuilder.appendParam("is_split_status", i);
                eventMapBuilder.appendParamIfNotNull("split_type", C09CE.LJIIIIZZ(Integer.valueOf(iIntValue)));
                eventMapBuilder.appendParam("ancestor_enter_from", str3);
                eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
                eventMapBuilder.appendParam("is_fake_landscape", LongerVideoSizeUtils.LIZ(aweme) ? 1 : 0);
                eventMapBuilder.appendParam("is_landscape_status", 1);
                eventMapBuilder.appendParam("is_landscape_first", C2315108vS.LIZJ(Boolean.valueOf(zIsFirst)));
                String mixId = aweme.getMixId();
                if (mixId == null) {
                    mixId = "";
                }
                eventMapBuilder.appendParam("compilation_id", mixId);
                eventMapBuilder.appendParam("g_duration", C16EO.LJ(aweme));
                if (zIsAutoPlay) {
                    str4 = "auto";
                } else {
                    str4 = LiveAudienceAvatarConfig.DEFAULT;
                }
                eventMapBuilder.appendParam("play_mode", str4);
                eventMapBuilder.appendParam("previous_page", str3);
                MixStruct mixInfo = aweme.getMixInfo();
                if (mixInfo == null || (mixStatisStruct = mixInfo.statis) == null || (string3 = Long.valueOf(mixStatisStruct.currentEpisode).toString()) == null) {
                    string3 = "";
                }
                eventMapBuilder.appendParam("compilation_order", string3);
                eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) C2379609Dz.LJFF(aweme));
                C09CE.LIZ(eventMapBuilder, aweme);
                C09CE.LIZIZ(aweme, str5, eventMapBuilder);
                C09CE.LIZJ(aweme, str5, eventMapBuilder);
                if (C1693080u3D.LJIIJJI(aweme)) {
                    if (str7 != null) {
                        str9 = str7;
                    }
                    eventMapBuilder.appendParam("parent_group_id", str9);
                }
                C09CE.LIZLLL(eventMapBuilder, aweme);
                if (Intrinsics.areEqual(str8, "2")) {
                    eventMapBuilder.appendParam("is_xigua_source", ProfileManager.VERSION);
                }
                if (landscapeFeedItem.isFromMediumChannelPage()) {
                    MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo_detail", eventMapBuilder);
                    eventMapBuilder.appendParam("is_first_video", Boolean.valueOf(landscapeFeedItem.isFirst()));
                }
                if (!TextUtils.isEmpty(String.valueOf(eventMapBuilder.builder().get("card_type"))) && i2 >= 0) {
                    eventMapBuilder.appendParam("show_order", i2);
                }
                eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
                eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) mapT);
                eventMapBuilder.appendParam("percentage", fValueOf);
                eventMapBuilder.appendParam("is_from_pinchview", C2315108vS.LIZJ(Boolean.valueOf(z)));
                eventMapBuilder.appendParam("is_model_from_local_cache", C2315108vS.LIZJ(Boolean.valueOf(landscapeFeedItem.getFromCache())));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("play_time", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logVideoPlayTime", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/Float;ZZLjava/util/HashMap;Lcom/ss/android/ugc/aweme/longervideo/landscape/model/LandscapeFeedItem;I)V", "0");
                return;
            }
            return;
        }
        LandscapeErrorMonitorEvent landscapeErrorMonitorEvent3 = new LandscapeErrorMonitorEvent();
        landscapeErrorMonitorEvent3.LIZ(V().g1);
        landscapeErrorMonitorEvent3.LIZIZ(10001);
        landscapeErrorMonitorEvent3.LIZJ = "play_time_empty";
        landscapeErrorMonitorEvent3.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("group_id", str)));
        landscapeErrorMonitorEvent3.LIZLLL();
    }
}
