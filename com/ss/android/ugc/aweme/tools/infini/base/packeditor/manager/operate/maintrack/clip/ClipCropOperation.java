package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipCropOperation extends ClipOperation {
    public final Pair<Float, Float> LJI;
    public final Pair<Float, Float> LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        return new ClipCropDecoration(this.LJI, this.LJII);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipCropOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, Pair<Float, Float> leftTopPoint, Pair<Float, Float> rightBottomPoint) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        Intrinsics.checkNotNullParameter(leftTopPoint, "leftTopPoint");
        Intrinsics.checkNotNullParameter(rightBottomPoint, "rightBottomPoint");
        this.LJI = leftTopPoint;
        this.LJII = rightBottomPoint;
    }
}
