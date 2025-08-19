package com.ss.android.ugc.aweme.aigc.net;

import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader", f = "AIGCPreUploader.kt", i = {0, 0}, l = {120, 122, 124}, m = "doPreUploadImpl", n = {"filePath", Scene.SCENE_SERVICE}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class AIGCPreUploader$doPreUploadImpl$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCPreUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCPreUploader$doPreUploadImpl$1(AIGCPreUploader aIGCPreUploader, Continuation<? super AIGCPreUploader$doPreUploadImpl$1> continuation) {
        super(continuation);
        this.this$0 = aIGCPreUploader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
