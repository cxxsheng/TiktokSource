package com.ss.android.ugc.aweme.tools.infini.generictemplate.tarottaskgroup;

import X.AbstractC771370U7o;
import X.C740280Su7;
import com.bytedance.wave.core.WaveNode;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MusicPrepareTask extends AbstractC771370U7o {
    public final C740280Su7 LIZIZ;

    @Override // X.AbstractC771370U7o
    public final WaveNode LIZ() {
        WaveNode waveNode = new WaveNode("fetch music", new ALambdaS868S0100000_37(this, 474));
        WaveNode waveNode2 = this.LIZ;
        if (waveNode2 != null) {
            waveNode.LIZ(waveNode2);
        }
        WaveNode waveNode3 = new WaveNode("music prepare end node", AFLambdaS314S0000000_16.get$arr$(779));
        waveNode3.LIZ(waveNode);
        return waveNode3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicPrepareTask(WaveNode input, C740280Su7 config) {
        super(input);
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
    }
}
