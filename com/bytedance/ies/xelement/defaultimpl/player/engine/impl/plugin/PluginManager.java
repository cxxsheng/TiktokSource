package com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin;

import X.C2200481AxX;
import X.C2201911Azq;
import X.C2349611GrU;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2200541Axd;
import X.InterfaceC2349761Grj;
import X.InterfaceC2349861Grt;
import X.InterfaceC2349911Gry;
import X.InterfaceC2349921Grz;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.LoadingState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.SeekState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.AudioPlayerServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS43S0000100_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PluginManager implements InterfaceC2349921Grz, InterfaceC2349861Grt {
    public final InterfaceC2200541Axd a;
    public final Lazy b;

    public final C2201911Azq<InterfaceC2349911Gry> LIZIZ() {
        return (C2201911Azq) this.b.getValue();
    }

    @Override // X.InterfaceC2349921Grz
    public final void onCompletion() {
        LIZIZ().LIZIZ(AFLambdaS411S0000000_51.get$arr$(51));
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPrepare() {
        LIZIZ().LIZIZ(AFLambdaS411S0000000_51.get$arr$(52));
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPrepared() {
        LIZIZ().LIZIZ(AFLambdaS411S0000000_51.get$arr$(53));
    }

    public final void LIZJ() {
        this.a.LJIJJ(this);
        this.a.LJIIZILJ(this);
        LIZIZ().LIZIZ(AFLambdaS411S0000000_51.get$arr$(54));
        LIZIZ().LIZ.clear();
    }

    @Override // X.InterfaceC2349861Grt
    public final void LJI(InterfaceC2200501AxZ interfaceC2200501AxZ) {
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(interfaceC2200501AxZ, 152));
    }

    @Override // X.InterfaceC2349861Grt
    public final void LJIIJ(InterfaceC2349761Grj interfaceC2349761Grj) {
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(interfaceC2349761Grj, 158));
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIILIIL(C2349611GrU c2349611GrU) {
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(c2349611GrU, 156));
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPlaybackTimeChanged(long j) {
        LIZIZ().LIZIZ(new ALambdaS43S0000100_51(j, 2));
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPlaybackTimeChangedFast(long j) {
        LIZIZ().LIZIZ(new ALambdaS43S0000100_51(j, 3));
    }

    public PluginManager(AudioPlayerServiceImpl playerService) {
        Intrinsics.checkNotNullParameter(playerService, "playerService");
        this.a = playerService;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(40));
        playerService.LJJI(this);
        playerService.LJJ(this);
    }

    public final void LIZ(InterfaceC2349911Gry plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        InterfaceC2200541Axd interfaceC2200541Axd = this.a;
        C2200481AxX c2200481AxX = new C2200481AxX(interfaceC2200541Axd, interfaceC2200541Axd, interfaceC2200541Axd, interfaceC2200541Axd, interfaceC2200541Axd, interfaceC2200541Axd, interfaceC2200541Axd);
        C2201911Azq<InterfaceC2349911Gry> c2201911AzqLIZIZ = LIZIZ();
        plugin.LJIILLIIL(c2200481AxX);
        c2201911AzqLIZIZ.LIZ(plugin);
    }

    public final void LIZLLL(InterfaceC2349911Gry plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        C2201911Azq<InterfaceC2349911Gry> c2201911AzqLIZIZ = LIZIZ();
        plugin.onDetach();
        c2201911AzqLIZIZ.LIZ.remove(plugin);
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJ(ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(errorCode, 153));
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIIJJI(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(currentState, 157));
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIIL(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(seekState, 159));
    }

    @Override // X.InterfaceC2349861Grt
    public final void LJIILJJIL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(playMode, 155));
    }

    @Override // X.InterfaceC2349921Grz
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(loadingState, 154));
    }
}
