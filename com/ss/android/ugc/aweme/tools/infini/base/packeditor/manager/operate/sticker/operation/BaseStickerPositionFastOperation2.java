package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C711440Roh;
import X.C713950Rsk;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BaseStickerPositionFastOperation2 extends BaseOperation {
    public final String LIZLLL;
    public final Float LJ;
    public final Float LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrackSlot nLETrackSlotLIZ = C711440Roh.LIZ(nleModel, this.LIZLLL);
        if (nLETrackSlotLIZ != null) {
            Float f = this.LJ;
            if (f != null) {
                nLETrackSlotLIZ.LJJIL(C713950Rsk.LIZ(f.floatValue()));
            }
            Float f2 = this.LJFF;
            if (f2 != null) {
                nLETrackSlotLIZ.LJJIZ(C713950Rsk.LIZIZ(f2.floatValue()));
            }
        }
    }

    public BaseStickerPositionFastOperation2(String uuid, Float f, Float f2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZLLL = uuid;
        this.LJ = f;
        this.LJFF = f2;
    }
}
