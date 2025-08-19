package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class TrackOperation extends BaseOperation {
    public final TrackModel LIZLLL;

    public abstract void LJIIIIZZ(TrackModel trackModel);

    public abstract void LJIIIZ(NLEModel nLEModel);

    public TrackOperation(TrackModel trackModel) {
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        this.LIZLLL = trackModel;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LJIIIIZZ(this.LIZLLL);
        LJIIIZ(nleModel);
    }
}
