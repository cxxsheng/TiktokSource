package com.bytedance.ies.ugc.aweme.interest.album.container;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.container.InterestAlbumFragment", f = "InterestAlbumFragment.kt", i = {0, 0, 1, 1}, l = {274, 281}, m = "uploadImages", n = {"this", "files", "this", "files"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class InterestAlbumFragment$uploadImages$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InterestAlbumFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestAlbumFragment$uploadImages$1(InterestAlbumFragment interestAlbumFragment, Continuation<? super InterestAlbumFragment$uploadImages$1> continuation) {
        super(continuation);
        this.this$0 = interestAlbumFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.CV(null, this);
    }
}
