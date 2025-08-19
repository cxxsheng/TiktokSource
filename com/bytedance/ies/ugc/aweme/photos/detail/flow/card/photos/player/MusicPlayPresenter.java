package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player;

import X.C1068520dnr;
import X.C1072130dtg;
import X.C1072200dtn;
import X.C1075030dyM;
import X.C1075170dya;
import X.C1214150hak;
import X.C1299130jno;
import X.C20055213Sh;
import X.C20073313Zg;
import X.C506630Jn8;
import X.InterfaceC1068150dnG;
import Y.ACListenerS37S0200000_24;
import Y.AObjectS87S0200000_33;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PlayStateEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public abstract class MusicPlayPresenter extends BasePlayPresenter implements OnUIPlayListener {
    public static final /* synthetic */ int w = 0;
    public DuxImageView n;
    public String p;
    public String q;
    public boolean r;
    public boolean s;
    public boolean u;
    public boolean v;
    public final OwnerViewModelLazy o = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1068520dnr.class), new ALambdaS864S0100000_33((InterfaceC1068150dnG) this, 78), null);

    /* renamed from: t, reason: collision with root package name */
    public float f7754t = -1.0f;

    public abstract void LJJJJZ(String str);

    public abstract void LJJJJZI(String str);

    public abstract void LJJJLL();

    public abstract void LJJJLZIJ();

    public void LJJL() {
    }

    public abstract void LJJLIIIIJ();

    public abstract void LJJLIIIJ();

    public abstract void LJJLIIIJILLIZJL(float f);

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

    @Override // X.AbstractC1077990e38
    public void LJJIJ() {
        this.f7752m = null;
        this.u = false;
    }

    public final C1072130dtg LJJJLIIL() {
        return LJJJJIZL().f;
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        DuxImageView duxImageView = this.n;
        DuxImageView duxImageView2 = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMute");
            duxImageView = null;
        }
        C1214150hak.LJFF(duxImageView, C1299130jno.LIZ(LJJJI()));
        boolean z = LJJIZ().LJ;
        DuxImageView duxImageView3 = this.n;
        if (duxImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMute");
        } else {
            duxImageView2 = duxImageView3;
        }
        ViewExtentionKt.LIZIZ(duxImageView2, z);
        ((C1068520dnr) this.o.getValue()).a.LJFF(getOwner(), new C506630Jn8(new ALambdaS908S0100000_24(this, 41)));
        LJJJLIIL().LJI(getOwner(), new ALambdaS908S0100000_24((BasePlayPresenter) this, 37), new C1075170dya(new ALambdaS908S0100000_24((BasePlayPresenter) this, 38)));
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        String urlKey;
        float f;
        VideoUrlModel playAddr;
        DuxImageView duxImageView = (DuxImageView) LJJII(R.id.j6u);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS37S0200000_24(this, duxImageView, 2));
        this.n = duxImageView;
        this.p = LJJJI().getAid();
        Video video = LJJJI().getVideo();
        if (video != null && (playAddr = video.getPlayAddr()) != null) {
            urlKey = playAddr.getUrlKey();
        } else {
            urlKey = null;
        }
        this.q = urlKey;
        if (LJJJI().imageAlbumMusicInfo != null) {
            f = r0.volume / 100.0f;
        } else {
            f = -1.0f;
        }
        this.f7754t = f;
        LJJJLL();
        C1072130dtg<Lifecycle.Event> c1072130dtg = ((C1068520dnr) new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1068520dnr.class), new ALambdaS864S0100000_33(this, 77), null).getValue()).a;
        c1072130dtg.LJ(new AObjectS87S0200000_33(c1072130dtg, this, 0));
        LJJJJIZL().a.LIZLLL(LJJJ(), new C506630Jn8(new ALambdaS917S0100000_33(this, 66)));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.BasePlayPresenter
    public final boolean LJJJJL(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (!this.u) {
            return false;
        }
        this.u = false;
        LJJJJZ(trigger);
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.BasePlayPresenter
    public final boolean LJJJJLI(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (LJJIZ().LJ && !this.u) {
            this.u = true;
            LJJJJZI(trigger);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        if (!this.v) {
            return;
        }
        this.v = false;
        LJJLIIIJ();
        LJJJJ().f.setValue(Unit.INSTANCE);
        LJJJZ("pause_play");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        this.v = true;
        LJJLIIIIJ();
        LJJJJ().e.setValue(Unit.INSTANCE);
        LJJJZ("resume_play");
    }

    public final void LJJJZ(String str) {
        C1072200dtn c1072200dtnLJJJJIZL = LJJJJIZL();
        PlayStateEvent playStateEvent = new PlayStateEvent(LJJJI().getAid(), str);
        c1072200dtnLJJJJIZL.getClass();
        c1072200dtnLJJJJIZL.c = !Intrinsics.areEqual(playStateEvent.LIZIZ, "pause_play");
        c1072200dtnLJJJJIZL.b.setValue(playStateEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        LJJLIIIJ();
        LJJJJ().g.setValue(mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        this.v = true;
        LJJLIIIIJ();
        LJJJJ().d.setValue(Unit.INSTANCE);
        LJJJZ("first_frame");
    }

    public final PlayRequest LJJJJLL(Aweme aweme, Function1<? super C20073313Zg, Unit> custom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(custom, "custom");
        C20073313Zg c20073313Zg = new C20073313Zg();
        SimVideo simVideoLJIIJ = C20055213Sh.LJIIJ(aweme.getAid(), aweme.getVideo());
        if (simVideoLJIIJ != null) {
            simVideoLJIIJ.setSourceId(this.p);
        } else {
            simVideoLJIIJ = null;
        }
        PlayRequest playRequest = c20073313Zg.LIZ;
        playRequest.LIZJ = simVideoLJIIJ;
        boolean z = true;
        if (!this.s && this.f7754t != 0.0f) {
            z = false;
        }
        playRequest.LJJJJLL = z;
        c20073313Zg.LJ("slides_music");
        c20073313Zg.LIZ.setRequireSurface(false);
        ImageAlbumMusicInfo imageAlbumMusicInfo = aweme.imageAlbumMusicInfo;
        if (imageAlbumMusicInfo != null) {
            int i = imageAlbumMusicInfo.beginTime;
            PlayRequest playRequest2 = c20073313Zg.LIZ;
            playRequest2.LJIIJJI = i;
            playRequest2.LJIIL = imageAlbumMusicInfo.endTime;
        }
        custom.invoke(c20073313Zg);
        return c20073313Zg.LIZ();
    }

    public void onPlayProgressChange(String str, long j, long j2) {
        C1075030dyM c1075030dyMLJJJJ = LJJJJ();
        MusicProgressParams musicProgressParams = new MusicProgressParams(LJJJI().getAid(), j, j2);
        c1075030dyMLJJJJ.getClass();
        c1075030dyMLJJJJ.h.setValue(musicProgressParams);
    }
}
