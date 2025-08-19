package com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter;

import X.AbstractC870630Xys;
import X.C0Y5E;
import X.C0YWY;
import X.C1184770gpM;
import X.C866650XsS;
import X.C866660XsT;
import X.C866680XsV;
import X.C866710XsY;
import X.C868200Xux;
import X.C868210Xuy;
import X.C868230Xv0;
import X.C868240Xv1;
import X.C868250Xv2;
import X.C868260Xv3;
import X.C868270Xv4;
import X.C868280Xv5;
import X.C868290Xv6;
import X.C868300Xv7;
import X.C871930Y2i;
import X.InterfaceC864550Xp4;
import X.InterfaceC873680Y9b;
import Y.AObjectS159S0100000_21;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel.VideoPlayState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class VideoPlayPresenter<S> extends AbstractC870630Xys<S, C866660XsT> implements InterfaceC873680Y9b, OnUIPlayListener {
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final AObjectS159S0100000_21 i;

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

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
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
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
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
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

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return (View) this.f.getValue();
    }

    public final C866680XsV X() {
        return (C866680XsV) this.d.getValue();
    }

    public final SearchVideoPlayer Y() {
        return (SearchVideoPlayer) this.h.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String W() {
        String aid;
        Aweme aweme;
        Aweme aweme2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aid=");
        C866660XsT c866660XsT = (C866660XsT) this.b;
        String desc = null;
        if (c866660XsT != null && (aweme2 = c866660XsT.a) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", desc=");
        C866660XsT c866660XsT2 = (C866660XsT) this.b;
        if (c866660XsT2 != null && (aweme = c866660XsT2.a) != null) {
            desc = aweme.getDesc();
        }
        sb.append(desc);
        return StringBuilderCache.release(sb);
    }

    public final void Z() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("manual or force pause, call player.pause ");
        sb.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        Y().LJFF();
    }

    public final void V() {
        if (Y().LJII.LIZ != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("auto pause fail, status not start, ");
            sb.append(W());
            C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("auto pause, call player.pause ");
        sb2.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb2));
        Y().LJFF();
    }

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1184770gpM<C866710XsY> c1184770gpM;
        super.onUnBind();
        SearchVideoPlayer searchVideoPlayerY = Y();
        searchVideoPlayerY.getClass();
        C0Y5E c0y5e = searchVideoPlayerY.LJFF;
        c0y5e.getClass();
        c0y5e.a.remove(this);
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (c1184770gpM = c866680XsVX.a) != null) {
            c1184770gpM.removeObserver(this.i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auto release, call player.release ");
        sb.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        V();
        Y().LJII(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        QLiveData<C868280Xv5> qLiveData;
        OnUIPlayListener.CC.$default$onPlaying(this, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPlay, ");
        sb.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (qLiveData = c866680XsVX.h) != 0) {
            qLiveData.postValue(new Object() { // from class: X.0Xv5
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 357));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 360));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 358));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 356));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 359));
        this.i = new AObjectS159S0100000_21(this, 189);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT moduleModel) {
        QLiveData<C868210Xuy> qLiveData;
        C1184770gpM<C866710XsY> c1184770gpM;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        Y().LIZ(this);
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (c1184770gpM = c866680XsVX.a) != null) {
            c1184770gpM.observeForever(this.i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind video player, ");
        sb.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        C866660XsT c866660XsT = (C866660XsT) this.b;
        if (c866660XsT != null && c866660XsT.a != null) {
            Y().LIZIZ(c866660XsT.a, c866660XsT.b);
            C866680XsV c866680XsVX2 = X();
            if (c866680XsVX2 != null && (qLiveData = c866680XsVX2.r) != null) {
                qLiveData.postValue(new C868210Xuy(c866660XsT.a));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        QLiveData<C871930Y2i> qLiveData;
        QLiveData<C868240Xv1> qLiveData2;
        C1184770gpM<VideoPlayState> c1184770gpM;
        OnUIPlayListener.CC.$default$onPausePlay(this, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPause, ");
        sb.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        Y().LJII.LIZ = 3;
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (c1184770gpM = c866680XsVX.b) != null) {
            c1184770gpM.postValue(VideoPlayState.PAUSE);
        }
        C866680XsV c866680XsVX2 = X();
        if (c866680XsVX2 != null && (qLiveData2 = c866680XsVX2.i) != 0) {
            qLiveData2.postValue(new Object() { // from class: X.0Xv1
            });
        }
        C866680XsV c866680XsVX3 = X();
        if (c866680XsVX3 != null && (qLiveData = c866680XsVX3.d) != null) {
            qLiveData.postValue(new C871930Y2i(4));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        QLiveData<C871930Y2i> qLiveData;
        QLiveData<C868250Xv2> qLiveData2;
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPlayCompleted, ");
        sb.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (qLiveData2 = c866680XsVX.k) != 0) {
            qLiveData2.postValue(new Object() { // from class: X.0Xv2
            });
        }
        C866680XsV c866680XsVX2 = X();
        if (c866680XsVX2 != null && (qLiveData = c866680XsVX2.d) != null) {
            qLiveData.postValue(new C871930Y2i(7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        QLiveData<C868260Xv3> qLiveData;
        QLiveData<C871930Y2i> qLiveData2;
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPlayCompleteFirstTime, ");
        sb.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (qLiveData2 = c866680XsVX.d) != null) {
            qLiveData2.postValue(new C871930Y2i(6));
        }
        C866680XsV c866680XsVX2 = X();
        if (c866680XsVX2 != null && (qLiveData = c866680XsVX2.l) != 0) {
            qLiveData.postValue(new Object() { // from class: X.0Xv3
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        QLiveData<C871930Y2i> qLiveData;
        long j;
        QLiveData<PlayerEvent> qLiveData2;
        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoRenderReady, ");
        sb.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        Y().LJII.LIZ = 2;
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (qLiveData2 = c866680XsVX.g) != null) {
            qLiveData2.postValue(playerEvent);
        }
        C866680XsV c866680XsVX2 = X();
        if (c866680XsVX2 != null && (qLiveData = c866680XsVX2.d) != null) {
            if (playerEvent != null) {
                j = playerEvent.LIZJ;
            } else {
                j = 0;
            }
            qLiveData.postValue(new C871930Y2i(0, j));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        QLiveData<C871930Y2i> qLiveData;
        QLiveData<C868300Xv7> qLiveData2;
        C1184770gpM<VideoPlayState> c1184770gpM;
        OnUIPlayListener.CC.$default$onResumePlay(this, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoResume, ");
        sb.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        Y().LJII.LIZ = 2;
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (c1184770gpM = c866680XsVX.b) != null) {
            c1184770gpM.postValue(VideoPlayState.PLAY);
        }
        C866680XsV c866680XsVX2 = X();
        if (c866680XsVX2 != null && (qLiveData2 = c866680XsVX2.e) != 0) {
            qLiveData2.postValue(new Object() { // from class: X.0Xv7
            });
        }
        C0YWY c0ywy = Y().LJI;
        C866680XsV c866680XsVX3 = X();
        if (c866680XsVX3 != null && (qLiveData = c866680XsVX3.d) != null) {
            qLiveData.postValue(new C871930Y2i(11, c0ywy.LJI(), c0ywy.LIZLLL()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        QLiveData<C871930Y2i> qLiveData;
        C1184770gpM<VideoPlayState> c1184770gpM;
        QLiveData<C868270Xv4> qLiveData2;
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPlayFailed, ");
        sb.append(W());
        sb.append(", ");
        sb.append(mediaError);
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (qLiveData2 = c866680XsVX.f2473m) != 0) {
            qLiveData2.postValue(new Object() { // from class: X.0Xv4
            });
        }
        C866680XsV c866680XsVX2 = X();
        if (c866680XsVX2 != null && (c1184770gpM = c866680XsVX2.b) != null) {
            c1184770gpM.postValue(VideoPlayState.ERROR);
        }
        C866680XsV c866680XsVX3 = X();
        if (c866680XsVX3 != null && (qLiveData = c866680XsVX3.d) != null) {
            qLiveData.postValue(new C871930Y2i(1));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
        QLiveData<C871930Y2i> qLiveData;
        C1184770gpM<VideoPlayState> c1184770gpM;
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPreparePlay, ");
        sb.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        Y().LJII.LIZ = 1;
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (c1184770gpM = c866680XsVX.b) != null) {
            c1184770gpM.postValue(VideoPlayState.PREPARE);
        }
        C866680XsV c866680XsVX2 = X();
        if (c866680XsVX2 != null && (qLiveData = c866680XsVX2.d) != null) {
            qLiveData.postValue(new C871930Y2i(2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        QLiveData<C871930Y2i> qLiveData;
        C1184770gpM<VideoPlayState> c1184770gpM;
        QLiveData<C868290Xv6> qLiveData2;
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoRenderFirstFrame, ");
        sb.append(W());
        C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (qLiveData2 = c866680XsVX.f) != 0) {
            qLiveData2.postValue(new Object() { // from class: X.0Xv6
            });
        }
        C866680XsV c866680XsVX2 = X();
        if (c866680XsVX2 != null && (c1184770gpM = c866680XsVX2.b) != null) {
            c1184770gpM.postValue(VideoPlayState.PLAY);
        }
        C866680XsV c866680XsVX3 = X();
        if (c866680XsVX3 != null && (qLiveData = c866680XsVX3.d) != null) {
            qLiveData.postValue(new C871930Y2i(5));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        QLiveData<C866650XsS> qLiveData;
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (qLiveData = c866680XsVX.c) != null) {
            qLiveData.postValue(new C866650XsS(str, j, j2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        QLiveData<C871930Y2i> qLiveData;
        C1184770gpM<VideoPlayState> c1184770gpM;
        VideoPlayState videoPlayState;
        QLiveData<C868230Xv0> qLiveData2;
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
        C866680XsV c866680XsVX = X();
        if (c866680XsVX != null && (qLiveData2 = c866680XsVX.j) != 0) {
            qLiveData2.postValue(new Object() { // from class: X.0Xv0
            });
        }
        C866680XsV c866680XsVX2 = X();
        if (c866680XsVX2 != null && (c1184770gpM = c866680XsVX2.b) != null) {
            if (z) {
                videoPlayState = VideoPlayState.LOADING;
            } else {
                videoPlayState = VideoPlayState.PLAY;
            }
            c1184770gpM.postValue(videoPlayState);
        }
        C866680XsV c866680XsVX3 = X();
        if (c866680XsVX3 != null && (qLiveData = c866680XsVX3.d) != null) {
            qLiveData.postValue(new C871930Y2i(z));
        }
    }
}
