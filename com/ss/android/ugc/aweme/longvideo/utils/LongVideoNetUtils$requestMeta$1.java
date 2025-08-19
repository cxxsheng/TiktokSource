package com.ss.android.ugc.aweme.longvideo.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longvideo.utils.LongVideoNetUtils", f = "LongVideoNetUtils.kt", i = {0, 0}, l = {32}, m = "requestMeta", n = {"aweme", "albumId"}, s = {"L$0", "L$1"})
/* loaded from: classes45.dex */
public final class LongVideoNetUtils$requestMeta$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LongVideoNetUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoNetUtils$requestMeta$1(LongVideoNetUtils longVideoNetUtils, Continuation<? super LongVideoNetUtils$requestMeta$1> continuation) {
        super(continuation);
        this.this$0 = longVideoNetUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, this);
    }
}
