package com.ss.android.ugc.aweme.tools.infini.recommend;

import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager", f = "RecommendFrameUploadManager.kt", i = {0, 0, 0, 0}, l = {109}, m = "fileUniqueTag", n = {"this", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "fileMetadata", "loopTimes"}, s = {"L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes32.dex */
public final class RecommendFrameUploadManager$fileUniqueTag$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RecommendFrameUploadManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFrameUploadManager$fileUniqueTag$1(RecommendFrameUploadManager recommendFrameUploadManager, Continuation<? super RecommendFrameUploadManager$fileUniqueTag$1> continuation) {
        super(continuation);
        this.this$0 = recommendFrameUploadManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
