package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.C09DR;
import X.C09ED;
import X.C09FA;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import X.InterfaceC20176913qO;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoMobPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class OVideoMobPresenter extends LandscapeFragmentBasePresenter {
    public long u;
    public long v;
    public long w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OVideoMobPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = -1L;
        this.v = -1L;
        this.w = -1L;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        LandscapeFeedItem landscapeFeedItem;
        if (!z && (landscapeFeedItem = this.l) != null && landscapeFeedItem.isFirstEnter()) {
            LandscapeFeedItem landscapeFeedItem2 = this.l;
            if (landscapeFeedItem2 != null) {
                landscapeFeedItem2.setFirstEnter(false);
            }
            LLJLLL().f1306m.setValue(0);
            C09FA.LJIILIIL = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIL(LandscapeFeedItem model) {
        C09DR player;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        InterfaceC1684120tol interfaceC1684120tolLIZJ2;
        Intrinsics.checkNotNullParameter(model, "model");
        LLJZIJLIL().g1.observe(getQContext().lifecycleOwner(), new C09ED(new ALambdaS888S0100000_4(this, 357)));
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ2 = interfaceC1684230tow.LIZJ()) != null) {
            interfaceC1684120tolLIZJ2.LJLJJI(new ALambdaS888S0100000_4(this, 358));
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.h;
        if (interfaceC1684230tow2 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow2.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LLIIJI(new InterfaceC20176913qO() { // from class: X.09F4
                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed() {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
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

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(int i, int i2) {
                    LandscapeFeedItem landscapeFeedItem = this.a.l;
                    if (landscapeFeedItem != null && landscapeFeedItem.isFirstEnter()) {
                        C09FA.LIZJ();
                        Integer value = this.a.LLJLLL().f1306m.getValue();
                        if (value != null && value.intValue() == 2) {
                            this.a.LLJLLL().f1306m.setValue(3);
                            return;
                        } else {
                            this.a.LLJLLL().f1306m.setValue(1);
                            return;
                        }
                    }
                    this.a.w = SystemClock.elapsedRealtime() - this.a.u;
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                    onSurfaceAvailable(i, i2);
                }
            });
        }
        InterfaceC1684230tow interfaceC1684230tow3 = this.h;
        if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
            player.LJLZ(new InterfaceC1689750txq() { // from class: X.0Y0T
                @Override // X.InterfaceC1689750txq
                public final void LJIILL() {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJIJ() {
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
                public final void LLILZ(long j, long j2) {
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

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPlayCompleted() {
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
                public final void onPrepared() {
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

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                    OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPause() {
                    LandscapeFeedItem landscapeFeedItem = this.a.l;
                    if (landscapeFeedItem != null && landscapeFeedItem.isFirstEnter()) {
                        C09FA.LIZIZ(this.a.LLJZ().g1);
                        Integer value = this.a.LLJLLL().f1306m.getValue();
                        if (value != null && value.intValue() == 1) {
                            this.a.LLJLLL().f1306m.setValue(3);
                        } else {
                            this.a.LLJLLL().f1306m.setValue(2);
                        }
                    }
                }

                @Override // X.InterfaceC1689750txq
                public final void onResume() {
                    LandscapeFeedItem landscapeFeedItem = this.a.l;
                    if (landscapeFeedItem != null && landscapeFeedItem.isFirstEnter()) {
                        C09FA.LIZIZ(this.a.LLJZ().g1);
                        Integer value = this.a.LLJLLL().f1306m.getValue();
                        if (value != null && value.intValue() == 1) {
                            this.a.LLJLLL().f1306m.setValue(3);
                        } else {
                            this.a.LLJLLL().f1306m.setValue(2);
                        }
                    }
                }

                @Override // X.InterfaceC1689750txq
                public final void onRenderFirstFrame() {
                    String str;
                    Aweme aweme;
                    LandscapeFeedItem landscapeFeedItem = this.a.l;
                    if (landscapeFeedItem != null && landscapeFeedItem.isFirstEnter()) {
                        Integer value = this.a.LLJLLL().f1306m.getValue();
                        if (value != null && value.intValue() == 1) {
                            this.a.LLJLLL().f1306m.setValue(3);
                            return;
                        } else {
                            this.a.LLJLLL().f1306m.setValue(2);
                            return;
                        }
                    }
                    if (this.a.v < 0) {
                        return;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    OVideoMobPresenter oVideoMobPresenter = this.a;
                    long j = jElapsedRealtime - oVideoMobPresenter.v;
                    oVideoMobPresenter.v = -1L;
                    C0Y0U c0y0u = new C0Y0U();
                    String enterFrom = this.a.LLJZ().g1;
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    c0y0u.LIZ = enterFrom;
                    c0y0u.LIZJ = j;
                    OVideoMobPresenter oVideoMobPresenter2 = this.a;
                    c0y0u.LIZIZ = oVideoMobPresenter2.w;
                    LandscapeFeedItem landscapeFeedItem2 = oVideoMobPresenter2.l;
                    if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null && aweme.isCopyRightLongVideo()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = null;
                    }
                    c0y0u.LIZLLL = str;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", c0y0u.LIZ);
                    eventMapBuilderNewBuilder.appendParam("s_duration", c0y0u.LIZIZ);
                    eventMapBuilderNewBuilder.appendParam("p_duration", c0y0u.LIZJ);
                    eventMapBuilderNewBuilder.appendParamIfNotNull("is_long", c0y0u.LIZLLL);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C08HL.LIZ("landscape_player_monitor", mapBuilder);
                }

                @Override // X.InterfaceC1689750txq
                public final void Ya(DPlayerState newState) {
                    Intrinsics.checkNotNullParameter(newState, "newState");
                }
            });
        }
    }
}
