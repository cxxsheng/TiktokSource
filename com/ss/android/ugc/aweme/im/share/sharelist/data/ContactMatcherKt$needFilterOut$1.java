package com.ss.android.ugc.aweme.im.share.sharelist.data;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.ContactMatcherKt", f = "ContactMatcher.kt", i = {0, 0, 0, 0, 1}, l = {MotionEventCompat.AXIS_GENERIC_10, 48}, m = "needFilterOut", n = {"filterList", "destination$iv$iv", "element$iv$iv", "it", "$this$needFilterOut"}, s = {"L$0", "L$1", "L$3", "L$4", "L$0"})
/* loaded from: classes31.dex */
public final class ContactMatcherKt$needFilterOut$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;

    public ContactMatcherKt$needFilterOut$1(Continuation<? super ContactMatcherKt$needFilterOut$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ContactMatcherKt.LIZIZ(null, null, this);
    }
}
