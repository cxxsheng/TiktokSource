package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.AbstractC711660Rp3;
import X.C711630Rp0;
import X.C711650Rp2;
import X.C712020Rpd;
import X.InterfaceC711640Rp1;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VolumeUpdateOperation extends BaseOperation {
    public final float LIZLLL;
    public final InterfaceC711640Rp1 LJ;
    public final AbstractC711660Rp3 LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        float initialVolume;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        for (NLETrackSlot nLETrackSlot : this.LJ.LIZ(nleModel)) {
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null) {
                if (Intrinsics.areEqual(this.LJFF, C711650Rp2.LIZ)) {
                    if (nLESegmentAudioDynamicCast.getInitialVolume() == 0.0f) {
                        initialVolume = 1.0f;
                    } else {
                        initialVolume = nLESegmentAudioDynamicCast.getInitialVolume();
                    }
                    nLESegmentAudioDynamicCast.setVolume(this.LIZLLL * initialVolume);
                    C712020Rpd.LJJ(nLETrackSlot, Float.valueOf(this.LIZLLL));
                } else {
                    nLESegmentAudioDynamicCast.setVolume(this.LIZLLL);
                }
            }
        }
    }

    public VolumeUpdateOperation(float f, C711630Rp0 filter, AbstractC711660Rp3 volumeUpdateType) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(volumeUpdateType, "volumeUpdateType");
        this.LIZLLL = f;
        this.LJ = filter;
        this.LJFF = volumeUpdateType;
    }
}
