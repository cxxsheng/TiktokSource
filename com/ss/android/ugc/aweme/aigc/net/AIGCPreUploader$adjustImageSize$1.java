package com.ss.android.ugc.aweme.aigc.net;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader", f = "AIGCPreUploader.kt", i = {0, 0, 0, 0, 0}, l = {98}, m = "adjustImageSize", n = {"effect", "resizeDir", "destination$iv$iv", "newPath", "now"}, s = {"L$0", "L$1", "L$2", "L$4", "J$0"})
/* loaded from: classes2.dex */
public final class AIGCPreUploader$adjustImageSize$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCPreUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCPreUploader$adjustImageSize$1(AIGCPreUploader aIGCPreUploader, Continuation<? super AIGCPreUploader$adjustImageSize$1> continuation) {
        super(continuation);
        this.this$0 = aIGCPreUploader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, this);
    }
}
