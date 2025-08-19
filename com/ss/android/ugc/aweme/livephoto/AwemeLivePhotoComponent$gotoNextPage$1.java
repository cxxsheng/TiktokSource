package com.ss.android.ugc.aweme.livephoto;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent", f = "AwemeLivePhotoComponent.kt", i = {0}, l = {946}, m = "gotoNextPage", n = {"this"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class AwemeLivePhotoComponent$gotoNextPage$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AwemeLivePhotoComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeLivePhotoComponent$gotoNextPage$1(AwemeLivePhotoComponent awemeLivePhotoComponent, Continuation<? super AwemeLivePhotoComponent$gotoNextPage$1> continuation) {
        super(continuation);
        this.this$0 = awemeLivePhotoComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.u0(this);
    }
}
