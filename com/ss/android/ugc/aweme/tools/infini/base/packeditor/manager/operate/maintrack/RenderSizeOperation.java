package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import X.C0SR9;
import X.C766910Tvy;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.OperationType;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class RenderSizeOperation extends TrackOperation {
    public final PreviewRenderInfo LJ;
    public final boolean LJFF;
    public final C0SR9 LJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final C0SR9 LIZLLL() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIIZZ(TrackModel mainTrackModel) {
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        mainTrackModel.getPreviewRenderInfo().updateRenderSize(this.LJ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIZ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        C766910Tvy.LIZIZ(this.LJ, nleModel, this.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RenderSizeOperation(PreviewRenderInfo renderSizeInfo, TrackModel mainTrackModel, boolean z, boolean z2) {
        super(mainTrackModel);
        Intrinsics.checkNotNullParameter(renderSizeInfo, "renderSizeInfo");
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        this.LJ = renderSizeInfo;
        this.LJFF = z2;
        this.LJI = new C0SR9(renderSizeInfo.getBuzFrom().getBuz().toString(), OperationType.UNKNOWN);
    }
}
