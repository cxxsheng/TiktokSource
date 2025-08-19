package com.ss.android.ugc.aweme.following.ui;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment", f = "FollowRelationTabFragment.kt", i = {}, l = {653}, m = "getDoubleFollowTitleText", n = {}, s = {})
/* loaded from: classes20.dex */
public final class FollowRelationTabFragment$getDoubleFollowTitleText$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FollowRelationTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowRelationTabFragment$getDoubleFollowTitleText$1(FollowRelationTabFragment followRelationTabFragment, Continuation<? super FollowRelationTabFragment$getDoubleFollowTitleText$1> continuation) {
        super(continuation);
        this.this$0 = followRelationTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.zV(this);
    }
}
