package io.github.alexzhirkevich.compottie;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.ResourcesAssetsManagerImpl", f = "ResourcesAssetsManager.kt", i = {}, l = {86}, m = "image", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ResourcesAssetsManagerImpl$image$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ResourcesAssetsManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourcesAssetsManagerImpl$image$1(ResourcesAssetsManagerImpl resourcesAssetsManagerImpl, Continuation<? super ResourcesAssetsManagerImpl$image$1> continuation) {
        super(continuation);
        this.this$0 = resourcesAssetsManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
