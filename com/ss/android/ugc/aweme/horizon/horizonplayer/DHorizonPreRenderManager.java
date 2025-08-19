package com.ss.android.ugc.aweme.horizon.horizonplayer;

import X.AbstractC20120213hF;
import X.C13TW;
import X.C20120413hH;
import X.C20120513hI;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689720txn;
import X.InterfaceC1689750txq;
import X.InterfaceC20076613aD;
import X.InterfaceC20120813hL;
import X.InterfaceC20176913qO;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.horizon.ab.HorizonReleaseSurfaceOpt;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesSurfaceViewExperiment;
import com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonPreRenderManager;
import com.ss.android.ugc.aweme.horizon.horizonplayer.PreRenderType;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DHorizonPreRenderManager extends AbstractC20120213hF {
    public final boolean LIZJ;
    public final RenamedLruCache<String, PreRenderType> LIZLLL;
    public InterfaceC20120813hL LJ;
    public VideoSurfaceHolderImpl LJFF;
    public String LJI;
    public final C20120513hI LJII;

    public final void LIZLLL() {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.LJFF;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.LJII(this.LJII);
        }
        this.LJ = null;
        this.LJFF = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.13hI] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.13hJ] */
    public DHorizonPreRenderManager(final C20120413hH varHolder) {
        boolean z;
        super(varHolder);
        Intrinsics.checkNotNullParameter(varHolder, "varHolder");
        if (!HorizonReleaseSurfaceOpt.LIZ() && !SlidesSurfaceViewExperiment.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        this.LIZLLL = new RenamedLruCache<>(5);
        this.LJI = "";
        InterfaceC1689750txq interfaceC1689750txq = new InterfaceC1689750txq() { // from class: X.0XxD
            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z2) {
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
            public final /* synthetic */ void onBuffering(String str, boolean z2) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z2) {
                OnUIPlayListener.CC.$default$onBuffering(this, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z2) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z2) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z2) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z2);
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
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z2);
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
            public final /* synthetic */ void onPlayStop(String str, boolean z2) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z2);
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

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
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
            public final /* synthetic */ void onSeekEnd(String str, boolean z2) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z2);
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
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                DHorizonPreRenderManager dHorizonPreRenderManager = this.a;
                dHorizonPreRenderManager.LJI = str;
                dHorizonPreRenderManager.LIZJ(PreRenderType.FIRST_FRAME);
            }
        };
        ?? r1 = new InterfaceC1689720txn() { // from class: X.13hJ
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
            public final void LJJIJIIJI(String str, HashMap map, boolean z2) {
                PreRenderType preRenderTypeRemove;
                Intrinsics.checkNotNullParameter(map, "map");
                if (str != null && (preRenderTypeRemove = this.a.LIZLLL.remove(str)) != null) {
                    map.put("had_prepare", Integer.valueOf(preRenderTypeRemove.getType()));
                }
            }
        };
        this.LJII = new InterfaceC20176913qO() { // from class: X.13hI
            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceDestroyed() {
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
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                View view;
                DHorizonPreRenderManager dHorizonPreRenderManager = this.a;
                if (dHorizonPreRenderManager.LIZJ) {
                    WeakHashMap<View, String> weakHashMap = varHolder.LIZLLL;
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl = dHorizonPreRenderManager.LJFF;
                    if (videoSurfaceHolderImpl != null) {
                        view = videoSurfaceHolderImpl.getView();
                    } else {
                        view = null;
                    }
                    weakHashMap.put(view, "");
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.a.LJFF;
                    if (videoSurfaceHolderImpl2 != null) {
                        videoSurfaceHolderImpl2.LIZJ();
                    }
                }
                this.a.LIZJ(PreRenderType.SURFACE_AVAILABLE);
            }
        };
        this.LIZIZ.getPlayer().LJLZ(interfaceC1689750txq);
        this.LIZIZ.getPlayer().LLILLIZIL(r1);
    }

    public final void LIZJ(PreRenderType preRenderType) {
        InterfaceC20076613aD interfaceC20076613aDLIZIZ;
        String strLIZ;
        InterfaceC20120813hL interfaceC20120813hL = this.LJ;
        String key = null;
        if (interfaceC20120813hL != null) {
            interfaceC20076613aDLIZIZ = interfaceC20120813hL.LIZIZ();
        } else {
            interfaceC20076613aDLIZIZ = null;
        }
        InterfaceC20120813hL interfaceC20120813hL2 = this.LJ;
        if (interfaceC20120813hL2 != null) {
            strLIZ = interfaceC20120813hL2.LIZ();
        } else {
            strLIZ = null;
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.LJFF;
        if (interfaceC20076613aDLIZIZ != null && videoSurfaceHolderImpl != null) {
            if (Intrinsics.areEqual(videoSurfaceHolderImpl, this.LIZ.LJFF)) {
                LIZLLL();
                return;
            }
            String key2 = interfaceC20076613aDLIZIZ.getKey();
            InterfaceC20076613aD interfaceC20076613aD = this.LIZ.LJ;
            if (interfaceC20076613aD != null) {
                key = interfaceC20076613aD.getKey();
            }
            if (Intrinsics.areEqual(key2, key)) {
                LIZLLL();
                return;
            }
            if (!videoSurfaceHolderImpl.isTextureAvailable()) {
                return;
            }
            if ((strLIZ != null && StringExtKt.isNotNullOrEmpty(strLIZ) && !Intrinsics.areEqual(strLIZ, "emptyKey") && !Intrinsics.areEqual(strLIZ, this.LJI)) || this.LIZIZ.getPlayer().LJLIIIL(interfaceC20076613aDLIZIZ.getKey()) != 100) {
                return;
            }
            if (!(interfaceC20076613aDLIZIZ instanceof C13TW)) {
                LIZLLL();
                return;
            }
            C13TW c13tw = (C13TW) interfaceC20076613aDLIZIZ;
            this.LIZLLL.put(c13tw.getKey(), preRenderType);
            this.LIZIZ.getPlayer().LJJJJZI(InterfaceC1685040tqF.LIZIZ.LIZJ(c13tw.getKey(), c13tw.a, new ALambdaS513S0200000_40(interfaceC20076613aDLIZIZ, videoSurfaceHolderImpl, 30)));
            LIZLLL();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预渲染拦截：数据为空 ,key = ");
        if (interfaceC20076613aDLIZIZ != null) {
            key = interfaceC20076613aDLIZIZ.getKey();
        }
        sb.append(key);
        StringBuilderCache.release(sb);
        LIZLLL();
    }
}
