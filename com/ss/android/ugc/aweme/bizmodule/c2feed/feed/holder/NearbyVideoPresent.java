package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder;

import X.C09DR;
import X.C1002310c54;
import X.C1006140cBF;
import X.C16EO;
import X.C20106213ez;
import X.C972830bJW;
import X.C980760bWJ;
import X.C985020bdB;
import X.C985910bec;
import X.C997340bx3;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1685070tqI;
import X.InterfaceC1689750txq;
import X.InterfaceC20093313cu;
import X.InterfaceC20176913qO;
import X.InterfaceC997150bwk;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.NearbyC2CardMobUtilsOpt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2SearchPlayProgressSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.PlayProgressConfig;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS40S0010000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class NearbyVideoPresent extends OBasePlayerPresenter implements InterfaceC1689750txq, InterfaceC20176913qO {
    public static final /* synthetic */ int l = 0;
    public final InterfaceC997150bwk b;
    public final NearbyPageType c;
    public final C985910bec d;
    public final INearbyC2PlayStateListener e;
    public boolean f;
    public FrameLayout g;
    public long h;
    public boolean i;
    public NearbyC2CardData j;
    public C980760bWJ k;

    @Override // X.InterfaceC1689750txq
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJJZZIII(boolean z) {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJLLJ(float f) {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJLLLLLL(float f, int i) {
    }

    @Override // X.InterfaceC1689750txq
    public final void O0(BarrageMaskData barrageMaskData) {
    }

    @Override // X.InterfaceC1689750txq
    public final void X0() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // X.InterfaceC1689750txq
    public final void j1() {
    }

    @Override // X.InterfaceC1689750txq
    public final void jr(int i, long j) {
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

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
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
    public final /* synthetic */ void onPlayCompleted(String str) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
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
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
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

    @Override // X.InterfaceC1689750txq
    public final void onPlayStop() {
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

    @Override // X.InterfaceC1689750txq
    public final void onPreRenderReady(String str) {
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
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPreparing() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // X.InterfaceC1689750txq
    public final void onReplay() {
    }

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str);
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

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPrepared() {
        C09DR player;
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.mute();
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
        String aid;
        stop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceDestroyed: ");
        Aweme currentAweme = this.b.getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String aid = null;
        this.a = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBind: ");
        Aweme currentAweme = this.b.getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        }
        sb.append(aid);
        sb.append(" : ");
        sb.append(this.a);
        sb.append(" ：");
        sb.append(this.b);
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIJ() {
        String aid;
        INearbyC2PlayStateListener iNearbyC2PlayStateListener = this.e;
        if (iNearbyC2PlayStateListener != null) {
            iNearbyC2PlayStateListener.LIZIZ(this.b, INearbyC2PlayStateListener.FailedReason.PLAYER_ERROR);
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
        this.h = 0L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayFailed: ");
        Aweme currentAweme = this.b.getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        C997340bx3.LIZ(this.b.getCurrentAweme(), this.c, null, 12);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        AwemeRawAd awemeRawAdLIZIZ;
        INearbyC2PlayStateListener iNearbyC2PlayStateListener = this.e;
        if (iNearbyC2PlayStateListener != null) {
            iNearbyC2PlayStateListener.LIZLLL(this.b);
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
        this.h = 0L;
        Aweme currentAweme = this.b.getCurrentAweme();
        String aid = null;
        if (currentAweme != null && currentAweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme)) != null) {
            AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ, "over", null).LJIIIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompleted: ");
        Aweme currentAweme2 = this.b.getCurrentAweme();
        if (currentAweme2 != null) {
            aid = currentAweme2.getAid();
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        AwemeRawAd awemeRawAdLIZIZ;
        final String aid;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > 0) {
            long j = this.h;
            if (j > 0 && jCurrentTimeMillis > j) {
                Aweme currentAweme = this.b.getCurrentAweme();
                if (currentAweme != null) {
                    aid = currentAweme.getAid();
                } else {
                    aid = null;
                }
                final long j2 = jCurrentTimeMillis - this.h;
                final NearbyPageType pageType = this.c;
                Intrinsics.checkNotNullParameter(pageType, "pageType");
                if (aid != null) {
                    Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bzE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i;
                            HashSet hashSet = (HashSet) C997340bx3.LIZ;
                            if (hashSet.contains(aid)) {
                                i = 0;
                            } else {
                                hashSet.add(aid);
                                i = 1;
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("aweme_id", aid);
                            eventMapBuilderNewBuilder.appendParam("is_first_play", i);
                            eventMapBuilderNewBuilder.appendParam("render_time", j2);
                            eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LIZLLL(pageType));
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                            C1002310c54.LIZJ("nearby_feed_dual_video_render_time", mapBuilder);
                        }
                    });
                }
            }
        }
        Aweme currentAweme2 = this.b.getCurrentAweme();
        if (currentAweme2 != null && currentAweme2.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme2)) != null) {
            AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ, "play", null).LJIIIZ();
        }
    }

    public final void stop() {
        String aid;
        DPlayerState playerState;
        C09DR player;
        Map<String, String> map;
        C09DR player2;
        C09DR player3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop: ");
        Aweme currentAweme = this.b.getCurrentAweme();
        DPlayerState playerState2 = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" : ");
        sb.append(this.f);
        sb.append(" : ");
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player3 = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player3.getPlayerState();
        } else {
            playerState = null;
        }
        sb.append(playerState);
        StringBuilderCache.release(sb);
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
        if (this.f) {
            return;
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
            playerState2 = player2.getPlayerState();
        }
        if (playerState2 == DPlayerState.STATE_PLAYING) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.h;
            long j2 = jCurrentTimeMillis - j;
            if (j > 0 && j2 > 0) {
                Aweme currentAweme2 = this.b.getCurrentAweme();
                if (currentAweme2 != null) {
                    Map mapLIZIZ = NearbyC2CardMobUtilsOpt.LIZIZ(currentAweme2, this.c, this.k, this.j, false);
                    mapLIZIZ.put("duration", String.valueOf(j2));
                    NearbyPageType nearbyPageType = this.c;
                    if (nearbyPageType == NearbyPageType.TAB_NEARBY) {
                        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
                        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(nearbyPageType);
                        if (nearbyMobCommonManagerLIZ != null) {
                            map = nearbyMobCommonManagerLIZ.LIZIZ(currentAweme2);
                        } else {
                            map = new HashMap<>();
                        }
                        mapLIZIZ.putAll(map);
                    }
                    C1002310c54.LIZJ("play_time", mapLIZIZ);
                    this.h = 0L;
                }
            } else {
                this.h = 0L;
            }
        }
        this.f = true;
        InterfaceC1684230tow interfaceC1684230tow3 = this.a;
        if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
            player.stop();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        String aid;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        C09DR player;
        super.onBind(qModel);
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJLZ(this);
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow2.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LLIIJI(this);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind: ");
        Aweme currentAweme = this.b.getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" : ");
        sb.append(this.a);
        sb.append(" ：");
        sb.append(this.b);
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
        onSurfaceDestroyed();
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceAvailable: ");
        Aweme currentAweme = this.b.getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" width ");
        sb.append(i);
        sb.append(" height ");
        sb.append(i2);
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        String aid;
        NearbyContainerViewModel nearbyContainerViewModelLJII;
        if (j >= 0 && j <= j2 && j2 > 0 && this.i && (j * 1.0f) / j2 >= ((PlayProgressConfig) NearbyC2SearchPlayProgressSetting.LIZIZ.getValue()).getProgress_video()) {
            Aweme currentAweme = this.b.getCurrentAweme();
            if (currentAweme != null && (aid = currentAweme.getAid()) != null && (nearbyContainerViewModelLJII = this.d.LIZ.LJII()) != null) {
                nearbyContainerViewModelLJII.setLivePlayGid(aid);
            }
            this.i = false;
        }
    }

    public NearbyVideoPresent(InterfaceC997150bwk playContext, NearbyPageType pageType, C985910bec vhContext) {
        Intrinsics.checkNotNullParameter(playContext, "playContext");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.b = playContext;
        this.c = pageType;
        this.d = vhContext;
        this.e = vhContext.LIZLLL;
        this.i = true;
    }

    public final void T(QUIManager uiManager, FrameLayout playContain, Fragment fragment) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(playContain, "playContain");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.NEARBY_DUAL);
        builderDSL.LJFF(new ALambdaS917S0100000_33(fragment, 156));
        builderDSL.LIZ(new ALambdaS917S0100000_33(this, 157));
        DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
        DVideoContainerModule dVideoContainerModule = new DVideoContainerModule(dClientConfigLIZJ, dClientConfigLIZJ.LJ, dClientConfigLIZJ.LJFF);
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        uiManager.init(dVideoContainerModule, contextRequireContext);
        playContain.addView(uiManager.rootView(), -1, -1);
        this.g = playContain;
    }

    public final void U(final Aweme aweme, boolean z, final NearbyC2CardData nearbyC2CardData) {
        String aid;
        String code;
        String cityCode;
        String strOptString;
        String strOptString2;
        String str;
        String string;
        String str2;
        Integer width;
        Integer height;
        Integer properWidth;
        UrlModel cover;
        UrlModel cover2;
        String str3;
        String cityCode2;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiExtJsonStruct poiExtJsonStruct2;
        PoiExtJsonStruct poiExtJsonStruct3;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        String productId;
        PoiBackendType poiBackendType;
        C09DR player;
        C09DR player2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play ");
        sb.append(z);
        sb.append(": ");
        Aweme currentAweme = this.b.getCurrentAweme();
        Integer properHeight = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" : ");
        sb.append(this.a);
        StringBuilderCache.release(sb);
        this.j = nearbyC2CardData;
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        this.i = true;
        if (this.a == null) {
            INearbyC2PlayStateListener iNearbyC2PlayStateListener = this.e;
            if (iNearbyC2PlayStateListener != null) {
                iNearbyC2PlayStateListener.LIZIZ(this.b, INearbyC2PlayStateListener.FailedReason.UNINITIALIZED);
            }
            FrameLayout frameLayout2 = this.g;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(4);
            }
        }
        this.f = false;
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
            final NearbyPageType nearbyPageType = this.c;
            final C980760bWJ c980760bWJ = this.k;
            player2.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI(nearbyC2CardData, c980760bWJ, aweme, nearbyPageType) { // from class: X.0bxG
                public final Aweme LIZ;
                public final NearbyC2CardData LIZIZ;
                public final NearbyPageType LIZJ;
                public final C980760bWJ LIZLLL;

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC1685070tqI
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LJ() {
                    return false;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayFinishEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayTimeEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> commonParams() {
                    Map<String, String> map;
                    Map<String, Object> mapLIZIZ = NearbyC2CardMobUtilsOpt.LIZIZ(this.LIZ, this.LIZJ, this.LIZLLL, this.LIZIZ, false);
                    mapLIZIZ.put("nearby_request_mode", ProfileManager.VERSION);
                    mapLIZIZ.put("nearby_inner_type", "0");
                    NearbyPageType nearbyPageType2 = this.LIZJ;
                    if (nearbyPageType2 == NearbyPageType.TAB_NEARBY) {
                        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
                        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(nearbyPageType2);
                        if (nearbyMobCommonManagerLIZ != null) {
                            map = nearbyMobCommonManagerLIZ.LIZIZ(this.LIZ);
                        } else {
                            map = new HashMap<>();
                        }
                        mapLIZIZ.putAll(map);
                    }
                    return mapLIZIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(nearbyPageType, "pageType");
                    this.LIZ = aweme;
                    this.LIZIZ = nearbyC2CardData;
                    this.LIZJ = nearbyPageType;
                    this.LIZLLL = c980760bWJ;
                }
            });
        }
        C20106213ez c20106213ezLIZIZ = InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS40S0010000_33(z, 2));
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
            player.LJJLJ(c20106213ezLIZIZ);
        }
        this.h = System.currentTimeMillis();
        NearbyPageType pageType = this.c;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("poi_id", C16EO.LJJIFFI(aweme));
        PoiStruct poiStruct = aweme.getPoiStruct();
        String str4 = "";
        if (poiStruct == null || (poiBackendType = poiStruct.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
            code = "";
        }
        linkedHashMap.put("poi_backend_type", code);
        PoiStruct poiStruct2 = aweme.getPoiStruct();
        if (poiStruct2 == null || (cityCode = poiStruct2.getCityCode()) == null) {
            cityCode = "";
        }
        linkedHashMap.put("poi_city", cityCode);
        PoiStruct poiStruct3 = aweme.getPoiStruct();
        if (poiStruct3 != null && (poiExtJsonStruct3 = poiStruct3.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct3.getPoiAnchorInfoExtra()) != null && (productId = poiAnchorInfoExtra.getProductId()) != null) {
            str4 = productId;
        }
        linkedHashMap.put("product_id", str4);
        linkedHashMap.put("life_anchor_product_id", NearbyC2CardMobUtils.LIZ(aweme).optString("life_anchor_product_id"));
        PoiStruct poiStruct4 = aweme.getPoiStruct();
        if (poiStruct4 == null || (poiExtJsonStruct2 = poiStruct4.poiJsonStruct) == null || (strOptString = poiExtJsonStruct2.getProductBizline()) == null) {
            strOptString = NearbyC2CardMobUtils.LIZIZ(aweme).optString("product_bizline");
        }
        linkedHashMap.put("product_bizline", strOptString);
        PoiStruct poiStruct5 = aweme.getPoiStruct();
        if (poiStruct5 == null || (poiExtJsonStruct = poiStruct5.poiJsonStruct) == null || (strOptString2 = poiExtJsonStruct.getProductType()) == null) {
            strOptString2 = NearbyC2CardMobUtils.LIZIZ(aweme).optString("product_type");
        }
        linkedHashMap.put("product_type", strOptString2);
        HashMap<String, String> nearbyTrackParam = aweme.getNearbyTrackParam();
        if (nearbyTrackParam != null) {
            str = nearbyTrackParam.get("business_district");
        } else {
            str = null;
        }
        linkedHashMap.put("business_district", str);
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            string = Long.valueOf(statistics.getDiggCount()).toString();
        } else {
            string = null;
        }
        linkedHashMap.put("like_cnt", string);
        HashMap<String, String> nearbyTrackParam2 = aweme.getNearbyTrackParam();
        if (nearbyTrackParam2 != null) {
            str2 = nearbyTrackParam2.get("poi_device_distance_m");
        } else {
            str2 = null;
        }
        linkedHashMap.put("poi_device_distance_m", str2);
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            PoiStruct poiStruct6 = aweme.getPoiStruct();
            if (poiStruct6 != null && (cityCode2 = poiStruct6.getCityCode()) != null && StringsKt__StringsJVMKt.equals(cityCode2, C1006140cBF.LIZJ(), true)) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            linkedHashMap.put("poi_device_samecity", str3);
        }
        linkedHashMap.put("is_picture_cut", ProfileManager.VERSION);
        StringBuilder sb2 = StringBuilderCache.get();
        Video video = aweme.getVideo();
        if (video != null && (cover2 = video.getCover()) != null) {
            width = cover2.getWidth();
        } else {
            width = null;
        }
        sb2.append(width);
        sb2.append(':');
        Video video2 = aweme.getVideo();
        if (video2 != null && (cover = video2.getCover()) != null) {
            height = cover.getHeight();
        } else {
            height = null;
        }
        sb2.append(height);
        linkedHashMap.put("raw_picture_scale", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        NearbyC2CardData nearbyC2CardData2 = this.j;
        if (nearbyC2CardData2 != null) {
            properWidth = nearbyC2CardData2.getProperWidth();
        } else {
            properWidth = null;
        }
        sb3.append(properWidth);
        sb3.append(':');
        NearbyC2CardData nearbyC2CardData3 = this.j;
        if (nearbyC2CardData3 != null) {
            properHeight = nearbyC2CardData3.getProperHeight();
        }
        sb3.append(properHeight);
        linkedHashMap.put("curr_picture_scale", StringBuilderCache.release(sb3));
        C997340bx3.LIZIZ(this.b.getCurrentAweme(), this.c, this.j, linkedHashMap);
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }
}
