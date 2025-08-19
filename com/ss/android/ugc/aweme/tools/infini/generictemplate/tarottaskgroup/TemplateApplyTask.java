package com.ss.android.ugc.aweme.tools.infini.generictemplate.tarottaskgroup;

import X.AbstractC771370U7o;
import com.bytedance.wave.core.WaveNode;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TemplateApplyTask extends AbstractC771370U7o {
    @Override // X.AbstractC771370U7o
    public final WaveNode LIZ() {
        WaveNode waveNode = new WaveNode("removeTemplate", AFLambdaS316S0000000_18.get$arr$(634));
        WaveNode waveNode2 = this.LIZ;
        if (waveNode2 != null) {
            waveNode.LIZ(waveNode2);
        }
        WaveNode waveNode3 = new WaveNode("beforeApply", AFLambdaS316S0000000_18.get$arr$(633));
        waveNode3.LIZ(waveNode);
        WaveNode waveNode4 = new WaveNode("apply", AFLambdaS316S0000000_18.get$arr$(632));
        waveNode4.LIZ(waveNode3);
        WaveNode waveNode5 = new WaveNode("afterApply", AFLambdaS316S0000000_18.get$arr$(631));
        waveNode5.LIZ(waveNode4);
        return waveNode5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateApplyTask(WaveNode input) {
        super(input);
        Intrinsics.checkNotNullParameter(input, "input");
    }
}
