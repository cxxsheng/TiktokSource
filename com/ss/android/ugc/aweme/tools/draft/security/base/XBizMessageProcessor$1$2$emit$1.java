package com.ss.android.ugc.aweme.tools.draft.security.base;

import com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$1$2", f = "XBizMessageProcessor.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8}, l = {85, 92, 95, 98, 119, BuildConfig.VERSION_CODE, 141, com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE, 199}, m = "emit", n = {"this", "message", "$this$emit_u24lambda_u245", "this", "message", "$this$emit_u24lambda_u245", "it", "this", "message", "$this$emit_u24lambda_u245", "it", "this", "message", "$this$emit_u24lambda_u245", "this", "message", "$this$emit_u24lambda_u2410_u24lambda_u249", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "$this$emit_u24lambda_u2410_u24lambda_u249_u24lambda_u248_u24lambda_u247", "this", "message", "$this$emit_u24lambda_u2410_u24lambda_u249", "$this$emit_u24lambda_u2410_u24lambda_u249_u24lambda_u248_u24lambda_u247", "this", "message", "$this$emit_u24lambda_u2414_u24lambda_u2413_u24lambda_u2412", "this", "message", "$this$emit_u24lambda_u2426_u24lambda_u2425_u24lambda_u2424", "destination$iv$iv", "file", "isPublishEvent", "this", "message", "$this$emit_u24lambda_u2426_u24lambda_u2425_u24lambda_u2424", "destination$iv$iv", "file", "isPublishEvent"}, s = {"L$0", "L$1", "L$4", "L$0", "L$1", "L$4", "L$6", "L$0", "L$1", "L$4", "L$6", "L$0", "L$1", "L$4", "L$0", "L$1", "L$4", "L$7", "L$9", "L$0", "L$1", "L$4", "L$8", "L$0", "L$1", "L$6", "L$0", "L$1", "L$7", "L$10", "L$14", "I$0", "L$0", "L$1", "L$7", "L$10", "L$14", "I$0"})
/* loaded from: classes49.dex */
public final class XBizMessageProcessor$1$2$emit$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$10;
    public Object L$11;
    public Object L$12;
    public Object L$13;
    public Object L$14;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ XBizMessageProcessor.AnonymousClass1.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public XBizMessageProcessor$1$2$emit$1(XBizMessageProcessor.AnonymousClass1.AnonymousClass2<? super T> anonymousClass2, Continuation<? super XBizMessageProcessor$1$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
