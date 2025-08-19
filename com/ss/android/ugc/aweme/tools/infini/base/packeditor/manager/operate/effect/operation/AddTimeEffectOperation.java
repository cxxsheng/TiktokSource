package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentTimeEffect;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AddTimeEffectOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIJ().prepare();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        new RemoveTimeEffectOperation().LIZJ(nleModel);
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIIL(NLETrackType.EFFECT);
        nLETrack.setExtra("EffectTrackType", "TIME");
        new NLETrackSlot();
        new NLESegmentTimeEffect();
        throw null;
    }
}
