package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C711440Roh;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BaseStickerRotationFastOperation extends BaseOperation {
    public final String LIZLLL;
    public final float LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrackSlot nLETrackSlotLIZ = C711440Roh.LIZ(nleModel, this.LIZLLL);
        if (nLETrackSlotLIZ != null) {
            nLETrackSlotLIZ.LJJIJIL(this.LJ);
        }
    }

    public BaseStickerRotationFastOperation(String uuid, float f) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZLLL = uuid;
        this.LJ = f;
    }
}
