package com.ss.android.ugc.aweme.im.format.rips.publish;

import com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1$1$3", f = "FormatPublishHelper.kt", i = {0, 0}, l = {208}, m = "emit", n = {"this", "info"}, s = {"L$0", "L$1"})
/* loaded from: classes45.dex */
public final class FormatPublishHelper$publishMsgListV2$currentJob$1$1$3$emit$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FormatPublishHelper$publishMsgListV2$currentJob$1.AnonymousClass1.AnonymousClass3<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FormatPublishHelper$publishMsgListV2$currentJob$1$1$3$emit$1(FormatPublishHelper$publishMsgListV2$currentJob$1.AnonymousClass1.AnonymousClass3<? super T> anonymousClass3, Continuation<? super FormatPublishHelper$publishMsgListV2$currentJob$1$1$3$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
