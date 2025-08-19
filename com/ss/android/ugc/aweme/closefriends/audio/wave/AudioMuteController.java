package com.ss.android.ugc.aweme.closefriends.audio.wave;

import X.C1406710mbK;
import X.C1406720mbL;
import X.InterfaceC1685030tqE;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.AudioPlayerState;
import com.ss.android.ugc.aweme.mute.api.IVoiceSceneService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AudioMuteController implements InterfaceC1685030tqE {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(74));
    public C1406720mbL LIZIZ;

    @Override // X.InterfaceC1685030tqE
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void LJIJI() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void LLILZ(long j, long j2) {
    }

    @Override // X.InterfaceC1685030tqE
    public final void X0() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void j1() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onPause() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onPlayStop() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onPrepared() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onPreparing() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onRenderFirstFrame() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onReplay() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onResume() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onSeekStart() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void LJIJ() {
        IVoiceSceneService iVoiceSceneService = (IVoiceSceneService) this.LIZ.getValue();
        if (iVoiceSceneService != null) {
            iVoiceSceneService.LIZIZ(this.LIZIZ);
        }
    }

    @Override // X.InterfaceC1685030tqE
    public final void onPlayCompleted() {
        IVoiceSceneService iVoiceSceneService = (IVoiceSceneService) this.LIZ.getValue();
        if (iVoiceSceneService != null) {
            iVoiceSceneService.LIZIZ(this.LIZIZ);
        }
    }

    @Override // X.InterfaceC1685030tqE
    public final void onBuffering(boolean z) {
        if (!z) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new C1406720mbL();
            }
            IVoiceSceneService iVoiceSceneService = (IVoiceSceneService) this.LIZ.getValue();
            if (iVoiceSceneService != null) {
                iVoiceSceneService.LIZ(this.LIZIZ);
            }
        }
    }

    @Override // X.InterfaceC1685030tqE
    public final void k1(AudioPlayerState newState) {
        IVoiceSceneService iVoiceSceneService;
        Intrinsics.checkNotNullParameter(newState, "newState");
        int i = C1406710mbK.LIZ[newState.ordinal()];
        if (i != 1) {
            if (i == 2 && (iVoiceSceneService = (IVoiceSceneService) this.LIZ.getValue()) != null) {
                iVoiceSceneService.LIZIZ(this.LIZIZ);
                return;
            }
            return;
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new C1406720mbL();
        }
        IVoiceSceneService iVoiceSceneService2 = (IVoiceSceneService) this.LIZ.getValue();
        if (iVoiceSceneService2 == null) {
            return;
        }
        iVoiceSceneService2.LIZ(this.LIZIZ);
    }
}
