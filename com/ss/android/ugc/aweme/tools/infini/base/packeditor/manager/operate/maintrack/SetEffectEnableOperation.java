package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SetEffectEnableOperation extends TrackOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIIZZ(TrackModel mainTrackModel) {
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        mainTrackModel.getPreviewRenderInfo().setEnableEffect(false);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIZ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        nleModel.LJJLI().setEnable(true);
        nleModel.LJJLI().LJIILL();
    }
}
