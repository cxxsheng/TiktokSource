package com.ss.android.ugc.aweme.im.streak.fake.ext;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt", f = "FakeExt.kt", i = {0}, l = {21, 21}, m = "fakeLogI", n = {"info"}, s = {"L$0"})
/* loaded from: classes13.dex */
public final class FakeExtKt$fakeLogI$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;

    public FakeExtKt$fakeLogI$1(Continuation<? super FakeExtKt$fakeLogI$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FakeExtKt.LIZ(null, this);
    }
}
