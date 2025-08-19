package com.ss.android.ugc.aweme.xray.frame;

import com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams;
import com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult;
import com.ss.android.ugc.aweme.poi.IFrameExtractTool;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class FrameExtractTool implements IFrameExtractTool {
    public static volatile FrameExtractTool LIZ;

    public static FrameExtractTool LIZ() {
        if (LIZ == null) {
            synchronized (FrameExtractTool.class) {
                if (LIZ == null) {
                    LIZ = new FrameExtractTool();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.IFrameExtractTool
    public final Object extract(FrameExtractParams frameExtractParams, Continuation<? super MediaExtractResult> continuation) {
        return FrameExtractJob.LIZ.LIZJ(frameExtractParams, continuation);
    }
}
