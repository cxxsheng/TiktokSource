package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C1146840fqB;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NativeCompileRemoveOperation extends BaseOperation {
    public final String LIZLLL;

    public NativeCompileRemoveOperation(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZLLL = uuid;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Pair<NLETrack, NLETrackSlot> pairLIZIZ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (this.LIZLLL.length() > 0 && (pairLIZIZ = C1146840fqB.LIZIZ(nleModel, this.LIZLLL)) != null) {
            pairLIZIZ.getFirst().LJL(pairLIZIZ.getSecond());
            if (pairLIZIZ.getFirst().LJJLIIIJLLLLLLLZ().size() <= 0) {
                nleModel.LJJLIIIJLLLLLLLZ(pairLIZIZ.getFirst());
            }
        }
    }
}
