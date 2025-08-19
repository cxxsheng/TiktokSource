package com.ss.android.ugc.aweme.lvideo.theater.newui.player;

import X.AbstractC942050aVs;
import X.C099H;
import X.C09DR;
import X.C0Y56;
import X.C1683950toU;
import X.C1683980toX;
import X.C1684210tou;
import X.C1684220tov;
import X.C1684910tq2;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693280u3X;
import X.C1693430u3m;
import X.C1695330u6q;
import X.C1697090u9g;
import X.C1697760uAl;
import X.C1CZ5;
import X.C1CZH;
import X.C778570UZg;
import X.InterfaceC1685040tqF;
import X.InterfaceC1685070tqI;
import X.InterfaceC1685090tqK;
import X.InterfaceC1689750txq;
import X.InterfaceC942030aVq;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lvideo.theater.newui.player.EntVideoPlayer;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS82S0201000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class EntVideoPlayer extends AbstractC942050aVs implements InterfaceC1689750txq {
    public final C1684910tq2 A;
    public C1684220tov n;
    public Context o;
    public FrameLayout p;
    public Aweme q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public long f11159t;
    public float u;
    public FrameLayout v;
    public FrameLayout w;
    public ImageView x;
    public DuxImageView y;
    public boolean z;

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

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tq2] */
    public EntVideoPlayer() {
        super(0);
        this.A = new C1CZH() { // from class: X.0tq2
            @Override // X.C1CZH
            public final void pause() {
                this.a.pause();
                InterfaceC942030aVq interfaceC942030aVq = this.a.a;
                if (interfaceC942030aVq != null) {
                    interfaceC942030aVq.onPause();
                }
            }

            @Override // X.C1CZH
            public final void play() {
                EntVideoPlayer entVideoPlayer = this.a;
                FrameLayout frameLayout = entVideoPlayer.p;
                if (frameLayout != null) {
                    entVideoPlayer.LIZJ(entVideoPlayer.q, frameLayout, entVideoPlayer.j);
                }
            }
        };
    }

    @Override // X.InterfaceC943460aY9
    public final void resume() {
        FrameLayout frameLayout = this.w;
        if (frameLayout != null) {
            LIZJ(this.q, frameLayout, this.j);
        }
    }

    public final void LJIIJ() {
        if (!this.z) {
            return;
        }
        ImageView imageView = this.x;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        this.z = false;
    }

    @Override // X.InterfaceC943460aY9
    public final ISimPlayer getPlayer() {
        C09DR player;
        DClientConfig dClientConfigLJJIII;
        C1684220tov c1684220tov = this.n;
        if (c1684220tov != null && (player = c1684220tov.getPlayer()) != null && (dClientConfigLJJIII = player.LJJIII()) != null) {
            return dClientConfigLJJIII.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC943460aY9
    public final void release() throws JSONException {
        C1684220tov c1684220tov = this.n;
        if (c1684220tov != null) {
            c1684220tov.release();
        }
        InterfaceC1685090tqK interfaceC1685090tqKLJI = LJI(Boolean.FALSE);
        if (interfaceC1685090tqKLJI != null) {
            interfaceC1685090tqKLJI.release();
        }
    }

    @Override // X.InterfaceC943460aY9
    public final void stop() {
        C09DR player;
        this.s = false;
        C1684220tov c1684220tov = this.n;
        if (c1684220tov != null && (player = c1684220tov.getPlayer()) != null) {
            player.stop();
        }
        InterfaceC1685090tqK interfaceC1685090tqKLJI = LJI(Boolean.TRUE);
        if (interfaceC1685090tqKLJI != null) {
            interfaceC1685090tqKLJI.onHide();
        }
        InterfaceC942030aVq interfaceC942030aVq = this.a;
        if (interfaceC942030aVq != null) {
            interfaceC942030aVq.onStop();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0036 A[PHI: r5
      0x0036: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:24:0x0034, B:22:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC943460aY9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r13.q
            if (r0 != 0) goto L5
            return
        L5:
            boolean r1 = r0.isCopyRightLongVideo()
            r0 = 1
            if (r1 == r0) goto Ld
            r0 = 0
        Ld:
            java.lang.String r6 = ""
            if (r0 == 0) goto L4c
            java.lang.String r2 = "ent_mix_player"
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r13.q
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r13.q
            if (r0 == 0) goto L22
            java.lang.String r4 = r0.getAid()
            if (r4 != 0) goto L23
        L22:
            r4 = r6
        L23:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r13.q
            if (r1 == 0) goto L33
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r1.lvideoBrief
            if (r0 == 0) goto L33
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L33
            java.lang.String r5 = r0.albumId
            if (r5 != 0) goto L36
        L33:
            r5 = r6
            if (r1 == 0) goto L43
        L36:
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r1.lvideoBrief
            if (r0 == 0) goto L43
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L43
            java.lang.String r0 = r0.episodeId
            if (r0 == 0) goto L43
            r6 = r0
        L43:
            long r7 = r13.f11159t
            r9 = 1
            r11 = 0
            r10 = r9
            X.C1690910tzi.LIZJ(r2, r3, r4, r5, r6, r7, r9, r10, r11)
            return
        L4c:
            android.widget.FrameLayout r0 = r13.p
            if (r0 == 0) goto L7e
            android.content.Context r4 = r0.getContext()
        L54:
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r13.q
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r13.q
            if (r0 == 0) goto L64
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L64
            r6 = r0
        L64:
            long r7 = r13.f11159t
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r13.q
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Integer r0 = r0.duration
            if (r0 == 0) goto L7b
            int r0 = r0.intValue()
            long r9 = (long) r0
        L74:
            java.lang.String r11 = "ent_mix_player"
            r12 = 0
            X.C1690910tzi.LIZLLL(r4, r5, r6, r7, r9, r11, r12)
            return
        L7b:
            r9 = 0
            goto L74
        L7e:
            r4 = 0
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.player.EntVideoPlayer.LIZ():void");
    }

    @Override // X.InterfaceC943460aY9
    public final void pause() {
        LVideoBriefStruct lVideoBriefStruct;
        String aid;
        C09DR player;
        this.s = false;
        C1684220tov c1684220tov = this.n;
        if (c1684220tov != null && (player = c1684220tov.getPlayer()) != null) {
            player.pause();
        }
        InterfaceC1685090tqK interfaceC1685090tqKLJI = LJI(Boolean.TRUE);
        if (interfaceC1685090tqKLJI != null) {
            interfaceC1685090tqKLJI.onHide();
        }
        InterfaceC942030aVq interfaceC942030aVq = this.a;
        if (interfaceC942030aVq != null) {
            interfaceC942030aVq.onPause();
        }
        if (this.r) {
            long j = this.f11159t;
            Aweme aweme = this.q;
            if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && lVideoBriefStruct.albumInfo != null) {
                IRelatedVideoService iRelatedVideoServiceLIZ = RelatedVideoServiceImpl.LIZ();
                Aweme aweme2 = this.q;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                Aweme aweme3 = this.q;
                Intrinsics.checkNotNull(aweme3);
                iRelatedVideoServiceLIZ.LJJIZ(j, aweme3, aid);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x006d A[PHI: r0
      0x006d: PHI (r0v7 X.09Gr) = (r0v6 X.09Gr), (r0v20 X.09Gr) binds: [B:14:0x0021, B:46:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x007e A[PHI: r1
      0x007e: PHI (r1v3 java.lang.String) = (r1v2 java.lang.String), (r1v5 java.lang.String), (r1v5 java.lang.String) binds: [B:52:0x007b, B:41:0x005f, B:43:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Long LJII() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.q
            r5 = 0
            if (r0 == 0) goto L84
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L84
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.IRelatedVideoService r1 = com.ss.android.ugc.aweme.RelatedVideoServiceImpl.LIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.q
            if (r0 == 0) goto L1b
            java.lang.String r0 = r0.getAid()
            if (r0 != 0) goto L1d
        L1b:
            java.lang.String r0 = ""
        L1d:
            X.09Gr r0 = r1.LJIILL(r0)
            if (r0 != 0) goto L6d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.q
            if (r0 == 0) goto L82
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L82
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L82
            java.lang.String r0 = r0.albumId
        L31:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L84
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.q
            if (r0 == 0) goto L80
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L80
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L80
            java.lang.String r0 = r0.episodeId
        L45:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L84
            com.ss.android.ugc.aweme.IRelatedVideoService r3 = com.ss.android.ugc.aweme.RelatedVideoServiceImpl.LIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r6.q
            if (r2 == 0) goto L7a
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r2.lvideoBrief
            if (r0 == 0) goto L7a
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L7a
            java.lang.String r1 = r0.albumId
        L5d:
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r2.lvideoBrief
            if (r0 == 0) goto L7e
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.episodeId
        L67:
            X.09Gr r0 = r3.LJI(r1, r0)
            if (r0 == 0) goto L84
        L6d:
            long r3 = r0.LIZIZ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L84
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            return r0
        L7a:
            r1 = r5
            if (r2 == 0) goto L7e
            goto L5d
        L7e:
            r0 = r5
            goto L67
        L80:
            r0 = r5
            goto L45
        L82:
            r0 = r5
            goto L31
        L84:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.player.EntVideoPlayer.LJII():java.lang.Long");
    }

    @Override // X.InterfaceC943460aY9
    public final void LJ(float f) {
        C09DR player;
        C1684220tov c1684220tov = this.n;
        if (c1684220tov != null && (player = c1684220tov.getPlayer()) != null) {
            player.setSpeed(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // X.InterfaceC943460aY9
    public final void mute(boolean z) {
        C09DR player;
        C09DR player2;
        this.f = z;
        if (z) {
            C1684220tov c1684220tov = this.n;
            if (c1684220tov != null && (player2 = c1684220tov.getPlayer()) != null) {
                player2.mute();
                return;
            }
            return;
        }
        C1684220tov c1684220tov2 = this.n;
        if (c1684220tov2 == null || (player = c1684220tov2.getPlayer()) == null) {
            return;
        }
        player.unMute();
    }

    public final boolean LJIIL(Aweme aweme) {
        Aweme aweme2;
        if ((aweme == null || !C1693080u3D.LJIIJ(aweme)) && (!C1693080u3D.LIZLLL(aweme) || ((aweme2 = this.q) != null && C1693090u3E.LJIIJ(aweme2)))) {
            if (C1693080u3D.LJIILIIL(aweme)) {
                Aweme aweme3 = this.q;
                if (aweme3 != null && C1693090u3E.LJIJI(aweme3)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC943460aY9
    public final void LIZIZ(Map<String, Object> param) {
        int iIntValue;
        int iIntValue2;
        C1684220tov c1684220tov;
        C09DR player;
        C09DR player2;
        Integer num;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        Object obj = param.get("position");
        if (obj != null && (numLIZ = C099H.LIZ(obj)) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 1;
        }
        Aweme aweme = this.q;
        if (aweme != null && (num = aweme.duration) != null) {
            iIntValue2 = num.intValue();
        } else {
            iIntValue2 = iIntValue;
        }
        float f = iIntValue / iIntValue2;
        C1684220tov c1684220tov2 = this.n;
        if (c1684220tov2 != null && (player2 = c1684220tov2.getPlayer()) != null) {
            player2.seek(f * 100);
        }
        if (Intrinsics.areEqual(param.get("play"), Boolean.TRUE) && (c1684220tov = this.n) != null && (player = c1684220tov.getPlayer()) != null) {
            player.resume();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 != 0) goto L4
            return r3
        L4:
            java.lang.String r1 = X.C1695730u7U.LJIIZILJ(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L12
            java.lang.String r1 = r5.getSeriesId()
        L12:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L43
            X.0u4p r2 = X.C1694080u4p.LIZIZ
            boolean r0 = r2.LJ(r5)
            if (r0 != 0) goto L57
            boolean r0 = r2.LIZJ(r1)
            if (r0 != 0) goto L57
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r5.lvideoBrief
            r1 = 0
            if (r0 == 0) goto L59
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L59
            java.lang.String r0 = r0.albumId
        L31:
            boolean r0 = r2.LIZJ(r0)
            if (r0 != 0) goto L57
            com.ss.ugc.aweme.EntertainmentProductStruct r0 = r5.entertainmentProductInfo
            if (r0 == 0) goto L3d
            java.lang.String r1 = r0.productIdStr
        L3d:
            boolean r0 = r2.LIZIZ(r1)
            if (r0 != 0) goto L57
        L43:
            X.0uAl r0 = X.C1697760uAl.LIZIZ
            boolean r0 = r0.LIZIZ(r5)
            if (r0 != 0) goto L58
            boolean r0 = X.C1693080u3D.LJIILIIL(r5)
            if (r0 == 0) goto L57
            boolean r0 = X.C1693090u3E.LJIJI(r5)
            if (r0 == 0) goto L58
        L57:
            r3 = 1
        L58:
            return r3
        L59:
            r0 = r1
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.player.EntVideoPlayer.LJIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public final InterfaceC1685090tqK LJI(Boolean bool) {
        String string;
        String string2;
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        String string3;
        String string4;
        IPaymentService iPaymentServiceLJIILJJIL;
        Object obj;
        Object obj2;
        String aid;
        Object obj3;
        Object obj4;
        InterfaceC1685090tqK interfaceC1685090tqKLJIILIIL = null;
        if (!LJIIL(this.q)) {
            return null;
        }
        Map<String, Object> map = this.i;
        if (map != null && (obj4 = map.get("enter_from")) != null) {
            string = obj4.toString();
        } else {
            string = null;
        }
        Map<String, Object> map2 = this.i;
        if (map2 != null && (obj3 = map2.get("previous_page")) != null) {
            string2 = obj3.toString();
        } else {
            string2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append('_');
        sb.append(string);
        sb.append('_');
        sb.append(string2);
        String strRelease = StringBuilderCache.release(sb);
        IPaymentService iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL();
        if (iPaymentServiceLJIILJJIL2 != null) {
            Aweme aweme = this.q;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL2.LJI(aid, strRelease);
            if (interfaceC1685090tqKLJI == null) {
            }
            return interfaceC1685090tqKLJI;
        }
        interfaceC1685090tqKLJI = null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Aweme aweme2 = this.q;
            if (aweme2 != null && LJIIL(aweme2)) {
                Map<String, Object> map3 = this.i;
                if (map3 != null && (obj2 = map3.get("enter_from")) != null) {
                    string3 = obj2.toString();
                } else {
                    string3 = null;
                }
                Map<String, Object> map4 = this.i;
                if (map4 != null && (obj = map4.get("previous_page")) != null) {
                    string4 = obj.toString();
                } else {
                    string4 = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(hashCode());
                sb2.append('_');
                sb2.append(string3);
                sb2.append('_');
                sb2.append(string4);
                String strRelease2 = StringBuilderCache.release(sb2);
                C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(aweme2);
                if (c1695330u6qLIZLLL != null && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null) {
                    C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZLLL, strRelease2);
                    c1693280u3X.LIZJ = this.o;
                    c1693280u3X.LIZLLL = this.A;
                    c1693280u3X.LJ = C778570UZg.LIZIZ.LIZ(aweme2, string3, string4, null, null, false);
                    interfaceC1685090tqKLJIILIIL = iPaymentServiceLJIILJJIL.LJIILIIL(c1693280u3X.LIZ());
                    if (interfaceC1685090tqKLJIILIIL != null) {
                        interfaceC1685090tqKLJIILIIL.LIZLLL(new C1CZ5() { // from class: X.0tq0
                            @Override // X.C1CZ5
                            public final void LJI(Long l) {
                            }

                            @Override // X.C1CZ5
                            public final void LJIJI() {
                            }

                            @Override // X.C1CZ5
                            public final void LJLJJI(C1670160tSF params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJJ(C1694230u54 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJJI(C1694220u53 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJJJLZIJ(C964790b6Y params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJFF(C1694220u53 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                InterfaceC942030aVq interfaceC942030aVq = this.a.a;
                                if (interfaceC942030aVq != null) {
                                    interfaceC942030aVq.LIZIZ(params.LIZJ, true);
                                }
                                this.a.LJIIJ();
                            }

                            @Override // X.C1CZ5
                            public final void LJII(C960790b06 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                InterfaceC942030aVq interfaceC942030aVq = this.a.a;
                                if (interfaceC942030aVq != null) {
                                    interfaceC942030aVq.LIZJ(1, params.LIZ);
                                }
                                this.a.LJIIJ();
                            }

                            @Override // X.C1CZ5
                            public final void LJIIJ(C960800b07 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                InterfaceC942030aVq interfaceC942030aVq = this.a.a;
                                if (interfaceC942030aVq != null) {
                                    interfaceC942030aVq.LIZJ(0, params.LIZ);
                                }
                                this.a.LJIIJ();
                            }

                            @Override // X.C1CZ5
                            public final void LJIILIIL(C1684710tpi params) {
                                C1684220tov c1684220tov;
                                InterfaceC1684120tol interfaceC1684120tolLIZJ;
                                Intrinsics.checkNotNullParameter(params, "params");
                                EntVideoPlayer entVideoPlayer = this.a;
                                if (!entVideoPlayer.z && (c1684220tov = entVideoPlayer.n) != null && (interfaceC1684120tolLIZJ = c1684220tov.LIZJ()) != null) {
                                    interfaceC1684120tolLIZJ.LIZLLL(new ALambdaS82S0201000_33(entVideoPlayer, 3, params, 12));
                                }
                                InterfaceC942030aVq interfaceC942030aVq = this.a.a;
                                if (interfaceC942030aVq != null) {
                                    interfaceC942030aVq.LIZ(params.LIZ);
                                }
                            }

                            @Override // X.C1CZ5
                            public final void LJIILJJIL(C1695330u6q paymentData) {
                                Aweme aweme3;
                                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("updateOriginData isPaid:");
                                EntVideoPlayer entVideoPlayer = this.a;
                                Object obj5 = paymentData.LJIL;
                                if (obj5 instanceof Aweme) {
                                    aweme3 = (Aweme) obj5;
                                } else {
                                    aweme3 = null;
                                }
                                sb3.append(entVideoPlayer.LJIIJJI(aweme3));
                                StringBuilderCache.release(sb3);
                                Aweme aweme4 = this.a.q;
                                if (aweme4 != null) {
                                    C1693430u3m.LIZIZ.LIZIZ(aweme4, paymentData);
                                }
                            }
                        });
                    }
                }
            }
            return interfaceC1685090tqKLJIILIIL;
        }
        return interfaceC1685090tqKLJI;
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        InterfaceC942030aVq interfaceC942030aVq;
        InterfaceC942030aVq interfaceC942030aVq2;
        String string;
        String aid;
        Intrinsics.checkNotNullParameter(newState, "newState");
        int status = newState.getStatus();
        if (status == DPlayerState.STATE_PLAYING.getStatus()) {
            InterfaceC942030aVq interfaceC942030aVq3 = this.a;
            if (interfaceC942030aVq3 != null) {
                interfaceC942030aVq3.LJ();
            }
            String aid2 = null;
            if (this.l != null && this.f2739m != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = this.l;
                Intrinsics.checkNotNull(l);
                long jLongValue = jCurrentTimeMillis - l.longValue();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Long l2 = this.f2739m;
                Intrinsics.checkNotNull(l2);
                long jLongValue2 = jCurrentTimeMillis2 - l2.longValue();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Map<String, Object> map = this.i;
                String str = "";
                if (map == null || (string = map.toString()) == null) {
                    string = "";
                }
                linkedHashMap.put("log_extra", string);
                linkedHashMap.put("first_frame_duration", String.valueOf(jLongValue));
                linkedHashMap.put("init_to_first_frame_duration", String.valueOf(jLongValue2));
                Aweme aweme = this.q;
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    str = aid;
                }
                linkedHashMap.put("from_content_id", str);
                linkedHashMap.put("player_type", UGCMonitor.TYPE_VIDEO);
                C1697090u9g.LJIILJJIL("ent-mix-player", "ent_video_player_invoke_play", linkedHashMap, null, null);
                this.f2739m = null;
                this.l = null;
            }
            Aweme aweme2 = this.q;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (!TextUtils.isEmpty(aid2)) {
                boolean zLJIIJJI = LJIIJJI(this.q);
                if (C1697760uAl.LIZIZ.LJIIL(this.q) && (interfaceC942030aVq2 = this.a) != null) {
                    Aweme aweme3 = this.q;
                    Intrinsics.checkNotNull(aweme3);
                    String aid3 = aweme3.getAid();
                    Intrinsics.checkNotNull(aid3);
                    interfaceC942030aVq2.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(aid3), zLJIIJJI);
                }
                if (zLJIIJJI) {
                    LJIIJ();
                    return;
                }
                return;
            }
            return;
        }
        if (status != DPlayerState.STATE_BUFFERING.getStatus() || (interfaceC942030aVq = this.a) == null) {
            return;
        }
        interfaceC942030aVq.onLoading();
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        InterfaceC942030aVq interfaceC942030aVq;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayProgressChange position:");
        sb.append(j);
        sb.append(" duration:");
        sb.append(j2);
        ALog.d("ent_mix_player", StringBuilderCache.release(sb));
        InterfaceC1685090tqK interfaceC1685090tqKLJI = LJI(Boolean.TRUE);
        if (interfaceC1685090tqKLJI != null) {
            interfaceC1685090tqKLJI.LJIIIZ(j / j2, j);
        }
        InterfaceC942030aVq interfaceC942030aVq2 = this.a;
        if (interfaceC942030aVq2 != null) {
            interfaceC942030aVq2.onTimeUpdate(j);
        }
        if (j == j2 && (interfaceC942030aVq = this.a) != null) {
            interfaceC942030aVq.onEnded();
        }
        this.f11159t = j;
        this.u = j / j2;
        this.s = true;
    }

    @Override // X.AbstractC942050aVs
    public final void LJFF(Object playerData, FrameLayout container) {
        Aweme aweme;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        ImageView imageView;
        DuxImageView duxImageView;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        Intrinsics.checkNotNullParameter(playerData, "playerData");
        Intrinsics.checkNotNullParameter(container, "container");
        UrlModel urlModel = null;
        if ((playerData instanceof Aweme) && (aweme = (Aweme) playerData) != null) {
            this.q = aweme;
            super.LJFF(playerData, container);
            this.o = container.getContext();
            this.p = container;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
            Object systemService = container.getContext().getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d2364, container);
            if (viewInflate instanceof FrameLayout) {
                frameLayout = (FrameLayout) viewInflate;
            } else {
                frameLayout = null;
            }
            this.v = frameLayout;
            if (frameLayout != null) {
                frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.hq8);
            } else {
                frameLayout2 = null;
            }
            this.w = frameLayout2;
            FrameLayout frameLayout3 = this.v;
            if (frameLayout3 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.hq5);
            } else {
                imageView = null;
            }
            this.x = imageView;
            FrameLayout frameLayout4 = this.v;
            if (frameLayout4 != null) {
                duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.hq6);
            } else {
                duxImageView = null;
            }
            this.y = duxImageView;
            Aweme aweme2 = this.q;
            if (aweme2 != null && (lVideoBriefStruct = aweme2.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                urlModel = albumInfoStruct.cover;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(urlModel);
            lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060091);
            lightenImageRequestBuilderLoad.intoImageView(this.y);
        }
    }

    @Override // X.AbstractC942050aVs, X.InterfaceC943460aY9
    public final void LIZJ(Object obj, FrameLayout viewContainer, Map<String, Object> propParam) {
        C1684220tov c1684220tov;
        C09DR player;
        C09DR player2;
        C09DR player3;
        C1684220tov c1684220tov2;
        C09DR player4;
        Integer numValueOf;
        String aid;
        InterfaceC942030aVq interfaceC942030aVq;
        String aid2;
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(propParam, "propParam");
        DuxImageView duxImageView = this.y;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
        if (this.s) {
            return;
        }
        C1684220tov c1684220tovLIZJ = null;
        if (this.r) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            Aweme aweme = this.q;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid2);
            if (!LJIIJJI(this.q) && LJIIJJI(awemeById)) {
                this.q = awemeById;
            }
        }
        if (this.z) {
            Aweme aweme2 = this.q;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (!TextUtils.isEmpty(aid)) {
                boolean zLJIIJJI = LJIIJJI(this.q);
                if (C1697760uAl.LIZIZ.LJIIL(this.q) && (interfaceC942030aVq = this.a) != null) {
                    Aweme aweme3 = this.q;
                    Intrinsics.checkNotNull(aweme3);
                    String aid3 = aweme3.getAid();
                    Intrinsics.checkNotNull(aid3);
                    interfaceC942030aVq.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(aid3), zLJIIJJI);
                }
                if (zLJIIJJI) {
                    LJIIJ();
                }
            }
            if (this.z) {
                return;
            }
        }
        this.s = true;
        if (this.r && (c1684220tov2 = this.n) != null && c1684220tov2.getPlayer() != null) {
            Boolean bool = Boolean.TRUE;
            InterfaceC1685090tqK interfaceC1685090tqKLJI = LJI(bool);
            if (interfaceC1685090tqKLJI != null) {
                interfaceC1685090tqKLJI.onShow();
            }
            Long lLJII = LJII();
            if (lLJII != null && (numValueOf = Integer.valueOf((int) lLJII.longValue())) != null) {
                LIZIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("position", numValueOf), TuplesKt.to("play", bool)));
            }
            C1684220tov c1684220tov3 = this.n;
            if (c1684220tov3 != null && (player4 = c1684220tov3.getPlayer()) != null) {
                player4.resume();
            }
            mute(this.f);
            return;
        }
        super.LIZJ(obj, viewContainer, propParam);
        FrameLayout frameLayout = this.w;
        if (frameLayout != null) {
            DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.ENT_MIX_PLAYER);
            builderDSL.LJIIIIZZ(AFLambdaS391S0000000_33.get$arr$(163));
            builderDSL.LJ(AFLambdaS391S0000000_33.get$arr$(164));
            builderDSL.LJFF(new ALambdaS917S0100000_33(this, 368));
            AFLambdaS391S0000000_33 gestureParams = AFLambdaS391S0000000_33.get$arr$(165);
            Intrinsics.checkNotNullParameter(gestureParams, "gestureParams");
            DClientConfig dClientConfig = builderDSL.LIZ;
            C1683980toX c1683980toX = new C1683980toX();
            gestureParams.invoke(c1683980toX);
            dClientConfig.LJIIJJI = c1683980toX;
            AFLambdaS391S0000000_33 volumeBrightnessParams = AFLambdaS391S0000000_33.get$arr$(166);
            Intrinsics.checkNotNullParameter(volumeBrightnessParams, "volumeBrightnessParams");
            DClientConfig dClientConfig2 = builderDSL.LIZ;
            C1683950toU c1683950toU = new C1683950toU();
            volumeBrightnessParams.invoke(c1683950toU);
            dClientConfig2.LJIJ = c1683950toU;
            c1684220tovLIZJ = C1684210tou.LIZJ(frameLayout, builderDSL.LIZJ());
        }
        this.n = c1684220tovLIZJ;
        if (c1684220tovLIZJ != null && (player3 = c1684220tovLIZJ.getPlayer()) != null) {
            player3.LJLZ(this);
        }
        C1684220tov c1684220tov4 = this.n;
        if (c1684220tov4 != null && (player2 = c1684220tov4.getPlayer()) != null) {
            player2.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI() { // from class: X.0tq1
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
                    return true;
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
                    String authorUid;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, Object> map = this.LIZ.i;
                    String aid4 = null;
                    if ((map instanceof Map) && map != null) {
                        linkedHashMap.putAll(map);
                    }
                    Aweme aweme4 = this.LIZ.q;
                    if (aweme4 != null) {
                        authorUid = aweme4.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    linkedHashMap.put("author_id", authorUid);
                    Aweme aweme5 = this.LIZ.q;
                    if (aweme5 != null) {
                        aid4 = aweme5.getAid();
                    }
                    linkedHashMap.put("group_id", aid4);
                    linkedHashMap.put("percentage", Float.valueOf(this.LIZ.u));
                    return linkedHashMap;
                }
            });
        }
        C1684220tov c1684220tov5 = this.n;
        if (c1684220tov5 != null) {
            c1684220tov5.LJIILL(new C0Y56() { // from class: X.0toj
                @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
                public final int modelType() {
                    return 0;
                }

                @Override // X.C0Y56
                public final InterfaceC1684060tof getPlayModel() {
                    final EntVideoPlayer entVideoPlayer = this.a;
                    return new InterfaceC1684060tof() { // from class: X.0toi
                        @Override // X.InterfaceC1684060tof
                        public final RenderType LIZIZ() {
                            return null;
                        }

                        @Override // X.InterfaceC1684060tof
                        @Deprecated(message = "直接用videoSize", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.o.oplayer.model.DIPlayModel.videoSize", imports = {}))
                        public final Float LIZJ() {
                            return null;
                        }

                        @Override // X.InterfaceC1684060tof
                        public final Drawable LIZLLL() {
                            return null;
                        }

                        @Override // X.InterfaceC1684060tof
                        public final Drawable LJ() {
                            return null;
                        }

                        @Override // X.InterfaceC1684060tof
                        public final FakeHorizontalStruct LJFF() {
                            return null;
                        }

                        @Override // X.InterfaceC1684060tof
                        public final BlurOptions LJI() {
                            return null;
                        }

                        @Override // X.InterfaceC1684060tof
                        public final UrlModel LJII() {
                            return null;
                        }

                        @Override // X.InterfaceC1684060tof
                        public final Pair<Float, Float> getContainerSize() {
                            return null;
                        }

                        @Override // X.InterfaceC1684060tof
                        public final String id() {
                            return null;
                        }

                        @Override // X.InterfaceC1684060tof
                        public final C1683440tnf LIZ() {
                            int width;
                            Video video;
                            Video video2;
                            Aweme aweme4 = entVideoPlayer.q;
                            int height = 0;
                            if (aweme4 != null && (video2 = aweme4.getVideo()) != null) {
                                width = video2.getWidth();
                            } else {
                                width = 0;
                            }
                            Aweme aweme5 = entVideoPlayer.q;
                            if (aweme5 != null && (video = aweme5.getVideo()) != null) {
                                height = video.getHeight();
                            }
                            return new C1683440tnf(width, height);
                        }
                    };
                }
            });
        }
        if (obj != null && (obj instanceof Aweme) && (c1684220tov = this.n) != null && (player = c1684220tov.getPlayer()) != null) {
            this.r = true;
            Boolean bool2 = Boolean.TRUE;
            InterfaceC1685090tqK interfaceC1685090tqKLJI2 = LJI(bool2);
            if (interfaceC1685090tqKLJI2 != null) {
                interfaceC1685090tqKLJI2.LJJIFFI(this.A);
            }
            InterfaceC1685090tqK interfaceC1685090tqKLJI3 = LJI(bool2);
            if (interfaceC1685090tqKLJI3 != null) {
                interfaceC1685090tqKLJI3.onShow();
            }
            this.l = Long.valueOf(System.currentTimeMillis());
            player.LJJLJ(InterfaceC1685040tqF.LIZIZ.LIZIZ((Aweme) obj, new ALambdaS506S0200000_33(this, obj, 41)));
        }
    }
}
