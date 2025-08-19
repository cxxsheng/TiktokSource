package com.bytedance.ies.ugc.aweme.interest.album.gallery;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestGalleryFragment", f = "InterestGalleryFragment.kt", i = {0, 0}, l = {195}, m = "deleteMedia", n = {"this", "position"}, s = {"L$0", "I$0"})
/* loaded from: classes6.dex */
public final class InterestGalleryFragment$deleteMedia$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InterestGalleryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestGalleryFragment$deleteMedia$1(InterestGalleryFragment interestGalleryFragment, Continuation<? super InterestGalleryFragment$deleteMedia$1> continuation) {
        super(continuation);
        this.this$0 = interestGalleryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.uV(null, 0, this);
    }
}
