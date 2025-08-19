package com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent;

import X.C18RH;
import X.C2191521Aj5;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C2195731Aps;
import X.InterfaceC2193031AlW;
import X.InterfaceC2194161AnL;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC2199061AvF;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspPerformanceLoggerService extends C2195731Aps implements InterfaceC2193031AlW, InterfaceC2199061AvF, IMusicQueueListener {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(224));

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJZ(this);
        }
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.removeMusicQueueListener(this);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJI(this);
        }
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.addMusicQueueListener(this);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (currentState == PlaybackState.PLAYBACK_STATE_PLAYING && !((C2191521Aj5) this.a.getValue()).LIZ && C2191521Aj5.LIZIZ > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("page", "dsp");
            eventMapBuilderNewBuilder.appendParam("duration", SystemClock.uptimeMillis() - C2191521Aj5.LIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dsp_collection_play_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.DspPerformanceLoggerService", "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.DspPerformanceLoggerService", "logFirstPlayTimeBaseOnEnterDsp", "()V", "0");
            ((C2191521Aj5) this.a.getValue()).LIZ = true;
        }
    }
}
