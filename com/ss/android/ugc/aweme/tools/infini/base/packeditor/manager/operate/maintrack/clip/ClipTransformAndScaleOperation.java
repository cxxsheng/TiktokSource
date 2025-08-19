package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipTransformAndScaleOperation extends ClipOperation {
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public final float LJIIJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        ClipTransformDecoration clipTransformDecoration = (ClipTransformDecoration) this.LIZLLL.getDecoration(ClipTransformDecoration.class);
        if (clipTransformDecoration != null) {
            ClipTransformDecoration clipTransformDecorationCopy = clipTransformDecoration.copy(this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, clipTransformDecoration.isMirrorX, clipTransformDecoration.isMirrorY, this.LJIIJ, clipTransformDecoration.functionRotation);
            if (clipTransformDecorationCopy != null) {
                return clipTransformDecorationCopy;
            }
        }
        return new ClipTransformDecoration(this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, false, false, this.LJIIJ, 0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipTransformAndScaleOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, float f, float f2, float f3, float f4, float f5) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LJI = f;
        this.LJII = f2;
        this.LJIIIIZZ = f3;
        this.LJIIIZ = f4;
        this.LJIIJ = f5;
    }
}
