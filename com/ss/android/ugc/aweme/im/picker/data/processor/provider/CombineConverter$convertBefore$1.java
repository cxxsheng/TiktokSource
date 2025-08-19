package com.ss.android.ugc.aweme.im.picker.data.processor.provider;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter", f = "CombineConverter.kt", i = {0, 0}, l = {16, MotionEventCompat.AXIS_LTRIGGER}, m = "convertBefore", n = {"this", "dataContext"}, s = {"L$0", "L$1"})
/* loaded from: classes49.dex */
public final class CombineConverter$convertBefore$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CombineConverter<StartType, MiddleType, EndType> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineConverter$convertBefore$1(CombineConverter<StartType, MiddleType, EndType> combineConverter, Continuation<? super CombineConverter$convertBefore$1> continuation) {
        super(continuation);
        this.this$0 = combineConverter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
