package com.ss.android.ugc.aweme.homepage.dot.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.dot.utils.BadgeStyleColorUtil", f = "BadgeStyleColorUtil.kt", i = {0, 0, 0, 0}, l = {114, 73}, m = "getActivityBitmap", n = {"activity", "rect", "bitmap", "$completion$iv"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes7.dex */
public final class BadgeStyleColorUtil$getActivityBitmap$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BadgeStyleColorUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgeStyleColorUtil$getActivityBitmap$1(BadgeStyleColorUtil badgeStyleColorUtil, Continuation<? super BadgeStyleColorUtil$getActivityBitmap$1> continuation) {
        super(continuation);
        this.this$0 = badgeStyleColorUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
