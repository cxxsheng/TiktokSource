package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipEnableDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipEnableOperation extends ClipOperation {
    public final boolean LJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        ClipEnableDecoration clipEnableDecorationCopy;
        ClipEnableDecoration clipEnableDecoration = (ClipEnableDecoration) this.LIZLLL.getDecoration(ClipEnableDecoration.class);
        if (clipEnableDecoration != null && (clipEnableDecorationCopy = clipEnableDecoration.copy(this.LJI)) != null) {
            return clipEnableDecorationCopy;
        }
        return new ClipEnableDecoration(this.LJI);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipEnableOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, boolean z) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LJI = z;
    }
}
