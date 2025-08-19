package com.ss.android.ugc.aweme.listen.v2.util;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.util.ColorUtil", f = "ColorUtil.kt", i = {0}, l = {49}, m = "overlayGradientOnBlackBackground", n = {"imageView"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class ColorUtil$overlayGradientOnBlackBackground$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ColorUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorUtil$overlayGradientOnBlackBackground$1(ColorUtil colorUtil, Continuation<? super ColorUtil$overlayGradientOnBlackBackground$1> continuation) {
        super(continuation);
        this.this$0 = colorUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
