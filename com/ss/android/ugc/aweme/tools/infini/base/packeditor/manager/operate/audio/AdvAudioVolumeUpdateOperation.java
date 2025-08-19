package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C2248641Ct1;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AdvAudioVolumeUpdateOperation extends BaseOperation {
    public final AudioParams LIZLLL;

    public AdvAudioVolumeUpdateOperation(AudioParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        C2248641Ct1.LIZ(new ALambdaS542S0200000_17(nleModel, this, 59), new ALambdaS542S0200000_17(this, nleModel, 60));
    }
}
