package com.ss.android.ugc.aweme.lvideo.theater.recommend;

import X.C09DR;
import X.C09HI;
import X.C09KL;
import X.C1301740js1;
import X.C1695730u7U;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1685070tqI;
import X.InterfaceC1689750txq;
import Y.ACListenerS42S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.theater.collect.LVTCollectViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.model.PreviewLVideo;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class RecommendVideoPresenter extends LVTBasePlayerPresenter<RecommendVideoVH> implements InterfaceC1689750txq {
    public final Fragment h;
    public final Lazy i;
    public final Lazy j;
    public Job k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super Long, Unit> f11162m;
    public Function0<Unit> n;
    public Function1<? super Long, Unit> o;
    public Function0<Unit> p;
    public boolean q;
    public boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public PreviewConfig f11163t;
    public int u;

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
        return TrackUtils.Module.Recommend;
    }

    @Override // X.InterfaceC1689750txq
    public final void onPrepared() {
        T();
    }

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
        c0();
    }

    public final LVTPlayerViewModel i0() {
        return (LVTPlayerViewModel) this.i.getValue();
    }

    public final C09HI k0() {
        return (C09HI) this.j.getValue();
    }

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
        b0();
        Function0<Unit> function0 = this.p;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        Function0<Unit> function0 = this.n;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        a0();
        m0(false);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayStop() {
        d0();
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter, com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Job job = this.k;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        LineProgressBar lineProgressBar = (LineProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(V().LIZIZ().itemView, R.id.lr5);
        if (lineProgressBar != null) {
            lineProgressBar.onDestroyView();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, z);
        if (z) {
            X();
        } else {
            Y();
        }
        m0(z);
    }

    public final void o0(Function0<Unit> playDone) {
        Intrinsics.checkNotNullParameter(playDone, "playDone");
        this.n = playDone;
        this.f11162m = new ALambdaS888S0100000_4(this, 561);
    }

    public final void p0(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LVTPlayerViewModel lVTPlayerViewModelI0 = i0();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend:");
        sb.append(aid);
        lVTPlayerViewModelI0.dl1(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter
    public final void Z(final QModel qModel) {
        C09DR player;
        C09DR player2;
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
            player2.LJLZ(this);
        }
        if (!(qModel instanceof PreviewLVideo) || !(qModel instanceof PreviewLVideo)) {
            return;
        }
        final String json = GsonUtil.toJson(((PreviewLVideo) qModel).getLogPbBean());
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
            player.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI() { // from class: X.09H6
                @Override // X.InterfaceC1685070tqI
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZIZ() {
                    return false;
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
                public final Map<String, Object> onReportVideoPlayFinishEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayTimeEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayEvent() {
                    this.onHighLightPlayEvent(((PreviewLVideo) qModel).getPreviewInfo().LIZ(), this.k0().g);
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> commonParams() {
                    String aid;
                    String str;
                    Integer numValueOf;
                    String strLJIIZILJ;
                    String strLJIJJLI;
                    Long lValueOf;
                    Integer numValueOf2;
                    String strLJIIJ;
                    Pair[] pairArr = new Pair[17];
                    pairArr[0] = TuplesKt.to("log_pb", json);
                    pairArr[1] = TuplesKt.to("enter_from", this.k0().g);
                    pairArr[2] = TuplesKt.to("module", TrackUtils.Module.Recommend.getValue());
                    pairArr[3] = TuplesKt.to("previous_page", this.k0().h);
                    pairArr[4] = TuplesKt.to("entrance", this.k0().a);
                    Aweme awemeLIZ = ((PreviewLVideo) qModel).getPreviewInfo().LIZ();
                    EntertainmentProductStruct entertainmentProductStruct = null;
                    if (awemeLIZ != null) {
                        aid = awemeLIZ.getAid();
                    } else {
                        aid = null;
                    }
                    pairArr[5] = TuplesKt.to("group_id", aid);
                    if (this.r) {
                        str = LiveAudienceAvatarConfig.DEFAULT;
                    } else {
                        str = "auto";
                    }
                    pairArr[6] = TuplesKt.to("play_mode", str);
                    pairArr[7] = TuplesKt.to("is_landscape_status", 0);
                    Aweme awemeLIZ2 = ((PreviewLVideo) qModel).getPreviewInfo().LIZ();
                    if (awemeLIZ2 != null) {
                        numValueOf = Integer.valueOf(C1695730u7U.LJJIFFI(awemeLIZ2));
                    } else {
                        numValueOf = null;
                    }
                    pairArr[8] = TuplesKt.to("group_source", numValueOf);
                    Aweme awemeLIZ3 = ((PreviewLVideo) qModel).getPreviewInfo().LIZ();
                    if (awemeLIZ3 != null) {
                        strLJIIZILJ = C1695730u7U.LJIIZILJ(awemeLIZ3);
                    } else {
                        strLJIIZILJ = null;
                    }
                    pairArr[9] = TuplesKt.to("album_id", strLJIIZILJ);
                    pairArr[10] = TuplesKt.to("is_replay", Integer.valueOf(this.q ? 1 : 0));
                    Aweme awemeLIZ4 = ((PreviewLVideo) qModel).getPreviewInfo().LIZ();
                    if (awemeLIZ4 != null) {
                        strLJIJJLI = C1695730u7U.LJIJJLI(awemeLIZ4);
                    } else {
                        strLJIJJLI = null;
                    }
                    pairArr[11] = TuplesKt.to("episode_id", strLJIJJLI);
                    Aweme awemeLIZ5 = ((PreviewLVideo) qModel).getPreviewInfo().LIZ();
                    if (awemeLIZ5 != null) {
                        lValueOf = Long.valueOf(C1695730u7U.LJJ(awemeLIZ5));
                    } else {
                        lValueOf = null;
                    }
                    pairArr[12] = TuplesKt.to("episode_type", lValueOf);
                    Aweme awemeLIZ6 = ((PreviewLVideo) qModel).getPreviewInfo().LIZ();
                    if (awemeLIZ6 != null) {
                        numValueOf2 = Integer.valueOf(C1695730u7U.LJIIJJI(awemeLIZ6));
                    } else {
                        numValueOf2 = null;
                    }
                    pairArr[13] = TuplesKt.to("payment_type", numValueOf2);
                    Aweme awemeLIZ7 = ((PreviewLVideo) qModel).getPreviewInfo().LIZ();
                    if (awemeLIZ7 != null) {
                        strLJIIJ = C1695730u7U.LJIIJ(awemeLIZ7);
                    } else {
                        strLJIIJ = null;
                    }
                    pairArr[14] = TuplesKt.to("lv_payment_status", strLJIIJ);
                    Aweme awemeLIZ8 = ((PreviewLVideo) qModel).getPreviewInfo().LIZ();
                    if (awemeLIZ8 != null) {
                        entertainmentProductStruct = awemeLIZ8.entertainmentProductInfo;
                    }
                    pairArr[15] = TuplesKt.to("free_type", TrackUtils.LIZ(entertainmentProductStruct));
                    pairArr[16] = TuplesKt.to("sub_tab_type", this.k0().i);
                    Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    RecommendVideoPresenter recommendVideoPresenter = this;
                    String str2 = recommendVideoPresenter.k0().b;
                    if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                        mapMutableMapOf.put("parent_group_id", str2);
                    }
                    String str3 = recommendVideoPresenter.k0().c;
                    if (StringUtilsKt.isNonNullOrEmpty(str3)) {
                        mapMutableMapOf.put("parent_author_id", str3);
                    }
                    String str4 = recommendVideoPresenter.k0().d;
                    if (StringUtilsKt.isNonNullOrEmpty(str4)) {
                        mapMutableMapOf.put("parent_video_is_following", str4);
                    }
                    String str5 = recommendVideoPresenter.k0().e;
                    if (StringUtilsKt.isNonNullOrEmpty(str5)) {
                        mapMutableMapOf.put("activity_id", str5);
                    }
                    return mapMutableMapOf;
                }
            });
        }
    }

    public final void m0(boolean z) {
        int i;
        LineProgressBar lineProgressBar = (LineProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(V().LIZIZ().itemView, R.id.lr5);
        if (lineProgressBar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            lineProgressBar.setVisibility(i);
            if (z) {
                lineProgressBar.startAnimation();
            } else {
                lineProgressBar.stopAnimation();
            }
        }
    }

    public final void n0(DuxImageView muteButton) {
        Intrinsics.checkNotNullParameter(muteButton, "muteButton");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(muteButton, new ACListenerS42S0100000_4(this, 419));
        this.k = CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(i0().a, new RecommendVideoPresenter$observerMuteState$2(muteButton, this, null)), LifecycleOwnerKt.getLifecycleScope(this.h));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendVideoPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = fragment;
        this.i = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(LVTPlayerViewModel.class), new ALambdaS857S0100000_26(new ALambdaS864S0100000_33(fragment, 532), 423), null);
        this.j = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS857S0100000_26(new ALambdaS864S0100000_33(fragment, 533), 424), null);
        this.l = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(LVTCollectViewModel.class), new ALambdaS857S0100000_26(new ALambdaS864S0100000_33(fragment, 534), 425), null);
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        Function1<? super Long, Unit> function1 = this.f11162m;
        if (function1 != null) {
            function1.invoke(Long.valueOf(j));
        }
    }

    public final void onHighLightPlayEvent(Aweme aweme, String str) {
        if (!C1695730u7U.LJJIII(aweme)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("highlight_item_id", C1695730u7U.LJIIIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("album_item_id", C1695730u7U.LJIILLIIL(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_item_id", C1695730u7U.LJIJJ(aweme));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        String strLIZ = C1301740js1.LIZ(MobTracker.INSTANCE, str, aweme);
        if (strLIZ != null) {
            Intrinsics.checkNotNull(mapBuilder);
            mapBuilder.put("from_group_id", strLIZ);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("highlight_play", mapBuilder, "com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoPresenter", "com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoPresenter", "onHighLightPlayEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    public final void q0(Aweme aweme, C09KL c09kl, boolean z, boolean z2) {
        DPlayerState playerState;
        C09DR player;
        C09DR player2;
        C09DR player3;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        DPlayerState playerState2 = null;
        if (interfaceC1684230tow != null && (player3 = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player3.getPlayerState();
        } else {
            playerState = null;
        }
        if (playerState != DPlayerState.STATE_PREPARE) {
            InterfaceC1684230tow interfaceC1684230tow2 = this.a;
            if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
                playerState2 = player2.getPlayerState();
            }
            if (playerState2 != DPlayerState.STATE_PLAYING) {
                this.q = z;
                this.r = z2;
                InterfaceC1684230tow interfaceC1684230tow3 = this.a;
                if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
                    player.LJJLJ(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS256S0300000_33(this, aweme, c09kl, 15)));
                    m0(true);
                }
            }
        }
    }
}
