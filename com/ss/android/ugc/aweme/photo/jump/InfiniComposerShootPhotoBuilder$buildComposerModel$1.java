package com.ss.android.ugc.aweme.photo.jump;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder", f = "InfiniComposerShootPhotoBuilder.kt", i = {0, 0, 0}, l = {516}, m = "buildComposerModel", n = {"this", "intent", "creation"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes9.dex */
public final class InfiniComposerShootPhotoBuilder$buildComposerModel$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniComposerShootPhotoBuilder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniComposerShootPhotoBuilder$buildComposerModel$1(InfiniComposerShootPhotoBuilder infiniComposerShootPhotoBuilder, Continuation<? super InfiniComposerShootPhotoBuilder$buildComposerModel$1> continuation) {
        super(continuation);
        this.this$0 = infiniComposerShootPhotoBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, null, null, this);
    }
}
