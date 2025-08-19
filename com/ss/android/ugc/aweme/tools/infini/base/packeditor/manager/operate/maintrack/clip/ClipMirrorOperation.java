package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipMirrorOperation extends ClipOperation {
    public final boolean LJI;
    public final boolean LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        ClipTransformDecoration clipTransformDecoration = (ClipTransformDecoration) this.LIZLLL.getDecoration(ClipTransformDecoration.class);
        if (clipTransformDecoration != null) {
            ClipTransformDecoration clipTransformDecorationCopy = clipTransformDecoration.copy(clipTransformDecoration.transX, clipTransformDecoration.transY, clipTransformDecoration.scale, clipTransformDecoration.fitScale, this.LJI, this.LJII, clipTransformDecoration.rotation, clipTransformDecoration.functionRotation);
            if (clipTransformDecorationCopy != null) {
                return clipTransformDecorationCopy;
            }
        }
        return new ClipTransformDecoration(0.0f, 0.0f, 1.0f, 1.0f, this.LJI, this.LJII, 0.0f, 0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipMirrorOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, boolean z, boolean z2) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LJI = z;
        this.LJII = z2;
    }
}
