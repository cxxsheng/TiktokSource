package com.bytedance.ies.ugc.aweme.classroom.lesson;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter", f = "InitRequestPresenter.kt", i = {0}, l = {104}, m = "fetchCourseInfo", n = {"this"}, s = {"L$0"})
/* loaded from: classes14.dex */
public final class InitRequestPresenter$fetchCourseInfo$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InitRequestPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitRequestPresenter$fetchCourseInfo$1(InitRequestPresenter initRequestPresenter, Continuation<? super InitRequestPresenter$fetchCourseInfo$1> continuation) {
        super(continuation);
        this.this$0 = initRequestPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.v0(null, this);
    }
}
