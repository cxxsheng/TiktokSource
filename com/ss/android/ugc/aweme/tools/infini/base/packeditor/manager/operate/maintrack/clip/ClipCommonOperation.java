package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipCommonOperation extends ClipOperation {
    public final IClipDecoration LJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        return this.LJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipCommonOperation(IClipDecoration commonClipDecoration, NLECanvasClip canvasClip, TrackModel myTrackModel) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(commonClipDecoration, "commonClipDecoration");
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LJI = commonClipDecoration;
    }
}
