package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.CanvasBackgroundDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class BackGroundColorOperation extends CanvasOperation {
    public final int LJI;
    public final Integer LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.CanvasOperation
    public final CanvasBackgroundDecoration LJIIIIZZ() {
        if (this.LJII == null) {
            return new CanvasBackgroundDecoration(this.LJI);
        }
        return new CanvasBackgroundDecoration(this.LJI, this.LJII.intValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackGroundColorOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, int i, Integer num) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LJI = i;
        this.LJII = num;
    }
}
