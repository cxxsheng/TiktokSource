package com.bytedance.ies.xelement.defaultimpl.player.engine.impl.player;

import X.C1GZA;
import X.C2200371AxM;
import X.C2349611GrU;
import X.C2349941Gs1;
import X.C2349951Gs2;
import X.C2349981Gs5;
import X.C2350071GsE;
import X.InterfaceC2200331AxI;
import X.InterfaceC2200441AxT;
import X.InterfaceC2349921Grz;
import X.InterfaceC2349971Gs4;
import X.InterfaceC2350011Gs8;
import X.InterfaceC2350021Gs9;
import X.InterfaceC2350051GsC;
import android.content.Context;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.SeekState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.player.MusicPlayerImpl;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin.PluginManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AudioPlayerController implements InterfaceC2200331AxI, InterfaceC2350021Gs9, InterfaceC2200441AxT {
    public final Context a;
    public final C1GZA b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    @Override // X.InterfaceC2200361AxL
    public final C2200371AxM LJIIIIZZ() {
        return ((C2349951Gs2) this.d.getValue()).c;
    }

    @Override // X.InterfaceC2200361AxL
    public final C2200371AxM LJIIJ() {
        return ((C2349951Gs2) this.d.getValue()).b;
    }

    public final C2349941Gs1 LJIIL() {
        return (C2349941Gs1) this.e.getValue();
    }

    public final MusicPlayerImpl LJIILIIL() {
        return (MusicPlayerImpl) this.c.getValue();
    }

    @Override // X.InterfaceC2200331AxI
    public final PlaybackState LIZ() {
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        if (musicPlayerImplLJIILIIL.LJFF == null) {
            return PlaybackState.PLAYBACK_STATE_STOPPED;
        }
        return musicPlayerImplLJIILIIL.LIZIZ().getPlaybackState();
    }

    public final long LJIILJJIL() {
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        if (musicPlayerImplLJIILIIL.LJFF == null) {
            return 0L;
        }
        return musicPlayerImplLJIILIIL.LIZIZ().LIZJ();
    }

    @Override // X.InterfaceC2200331AxI
    public final long getCurrentPlaybackTime() {
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        if (musicPlayerImplLJIILIIL.LJFF == null) {
            return 0L;
        }
        return musicPlayerImplLJIILIIL.LIZIZ().getCurrentPlaybackTime();
    }

    @Override // X.InterfaceC2200331AxI
    public final long getDuration() {
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        if (musicPlayerImplLJIILIIL.LJFF == null) {
            return 0L;
        }
        return musicPlayerImplLJIILIIL.LIZIZ().getDuration();
    }

    public final long LJIIIZ() {
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        if (musicPlayerImplLJIILIIL.LJFF == null) {
            return 0L;
        }
        return (musicPlayerImplLJIILIIL.LIZIZ().getDuration() * musicPlayerImplLJIILIIL.LIZIZ().LJFF()) / 100;
    }

    public final void LJIILL() {
        ((AudioPlayerListenerDispatcher) this.f.getValue()).LIZJ();
        LJIIL().LIZ();
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        musicPlayerImplLJIILIIL.LJFF = null;
        musicPlayerImplLJIILIIL.LIZIZ().release();
    }

    @Override // X.InterfaceC2200441AxT
    public final void LJ(InterfaceC2349971Gs4 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        LJIIL().LJ(interceptor);
    }

    @Override // X.InterfaceC2200441AxT
    public final void LJIIJJI(InterfaceC2349971Gs4 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        LJIIL().LJIIJJI(interceptor);
    }

    public final void LJIILLIIL(InterfaceC2350011Gs8 factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        musicPlayerImplLJIILIIL.getClass();
        musicPlayerImplLJIILIIL.LJII = factory;
    }

    @Override // X.InterfaceC2200331AxI
    public final void LIZIZ(C2200371AxM c2200371AxM) {
        if (LJIIL().LIZIZ(c2200371AxM)) {
            return;
        }
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        if (musicPlayerImplLJIILIIL.LJFF != null) {
            musicPlayerImplLJIILIIL.LIZIZ().stop();
        }
    }

    @Override // X.InterfaceC2200331AxI
    public final void LIZJ(C2200371AxM c2200371AxM) {
        if (LJIIL().LIZJ(c2200371AxM)) {
            return;
        }
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        if (musicPlayerImplLJIILIIL.LJFF != null) {
            musicPlayerImplLJIILIIL.LIZIZ().pause();
        }
    }

    @Override // X.InterfaceC2200331AxI
    public final void LIZLLL(C2200371AxM c2200371AxM) {
        if (LJIIL().LIZLLL(c2200371AxM)) {
            return;
        }
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        if (musicPlayerImplLJIILIIL.LJFF != null) {
            musicPlayerImplLJIILIIL.LIZIZ().resume();
        }
    }

    @Override // X.InterfaceC2200331AxI
    public final void LJFF(C2200371AxM c2200371AxM) {
        if (LJIIL().LJFF(c2200371AxM)) {
            return;
        }
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        musicPlayerImplLJIILIIL.LIZIZ().LIZ(musicPlayerImplLJIILIIL.LJI);
        musicPlayerImplLJIILIIL.LJI = 0L;
    }

    public final void LJII(InterfaceC2349921Grz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((AudioPlayerListenerDispatcher) this.f.getValue()).LIZ(listener);
    }

    @Override // X.InterfaceC2350021Gs9
    public final void LJIIZILJ(PluginManager listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((AudioPlayerListenerDispatcher) this.f.getValue()).LJIIZILJ(listener);
    }

    @Override // X.InterfaceC2200331AxI
    public final void LJIJ(C2349611GrU c2349611GrU) {
        C2349611GrU c2349611GrULJIIIZ = LJIIL().LJIIIZ(c2349611GrU);
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        musicPlayerImplLJIILIIL.LJFF = c2349611GrULJIIIZ;
        musicPlayerImplLJIILIIL.LJ = MusicPlayerImpl.ResourcesType.INIT;
        musicPlayerImplLJIILIIL.LIZJ(ErrorCode.INVALIDATE_PLAYER_MODEL);
        ((AudioPlayerListenerDispatcher) this.f.getValue()).LJIILIIL(c2349611GrULJIIIZ);
    }

    public AudioPlayerController(Context mAppContext, C1GZA mAudioErrorMonitor) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        Intrinsics.checkNotNullParameter(mAudioErrorMonitor, "mAudioErrorMonitor");
        this.a = mAppContext;
        this.b = mAudioErrorMonitor;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 184));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 185));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 182));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 183));
    }

    @Override // X.InterfaceC2200331AxI
    public final void LJI(long j, InterfaceC2350051GsC interfaceC2350051GsC) {
        if (LJIIL().seek()) {
            return;
        }
        MusicPlayerImpl musicPlayerImplLJIILIIL = LJIILIIL();
        if (musicPlayerImplLJIILIIL.LJFF != null && musicPlayerImplLJIILIIL.LIZIZ().getPlaybackState() != PlaybackState.PLAYBACK_STATE_STOPPED) {
            musicPlayerImplLJIILIIL.LIZIZ.LJIIL(SeekState.SEEKING);
            musicPlayerImplLJIILIIL.LIZIZ().LJ(j, new C2349981Gs5(interfaceC2350051GsC, musicPlayerImplLJIILIIL));
            return;
        }
        musicPlayerImplLJIILIIL.LJI = j;
        if (!(musicPlayerImplLJIILIIL.LIZIZ() instanceof C2350071GsE)) {
            return;
        }
        ((C2350071GsE) musicPlayerImplLJIILIIL.LIZIZ()).LJII = musicPlayerImplLJIILIIL.LJI;
    }
}
