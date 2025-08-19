package com.ss.android.ugc.aweme.im.share.sharelist.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.TypeConvertorToolKt", f = "TypeConvertorTool.kt", i = {}, l = {21}, m = "toIMContact", n = {}, s = {})
/* loaded from: classes31.dex */
public final class TypeConvertorToolKt$toIMContact$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public TypeConvertorToolKt$toIMContact$1(Continuation<? super TypeConvertorToolKt$toIMContact$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return TypeConvertorToolKt.LIZIZ(null, this);
    }
}
