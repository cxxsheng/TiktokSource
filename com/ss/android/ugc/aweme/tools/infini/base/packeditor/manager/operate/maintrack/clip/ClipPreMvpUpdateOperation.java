package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipPreMvpDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipPreMvpUpdateOperation extends ClipOperation {
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        ClipPreMvpDecoration clipPreMvpDecoration = (ClipPreMvpDecoration) this.LIZLLL.getDecoration(ClipPreMvpDecoration.class);
        if (clipPreMvpDecoration != null) {
            float f = this.LJI;
            float f2 = this.LJII;
            float f3 = this.LJIIIIZZ;
            ClipPreMvpDecoration clipPreMvpDecorationCopy = clipPreMvpDecoration.copy(clipPreMvpDecoration.pipWidth, clipPreMvpDecoration.pipHeight, clipPreMvpDecoration.pipRelativeWidth, clipPreMvpDecoration.pipRelativeHeight, clipPreMvpDecoration.pipResourceRatio, this.LJIIIZ, f3, f, f2, clipPreMvpDecoration.hasPipResource);
            if (clipPreMvpDecorationCopy != null) {
                return clipPreMvpDecorationCopy;
            }
        }
        float f4 = this.LJI;
        float f5 = this.LJII;
        return new ClipPreMvpDecoration(0L, 0L, 0.0f, 0.0f, 0.0f, this.LJIIIZ, this.LJIIIIZZ, f4, f5, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipPreMvpUpdateOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, float f, float f2, float f3, float f4) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LJI = f;
        this.LJII = f2;
        this.LJIIIIZZ = f3;
        this.LJIIIZ = f4;
    }
}
