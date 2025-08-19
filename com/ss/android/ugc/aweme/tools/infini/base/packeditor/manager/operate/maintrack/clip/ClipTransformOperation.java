package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipTransformOperation extends ClipOperation {
    public final float LJI;
    public final float LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        ClipTransformDecoration clipTransformDecorationCopy;
        ClipTransformDecoration clipTransformDecoration = (ClipTransformDecoration) this.LIZLLL.getDecoration(ClipTransformDecoration.class);
        if (clipTransformDecoration != null && (clipTransformDecorationCopy = clipTransformDecoration.copy(this.LJI, this.LJII, clipTransformDecoration.scale, clipTransformDecoration.fitScale, clipTransformDecoration.isMirrorX, clipTransformDecoration.isMirrorY, clipTransformDecoration.rotation, clipTransformDecoration.functionRotation)) != null) {
            return clipTransformDecorationCopy;
        }
        return new ClipTransformDecoration(this.LJI, this.LJII, 1.0f, 1.0f, false, false, 0.0f, 0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipTransformOperation(NLECanvasClip clip, TrackModel myTrackModel, float f, float f2) {
        super(clip, myTrackModel);
        Intrinsics.checkNotNullParameter(clip, "clip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LJI = f;
        this.LJII = f2;
    }
}
