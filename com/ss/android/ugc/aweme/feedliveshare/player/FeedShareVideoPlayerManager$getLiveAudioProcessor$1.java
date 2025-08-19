package com.ss.android.ugc.aweme.feedliveshare.player;

import X.C0ZYR;
import X.C1ISD;
import X.C1ISF;
import com.bytedance.android.xrtc.api.proxy.VoiceTraitListener;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes49.dex */
public final class FeedShareVideoPlayerManager$getLiveAudioProcessor$1 extends C0ZYR {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(477));

    @Override // X.C0ZYR
    public final void LJFF(int i) {
    }

    @Override // X.C0ZYR
    public final void LIZJ() {
        VoiceTraitListener voiceTraitListener = (VoiceTraitListener) this.a.getValue();
        if (voiceTraitListener != null) {
            voiceTraitListener.audioClose();
        }
    }

    @Override // X.C0ZYR
    public final void LJ(ByteBuffer[] byteBufferArr, int i, long j) {
        VoiceTraitListener voiceTraitListener = (VoiceTraitListener) this.a.getValue();
        if (voiceTraitListener != null) {
            voiceTraitListener.audioWrite(new C1ISD(byteBufferArr, i, j));
        }
    }

    @Override // X.C0ZYR
    public final void LIZLLL(int i, int i2, int i3, int i4) {
        VoiceTraitListener voiceTraitListener = (VoiceTraitListener) this.a.getValue();
        if (voiceTraitListener != null) {
            voiceTraitListener.audioOpen(new C1ISF(i, 0, 0, i2, i4, 0, i3));
        }
    }
}
