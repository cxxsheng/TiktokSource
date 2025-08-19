package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipScaleOperation extends ClipOperation {
    public final Float LJI;
    public final Float LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        float fFloatValue;
        float fFloatValue2;
        float scale;
        float fitScale;
        ClipTransformDecoration clipTransformDecoration = (ClipTransformDecoration) this.LIZLLL.getDecoration(ClipTransformDecoration.class);
        if (clipTransformDecoration != null) {
            Float f = this.LJI;
            if (f != null) {
                scale = f.floatValue();
            } else {
                scale = clipTransformDecoration.getScale();
            }
            Float f2 = this.LJII;
            if (f2 != null) {
                fitScale = f2.floatValue();
            } else {
                fitScale = clipTransformDecoration.getFitScale();
            }
            ClipTransformDecoration clipTransformDecorationCopy = clipTransformDecoration.copy(clipTransformDecoration.transX, clipTransformDecoration.transY, scale, fitScale, clipTransformDecoration.isMirrorX, clipTransformDecoration.isMirrorY, clipTransformDecoration.rotation, clipTransformDecoration.functionRotation);
            if (clipTransformDecorationCopy != null) {
                return clipTransformDecorationCopy;
            }
        }
        Float f3 = this.LJI;
        if (f3 != null) {
            fFloatValue = f3.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        Float f4 = this.LJII;
        if (f4 != null) {
            fFloatValue2 = f4.floatValue();
        } else {
            fFloatValue2 = 1.0f;
        }
        return new ClipTransformDecoration(0.0f, 0.0f, fFloatValue, fFloatValue2, false, false, 0.0f, 0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipScaleOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, Float f, Float f2) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LJI = f;
        this.LJII = f2;
    }
}
