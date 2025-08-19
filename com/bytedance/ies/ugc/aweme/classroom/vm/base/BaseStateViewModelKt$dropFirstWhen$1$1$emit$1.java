package com.bytedance.ies.ugc.aweme.classroom.vm.base;

import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1$1", f = "BaseStateViewModel.kt", i = {0, 0, 1}, l = {20, MotionEventCompat.AXIS_BRAKE}, m = "emit", n = {"this", "value", "this"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes45.dex */
public final class BaseStateViewModelKt$dropFirstWhen$1$1$emit$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BaseStateViewModelKt$dropFirstWhen$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseStateViewModelKt$dropFirstWhen$1$1$emit$1(BaseStateViewModelKt$dropFirstWhen$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super BaseStateViewModelKt$dropFirstWhen$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
