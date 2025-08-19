package com.bytedance.ies.xelement.defaultimpl.player.engine.impl.player;

import X.C2201911Azq;
import X.C2349611GrU;
import X.InterfaceC2349921Grz;
import X.InterfaceC2350021Gs9;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.LoadingState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.SeekState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin.PluginManager;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS43S0000100_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AudioPlayerListenerDispatcher implements InterfaceC2350021Gs9, InterfaceC2349921Grz {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(68));

    public final C2201911Azq<InterfaceC2349921Grz> LIZIZ() {
        return (C2201911Azq) this.a.getValue();
    }

    public final void LIZJ() {
        LIZIZ().LIZ.clear();
    }

    @Override // X.InterfaceC2349921Grz
    public final void onCompletion() {
        LIZIZ().LIZIZ(AFLambdaS411S0000000_51.get$arr$(48));
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPrepare() {
        LIZIZ().LIZIZ(AFLambdaS411S0000000_51.get$arr$(49));
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPrepared() {
        LIZIZ().LIZIZ(AFLambdaS411S0000000_51.get$arr$(50));
    }

    public final void LIZ(InterfaceC2349921Grz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ().LIZ(listener);
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIILIIL(C2349611GrU c2349611GrU) {
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(c2349611GrU, 149));
    }

    @Override // X.InterfaceC2350021Gs9
    public final void LJIIZILJ(PluginManager listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ().LIZ.remove(listener);
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPlaybackTimeChanged(long j) {
        LIZIZ().LIZIZ(new ALambdaS43S0000100_51(j, 0));
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPlaybackTimeChangedFast(long j) {
        LIZIZ().LIZIZ(new ALambdaS43S0000100_51(j, 1));
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJ(ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(errorCode, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIIJJI(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(currentState, 150));
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIIL(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(seekState, 151));
    }

    @Override // X.InterfaceC2349921Grz
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(loadingState, 148));
    }
}
