package com.ss.android.ugc.aweme.tools.infini.generictemplate.tarottaskgroup;

import X.AbstractC771370U7o;
import X.C1878780ysj;
import com.bytedance.wave.core.WaveNode;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MusicBeatTask extends AbstractC771370U7o {
    public final C1878780ysj LIZIZ;

    @Override // X.AbstractC771370U7o
    public final WaveNode LIZ() {
        WaveNode waveNode = new WaveNode("music beat", new ALambdaS868S0100000_37(this, 473));
        WaveNode waveNode2 = this.LIZ;
        if (waveNode2 != null) {
            waveNode.LIZ(waveNode2);
        }
        return waveNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicBeatTask(WaveNode input, C1878780ysj config) {
        super(input);
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
    }
}
