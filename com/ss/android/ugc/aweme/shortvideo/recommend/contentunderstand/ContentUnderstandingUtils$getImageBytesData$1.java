package com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils", f = "ContentUnderstandingUtils.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "getImageBytesData", n = {"imageDatas"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class ContentUnderstandingUtils$getImageBytesData$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ContentUnderstandingUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentUnderstandingUtils$getImageBytesData$1(ContentUnderstandingUtils contentUnderstandingUtils, Continuation<? super ContentUnderstandingUtils$getImageBytesData$1> continuation) {
        super(continuation);
        this.this$0 = contentUnderstandingUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
