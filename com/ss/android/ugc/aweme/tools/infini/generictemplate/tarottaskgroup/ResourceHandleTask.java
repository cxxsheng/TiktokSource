package com.ss.android.ugc.aweme.tools.infini.generictemplate.tarottaskgroup;

import X.AbstractC771370U7o;
import X.C1876280yoh;
import com.bytedance.wave.core.WaveNode;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ResourceHandleTask extends AbstractC771370U7o {
    public final C1876280yoh LIZIZ;

    @Override // X.AbstractC771370U7o
    public final WaveNode LIZ() {
        WaveNode waveNode = new WaveNode("recommend list fetch", new ALambdaS868S0100000_37(this, 475));
        WaveNode waveNode2 = this.LIZ;
        if (waveNode2 != null) {
            waveNode.LIZ(waveNode2);
        }
        WaveNode waveNode3 = new WaveNode("download template", AFLambdaS335S0000000_37.get$arr$(706));
        waveNode3.LIZ(waveNode);
        WaveNode waveNode4 = new WaveNode("resource handle end node", AFLambdaS335S0000000_37.get$arr$(707));
        waveNode4.LIZ(waveNode3);
        return waveNode4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceHandleTask(WaveNode input, C1876280yoh config) {
        super(input);
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
    }
}
