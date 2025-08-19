package com.ss.android.ugc.aweme.aigc.net;

import X.C0GYC;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.AigcPreloadFileUploader", f = "AigcPreloadFileUploader.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_3}, m = "uploadFile", n = {"preloadTask", "userTimeStart"}, s = {"L$0", "J$0"})
/* loaded from: classes2.dex */
public final class AigcPreloadFileUploader$uploadFile$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0GYC this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcPreloadFileUploader$uploadFile$1(C0GYC c0gyc, Continuation<? super AigcPreloadFileUploader$uploadFile$1> continuation) {
        super(continuation);
        this.this$0 = c0gyc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
