package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsAlbumImageProcessor", f = "AIGCUgcFusionToolsAlbumImageProcessor.kt", i = {0, 0, 0, 1, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_10, 48}, m = "getAlbumImageUploadInfo", n = {"this", "absolutePath", "resizeLocalPath1080P", "this", "absolutePath", "resizeLocalPath1080P"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsAlbumImageProcessor$getAlbumImageUploadInfo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCUgcFusionToolsAlbumImageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsAlbumImageProcessor$getAlbumImageUploadInfo$1(AIGCUgcFusionToolsAlbumImageProcessor aIGCUgcFusionToolsAlbumImageProcessor, Continuation<? super AIGCUgcFusionToolsAlbumImageProcessor$getAlbumImageUploadInfo$1> continuation) {
        super(continuation);
        this.this$0 = aIGCUgcFusionToolsAlbumImageProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, false, this);
    }
}
