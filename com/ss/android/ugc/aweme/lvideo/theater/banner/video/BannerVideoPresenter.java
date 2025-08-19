package com.ss.android.ugc.aweme.lvideo.theater.banner.video;

import X.AbstractC869440Xwx;
import X.C09DR;
import X.C09HI;
import X.C1689340txB;
import X.C20106213ez;
import X.C2394009Jn;
import X.C2394809Jv;
import X.C2395209Jz;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689750txq;
import X.InterfaceC2394209Jp;
import Y.AObjectS144S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import com.ss.android.ugc.aweme.lvideo.theater.model.SimpleVideoInfo;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayDataType;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class BannerVideoPresenter extends LVTBasePlayerPresenter<C2394809Jv> implements InterfaceC1689750txq {
    public final Fragment h;
    public final C09HI i;
    public final C2394009Jn j;
    public final LVTPlayerViewModel k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public BlockItem f11137m;
    public Job n;
    public C2395209Jz o;
    public final AObjectS144S0100000_4 p;
    public final AObjectS144S0100000_4 q;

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

    @Override // com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter
    public final TrackUtils.Module U() {
        return TrackUtils.Module.Banner;
    }

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
        b0();
    }

    @Override // X.InterfaceC1689750txq
    public final void onPrepared() {
        T();
    }

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
        c0();
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        a0();
    }

    public final void i0() {
        Job job = this.n;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.n = BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new BannerVideoPresenter$checkPlayStatusAndSwitch$1(this, null), 3, null);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        SimpleVideoInfo videoInfo;
        String vid;
        k0();
        BlockItem blockItem = this.f11137m;
        if (blockItem != null && (videoInfo = blockItem.getVideoInfo()) != null && (vid = videoInfo.getVid()) != null) {
            this.i.onItemEvent(vid, "completed");
        }
    }

    public final void k0() {
        MutableLiveData<Boolean> mutableLiveData;
        C2394809Jv c2394809Jv = (C2394809Jv) V().LIZIZ();
        C2394009Jn c2394009Jn = c2394809Jv.f1323m;
        if (c2394009Jn != null && (mutableLiveData = c2394009Jn.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && c2394809Jv.isSelected()) {
            c2394809Jv.playDone();
        }
        m0();
    }

    public final void m0() {
        String vid;
        SimpleVideoInfo videoInfo;
        LVTPlayerViewModel lVTPlayerViewModel = this.k;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("banner:");
        BlockItem blockItem = this.f11137m;
        if (blockItem != null && (videoInfo = blockItem.getVideoInfo()) != null) {
            vid = videoInfo.getVid();
        } else {
            vid = null;
        }
        sb.append(vid);
        lVTPlayerViewModel.dl1(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayStop() {
        d0();
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter, com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C09DR player;
        C09DR player2;
        super.onUnBind();
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
            player2.LLJIJIL(this);
        }
        C2395209Jz c2395209Jz = this.o;
        if (c2395209Jz != null) {
            InterfaceC1684230tow interfaceC1684230tow2 = this.a;
            if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
                player.LLJIJIL(c2395209Jz);
            }
            c2395209Jz.LIZJ();
            this.o = null;
        }
    }

    public final void LIZLLL() {
        DPlayerState playerState;
        DPlayerState playerState2;
        BlockItem blockItem;
        C09DR player;
        String vid;
        String videoModelJson;
        C09DR player2;
        C09DR player3;
        if (!((BannerViewHolder) V().LIZIZ()).isSelected()) {
            return;
        }
        i0();
        if (!Intrinsics.areEqual(this.j.c.getValue(), Boolean.TRUE)) {
            return;
        }
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        String vid2 = null;
        if (interfaceC1684230tow != null && (player3 = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player3.getPlayerState();
        } else {
            playerState = null;
        }
        if (playerState != DPlayerState.STATE_PLAYING) {
            InterfaceC1684230tow interfaceC1684230tow2 = this.a;
            if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
                playerState2 = player2.getPlayerState();
            } else {
                playerState2 = null;
            }
            if (playerState2 == DPlayerState.STATE_PREPARE || (blockItem = this.f11137m) == null) {
                return;
            }
            LVTPlayerViewModel lVTPlayerViewModel = this.k;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("banner:");
            SimpleVideoInfo videoInfo = blockItem.getVideoInfo();
            if (videoInfo != null) {
                vid2 = videoInfo.getVid();
            }
            sb.append(vid2);
            Long lZk1 = lVTPlayerViewModel.Zk1(StringBuilderCache.release(sb));
            InterfaceC1684230tow interfaceC1684230tow3 = this.a;
            if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
                C1689340txB c1689340txB = InterfaceC1685040tqF.LIZIZ;
                SimpleVideoInfo videoInfo2 = blockItem.getVideoInfo();
                if (videoInfo2 == null || (vid = videoInfo2.getVid()) == null) {
                    vid = "NO_VID";
                }
                SimpleVideoInfo videoInfo3 = blockItem.getVideoInfo();
                if (videoInfo3 == null || (videoModelJson = videoInfo3.getVideoModelJson()) == null) {
                    videoModelJson = "";
                }
                ALambdaS506S0200000_33 aLambdaS506S0200000_33 = new ALambdaS506S0200000_33(this, lZk1, 37);
                c1689340txB.getClass();
                c1689340txB.LIZ.getClass();
                C20106213ez c20106213ez = new C20106213ez(vid, DPlayDataType.DASH_STR);
                aLambdaS506S0200000_33.invoke(c20106213ez);
                c20106213ez.LJIIJ = videoModelJson;
                c20106213ez.LJJLI();
                player.LJJLJ(c20106213ez);
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        if (z) {
            X();
        } else {
            Y();
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.09Jz] */
    @Override // com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter
    public final void Z(QModel qModel) {
        C09DR player;
        C09DR player2;
        Job job = this.n;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
            player2.LJLZ(this);
        }
        if (!(qModel instanceof InterfaceC2394209Jp)) {
            return;
        }
        InterfaceC2394209Jp interfaceC2394209Jp = (InterfaceC2394209Jp) qModel;
        this.f11137m = interfaceC2394209Jp.getBlockItem();
        interfaceC2394209Jp.getLogPbString();
        this.l = 0L;
        this.j.c.observe(this.h, this.p, false);
        this.j.b.observe(this.h, this.q);
        this.o = new AbstractC869440Xwx() { // from class: X.09Jz
            @Override // X.AbstractC869440Xwx
            public final Boolean LIZIZ() {
                C09DR player3;
                C1689490txQ playInfo;
                InterfaceC1684230tow interfaceC1684230tow2 = this.b.a;
                if (interfaceC1684230tow2 != null && (player3 = interfaceC1684230tow2.getPlayer()) != null && (playInfo = player3.getPlayInfo()) != null) {
                    return Boolean.valueOf(playInfo.isLoop());
                }
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC869440Xwx
            public final Map<String, Object> LIZ() {
                int iDl1;
                String str;
                String str2;
                Integer numValueOf;
                Long lValueOf;
                String albumId;
                String str3;
                Integer numValueOf2;
                String str4;
                AlbumInfoStruct albumInfo;
                AlbumInfoStruct albumInfo2;
                ContentChargeStruct contentChargeStruct;
                AlbumInfoStruct albumInfo3;
                EpisodeInfoStructNew episodeInfoStruct;
                EpisodeInfoStructNew episodeInfoStruct2;
                AlbumInfoStruct albumInfo4;
                AlbumInfoStruct albumInfo5;
                SimpleVideoInfo videoInfo;
                String vid;
                BlockItem blockItem = this.b.f11137m;
                if (blockItem != null && (videoInfo = blockItem.getVideoInfo()) != null && (vid = videoInfo.getVid()) != null) {
                    iDl1 = this.b.i.dl1(vid, "completed");
                } else {
                    iDl1 = 0;
                }
                Pair[] pairArr = new Pair[12];
                pairArr[0] = TuplesKt.to("enter_from", this.b.i.g);
                pairArr[1] = TuplesKt.to("previous_page", this.b.i.h);
                if (this.b.j.i) {
                    str = "carousel";
                } else {
                    str = "change";
                }
                pairArr[2] = TuplesKt.to("banner_style", str);
                pairArr[3] = TuplesKt.to("is_replay", Integer.valueOf(iDl1));
                BlockItem blockItem2 = this.b.f11137m;
                EntertainmentProductStruct entertainmentProductStruct = null;
                if (blockItem2 != null && (albumInfo5 = blockItem2.getAlbumInfo()) != null) {
                    str2 = albumInfo5.awemeId;
                } else {
                    str2 = null;
                }
                pairArr[4] = TuplesKt.to("group_id", str2);
                BlockItem blockItem3 = this.b.f11137m;
                if (blockItem3 != null && (albumInfo4 = blockItem3.getAlbumInfo()) != null) {
                    numValueOf = Integer.valueOf(albumInfo4.groupSource);
                } else {
                    numValueOf = null;
                }
                pairArr[5] = TuplesKt.to("group_source", numValueOf);
                BlockItem blockItem4 = this.b.f11137m;
                if (blockItem4 != null && (episodeInfoStruct2 = blockItem4.getEpisodeInfoStruct()) != null) {
                    lValueOf = Long.valueOf(episodeInfoStruct2.episodeType);
                } else {
                    lValueOf = null;
                }
                pairArr[6] = TuplesKt.to("episode_type", lValueOf);
                BlockItem blockItem5 = this.b.f11137m;
                if (blockItem5 != null) {
                    albumId = blockItem5.getAlbumId();
                } else {
                    albumId = null;
                }
                pairArr[7] = TuplesKt.to("album_id", albumId);
                BlockItem blockItem6 = this.b.f11137m;
                if (blockItem6 != null && (episodeInfoStruct = blockItem6.getEpisodeInfoStruct()) != null) {
                    str3 = episodeInfoStruct.episodeId;
                } else {
                    str3 = null;
                }
                pairArr[8] = TuplesKt.to("episode_id", str3);
                BlockItem blockItem7 = this.b.f11137m;
                if (blockItem7 != null && (albumInfo3 = blockItem7.getAlbumInfo()) != null) {
                    numValueOf2 = Integer.valueOf(albumInfo3.label);
                } else {
                    numValueOf2 = null;
                }
                pairArr[9] = TuplesKt.to("payment_type", Integer.valueOf(TrackUtils.LIZJ(numValueOf2)));
                BlockItem blockItem8 = this.b.f11137m;
                if (blockItem8 != null && (albumInfo2 = blockItem8.getAlbumInfo()) != null && (contentChargeStruct = albumInfo2.chargeInfo) != null && contentChargeStruct.hasPaid) {
                    str4 = ProfileManager.VERSION;
                } else {
                    str4 = "0";
                }
                pairArr[10] = TuplesKt.to("lv_payment_status", str4);
                BlockItem blockItem9 = this.b.f11137m;
                if (blockItem9 != null && (albumInfo = blockItem9.getAlbumInfo()) != null) {
                    entertainmentProductStruct = albumInfo.productInfo;
                }
                pairArr[11] = TuplesKt.to("free_type", C2379609Dz.LIZLLL(entertainmentProductStruct));
                return MapsKt__MapsKt.mapOf(pairArr);
            }
        };
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
            C2395209Jz c2395209Jz = this.o;
            Intrinsics.checkNotNull(c2395209Jz);
            player.LJLZ(c2395209Jz);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        DPlayerState playerState;
        C09DR player;
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player.getPlayerState();
        } else {
            playerState = null;
        }
        if (playerState != DPlayerState.STATE_PLAYING) {
            return;
        }
        this.l = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerVideoPresenter(Fragment fragment, C09HI trackVM, C2394009Jn bannerVM, LVTPlayerViewModel playerVM) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(trackVM, "trackVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        this.h = fragment;
        this.i = trackVM;
        this.j = bannerVM;
        this.k = playerVM;
        this.p = new AObjectS144S0100000_4(this, 199);
        this.q = new AObjectS144S0100000_4(this, 198);
    }
}
