package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper.GrouponClientAiTaskHelper", f = "GrouponClientAiTaskHelper.kt", i = {0, 0, 0}, l = {70}, m = "handleGrouponTaskInIO", n = {"this", "clientAiTaskInfo", "resultData"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes17.dex */
public final class GrouponClientAiTaskHelper$handleGrouponTaskInIO$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GrouponClientAiTaskHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponClientAiTaskHelper$handleGrouponTaskInIO$1(GrouponClientAiTaskHelper grouponClientAiTaskHelper, Continuation<? super GrouponClientAiTaskHelper$handleGrouponTaskInIO$1> continuation) {
        super(continuation);
        this.this$0 = grouponClientAiTaskHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
