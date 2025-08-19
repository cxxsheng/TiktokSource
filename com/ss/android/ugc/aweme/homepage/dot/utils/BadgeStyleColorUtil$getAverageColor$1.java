package com.ss.android.ugc.aweme.homepage.dot.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.dot.utils.BadgeStyleColorUtil", f = "BadgeStyleColorUtil.kt", i = {0, 0}, l = {29}, m = "getAverageColor", n = {"this", "sampleCount"}, s = {"L$0", "I$0"})
/* loaded from: classes7.dex */
public final class BadgeStyleColorUtil$getAverageColor$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BadgeStyleColorUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgeStyleColorUtil$getAverageColor$1(BadgeStyleColorUtil badgeStyleColorUtil, Continuation<? super BadgeStyleColorUtil$getAverageColor$1> continuation) {
        super(continuation);
        this.this$0 = badgeStyleColorUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, 0, this);
    }
}
