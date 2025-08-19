package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipReplaceMainSegmentDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipReplaceMainSegmentOperation extends ClipOperation {
    public final String LJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        return new ClipReplaceMainSegmentDecoration(this.LJI);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipReplaceMainSegmentOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, String resourcePath) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        this.LJI = resourcePath;
    }
}
