package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipGenericTemplateRecommendMaterialIdOperation extends ClipOperation {
    public final String LJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        ClipGenericTemplateDecoration clipGenericTemplateDecorationCopy;
        ClipGenericTemplateDecoration clipGenericTemplateDecoration = (ClipGenericTemplateDecoration) this.LIZLLL.getDecoration(ClipGenericTemplateDecoration.class);
        if (clipGenericTemplateDecoration != null && (clipGenericTemplateDecorationCopy = clipGenericTemplateDecoration.copy(this.LJI)) != null) {
            return clipGenericTemplateDecorationCopy;
        }
        return new ClipGenericTemplateDecoration(this.LJI);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipGenericTemplateRecommendMaterialIdOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, String recommendMaterialId) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        Intrinsics.checkNotNullParameter(recommendMaterialId, "recommendMaterialId");
        this.LJI = recommendMaterialId;
    }
}
