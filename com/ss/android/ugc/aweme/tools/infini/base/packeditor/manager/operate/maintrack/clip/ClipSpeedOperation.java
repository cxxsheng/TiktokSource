package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipSpeedDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;

/* loaded from: classes11.dex */
public final class ClipSpeedOperation extends ClipOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        ClipSpeedDecoration clipSpeedDecorationCopy;
        ClipSpeedDecoration clipSpeedDecoration = (ClipSpeedDecoration) this.LIZLLL.getDecoration(ClipSpeedDecoration.class);
        if (clipSpeedDecoration != null && (clipSpeedDecorationCopy = clipSpeedDecoration.copy(0.0f)) != null) {
            return clipSpeedDecorationCopy;
        }
        return new ClipSpeedDecoration(0.0f);
    }
}
