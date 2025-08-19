package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C711630Rp0;
import X.C712020Rpd;
import X.InterfaceC711640Rp1;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VolumeMultipleUpdateOperation extends BaseOperation {
    public final float LIZLLL;
    public final float LJ;
    public final InterfaceC711640Rp1 LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        for (NLETrackSlot nLETrackSlot : this.LJFF.LIZ(nleModel)) {
            if (C712020Rpd.LJI(nLETrackSlot) != null) {
                z = true;
            } else {
                z = false;
            }
            C712020Rpd.LJJ(nLETrackSlot, Float.valueOf(this.LIZLLL));
            if (z) {
                return;
            }
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null) {
                nLESegmentAudioDynamicCast.setVolume(Math.min(nLESegmentAudioDynamicCast.getInitialVolume() * this.LIZLLL, this.LJ));
            }
        }
    }

    public VolumeMultipleUpdateOperation(float f, C711630Rp0 filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LIZLLL = f;
        this.LJ = 10.0f;
        this.LJFF = filter;
    }
}
