package com.ss.android.ugc.aweme.tools.infini.generictemplate.tarottaskgroup;

import X.AbstractC771370U7o;
import X.C1876270yog;
import com.bytedance.wave.core.WaveNode;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ResourcePrepareTask extends AbstractC771370U7o {
    public final C1876270yog LIZIZ;

    @Override // X.AbstractC771370U7o
    public final WaveNode LIZ() {
        WaveNode waveNode = new WaveNode("extract feature for cache", new ALambdaS868S0100000_37(this, 476));
        WaveNode waveNode2 = this.LIZ;
        if (waveNode2 != null) {
            waveNode.LIZ(waveNode2);
        }
        WaveNode waveNode3 = new WaveNode("recommend frame", new ALambdaS868S0100000_37(this, 478));
        waveNode3.LIZ(waveNode);
        WaveNode waveNode4 = new WaveNode("extract feature", new ALambdaS868S0100000_37(this, 477));
        waveNode4.LIZ(waveNode3);
        WaveNode waveNode5 = new WaveNode("resource prepare end node", AFLambdaS314S0000000_16.get$arr$(780));
        waveNode5.LIZ(waveNode4);
        return waveNode5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourcePrepareTask(WaveNode input, C1876270yog config) {
        super(input);
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
    }
}
