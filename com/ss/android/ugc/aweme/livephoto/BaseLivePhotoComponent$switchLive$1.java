package com.ss.android.ugc.aweme.livephoto;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent", f = "BaseLivePhotoComponent.kt", i = {0}, l = {181}, m = "switchLive", n = {"this"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class BaseLivePhotoComponent$switchLive$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BaseLivePhotoComponent<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLivePhotoComponent$switchLive$1(BaseLivePhotoComponent<T> baseLivePhotoComponent, Continuation<? super BaseLivePhotoComponent$switchLive$1> continuation) {
        super(continuation);
        this.this$0 = baseLivePhotoComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.O0(this);
    }
}
