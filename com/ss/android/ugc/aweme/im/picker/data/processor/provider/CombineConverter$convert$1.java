package com.ss.android.ugc.aweme.im.picker.data.processor.provider;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter", f = "CombineConverter.kt", i = {}, l = {21, 21}, m = "convert", n = {}, s = {})
/* loaded from: classes49.dex */
public final class CombineConverter$convert$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CombineConverter<StartType, MiddleType, EndType> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineConverter$convert$1(CombineConverter<StartType, MiddleType, EndType> combineConverter, Continuation<? super CombineConverter$convert$1> continuation) {
        super(continuation);
        this.this$0 = combineConverter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
