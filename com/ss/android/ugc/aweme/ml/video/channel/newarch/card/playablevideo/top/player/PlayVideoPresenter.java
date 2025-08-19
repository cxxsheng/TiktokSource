package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player;

import X.C09CD;
import X.C09DR;
import X.C0ME3;
import X.C1292660jdN;
import X.C13S7;
import X.C13S9;
import X.C13U1;
import X.C1654070t2I;
import X.C1685430tqs;
import X.C1686020trp;
import X.C1686150ts2;
import X.C1686260tsD;
import X.C1686510tsc;
import X.C1686520tsd;
import X.C1686550tsg;
import X.C1686630tso;
import X.C1686660tsr;
import X.C1686670tss;
import X.C1686680tst;
import X.C1689490txQ;
import X.C1690690tzM;
import X.C1BCM;
import X.C20055213Sh;
import X.C20106213ez;
import X.C21331418Td;
import X.C551590LdS;
import X.C872460Y4j;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689720txn;
import X.InterfaceC1689750txq;
import X.InterfaceC20176913qO;
import X.InterfaceC2204151B8g;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.service.IVideoSpeedService;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPlacerRevisitVideoExp;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.ml.video.channel.api.SessionPlayScene;
import com.ss.android.ugc.aweme.ml.video.channel.api.SessionPlayState;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PlayableCheckInChannelSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PlayableCoverOptSettings;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PreloadSetting;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.ItemImgDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.MLChannelPlayPauseFix;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelKevaHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.experiment.MLChannelLargeCardStopOnViewGoneExperiments;
import com.ss.android.ugc.aweme.o.oplayer.experiment.MLChannelVideoPreLoadExperiments;
import com.ss.android.ugc.aweme.o.oplayer.experiment.MLChannelVideoPreRenderExperiments;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class PlayVideoPresenter extends C1685430tqs implements InterfaceC2204151B8g {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final C1686510tsc b;
    public long d;
    public long e;
    public boolean j;
    public boolean k;
    public int c = -1;
    public final C1686550tsg f = new InterfaceC1689720txn() { // from class: X.0tsg
        @Override // X.InterfaceC1689720txn
        public final boolean LIZJ() {
            return true;
        }

        @Override // X.InterfaceC1689720txn
        public final boolean LJ() {
            return true;
        }

        @Override // X.InterfaceC1689720txn
        public final boolean LJFF() {
            return true;
        }

        @Override // X.InterfaceC1689720txn
        public final boolean LJIJJ() {
            return true;
        }

        @Override // X.InterfaceC1689720txn
        public final boolean LJJIII() {
            return true;
        }

        @Override // X.InterfaceC1689720txn
        public final boolean LJJIIJZLJL() {
            return true;
        }

        @Override // X.InterfaceC1689720txn
        public final void LJJIIZ() {
        }

        @Override // X.InterfaceC1689720txn
        public final void LJJIJIIJIL(HashMap map) {
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // X.InterfaceC1689720txn
        public final void LJJIJIL(HashMap map) {
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // X.InterfaceC1689720txn
        public final void LJJIIZI(String str, HashMap map) {
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // X.InterfaceC1689720txn
        public final void LJJIJ(String str, HashMap map) {
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // X.InterfaceC1689720txn
        public final void LJJIJL(String str, HashMap map, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // X.InterfaceC1689720txn
        public final void LJJIJIIJI(String str, HashMap map, boolean z) {
            String aid;
            Intrinsics.checkNotNullParameter(map, "map");
            Aweme aweme = this.a.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                map.put("had_prepare", Integer.valueOf(this.a.c));
                map.put("play_order", Integer.valueOf(this.a.getCardContext().LIZ()));
            }
        }
    };
    public final C1686150ts2 g = new InterfaceC20176913qO() { // from class: X.0ts2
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
        public final void onSurfaceDestroyed() {
            this.a.getCardContext().M70(new InterfaceC534800KrT() { // from class: X.0ts4
            }, IDispatcher.EventType.NONE);
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            onSurfaceDestroyed();
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceAvailable(int i, int i2) {
            InterfaceC1684230tow interfaceC1684230towLIZIZ;
            InterfaceC1684120tol interfaceC1684120tolLIZJ;
            Surface surface;
            C09DR c09drLIZLLL = this.a.LIZLLL();
            if (c09drLIZLLL != null) {
                InterfaceC1684120tol interfaceC1684120tolLJ = this.a.LJ();
                if (interfaceC1684120tolLJ != null) {
                    surface = interfaceC1684120tolLJ.getSurface();
                } else {
                    surface = null;
                }
                c09drLIZLLL.setSurface(surface);
            }
            if (((C1686030trq) PlayableCoverOptSettings.LIZIZ.getValue()).LIZ() && (interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.a.LIZ())) != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null) {
                interfaceC1684120tolLIZJ.LIZJ();
            }
            this.a.LJIIIIZZ(6);
            this.a.getCardContext().M70(new InterfaceC534800KrT() { // from class: X.0ts3
            }, IDispatcher.EventType.NONE);
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            onSurfaceAvailable(i, i2);
        }
    };
    public final C1686020trp h = new InterfaceC1689750txq() { // from class: X.0trp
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
            Aweme aweme = this.a.getAweme();
            if (aweme != null) {
                this.a.getPageContext().M70(new C1686080trv(aweme), IDispatcher.EventType.NONE);
            }
        }

        @Override // X.InterfaceC1689750txq
        public final void onPlayCompleted() {
            final Aweme aweme = this.a.getAweme();
            if (aweme != null) {
                PlayVideoPresenter playVideoPresenter = this.a;
                playVideoPresenter.getPageContext().M70(new C1686090trw(aweme), IDispatcher.EventType.NONE);
                playVideoPresenter.getCardContext().M70(new InterfaceC534800KrT(aweme) { // from class: X.0trs
                    {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                    }
                }, IDispatcher.EventType.NONE);
            }
        }

        @Override // X.InterfaceC1689750txq
        public final void onRenderFirstFrame() {
            String strLJZI;
            this.a.getClass();
            C21331418Td.LIZIZ("render first frame");
            this.a.e = System.currentTimeMillis();
            Aweme aweme = this.a.getAweme();
            C09DR c09drLIZLLL = this.a.LIZLLL();
            String strLJZI2 = null;
            if (c09drLIZLLL != null) {
                strLJZI = c09drLIZLLL.LJZI();
            } else {
                strLJZI = null;
            }
            C1686520tsd.LJI(strLJZI, aweme, 0);
            if (!this.a.getPageContext().getFragment().isAdded()) {
                Aweme aweme2 = this.a.getAweme();
                C09DR c09drLIZLLL2 = this.a.LIZLLL();
                if (c09drLIZLLL2 != null) {
                    strLJZI2 = c09drLIZLLL2.LJZI();
                }
                C1686520tsd.LJII(aweme2, strLJZI2);
                return;
            }
            this.a.getPageContext().M70(new C1686110try(this.a.getAweme()), IDispatcher.EventType.NONE);
            this.a.getCardContext().M70(new C1686130ts0(), IDispatcher.EventType.NONE);
            IVideoSpeedService iVideoSpeedServiceLJIIL = VideoSpeedService.LJIIL();
            FragmentActivity fragmentActivityRequireActivity = this.a.getPageContext().getFragment().requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            iVideoSpeedServiceLJIIL.LIZIZ(fragmentActivityRequireActivity, this.a.getAweme(), "homepage_mediumvideo", null, null, null, 1.0f);
            Aweme aweme3 = this.a.getAweme();
            if (aweme3 != null) {
                PlayVideoPresenter playVideoPresenter = this.a;
                playVideoPresenter.getPageContext().M70(new C1686070tru(aweme3), IDispatcher.EventType.NONE);
                playVideoPresenter.getCardContext().M70(new C1686040trr(aweme3), IDispatcher.EventType.NONE);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00cf  */
        @Override // X.InterfaceC1689750txq
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onResume() {
            /*
                r7 = this;
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r2 = r7.a
                long r0 = java.lang.System.currentTimeMillis()
                r2.e = r0
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r0 = r7.a
                com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r0 = r7.a
                X.09DR r0 = r0.LIZLLL()
                r3 = 0
                if (r0 == 0) goto Le5
                java.lang.String r0 = r0.LJZI()
            L1b:
                r6 = 1
                X.C1686520tsd.LJI(r0, r1, r6)
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r0 = r7.a
                X.0ME3 r2 = r0.getPageContext()
                X.0try r1 = new X.0try
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r0 = r7.a
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                r1.<init>(r0)
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher$EventType r0 = com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher.EventType.NONE
                r2.M70(r1, r0)
                kotlin.Lazy r2 = com.ss.android.ugc.aweme.ml.video.channel.experiment.PlayableCoverOptSettings.LIZIZ
                java.lang.Object r0 = r2.getValue()
                X.0trq r0 = (X.C1686030trq) r0
                boolean r0 = r0.LIZ()
                if (r0 == 0) goto Ld4
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r0 = r7.a
                X.09DR r0 = r0.LIZLLL()
                if (r0 == 0) goto Ld1
                com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r1 = r0.getPlayerState()
            L4f:
                com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r0 = com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState.STATE_PLAYING
                if (r1 == r0) goto Lcf
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r0 = r7.a
                X.09DR r0 = r0.LIZLLL()
                if (r0 == 0) goto L5f
                com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r3 = r0.getPlayerState()
            L5f:
                com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r0 = com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState.STATE_BUFFERING
                if (r3 == r0) goto Lcf
                r5 = 0
            L64:
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r0 = r7.a
                X.09DR r0 = r0.LIZLLL()
                if (r0 == 0) goto Lcc
                long r3 = r0.LLIILZL()
            L70:
                java.lang.Object r0 = r2.getValue()
                X.0trq r0 = (X.C1686030trq) r0
                long r1 = r0.LIZIZ()
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 > 0) goto L7f
                r6 = 0
            L7f:
                if (r5 == 0) goto La5
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r0 = r7.a
                X.0ME3 r0 = r0.getPageContext()
                android.content.Context r0 = r0.getContext()
                if (r0 == 0) goto La5
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r1 = r7.a
                boolean r0 = com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(r0)
                if (r0 != 0) goto L97
                if (r6 == 0) goto La5
            L97:
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r2 = r1.getCardContext()
                X.0ts0 r1 = new X.0ts0
                r1.<init>()
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher$EventType r0 = com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher.EventType.NONE
                r2.M70(r1, r0)
            La5:
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r0 = r7.a
                com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAweme()
                if (r4 == 0) goto Lcb
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r3 = r7.a
                X.0ME3 r2 = r3.getPageContext()
                X.0trx r1 = new X.0trx
                r1.<init>(r4)
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher$EventType r0 = com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher.EventType.NONE
                r2.M70(r1, r0)
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r2 = r3.getCardContext()
                X.0trt r1 = new X.0trt
                r1.<init>(r4)
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher$EventType r0 = com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher.EventType.NONE
                r2.M70(r1, r0)
            Lcb:
                return
            Lcc:
                r3 = 0
                goto L70
            Lcf:
                r5 = 1
                goto L64
            Ld1:
                r1 = r3
                goto L4f
            Ld4:
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r0 = r7.a
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r2 = r0.getCardContext()
                X.0ts0 r1 = new X.0ts0
                r1.<init>()
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher$EventType r0 = com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher.EventType.NONE
                r2.M70(r1, r0)
                goto La5
            Le5:
                r0 = r3
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1686020trp.onResume():void");
        }

        @Override // X.InterfaceC1689750txq
        public final void Ya(DPlayerState newState) throws NumberFormatException {
            SessionPlayState sessionPlayState;
            C09DR player;
            C1689490txQ playInfo;
            C09DR player2;
            C1689470txO videoInfo;
            String strLJZI;
            Intrinsics.checkNotNullParameter(newState, "newState");
            this.a.getPageContext().M70(new C1686000trn(newState), IDispatcher.EventType.NONE);
            int i = C2296508sS.LIZ[newState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        sessionPlayState = SessionPlayState.UNKNOWN;
                    } else {
                        sessionPlayState = SessionPlayState.COMPLETED;
                    }
                } else {
                    sessionPlayState = SessionPlayState.PAUSED;
                }
            } else {
                sessionPlayState = SessionPlayState.PLAYING;
            }
            if (sessionPlayState != SessionPlayState.UNKNOWN) {
                IMLVideoChannelService.LIZ.getClass();
                C1268960j19.LIZ().LJJIJL(this.a.getAweme(), sessionPlayState, SessionPlayScene.OUT_FLOW);
            }
            int i2 = C1683050tn2.LIZ[newState.ordinal()];
            String strLJZI2 = null;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            Aweme aweme = this.a.getAweme();
                            C09DR c09drLIZLLL = this.a.LIZLLL();
                            if (c09drLIZLLL != null) {
                                strLJZI2 = c09drLIZLLL.LJZI();
                            }
                            C1686520tsd.LIZJ(aweme, strLJZI2);
                            return;
                        }
                        return;
                    }
                    Aweme aweme2 = this.a.getAweme();
                    if (aweme2 == null) {
                        return;
                    }
                    aweme2.putOtherParams("ML_VIDEO_FOCUSED", Boolean.TRUE);
                    return;
                }
                Aweme aweme3 = this.a.getAweme();
                C09DR c09drLIZLLL2 = this.a.LIZLLL();
                if (c09drLIZLLL2 != null) {
                    strLJZI = c09drLIZLLL2.LJZI();
                } else {
                    strLJZI = null;
                }
                C1686520tsd.LJ(aweme3, strLJZI);
                CoroutineScope coroutineScope = RecommendByPlayProgressStrategy.LIZ;
                Aweme aweme4 = this.a.getAweme();
                if (aweme4 != null) {
                    strLJZI2 = aweme4.getAid();
                }
                RecommendByPlayProgressStrategy.LIZJ(1.0f, strLJZI2);
                return;
            }
            Aweme aweme5 = this.a.getAweme();
            C09DR c09drLIZLLL3 = this.a.LIZLLL();
            if (c09drLIZLLL3 != null) {
                strLJZI2 = c09drLIZLLL3.LJZI();
            }
            C1686520tsd.LJFF(aweme5, System.currentTimeMillis() - this.a.e, strLJZI2);
            PlayVideoPresenter playVideoPresenter = this.a;
            playVideoPresenter.e = 0L;
            InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(playVideoPresenter.LIZ());
            if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
                PlayVideoPresenter playVideoPresenter2 = this.a;
                String strLJZI3 = playInfo.LJZI();
                if (strLJZI3 == null) {
                    return;
                }
                long currentPosition = playInfo.getCurrentPosition();
                C1686900ttF.LIZIZ((int) currentPosition, strLJZI3);
                InterfaceC1684230tow interfaceC1684230towLIZIZ2 = C872460Y4j.LIZIZ(playVideoPresenter2.LIZ());
                if (interfaceC1684230towLIZIZ2 != null && (player2 = interfaceC1684230towLIZIZ2.getPlayer()) != null && (videoInfo = player2.getVideoInfo()) != null) {
                    long duration = videoInfo.getDuration();
                    if (duration > 0) {
                        RecommendByPlayProgressStrategy.LIZJ((currentPosition * 1.0f) / duration, strLJZI3);
                    }
                }
            }
            Aweme aweme6 = this.a.getAweme();
            if (aweme6 != null) {
                aweme6.putOtherParams("ML_VIDEO_FOCUSED", Boolean.FALSE);
            }
            this.a.getCardContext().M70(new InterfaceC534800KrT() { // from class: X.0ts1
            }, IDispatcher.EventType.NONE);
        }

        @Override // X.InterfaceC1689750txq
        public final void LLILZ(long j, long j2) {
            Aweme aweme = this.a.getAweme();
            if (aweme != null) {
                C1688510tvq.LIZLLL(j, aweme);
            }
            C551590LdS.LIZ(j, this.a.getAweme());
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPreparePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            this.a.getClass();
            C21331418Td.LIZIZ("prepare");
            this.a.getPageContext().M70(new C1686120trz(this.a.getAweme()), IDispatcher.EventType.NONE);
        }
    };
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 682));

    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        return getPageContext().y31().LIZLLL();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PlayVideoPresenter.class, "playCondition", "getPlayCondition()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        l = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final int LIZIZ() {
        return getValue(this, l[0]).intValue();
    }

    public final C09DR LIZLLL() {
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(LIZ());
        if (interfaceC1684230towLIZIZ != null) {
            return interfaceC1684230towLIZIZ.getPlayer();
        }
        return null;
    }

    public final InterfaceC1684120tol LJ() {
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(LIZ());
        if (interfaceC1684230towLIZIZ != null) {
            return interfaceC1684230towLIZIZ.LIZJ();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tsc] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tsg] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ts2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0trp] */
    public PlayVideoPresenter() {
        final int i = 3;
        this.b = new ObservableProperty<Integer>(i) { // from class: X.0tsc
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String strLJZI;
                QArchLiveData<Boolean> qArchLiveData;
                C1689490txQ playInfo;
                Aweme aweme;
                QArchLiveData<Boolean> qArchLiveData2;
                Boolean bool;
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = num2.intValue();
                int iIntValue2 = num.intValue();
                if (!MLChannelPlayPauseFix.LIZ()) {
                    if (iIntValue == 3) {
                        int i2 = iIntValue2 ^ 3;
                        PlayVideoPresenter playVideoPresenter = this;
                        if (!playVideoPresenter.j && playVideoPresenter.getAweme() != null) {
                            playVideoPresenter.j = true;
                            Aweme aweme2 = playVideoPresenter.getAweme();
                            if ((aweme2 != null && (bool = (Boolean) aweme2.getOtherParam("ML_VIDEO_FORBIDDEN_PLAY")) != null && bool.booleanValue()) || (aweme = playVideoPresenter.getAweme()) == null) {
                                return;
                            }
                            playVideoPresenter.LJII(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS917S0100000_33(aweme, 462)), i2);
                            C1654070t2I c1654070t2I = (C1654070t2I) playVideoPresenter.i.getValue();
                            if (c1654070t2I == null || (qArchLiveData2 = c1654070t2I.a) == null) {
                                return;
                            }
                            qArchLiveData2.setValue(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    int i3 = iIntValue ^ 3;
                    PlayVideoPresenter playVideoPresenter2 = this;
                    if (!playVideoPresenter2.j) {
                        return;
                    }
                    playVideoPresenter2.j = false;
                    C09DR c09drLIZLLL = playVideoPresenter2.LIZLLL();
                    if (c09drLIZLLL != null) {
                        c09drLIZLLL.pause();
                    }
                    Aweme aweme3 = playVideoPresenter2.getAweme();
                    C09DR c09drLIZLLL2 = playVideoPresenter2.LIZLLL();
                    if (c09drLIZLLL2 != null && (playInfo = c09drLIZLLL2.getPlayInfo()) != null) {
                        strLJZI = playInfo.LJZI();
                    } else {
                        strLJZI = null;
                    }
                    C1686520tsd.LIZ(aweme3, strLJZI, System.currentTimeMillis() - playVideoPresenter2.d, Integer.valueOf(i3));
                    playVideoPresenter2.d = 0L;
                    C1654070t2I c1654070t2I2 = (C1654070t2I) playVideoPresenter2.i.getValue();
                    if (c1654070t2I2 == null || (qArchLiveData = c1654070t2I2.a) == null) {
                        return;
                    }
                    qArchLiveData.setValue(Boolean.FALSE);
                }
            }
        };
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() throws JSONException {
        String strLJZI;
        super.onViewRecycled();
        InterfaceC1684120tol interfaceC1684120tolLJ = LJ();
        if (interfaceC1684120tolLJ != null) {
            interfaceC1684120tolLJ.LJJIJIIJI(this.g);
        }
        if (MLChannelVideoPreRenderExperiments.LIZ()) {
            C09DR c09drLIZLLL = LIZLLL();
            if (c09drLIZLLL != null) {
                c09drLIZLLL.LLJI(this.f);
            }
            this.c = -1;
        }
        C09DR c09drLIZLLL2 = LIZLLL();
        if (c09drLIZLLL2 != null) {
            c09drLIZLLL2.LLJIJIL(this.h);
        }
        QUIManager qUIManagerLIZ = LIZ();
        if (qUIManagerLIZ != null) {
            qUIManagerLIZ.unbind(DVideoContainerModule.class);
        }
        String strLJZI2 = null;
        if (this.d != 0) {
            Aweme aweme = getAweme();
            C09DR c09drLIZLLL3 = LIZLLL();
            if (c09drLIZLLL3 != null) {
                strLJZI = c09drLIZLLL3.LJZI();
            } else {
                strLJZI = null;
            }
            C1686520tsd.LIZLLL(strLJZI, aweme, 0);
            this.d = 0L;
        }
        if (this.e != 0) {
            Aweme aweme2 = getAweme();
            C09DR c09drLIZLLL4 = LIZLLL();
            if (c09drLIZLLL4 != null) {
                strLJZI2 = c09drLIZLLL4.LJZI();
            }
            C1686520tsd.LIZLLL(strLJZI2, aweme2, 1);
            this.e = 0L;
        }
    }

    public final void LJI(int i) {
        setValue(this, l[0], Integer.valueOf(i));
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZI(CardContextState contextState) {
        long currentPosition;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        LJI(LIZIZ() & (-2));
        if (MLChannelPlayPauseFix.LIZ()) {
            Aweme aweme = getAweme();
            C09DR c09drLIZLLL = LIZLLL();
            if (c09drLIZLLL != null) {
                currentPosition = c09drLIZLLL.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            C551590LdS.LIZ(currentPosition, aweme);
            LJFF(contextState.LIZIZ.ordinal());
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        String str;
        ChanFeedVideoStruct chanFeedVideoStruct;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState);
        if (!this.k && MLChannelPlacerRevisitVideoExp.LIZ()) {
            this.k = true;
            Aweme aweme = getAweme();
            if (aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                str = chanFeedVideoStruct.source;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "placer_revisit_video")) {
                MLChannelKevaHelper.LJ(MLChannelKevaHelper.LIZIZ() + 1);
                MLChannelKevaHelper.LJFF(System.currentTimeMillis());
            }
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardGone(CardContextState contextState) {
        C09DR c09drLIZLLL;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState);
        Lazy lazy = MLChannelLargeCardStopOnViewGoneExperiments.LIZ;
        if (((Boolean) MLChannelLargeCardStopOnViewGoneExperiments.LIZ.getValue()).booleanValue() && (c09drLIZLLL = LIZLLL()) != null) {
            c09drLIZLLL.stop();
        }
    }

    public final void LJFF(int i) {
        String strLJZI;
        QArchLiveData<Boolean> qArchLiveData;
        C1689490txQ playInfo;
        C09DR c09drLIZLLL = LIZLLL();
        if (c09drLIZLLL != null) {
            c09drLIZLLL.pause();
        }
        Aweme aweme = getAweme();
        C09DR c09drLIZLLL2 = LIZLLL();
        if (c09drLIZLLL2 != null && (playInfo = c09drLIZLLL2.getPlayInfo()) != null) {
            strLJZI = playInfo.LJZI();
        } else {
            strLJZI = null;
        }
        C1686520tsd.LIZ(aweme, strLJZI, System.currentTimeMillis() - this.d, Integer.valueOf(i));
        this.d = 0L;
        C1654070t2I c1654070t2I = (C1654070t2I) this.i.getValue();
        if (c1654070t2I != null && (qArchLiveData = c1654070t2I.a) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZIII(CardContextState contextState) {
        Aweme aweme;
        QArchLiveData<Boolean> qArchLiveData;
        Boolean bool;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        LJI(LIZIZ() | 1);
        if (MLChannelPlayPauseFix.LIZ()) {
            int iOrdinal = contextState.LIZIZ.ordinal();
            if (((Boolean) PlayableCheckInChannelSetting.LIZ.getValue()).booleanValue() && !C1292660jdN.LIZ()) {
                return;
            }
            Aweme aweme2 = getAweme();
            if ((aweme2 != null && (bool = (Boolean) aweme2.getOtherParam("ML_VIDEO_FORBIDDEN_PLAY")) != null && bool.booleanValue()) || (aweme = getAweme()) == null) {
                return;
            }
            LJII(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS917S0100000_33(aweme, 462)), iOrdinal);
            C1654070t2I c1654070t2I = (C1654070t2I) this.i.getValue();
            if (c1654070t2I == null || (qArchLiveData = c1654070t2I.a) == null) {
                return;
            }
            qArchLiveData.setValue(Boolean.TRUE);
        }
    }

    public final void LJIIIIZZ(int i) {
        InterfaceC1684120tol interfaceC1684120tolLJ;
        DPlayerState playerState;
        Aweme aweme;
        VideoUrlModel playAddr;
        Video video;
        if (MLChannelVideoPreRenderExperiments.LIZ() && (interfaceC1684120tolLJ = LJ()) != null && interfaceC1684120tolLJ.isTextureAvailable()) {
            C09DR c09drLIZLLL = LIZLLL();
            String aid = null;
            if (c09drLIZLLL != null) {
                playerState = c09drLIZLLL.getPlayerState();
            } else {
                playerState = null;
            }
            if (playerState == DPlayerState.STATE_IDLE && (aweme = getAweme()) != null) {
                C1690690tzM.LIZJ().getClass();
                if (DPlayerFeedUtilsKt.LJI().getPlayState().LJ(aweme.getAid()) != 102) {
                    if (i != 1) {
                        Aweme aweme2 = getAweme();
                        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                            playAddr = video.getPlayAddr();
                        } else {
                            playAddr = null;
                        }
                        SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(playAddr);
                        if (simVideoUrlModelLJIIJJI != null) {
                            Aweme aweme3 = getAweme();
                            if (aweme3 != null) {
                                aid = aweme3.getAid();
                            }
                            simVideoUrlModelLJIIJJI.setSourceId(aid);
                        }
                        int iLJJJJZI = C13U1.LIZ().LJJJJZI(simVideoUrlModelLJIIJJI);
                        PlayerHelper.LIZ.getClass();
                        if (iLJJJJZI < PlayerHelper.LIZ() && !C13U1.LIZ().LJJIIZI(simVideoUrlModelLJIIJJI)) {
                            return;
                        }
                    }
                    this.c = i;
                    C09DR c09drLIZLLL2 = LIZLLL();
                    if (c09drLIZLLL2 != null) {
                        c09drLIZLLL2.LJJJJZI(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS917S0100000_33(aweme, 462)));
                    }
                }
            }
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        C09DR c09drLIZLLL;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayableVideoCardHolder bind ");
        sb.append(aweme.getDesc());
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        C1BCM.LJIJJLI(aweme, true);
        QUIManager qUIManagerLIZ = LIZ();
        if (qUIManagerLIZ != null) {
            qUIManagerLIZ.bind(DVideoContainerModule.class, new C1686260tsD(aweme));
        }
        C09DR c09drLIZLLL2 = LIZLLL();
        if (c09drLIZLLL2 != null) {
            c09drLIZLLL2.LJLZ(this.h);
        }
        int iLIZ = getCardContext().LIZ();
        C09DR c09drLIZLLL3 = LIZLLL();
        if (c09drLIZLLL3 != null) {
            c09drLIZLLL3.LJJLIIIJLLLLLLLZ(new C09CD(aweme, iLIZ, new ALambdaS864S0100000_33(this, 680), new ALambdaS864S0100000_33(this, 681)));
        }
        InterfaceC1684120tol interfaceC1684120tolLJ = LJ();
        if (interfaceC1684120tolLJ != null) {
            interfaceC1684120tolLJ.LLIIJI(this.g);
        }
        if (((Boolean) MLChannelVideoPreLoadExperiments.LIZ.getValue()).booleanValue()) {
            C13S7.LJIIL(aweme, PreloadSetting.LIZ().LJIIZILJ() * 1024, C13S9.LIZIZ, null);
        }
        if (MLChannelVideoPreRenderExperiments.LIZ() && (c09drLIZLLL = LIZLLL()) != null) {
            c09drLIZLLL.LJJJZ(this.f);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686630tso.class), new ALambdaS917S0100000_33(this, 463));
        if (MLChannelPlayPauseFix.LIZ()) {
            C0ME3 pageContext = getPageContext();
            pageContext.WE0(Reflection.getOrCreateKotlinClass(C1686660tsr.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 464));
        }
        C0ME3 pageContext2 = getPageContext();
        pageContext2.WE0(Reflection.getOrCreateKotlinClass(C1686680tst.class), pageContext2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 465));
        C0ME3 pageContext3 = getPageContext();
        pageContext3.WE0(Reflection.getOrCreateKotlinClass(C1686670tss.class), pageContext3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 466));
    }

    public final void LJII(final C20106213ez c20106213ez, final int i) {
        Aweme aweme = getAweme();
        if (aweme != null) {
            ItemImgDisplayManager.LJIIIIZZ(aweme);
        }
        if (C872460Y4j.LIZIZ(LIZ()) == null) {
            View rootView = getRootView();
            if (rootView != null) {
                TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.0tsZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d = System.currentTimeMillis();
                        C1686520tsd.LIZIZ(this.a.getAweme(), Integer.valueOf(i), c20106213ez.getId());
                        C09DR c09drLIZLLL = this.a.LIZLLL();
                        if (c09drLIZLLL != null) {
                            c09drLIZLLL.LJJLJ(c20106213ez);
                        }
                    }
                });
                return;
            }
            return;
        }
        this.d = System.currentTimeMillis();
        C1686520tsd.LIZIZ(getAweme(), Integer.valueOf(i), c20106213ez.LIZJ);
        C09DR c09drLIZLLL = LIZLLL();
        if (c09drLIZLLL == null) {
            return;
        }
        c09drLIZLLL.LJJLJ(c20106213ez);
    }
}
