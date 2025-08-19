package com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper", f = "HangoutWidgetProcessHelper.kt", i = {1, 1}, l = {146, 149}, m = "loadBitmap", n = {"$this$loadBitmap", "urlModel"}, s = {"L$0", "L$1"})
/* loaded from: classes32.dex */
public final class HangoutWidgetProcessHelper$loadBitmap$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ HangoutWidgetProcessHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HangoutWidgetProcessHelper$loadBitmap$1(HangoutWidgetProcessHelper hangoutWidgetProcessHelper, Continuation<? super HangoutWidgetProcessHelper$loadBitmap$1> continuation) {
        super(continuation);
        this.this$0 = hangoutWidgetProcessHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
