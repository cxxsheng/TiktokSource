package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SeekAfterPrepareOperation extends TrackOperation {
    public final boolean LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIIZZ(TrackModel mainTrackModel) {
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        mainTrackModel.getPreviewRenderInfo().setEnableEffect(this.LJ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIZ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        nleModel.LJJLI().LJIILJJIL(!this.LJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekAfterPrepareOperation(boolean z, TrackModel mainTrackModel) {
        super(mainTrackModel);
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        this.LJ = z;
    }
}
