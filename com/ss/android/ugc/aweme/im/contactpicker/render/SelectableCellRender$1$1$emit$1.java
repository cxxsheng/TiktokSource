package com.ss.android.ugc.aweme.im.contactpicker.render;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1$1", f = "SelectableCellRender.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_7, MotionEventCompat.AXIS_GENERIC_8}, m = "emit", n = {"this"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class SelectableCellRender$1$1$emit$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SelectableCellRender$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SelectableCellRender$1$1$emit$1(SelectableCellRender$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super SelectableCellRender$1$1$emit$1> continuation) {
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
