package com.bytedance.ies.xelement.defaultimpl.player.engine.impl;

import X.C1GZA;
import X.C2200371AxM;
import X.C2349611GrU;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2200541Axd;
import X.InterfaceC2349761Grj;
import X.InterfaceC2349811Gro;
import X.InterfaceC2349861Grt;
import X.InterfaceC2349911Gry;
import X.InterfaceC2349921Grz;
import X.InterfaceC2349971Gs4;
import X.InterfaceC2350011Gs8;
import X.InterfaceC2350051GsC;
import android.content.Context;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.common.ITransformer;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.player.AudioPlayerController;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin.AudioPlayerQueueControllerPlugin;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin.PluginManager;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.queue.AudioQueueController;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AudioPlayerServiceImpl implements InterfaceC2200541Axd {
    public final Context a;
    public final C1GZA b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final AudioPlayerQueueControllerPlugin f;
    public boolean g;

    public final AudioPlayerController LJJIII() {
        return (AudioPlayerController) this.d.getValue();
    }

    public final AudioQueueController LJJIIJ() {
        return (AudioQueueController) this.c.getValue();
    }

    @Override // X.InterfaceC2200331AxI
    public final PlaybackState LIZ() {
        if (!this.g) {
            return LJJIII().LIZ();
        }
        return PlaybackState.PLAYBACK_STATE_STOPPED;
    }

    @Override // X.InterfaceC2200361AxL
    public final C2200371AxM LJIIIIZZ() {
        if (!this.g) {
            return LJJIII().LJIIIIZZ();
        }
        return null;
    }

    @Override // X.InterfaceC2200361AxL
    public final C2200371AxM LJIIJ() {
        if (!this.g) {
            return LJJIII().LJIIJ();
        }
        return null;
    }

    @Override // X.InterfaceC2200461AxV
    public final boolean LJIIL() {
        if (!this.g) {
            return LJJIIJ().LJIIL();
        }
        return false;
    }

    @Override // X.InterfaceC2200461AxV
    public final InterfaceC2349761Grj LJIILIIL() {
        if (!this.g) {
            return LJJIIJ().LJIILIIL();
        }
        return null;
    }

    @Override // X.InterfaceC2200461AxV
    public final boolean LJIILJJIL() {
        if (!this.g) {
            return LJJIIJ().LJIILJJIL();
        }
        return false;
    }

    @Override // X.InterfaceC2200461AxV
    public final boolean LJIILL() {
        if (!this.g) {
            return LJJIIJ().LJIILL();
        }
        return false;
    }

    @Override // X.InterfaceC2200461AxV
    public final InterfaceC2200501AxZ LJIJJLI() {
        if (!this.g) {
            return LJJIIJ().LJIJJLI();
        }
        return null;
    }

    public final long LJJII() {
        if (!this.g) {
            return LJJIII().LJIIIZ();
        }
        return 0L;
    }

    public final long LJJIIJZLJL() {
        if (!this.g) {
            return LJJIII().LJIILJJIL();
        }
        return 0L;
    }

    @Override // X.InterfaceC2200461AxV
    public final InterfaceC2200501AxZ getCurrent() {
        if (!this.g) {
            return LJJIIJ().getCurrent();
        }
        return null;
    }

    @Override // X.InterfaceC2200331AxI
    public final long getCurrentPlaybackTime() {
        if (!this.g) {
            return LJJIII().getCurrentPlaybackTime();
        }
        return 0L;
    }

    @Override // X.InterfaceC2200331AxI
    public final long getDuration() {
        if (!this.g) {
            return LJJIII().getDuration();
        }
        return 0L;
    }

    @Override // X.InterfaceC2200461AxV
    public final InterfaceC2200501AxZ getNext() {
        if (!this.g) {
            return LJJIIJ().getNext();
        }
        return null;
    }

    @Override // X.InterfaceC2200461AxV
    public final PlayMode getPlayMode() {
        if (!this.g) {
            return LJJIIJ().getPlayMode();
        }
        return PlayMode.SEQUENCE;
    }

    public final void LJJIIZ() {
        if (this.g) {
            return;
        }
        ((PluginManager) this.e.getValue()).LIZJ();
        LJJIIJ().LIZLLL();
        LJJIII().LJIILL();
        this.g = true;
    }

    @Override // X.InterfaceC2200331AxI
    public final void LIZIZ(C2200371AxM c2200371AxM) {
        if (!this.g) {
            LJJIII().LIZIZ(c2200371AxM);
        }
    }

    @Override // X.InterfaceC2200331AxI
    public final void LIZJ(C2200371AxM c2200371AxM) {
        if (!this.g) {
            LJJIII().LIZJ(c2200371AxM);
        }
    }

    @Override // X.InterfaceC2200331AxI
    public final void LIZLLL(C2200371AxM c2200371AxM) {
        if (!this.g) {
            LJJIII().LIZLLL(c2200371AxM);
        }
    }

    @Override // X.InterfaceC2200331AxI
    public final void LJFF(C2200371AxM c2200371AxM) {
        if (!this.g) {
            LJJIII().LJFF(c2200371AxM);
        }
    }

    @Override // X.InterfaceC2200311AxG
    public final void LJII(C2200371AxM c2200371AxM) {
        if (!this.g) {
            this.f.LJII(c2200371AxM);
        }
    }

    @Override // X.InterfaceC2200331AxI
    public final void LJIJ(C2349611GrU c2349611GrU) {
        if (!this.g) {
            LJJIII().LJIJ(c2349611GrU);
        }
    }

    @Override // X.InterfaceC2200311AxG
    public final void LJIL(C2200371AxM c2200371AxM) {
        if (!this.g) {
            this.f.LJIL(c2200371AxM);
        }
    }

    public final void LJJIJIIJIL(InterfaceC2349761Grj interfaceC2349761Grj) {
        if (!this.g) {
            LJJIIJ().LJFF(interfaceC2349761Grj);
        }
    }

    public final void LJJIJIL(ITransformer<InterfaceC2200501AxZ, C2349611GrU> transformer) {
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        AudioPlayerQueueControllerPlugin audioPlayerQueueControllerPlugin = this.f;
        audioPlayerQueueControllerPlugin.getClass();
        audioPlayerQueueControllerPlugin.b = transformer;
    }

    @Override // X.InterfaceC2200441AxT
    public final void LJ(InterfaceC2349971Gs4 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!this.g) {
            LJJIII().LJ(interceptor);
        }
    }

    @Override // X.InterfaceC2200561Axf
    public final void LJIIIZ(InterfaceC2349811Gro interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!this.g) {
            LJJIIJ().LJIIIZ(interceptor);
        }
    }

    @Override // X.InterfaceC2200441AxT
    public final void LJIIJJI(InterfaceC2349971Gs4 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!this.g) {
            LJJIII().LJIIJJI(interceptor);
        }
    }

    @Override // X.InterfaceC2350021Gs9
    public final void LJIIZILJ(PluginManager listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.g) {
            LJJIII().LJIIZILJ(listener);
        }
    }

    @Override // X.InterfaceC2200561Axf
    public final void LJIJI(InterfaceC2349811Gro interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!this.g) {
            LJJIIJ().LJIJI(interceptor);
        }
    }

    @Override // X.InterfaceC2349901Grx
    public final void LJIJJ(PluginManager listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.g) {
            LJJIIJ().LJIJJ(listener);
        }
    }

    public final void LJJ(InterfaceC2349921Grz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.g) {
            LJJIII().LJII(listener);
        }
    }

    public final void LJJI(InterfaceC2349861Grt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.g) {
            LJJIIJ().LIZ(listener);
        }
    }

    public final void LJJIFFI(InterfaceC2349911Gry plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (!this.g) {
            ((PluginManager) this.e.getValue()).LIZ(plugin);
        }
    }

    public final void LJJIIZI(InterfaceC2349911Gry plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (!this.g) {
            ((PluginManager) this.e.getValue()).LIZLLL(plugin);
        }
    }

    public final void LJJIJ(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        if (!this.g) {
            LJJIIJ().LJ(playMode);
        }
    }

    public final void LJJIJIIJI(InterfaceC2350011Gs8 factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (!this.g) {
            LJJIII().LJIILLIIL(factory);
        }
    }

    @Override // X.InterfaceC2200331AxI
    public final void LJI(long j, InterfaceC2350051GsC interfaceC2350051GsC) {
        if (!this.g) {
            LJJIII().LJI(j, interfaceC2350051GsC);
        }
    }

    @Override // X.InterfaceC2200461AxV
    public final void LJIILLIIL(InterfaceC2200501AxZ interfaceC2200501AxZ, C2200371AxM c2200371AxM) {
        if (!this.g) {
            LJJIIJ().LJIILLIIL(interfaceC2200501AxZ, c2200371AxM);
        }
    }

    public AudioPlayerServiceImpl(Context mAppContext, C1GZA mAudioErrorMonitor) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        Intrinsics.checkNotNullParameter(mAudioErrorMonitor, "mAudioErrorMonitor");
        this.a = mAppContext;
        this.b = mAudioErrorMonitor;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(67));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 180));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 181));
        AudioPlayerQueueControllerPlugin audioPlayerQueueControllerPlugin = new AudioPlayerQueueControllerPlugin();
        this.f = audioPlayerQueueControllerPlugin;
        LJJIFFI(audioPlayerQueueControllerPlugin);
    }
}
