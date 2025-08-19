package com.ss.android.ugc.aweme.storytab.listdata;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader", f = "StoryFeedPageLoader.kt", i = {0, 0, 0}, l = {56}, m = "refresh-gIAlu-s", n = {"this", "isFromDetail", "triggerMillis"}, s = {"L$0", "Z$0", "J$0"})
/* loaded from: classes17.dex */
public final class StoryFeedPageLoader$refresh$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ StoryFeedPageLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFeedPageLoader$refresh$1(StoryFeedPageLoader storyFeedPageLoader, Continuation<? super StoryFeedPageLoader$refresh$1> continuation) {
        super(continuation);
        this.this$0 = storyFeedPageLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJ = this.this$0.LJ(false, this);
        return objLJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJ : Result.m1865boximpl(objLJ);
    }
}
