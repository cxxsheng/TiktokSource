package com.ss.android.ugc.aweme.feedliveshare.player;

import X.C1ISB;
import X.C1ISC;
import X.C1ISD;
import X.C1ISF;
import X.C1ISL;
import com.bytedance.android.xrtc.api.proxy.VoiceTraitListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes49.dex */
public final class FeedShareVideoPlayerManager$getVoiceTraitListener$1 implements C1ISL {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(478));

    public final VoiceTraitListener LIZJ() {
        return (VoiceTraitListener) this.LIZ.getValue();
    }

    @Override // X.C1ISL
    public final void audioClose() {
        VoiceTraitListener voiceTraitListenerLIZJ = LIZJ();
        if (voiceTraitListenerLIZJ != null) {
            voiceTraitListenerLIZJ.audioClose();
        }
    }

    @Override // X.C1ISL
    public final void audioFlush() {
        VoiceTraitListener voiceTraitListenerLIZJ = LIZJ();
        if (voiceTraitListenerLIZJ != null) {
            voiceTraitListenerLIZJ.audioFlush();
        }
    }

    @Override // X.C1ISL
    public final void audioPause() {
        VoiceTraitListener voiceTraitListenerLIZJ = LIZJ();
        if (voiceTraitListenerLIZJ != null) {
            voiceTraitListenerLIZJ.audioPause();
        }
    }

    @Override // X.C1ISL
    public final void audioResume() {
        VoiceTraitListener voiceTraitListenerLIZJ = LIZJ();
        if (voiceTraitListenerLIZJ != null) {
            voiceTraitListenerLIZJ.audioResume();
        }
    }

    @Override // X.C1ISL
    public final int getLatency() {
        VoiceTraitListener voiceTraitListenerLIZJ = LIZJ();
        if (voiceTraitListenerLIZJ != null) {
            return voiceTraitListenerLIZJ.getLatency();
        }
        return 0;
    }

    @Override // X.C1ISL
    public final int LIZ(C1ISB c1isb) {
        VoiceTraitListener voiceTraitListenerLIZJ = LIZJ();
        if (voiceTraitListenerLIZJ != null) {
            return voiceTraitListenerLIZJ.audioOpen(new C1ISF(c1isb.LIZ, c1isb.LIZIZ, c1isb.LIZJ, c1isb.LIZLLL, c1isb.LJ, c1isb.LJFF, c1isb.LJI));
        }
        return 0;
    }

    @Override // X.C1ISL
    public final int LIZIZ(C1ISC c1isc) {
        VoiceTraitListener voiceTraitListenerLIZJ = LIZJ();
        if (voiceTraitListenerLIZJ != null) {
            return voiceTraitListenerLIZJ.audioWrite(new C1ISD(c1isc.LIZ, c1isc.LIZIZ, c1isc.LIZJ));
        }
        return 0;
    }
}
