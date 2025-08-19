package com.ss.android.ugc.aweme.poi.comment;

import X.C0KOY;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.comment.CommentAssetUploader", f = "CommentAssetUploader.kt", i = {0, 0, 0}, l = {30, MotionEventCompat.AXIS_GENERIC_4}, m = "uploadImageWithRetry", n = {"this", "filePath", "retryCount"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes5.dex */
public final class CommentAssetUploader$uploadImageWithRetry$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0KOY this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAssetUploader$uploadImageWithRetry$1(C0KOY c0koy, Continuation<? super CommentAssetUploader$uploadImageWithRetry$1> continuation) {
        super(continuation);
        this.this$0 = c0koy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0, null, this);
    }
}
