package com.ss.android.ugc.aweme.poi;

import com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams;
import com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public interface IFrameExtractTool {
    Object extract(FrameExtractParams frameExtractParams, Continuation<? super MediaExtractResult> continuation);
}
