package com.ss.android.ugc.aweme.player;

import X.C2194441Ann;
import X.C2194471Anq;
import X.C2194481Anr;
import X.C2194501Ant;
import X.C2195541ApZ;
import X.C2195551Apa;
import X.C2195711Apq;
import X.C2199081AvH;
import X.C2199881AwZ;
import X.InterfaceC2192231AkE;
import X.InterfaceC2195421ApN;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceEvent;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.preload.PreloadService;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.risk.RiskInfoUpdateService;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService;
import com.ss.android.ugc.aweme.musicdsp.MDAweme;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musiclist.player.playerservice.MusicListBackgroundPlayableControllerService;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.MusicPlayerService;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.plugin.AudioFocusControllerService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPlayActionReportService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPreloadService;
import com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService;
import com.ss.android.ugc.aweme.player.plugin.mediasession.MusicMediaSessionService;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.MediaType;
import com.ss.android.ugc.aweme.player.queue.MusicQueueService;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ttvideoengine.utils.Error;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class MusicPlayerServiceProvider implements IMusicPlayerServiceProvider {
    public static MusicPlayerServiceProvider LJIJ() {
        return new MusicPlayerServiceProvider();
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final C2194501Ant LIZ() {
        return new C2194501Ant();
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final C2195711Apq LIZJ() {
        return new C2195711Apq();
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final PreloadService LJFF() {
        return new PreloadService();
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final C2194441Ann LJII() {
        return new C2194441Ann();
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final MusicQueueService LJIIJ() {
        return new MusicQueueService();
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final AudioEventLoggerService LJIILIIL() {
        return new AudioEventLoggerService(null);
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final C2194481Anr LJIILJJIL() {
        return new C2194481Anr();
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final MusicListBackgroundPlayableControllerService LJIILL() {
        return new MusicListBackgroundPlayableControllerService();
    }

    public static IMusicPlayerServiceProvider LJIIZILJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicPlayerServiceProvider.class, false);
        if (serviceFromMap != null) {
            return (IMusicPlayerServiceProvider) serviceFromMap;
        }
        return new MusicPlayerServiceProvider();
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final ILunaPreloadService LJIIIIZZ() {
        ILunaPreloadService iLunaPreloadServiceLIZLLL;
        IDspPluginGlueService iDspPluginGlueService = (IDspPluginGlueService) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IDspPluginGlueService.class));
        if (iDspPluginGlueService != null && (iLunaPreloadServiceLIZLLL = iDspPluginGlueService.LIZLLL()) != null) {
            return iLunaPreloadServiceLIZLLL;
        }
        return new ILunaPreloadService() { // from class: X.1Aq4
            @Override // X.InterfaceC2199861AwX
            public final void onUnRegister() {
            }

            @Override // X.InterfaceC2199861AwX
            public final void onRegister(String namespace) {
                Intrinsics.checkNotNullParameter(namespace, "namespace");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final MusicPlayerService LJ(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new MusicPlayerService(appContext, new C2199081AvH());
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final AudioFocusControllerService LIZLLL(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Context applicationContext = appContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new AudioFocusControllerService(applicationContext, false);
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final ILunaPlayActionReportService LJIIIZ(PageContext pageContext) {
        ILunaPlayActionReportService iLunaPlayActionReportServiceLIZJ;
        IDspPluginGlueService iDspPluginGlueService = (IDspPluginGlueService) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IDspPluginGlueService.class));
        if (iDspPluginGlueService != null && (iLunaPlayActionReportServiceLIZJ = iDspPluginGlueService.LIZJ(pageContext)) != null) {
            return iLunaPlayActionReportServiceLIZJ;
        }
        return new ILunaPlayActionReportService() { // from class: X.1Aq3
            @Override // X.InterfaceC2199861AwX
            public final void onUnRegister() {
            }

            @Override // X.InterfaceC2199861AwX
            public final void onRegister(String namespace) {
                Intrinsics.checkNotNullParameter(namespace, "namespace");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final MusicMediaSessionService LJIIL(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Context applicationContext = appContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new MusicMediaSessionService(applicationContext);
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final InterfaceC2195421ApN LIZIZ(boolean z) {
        InterfaceC2195421ApN interfaceC2195421ApNLJI;
        if (z) {
            IDspPluginGlueService iDspPluginGlueService = (IDspPluginGlueService) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IDspPluginGlueService.class));
            if (iDspPluginGlueService != null && (interfaceC2195421ApNLJI = iDspPluginGlueService.LJI()) != null) {
                return interfaceC2195421ApNLJI;
            }
            return new RiskInfoUpdateService();
        }
        return new RiskInfoUpdateService();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1ApZ] */
    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final C2195541ApZ LJIIJJI(final HashMap map, final PageContext pageContext) {
        return new C2195551Apa(map, pageContext) { // from class: X.1ApZ
            public final PageContext c;
            public long d;
            public PlaybackState e = PlaybackState.PLAYBACK_STATE_STOPPED;
            public long f;
            public boolean g;
            public C2194581Ao1 h;

            @Override // X.C2195551Apa, com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                super.onAppBackground();
                if (this.e.isPlayingState()) {
                    this.b.LIZLLL();
                }
            }

            @Override // X.C2195551Apa, com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                super.onAppForeground();
                if (this.e.isPlayingState()) {
                    this.b.LIZLLL();
                }
            }

            @Override // X.C2195551Apa, X.C2195731Aps, X.InterfaceC2199861AwX
            public final void onUnRegister() {
                super.onUnRegister();
                IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
                if (iMusicQueueListenerRegistry != null) {
                    iMusicQueueListenerRegistry.removeMusicQueueListener(this);
                }
            }

            @Override // X.InterfaceC2199061AvF
            public final void onRenderStart() {
                Integer numValueOf;
                int i;
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (jUptimeMillis - this.f >= 200 && !this.g) {
                    this.f = jUptimeMillis;
                    this.g = true;
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - this.b.LIZIZ().LIZ;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("duration", jUptimeMillis2);
                    InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
                    if (interfaceC2194661Ao9 != null) {
                        numValueOf = Integer.valueOf(interfaceC2194661Ao9.LIZJ());
                    } else {
                        numValueOf = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("play_bitrate", numValueOf);
                    eventMapBuilderNewBuilder.appendParam("internet_speed", C20049013Px.LIZLLL());
                    eventMapBuilderNewBuilder.appendParam("is_background", ActivityStack.isAppBackGround() ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("is_first_music", !this.b.LIZJ().LJFF ? 1 : 0);
                    C2194581Ao1 c2194581Ao1 = this.h;
                    if (c2194581Ao1 != null && !c2194581Ao1.isErrorRetry()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_error_retry", i ^ 1);
                    InterfaceC2195631Api interfaceC2195631Api = this.b.LIZIZ().LJ;
                    if (interfaceC2195631Api == null) {
                        eventMapBuilderNewBuilder.appendParam("cache_size", 0);
                    } else {
                        eventMapBuilderNewBuilder.appendParam("cache_size", interfaceC2195631Api.getCacheSize());
                        eventMapBuilderNewBuilder.appendParam("cache_quality", interfaceC2195631Api.LIZ().getQuality());
                        eventMapBuilderNewBuilder.appendParam("cache_reason", interfaceC2195631Api.getReason().getReason());
                    }
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    LJJJLL(eventMapBuilderNewBuilder);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("music_performance_media_play_quality", mapBuilder, "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "logPlayQuality", "()V", "0");
                    LJJJLIIL("music_performance_media_play_quality: " + mapBuilder);
                    if (!this.b.LIZJ().LJFF) {
                        long jUptimeMillis3 = SystemClock.uptimeMillis() - this.b.LIZJ().LJ;
                        long jUptimeMillis4 = SystemClock.uptimeMillis() - this.d;
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("feed_total", jUptimeMillis3);
                        eventMapBuilderNewBuilder2.appendParam("render_duration", jUptimeMillis4);
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                        LJJJLL(eventMapBuilderNewBuilder2);
                        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_performance_first_frame", mapBuilder2, "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "logFirstFeedShowTimeV3", "()V", "0");
                        this.b.LIZJ().LJFF = true;
                        LJJJLIIL("music_performance_first_frame: " + mapBuilder2);
                    }
                }
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlayableChanged(C2194581Ao1 playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
                this.b.LIZIZ().LJ = playable.getCacheInfo();
            }

            @Override // X.InterfaceC2199061AvF
            public final void onLoadStateChanged(LoadingState loadingState) {
                Intrinsics.checkNotNullParameter(loadingState, "loadingState");
                int i = C1364550lVK.LIZ[loadingState.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.b.LIZIZ().LIZIZ = SystemClock.uptimeMillis();
                        return;
                    }
                    return;
                }
                LJJJZ(PerformanceEvent.BlockReason.play_resume);
            }

            @Override // X.C2195551Apa, X.C2195731Aps, X.InterfaceC2199861AwX
            public final void onRegister(String namespace) {
                Intrinsics.checkNotNullParameter(namespace, "namespace");
                super.onRegister(namespace);
                IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
                if (iMusicQueueListenerRegistry != null) {
                    iMusicQueueListenerRegistry.addMusicQueueListener(this);
                }
                this.b.LIZJ().LJ = SystemClock.uptimeMillis();
            }

            public final void LJJJZ(PerformanceEvent.BlockReason blockReason) {
                if (this.b.LIZIZ().LIZIZ <= 0) {
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis() - this.b.LIZIZ().LIZIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("duration", jUptimeMillis);
                eventMapBuilderNewBuilder.appendParam("is_background", ActivityStack.isAppBackGround() ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, blockReason);
                InterfaceC2195631Api interfaceC2195631Api = this.b.LIZIZ().LJ;
                if (interfaceC2195631Api == null) {
                    eventMapBuilderNewBuilder.appendParam("cache_size", 0);
                } else {
                    eventMapBuilderNewBuilder.appendParam("cache_size", interfaceC2195631Api.getCacheSize());
                }
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                LJJJLL(eventMapBuilderNewBuilder);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("music_performance_media_block", mapBuilder, "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "logBlock", "(Lcom/ss/android/ugc/aweme/dsp/playerservice/controller/plugin/performanceevent/PerformanceEvent$BlockReason;)V", "0");
                LJJJLIIL("music_performance_media_block: " + mapBuilder);
                this.b.LIZIZ().LIZIZ = 0L;
            }

            @Override // X.InterfaceC2199061AvF
            public final void onError(C2195581Apd errorCode) {
                String str;
                MDAweme aweme;
                Video video;
                MDMusic music;
                MDLunaDataSource mDLunaDataSource;
                long jLongValue;
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("is_background", ActivityStack.isAppBackGround() ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("error_code", errorCode.LIZ);
                eventMapBuilderNewBuilder.appendParam("player_error_code", errorCode.LIZ);
                eventMapBuilderNewBuilder.appendParam("player_error_inner_code", errorCode.LIZIZ);
                int i = errorCode.LIZ;
                if (i != -1 && i != -2) {
                    str = "player";
                } else {
                    str = "biz";
                }
                eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, str);
                eventMapBuilderNewBuilder.appendParam("play_started", this.g ? 1 : 0);
                C2194581Ao1 c2194581Ao1 = this.h;
                if ((c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) != null) {
                    Long playerInfoExpireTimeDelegate = mDLunaDataSource.getLunaOriginData().getPlayerInfoExpireTimeDelegate();
                    if (playerInfoExpireTimeDelegate != null) {
                        jLongValue = playerInfoExpireTimeDelegate.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    eventMapBuilderNewBuilder.appendParam("expire_time", jLongValue);
                    eventMapBuilderNewBuilder.appendParam("current_server_time", C102S.LIZIZ());
                    eventMapBuilderNewBuilder.appendParam("is_expired", Boolean.valueOf(mDLunaDataSource.getLunaOriginData().getPlayerInfoIsExpiredDelegate()));
                }
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                LJJJLL(eventMapBuilderNewBuilder);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("music_performance_media_play_failed", mapBuilder, "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "logPlayFailed", "(Lcom/ss/android/ugc/aweme/player/player/ErrorCode;)V", "0");
                LJJJLIIL("music_performance_media_play_failed: " + mapBuilder);
                try {
                    C2194581Ao1 c2194581Ao12 = this.h;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("error_code", errorCode.LIZ);
                    jSONObject.put("inner_code", errorCode.LIZIZ);
                    Object obj = errorCode.LJ;
                    if (obj != null) {
                        if (obj instanceof Error) {
                            jSONObject.put("error_msg", ((Error) obj).domain + ((Error) obj).description + errorCode.LIZJ);
                        } else {
                            jSONObject.put("error_msg", errorCode.LIZJ);
                        }
                    }
                    if (c2194581Ao12 != null) {
                        long jLongValue2 = 0;
                        if (!(c2194581Ao12 instanceof MDLunaDataSource)) {
                            if (c2194581Ao12 instanceof C2194521Anv) {
                                if (c2194581Ao12.getMediaType() == MediaType.AUDIO) {
                                    MDMediaStruct mDMediaStruct = ((C2194521Anv) c2194581Ao12).LIZ;
                                    if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null) {
                                        jLongValue2 = music.getCdnUrlExpired();
                                    }
                                    jSONObject.put("cdn_url_expired", jLongValue2);
                                } else if (c2194581Ao12.getMediaType() == MediaType.VIDEO) {
                                    MDMediaStruct mDMediaStruct2 = ((C2194521Anv) c2194581Ao12).LIZ;
                                    if (mDMediaStruct2 != null && (aweme = mDMediaStruct2.getAweme()) != null && (video = aweme.getVideo()) != null) {
                                        jLongValue2 = video.cdnUrlExpired;
                                    }
                                    jSONObject.put("cdn_url_expired", jLongValue2);
                                }
                            }
                        } else {
                            Long playerInfoExpireTimeDelegate2 = ((MDLunaDataSource) c2194581Ao12).getLunaOriginData().getPlayerInfoExpireTimeDelegate();
                            if (playerInfoExpireTimeDelegate2 != null) {
                                jLongValue2 = playerInfoExpireTimeDelegate2.longValue();
                            }
                            jSONObject.put("cdn_url_expired", jLongValue2);
                        }
                        jSONObject.put("play_uri", c2194581Ao12.getPlayUri());
                        List<String> playUrl = c2194581Ao12.getPlayUrl();
                        if (playUrl != null && (!playUrl.isEmpty())) {
                            jSONObject.put("play_url", playUrl.get(0));
                        }
                        InterfaceC2195631Api cacheInfo = c2194581Ao12.getCacheInfo();
                        if (cacheInfo != null) {
                            jSONObject.put("cache_key", cacheInfo.getKey());
                        }
                    }
                    ApmAgent.monitorEvent("music_player_error", jSONObject, null, null);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla12.con2.plu.per27.per28", "mopler", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackStateChanged(PlaybackState currentState) {
                long duration;
                long duration2;
                float f;
                int i;
                C18RH c18rhLJIIIIZZ;
                C2194581Ao1 current;
                String str;
                C18RH c18rhLJIIIIZZ2;
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                int i2 = C1216610hei.LIZ[currentState.ordinal()];
                String str2 = null;
                long currentPlaybackTime = 0;
                int i3 = 1;
                if (i2 != 1) {
                    if (i2 == 2) {
                        InterfaceC2195751Apu interfaceC2195751Apu = (InterfaceC2195751Apu) getService(InterfaceC2194661Ao9.class);
                        if (interfaceC2195751Apu != null && (c18rhLJIIIIZZ2 = interfaceC2195751Apu.LJIIIIZZ()) != null) {
                            str = c18rhLJIIIIZZ2.LIZ;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(str, "STOP_FROM_PAGE_EXIT")) {
                            PerformanceEvent performanceEvent = this.b;
                            performanceEvent.getClass();
                            LJJJLZIJ(SystemClock.uptimeMillis() - performanceEvent.LIZJ().LIZLLL);
                        }
                    }
                } else if (this.b.LIZJ().LIZLLL == 0) {
                    this.b.LIZJ().LIZLLL = SystemClock.uptimeMillis();
                }
                int i4 = C1364550lVK.LIZIZ[currentState.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 == 5) {
                                    LJJJZ(PerformanceEvent.BlockReason.play_error);
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                if (!this.e.isPlayingState()) {
                                    this.b.LJ();
                                }
                                this.b.LIZLLL();
                                long j = this.b.LIZIZ().LIZLLL;
                                this.b.getClass();
                                if (100 <= j && j < 86400000) {
                                    InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
                                    if (interfaceC2194661Ao9 != null) {
                                        duration = interfaceC2194661Ao9.getDuration();
                                    } else {
                                        duration = 0;
                                    }
                                    InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
                                    if (interfaceC2194751AoI != null && (current = interfaceC2194751AoI.getCurrent()) != null) {
                                        duration2 = current.getDuration();
                                    } else {
                                        duration2 = 0;
                                    }
                                    if (duration > 0) {
                                        duration2 = duration;
                                    }
                                    if (duration2 == 0) {
                                        f = 0.0f;
                                    } else {
                                        f = j / duration2;
                                    }
                                    InterfaceC2195751Apu interfaceC2195751Apu2 = (InterfaceC2195751Apu) getService(InterfaceC2194661Ao9.class);
                                    if (interfaceC2195751Apu2 != null && (c18rhLJIIIIZZ = interfaceC2195751Apu2.LJIIIIZZ()) != null) {
                                        str2 = c18rhLJIIIIZZ.LIZ;
                                    }
                                    if (!Intrinsics.areEqual(str2, "STOP_FROM_BACKGROUND_CHANGED") && ActivityStack.isAppBackGround()) {
                                        i = 1;
                                    } else {
                                        i = 0;
                                    }
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("is_background", i);
                                    eventMapBuilderNewBuilder.appendParam("duration", j);
                                    String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                                    eventMapBuilderNewBuilder.appendParam("duration_pct", str3);
                                    InterfaceC2194661Ao9 interfaceC2194661Ao92 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
                                    if (interfaceC2194661Ao92 != null) {
                                        currentPlaybackTime = interfaceC2194661Ao92.getCurrentPlaybackTime();
                                    }
                                    if (Math.abs(currentPlaybackTime - duration) >= 200) {
                                        i3 = 0;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("is_complete", i3);
                                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                                    LJJJLL(eventMapBuilderNewBuilder);
                                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("music_performance_media_finished", mapBuilder, "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "logFinish", "()V", "0");
                                    LJJJLIIL("music_performance_media_finished: " + mapBuilder);
                                } else {
                                    LJJJLIIL("total duration is illegal(" + j + "), ignore this audio_finish event.");
                                }
                                LJJJZ(PerformanceEvent.BlockReason.play_shift);
                            }
                        } else if (this.e.isPlayingState()) {
                            this.b.LIZLLL();
                        }
                    } else {
                        this.b.LJ();
                    }
                } else {
                    this.b.LIZIZ().LIZ = SystemClock.uptimeMillis();
                    this.b.LJ();
                }
                this.e = currentState;
            }

            {
                this.c = pageContext;
            }

            @Override // X.C2195551Apa, com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
            public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
                C2194581Ao1 c2194581Ao12;
                String id;
                MDLunaDataSource mDLunaDataSource;
                PlayMode playMode;
                InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
                DspPlaylist dspPlaylist;
                super.onCurrentDataSourceChanged(c2194581Ao1, c18rh);
                if (c2194581Ao1 == null) {
                    return;
                }
                String str = null;
                if ((c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) != null) {
                    Map map2 = (Map) this.b.LIZJ.getValue();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    IDspPluginGlueService iDspPluginGlueService = (IDspPluginGlueService) ServiceManagerExt.getOrDefault((KClass<C2194201AnP>) Reflection.getOrCreateKotlinClass(IDspPluginGlueService.class), C2194201AnP.LIZ);
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
                    if (interfaceC2194751AoI == null || (playMode = interfaceC2194751AoI.getPlayMode()) == null) {
                        playMode = PlayMode.LIST_LOOP;
                    }
                    Boolean bool = Boolean.TRUE;
                    InterfaceC2194751AoI interfaceC2194751AoI2 = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
                    if (interfaceC2194751AoI2 != null) {
                        interfaceC2195061AonLJIILIIL = interfaceC2194751AoI2.LJIILIIL();
                    } else {
                        interfaceC2195061AonLJIILIIL = null;
                    }
                    if ((interfaceC2195061AonLJIILIIL instanceof DspPlaylist) && (dspPlaylist = (DspPlaylist) interfaceC2195061AonLJIILIIL) != null) {
                        str = dspPlaylist.LJII;
                    }
                    iDspPluginGlueService.LJIIIIZZ(eventMapBuilderNewBuilder, mDLunaDataSource, playMode, bool, str);
                    PageContext pageContext2 = this.c;
                    if (pageContext2 != null) {
                        iDspPluginGlueService.LJ(eventMapBuilderNewBuilder, pageContext2);
                    }
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    map2.putAll(mapBuilder);
                } else {
                    ((Map) this.b.LIZJ.getValue()).clear();
                }
                if (!this.g && (c2194581Ao12 = this.h) != null && !Intrinsics.areEqual(c2194581Ao12, c2194581Ao1)) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    C2194581Ao1 c2194581Ao13 = this.h;
                    if (c2194581Ao13 == null || (id = c2194581Ao13.getId()) == null) {
                        id = "";
                    }
                    eventMapBuilderNewBuilder2.appendParam("prev_music_id", id);
                    eventMapBuilderNewBuilder2.appendParam("play_start_duration", SystemClock.uptimeMillis() - this.d);
                    eventMapBuilderNewBuilder2.appendParam("is_background", ActivityStack.isAppBackGround() ? 1 : 0);
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                    LJJJLL(eventMapBuilderNewBuilder2);
                    Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("music_performance_switch_before_start", mapBuilder2, "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "logSwitchBeforeStart", "()V", "0");
                    LJJJLIIL("music_performance_switch_before_start: " + mapBuilder2);
                }
                this.h = c2194581Ao1;
                C2195611Apg c2195611ApgLIZIZ = this.b.LIZIZ();
                c2195611ApgLIZIZ.LIZ = 0L;
                c2195611ApgLIZIZ.LIZIZ = 0L;
                c2195611ApgLIZIZ.LIZLLL = 0L;
                c2195611ApgLIZIZ.LIZJ = 0L;
                this.e = PlaybackState.PLAYBACK_STATE_STOPPED;
                this.d = SystemClock.uptimeMillis();
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam("is_background", Boolean.valueOf(ActivityStack.isAppBackGround()));
                eventMapBuilderNewBuilder3.appendParam("is_first_music", !this.b.LIZJ().LJFF ? 1 : 0);
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder3);
                LJJJLL(eventMapBuilderNewBuilder3);
                Map<String, String> mapBuilder3 = eventMapBuilderNewBuilder3.builder();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("music_performance_media_request", mapBuilder3, "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceLoggerService", "logVideoRequest", "()V", "0");
                LJJJLIIL("music_performance_media_request: " + mapBuilder3);
                this.b.LJ();
                this.g = false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final AudioFocusControllerService LJIILLIIL(Context appContext, boolean z) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Context applicationContext = appContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new AudioFocusControllerService(applicationContext, z);
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider
    public final InterfaceC2192231AkE LJI(HashMap<String, String> map, boolean z, PageContext pageContext) {
        InterfaceC2192231AkE interfaceC2192231AkELJFF;
        if (z) {
            IDspPluginGlueService iDspPluginGlueService = (IDspPluginGlueService) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IDspPluginGlueService.class));
            if (iDspPluginGlueService != null && (interfaceC2192231AkELJFF = iDspPluginGlueService.LJFF(map, pageContext)) != null) {
                return interfaceC2192231AkELJFF;
            }
            return new C2194471Anq(map);
        }
        return new C2194471Anq(map);
    }
}
