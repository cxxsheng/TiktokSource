package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipRotateOperation extends ClipOperation {
    public final float LJI;
    public final Float LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        float fFloatValue;
        float functionRotation;
        ClipTransformDecoration clipTransformDecoration = (ClipTransformDecoration) this.LIZLLL.getDecoration(ClipTransformDecoration.class);
        if (clipTransformDecoration != null) {
            float f = this.LJI;
            Float f2 = this.LJII;
            if (f2 != null) {
                functionRotation = f2.floatValue();
            } else {
                functionRotation = clipTransformDecoration.getFunctionRotation();
            }
            ClipTransformDecoration clipTransformDecorationCopy = clipTransformDecoration.copy(clipTransformDecoration.transX, clipTransformDecoration.transY, clipTransformDecoration.scale, clipTransformDecoration.fitScale, clipTransformDecoration.isMirrorX, clipTransformDecoration.isMirrorY, f, functionRotation);
            if (clipTransformDecorationCopy != null) {
                return clipTransformDecorationCopy;
            }
        }
        float f3 = this.LJI;
        Float f4 = this.LJII;
        if (f4 != null) {
            fFloatValue = f4.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        return new ClipTransformDecoration(0.0f, 0.0f, 1.0f, 1.0f, false, false, f3, fFloatValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipRotateOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, float f, Float f2) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LJI = f;
        this.LJII = f2;
    }
}
